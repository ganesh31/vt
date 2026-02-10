package com.google.appinventor.components.runtime.util;

import android.util.Log;
import com.google.appinventor.components.runtime.repackaged.org.json.HTTP;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.Vector;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.jsoup.helper.HttpConnection;

/* loaded from: classes.dex */
public class NanoHTTPD {
    public static final String HTTP_BADREQUEST = "400 Bad Request";
    public static final String HTTP_FORBIDDEN = "403 Forbidden";
    public static final String HTTP_INTERNALERROR = "500 Internal Server Error";
    public static final String HTTP_NOTFOUND = "404 Not Found";
    public static final String HTTP_NOTIMPLEMENTED = "501 Not Implemented";
    public static final String HTTP_NOTMODIFIED = "304 Not Modified";
    public static final String HTTP_OK = "200 OK";
    public static final String HTTP_PARTIALCONTENT = "206 Partial Content";
    public static final String HTTP_RANGE_NOT_SATISFIABLE = "416 Requested Range Not Satisfiable";
    public static final String HTTP_REDIRECT = "301 Moved Permanently";
    public static final String MIME_DEFAULT_BINARY = "application/octet-stream";
    public static final String MIME_HTML = "text/html";
    public static final String MIME_PLAINTEXT = "text/plain";
    public static final String MIME_XML = "text/xml";
    private static final int a = 262144;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1947a = "AppInvHTTPD";

    /* renamed from: a, reason: collision with other field name */
    private static SimpleDateFormat f1948a = null;

    /* renamed from: a, reason: collision with other field name */
    private static Hashtable f1949a = new Hashtable();
    private static final String b = "Copyright (C) 2001,2005-2011 by Jarno Elonen <elonen@iki.fi>\nand Copyright (C) 2010 by Konstantinos Togias <info@ktogias.gr>\n\nRedistribution and use in source and binary forms, with or without\nmodification, are permitted provided that the following conditions\nare met:\n\nRedistributions of source code must retain the above copyright notice,\nthis list of conditions and the following disclaimer. Redistributions in\nbinary form must reproduce the above copyright notice, this list of\nconditions and the following disclaimer in the documentation and/or other\nmaterials provided with the distribution. The name of the author may not\nbe used to endorse or promote products derived from this software without\nspecific prior written permission. \n \nTHIS SOFTWARE IS PROVIDED BY THE AUTHOR ``AS IS'' AND ANY EXPRESS OR\nIMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES\nOF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED.\nIN NO EVENT SHALL THE AUTHOR BE LIABLE FOR ANY DIRECT, INDIRECT,\nINCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT\nNOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,\nDATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY\nTHEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT\n(INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE\nOF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.";
    private static int c;
    protected static PrintStream myErr;
    protected static PrintStream myOut;

    /* renamed from: a, reason: collision with other field name */
    private File f1950a;

    /* renamed from: a, reason: collision with other field name */
    private Thread f1951a;

    /* renamed from: a, reason: collision with other field name */
    private final ServerSocket f1952a;

    /* renamed from: a, reason: collision with other field name */
    private ThreadPoolExecutor f1953a = new ThreadPoolExecutor(2, 10, 5, TimeUnit.SECONDS, new SynchronousQueue(), new b());

    /* renamed from: b, reason: collision with other field name */
    private int f1954b;

