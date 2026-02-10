package kawa;

import com.onesignal.OSInAppMessageContentKt;
import gnu.bytecode.ZipLoader;
import gnu.expr.Compilation;
import gnu.expr.CompiledModule;
import gnu.expr.Language;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleExp;
import gnu.expr.ModuleManager;
import gnu.lists.AbstractFormat;
import gnu.lists.Consumer;
import gnu.lists.VoidConsumer;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.InPort;
import gnu.mapping.OutPort;
import gnu.mapping.Procedure;
import gnu.mapping.TtyInPort;
import gnu.mapping.Values;
import gnu.mapping.WrappedException;
import gnu.mapping.WrongArguments;
import gnu.text.FilePath;
import gnu.text.Path;
import gnu.text.SourceMessages;
import gnu.text.SyntaxException;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URL;

/* loaded from: classes.dex */
public class Shell {
    private static Class[] boolClasses;
    public static Object[] defaultFormatInfo;
    public static Method defaultFormatMethod;
    public static String defaultFormatName;
    static Object[][] formats;
    private static Class[] httpPrinterClasses;
    private static Object portArg;
    private static Class[] xmlPrinterClasses;
    public static ThreadLocal currentLoadPath = new ThreadLocal();
    private static Class[] noClasses = new Class[0];

    static {
        Class[] clsArr = {Boolean.TYPE};
        boolClasses = clsArr;
        xmlPrinterClasses = new Class[]{OutPort.class, Object.class};
        httpPrinterClasses = new Class[]{OutPort.class};
        portArg = "(port)";
        Object[] objArr = {"scheme", "gnu.kawa.functions.DisplayFormat", "getSchemeFormat", clsArr, Boolean.FALSE};
        Object[] objArr2 = {"readable-scheme", "gnu.kawa.functions.DisplayFormat", "getSchemeFormat", boolClasses, Boolean.TRUE};
        Object[] objArr3 = {"elisp", "gnu.kawa.functions.DisplayFormat", "getEmacsLispFormat", boolClasses, Boolean.FALSE};
        Object[] objArr4 = {"readable-elisp", "gnu.kawa.functions.DisplayFormat", "getEmacsLispFormat", boolClasses, Boolean.TRUE};
        Object[] objArr5 = {"clisp", "gnu.kawa.functions.DisplayFormat", "getCommonLispFormat", boolClasses, Boolean.FALSE};
        Object[] objArr6 = {"readable-clisp", "gnu.kawa.functions.DisplayFormat", "getCommonLispFormat", boolClasses, Boolean.TRUE};
        Object[] objArr7 = {"commonlisp", "gnu.kawa.functions.DisplayFormat", "getCommonLispFormat", boolClasses, Boolean.FALSE};
        Object[] objArr8 = {"readable-commonlisp", "gnu.kawa.functions.DisplayFormat", "getCommonLispFormat", boolClasses, Boolean.TRUE};
        Class[] clsArr2 = xmlPrinterClasses;
        Object obj = portArg;
        formats = new Object[][]{objArr, objArr2, objArr3, objArr4, objArr5, objArr6, objArr7, objArr8, new Object[]{"xml", "gnu.xml.XMLPrinter", "make", clsArr2, obj, null}, new Object[]{OSInAppMessageContentKt.HTML, "gnu.xml.XMLPrinter", "make", clsArr2, obj, OSInAppMessageContentKt.HTML}, new Object[]{"xhtml", "gnu.xml.XMLPrinter", "make", clsArr2, obj, "xhtml"}, new Object[]{"cgi", "gnu.kawa.xml.HttpPrinter", "make", httpPrinterClasses, obj}, new Object[]{"ignore", "gnu.lists.VoidConsumer", "getInstance", noClasses}, new Object[]{null}};
    }

    public static void setDefaultFormat(String str) {
        Object[] objArr;
        String strIntern = str.intern();
        defaultFormatName = strIntern;
        int i = 0;
        while (true) {
            objArr = formats[i];
            Object obj = objArr[0];
            if (obj == null) {
                System.err.println("kawa: unknown output format '" + strIntern + "'");
                System.exit(-1);
            } else if (obj == strIntern) {
                break;
            }
            i++;
        }
        defaultFormatInfo = objArr;
        try {
            defaultFormatMethod = Class.forName((String) objArr[1]).getMethod((String) objArr[2], (Class[]) objArr[3]);
        } catch (Throwable th) {
            System.err.println("kawa:  caught " + th + " while looking for format '" + strIntern + "'");
            System.exit(-1);
        }
        if (defaultFormatInfo[1].equals("gnu.lists.VoidConsumer")) {
            return;
        }
        ModuleBody.setMainPrintValues(true);
    }

