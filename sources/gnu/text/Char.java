package gnu.text;

import androidx.core.app.NotificationCompat;
import gnu.lists.Consumer;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import kotlin.jvm.internal.CharCompanionObject;

/* loaded from: classes.dex */
public class Char implements Comparable, Externalizable {
    static char[] charNameValues;
    static String[] charNames;
    int value;
    static CharMap hashTable = new CharMap();
    static Char[] ascii = new Char[128];

    public Char() {
    }

    Char(int i) {
        this.value = i;
    }

    public void print(Consumer consumer) {
        print(this.value, consumer);
    }

    public static void print(int i, Consumer consumer) {
        if (i >= 65536) {
            consumer.write((char) (((i - 65536) >> 10) + 55296));
            consumer.write((char) ((i & 1023) + 56320));
        } else {
            consumer.write((char) i);
        }
    }

    public final char charValue() {
        return (char) this.value;
    }

    public final int intValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value;
    }

    static {
        int i = 128;
        while (true) {
            i--;
            if (i >= 0) {
                ascii[i] = new Char(i);
            } else {
                charNameValues = new char[]{' ', '\t', '\n', '\n', '\r', '\f', '\b', 27, 127, 127, 127, 7, 7, 11, 0};
                charNames = new String[]{"space", "tab", "newline", "linefeed", "return", "page", "backspace", "esc", "delete", "del", "rubout", NotificationCompat.CATEGORY_ALARM, "bel", "vtab", "nul"};
                return;
            }
        }
    }

    public static Char make(int i) {
        Char r2;
        if (i < 128) {
            return ascii[i];
        }
        synchronized (hashTable) {
            r2 = hashTable.get(i);
        }
        return r2;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof Char) && ((Char) obj).intValue() == this.value;
    }

    public static int nameToChar(String str) {
        char cCharAt;
        int length = charNames.length;
        do {
            length--;
            if (length < 0) {
                int length2 = charNames.length;
                do {
                    length2--;
                    if (length2 < 0) {
                        int length3 = str.length();
                        if (length3 > 1 && str.charAt(0) == 'u') {
                            int i = 0;
                            for (int i2 = 1; i2 != length3; i2++) {
                                int iDigit = Character.digit(str.charAt(i2), 16);
                                if (iDigit >= 0) {
                                    i = (i << 4) + iDigit;
                                }
                            }
                            return i;
                        }
                        if (length3 == 3 && str.charAt(1) == '-' && ((cCharAt = str.charAt(0)) == 'c' || cCharAt == 'C')) {
                            return str.charAt(2) & 31;
                        }
                        return -1;
                    }
                } while (!charNames[length2].equalsIgnoreCase(str));
                return charNameValues[length2];
            }
        } while (!charNames[length].equals(str));
        return charNameValues[length];
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('\'');
        int i = this.value;
        if (i >= 32 && i < 127 && i != 39) {
            stringBuffer.append((char) i);
        } else {
            stringBuffer.append('\\');
            int i2 = this.value;
            if (i2 == 39) {
                stringBuffer.append('\'');
            } else if (i2 == 10) {
                stringBuffer.append('n');
            } else if (i2 == 13) {
                stringBuffer.append('r');
            } else if (i2 == 9) {
                stringBuffer.append('t');
            } else if (i2 < 256) {
                String octalString = Integer.toOctalString(i2);
                int length = 3 - octalString.length();
                while (true) {
                    length--;
                    if (length < 0) {
                        break;
                    }
                    stringBuffer.append('0');
                }
                stringBuffer.append(octalString);
            } else {
                stringBuffer.append('u');
                String hexString = Integer.toHexString(this.value);
                int length2 = 4 - hexString.length();
                while (true) {
                    length2--;
                    if (length2 < 0) {
                        break;
                    }
                    stringBuffer.append('0');
                }
                stringBuffer.append(hexString);
            }
        }
        stringBuffer.append('\'');
        return stringBuffer.toString();
    }

    public static String toScmReadableString(int i) {
        StringBuffer stringBuffer = new StringBuffer(20);
        stringBuffer.append("#\\");
        int i2 = 0;
        while (true) {
            char[] cArr = charNameValues;
            if (i2 < cArr.length) {
                if (((char) i) == cArr[i2]) {
                    stringBuffer.append(charNames[i2]);
                    return stringBuffer.toString();
                }
                i2++;
            } else {
                if (i < 32 || i > 127) {
                    stringBuffer.append('x');
                    stringBuffer.append(Integer.toString(i, 16));
                } else {
                    stringBuffer.append((char) i);
                }
                return stringBuffer.toString();
            }
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        int i = this.value;
        if (i > 55296) {
            if (i > 65535) {
                objectOutput.writeChar(((i - 65536) >> 10) + 55296);
                this.value = (this.value & 1023) + 56320;
            } else if (i <= 56319) {
                objectOutput.writeChar(i);
                this.value = 0;
            }
        }
        objectOutput.writeChar(this.value);
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        char c;
        char c2 = objectInput.readChar();
        this.value = c2;
        if (c2 < 55296 || c2 >= 56319 || (c = objectInput.readChar()) < 56320 || c > 57343) {
            return;
        }
        this.value = ((this.value - 55296) << 10) + (c - CharCompanionObject.MIN_LOW_SURROGATE) + 65536;
    }

    public Object readResolve() throws ObjectStreamException {
        return make(this.value);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.value - ((Char) obj).value;
    }
}
