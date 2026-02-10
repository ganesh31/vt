package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.HtmlEntities;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.collect.Lists;
import com.google.appinventor.components.runtime.collect.Maps;
import com.google.appinventor.components.runtime.errors.DispatchableError;
import com.google.appinventor.components.runtime.errors.IllegalArgumentError;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.errors.RequestTimeoutException;
import com.google.appinventor.components.runtime.repackaged.org.json.XML;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import com.google.appinventor.components.runtime.util.BulkPermissionRequest;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FileUtil;
import com.google.appinventor.components.runtime.util.GingerbreadUtil;
import com.google.appinventor.components.runtime.util.JsonUtil;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.NanoHTTPD;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.appinventor.components.runtime.util.XmlParser;
import com.google.appinventor.components.runtime.util.YailDictionary;
import com.google.appinventor.components.runtime.util.YailList;
import com.onesignal.OSInAppMessageContentKt;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.CookieHandler;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.json.JSONException;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

@SimpleObject
@UsesPermissions({"android.permission.INTERNET"})
@DesignerComponent(category = ComponentCategory.CONNECTIVITY, description = "Non-visible component that provides functions for HTTP GET, POST, PUT, and DELETE requests.", iconName = "images/web.png", nonVisible = true, version = 8)
@UsesLibraries(libraries = "json.jar")
/* loaded from: classes.dex */
public class Web extends AndroidNonvisibleComponent implements Component {
    private static final String a = "Web";

    /* renamed from: a, reason: collision with other field name */
    private static final java.util.Map<String, String> f1740a;

    /* renamed from: a, reason: collision with other field name */
    private int f1741a;

    /* renamed from: a, reason: collision with other field name */
    private final Activity f1742a;

    /* renamed from: a, reason: collision with other field name */
    private YailList f1743a;

    /* renamed from: a, reason: collision with other field name */
    private final CookieHandler f1744a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1745a;
    private String b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1746b;
    private String c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1747c;
    private boolean d;

    private static class c extends Exception {
        final int a;
        final int b;

