package gnu.text;

import gnu.lists.FString;
import gnu.mapping.WrappedException;
import gnu.mapping.WrongType;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;

/* loaded from: classes.dex */
public class FilePath extends Path implements Comparable<FilePath> {
    final File file;
    final String path;

    private FilePath(File file) {
        this.file = file;
        this.path = file.toString();
    }

    private FilePath(File file, String str) {
        this.file = file;
        this.path = str;
    }

    public static FilePath valueOf(String str) {
        return new FilePath(new File(str), str);
    }

    public static FilePath valueOf(File file) {
        return new FilePath(file);
    }

    public static FilePath coerceToFilePathOrNull(Object obj) {
        String string;
        if (obj instanceof FilePath) {
            return (FilePath) obj;
        }
        if (obj instanceof URIPath) {
            return valueOf(new File(((URIPath) obj).uri));
        }
        if (obj instanceof URI) {
            return valueOf(new File((URI) obj));
        }
        if (obj instanceof File) {
            return valueOf((File) obj);
        }
        if (obj instanceof FString) {
            string = obj.toString();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            string = (String) obj;
        }
        return valueOf(string);
    }

    public static FilePath makeFilePath(Object obj) {
        FilePath filePathCoerceToFilePathOrNull = coerceToFilePathOrNull(obj);
        if (filePathCoerceToFilePathOrNull != null) {
            return filePathCoerceToFilePathOrNull;
        }
        throw new WrongType((String) null, -4, obj, "filepath");
    }

    @Override // gnu.text.Path
    public boolean isAbsolute() {
        return this == Path.userDirPath || this.file.isAbsolute();
    }

    @Override // gnu.text.Path
    public boolean isDirectory() {
        int length;
        if (this.file.isDirectory()) {
            return true;
        }
        if (this.file.exists() || (length = this.path.length()) <= 0) {
            return false;
        }
        char cCharAt = this.path.charAt(length - 1);
        return cCharAt == '/' || cCharAt == File.separatorChar;
    }

    @Override // gnu.text.Path
    public boolean delete() {
        return toFile().delete();
    }

    @Override // gnu.text.Path
    public long getLastModified() {
        return this.file.lastModified();
    }

    @Override // gnu.text.Path
    public boolean exists() {
        return this.file.exists();
    }

    @Override // gnu.text.Path
    public long getContentLength() {
        long length = this.file.length();
        if (length != 0 || this.file.exists()) {
            return length;
        }
        return -1L;
    }

    @Override // gnu.text.Path
    public String getPath() {
        return this.file.getPath();
    }

    @Override // gnu.text.Path
    public String getLast() {
        return this.file.getName();
    }

    @Override // gnu.text.Path
    public FilePath getParent() {
        File parentFile = this.file.getParentFile();
        if (parentFile == null) {
            return null;
        }
        return valueOf(parentFile);
    }

    @Override // java.lang.Comparable
    public int compareTo(FilePath filePath) {
        return this.file.compareTo(filePath.file);
    }

    public boolean equals(Object obj) {
        return (obj instanceof FilePath) && this.file.equals(((FilePath) obj).file);
    }

    public int hashCode() {
        return this.file.hashCode();
    }

    public String toString() {
        return this.path;
    }

    public File toFile() {
        return this.file;
    }

    @Override // gnu.text.Path
    public URL toURL() {
        if (this == Path.userDirPath) {
            return resolve("").toURL();
        }
        if (!isAbsolute()) {
            return getAbsolute().toURL();
        }
        try {
            return this.file.toURI().toURL();
        } catch (Throwable th) {
            throw WrappedException.wrapIfNeeded(th);
        }
    }

    private static URI toUri(File file) {
        try {
            if (file.isAbsolute()) {
                return file.toURI();
            }
            String string = file.toString();
            char c = File.separatorChar;
            if (c != '/') {
                string = string.replace(c, '/');
            }
            return new URI(null, null, string, null);
        } catch (Throwable th) {
            throw WrappedException.wrapIfNeeded(th);
        }
    }

    @Override // gnu.text.Path
    public URI toUri() {
        if (this == Path.userDirPath) {
            return resolve("").toURI();
        }
        return toUri(this.file);
    }

    @Override // gnu.text.Path
    public InputStream openInputStream() throws IOException {
        return new FileInputStream(this.file);
    }

    @Override // gnu.text.Path
    public OutputStream openOutputStream() throws IOException {
        return new FileOutputStream(this.file);
    }

    @Override // gnu.text.Path
    public String getScheme() {
        if (isAbsolute()) {
            return "file";
        }
        return null;
    }

    @Override // gnu.text.Path
    public Path resolve(String str) {
        File file;
        if (Path.uriSchemeSpecified(str)) {
            return URLPath.valueOf(str);
        }
        File file2 = new File(str);
        if (file2.isAbsolute()) {
            return valueOf(file2);
        }
        char c = File.separatorChar;
        if (c != '/') {
            str = str.replace('/', c);
        }
        if (this == Path.userDirPath) {
            file = new File(System.getProperty("user.dir"), str);
        } else {
            file = new File(isDirectory() ? this.file : this.file.getParentFile(), str);
        }
        return valueOf(file);
    }

    @Override // gnu.text.Path
    public Path getCanonical() {
        try {
            File canonicalFile = this.file.getCanonicalFile();
            if (!canonicalFile.equals(this.file)) {
                return valueOf(canonicalFile);
            }
        } catch (Throwable unused) {
        }
        return this;
    }
}
