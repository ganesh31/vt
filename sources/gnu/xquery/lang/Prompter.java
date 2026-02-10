package gnu.xquery.lang;

import gnu.mapping.InPort;
import gnu.mapping.Procedure1;

/* compiled from: XQuery.java */
/* loaded from: classes.dex */
class Prompter extends Procedure1 {
    Prompter() {
    }

    @Override // gnu.mapping.Procedure1, gnu.mapping.Procedure
    public Object apply1(Object obj) {
        InPort inPort = (InPort) obj;
        int lineNumber = inPort.getLineNumber() + 1;
        char c = inPort.readState;
        if (c == '\n') {
            c = ' ';
        }
        if (c == '<') {
            return "<!--" + lineNumber + "-->";
        }
        if (c == ':') {
            return "-(:" + lineNumber + "c:) ";
        }
        return "(: " + lineNumber + c + ":) ";
    }
}