        c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    static class a extends Exception {
        final int a;
        final int b;

        a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    private static class b {
        final int a;

        /* renamed from: a, reason: collision with other field name */
        final String f1770a;

        /* renamed from: a, reason: collision with other field name */
        final URL f1771a;

        /* renamed from: a, reason: collision with other field name */
        final java.util.Map<String, List<String>> f1772a;

        /* renamed from: a, reason: collision with other field name */
        final boolean f1773a;
        final String b;

        /* renamed from: b, reason: collision with other field name */
        final java.util.Map<String, List<String>> f1774b;

        /* renamed from: b, reason: collision with other field name */
        final boolean f1775b;

        b(Web web) throws IOException, c {
            java.util.Map<String, List<String>> map;
            this.f1770a = web.b;
            this.f1771a = new URL(this.f1770a);
            this.f1773a = web.f1745a;
            this.f1775b = web.f1746b;
            this.b = web.c;
            this.a = web.f1741a;
            this.f1772a = Web.b(web.f1743a);
            if (!this.f1773a || web.f1744a == null) {
                map = null;
            } else {
                try {
                    map = web.f1744a.get(this.f1771a.toURI(), this.f1772a);
                } catch (IOException | URISyntaxException unused) {
                }
            }
            this.f1774b = map;
        }
    }

    static {
        HashMap mapNewHashMap = Maps.newHashMap();
        f1740a = mapNewHashMap;
        mapNewHashMap.put("application/pdf", "pdf");
        f1740a.put("application/zip", "zip");
        f1740a.put("audio/mpeg", "mpeg");
        f1740a.put("audio/mp3", "mp3");
        f1740a.put("audio/mp4", "mp4");
        f1740a.put("image/gif", "gif");
        f1740a.put("image/jpeg", "jpg");
        f1740a.put("image/png", "png");
        f1740a.put("image/tiff", "tiff");
        f1740a.put(NanoHTTPD.MIME_PLAINTEXT, "txt");
        f1740a.put(NanoHTTPD.MIME_HTML, OSInAppMessageContentKt.HTML);
        f1740a.put(NanoHTTPD.MIME_XML, "xml");
    }

    public Web(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.b = "";
        this.f1743a = new YailList();
        this.c = "";
        this.f1741a = 0;
        this.f1747c = false;
        this.d = false;
        this.f1742a = componentContainer.$context();
        this.f1744a = SdkLevel.getLevel() >= 9 ? GingerbreadUtil.newCookieManager() : null;
    }

    protected Web() {
        super(null);
        this.b = "";
        this.f1743a = new YailList();
        this.c = "";
        this.f1741a = 0;
        this.f1747c = false;
        this.d = false;
        this.f1742a = null;
        this.f1744a = null;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The URL for the web request.")
    public String Url() {
        return this.b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Url(String str) {
        this.b = str;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The request headers, as a list of two-element sublists. The first element of each sublist represents the request header field name. The second element of each sublist represents the request header field values, either a single value or a list containing multiple values.")
    public YailList RequestHeaders() {
        return this.f1743a;
    }

    @SimpleProperty
    public void RequestHeaders(YailList yailList) {
        try {
            b(yailList);
            this.f1743a = yailList;
        } catch (c e) {
            this.form.dispatchErrorOccurredEvent(this, "RequestHeaders", e.a, Integer.valueOf(e.b));
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the cookies from a response should be saved and used in subsequent requests. Cookies are only supported on Android version 2.3 or greater.")
    public boolean AllowCookies() {
        return this.f1745a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "false", editorType = "boolean")
    public void AllowCookies(boolean z) {
        this.f1745a = z;
        if (z && this.f1744a == null) {
            this.form.dispatchErrorOccurredEvent(this, "AllowCookies", 4, new Object[0]);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the response should be saved in a file.")
    public boolean SaveResponse() {
        return this.f1746b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "false", editorType = "boolean")
    public void SaveResponse(boolean z) {
        this.f1746b = z;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The name of the file where the response should be saved. If SaveResponse is true and ResponseFileName is empty, then a new file name will be generated.")
    public String ResponseFileName() {
        return this.c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void ResponseFileName(String str) {
        this.c = str;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The number of milliseconds that a web request will wait for a response before giving up. If set to 0, then there is no time limit on how long the request will wait.")
    public int Timeout() {
        return this.f1741a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void Timeout(int i) {
        if (i < 0) {
            throw new IllegalArgumentError("Web Timeout must be a non-negative integer.");
        }
        this.f1741a = i;
    }

    @SimpleFunction(description = "Clears all cookies for this Web component.")
    public void ClearCookies() {
        CookieHandler cookieHandler = this.f1744a;
        if (cookieHandler != null) {
            GingerbreadUtil.clearCookies(cookieHandler);
        } else {
            this.form.dispatchErrorOccurredEvent(this, "ClearCookies", 4, new Object[0]);
        }
    }

    @SimpleFunction
    public void Get() {
        final b bVarA = a("Get");
        if (bVarA == null) {
            return;
        }
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.1
            @Override // java.lang.Runnable
            public void run() {
                Web.this.a(bVarA, null, null, "GET", "Get");
            }
        });
    }

    @SimpleFunction(description = "Performs an HTTP POST request using the Url property and the specified text.\nThe characters of the text are encoded using UTF-8 encoding.\nIf the SaveResponse property is true, the response will be saved in a file and the GotFile event will be triggered. The responseFileName property can be used to specify the name of the file.\nIf the SaveResponse property is false, the GotText event will be triggered.")
    public void PostText(String str) {
        a(str, "UTF-8", "PostText", "POST");
    }

    @SimpleFunction(description = "Performs an HTTP POST request using the Url property and the specified text.\nThe characters of the text are encoded using the given encoding.\nIf the SaveResponse property is true, the response will be saved in a file and the GotFile event will be triggered. The ResponseFileName property can be used to specify the name of the file.\nIf the SaveResponse property is false, the GotText event will be triggered.")
    public void PostTextWithEncoding(String str, String str2) {
        a(str, str2, "PostTextWithEncoding", "POST");
    }

    @SimpleFunction(description = "Performs an HTTP POST request using the Url property and data from the specified file.\nIf the SaveResponse property is true, the response will be saved in a file and the GotFile event will be triggered. The ResponseFileName property can be used to specify the name of the file.\nIf the SaveResponse property is false, the GotText event will be triggered.")
    public void PostFile(final String str) {
        final b bVarA = a("PostFile");
        if (bVarA == null) {
            return;
        }
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.3
            @Override // java.lang.Runnable
            public void run() {
                Web.this.a(bVarA, null, str, "POST", "PostFile");
            }
        });
    }

    @SimpleFunction(description = "Performs an HTTP PATCH request using the Url property and the specified text.<br>The characters of the text are encoded using UTF-8 encoding.<br>If the SaveResponse property is true, the response will be saved in a file and the GotFile event will be triggered. The responseFileName property can be used to specify the name of the file.<br>If the SaveResponse property is false, the GotText event will be triggered.")
    public void PatchText(String str) {
        a(str, "UTF-8", "PatchText", "PATCH");
    }

    @SimpleFunction(description = "Performs an HTTP PATCH request using the Url property and the specified text.<br>The characters of the text are encoded using the given encoding.<br>If the SaveResponse property is true, the response will be saved in a file and the GotFile event will be triggered. The ResponseFileName property can be used to specify the name of the file.<br>If the SaveResponse property is false, the GotText event will be triggered.")
    public void PatchTextWithEncoding(String str, String str2) {
        a(str, str2, "PatchTextWithEncoding", "PATCH");
    }

    @SimpleFunction(description = "Performs an HTTP PATCH request using the Url property and data from the specified file.<br>If the SaveResponse property is true, the response will be saved in a file and the GotFile event will be triggered. The ResponseFileName property can be used to specify the name of the file.<br>If the SaveResponse property is false, the GotText event will be triggered.")
    public void PatchFile(final String str) {
        final b bVarA = a("PatchFile");
        if (bVarA == null) {
            return;
        }
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.4
            @Override // java.lang.Runnable
            public void run() {
                Web.this.a(bVarA, null, str, "PATCH", "PatchFile");
            }
        });
    }

    @SimpleFunction(description = "Performs an HTTP PUT request using the Url property and the specified text.<br>The characters of the text are encoded using UTF-8 encoding.<br>If the SaveResponse property is true, the response will be saved in a file and the GotFile event will be triggered. The responseFileName property can be used to specify the name of the file.<br>If the SaveResponse property is false, the GotText event will be triggered.")
    public void PutText(String str) {
        a(str, "UTF-8", "PutText", "PUT");
    }

    @SimpleFunction(description = "Performs an HTTP PUT request using the Url property and the specified text.<br>The characters of the text are encoded using the given encoding.<br>If the SaveResponse property is true, the response will be saved in a file and the GotFile event will be triggered. The ResponseFileName property can be used to specify the name of the file.<br>If the SaveResponse property is false, the GotText event will be triggered.")
    public void PutTextWithEncoding(String str, String str2) {
        a(str, str2, "PutTextWithEncoding", "PUT");
    }

    @SimpleFunction(description = "Performs an HTTP PUT request using the Url property and data from the specified file.<br>If the SaveResponse property is true, the response will be saved in a file and the GotFile event will be triggered. The ResponseFileName property can be used to specify the name of the file.<br>If the SaveResponse property is false, the GotText event will be triggered.")
    public void PutFile(final String str) {
        final b bVarA = a("PutFile");
        if (bVarA == null) {
            return;
        }
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.5
            @Override // java.lang.Runnable
            public void run() {
                Web.this.a(bVarA, null, str, "PUT", "PutFile");
            }
        });
    }

    @SimpleFunction
    public void Delete() {
        final b bVarA = a("Delete");
        if (bVarA == null) {
            return;
        }
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.6
            @Override // java.lang.Runnable
            public void run() {
                Web.this.a(bVarA, null, null, "DELETE", "Delete");
            }
        });
    }

    private void a(final String str, final String str2, final String str3, final String str4) {
        final b bVarA = a(str3);
        if (bVarA == null) {
            return;
        }
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.7
            @Override // java.lang.Runnable
            public void run() throws UnsupportedEncodingException {
                byte[] bytes;
                try {
                    if (str2 == null || str2.length() == 0) {
                        bytes = str.getBytes("UTF-8");
                    } else {
                        bytes = str.getBytes(str2);
                    }
                    Web.this.a(bVarA, bytes, null, str4, str3);
                } catch (UnsupportedEncodingException unused) {
                    Web.this.form.dispatchErrorOccurredEvent(Web.this, str3, ErrorMessages.ERROR_WEB_UNSUPPORTED_ENCODING, str2);
                }
            }
        });
    }

