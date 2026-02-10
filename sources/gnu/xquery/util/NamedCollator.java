package gnu.xquery.util;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.text.CollationKey;
import java.text.Collator;
import kotlin.jvm.internal.CharCompanionObject;

/* loaded from: classes.dex */
public class NamedCollator extends Collator implements Externalizable {
    public static final String UNICODE_CODEPOINT_COLLATION = "http://www.w3.org/2005/xpath-functions/collation/codepoint";
    public static final NamedCollator codepointCollation;
    Collator collator;
    String name;

    public static NamedCollator make(String str) {
        NamedCollator namedCollator = new NamedCollator();
        namedCollator.name = str;
        namedCollator.resolve();
        return namedCollator;
    }

    public String getName() {
        return this.name;
    }

    public static NamedCollator find(String str) {
        return make(str);
    }

    static {
        NamedCollator namedCollator = new NamedCollator();
        codepointCollation = namedCollator;
        namedCollator.name = UNICODE_CODEPOINT_COLLATION;
    }

    public void resolve() {
        String str = this.name;
        if (str == null || str.equals(UNICODE_CODEPOINT_COLLATION)) {
            return;
        }
        throw new RuntimeException("unknown collation: " + this.name);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    public static int codepointCompare(String str, String str2) {
        char cCharAt;
        int i;
        int length = str.length();
        int length2 = str2.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 != length) {
            if (i3 == length2) {
                return 1;
            }
            int i4 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296 || cCharAt2 >= 56320 || i4 >= length) {
                cCharAt = cCharAt2;
                i2 = i4;
            } else {
                int i5 = i4 + 1;
                cCharAt = ((cCharAt2 - 55296) * 1024) + (str.charAt(i4) - CharCompanionObject.MIN_LOW_SURROGATE) + 65536;
                i2 = i5;
            }
            int i6 = i3 + 1;
            int iCharAt = str2.charAt(i3);
            if (iCharAt < 55296 || iCharAt >= 56320 || i6 >= length2) {
                i = i6;
            } else {
                i = i6 + 1;
                iCharAt = ((iCharAt - 55296) * 1024) + (str2.charAt(i6) - CharCompanionObject.MIN_LOW_SURROGATE) + 65536;
            }
            if (cCharAt != iCharAt) {
                return cCharAt < iCharAt ? -1 : 1;
            }
            i3 = i;
        }
        return i3 == length2 ? 0 : -1;
    }

    @Override // java.text.Collator
    public int compare(String str, String str2) {
        Collator collator = this.collator;
        if (collator != null) {
            return collator.compare(str, str2);
        }
        return codepointCompare(str, str2);
    }

    @Override // java.text.Collator
    public CollationKey getCollationKey(String str) {
        return this.collator.getCollationKey(str);
    }

    @Override // java.text.Collator
    public int hashCode() {
        Collator collator = this.collator;
        if (collator != null) {
            return collator.hashCode();
        }
        return 0;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeUTF(this.name);
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        this.name = objectInput.readUTF();
        resolve();
    }
}
