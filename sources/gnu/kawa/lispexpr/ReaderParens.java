package gnu.kawa.lispexpr;

import gnu.lists.Pair;
import gnu.text.Lexer;
import gnu.text.LineBufferedReader;
import gnu.text.SyntaxException;
import java.io.IOException;

/* loaded from: classes.dex */
public class ReaderParens extends ReadTableEntry {
    private static ReaderParens instance;
    char close;
    Object command;
    int kind;
    char open;

    @Override // gnu.kawa.lispexpr.ReadTableEntry
    public int getKind() {
        return this.kind;
    }

    public static ReaderParens getInstance(char c, char c2) {
        return getInstance(c, c2, 5);
    }

    public static ReaderParens getInstance(char c, char c2, int i) {
        if (c == '(' && c2 == ')' && i == 5) {
            if (instance == null) {
                instance = new ReaderParens(c, c2, i, null);
            }
            return instance;
        }
        return new ReaderParens(c, c2, i, null);
    }

    public static ReaderParens getInstance(char c, char c2, int i, Object obj) {
        if (obj == null) {
            return getInstance(c, c2, i);
        }
        return new ReaderParens(c, c2, i, obj);
    }

    public ReaderParens(char c, char c2, int i, Object obj) {
        this.open = c;
        this.close = c2;
        this.kind = i;
        this.command = obj;
    }

    @Override // gnu.kawa.lispexpr.ReadTableEntry
    public Object read(Lexer lexer, int i, int i2) throws SyntaxException, IOException {
        LispReader lispReader = (LispReader) lexer;
        Object list = readList(lispReader, i, i2, this.close);
        if (this.command == null) {
            return list;
        }
        LineBufferedReader port = lexer.getPort();
        Pair pairMakePair = lispReader.makePair(this.command, port.getLineNumber(), port.getColumnNumber());
        lispReader.setCdr(pairMakePair, list);
        return pairMakePair;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        r18.error("unexpected '" + ((char) r21) + "' after '.'");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object readList(gnu.kawa.lispexpr.LispReader r18, int r19, int r20, int r21) throws gnu.text.SyntaxException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.lispexpr.ReaderParens.readList(gnu.kawa.lispexpr.LispReader, int, int, int):java.lang.Object");
    }
}