    @SimpleEvent
    public void GotText(String str, int i, String str2, String str3) {
        EventDispatcher.dispatchEvent(this, "GotText", str, Integer.valueOf(i), str2, str3);
    }

    @SimpleEvent
    public void GotFile(String str, int i, String str2, String str3) {
        EventDispatcher.dispatchEvent(this, "GotFile", str, Integer.valueOf(i), str2, str3);
    }

    @SimpleEvent
    public void TimedOut(String str) {
        EventDispatcher.dispatchEvent(this, "TimedOut", str);
    }

    @SimpleFunction
    public String BuildRequestData(YailList yailList) {
        try {
            return m235a(yailList);
        } catch (a e) {
            this.form.dispatchErrorOccurredEvent(this, "BuildRequestData", e.a, Integer.valueOf(e.b));
            return "";
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    String m235a(YailList yailList) throws a {
        StringBuilder sb = new StringBuilder();
        String str = "";
        int i = 0;
        while (i < yailList.size()) {
            Object object = yailList.getObject(i);
            if (object instanceof YailList) {
                YailList yailList2 = (YailList) object;
                if (yailList2.size() == 2) {
                    String string = yailList2.getObject(0).toString();
                    String string2 = yailList2.getObject(1).toString();
                    sb.append(str);
                    sb.append(UriEncode(string));
                    sb.append('=');
                    sb.append(UriEncode(string2));
                    i++;
                    str = "&";
                } else {
                    throw new a(ErrorMessages.ERROR_WEB_BUILD_REQUEST_DATA_NOT_TWO_ELEMENTS, i + 1);
                }
            } else {
                throw new a(ErrorMessages.ERROR_WEB_BUILD_REQUEST_DATA_NOT_LIST, i + 1);
            }
        }
        return sb.toString();
    }

    @SimpleFunction
    public String UriEncode(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            Log.e(a, "UTF-8 is unsupported?", e);
            return "";
        }
    }

    @SimpleFunction
    public String UriDecode(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            Log.e(a, "UTF-8 is unsupported?", e);
            return "";
        }
    }

