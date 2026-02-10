package gnu.text;

import gnu.lists.FString;
import gnu.mapping.WrappedException;
import gnu.mapping.WrongType;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/* loaded from: classes.dex */
public abstract class Path {
    public static Path defaultPath;
    private static ThreadLocal<Path> pathLocation;
    public static final FilePath userDirPath;

    public boolean delete() {
        return false;
    }

    public String getAuthority() {
        return null;
    }

    public long getContentLength() {
        return -1L;
    }

    public String getFragment() {
        return null;
    }

    public String getHost() {
        return null;
    }

    public abstract long getLastModified();

    public abstract String getPath();

    public int getPort() {
        return -1;
    }

    public String getQuery() {
        return null;
    }

    public abstract String getScheme();

    public String getUserInfo() {
        return null;
    }

    public abstract boolean isAbsolute();

    public abstract InputStream openInputStream() throws IOException;

    public abstract OutputStream openOutputStream() throws IOException;

    public abstract Path resolve(String str);

    public abstract URL toURL();

    public abstract URI toUri();

    static {
        FilePath filePathValueOf = FilePath.valueOf(new File("."));
        userDirPath = filePathValueOf;
        defaultPath = filePathValueOf;
        pathLocation = new ThreadLocal<>();
    }

    protected Path() {
    }

    public static Path currentPath() {
        Path path = pathLocation.get();
        return path != null ? path : defaultPath;
    }

    public static void setCurrentPath(Path path) {
        pathLocation.set(path);
    }

    public static Path coerceToPathOrNull(Object obj) {
        String string;
        if (obj instanceof Path) {
            return (Path) obj;
        }
        if (obj instanceof URL) {
            return URLPath.valueOf((URL) obj);
        }
        if (obj instanceof URI) {
            return URIPath.valueOf((URI) obj);
        }
        if (obj instanceof File) {
            return FilePath.valueOf((File) obj);
        }
        if (obj instanceof FString) {
            string = obj.toString();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            string = (String) obj;
        }
        if (uriSchemeSpecified(string)) {
            return URIPath.valueOf(string);
        }
        return FilePath.valueOf(string);
    }

    public static Path valueOf(Object obj) {
        Path pathCoerceToPathOrNull = coerceToPathOrNull(obj);
        if (pathCoerceToPathOrNull != null) {
            return pathCoerceToPathOrNull;
        }
        throw new WrongType((String) null, -4, obj, "path");
    }

    public static URL toURL(String str) {
        try {
            if (!uriSchemeSpecified(str)) {
                Path pathResolve = currentPath().resolve(str);
                if (pathResolve.isAbsolute()) {
                    return pathResolve.toURL();
                }
                str = pathResolve.toString();
            }
            return new URL(str);
        } catch (Throwable th) {
            throw WrappedException.wrapIfNeeded(th);
        }
    }

    public static int uriSchemeLength(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ':') {
                return i;
            }
            if (i == 0) {
                if (!Character.isLetter(cCharAt)) {
                    return -1;
                }
            } else {
                if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '+' && cCharAt != '-' && cCharAt != '.') {
                    return -1;
                }
            }
        }
        return -1;
    }

    public static boolean uriSchemeSpecified(String str) {
        int iUriSchemeLength = uriSchemeLength(str);
        if (iUriSchemeLength != 1 || File.separatorChar != '\\') {
            return iUriSchemeLength > 0;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt < 'a' || cCharAt > 'z') {
            return cCharAt < 'A' || cCharAt > 'Z';
        }
        return false;
    }

    public boolean isDirectory() {
        String string = toString();
        int length = string.length();
        if (length <= 0) {
            return false;
        }
        char cCharAt = string.charAt(length - 1);
        return cCharAt == '/' || cCharAt == File.separatorChar;
    }

    public boolean exists() {
        return getLastModified() != 0;
    }

    public Path getDirectory() {
        return isDirectory() ? this : resolve("");
    }

    public Path getParent() {
        return resolve(isDirectory() ? ".." : "");
    }

    public String getLast() {
        int i;
        int i2;
        String path = getPath();
        if (path == null) {
            return null;
        }
        int length = path.length();
        int i3 = length;
        do {
            i = i3;
            while (true) {
                i3--;
                if (i3 <= 0) {
                    return "";
                }
                char cCharAt = path.charAt(i3);
                if (cCharAt == '/' || ((this instanceof FilePath) && cCharAt == File.separatorChar)) {
                    break;
                }
            }
            i2 = i3 + 1;
        } while (i2 == length);
        return path.substring(i2, i);
    }

    public String getExtension() {
        boolean z;
        String path = getPath();
        if (path == null) {
            return null;
        }
        int length = path.length();
        do {
            length--;
            if (length <= 0) {
                return null;
            }
            char cCharAt = path.charAt(length);
            z = false;
            if (cCharAt == '.') {
                cCharAt = path.charAt(length - 1);
                z = true;
            }
            if (cCharAt == '/' || ((this instanceof FilePath) && cCharAt == File.separatorChar)) {
                return null;
            }
        } while (!z);
        return path.substring(length + 1);
    }

    public final URI toURI() {
        return toUri();
    }

    public String toURIString() {
        return toUri().toString();
    }

    public Path resolve(Path path) {
        return path.isAbsolute() ? path : resolve(path.toString());
    }

    public static InputStream openInputStream(Object obj) throws IOException {
        return valueOf(obj).openInputStream();
    }

    public Reader openReader(boolean z) throws IOException {
        throw new UnsupportedOperationException();
    }

    public Writer openWriter() throws IOException {
        return new OutputStreamWriter(openOutputStream());
    }

    public CharSequence getCharContent(boolean z) throws IOException {
        throw new UnsupportedOperationException();
    }

    public static String relativize(String str, String str2) throws URISyntaxException, IOException {
        char cCharAt;
        String string = new URI(str2).normalize().toString();
        String string2 = URLPath.valueOf(str).toURI().normalize().toString();
        int length = string.length();
        int length2 = string2.length();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length && i3 < length2 && (cCharAt = string.charAt(i3)) == string2.charAt(i3); i3++) {
            if (cCharAt == '/') {
                i = i3;
            }
            if (cCharAt == ':') {
                i2 = i3;
            }
        }
        if (i2 <= 0) {
            return str;
        }
        int i4 = i2 + 2;
        if (i <= i4 && length > i4 && string.charAt(i4) == '/') {
            return str;
        }
        int i5 = i + 1;
        String strSubstring = string.substring(i5);
        String strSubstring2 = string2.substring(i5);
        StringBuilder sb = new StringBuilder();
        int length3 = strSubstring.length();
        while (true) {
            length3--;
            if (length3 >= 0) {
                if (strSubstring.charAt(length3) == '/') {
                    sb.append("../");
                }
            } else {
                sb.append(strSubstring2);
                return sb.toString();
            }
        }
    }

    public String getName() {
        return toString();
    }

    public Path getAbsolute() {
        if (this == userDirPath) {
            return resolve("");
        }
        return currentPath().resolve(this);
    }

    public Path getCanonical() {
        return getAbsolute();
    }
}
