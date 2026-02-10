package gnu.text;

import com.google.appinventor.components.runtime.Component;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;
import kotlinx.coroutines.DebugKt;

/* loaded from: classes.dex */
public class Options {
    public static final int BOOLEAN_OPTION = 1;
    public static final int STRING_OPTION = 2;
    public static final String UNKNOWN = "unknown option name";
    OptionInfo first;
    HashMap<String, OptionInfo> infoTable;
    OptionInfo last;
    Options previous;
    HashMap<String, Object> valueTable;

    public static final class OptionInfo {
        Object defaultValue;
        String documentation;
        String key;
        int kind;
        OptionInfo next;
    }

    public Options() {
    }

    public Options(Options options) {
        this.previous = options;
    }

    public OptionInfo add(String str, int i, String str2) {
        return add(str, i, null, str2);
    }

    public OptionInfo add(String str, int i, Object obj, String str2) {
        HashMap<String, OptionInfo> map = this.infoTable;
        if (map == null) {
            this.infoTable = new HashMap<>();
        } else if (map.get(str) != null) {
            throw new RuntimeException("duplicate option key: " + str);
        }
        OptionInfo optionInfo = new OptionInfo();
        optionInfo.key = str;
        optionInfo.kind = i;
        optionInfo.defaultValue = obj;
        optionInfo.documentation = str2;
        if (this.first == null) {
            this.first = optionInfo;
        } else {
            this.last.next = optionInfo;
        }
        this.last = optionInfo;
        this.infoTable.put(str, optionInfo);
        return optionInfo;
    }

    static Object valueOf(OptionInfo optionInfo, String str) {
        if ((optionInfo.kind & 1) == 0) {
            return str;
        }
        if (str == null || str.equals(Component.CHIP_TYPE_ACTION) || str.equals(DebugKt.DEBUG_PROPERTY_VALUE_ON) || str.equals("yes") || str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals(Component.CHIP_TYPE_CHOICE) || str.equals(DebugKt.DEBUG_PROPERTY_VALUE_OFF) || str.equals("no") || str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    private void error(String str, SourceMessages sourceMessages) {
        if (sourceMessages == null) {
            throw new RuntimeException(str);
        }
        sourceMessages.error('e', str);
    }

    public void set(String str, Object obj) {
        set(str, obj, null);
    }

    public void set(String str, Object obj, SourceMessages sourceMessages) {
        OptionInfo info = getInfo(str);
        if (info == null) {
            error("invalid option key: " + str, sourceMessages);
            return;
        }
        if ((info.kind & 1) != 0) {
            if (obj instanceof String) {
                obj = valueOf(info, (String) obj);
            }
            if (!(obj instanceof Boolean)) {
                error("value for option " + str + " must be boolean or yes/no/true/false/on/off/1/0", sourceMessages);
                return;
            }
        } else if (obj == null) {
            obj = "";
        }
        if (this.valueTable == null) {
            this.valueTable = new HashMap<>();
        }
        this.valueTable.put(str, obj);
    }

    public void reset(String str, Object obj) {
        if (this.valueTable == null) {
            this.valueTable = new HashMap<>();
        }
        if (obj == null) {
            this.valueTable.remove(str);
        } else {
            this.valueTable.put(str, obj);
        }
    }

    public String set(String str, String str2) {
        OptionInfo info = getInfo(str);
        if (info == null) {
            return UNKNOWN;
        }
        Object objValueOf = valueOf(info, str2);
        if (objValueOf == null && (info.kind & 1) != 0) {
            return "value of option " + str + " must be yes/no/true/false/on/off/1/0";
        }
        if (this.valueTable == null) {
            this.valueTable = new HashMap<>();
        }
        this.valueTable.put(str, objValueOf);
        return null;
    }

    public OptionInfo getInfo(String str) {
        Options options;
        HashMap<String, OptionInfo> map = this.infoTable;
        OptionInfo info = map == null ? null : map.get(str);
        if (info == null && (options = this.previous) != null) {
            info = options.getInfo(str);
        }
        return info;
    }

    public Object get(String str, Object obj) {
        OptionInfo info = getInfo(str);
        if (info == null) {
            throw new RuntimeException("invalid option key: " + str);
        }
        return get(info, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        if (r1.defaultValue == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
    
        r6 = r1.defaultValue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0024, code lost:
    
        r0 = r0.previous;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object get(gnu.text.Options.OptionInfo r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = r4
        L1:
            if (r0 == 0) goto L27
            r1 = r5
        L4:
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r0.valueTable
            if (r2 != 0) goto La
            r2 = 0
            goto L10
        La:
            java.lang.String r3 = r1.key
            java.lang.Object r2 = r2.get(r3)
        L10:
            if (r2 == 0) goto L13
            return r2
        L13:
            java.lang.Object r2 = r1.defaultValue
            boolean r2 = r2 instanceof gnu.text.Options.OptionInfo
            if (r2 == 0) goto L1e
            java.lang.Object r1 = r1.defaultValue
            gnu.text.Options$OptionInfo r1 = (gnu.text.Options.OptionInfo) r1
            goto L4
        L1e:
            java.lang.Object r2 = r1.defaultValue
            if (r2 == 0) goto L24
            java.lang.Object r6 = r1.defaultValue
        L24:
            gnu.text.Options r0 = r0.previous
            goto L1
        L27:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.text.Options.get(gnu.text.Options$OptionInfo, java.lang.Object):java.lang.Object");
    }

    public Object get(OptionInfo optionInfo) {
        return get(optionInfo, (Object) null);
    }

    public Object getLocal(String str) {
        HashMap<String, Object> map = this.valueTable;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public boolean getBoolean(String str) {
        return ((Boolean) get(str, Boolean.FALSE)).booleanValue();
    }

    public boolean getBoolean(String str, boolean z) {
        return ((Boolean) get(str, z ? Boolean.TRUE : Boolean.FALSE)).booleanValue();
    }

    public boolean getBoolean(OptionInfo optionInfo, boolean z) {
        return ((Boolean) get(optionInfo, z ? Boolean.TRUE : Boolean.FALSE)).booleanValue();
    }

    public boolean getBoolean(OptionInfo optionInfo) {
        Object obj = get(optionInfo, (Object) null);
        if (obj == null) {
            return false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public void pushOptionValues(Vector vector) {
        int size = vector.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String str = (String) vector.elementAt(i);
            int i3 = i2 + 1;
            vector.setElementAt(vector.elementAt(i2), i2);
            set(str, vector.elementAt(i3));
            i = i3 + 1;
        }
    }

    public void popOptionValues(Vector vector) {
        int size = vector.size();
        while (true) {
            size -= 3;
            if (size < 0) {
                return;
            }
            String str = (String) vector.elementAt(size);
            int i = size + 1;
            Object objElementAt = vector.elementAt(i);
            vector.setElementAt(null, i);
            reset(str, objElementAt);
        }
    }

    public ArrayList<String> keys() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (Options options = this; options != null; options = options.previous) {
            HashMap<String, OptionInfo> map = options.infoTable;
            if (map != null) {
                for (String str : map.keySet()) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    public String getDoc(String str) {
        OptionInfo info = getInfo(str);
        if (str == null) {
            return null;
        }
        return info.documentation;
    }
}
