package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.CloudDBJedisListener;
import com.google.appinventor.components.runtime.util.FileUtil;
import com.google.appinventor.components.runtime.util.JsonUtil;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.json.JSONArray;
import org.json.JSONException;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisShardInfo;
import redis.clients.jedis.exceptions.JedisConnectionException;
import redis.clients.jedis.exceptions.JedisDataException;
import redis.clients.jedis.exceptions.JedisException;
import redis.clients.jedis.exceptions.JedisNoScriptException;

@UsesPermissions({"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
@DesignerComponent(category = ComponentCategory.STORAGE, description = "Non-visible component allowing you to store data on a Internet connected database server (using Redis software). This allows the users of your App to share data with each other. By default data will be stored in a server maintained by MIT, however you can setup and run your own server. Set the \"RedisServer\" property and \"RedisPort\" Property to access your own server.", designerHelpDescription = "Non-visible component that communicates with CloudDB server to store and retrieve information.", iconName = "images/cloudDB.png", nonVisible = true, version = 2)
@UsesLibraries(libraries = "jedis.jar")
/* loaded from: classes.dex */
public final class CloudDB extends AndroidNonvisibleComponent implements Component, OnClearListener, OnDestroyListener {
    private static final String a = "CloudDB";

    /* renamed from: a, reason: collision with other field name */
    private static final boolean f286a = false;
    private static final String d = "-----BEGIN CERTIFICATE-----\nMIIENjCCAx6gAwIBAgIBATANBgkqhkiG9w0BAQUFADBvMQswCQYDVQQGEwJTRTEU\nMBIGA1UEChMLQWRkVHJ1c3QgQUIxJjAkBgNVBAsTHUFkZFRydXN0IEV4dGVybmFs\nIFRUUCBOZXR3b3JrMSIwIAYDVQQDExlBZGRUcnVzdCBFeHRlcm5hbCBDQSBSb290\nMB4XDTAwMDUzMDEwNDgzOFoXDTIwMDUzMDEwNDgzOFowbzELMAkGA1UEBhMCU0Ux\nFDASBgNVBAoTC0FkZFRydXN0IEFCMSYwJAYDVQQLEx1BZGRUcnVzdCBFeHRlcm5h\nbCBUVFAgTmV0d29yazEiMCAGA1UEAxMZQWRkVHJ1c3QgRXh0ZXJuYWwgQ0EgUm9v\ndDCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBALf3GjPm8gAELTngTlvt\nH7xsD821+iO2zt6bETOXpClMfZOfvUq8k+0DGuOPz+VtUFrWlymUWoCwSXrbLpX9\nuMq/NzgtHj6RQa1wVsfwTz/oMp50ysiQVOnGXw94nZpAPA6sYapeFI+eh6FqUNzX\nmk6vBbOmcZSccbNQYArHE504B4YCqOmoaSYYkKtMsE8jqzpPhNjfzp/haW+710LX\na0Tkx63ubUFfclpxCDezeWWkWaCUN/cALw3CknLa0Dhy2xSoRcRdKn23tNbE7qzN\nE0S3ySvdQwAl+mG5aWpYIxG3pzOPVnVZ9c0p10a3CitlttNCbxWyuHv77+ldU9U0\nWicCAwEAAaOB3DCB2TAdBgNVHQ4EFgQUrb2YejS0Jvf6xCZU7wO94CTLVBowCwYD\nVR0PBAQDAgEGMA8GA1UdEwEB/wQFMAMBAf8wgZkGA1UdIwSBkTCBjoAUrb2YejS0\nJvf6xCZU7wO94CTLVBqhc6RxMG8xCzAJBgNVBAYTAlNFMRQwEgYDVQQKEwtBZGRU\ncnVzdCBBQjEmMCQGA1UECxMdQWRkVHJ1c3QgRXh0ZXJuYWwgVFRQIE5ldHdvcmsx\nIjAgBgNVBAMTGUFkZFRydXN0IEV4dGVybmFsIENBIFJvb3SCAQEwDQYJKoZIhvcN\nAQEFBQADggEBALCb4IUlwtYj4g+WBpKdQZic2YR5gdkeWxQHIzZlj7DYd7usQWxH\nYINRsPkyPef89iYTx4AWpb9a/IfPeHmJIZriTAcKhjW88t5RxNKWt9x+Tu5w/Rw5\n6wwCURQtjr0W4MHfRnXnJK3s9EK0hZNwEGe6nQY1ShjTK3rMUUKhemPR5ruhxSvC\nNr4TDea9Y355e6cJDUCrat2PisP29owaQgVR1EX1n6diIWgVIEM8med8vSTYqZEX\nc4g/VhsxOBi0cQ+azcgOno4uG+GMmIPLHzHxREzGBHNJdmAPx/i9F4BrLunMTA5a\nmnkPIAou1Z5jJh5VkpTYghdae9C8x49OhgQ=\n-----END CERTIFICATE-----\n";
    private static final String e = "-----BEGIN CERTIFICATE-----\nMIIFdzCCBF+gAwIBAgIQE+oocFv07O0MNmMJgGFDNjANBgkqhkiG9w0BAQwFADBv\nMQswCQYDVQQGEwJTRTEUMBIGA1UEChMLQWRkVHJ1c3QgQUIxJjAkBgNVBAsTHUFk\nZFRydXN0IEV4dGVybmFsIFRUUCBOZXR3b3JrMSIwIAYDVQQDExlBZGRUcnVzdCBF\neHRlcm5hbCBDQSBSb290MB4XDTAwMDUzMDEwNDgzOFoXDTIwMDUzMDEwNDgzOFow\ngYgxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpOZXcgSmVyc2V5MRQwEgYDVQQHEwtK\nZXJzZXkgQ2l0eTEeMBwGA1UEChMVVGhlIFVTRVJUUlVTVCBOZXR3b3JrMS4wLAYD\nVQQDEyVVU0VSVHJ1c3QgUlNBIENlcnRpZmljYXRpb24gQXV0aG9yaXR5MIICIjAN\nBgkqhkiG9w0BAQEFAAOCAg8AMIICCgKCAgEAgBJlFzYOw9sIs9CsVw127c0n00yt\nUINh4qogTQktZAnczomfzD2p7PbPwdzx07HWezcoEStH2jnGvDoZtF+mvX2do2NC\ntnbyqTsrkfjib9DsFiCQCT7i6HTJGLSR1GJk23+jBvGIGGqQIjy8/hPwhxR79uQf\njtTkUcYRZ0YIUcuGFFQ/vDP+fmyc/xadGL1RjjWmp2bIcmfbIWax1Jt4A8BQOujM\n8Ny8nkz+rwWWNR9XWrf/zvk9tyy29lTdyOcSOk2uTIq3XJq0tyA9yn8iNK5+O2hm\nAUTnAU5GU5szYPeUvlM3kHND8zLDU+/bqv50TmnHa4xgk97Exwzf4TKuzJM7UXiV\nZ4vuPVb+DNBpDxsP8yUmazNt925H+nND5X4OpWaxKXwyhGNVicQNwZNUMBkTrNN9\nN6frXTpsNVzbQdcS2qlJC9/YgIoJk2KOtWbPJYjNhLixP6Q5D9kCnusSTJV882sF\nqV4Wg8y4Z+LoE53MW4LTTLPtW//e5XOsIzstAL81VXQJSdhJWBp/kjbmUZIO8yZ9\nHE0XvMnsQybQv0FfQKlERPSZ51eHnlAfV1SoPv10Yy+xUGUJ5lhCLkMaTLTwJUdZ\n+gQek9QmRkpQgbLevni3/GcV4clXhB4PY9bpYrrWX1Uu6lzGKAgEJTm4Diup8kyX\nHAc/DVL17e8vgg8CAwEAAaOB9DCB8TAfBgNVHSMEGDAWgBStvZh6NLQm9/rEJlTv\nA73gJMtUGjAdBgNVHQ4EFgQUU3m/WqorSs9UgOHYm8Cd8rIDZsswDgYDVR0PAQH/\nBAQDAgGGMA8GA1UdEwEB/wQFMAMBAf8wEQYDVR0gBAowCDAGBgRVHSAAMEQGA1Ud\nHwQ9MDswOaA3oDWGM2h0dHA6Ly9jcmwudXNlcnRydXN0LmNvbS9BZGRUcnVzdEV4\ndGVybmFsQ0FSb290LmNybDA1BggrBgEFBQcBAQQpMCcwJQYIKwYBBQUHMAGGGWh0\ndHA6Ly9vY3NwLnVzZXJ0cnVzdC5jb20wDQYJKoZIhvcNAQEMBQADggEBAJNl9jeD\nlQ9ew4IcH9Z35zyKwKoJ8OkLJvHgwmp1ocd5yblSYMgpEg7wrQPWCcR23+WmgZWn\nRtqCV6mVksW2jwMibDN3wXsyF24HzloUQToFJBv2FAY7qCUkDrvMKnXduXBBP3zQ\nYzYhBx9G/2CkkeFnvN4ffhkUyWNnkepnB2u0j4vAbkN9w6GAbLIevFOFfdyQoaS8\nLe9Gclc1Bb+7RrtubTeZtv8jkpHGbkD4jylW6l/VXxRTrPBPYer3IsynVgviuDQf\nJtl7GQVoP7o81DgGotPmjw7jtHFtQELFhLRAlSv0ZaBIefYdgWOWnU914Ph85I6p\n0fKtirOMxyHNwu8=\n-----END CERTIFICATE-----\n";
    private static final String f = "-----BEGIN CERTIFICATE-----\nMIIDSjCCAjKgAwIBAgIQRK+wgNajJ7qJMDmGLvhAazANBgkqhkiG9w0BAQUFADA/\nMSQwIgYDVQQKExtEaWdpdGFsIFNpZ25hdHVyZSBUcnVzdCBDby4xFzAVBgNVBAMT\nDkRTVCBSb290IENBIFgzMB4XDTAwMDkzMDIxMTIxOVoXDTIxMDkzMDE0MDExNVow\nPzEkMCIGA1UEChMbRGlnaXRhbCBTaWduYXR1cmUgVHJ1c3QgQ28uMRcwFQYDVQQD\nEw5EU1QgUm9vdCBDQSBYMzCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEB\nAN+v6ZdQCINXtMxiZfaQguzH0yxrMMpb7NnDfcdAwRgUi+DoM3ZJKuM/IUmTrE4O\nrz5Iy2Xu/NMhD2XSKtkyj4zl93ewEnu1lcCJo6m67XMuegwGMoOifooUMM0RoOEq\nOLl5CjH9UL2AZd+3UWODyOKIYepLYYHsUmu5ouJLGiifSKOeDNoJjj4XLh7dIN9b\nxiqKqy69cK3FCxolkHRyxXtqqzTWMIn/5WgTe1QLyNau7Fqckh49ZLOMxt+/yUFw\n7BZy1SbsOFU5Q9D8/RhcQPGX69Wam40dutolucbY38EVAjqr2m7xPi71XAicPNaD\naeQQmxkqtilX4+U9m5/wAl0CAwEAAaNCMEAwDwYDVR0TAQH/BAUwAwEB/zAOBgNV\nHQ8BAf8EBAMCAQYwHQYDVR0OBBYEFMSnsaR7LHH62+FLkHX/xBVghYkQMA0GCSqG\nSIb3DQEBBQUAA4IBAQCjGiybFwBcqR7uKGY3Or+Dxz9LwwmglSBd49lZRNI+DT69\nikugdB/OEIKcdBodfpga3csTS7MgROSR6cz8faXbauX+5v3gTt23ADq1cEmv8uXr\nAvHRAosZy5Q6XkjEGB5YGV8eAlrwDPGxrancWYaLbumR9YbK+rlmM6pZW87ipxZz\nR8srzJmwN0jP41ZL9c8PDHIyh8bwRLtTcm1D9SZImlJnt1ir/md2cXjbDaJWFBM5\nJDGFoqgCWjBH4d1QB7wCCZAA62RjYJsWvIjJEubSfZGL+T0yjWW06XyxV3bqxbYo\nOb8VZRzI9neWagqNdwvYkQsEjgfbKbYK7p2CNTUQ\n-----END CERTIFICATE-----\n";
    private static final String i = "local key = KEYS[1];local value = ARGV[1];local topublish = cjson.decode(ARGV[2]);local project = ARGV[3];local newtable = {};table.insert(newtable, key);table.insert(newtable, topublish);redis.call(\"publish\", project, cjson.encode(newtable));return redis.call('set', project .. \":\" .. key, value);";
    private static final String j = "765978e4c340012f50733280368a0ccc4a14dfb7";
    private static final String k = "local key = KEYS[1];local project = ARGV[1];local currentValue = redis.call('get', project .. \":\" .. key);local decodedValue = cjson.decode(currentValue);local subTable = {};local subTable1 = {};if (type(decodedValue) == 'table') then   local removedValue = table.remove(decodedValue, 1);  local newValue = cjson.encode(decodedValue);  if (newValue == \"{}\") then     newValue = \"[]\"   end   redis.call('set', project .. \":\" .. key, newValue);  table.insert(subTable, key);  table.insert(subTable1, newValue);  table.insert(subTable, subTable1);  redis.call(\"publish\", project, cjson.encode(subTable));  return cjson.encode(removedValue);else   return error('You can only remove elements from a list');end";
    private static final String l = "68a7576e7dc283a8162d01e3e7c2d5c4ab3ff7a5";
    private static final String m = "local key = KEYS[1];local toAppend = cjson.decode(ARGV[1]);local project = ARGV[2];local currentValue = redis.call('get', project .. \":\" .. key);local newTable;local subTable = {};local subTable1 = {};if (currentValue == false) then   newTable = {};else   newTable = cjson.decode(currentValue);  if not (type(newTable) == 'table') then     return error('You can only append to a list');  end end table.insert(newTable, toAppend);local newValue = cjson.encode(newTable);redis.call('set', project .. \":\" .. key, newValue);table.insert(subTable1, newValue);table.insert(subTable, key);table.insert(subTable, subTable1);redis.call(\"publish\", project, cjson.encode(subTable));return newValue;";
    private static final String n = "d6cc0f65b29878589f00564d52c8654967e9bcf8";

    /* renamed from: a, reason: collision with other field name */
    private volatile int f287a;

    /* renamed from: a, reason: collision with other field name */
    private final Activity f288a;

    /* renamed from: a, reason: collision with other field name */
    private ConnectivityManager f289a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f290a;

    /* renamed from: a, reason: collision with other field name */
    private volatile CloudDBJedisListener f291a;

    /* renamed from: a, reason: collision with other field name */
    private final List<a> f292a;

    /* renamed from: a, reason: collision with other field name */
    private volatile ExecutorService f293a;

    /* renamed from: a, reason: collision with other field name */
    private SSLSocketFactory f294a;

    /* renamed from: a, reason: collision with other field name */
    private Jedis f295a;
    private String b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f296b;
    private String c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f297c;

    /* renamed from: d, reason: collision with other field name */
    private volatile boolean f298d;

    /* renamed from: e, reason: collision with other field name */
    private boolean f299e;

    /* renamed from: f, reason: collision with other field name */
    private volatile boolean f300f;
    private String g;

    /* renamed from: g, reason: collision with other field name */
    private volatile boolean f301g;
    private volatile String h;

    /* renamed from: h, reason: collision with other field name */
    private volatile boolean f302h;

    private static class a {
        private String a;

        /* renamed from: a, reason: collision with other field name */
        private JSONArray f315a;

        a(String str, JSONArray jSONArray) {
            this.a = str;
            this.f315a = jSONArray;
        }

        public String getTag() {
            return this.a;
        }

        public JSONArray getValueList() {
            return this.f315a;
        }
    }

    public CloudDB(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f296b = false;
        this.b = "";
        this.c = "";
        this.f297c = false;
        this.f298d = false;
        this.g = null;
        this.f299e = true;
        this.f295a = null;
        this.h = "DEFAULT";
        this.f300f = true;
        this.f301g = false;
        this.f294a = null;
        this.f302h = false;
        this.f293a = Executors.newSingleThreadExecutor();
        this.f292a = Collections.synchronizedList(new ArrayList());
        this.f290a = new Handler();
        this.f288a = componentContainer.$context();
        this.b = "";
        this.c = "";
        this.f287a = 6381;
        this.f289a = (ConnectivityManager) this.form.$context().getSystemService("connectivity");
    }

    public void Initialize() {
        if (this.f291a == null) {
            b();
        }
        this.form.registerForOnClear(this);
        this.form.registerForOnDestroy(this);
    }

    private void a() {
        if (this.f291a != null) {
            this.f291a.terminate();
            this.f291a = null;
            this.f302h = false;
        }
    }

    @Override // com.google.appinventor.components.runtime.OnClearListener
    public void onClear() {
        this.f301g = true;
        a(false);
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        onClear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (this.f302h) {
            return;
        }
        this.f302h = true;
        new Thread() { // from class: com.google.appinventor.components.runtime.CloudDB.1
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003b -> B:12:0x0040). Please report as a decompilation issue!!! */
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws InterruptedException {
                Jedis jedis = CloudDB.this.getJedis(true);
                try {
                    if (jedis != null) {
                        try {
                            CloudDB.this.f291a = new CloudDBJedisListener(CloudDB.this);
                            jedis.subscribe(CloudDB.this.f291a, new String[]{CloudDB.this.b});
                        } catch (Exception e2) {
                            Log.e(CloudDB.a, "Error in listener thread", e2);
                            try {
                                jedis.close();
                            } catch (Exception unused) {
                            }
                            Thread.sleep(3000L);
                        }
                    } else {
                        Thread.sleep(3000L);
                    }
                } catch (InterruptedException unused2) {
                }
                CloudDB.this.f302h = false;
                if (CloudDB.this.f298d || CloudDB.this.f301g) {
                    return;
                }
                CloudDB.this.b();
            }
        }.start();
    }

    @DesignerProperty(defaultValue = "DEFAULT", editorType = "string")
    public void RedisServer(String str) {
        if (str.equals("DEFAULT")) {
            if (this.f299e) {
                return;
            }
            this.f299e = true;
            String str2 = this.g;
            if (str2 != null) {
                this.h = str2;
            }
            a(true);
            return;
        }
        this.f299e = false;
        if (str.equals(this.h)) {
            return;
        }
        this.h = str;
        a(true);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The Redis Server to use to store data. A setting of \"DEFAULT\" means that the MIT server will be used.")
    public String RedisServer() {
        return this.h.equals(this.g) ? "DEFAULT" : this.h;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The Default Redis Server to use.", userVisible = false)
    @DesignerProperty(editorType = "string")
    public void DefaultRedisServer(String str) {
        this.g = str;
        if (this.f299e) {
            this.h = str;
        }
    }

    @DesignerProperty(defaultValue = "6381", editorType = "integer")
    public void RedisPort(int i2) {
        if (i2 != this.f287a) {
            this.f287a = i2;
            a(true);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The Redis Server port to use. Defaults to 6381")
    public int RedisPort() {
        return this.f287a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Gets the ProjectID for this CloudDB project.")
    public String ProjectID() {
        c();
        return this.b;
    }

    @DesignerProperty(defaultValue = "", editorType = "string")
    public void ProjectID(String str) {
        if (!this.b.equals(str)) {
            this.b = str;
        }
        if (this.b.equals("")) {
            throw new RuntimeException("CloudDB ProjectID property cannot be blank.");
        }
    }

    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Token(String str) {
        if (!this.c.equals(str)) {
            this.c = str;
        }
        if (this.c.equals("")) {
            throw new RuntimeException("CloudDB Token property cannot be blank.");
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "This field contains the authentication token used to login to the backed Redis server. For the \"DEFAULT\" server, do not edit this value, the system will fill it in for you. A system administrator may also provide a special value to you which can be used to share data between multiple projects from multiple people. If using your own Redis server, set a password in the server's config and enter it here.", userVisible = false)
    public String Token() {
        c();
        return this.c;
    }

    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void UseSSL(boolean z) {
        if (this.f300f != z) {
            this.f300f = z;
            a(true);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Set to true to use SSL to talk to CloudDB/Redis server. This should be set to True for the \"DEFAULT\" server.", userVisible = false)
    public boolean UseSSL() {
        return this.f300f;
    }

    @SimpleFunction(description = "Store a value at a tag.")
    public void StoreValue(String str, Object obj) {
        String jsonRepresentation;
        c();
        NetworkInfo activeNetworkInfo = this.f289a.getActiveNetworkInfo();
        boolean z = true;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        if (obj != null) {
            try {
                String string = obj.toString();
                if (string.startsWith("file:///") || string.startsWith("/storage")) {
                    jsonRepresentation = JsonUtil.getJsonRepresentation(a(string));
                } else {
                    jsonRepresentation = JsonUtil.getJsonRepresentation(obj);
                }
            } catch (JSONException unused) {
                throw new YailRuntimeError("Value failed to convert to JSON.", "JSON Creation Error.");
            }
        } else {
            jsonRepresentation = "";
        }
        if (z2) {
            synchronized (this.f292a) {
                if (this.f292a.size() != 0) {
                    z = false;
                }
                JSONArray jSONArray = new JSONArray();
                try {
                    jSONArray.put(0, jsonRepresentation);
                    this.f292a.add(new a(str, jSONArray));
                    if (z) {
                        this.f293a.submit(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.5
                            @Override // java.lang.Runnable
                            public void run() throws JSONException {
                                a aVar;
                                String string2;
                                String str2 = null;
                                JSONArray jSONArray2 = null;
                                String string3 = null;
                                while (true) {
                                    try {
                                        synchronized (CloudDB.this.f292a) {
                                            aVar = CloudDB.this.f292a.size() == 0 ? null : (a) CloudDB.this.f292a.remove(0);
                                        }
                                        if (aVar == null) {
                                            break;
                                        }
                                        String tag = aVar.getTag();
                                        JSONArray valueList = aVar.getValueList();
                                        if (str2 == null) {
                                            string2 = valueList.getString(0);
                                        } else if (str2.equals(tag)) {
                                            string3 = valueList.getString(0);
                                            jSONArray2.put(string3);
                                        } else {
                                            try {
                                                CloudDB.this.jEval(CloudDB.i, CloudDB.j, 1, str2, string3, jSONArray2.toString(), CloudDB.this.b);
                                                string2 = valueList.getString(0);
                                            } catch (JedisException e2) {
                                                CloudDB.this.CloudDBError(e2.getMessage());
                                                CloudDB.this.a(true);
                                                CloudDB.this.f292a.clear();
                                                return;
                                            }
                                        }
                                        string3 = string2;
                                        jSONArray2 = valueList;
                                        str2 = tag;
                                    } catch (Exception e3) {
                                        Log.e(CloudDB.a, "Exception in store worker!", e3);
                                        return;
                                    }
                                    Log.e(CloudDB.a, "Exception in store worker!", e3);
                                    return;
                                }
                                if (str2 != null) {
                                    try {
                                        CloudDB.this.jEval(CloudDB.i, CloudDB.j, 1, str2, string3, jSONArray2.toString(), CloudDB.this.b);
                                        CloudDB.this.UpdateDone(str2, "StoreValue");
                                    } catch (JedisException e4) {
                                        CloudDB.this.CloudDBError(e4.getMessage());
                                        CloudDB.this.a(true);
                                    }
                                }
                            }
                        });
                    }
                } catch (JSONException unused2) {
                    throw new YailRuntimeError("JSON Error putting value.", "value is not convertable");
                }
            }
            return;
        }
        CloudDBError("Cannot store values off-line.");
    }

    @SimpleFunction(description = "Get the Value for a tag, doesn't return the value but will cause a GotValue event to fire when the value is looked up.")
    public void GetValue(final String str, final Object obj) {
        c();
        final AtomicReference atomicReference = new AtomicReference();
        NetworkInfo activeNetworkInfo = this.f289a.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            this.f293a.submit(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String str2 = CloudDB.this.getJedis().get(CloudDB.this.b + ":" + str);
                        if (str2 != null) {
                            String jsonRepresentationIfValueFileName = JsonUtil.getJsonRepresentationIfValueFileName(CloudDB.this.form, str2);
                            if (jsonRepresentationIfValueFileName != null) {
                                atomicReference.set(jsonRepresentationIfValueFileName);
                            } else {
                                atomicReference.set(str2);
                            }
                        } else {
                            atomicReference.set(JsonUtil.getJsonRepresentation(obj));
                        }
                        CloudDB.this.f290a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.6.1
                            @Override // java.lang.Runnable
                            public void run() {
                                CloudDB.this.GotValue(str, atomicReference.get());
                            }
                        });
                    } catch (NullPointerException unused) {
                        CloudDB.this.CloudDBError("System Error getting tag " + str);
                        CloudDB.this.a(true);
                    } catch (JSONException unused2) {
                        CloudDB.this.CloudDBError("JSON conversion error for " + str);
                    } catch (Exception e2) {
                        Log.e(CloudDB.a, "Exception in GetValue", e2);
                        CloudDB.this.CloudDBError(e2.getMessage());
                        CloudDB.this.a(true);
                    } catch (JedisException e3) {
                        Log.e(CloudDB.a, "Exception in GetValue", e3);
                        CloudDB.this.CloudDBError(e3.getMessage());
                        CloudDB.this.a(true);
                    }
                }
            });
        } else {
            CloudDBError("Cannot fetch variables while off-line.");
        }
    }

    @SimpleFunction(description = "returns True if we are on the network and will likely be able to connect to the CloudDB server.")
    public boolean CloudConnected() {
        NetworkInfo activeNetworkInfo = this.f289a.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @SimpleEvent(description = "Event triggered by the \"RemoveFirstFromList\" function. The argument \"value\" is the object that was the first in the list, and which is now removed.")
    public void FirstRemoved(final Object obj) {
        c();
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    obj = JsonUtil.getObjectFromJson((String) obj, true);
                }
            } catch (JSONException e2) {
                Log.e(a, "error while converting to JSON...", e2);
                return;
            }
        }
        this.f290a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.7
            @Override // java.lang.Runnable
            public void run() {
                EventDispatcher.dispatchEvent(CloudDB.this, "FirstRemoved", obj);
            }
        });
    }

    @SimpleFunction(description = "Return the first element of a list and atomically remove it. If two devices use this function simultaneously, one will get the first element and the the other will get the second element, or an error if there is no available element. When the element is available, the \"FirstRemoved\" event will be triggered.")
    public void RemoveFirstFromList(final String str) {
        c();
        this.f293a.submit(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.8
            @Override // java.lang.Runnable
            public void run() {
                CloudDB.this.getJedis();
                try {
                    CloudDB.this.FirstRemoved(CloudDB.this.jEval(CloudDB.k, CloudDB.l, 1, str, CloudDB.this.b));
                } catch (JedisException e2) {
                    CloudDB.this.CloudDBError(e2.getMessage());
                    CloudDB.this.a(true);
                }
            }
        });
    }

    @SimpleFunction(description = "Append a value to the end of a list atomically. If two devices use this function simultaneously, both will be appended and no data lost.")
    public void AppendValueToList(final String str, Object obj) {
        c();
        Object obj2 = new Object();
        if (obj != null) {
            try {
                obj2 = JsonUtil.getJsonRepresentation(obj);
            } catch (JSONException unused) {
                throw new YailRuntimeError("Value failed to convert to JSON.", "JSON Creation Error.");
            }
        }
        final String str2 = (String) obj2;
        this.f293a.submit(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.9
            @Override // java.lang.Runnable
            public void run() {
                CloudDB.this.getJedis();
                try {
                    CloudDB.this.jEval(CloudDB.m, CloudDB.n, 1, str, str2, CloudDB.this.b);
                    CloudDB.this.UpdateDone(str, "AppendValueToList");
                } catch (JedisException e2) {
                    CloudDB.this.CloudDBError(e2.getMessage());
                    CloudDB.this.a(true);
                }
            }
        });
    }

    @SimpleEvent
    public void GotValue(String str, Object obj) {
        c();
        if (obj == null) {
            CloudDBError("Trouble getting " + str + " from the server.");
            return;
        }
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    obj = JsonUtil.getObjectFromJson((String) obj, true);
                }
            } catch (JSONException unused) {
                throw new YailRuntimeError("Value failed to convert from JSON.", "JSON Retrieval Error.");
            }
        }
        EventDispatcher.dispatchEvent(this, "GotValue", str, obj);
    }

    @SimpleFunction(description = "Remove the tag from CloudDB.")
    public void ClearTag(final String str) {
        c();
        this.f293a.submit(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    CloudDB.this.getJedis().del(CloudDB.this.b + ":" + str);
                    CloudDB.this.UpdateDone(str, "ClearTag");
                } catch (Exception e2) {
                    CloudDB.this.CloudDBError(e2.getMessage());
                    CloudDB.this.a(true);
                }
            }
        });
    }

    @SimpleEvent
    public void UpdateDone(final String str, final String str2) {
        this.f290a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.11
            @Override // java.lang.Runnable
            public void run() {
                EventDispatcher.dispatchEvent(CloudDB.this, "UpdateDone", str, str2);
            }
        });
    }

    @SimpleFunction(description = "Get the list of tags for this application. When complete a \"TagList\" event will be triggered with the list of known tags.")
    public void GetTagList() {
        c();
        NetworkInfo activeNetworkInfo = this.f289a.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            this.f293a.submit(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.12
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final ArrayList arrayList = new ArrayList(CloudDB.this.getJedis().keys(CloudDB.this.b + ":*"));
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            arrayList.set(i2, ((String) arrayList.get(i2)).substring((CloudDB.this.b + ":").length()));
                        }
                        CloudDB.this.f290a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.12.1
                            @Override // java.lang.Runnable
                            public void run() {
                                CloudDB.this.TagList(arrayList);
                            }
                        });
                    } catch (JedisException e2) {
                        CloudDB.this.CloudDBError(e2.getMessage());
                        CloudDB.this.a(true);
                    }
                }
            });
        } else {
            CloudDBError("Not connected to the Internet, cannot list tags");
        }
    }

    @SimpleEvent(description = "Event triggered when we have received the list of known tags. Used with the \"GetTagList\" Function.")
    public void TagList(List<String> list) {
        c();
        EventDispatcher.dispatchEvent(this, "TagList", list);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @com.google.appinventor.components.annotations.SimpleEvent(description = "Event indicating that CloudDB data has changed for the given tag and value.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void DataChanged(final java.lang.String r3, java.lang.Object r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L18
            boolean r0 = r4 instanceof java.lang.String     // Catch: org.json.JSONException -> Le
            if (r0 == 0) goto L18
            java.lang.String r4 = (java.lang.String) r4     // Catch: org.json.JSONException -> Le
            r0 = 1
            java.lang.Object r4 = com.google.appinventor.components.runtime.util.JsonUtil.getObjectFromJson(r4, r0)     // Catch: org.json.JSONException -> Le
            goto L1a
        Le:
            com.google.appinventor.components.runtime.errors.YailRuntimeError r3 = new com.google.appinventor.components.runtime.errors.YailRuntimeError
            java.lang.String r4 = "Value failed to convert from JSON."
            java.lang.String r0 = "JSON Retrieval Error."
            r3.<init>(r4, r0)
            throw r3
        L18:
            java.lang.String r4 = ""
        L1a:
            android.os.Handler r0 = r2.f290a
            com.google.appinventor.components.runtime.CloudDB$2 r1 = new com.google.appinventor.components.runtime.CloudDB$2
            r1.<init>()
            r0.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.appinventor.components.runtime.CloudDB.DataChanged(java.lang.String, java.lang.Object):void");
    }

    @SimpleEvent(description = "Indicates that an error occurred while communicating with the CloudDB Redis server.")
    public void CloudDBError(final String str) {
        Log.e(a, str);
        this.f290a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.3
            @Override // java.lang.Runnable
            public void run() {
                if (EventDispatcher.dispatchEvent(CloudDB.this, "CloudDBError", str)) {
                    return;
                }
                new Notifier(CloudDB.this.form).ShowAlert("CloudDBError: " + str);
            }
        });
    }

    private void c() {
        if (this.b.equals("")) {
            throw new RuntimeException("CloudDB ProjectID property cannot be blank.");
        }
        if (this.c.equals("")) {
            throw new RuntimeException("CloudDB Token property cannot be blank");
        }
    }

    public Form getForm() {
        return this.form;
    }

    public Jedis getJedis(boolean z) {
        String strSubstring;
        if (this.f298d) {
            return null;
        }
        try {
            if (this.c != null && !this.c.equals("") && this.c.substring(0, 1).equals("%")) {
                strSubstring = this.c.substring(1);
            } else {
                strSubstring = this.c;
            }
            if (this.f300f) {
                d();
                JedisShardInfo jedisShardInfo = new JedisShardInfo(this.h, this.f287a, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, true, this.f294a, (SSLParameters) null, (HostnameVerifier) null);
                jedisShardInfo.setPassword(strSubstring);
                return new Jedis(jedisShardInfo);
            }
            JedisShardInfo jedisShardInfo2 = new JedisShardInfo(this.h, this.f287a, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
            jedisShardInfo2.setPassword(strSubstring);
            return new Jedis(jedisShardInfo2);
        } catch (JedisDataException e2) {
            Log.e(a, "in getJedis()", e2);
            CloudDBError(e2.getMessage() + " CloudDB disabled, restart to re-enable.");
            this.f298d = true;
            return null;
        } catch (JedisConnectionException e3) {
            Log.e(a, "in getJedis()", e3);
            CloudDBError(e3.getMessage());
            return null;
        }
    }

    public synchronized Jedis getJedis() {
        if (this.f295a == null) {
            this.f295a = getJedis(true);
        }
        return this.f295a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        Jedis jedis = this.f295a;
        if (jedis == null) {
            return;
        }
        try {
            jedis.close();
        } catch (Exception unused) {
        }
        this.f295a = null;
        this.f290a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.CloudDB.4
            @Override // java.lang.Runnable
            public void run() {
                CloudDB.this.f293a.shutdownNow();
                CloudDB.this.f293a = Executors.newSingleThreadExecutor();
            }
        });
        a();
        if (z) {
            b();
        }
    }

    private YailList a(String str) {
        try {
            String strSubstring = str.startsWith("file://") ? str.substring(7) : str;
            if (!strSubstring.startsWith("/")) {
                throw new YailRuntimeError("Invalid fileName, was " + str, "ReadFrom");
            }
            String strM53a = m53a(strSubstring);
            return YailList.makeList(new Object[]{"." + strM53a, Base64.encodeToString(FileUtil.readFile(this.form, strSubstring), 0)});
        } catch (FileNotFoundException e2) {
            throw new YailRuntimeError(e2.getMessage(), "Read");
        } catch (IOException e3) {
            throw new YailRuntimeError(e3.getMessage(), "Read");
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private String m53a(String str) {
        String name = new java.io.File(str).getName();
        int iLastIndexOf = name.lastIndexOf(".");
        return iLastIndexOf == -1 ? "" : name.substring(iLastIndexOf + 1);
    }

    public ExecutorService getBackground() {
        return this.f293a;
    }

    public Object jEval(String str, String str2, int i2, String... strArr) throws JedisException {
        Jedis jedis = getJedis();
        try {
            return jedis.evalsha(str2, i2, strArr);
        } catch (JedisNoScriptException unused) {
            return jedis.eval(str, i2, strArr);
        }
    }

    private synchronized void d() {
        if (this.f294a != null) {
            return;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(d.getBytes("UTF-8"));
            Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
            byteArrayInputStream.close();
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(e.getBytes("UTF-8"));
            Certificate certificateGenerateCertificate2 = certificateFactory.generateCertificate(byteArrayInputStream2);
            byteArrayInputStream2.close();
            ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(f.getBytes("UTF-8"));
            Certificate certificateGenerateCertificate3 = certificateFactory.generateCertificate(byteArrayInputStream3);
            byteArrayInputStream3.close();
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            int i2 = 1;
            for (X509Certificate x509Certificate : m59a()) {
                keyStore.setCertificateEntry("root" + i2, x509Certificate);
                i2++;
            }
            keyStore.setCertificateEntry("comodo", certificateGenerateCertificate);
            keyStore.setCertificateEntry("inter", certificateGenerateCertificate2);
            keyStore.setCertificateEntry("dstx3", certificateGenerateCertificate3);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
            this.f294a = sSLContext.getSocketFactory();
        } catch (Exception e2) {
            Log.e(a, "Could not setup SSL Trust Store for CloudDB", e2);
            throw new YailRuntimeError("Could Not setup SSL Trust Store for CloudDB: ", e2.getMessage());
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private X509Certificate[] m59a() throws NoSuchAlgorithmException, KeyStoreException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            return ((X509TrustManager) trustManagerFactory.getTrustManagers()[0]).getAcceptedIssuers();
        } catch (Exception e2) {
            Log.e(a, "Getting System Certificates", e2);
            return new X509Certificate[0];
        }
    }
}