    @SimpleFunction
    public Object JsonTextDecode(String str) {
        try {
            return a(str, false);
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "JsonTextDecode", ErrorMessages.ERROR_WEB_JSON_TEXT_DECODE_FAILED, str);
            return "";
        }
    }

    @SimpleFunction
    public Object JsonTextDecodeWithDictionaries(String str) {
        try {
            return a(str, true);
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "JsonTextDecodeWithDictionaries", ErrorMessages.ERROR_WEB_JSON_TEXT_DECODE_FAILED, str);
            return "";
        }
    }

    static Object a(String str, boolean z) throws IllegalArgumentException {
        try {
            return JsonUtil.getObjectFromJson(str, z);
        } catch (JSONException unused) {
            throw new IllegalArgumentException("jsonText is not a legal JSON value");
        }
    }

    @Deprecated
    /* renamed from: a, reason: collision with other method in class */
    static Object m228a(String str) throws IllegalArgumentException {
        return a(str, false);
    }

    @SimpleFunction
    public String JsonObjectEncode(Object obj) {
        try {
            return JsonUtil.encodeJsonObject(obj);
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "JsonObjectEncode", ErrorMessages.ERROR_WEB_JSON_TEXT_ENCODE_FAILED, obj);
            return "";
        }
    }

    @SimpleFunction(description = "Decodes the given XML into a set of nested dictionaries that capture the structure and data contained in the XML. See the help for more details.")
    public Object XMLTextDecodeAsDictionary(String str) throws ParserConfigurationException, SAXException, IOException {
        try {
            XmlParser xmlParser = new XmlParser();
            SAXParser sAXParserNewSAXParser = SAXParserFactory.newInstance().newSAXParser();
            InputSource inputSource = new InputSource(new StringReader(str));
            inputSource.setEncoding("UTF-8");
            sAXParserNewSAXParser.parse(inputSource, xmlParser);
            return xmlParser.getRoot();
        } catch (Exception e) {
            Log.e(a, e.getMessage());
            this.form.dispatchErrorOccurredEvent(this, "XMLTextDecodeAsDictionary", ErrorMessages.ERROR_WEB_JSON_TEXT_DECODE_FAILED, e.getMessage());
            return new YailDictionary();
        }
    }

    @SimpleFunction(description = "Decodes the given XML string to produce a dictionary structure. See the App Inventor documentation on \"Other topics, notes, and details\" for information.")
    public Object XMLTextDecode(String str) {
        try {
            return JsonTextDecode(XML.toJSONObject(str).toString());
        } catch (com.google.appinventor.components.runtime.repackaged.org.json.JSONException e) {
            Log.e(a, e.getMessage());
            this.form.dispatchErrorOccurredEvent(this, "XMLTextDecode", ErrorMessages.ERROR_WEB_JSON_TEXT_DECODE_FAILED, e.getMessage());
            return YailList.makeEmptyList();
        }
    }

    @SimpleFunction(description = "Decodes the given HTML text value. HTML character entities such as `&`, `<`, `>`, `'`, and `\"` are changed to &, <, >, ', and \". Entities such as &#xhhhh, and &#nnnn are changed to the appropriate characters.")
    public String HtmlTextDecode(String str) {
        try {
            return HtmlEntities.decodeHtmlText(str);
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "HtmlTextDecode", ErrorMessages.ERROR_WEB_HTML_TEXT_DECODE_FAILED, str);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final b bVar, final byte[] bArr, final String str, final String str2, final String str3) {
        int i;
        String[] strArr;
        final ArrayList arrayList = new ArrayList();
        if (str != null && FileUtil.needsPermission(this.form, str) && !this.f1747c) {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        if (this.f1746b && FileUtil.needsPermission(this.form, FileUtil.resolveFileName(this.form, bVar.b, this.form.DefaultFileScope())) && !this.d) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (arrayList.size() > 0 && !this.f1747c) {
            this.form.askPermission(new BulkPermissionRequest(this, str3, (String[]) arrayList.toArray(new String[0])) { // from class: com.google.appinventor.components.runtime.Web.8
                @Override // com.google.appinventor.components.runtime.util.BulkPermissionRequest
                public void onGranted() {
                    if (arrayList.contains("android.permission.READ_EXTERNAL_STORAGE")) {
                        this.f1747c = true;
                    }
                    if (arrayList.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                        this.d = true;
                    }
                    AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            this.a(bVar, bArr, str, str2, str3);
                        }
                    });
                }
            });
            return;
        }
        try {
            HttpURLConnection httpURLConnectionA = a(bVar, str2);
            if (httpURLConnectionA != null) {
                try {
                    try {
                        if (bArr != null) {
                            a(httpURLConnectionA, bArr);
                        } else if (str != null) {
                            a(httpURLConnectionA, str);
                        }
                        final int responseCode = httpURLConnectionA.getResponseCode();
                        final String strM230a = m230a(httpURLConnectionA);
                        m232a(httpURLConnectionA);
                        if (this.f1746b) {
                            final String strA = a(httpURLConnectionA, bVar.b, strM230a);
                            this.f1742a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.9
                                @Override // java.lang.Runnable
                                public void run() {
                                    Web.this.GotFile(bVar.f1770a, responseCode, strM230a, strA);
                                }
                            });
                        } else {
                            final String strB = b(httpURLConnectionA);
                            this.f1742a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.10
                                @Override // java.lang.Runnable
                                public void run() {
                                    Web.this.GotText(bVar.f1770a, responseCode, strM230a, strB);
                                }
                            });
                        }
                        httpURLConnectionA.disconnect();
                    } catch (Throwable th) {
                        httpURLConnectionA.disconnect();
                        throw th;
                    }
                } catch (SocketTimeoutException unused) {
                    this.f1742a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.Web.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Web.this.TimedOut(bVar.f1770a);
                        }
                    });
                    throw new RequestTimeoutException();
                }
            }
        } catch (DispatchableError e) {
            this.form.dispatchErrorOccurredEvent(this, str3, e.getErrorCode(), e.getArguments());
        } catch (PermissionException e2) {
            this.form.dispatchPermissionDeniedEvent(this, str3, e2);
        } catch (RequestTimeoutException unused2) {
            this.form.dispatchErrorOccurredEvent(this, str3, ErrorMessages.ERROR_WEB_REQUEST_TIMED_OUT, bVar.f1770a);
        } catch (FileUtil.FileException e3) {
            this.form.dispatchErrorOccurredEvent(this, str3, e3.getErrorMessageNumber(), new Object[0]);
        } catch (Exception unused3) {
            if (str3.equals("Get")) {
                i = ErrorMessages.ERROR_WEB_UNABLE_TO_GET;
                strArr = new String[]{bVar.f1770a};
            } else if (str3.equals("Delete")) {
                i = ErrorMessages.ERROR_WEB_UNABLE_TO_DELETE;
                strArr = new String[]{bVar.f1770a};
            } else if (str3.equals("PostFile") || str3.equals("PutFile") || str3.equals("PatchFile")) {
                i = 1104;
                strArr = new String[]{str, bVar.f1770a};
            } else {
                i = 1103;
                String str4 = "";
                if (bArr != null) {
                    try {
                        str4 = new String(bArr, "UTF-8");
                    } catch (UnsupportedEncodingException unused4) {
                        Log.e(a, "UTF-8 is the default charset for Android but not available???");
                    }
                }
                strArr = new String[]{str4, bVar.f1770a};
            }
            this.form.dispatchErrorOccurredEvent(this, str3, i, strArr);
        }
    }

    private static HttpURLConnection a(b bVar, String str) throws IOException, ClassCastException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) bVar.f1771a.openConnection();
        httpURLConnection.setConnectTimeout(bVar.a);
        httpURLConnection.setReadTimeout(bVar.a);
        if (str.equals("PUT") || str.equals("PATCH") || str.equals("DELETE")) {
            httpURLConnection.setRequestMethod(str);
        }
        for (Map.Entry<String, List<String>> entry : bVar.f1772a.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                httpURLConnection.addRequestProperty(key, it.next());
            }
        }
        if (bVar.f1774b != null) {
            for (Map.Entry<String, List<String>> entry2 : bVar.f1774b.entrySet()) {
                String key2 = entry2.getKey();
                Iterator<String> it2 = entry2.getValue().iterator();
                while (it2.hasNext()) {
                    httpURLConnection.addRequestProperty(key2, it2.next());
                }
            }
        }
        return httpURLConnection;
    }

    private static void a(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        try {
            bufferedOutputStream.write(bArr, 0, bArr.length);
            bufferedOutputStream.flush();
        } finally {
            bufferedOutputStream.close();
        }
    }

    private void a(HttpURLConnection httpURLConnection, String str) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(MediaUtil.openMedia(this.form, str));
        try {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setChunkedStreamingMode(0);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            while (true) {
                try {
                    int i = bufferedInputStream.read();
                    if (i != -1) {
                        bufferedOutputStream.write(i);
                    } else {
                        bufferedOutputStream.flush();
                        return;
                    }
                } finally {
                    bufferedOutputStream.close();
                }
            }
        } finally {
            bufferedInputStream.close();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private static String m230a(HttpURLConnection httpURLConnection) {
        String contentType = httpURLConnection.getContentType();
        return contentType != null ? contentType : "";
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m232a(HttpURLConnection httpURLConnection) throws IOException {
        if (!this.f1745a || this.f1744a == null) {
            return;
        }
        try {
            this.f1744a.put(httpURLConnection.getURL().toURI(), httpURLConnection.getHeaderFields());
        } catch (IOException | URISyntaxException unused) {
        }
    }

    private static String b(HttpURLConnection httpURLConnection) throws IOException {
        String contentEncoding = httpURLConnection.getContentEncoding();
        if (contentEncoding == null) {
            contentEncoding = "UTF-8";
        }
        InputStreamReader inputStreamReader = new InputStreamReader(a(httpURLConnection), contentEncoding);
        try {
            int contentLength = httpURLConnection.getContentLength();
            StringBuilder sb = contentLength != -1 ? new StringBuilder(contentLength) : new StringBuilder();
            char[] cArr = new char[1024];
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i != -1) {
                    sb.append(cArr, 0, i);
                } else {
                    return sb.toString();
                }
            }
        } finally {
            inputStreamReader.close();
        }
    }

    private String a(HttpURLConnection httpURLConnection, String str, String str2) throws IOException, FileUtil.FileException {
        java.io.File fileA = a(str, str2);
        java.io.File parentFile = fileA.getParentFile();
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            throw new DispatchableError(ErrorMessages.ERROR_CANNOT_MAKE_DIRECTORY, parentFile.getAbsolutePath());
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(a(httpURLConnection), 4096);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileA), 4096);
            while (true) {
                try {
                    int i = bufferedInputStream.read();
                    if (i != -1) {
                        bufferedOutputStream.write(i);
                    } else {
                        bufferedOutputStream.flush();
                        bufferedInputStream.close();
                        return fileA.getAbsolutePath();
                    }
                } finally {
                    bufferedOutputStream.close();
                }
            }
        } catch (Throwable th) {
            bufferedInputStream.close();
            throw th;
        }
    }

    private static InputStream a(HttpURLConnection httpURLConnection) throws SocketTimeoutException {
        try {
            return httpURLConnection.getInputStream();
        } catch (SocketTimeoutException e) {
            throw e;
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    private java.io.File a(String str, String str2) throws IOException, FileUtil.FileException {
        if (!TextUtils.isEmpty(str)) {
            return FileUtil.getExternalFile(this.form, str);
        }
        int iIndexOf = str2.indexOf(59);
        if (iIndexOf != -1) {
            str2 = str2.substring(0, iIndexOf);
        }
        String str3 = f1740a.get(str2);
        if (str3 == null) {
            str3 = "tmp";
        }
        return FileUtil.getDownloadFile(this.form, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.util.Map<String, List<String>> b(YailList yailList) throws c {
        HashMap mapNewHashMap = Maps.newHashMap();
        for (int i = 0; i < yailList.size(); i++) {
            Object object = yailList.getObject(i);
            if (object instanceof YailList) {
                YailList yailList2 = (YailList) object;
                if (yailList2.size() == 2) {
                    String string = yailList2.getObject(0).toString();
                    Object object2 = yailList2.getObject(1);
                    ArrayList arrayListNewArrayList = Lists.newArrayList();
                    if (object2 instanceof YailList) {
                        YailList yailList3 = (YailList) object2;
                        for (int i2 = 0; i2 < yailList3.size(); i2++) {
                            arrayListNewArrayList.add(yailList3.getObject(i2).toString());
                        }
                    } else {
                        arrayListNewArrayList.add(object2.toString());
                    }
                    mapNewHashMap.put(string, arrayListNewArrayList);
                } else {
                    throw new c(ErrorMessages.ERROR_WEB_REQUEST_HEADER_NOT_TWO_ELEMENTS, i + 1);
                }
            } else {
                throw new c(ErrorMessages.ERROR_WEB_REQUEST_HEADER_NOT_LIST, i + 1);
            }
        }
        return mapNewHashMap;
    }

    private b a(String str) {
        try {
            return new b(this);
        } catch (c e) {
            this.form.dispatchErrorOccurredEvent(this, str, e.a, Integer.valueOf(e.b));
            return null;
        } catch (MalformedURLException unused) {
            this.form.dispatchErrorOccurredEvent(this, str, ErrorMessages.ERROR_WEB_MALFORMED_URL, this.b);
            return null;
        }
    }
}
