package com.google.appinventor.components.runtime.util;

import androidx.work.Data;
import com.google.appinventor.components.runtime.collect.Lists;
import com.google.appinventor.components.runtime.repackaged.org.json.HTTP;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class CsvUtil {
    private CsvUtil() {
    }

    public static YailList fromCsvTable(String str) throws Exception {
        a aVar = new a(new StringReader(str));
        ArrayList arrayList = new ArrayList();
        while (aVar.hasNext()) {
            arrayList.add(YailList.makeList((List) aVar.next()));
        }
        aVar.throwAnyProblem();
        return YailList.makeList((List) arrayList);
    }

    public static YailList fromCsvRow(String str) throws Exception {
        a aVar = new a(new StringReader(str));
        if (aVar.hasNext()) {
            YailList yailListMakeList = YailList.makeList((List) aVar.next());
            if (aVar.hasNext()) {
                throw new IllegalArgumentException("CSV text has multiple rows. Expected just one row.");
            }
            aVar.throwAnyProblem();
            return yailListMakeList;
        }
        throw new IllegalArgumentException("CSV text cannot be parsed as a row.");
    }

    public static String toCsvRow(YailList yailList) {
        StringBuilder sb = new StringBuilder();
        a(yailList, sb);
        return sb.toString();
    }

    public static String toCsvTable(YailList yailList) {
        StringBuilder sb = new StringBuilder();
        for (Object obj : yailList.toArray()) {
            a((YailList) obj, sb);
            sb.append(HTTP.CRLF);
        }
        return sb.toString();
    }

    private static void a(YailList yailList, StringBuilder sb) {
        Object[] array = yailList.toArray();
        int length = array.length;
        String str = "";
        int i = 0;
        while (i < length) {
            String strReplaceAll = array[i].toString().replaceAll("\"", "\"\"");
            sb.append(str);
            sb.append("\"");
            sb.append(strReplaceAll);
            sb.append("\"");
            i++;
            str = ",";
        }
    }

    private static class a implements Iterator<List<String>> {
        private int a;

        /* renamed from: a, reason: collision with other field name */
        private long f1850a;

        /* renamed from: a, reason: collision with other field name */
        private final Reader f1851a;

        /* renamed from: a, reason: collision with other field name */
        private Exception f1852a;
        private int b;

        /* renamed from: a, reason: collision with other field name */
        private final Pattern f1853a = Pattern.compile("\"\"");

        /* renamed from: a, reason: collision with other field name */
        private final char[] f1855a = new char[Data.MAX_DATA_BYTES];

        /* renamed from: a, reason: collision with other field name */
        private boolean f1854a = true;
        private int c = -1;
        private int d = -1;

        public a(Reader reader) {
            this.f1851a = reader;
        }

        public void skip(long j) throws IOException {
            while (j > 0) {
                Reader reader = this.f1851a;
                char[] cArr = this.f1855a;
                int i = reader.read(cArr, 0, Math.min((int) j, cArr.length));
                if (i < 0) {
                    return;
                }
                long j2 = i;
                this.f1850a += j2;
                j -= j2;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.b == 0) {
                a();
            }
            int i = this.a;
            return (i < this.b || a(i) < this.b) && m245a();
        }

        @Override // java.util.Iterator
        public List<String> next() {
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            do {
                boolean z = true;
                if (this.f1855a[this.a] != '\"') {
                    arrayListNewArrayList.add(new String(this.f1855a, this.a, this.c).trim());
                } else {
                    arrayListNewArrayList.add(this.f1853a.matcher(new String(this.f1855a, this.a + 1, this.c - 2)).replaceAll("\"").trim());
                }
                int i = this.d;
                boolean z2 = i > 0 && this.f1855a[(this.a + i) - 1] == ',';
                int i2 = this.a + this.d;
                this.a = i2;
                this.c = -1;
                this.d = -1;
                int i3 = this.b;
                if (i2 >= i3 && a(i2) >= this.b) {
                    z = false;
                }
                if (!z && this.f1855a[i3 - 1] == ',') {
                    arrayListNewArrayList.add("");
                }
                if (!z2 || !z) {
                    break;
                }
            } while (m245a());
            return arrayListNewArrayList;
        }

        public long getCharPosition() {
            return this.f1850a + this.a;
        }

        private int a(int i) throws IOException {
            if (this.a > 0) {
                i = b(i);
            }
            a();
            return i;
        }

        private int b(int i) {
            int i2 = this.a;
            this.a = 0;
            int i3 = this.b - i2;
            if (i3 > 0) {
                char[] cArr = this.f1855a;
                System.arraycopy(cArr, i2, cArr, 0, i3);
            }
            this.b -= i2;
            this.f1850a += i2;
            return i - i2;
        }

        private void a() throws IOException {
            int length = this.f1855a.length - this.b;
            while (this.f1854a && length > 0) {
                try {
                    int i = this.f1851a.read(this.f1855a, this.b, length);
                    if (i == -1) {
                        this.f1854a = false;
                    } else {
                        this.b += i;
                        length -= i;
                    }
                } catch (IOException e) {
                    this.f1852a = e;
                    this.f1854a = false;
                }
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        private boolean m245a() {
            char[] cArr = this.f1855a;
            int i = this.a;
            return cArr[i] == '\"' ? m246a(i + 1) : m248c(i);
        }

        /* renamed from: a, reason: collision with other method in class */
        private boolean m246a(int i) {
            while (true) {
                if (i < this.b || (i = a(i)) < this.b) {
                    if (this.f1855a[i] == '\"' && ((i = c(i + 1)) == this.b || this.f1855a[i] != '\"')) {
                        break;
                    }
                    i++;
                } else {
                    this.f1852a = new IllegalArgumentException("Syntax Error. unclosed quoted cell");
                    return false;
                }
            }
            this.c = i - this.a;
            return m247b(i);
        }

        /* renamed from: b, reason: collision with other method in class */
        private boolean m247b(int i) {
            int i2;
            while (true) {
                if (i < this.b || (i = a(i)) < (i2 = this.b)) {
                    char c = this.f1855a[i];
                    if (c != '\t') {
                        if (c == '\n') {
                            break;
                        }
                        if (c == '\r') {
                            int iC = c(i + 1);
                            if (this.f1855a[iC] == '\n') {
                                iC = c(iC + 1);
                            }
                            this.d = iC - this.a;
                            return true;
                        }
                        if (c != ' ') {
                            if (c != ',') {
                                this.f1852a = new IOException("Syntax Error: non-whitespace between closing quote and delimiter or end");
                                return false;
                            }
                        }
                    }
                    i++;
                } else {
                    this.d = i2 - this.a;
                    return true;
                }
            }
            this.d = c(i + 1) - this.a;
            return true;
        }

        private int c(int i) {
            return i < this.b ? i : a(i);
        }

        /* renamed from: c, reason: collision with other method in class */
        private boolean m248c(int i) {
            int i2;
            while (true) {
                if (i < this.b || (i = a(i)) < (i2 = this.b)) {
                    char c = this.f1855a[i];
                    if (c == '\n') {
                        break;
                    }
                    if (c == '\r') {
                        this.c = i - this.a;
                        int iC = c(i + 1);
                        if (this.f1855a[iC] == '\n') {
                            iC = c(iC + 1);
                        }
                        this.d = iC - this.a;
                        return true;
                    }
                    if (c == '\"') {
                        this.f1852a = new IllegalArgumentException("Syntax Error: quote in unquoted cell");
                        return false;
                    }
                    if (c == ',') {
                        break;
                    }
                    i++;
                } else {
                    int i3 = i2 - this.a;
                    this.c = i3;
                    this.d = i3;
                    return true;
                }
            }
            int i4 = i - this.a;
            this.c = i4;
            this.d = i4 + 1;
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public void throwAnyProblem() throws Exception {
            Exception exc = this.f1852a;
            if (exc != null) {
                throw exc;
            }
        }
    }
}
