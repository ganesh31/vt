package com.google.appinventor.components.runtime.util;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.appinventor.components.common.YaVersion;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ReplForm;
import com.google.appinventor.components.runtime.util.NanoHTTPD;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onesignal.OneSignalDbContract;
import gnu.expr.Language;
import gnu.expr.ModuleExp;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Formatter;
import java.util.Properties;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kawa.standard.Scheme;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AppInvHTTPD extends NanoHTTPD {
    private static final int a = 1;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1823a = "AppInvHTTPD";

    /* renamed from: a, reason: collision with other field name */
    private static byte[] f1824a = null;
    private static final int b = 4;

    /* renamed from: b, reason: collision with other field name */
    private static final String f1825b = "application/json";
    private static int c;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f1826a;

    /* renamed from: a, reason: collision with other field name */
    private ReplForm f1827a;

    /* renamed from: a, reason: collision with other field name */
    private Language f1828a;

    /* renamed from: a, reason: collision with other field name */
    private File f1829a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1830a;

    public AppInvHTTPD(int i, File file, boolean z, ReplForm replForm) throws IOException {
        super(i, file);
        this.f1826a = new Handler();
        this.f1829a = file;
        this.f1828a = Scheme.getInstance("scheme");
        this.f1827a = replForm;
        this.f1830a = z;
        ModuleExp.mustNeverCompile();
    }

    @Override // com.google.appinventor.components.runtime.util.NanoHTTPD
    public NanoHTTPD.Response serve(String str, String str2, Properties properties, Properties properties2, Properties properties3, Socket socket) throws IllegalStateException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, NumberFormatException, InvalidKeyException {
        NanoHTTPD.Response response;
        Boolean boolValueOf;
        String str3;
        NanoHTTPD.Response response2;
        Log.d(f1823a, str2 + " '" + str + "' ");
        String str4 = "*";
        if (this.f1830a) {
            String hostAddress = socket.getInetAddress().getHostAddress();
            if (!hostAddress.equals("127.0.0.1")) {
                Log.d(f1823a, "Debug: hostAddress = " + hostAddress + " while in secure mode, closing connection.");
                NanoHTTPD.Response response3 = new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, "{\"status\" : \"BAD\", \"message\" : \"Security Error: Invalid Source Location " + hostAddress + "\"}");
                response3.addHeader("Access-Control-Allow-Origin", "*");
                response3.addHeader("Access-Control-Allow-Headers", "origin, content-type");
                response3.addHeader("Access-Control-Allow-Methods", "POST,OPTIONS,GET,HEAD,PUT");
                response3.addHeader("Allow", "POST,OPTIONS,GET,HEAD,PUT");
                return response3;
            }
        }
        if (str2.equals("OPTIONS")) {
            for (Enumeration<?> enumerationPropertyNames = properties.propertyNames(); enumerationPropertyNames.hasMoreElements(); enumerationPropertyNames = enumerationPropertyNames) {
                String str5 = (String) enumerationPropertyNames.nextElement();
                Log.d(f1823a, "  HDR: '" + str5 + "' = '" + properties.getProperty(str5) + "'");
            }
            NanoHTTPD.Response response4 = new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, NanoHTTPD.MIME_PLAINTEXT, "OK");
            response4.addHeader("Access-Control-Allow-Origin", "*");
            response4.addHeader("Access-Control-Allow-Headers", "origin, content-type");
            response4.addHeader("Access-Control-Allow-Methods", "POST,OPTIONS,GET,HEAD,PUT");
            response4.addHeader("Allow", "POST,OPTIONS,GET,HEAD,PUT");
            return response4;
        }
        if (str.equals("/_newblocks")) {
            a();
            String property = properties2.getProperty("seq", Component.CHIP_TYPE_CHOICE);
            int i = Integer.parseInt(property);
            String property2 = properties2.getProperty("blockid");
            String property3 = properties2.getProperty("code");
            String property4 = properties2.getProperty("mac", "no key provided");
            if (f1824a != null) {
                try {
                    Mac mac = Mac.getInstance("HmacSHA1");
                    mac.init(new SecretKeySpec(f1824a, "RAW"));
                    byte[] bArrDoFinal = mac.doFinal((property3 + property + property2).getBytes());
                    StringBuffer stringBuffer = new StringBuffer(bArrDoFinal.length * 2);
                    Formatter formatter = new Formatter(stringBuffer);
                    int length = bArrDoFinal.length;
                    int i2 = 0;
                    while (i2 < length) {
                        formatter.format("%02x", Byte.valueOf(bArrDoFinal[i2]));
                        i2++;
                        bArrDoFinal = bArrDoFinal;
                        length = length;
                        str4 = str4;
                    }
                    String str6 = str4;
                    String string = stringBuffer.toString();
                    Log.d(f1823a, "Incoming Mac = " + property4);
                    Log.d(f1823a, "Computed Mac = " + string);
                    Log.d(f1823a, "Incoming seq = " + property);
                    Log.d(f1823a, "Computed seq = " + c);
                    Log.d(f1823a, "blockid = " + property2);
                    if (!property4.equals(string)) {
                        Log.e(f1823a, "Hmac does not match");
                        ReplForm replForm = this.f1827a;
                        replForm.dispatchErrorOccurredEvent(replForm, f1823a, ErrorMessages.ERROR_REPL_SECURITY_ERROR, "Invalid HMAC");
                        return new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, "{\"status\" : \"BAD\", \"message\" : \"Security Error: Invalid MAC\"}");
                    }
                    int i3 = c;
                    if (i3 != i && i3 != i + 1) {
                        Log.e(f1823a, "Seq does not match");
                        ReplForm replForm2 = this.f1827a;
                        replForm2.dispatchErrorOccurredEvent(replForm2, f1823a, ErrorMessages.ERROR_REPL_SECURITY_ERROR, "Invalid Seq");
                        return new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, "{\"status\" : \"BAD\", \"message\" : \"Security Error: Invalid Seq\"}");
                    }
                    int i4 = i + 1;
                    if (c == i4) {
                        Log.e(f1823a, "Seq Fixup Invoked");
                    }
                    c = i4;
                    String str7 = "(begin (require <com.google.youngandroid.runtime>) (process-repl-input " + property2 + " (begin " + property3 + " )))";
                    Log.d(f1823a, "To Eval: " + str7);
                    try {
                        if (property3.equals("#f")) {
                            Log.e(f1823a, "Skipping evaluation of #f");
                        } else {
                            this.f1828a.eval(str7);
                        }
                        response2 = new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, RetValManager.fetch(false));
                    } catch (Throwable th) {
                        Log.e(f1823a, "newblocks: Scheme Failure", th);
                        RetValManager.appendReturnValue(property2, "BAD", th.toString());
                        response2 = new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, RetValManager.fetch(false));
                    }
                    response2.addHeader("Access-Control-Allow-Origin", str6);
                    response2.addHeader("Access-Control-Allow-Headers", "origin, content-type");
                    response2.addHeader("Access-Control-Allow-Methods", "POST,OPTIONS,GET,HEAD,PUT");
                    response2.addHeader("Allow", "POST,OPTIONS,GET,HEAD,PUT");
                    return response2;
                } catch (Exception e) {
                    Log.e(f1823a, "Error working with hmac", e);
                    ReplForm replForm3 = this.f1827a;
                    replForm3.dispatchErrorOccurredEvent(replForm3, f1823a, ErrorMessages.ERROR_REPL_SECURITY_ERROR, "Exception working on HMAC");
                    return new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, NanoHTTPD.MIME_PLAINTEXT, "NOT");
                }
            }
            Log.e(f1823a, "No HMAC Key");
            ReplForm replForm4 = this.f1827a;
            replForm4.dispatchErrorOccurredEvent(replForm4, f1823a, ErrorMessages.ERROR_REPL_SECURITY_ERROR, "No HMAC Key");
            return new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, "{\"status\" : \"BAD\", \"message\" : \"Security Error: No HMAC Key\"}");
        }
        if (str.equals("/_values")) {
            NanoHTTPD.Response response5 = new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, RetValManager.fetch(true));
            response5.addHeader("Access-Control-Allow-Origin", "*");
            response5.addHeader("Access-Control-Allow-Headers", "origin, content-type");
            response5.addHeader("Access-Control-Allow-Methods", "POST,OPTIONS,GET,HEAD,PUT");
            response5.addHeader("Allow", "POST,OPTIONS,GET,HEAD,PUT");
            return response5;
        }
        if (str.equals("/_getversion")) {
            try {
                String packageName = this.f1827a.getPackageName();
                PackageInfo packageInfo = this.f1827a.getPackageManager().getPackageInfo(packageName, 0);
                String str8 = "Not Known";
                String installerPackageName = SdkLevel.getLevel() >= 5 ? EclairUtil.getInstallerPackageName(YaVersion.ACCEPTABLE_COMPANION_PACKAGE, this.f1827a) : "Not Known";
                String str9 = packageInfo.versionName;
                if (installerPackageName != null) {
                    str8 = installerPackageName;
                }
                response = new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, "{\"version\" : \"" + str9 + "\", \"fingerprint\" : \"" + Build.FINGERPRINT + "\", \"installer\" : \"" + str8 + "\", \"package\" : \"" + packageName + "\", \"fqcn\" : true }");
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
                response = new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, "{\"verison\" : \"Unknown\"");
            }
            response.addHeader("Access-Control-Allow-Origin", "*");
            response.addHeader("Access-Control-Allow-Headers", "origin, content-type");
            response.addHeader("Access-Control-Allow-Methods", "POST,OPTIONS,GET,HEAD,PUT");
            response.addHeader("Allow", "POST,OPTIONS,GET,HEAD,PUT");
            if (this.f1830a) {
                c = 1;
                this.f1826a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.util.AppInvHTTPD.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AppInvHTTPD.this.f1827a.clear();
                    }
                });
            }
            return response;
        }
        if (str.equals("/_extensions")) {
            return a(properties2);
        }
        if (str2.equals("PUT")) {
            String property5 = properties3.getProperty(FirebaseAnalytics.Param.CONTENT, null);
            if (property5 != null) {
                File file = new File(property5);
                String property6 = properties2.getProperty("filename", null);
                if (property6 == null || !(property6.startsWith("..") || property6.endsWith("..") || property6.indexOf("../") >= 0)) {
                    str3 = property6;
                } else {
                    Log.d(f1823a, " Ignoring invalid filename: " + property6);
                    str3 = null;
                }
                if (str3 != null) {
                    File file2 = new File(this.f1829a + "/" + str3);
                    File parentFile = file2.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    if (file.renameTo(file2)) {
                        boolValueOf = false;
                    } else {
                        boolValueOf = Boolean.valueOf(a(file, file2));
                        file.delete();
                    }
                } else {
                    file.delete();
                    Log.e(f1823a, "Received content without a file name!");
                    boolValueOf = true;
                }
            } else {
                Log.e(f1823a, "Received PUT without content.");
                boolValueOf = true;
            }
            if (boolValueOf.booleanValue()) {
                NanoHTTPD.Response response6 = new NanoHTTPD.Response(NanoHTTPD.HTTP_INTERNALERROR, NanoHTTPD.MIME_PLAINTEXT, "NOTOK");
                response6.addHeader("Access-Control-Allow-Origin", "*");
                response6.addHeader("Access-Control-Allow-Headers", "origin, content-type");
                response6.addHeader("Access-Control-Allow-Methods", "POST,OPTIONS,GET,HEAD,PUT");
                response6.addHeader("Allow", "POST,OPTIONS,GET,HEAD,PUT");
                return response6;
            }
            NanoHTTPD.Response response7 = new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, NanoHTTPD.MIME_PLAINTEXT, "OK");
            response7.addHeader("Access-Control-Allow-Origin", "*");
            response7.addHeader("Access-Control-Allow-Headers", "origin, content-type");
            response7.addHeader("Access-Control-Allow-Methods", "POST,OPTIONS,GET,HEAD,PUT");
            response7.addHeader("Allow", "POST,OPTIONS,GET,HEAD,PUT");
            return response7;
        }
        return serveFile(str, properties, this.f1829a, true);
    }

    private boolean a(File file, File file2) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[32768];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i > 0) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return false;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return true;
        }
    }

    private NanoHTTPD.Response a(Properties properties) {
        try {
            JSONArray jSONArray = new JSONArray(properties.getProperty("extensions", "[]"));
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (strOptString == null) {
                    return c("Invalid JSON content at index " + i);
                }
                arrayList.add(strOptString);
            }
            try {
                this.f1827a.loadComponents(arrayList);
                return a("OK");
            } catch (Exception e) {
                return a(e);
            }
        } catch (JSONException e2) {
            return a(e2);
        }
    }

    private void a() {
        ClassLoader contextClassLoader = Looper.getMainLooper().getThread().getContextClassLoader();
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread.getContextClassLoader() != contextClassLoader) {
            threadCurrentThread.setContextClassLoader(contextClassLoader);
        }
    }

    private NanoHTTPD.Response a(String str) {
        return a(new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, NanoHTTPD.MIME_PLAINTEXT, str));
    }

    private NanoHTTPD.Response b(String str) {
        return a(new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, str));
    }

    private NanoHTTPD.Response c(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, "BAD");
            jSONObject.put(OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE, str);
        } catch (JSONException e) {
            Log.wtf(f1823a, "Unable to write basic JSON content", e);
        }
        return a(new NanoHTTPD.Response(NanoHTTPD.HTTP_OK, f1825b, jSONObject.toString()));
    }

    private NanoHTTPD.Response a(Throwable th) {
        return c(th.toString());
    }

    private NanoHTTPD.Response a(NanoHTTPD.Response response) {
        response.addHeader("Access-Control-Allow-Origin", "*");
        response.addHeader("Access-Control-Allow-Headers", "origin, content-type");
        response.addHeader("Access-Control-Allow-Methods", "POST,OPTIONS,GET,HEAD,PUT");
        response.addHeader("Allow", "POST,OPTIONS,GET,HEAD,PUT");
        return response;
    }

    public static void setHmacKey(String str) {
        f1824a = str.getBytes();
        c = 1;
    }

    public void resetSeq() {
        c = 1;
    }
}
