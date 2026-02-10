package com.google.appinventor.components.runtime;

import android.content.Context;
import android.os.Handler;
import android.text.Html;
import android.widget.Toast;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;

@DesignerComponent(category = ComponentCategory.INTERNAL, description = "A Non visible component that provides access to the MySql Table storage.", iconName = "images/niotronMySQLDB.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronMySQLDB extends AndroidNonvisibleComponent {
    private static String c = null;
    private static String d = "";
    private static String e = null;
    private static String f = null;
    private static String g = "";
    private static String h = "debug";
    double a;

    /* renamed from: a, reason: collision with other field name */
    private int f1153a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1154a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f1155a;

    /* renamed from: a, reason: collision with other field name */
    String f1156a;
    String b;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;

    public NiotronMySQLDB(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = "https://cttricks.com/database/mysqltable";
        this.f1156a = "";
        this.b = "";
        this.a = 5.0d;
        this.f1155a = new Handler();
        this.f1154a = componentContainer.$context();
    }

    private class a extends android.os.AsyncTask<String, Void, String> {
        private a() {
        }

        @Override // android.os.AsyncTask
        public String doInBackground(String... strArr) throws IOException {
            String str = "";
            for (String str2 : strArr) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new DefaultHttpClient().execute(new HttpGet(str2)).getEntity().getContent()));
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        str = str + line;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return str;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            NiotronMySQLDB.this.b = Html.fromHtml(str).toString();
            if (NiotronMySQLDB.this.a == 11.0d) {
                NiotronMySQLDB niotronMySQLDB = NiotronMySQLDB.this;
                niotronMySQLDB.GotRow(niotronMySQLDB.f1156a, NiotronMySQLDB.this.b);
            }
            if (NiotronMySQLDB.this.a == 12.0d) {
                NiotronMySQLDB niotronMySQLDB2 = NiotronMySQLDB.this;
                niotronMySQLDB2.GotColumn(niotronMySQLDB2.f1156a, NiotronMySQLDB.this.b);
            }
            if (NiotronMySQLDB.this.a == 13.0d) {
                NiotronMySQLDB niotronMySQLDB3 = NiotronMySQLDB.this;
                niotronMySQLDB3.GotCell(niotronMySQLDB3.f1156a, NiotronMySQLDB.this.b);
            }
            if (NiotronMySQLDB.this.a == 14.0d) {
                NiotronMySQLDB niotronMySQLDB4 = NiotronMySQLDB.this;
                niotronMySQLDB4.ColumnCreated(niotronMySQLDB4.b);
            }
            if (NiotronMySQLDB.this.a == 15.0d) {
                NiotronMySQLDB niotronMySQLDB5 = NiotronMySQLDB.this;
                niotronMySQLDB5.RowDeleted(niotronMySQLDB5.b);
            }
        }
    }

    @SimpleProperty(description = "Set Your Host\nHost is the IP of the Nameserver of your Hosting.")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Host(String str) {
        this.i = str;
    }

    @SimpleProperty(description = "It'll return the HOST/IP")
    public String Host() {
        return this.i;
    }

    @SimpleProperty(description = "Set Your database name.")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Database(String str) {
        this.j = str;
    }

    @SimpleProperty(description = "It'll return the database name")
    public String Database() {
        return this.j;
    }

    @SimpleProperty(description = "Set user of the given database.")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void UserName(String str) {
        this.k = str;
    }

    @SimpleProperty(description = "It'll return user name")
    public String UserName() {
        return this.k;
    }

    @SimpleProperty(description = "Set database password.")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void SecretKey(String str) {
        this.l = str;
    }

    @SimpleProperty(description = "It'll return the secret key or password of the database")
    public String SecretKey() {
        return this.l;
    }

    @SimpleProperty(description = "Set Table Name.")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void TableName(String str) {
        this.m = str;
    }

    @SimpleProperty(description = "It'll return the tablename")
    public String TableName() {
        return this.m;
    }

    @SimpleFunction(description = "Get entire data of a perticular row as a list element.")
    public void GetRow(double d2) {
        if (d2 > 0.0d) {
            String str = this.n + "/get.php?&action=getrow&table=" + this.m + "&dbname=" + this.j + "&pass=" + this.l + "&user=" + this.k + "&mhost=" + this.i + "&mdata=" + d2;
            this.a = 11.0d;
            new a().execute(str);
            return;
        }
        GotRow("ERROR", "");
    }

    @SimpleEvent(description = "Triggered when got row data.\nResponse code 200 = Successfully Got Row Data")
    public void GotRow(String str, String str2) {
        String str3;
        if (str2.equals("ERROR")) {
            str3 = "401";
            str2 = "";
        } else {
            str3 = "200";
        }
        EventDispatcher.dispatchEvent(this, "GotRow", str3, str2);
    }

    @SimpleFunction(description = "Get entire data of a perticular column as a list element")
    public void GetColumn(String str) {
        if (!str.isEmpty()) {
            String str2 = this.n + "/get.php?&action=getcolumn&table=" + this.m + "&dbname=" + this.j + "&pass=" + this.l + "&user=" + this.k + "&mhost=" + this.i + "&mdata=" + str;
            this.a = 12.0d;
            new a().execute(str2);
            return;
        }
        GotColumn("ERROR", "");
    }

    @SimpleEvent(description = "Triggered when got column data.\nResponse code 200 = Successfully Got Column List")
    public void GotColumn(String str, String str2) {
        String str3;
        if (str2.equals("ERROR")) {
            str3 = "401";
            str2 = "";
        } else {
            str3 = "200";
        }
        EventDispatcher.dispatchEvent(this, "GotColumn", str3, str2);
    }

    @SimpleFunction(description = "Get entire data of a perticular column as a list element")
    public void GetCell(double d2, String str) {
        if (!str.isEmpty() && d2 > 0.0d) {
            String str2 = this.n + "/get.php?&action=getcell&table=" + this.m + "&dbname=" + this.j + "&pass=" + this.l + "&user=" + this.k + "&mhost=" + this.i + "&mdata=" + d2 + "%3D" + str;
            this.a = 13.0d;
            new a().execute(str2);
            return;
        }
        GotCell("ERROR", "");
    }

    @SimpleEvent(description = "Triggered when got cell data.\nResponse code 200 = Successfully Got Cell Data")
    public void GotCell(String str, String str2) {
        String str3;
        if (str2.equals("ERROR")) {
            str3 = "401";
            str2 = "";
        } else {
            str3 = "200";
        }
        EventDispatcher.dispatchEvent(this, "GotCell", str3, str2);
    }

    @SimpleFunction(description = "Create new column")
    public void CreateColumn(String str) {
        if (!str.isEmpty()) {
            String str2 = this.n + "/get.php?&action=addcolumn&table=" + this.m + "&dbname=" + this.j + "&pass=" + this.l + "&user=" + this.k + "&mhost=" + this.i + "&mdata=" + str;
            this.a = 14.0d;
            new a().execute(str2);
            return;
        }
        ColumnCreated("ERROR");
    }

    @SimpleEvent(description = "Triggered when column created.\nResponse code 200 = Column Created Successfully")
    public void ColumnCreated(String str) {
        EventDispatcher.dispatchEvent(this, "ColumnCreated", str.equals("ERROR") ? "401" : "200");
    }

    @SimpleFunction(description = "Get entire data of a perticular row as a list element.")
    public void DeleteRow(double d2) {
        if (d2 > 0.0d) {
            String str = this.n + "/get.php?&action=delete&table=" + this.m + "&dbname=" + this.j + "&pass=" + this.l + "&user=" + this.k + "&mhost=" + this.i + "&mdata=" + d2;
            this.a = 15.0d;
            new a().execute(str);
            return;
        }
        RowDeleted("ERROR");
    }

    @SimpleEvent(description = "Triggered when row deleted.\nResponse code 200 = Row Deleted Successfully")
    public void RowDeleted(String str) {
        EventDispatcher.dispatchEvent(this, "RowDeleted", str.equals("ERROR") ? "401" : "200");
    }

    @SimpleFunction(description = "Create a new row in sql table.\nSupported Format : tag=value&tag2=value2..&tag_n=value_n")
    public void CreateRow(String str) {
        c = str;
        new Thread() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws IOException {
                try {
                    String strB = NiotronMySQLDB.this.b(NiotronMySQLDB.c);
                    if (strB == null || NiotronMySQLDB.this.l.isEmpty() || NiotronMySQLDB.this.k.isEmpty() || NiotronMySQLDB.this.j.isEmpty() || NiotronMySQLDB.this.i.isEmpty() || NiotronMySQLDB.this.m.isEmpty()) {
                        Toast.makeText(NiotronMySQLDB.this.f1154a, "Required fields not filled", 0).show();
                        return;
                    }
                    String unused = NiotronMySQLDB.g = "action=createRow&table=" + NiotronMySQLDB.this.m + "&dbname=" + NiotronMySQLDB.this.j + "&pass=" + NiotronMySQLDB.this.l + "&user=" + NiotronMySQLDB.this.k + "&mhost=" + NiotronMySQLDB.this.i + "&mdata=" + strB;
                    StringBuilder sb = new StringBuilder();
                    sb.append(NiotronMySQLDB.this.n);
                    sb.append("/set.php");
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(sb.toString()).openConnection();
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
                    httpsURLConnection.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
                    httpsURLConnection.setDoOutput(true);
                    DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
                    dataOutputStream.writeBytes(NiotronMySQLDB.g);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    int responseCode = httpsURLConnection.getResponseCode();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            stringBuffer.append(line);
                        }
                    }
                    bufferedReader.close();
                    if (responseCode != 200) {
                        NiotronMySQLDB.this.f1155a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronMySQLDB.this.RowCreated("ERROR");
                            }
                        });
                    } else {
                        final String string = stringBuffer.toString();
                        NiotronMySQLDB.this.f1155a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronMySQLDB.this.RowCreated(string);
                            }
                        });
                    }
                } catch (Exception unused2) {
                    NiotronMySQLDB.this.f1155a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronMySQLDB.this.RowCreated("ERROR");
                        }
                    });
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception unused) {
            RowCreated("ERROR");
            return null;
        }
    }

    @SimpleEvent(description = "Triggered When Row Created")
    public void RowCreated(String str) {
        EventDispatcher.dispatchEvent(this, "RowCreated", str.equals("ERROR") ? "401" : "200");
    }

    @SimpleFunction(description = "Create a new table.\nSupported Format : Column1,Column2,...,Column_n")
    public void CreateTable(String str) {
        c = str;
        new Thread() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws IOException {
                try {
                    String str2 = "!" + NiotronMySQLDB.c.replaceAll(",", "!");
                    if (str2 == null || NiotronMySQLDB.this.l.isEmpty() || NiotronMySQLDB.this.k.isEmpty() || NiotronMySQLDB.this.j.isEmpty() || NiotronMySQLDB.this.i.isEmpty() || NiotronMySQLDB.this.m.isEmpty()) {
                        Toast.makeText(NiotronMySQLDB.this.f1154a, "Required fields not filled", 0).show();
                        return;
                    }
                    String unused = NiotronMySQLDB.g = "action=newtable&table=" + NiotronMySQLDB.this.m + "&dbname=" + NiotronMySQLDB.this.j + "&pass=" + NiotronMySQLDB.this.l + "&user=" + NiotronMySQLDB.this.k + "&mhost=" + NiotronMySQLDB.this.i + "&mdata=" + str2;
                    StringBuilder sb = new StringBuilder();
                    sb.append(NiotronMySQLDB.this.n);
                    sb.append("/set.php");
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(sb.toString()).openConnection();
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
                    httpsURLConnection.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
                    httpsURLConnection.setDoOutput(true);
                    DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
                    dataOutputStream.writeBytes(NiotronMySQLDB.g);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    int responseCode = httpsURLConnection.getResponseCode();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            stringBuffer.append(line);
                        }
                    }
                    bufferedReader.close();
                    if (responseCode != 200) {
                        NiotronMySQLDB.this.f1155a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronMySQLDB.this.TableCreated("ERROR");
                            }
                        });
                    } else {
                        final String string = stringBuffer.toString();
                        NiotronMySQLDB.this.f1155a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronMySQLDB.this.TableCreated(string);
                            }
                        });
                    }
                } catch (Exception unused2) {
                    NiotronMySQLDB.this.f1155a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.2.3
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronMySQLDB.this.TableCreated("ERROR");
                        }
                    });
                }
            }
        }.start();
    }

    @SimpleEvent(description = "Triggered When Row Created")
    public void TableCreated(String str) {
        EventDispatcher.dispatchEvent(this, "TableCreated", str.equals("ERROR") ? "401" : "200");
    }

    @SimpleFunction(description = "Update Cell by Row Number abd Column Name")
    public void UpdateCell(final double d2, final String str, String str2) {
        c = d2 + "=" + str + "=" + str2;
        new Thread() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws IOException {
                try {
                    String strC = NiotronMySQLDB.this.c(NiotronMySQLDB.c);
                    if (d2 <= 0.0d || str.isEmpty() || strC == null || NiotronMySQLDB.this.l.isEmpty() || NiotronMySQLDB.this.k.isEmpty() || NiotronMySQLDB.this.j.isEmpty() || NiotronMySQLDB.this.i.isEmpty() || NiotronMySQLDB.this.m.isEmpty()) {
                        Toast.makeText(NiotronMySQLDB.this.f1154a, "Required fields not filled", 0).show();
                        return;
                    }
                    String unused = NiotronMySQLDB.g = "action=updatecell&table=" + NiotronMySQLDB.this.m + "&dbname=" + NiotronMySQLDB.this.j + "&pass=" + NiotronMySQLDB.this.l + "&user=" + NiotronMySQLDB.this.k + "&mhost=" + NiotronMySQLDB.this.i + "&mdata=" + strC;
                    StringBuilder sb = new StringBuilder();
                    sb.append(NiotronMySQLDB.this.n);
                    sb.append("/set.php");
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(sb.toString()).openConnection();
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
                    httpsURLConnection.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
                    httpsURLConnection.setDoOutput(true);
                    DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
                    dataOutputStream.writeBytes(NiotronMySQLDB.g);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    int responseCode = httpsURLConnection.getResponseCode();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            stringBuffer.append(line);
                        }
                    }
                    bufferedReader.close();
                    if (responseCode != 200) {
                        NiotronMySQLDB.this.f1155a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronMySQLDB.this.CellUpdated("ERROR");
                            }
                        });
                    } else {
                        final String string = stringBuffer.toString();
                        NiotronMySQLDB.this.f1155a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronMySQLDB.this.CellUpdated(string);
                            }
                        });
                    }
                } catch (Exception unused2) {
                    NiotronMySQLDB.this.f1155a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronMySQLDB.3.3
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronMySQLDB.this.CellUpdated("ERROR");
                        }
                    });
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception unused) {
            CellUpdated("ERROR");
            return null;
        }
    }

    @SimpleEvent(description = "Triggered When Cell Updated")
    public void CellUpdated(String str) {
        EventDispatcher.dispatchEvent(this, "CellUpdated", str.equals("ERROR") ? "401" : "200");
    }
}