    public Response serve(String str, String str2, Properties properties, Properties properties2, Properties properties3, Socket socket) {
        myOut.println(str2 + " '" + str + "' ");
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String str3 = (String) enumerationPropertyNames.nextElement();
            myOut.println("  HDR: '" + str3 + "' = '" + properties.getProperty(str3) + "'");
        }
        Enumeration<?> enumerationPropertyNames2 = properties2.propertyNames();
        while (enumerationPropertyNames2.hasMoreElements()) {
            String str4 = (String) enumerationPropertyNames2.nextElement();
            myOut.println("  PRM: '" + str4 + "' = '" + properties2.getProperty(str4) + "'");
        }
        Enumeration<?> enumerationPropertyNames3 = properties3.propertyNames();
        while (enumerationPropertyNames3.hasMoreElements()) {
            String str5 = (String) enumerationPropertyNames3.nextElement();
            myOut.println("  UPLOADED: '" + str5 + "' = '" + properties3.getProperty(str5) + "'");
        }
        return serveFile(str, properties, this.f1950a, true);
    }

    public class Response {
        public InputStream data;
        public Properties header;
        public String mimeType;
        public String status;

        public Response() {
            this.header = new Properties();
            this.status = NanoHTTPD.HTTP_OK;
        }

        public Response(String str, String str2, InputStream inputStream) {
            this.header = new Properties();
            this.status = str;
            this.mimeType = str2;
            this.data = inputStream;
        }

        public Response(String str, String str2, String str3) {
            this.header = new Properties();
            this.status = str;
            this.mimeType = str2;
            try {
                this.data = new ByteArrayInputStream(str3.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }

        public void addHeader(String str, String str2) {
            this.header.put(str, str2);
        }
    }

    public NanoHTTPD(int i, File file) throws IOException {
        this.f1954b = i;
        this.f1950a = file;
        this.f1952a = new ServerSocket(this.f1954b);
        Thread thread = new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.util.NanoHTTPD.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        NanoHTTPD.this.new a(NanoHTTPD.this.f1952a.accept());
                    } catch (IOException unused) {
                        return;
                    }
                }
            }
        });
        this.f1951a = thread;
        thread.setDaemon(true);
        this.f1951a.start();
    }

    public void stop() throws InterruptedException, IOException {
        try {
            this.f1952a.close();
            this.f1951a.join();
        } catch (IOException | InterruptedException unused) {
        }
    }

    public static void main(String[] strArr) throws NumberFormatException {
        myOut.println("NanoHTTPD 1.25 (C) 2001,2005-2011 Jarno Elonen and (C) 2010 Konstantinos Togias\n(Command line options: [-p port] [-d root-dir] [--licence])\n");
        File absoluteFile = new File(".").getAbsoluteFile();
        int i = 80;
        int i2 = 0;
        while (true) {
            if (i2 < strArr.length) {
                if (strArr[i2].equalsIgnoreCase("-p")) {
                    i = Integer.parseInt(strArr[i2 + 1]);
                } else if (strArr[i2].equalsIgnoreCase("-d")) {
                    absoluteFile = new File(strArr[i2 + 1]).getAbsoluteFile();
                } else if (strArr[i2].toLowerCase().endsWith("licence")) {
                    myOut.println("Copyright (C) 2001,2005-2011 by Jarno Elonen <elonen@iki.fi>\nand Copyright (C) 2010 by Konstantinos Togias <info@ktogias.gr>\n\nRedistribution and use in source and binary forms, with or without\nmodification, are permitted provided that the following conditions\nare met:\n\nRedistributions of source code must retain the above copyright notice,\nthis list of conditions and the following disclaimer. Redistributions in\nbinary form must reproduce the above copyright notice, this list of\nconditions and the following disclaimer in the documentation and/or other\nmaterials provided with the distribution. The name of the author may not\nbe used to endorse or promote products derived from this software without\nspecific prior written permission. \n \nTHIS SOFTWARE IS PROVIDED BY THE AUTHOR ``AS IS'' AND ANY EXPRESS OR\nIMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES\nOF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED.\nIN NO EVENT SHALL THE AUTHOR BE LIABLE FOR ANY DIRECT, INDIRECT,\nINCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT\nNOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,\nDATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY\nTHEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT\n(INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE\nOF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.\n");
                    break;
                }
                i2++;
            }
        }
        try {
            new NanoHTTPD(i, absoluteFile);
        } catch (IOException e) {
            myErr.println("Couldn't start server:\n" + e);
            System.exit(-1);
        }
        myOut.println("Now serving files in port " + i + " from \"" + absoluteFile + "\"");
        myOut.println("Hit Enter to stop.\n");
        try {
            System.in.read();
        } catch (Throwable unused) {
        }
    }

    private class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(new ThreadGroup("biggerstack"), runnable, "HTTPD Session", 262144L);
            thread.setDaemon(true);
            return thread;
        }
    }

    private class a implements Runnable {

        /* renamed from: a, reason: collision with other field name */
        private Socket f1956a;

        public a(Socket socket) {
            this.f1956a = socket;
            Log.d(NanoHTTPD.f1947a, "NanoHTTPD: getPoolSize() = " + NanoHTTPD.this.f1953a.getPoolSize());
            NanoHTTPD.this.f1953a.execute(this);
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            byte[] bArr;
            int i;
            long j;
            boolean z;
            OutputStream byteArrayOutputStream;
            int i2;
            byte[] bArr2;
            try {
                InputStream inputStream = this.f1956a.getInputStream();
                if (inputStream != null && (i = inputStream.read((bArr = new byte[8192]), 0, 8192)) > 0) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, i)));
                    Properties properties = new Properties();
                    Properties properties2 = new Properties();
                    Properties properties3 = new Properties();
                    Properties properties4 = new Properties();
                    a(bufferedReader, properties, properties2, properties3);
                    String property = properties.getProperty(FirebaseAnalytics.Param.METHOD);
                    String property2 = properties.getProperty("uri");
                    String property3 = properties3.getProperty("content-length");
                    if (property3 != null) {
                        try {
                            j = Integer.parseInt(property3);
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i) {
                            z = false;
                            break;
                        }
                        if (bArr[i3] == 13) {
                            i3++;
                            if (bArr[i3] == 10) {
                                i3++;
                                if (bArr[i3] == 13) {
                                    i3++;
                                    if (bArr[i3] == 10) {
                                        z = true;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                        i3++;
                    }
                    int i4 = i3 + 1;
                    if (property.equalsIgnoreCase("PUT")) {
                        File fileCreateTempFile = File.createTempFile("upload", "bin");
                        fileCreateTempFile.deleteOnExit();
                        OutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        properties4.put(FirebaseAnalytics.Param.CONTENT, fileCreateTempFile.getAbsolutePath());
                        byteArrayOutputStream = fileOutputStream;
                    } else {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    }
                    if (i4 < i) {
                        byteArrayOutputStream.write(bArr, i4, i - i4);
                    }
                    if (i4 < i) {
                        i2 = i;
                        j -= (i - i4) + 1;
                    } else {
                        i2 = i;
                        if (!z || j == Long.MAX_VALUE) {
                            j = 0;
                        }
                    }
                    int i5 = 512;
                    byte[] bArr3 = new byte[512];
                    while (i2 >= 0 && j > 0) {
                        int i6 = inputStream.read(bArr3, 0, i5);
                        byte[] bArr4 = bArr3;
                        j -= i6;
                        if (i6 > 0) {
                            bArr2 = bArr4;
                            byteArrayOutputStream.write(bArr2, 0, i6);
                        } else {
                            bArr2 = bArr4;
                        }
                        bArr3 = bArr2;
                        i2 = i6;
                        i5 = 512;
                    }
                    if (property.equalsIgnoreCase("POST")) {
                        byte[] byteArray = ((ByteArrayOutputStream) byteArrayOutputStream).toByteArray();
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(byteArray)));
                        StringTokenizer stringTokenizer = new StringTokenizer(properties3.getProperty("content-type"), "; ");
                        String str = "";
                        if ((stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : "").equalsIgnoreCase(HttpConnection.MULTIPART_FORM_DATA)) {
                            if (!stringTokenizer.hasMoreTokens()) {
                                a(NanoHTTPD.HTTP_BADREQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                            }
                            StringTokenizer stringTokenizer2 = new StringTokenizer(stringTokenizer.nextToken(), "=");
                            if (stringTokenizer2.countTokens() != 2) {
                                a(NanoHTTPD.HTTP_BADREQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary syntax error. Usage: GET /example/file.html");
                            }
                            stringTokenizer2.nextToken();
                            a(stringTokenizer2.nextToken(), byteArray, bufferedReader2, properties2, properties4);
                        } else {
                            char[] cArr = new char[512];
                            for (int i7 = bufferedReader2.read(cArr); i7 >= 0 && !str.endsWith(HTTP.CRLF); i7 = bufferedReader2.read(cArr)) {
                                str = str + String.valueOf(cArr, 0, i7);
                            }
                            a(str.trim(), properties2);
                        }
                        bufferedReader2.close();
                    } else if (property.equalsIgnoreCase("PUT ")) {
                        byteArrayOutputStream.close();
                    }
                    Response responseServe = NanoHTTPD.this.serve(property2, property, properties3, properties2, properties4, this.f1956a);
                    if (responseServe == null) {
                        a(NanoHTTPD.HTTP_INTERNALERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                    } else {
                        a(responseServe.status, responseServe.mimeType, responseServe.header, responseServe.data);
                    }
                    inputStream.close();
                }
            } catch (IOException e) {
                a(NanoHTTPD.HTTP_INTERNALERROR, "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
            } catch (Throwable unused2) {
            }
        }

        private void a(BufferedReader bufferedReader, Properties properties, Properties properties2, Properties properties3) throws InterruptedException, IOException {
            String strA;
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(line);
                if (!stringTokenizer.hasMoreTokens()) {
                    a(NanoHTTPD.HTTP_BADREQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                }
                properties.put(FirebaseAnalytics.Param.METHOD, stringTokenizer.nextToken());
                if (!stringTokenizer.hasMoreTokens()) {
                    a(NanoHTTPD.HTTP_BADREQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                }
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(63);
                if (iIndexOf >= 0) {
                    a(strNextToken.substring(iIndexOf + 1), properties2);
                    strA = a(strNextToken.substring(0, iIndexOf));
                } else {
                    strA = a(strNextToken);
                }
                if (stringTokenizer.hasMoreTokens()) {
                    String line2 = bufferedReader.readLine();
                    while (line2 != null && line2.trim().length() > 0) {
                        int iIndexOf2 = line2.indexOf(58);
                        if (iIndexOf2 >= 0) {
                            properties3.put(line2.substring(0, iIndexOf2).trim().toLowerCase(), line2.substring(iIndexOf2 + 1).trim());
                        }
                        line2 = bufferedReader.readLine();
                    }
                }
                properties.put("uri", strA);
            } catch (IOException e) {
                a(NanoHTTPD.HTTP_INTERNALERROR, "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
            }
        }

        private void a(String str, byte[] bArr, BufferedReader bufferedReader, Properties properties, Properties properties2) throws InterruptedException, IOException {
            String line;
            Properties properties3;
            try {
                int[] boundaryPositions = getBoundaryPositions(bArr, str.getBytes());
                int i = 1;
                for (String line2 = bufferedReader.readLine(); line2 != null; line2 = line) {
                    if (line2.indexOf(str) == -1) {
                        a(NanoHTTPD.HTTP_BADREQUEST, "BAD REQUEST: Content type is multipart/form-data but next chunk does not start with boundary. Usage: GET /example/file.html");
                    }
                    i++;
                    Properties properties4 = new Properties();
                    line = bufferedReader.readLine();
                    while (line != null && line.trim().length() > 0) {
                        int iIndexOf = line.indexOf(58);
                        if (iIndexOf != -1) {
                            properties4.put(line.substring(0, iIndexOf).trim().toLowerCase(), line.substring(iIndexOf + 1).trim());
                        }
                        line = bufferedReader.readLine();
                    }
                    if (line != null) {
                        String property = properties4.getProperty("content-disposition");
                        if (property == null) {
                            a(NanoHTTPD.HTTP_BADREQUEST, "BAD REQUEST: Content type is multipart/form-data but no content-disposition info found. Usage: GET /example/file.html");
                        }
                        StringTokenizer stringTokenizer = new StringTokenizer(property, "; ");
                        Properties properties5 = new Properties();
                        while (stringTokenizer.hasMoreTokens()) {
                            String strNextToken = stringTokenizer.nextToken();
                            int iIndexOf2 = strNextToken.indexOf(61);
                            if (iIndexOf2 != -1) {
                                properties5.put(strNextToken.substring(0, iIndexOf2).trim().toLowerCase(), strNextToken.substring(iIndexOf2 + 1).trim());
                            }
                        }
                        String property2 = properties5.getProperty("name");
                        String strSubstring = property2.substring(1, property2.length() - 1);
                        String strSubstring2 = "";
                        if (properties4.getProperty("content-type") == null) {
                            while (line != null && line.indexOf(str) == -1) {
                                line = bufferedReader.readLine();
                                if (line != null) {
                                    int iIndexOf3 = line.indexOf(str);
                                    strSubstring2 = iIndexOf3 == -1 ? strSubstring2 + line : strSubstring2 + line.substring(0, iIndexOf3 - 2);
                                }
                            }
                            properties3 = properties;
                        } else {
                            if (i > boundaryPositions.length) {
                                a(NanoHTTPD.HTTP_INTERNALERROR, "Error processing request");
                            }
                            properties2.put(strSubstring, a(bArr, a(bArr, boundaryPositions[i - 2]), (boundaryPositions[i - 1] - r5) - 4));
                            String property3 = properties5.getProperty("filename");
                            strSubstring2 = property3.substring(1, property3.length() - 1);
                            do {
                                line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                            } while (line.indexOf(str) == -1);
                            properties3 = properties;
                        }
                        properties3.put(strSubstring, strSubstring2);
                    }
                }
            } catch (IOException e) {
                a(NanoHTTPD.HTTP_INTERNALERROR, "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
            }
        }

        public int[] getBoundaryPositions(byte[] bArr, byte[] bArr2) {
            Vector vector = new Vector();
            int i = 0;
            int i2 = 0;
            int i3 = -1;
            while (i < bArr.length) {
                if (bArr[i] == bArr2[i2]) {
                    if (i2 == 0) {
                        i3 = i;
                    }
                    i2++;
                    if (i2 == bArr2.length) {
                        vector.addElement(new Integer(i3));
                    } else {
                        i++;
                    }
                } else {
                    i -= i2;
                }
                i2 = 0;
                i3 = -1;
                i++;
            }
            int size = vector.size();
            int[] iArr = new int[size];
            for (int i4 = 0; i4 < size; i4++) {
                iArr[i4] = ((Integer) vector.elementAt(i4)).intValue();
            }
            return iArr;
        }

        private String a(byte[] bArr, int i, int i2) throws IOException {
            if (i2 <= 0) {
                return "";
            }
            try {
                File fileCreateTempFile = File.createTempFile("NanoHTTPD", "", new File(System.getProperty("java.io.tmpdir")));
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                fileOutputStream.write(bArr, i, i2);
                fileOutputStream.close();
                return fileCreateTempFile.getAbsolutePath();
            } catch (Exception e) {
                NanoHTTPD.myErr.println("Error: " + e.getMessage());
                return "";
            }
        }

        private int a(byte[] bArr, int i) {
            while (i < bArr.length) {
                if (bArr[i] == 13) {
                    i++;
                    if (bArr[i] == 10) {
                        i++;
                        if (bArr[i] == 13) {
                            i++;
                            if (bArr[i] == 10) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                i++;
            }
            return i + 1;
        }

        private String a(String str) throws InterruptedException, IOException {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                int i = 0;
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '%') {
                        stringBuffer.append((char) Integer.parseInt(str.substring(i + 1, i + 3), 16));
                        i += 2;
                    } else if (cCharAt == '+') {
                        stringBuffer.append(' ');
                    } else {
                        stringBuffer.append(cCharAt);
                    }
                    i++;
                }
                return stringBuffer.toString();
            } catch (Exception unused) {
                a(NanoHTTPD.HTTP_BADREQUEST, "BAD REQUEST: Bad percent-encoding.");
                return null;
            }
        }

        private void a(String str, Properties properties) throws InterruptedException {
            if (str == null) {
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf >= 0) {
                    properties.put(a(strNextToken.substring(0, iIndexOf)).trim(), a(strNextToken.substring(iIndexOf + 1)));
                }
            }
        }

        private void a(String str, String str2) throws InterruptedException, IOException {
            a(str, NanoHTTPD.MIME_PLAINTEXT, (Properties) null, new ByteArrayInputStream(str2.getBytes()));
            throw new InterruptedException();
        }

        private void a(String str, String str2, Properties properties, InputStream inputStream) throws IOException {
            try {
                try {
                    if (str == null) {
                        throw new Error("sendResponse(): Status can't be null.");
                    }
                    OutputStream outputStream = this.f1956a.getOutputStream();
                    PrintWriter printWriter = new PrintWriter(outputStream);
                    printWriter.print("HTTP/1.0 " + str + " \r\n");
                    if (str2 != null) {
                        printWriter.print("Content-Type: " + str2 + HTTP.CRLF);
                    }
                    if (properties == null || properties.getProperty("Date") == null) {
                        printWriter.print("Date: " + NanoHTTPD.f1948a.format(new Date()) + HTTP.CRLF);
                    }
                    if (properties != null) {
                        Enumeration enumerationKeys = properties.keys();
                        while (enumerationKeys.hasMoreElements()) {
                            String str3 = (String) enumerationKeys.nextElement();
                            printWriter.print(str3 + ": " + properties.getProperty(str3) + HTTP.CRLF);
                        }
                    }
                    printWriter.print(HTTP.CRLF);
                    printWriter.flush();
                    if (inputStream != null) {
                        int iAvailable = inputStream.available();
                        byte[] bArr = new byte[NanoHTTPD.c];
                        while (iAvailable > 0) {
                            int i = inputStream.read(bArr, 0, iAvailable > NanoHTTPD.c ? NanoHTTPD.c : iAvailable);
                            if (i <= 0) {
                                break;
                            }
                            outputStream.write(bArr, 0, i);
                            iAvailable -= i;
                        }
                    }
                    outputStream.flush();
                    outputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Throwable unused) {
                }
            } catch (IOException unused2) {
                this.f1956a.close();
            }
        }
    }

    private String a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, "/ ", true);
        String str2 = "";
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals("/")) {
                str2 = str2 + "/";
            } else if (strNextToken.equals(" ")) {
                str2 = str2 + "%20";
            } else {
                str2 = str2 + URLEncoder.encode(strNextToken);
            }
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0418 A[Catch: IOException -> 0x0454, TryCatch #1 {IOException -> 0x0454, blocks: (B:111:0x03c8, B:112:0x0418, B:114:0x0427, B:115:0x042f), top: B:128:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0427 A[Catch: IOException -> 0x0454, TryCatch #1 {IOException -> 0x0454, blocks: (B:111:0x03c8, B:112:0x0418, B:114:0x0427, B:115:0x042f), top: B:128:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x042f A[Catch: IOException -> 0x0454, TRY_LEAVE, TryCatch #1 {IOException -> 0x0454, blocks: (B:111:0x03c8, B:112:0x0418, B:114:0x0427, B:115:0x042f), top: B:128:0x0379 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x045e A[PHI: r4
      0x045e: PHI (r4v29 com.google.appinventor.components.runtime.util.NanoHTTPD$Response) = 
      (r4v6 com.google.appinventor.components.runtime.util.NanoHTTPD$Response)
      (r4v17 com.google.appinventor.components.runtime.util.NanoHTTPD$Response)
      (r4v26 com.google.appinventor.components.runtime.util.NanoHTTPD$Response)
     binds: [B:75:0x02e8, B:127:0x045e, B:102:0x0387] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.appinventor.components.runtime.util.NanoHTTPD.Response serveFile(java.lang.String r30, java.util.Properties r31, java.io.File r32, boolean r33) throws java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1127
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.appinventor.components.runtime.util.NanoHTTPD.serveFile(java.lang.String, java.util.Properties, java.io.File, boolean):com.google.appinventor.components.runtime.util.NanoHTTPD$Response");
    }

    static {
        StringTokenizer stringTokenizer = new StringTokenizer("css            text/css htm            text/html html           text/html xml            text/xml txt            text/plain asc            text/plain gif            image/gif jpg            image/jpeg jpeg           image/jpeg png            image/png mp3            audio/mpeg m3u            audio/mpeg-url mp4            video/mp4 ogv            video/ogg flv            video/x-flv mov            video/quicktime swf            application/x-shockwave-flash js                     application/javascript pdf            application/pdf doc            application/msword ogg            application/x-ogg zip            application/octet-stream exe            application/octet-stream class          application/octet-stream ");
        while (stringTokenizer.hasMoreTokens()) {
            f1949a.put(stringTokenizer.nextToken(), stringTokenizer.nextToken());
        }
        c = 16384;
        myOut = System.out;
        myErr = System.err;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        f1948a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
    }
}