    public static Consumer getOutputConsumer(OutPort outPort) {
        Object[] objArr = defaultFormatInfo;
        if (outPort == null) {
            return VoidConsumer.getInstance();
        }
        if (objArr == null) {
            return Language.getDefaultLanguage().getOutputConsumer(outPort);
        }
        try {
            int length = objArr.length - 4;
            Object[] objArr2 = new Object[length];
            System.arraycopy(objArr, 4, objArr2, 0, length);
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                if (objArr2[length] == portArg) {
                    objArr2[length] = outPort;
                }
            }
            Object objInvoke = defaultFormatMethod.invoke(null, objArr2);
            if (objInvoke instanceof AbstractFormat) {
                outPort.objectFormat = (AbstractFormat) objInvoke;
                return outPort;
            }
            return (Consumer) objInvoke;
        } catch (Throwable th) {
            throw new RuntimeException("cannot get output-format '" + defaultFormatName + "' - caught " + th);
        }
    }

    public static boolean run(Language language, Environment environment) {
        OutPort outPortErrDefault;
        InPort inPortInDefault = InPort.inDefault();
        SourceMessages sourceMessages = new SourceMessages();
        if (inPortInDefault instanceof TtyInPort) {
            Procedure prompter = language.getPrompter();
            if (prompter != null) {
                ((TtyInPort) inPortInDefault).setPrompter(prompter);
            }
            outPortErrDefault = OutPort.errDefault();
        } else {
            outPortErrDefault = null;
        }
        Throwable thRun = run(language, environment, inPortInDefault, OutPort.outDefault(), outPortErrDefault, sourceMessages);
        if (thRun == null) {
            return true;
        }
        printError(thRun, sourceMessages, OutPort.errDefault());
        return false;
    }

    public static Throwable run(Language language, Environment environment, InPort inPort, OutPort outPort, OutPort outPort2, SourceMessages sourceMessages) {
        AbstractFormat abstractFormat = outPort != null ? outPort.objectFormat : null;
        try {
            return run(language, environment, inPort, getOutputConsumer(outPort), outPort2, null, sourceMessages);
        } finally {
            if (outPort != null) {
                outPort.objectFormat = abstractFormat;
            }
        }
    }

    public static boolean run(Language language, Environment environment, InPort inPort, Consumer consumer, OutPort outPort, URL url) {
        SourceMessages sourceMessages = new SourceMessages();
        Throwable thRun = run(language, environment, inPort, consumer, outPort, url, sourceMessages);
        if (thRun != null) {
            printError(thRun, sourceMessages, outPort);
        }
        return thRun == null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ad, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Throwable run(gnu.expr.Language r16, gnu.mapping.Environment r17, gnu.mapping.InPort r18, gnu.lists.Consumer r19, gnu.mapping.OutPort r20, java.net.URL r21, gnu.text.SourceMessages r22) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kawa.Shell.run(gnu.expr.Language, gnu.mapping.Environment, gnu.mapping.InPort, gnu.lists.Consumer, gnu.mapping.OutPort, java.net.URL, gnu.text.SourceMessages):java.lang.Throwable");
    }

    public static void printError(Throwable th, SourceMessages sourceMessages, OutPort outPort) {
        if (th instanceof WrongArguments) {
            WrongArguments wrongArguments = (WrongArguments) th;
            sourceMessages.printAll(outPort, 20);
            if (wrongArguments.usage != null) {
                outPort.println("usage: " + wrongArguments.usage);
            }
            wrongArguments.printStackTrace(outPort);
            return;
        }
        if (th instanceof ClassCastException) {
            sourceMessages.printAll(outPort, 20);
            outPort.println("Invalid parameter, was: " + th.getMessage());
            th.printStackTrace(outPort);
            return;
        }
        if (th instanceof SyntaxException) {
            SyntaxException syntaxException = (SyntaxException) th;
            if (syntaxException.getMessages() == sourceMessages) {
                syntaxException.printAll(outPort, 20);
                syntaxException.clear();
                return;
            }
        }
        sourceMessages.printAll(outPort, 20);
        th.printStackTrace(outPort);
    }

    public static final CompiledModule checkCompiledZip(InputStream inputStream, Path path, Environment environment, Language language) throws IOException {
        try {
            inputStream.mark(5);
            boolean z = inputStream.read() == 80 && inputStream.read() == 75 && inputStream.read() == 3 && inputStream.read() == 4;
            inputStream.reset();
            if (!z) {
                return null;
            }
            inputStream.close();
            Environment current = Environment.getCurrent();
            String string = path.toString();
            try {
                if (environment != current) {
                    try {
                        Environment.setCurrent(environment);
                    } catch (IOException e) {
                        throw new WrappedException("load: " + string + " - " + e.toString(), e);
                    }
                }
                if (!(path instanceof FilePath)) {
                    throw new RuntimeException("load: " + string + " - not a file path");
                }
                File file = ((FilePath) path).toFile();
                if (!file.exists()) {
                    throw new RuntimeException("load: " + string + " - not found");
                }
                if (!file.canRead()) {
                    throw new RuntimeException("load: " + string + " - not readable");
                }
                return CompiledModule.make(new ZipLoader(string).loadAllClasses(), language);
            } finally {
                if (environment != current) {
                    Environment.setCurrent(current);
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    public static boolean runFileOrClass(String str, boolean z, int i) {
        Path pathValueOf;
        InputStream inputStreamOpenInputStream;
        Language defaultLanguage = Language.getDefaultLanguage();
        try {
            if (str.equals("-")) {
                pathValueOf = Path.valueOf("/dev/stdin");
                inputStreamOpenInputStream = System.in;
            } else {
                pathValueOf = Path.valueOf(str);
                inputStreamOpenInputStream = pathValueOf.openInputStream();
            }
            try {
                str = runFile(inputStreamOpenInputStream, pathValueOf, Environment.getCurrent(), z, i);
                return str;
            } catch (Throwable th) {
                th.printStackTrace(System.err);
                return false;
            }
        } catch (Throwable th2) {
            try {
                try {
                    CompiledModule.make(Class.forName(str), defaultLanguage).evalModule(Environment.getCurrent(), OutPort.outDefault());
                    return true;
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    return false;
                }
            } catch (Throwable unused) {
                System.err.println("Cannot read file " + th2.getMessage());
                return false;
            }
        }
    }

    public static final boolean runFile(InputStream inputStream, Path path, Environment environment, boolean z, int i) throws Throwable {
        if (!(inputStream instanceof BufferedInputStream)) {
            inputStream = new BufferedInputStream(inputStream);
        }
        Language defaultLanguage = Language.getDefaultLanguage();
        Path path2 = (Path) currentLoadPath.get();
        try {
            currentLoadPath.set(path);
            CompiledModule compiledModuleCheckCompiledZip = checkCompiledZip(inputStream, path, environment, defaultLanguage);
            if (compiledModuleCheckCompiledZip == null) {
                InPort inPortOpenFile = InPort.openFile(inputStream, path);
                while (true) {
                    i--;
                    if (i < 0) {
                        try {
                            break;
                        } finally {
                            inPortOpenFile.close();
                        }
                    }
                    inPortOpenFile.skipRestOfLine();
                }
                SourceMessages sourceMessages = new SourceMessages();
                URL url = path.toURL();
                if (z) {
                    Throwable thRun = run(defaultLanguage, environment, inPortOpenFile, ModuleBody.getMainPrintValues() ? getOutputConsumer(OutPort.outDefault()) : new VoidConsumer(), null, url, sourceMessages);
                    if (thRun != null) {
                        throw thRun;
                    }
                } else {
                    CompiledModule compiledModuleCompileSource = compileSource(inPortOpenFile, environment, url, defaultLanguage, sourceMessages);
                    sourceMessages.printAll(OutPort.errDefault(), 20);
                    if (compiledModuleCompileSource == null) {
                        return false;
                    }
                    compiledModuleCheckCompiledZip = compiledModuleCompileSource;
                }
                inPortOpenFile.close();
            }
            if (compiledModuleCheckCompiledZip != null) {
                compiledModuleCheckCompiledZip.evalModule(environment, OutPort.outDefault());
            }
            currentLoadPath.set(path2);
            return true;
        } finally {
            currentLoadPath.set(path2);
        }
    }

    static CompiledModule compileSource(InPort inPort, Environment environment, URL url, Language language, SourceMessages sourceMessages) throws Throwable {
        Compilation compilation = language.parse(inPort, sourceMessages, 1, ModuleManager.getInstance().findWithSourcePath(inPort.getName()));
        CallContext.getInstance().values = Values.noArgs;
        Object objEvalModule1 = ModuleExp.evalModule1(environment, compilation, url, null);
        if (objEvalModule1 == null || sourceMessages.seenErrors()) {
            return null;
        }
        return new CompiledModule(compilation.getModule(), objEvalModule1, language);
    }
}
