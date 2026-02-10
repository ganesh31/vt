package gnu.text;

import gnu.bytecode.Access;
import gnu.lists.FString;
import gnu.mapping.WrappedException;
import gnu.mapping.WrongType;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.CharCompanionObject;

/* loaded from: classes.dex */
public class URIPath extends Path implements Comparable<URIPath> {
    final URI uri;

    URIPath(URI uri) {
        this.uri = uri;
    }

    public static URIPath coerceToURIPathOrNull(Object obj) {
        String string;
        if (obj instanceof URIPath) {
            return (URIPath) obj;
        }
        if (obj instanceof URL) {
            return URLPath.valueOf((URL) obj);
        }
        if (obj instanceof URI) {
            return valueOf((URI) obj);
        }
        if ((obj instanceof File) || (obj instanceof Path) || (obj instanceof FString)) {
            string = obj.toString();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            string = (String) obj;
        }
        return valueOf(string);
    }

    public static URIPath makeURI(Object obj) {
        URIPath uRIPathCoerceToURIPathOrNull = coerceToURIPathOrNull(obj);
        if (uRIPathCoerceToURIPathOrNull != null) {
            return uRIPathCoerceToURIPathOrNull;
        }
        throw new WrongType((String) null, -4, obj, "URI");
    }

    public static URIPath valueOf(URI uri) {
        return new URIPath(uri);
    }

    public static URIPath valueOf(String str) {
        try {
            return new URIStringPath(new URI(encodeForUri(str, Access.INNERCLASS_CONTEXT)), str);
        } catch (Throwable th) {
            throw WrappedException.wrapIfNeeded(th);
        }
    }

    @Override // gnu.text.Path
    public boolean isAbsolute() {
        return this.uri.isAbsolute();
    }

    @Override // gnu.text.Path
    public boolean exists() {
        try {
            URLConnection uRLConnectionOpenConnection = toURL().openConnection();
            return uRLConnectionOpenConnection instanceof HttpURLConnection ? ((HttpURLConnection) uRLConnectionOpenConnection).getResponseCode() == 200 : uRLConnectionOpenConnection.getLastModified() != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // gnu.text.Path
    public long getLastModified() {
        return URLPath.getLastModified(toURL());
    }

    @Override // gnu.text.Path
    public long getContentLength() {
        return URLPath.getContentLength(toURL());
    }

    @Override // gnu.text.Path
    public URI toUri() {
        return this.uri;
    }

    @Override // gnu.text.Path
    public String toURIString() {
        return this.uri.toString();
    }

    @Override // gnu.text.Path
    public Path resolve(String str) {
        if (Path.uriSchemeSpecified(str)) {
            return valueOf(str);
        }
        char c = File.separatorChar;
        if (c != '/') {
            if (str.length() >= 2 && ((str.charAt(1) == ':' && Character.isLetter(str.charAt(0))) || (str.charAt(0) == c && str.charAt(1) == c))) {
                return FilePath.valueOf(new File(str));
            }
            str = str.replace(c, '/');
        }
        try {
            return valueOf(this.uri.resolve(new URI(null, str, null)));
        } catch (Throwable th) {
            throw WrappedException.wrapIfNeeded(th);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(URIPath uRIPath) {
        return this.uri.compareTo(uRIPath.uri);
    }

    public boolean equals(Object obj) {
        return (obj instanceof URIPath) && this.uri.equals(((URIPath) obj).uri);
    }

    public int hashCode() {
        return this.uri.hashCode();
    }

    public String toString() {
        return toURIString();
    }

    @Override // gnu.text.Path
    public URL toURL() {
        return Path.toURL(this.uri.toString());
    }

    @Override // gnu.text.Path
    public InputStream openInputStream() throws IOException {
        return URLPath.openInputStream(toURL());
    }

    @Override // gnu.text.Path
    public OutputStream openOutputStream() throws IOException {
        return URLPath.openOutputStream(toURL());
    }

    @Override // gnu.text.Path
    public String getScheme() {
        return this.uri.getScheme();
    }

    @Override // gnu.text.Path
    public String getHost() {
        return this.uri.getHost();
    }

    @Override // gnu.text.Path
    public String getAuthority() {
        return this.uri.getAuthority();
    }

    @Override // gnu.text.Path
    public String getUserInfo() {
        return this.uri.getUserInfo();
    }

    @Override // gnu.text.Path
    public int getPort() {
        return this.uri.getPort();
    }

    @Override // gnu.text.Path
    public String getPath() {
        return this.uri.getPath();
    }

    @Override // gnu.text.Path
    public String getQuery() {
        return this.uri.getQuery();
    }

    @Override // gnu.text.Path
    public String getFragment() {
        return this.uri.getFragment();
    }

    @Override // gnu.text.Path
    public Path getCanonical() {
        if (isAbsolute()) {
            URI uriNormalize = this.uri.normalize();
            return uriNormalize == this.uri ? this : valueOf(uriNormalize);
        }
        return getAbsolute().getCanonical();
    }

    public static String encodeForUri(String str, char c) {
        int i;
        int i2;
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3 = i) {
            i = i3 + 1;
            int iCharAt = str.charAt(i3);
            if (iCharAt >= 55296 && iCharAt < 56320 && i < length) {
                iCharAt = ((iCharAt - 55296) * 1024) + (str.charAt(i) - CharCompanionObject.MIN_LOW_SURROGATE) + 65536;
                i++;
            }
            if (c != 'H' ? !((iCharAt < 97 || iCharAt > 122) && ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 48 || iCharAt > 57) && iCharAt != 45 && iCharAt != 95 && iCharAt != 46 && iCharAt != 126 && (c != 'I' || (iCharAt != 59 && iCharAt != 47 && iCharAt != 63 && iCharAt != 58 && iCharAt != 42 && iCharAt != 39 && iCharAt != 40 && iCharAt != 41 && iCharAt != 64 && iCharAt != 38 && iCharAt != 61 && iCharAt != 43 && iCharAt != 36 && iCharAt != 44 && iCharAt != 91 && iCharAt != 93 && iCharAt != 35 && iCharAt != 33 && iCharAt != 37))))) : !(iCharAt < 32 || iCharAt > 126)) {
                stringBuffer.append((char) iCharAt);
            } else {
                int length2 = stringBuffer.length();
                if (iCharAt >= 128) {
                }
                int i4 = 0;
                do {
                    if (iCharAt < (1 << (i4 == 0 ? 7 : 6 - i4))) {
                        if (i4 > 0) {
                            iCharAt |= (65408 >> i4) & 255;
                        }
                        i2 = iCharAt;
                        iCharAt = 0;
                    } else {
                        i2 = (iCharAt & 63) | 128;
                        iCharAt >>= 6;
                    }
                    i4++;
                    for (int i5 = 0; i5 <= 1; i5++) {
                        int i6 = i2 & 15;
                        stringBuffer.insert(length2, (char) (i6 <= 9 ? i6 + 48 : (i6 - 10) + 65));
                        i2 >>= 4;
                    }
                    stringBuffer.insert(length2, '%');
                } while (iCharAt != 0);
            }
        }
        return stringBuffer.toString();
    }
}
