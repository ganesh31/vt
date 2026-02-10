package kawa;

import gnu.lists.CharBuffer;
import gnu.mapping.OutPort;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JTextPane;
import javax.swing.text.EditorKit;
import javax.swing.text.Element;
import javax.swing.text.MutableAttributeSet;

/* loaded from: classes.dex */
public class ReplPane extends JTextPane implements KeyListener {
    ReplDocument document;
    public static final String ViewableElementName = "Viewable";
    public static final Object ViewableAttribute = new String(ViewableElementName);
    public static final String PaintableElementName = "Paintable";
    public static final Object PaintableAttribute = new String(PaintableElementName);

    public void keyReleased(KeyEvent keyEvent) {
    }

    public void keyTyped(KeyEvent keyEvent) {
    }

    public ReplPane(ReplDocument replDocument) {
        super(replDocument);
        this.document = replDocument;
        replDocument.pane = this;
        replDocument.paneCount++;
        addKeyListener(this);
        addFocusListener(replDocument);
        getEditorKit();
        setCaretPosition(replDocument.outputMark);
    }

    protected EditorKit createDefaultEditorKit() {
        return new ReplEditorKit(this);
    }

    public void removeNotify() {
        super.removeNotify();
        ReplDocument replDocument = this.document;
        int i = replDocument.paneCount - 1;
        replDocument.paneCount = i;
        if (i == 0) {
            this.document.close();
        }
    }

    void enter() {
        String strSubstring;
        int caretPosition = getCaretPosition();
        CharBuffer charBuffer = this.document.content.buffer;
        int length = charBuffer.length() - 1;
        this.document.endMark = -1;
        if (caretPosition >= this.document.outputMark) {
            int iIndexOf = charBuffer.indexOf(10, caretPosition);
            if (iIndexOf == length) {
                if (length <= this.document.outputMark || charBuffer.charAt(length - 1) != '\n') {
                    this.document.insertString(length, "\n", null);
                } else {
                    iIndexOf--;
                }
            }
            this.document.endMark = iIndexOf;
            synchronized (this.document.in_r) {
                this.document.in_r.notifyAll();
            }
            if (caretPosition <= iIndexOf) {
                setCaretPosition(iIndexOf + 1);
                return;
            }
            return;
        }
        int iLastIndexOf = caretPosition == 0 ? 0 : charBuffer.lastIndexOf(10, caretPosition - 1) + 1;
        Element characterElement = this.document.getCharacterElement(iLastIndexOf);
        int iIndexOf2 = charBuffer.indexOf(10, caretPosition);
        if (characterElement.getAttributes().isEqual(ReplDocument.promptStyle)) {
            iLastIndexOf = characterElement.getEndOffset();
        }
        if (iIndexOf2 < 0) {
            strSubstring = charBuffer.substring(iLastIndexOf, length) + '\n';
        } else {
            strSubstring = charBuffer.substring(iLastIndexOf, iIndexOf2 + 1);
        }
        setCaretPosition(this.document.outputMark);
        this.document.write(strSubstring, ReplDocument.inputStyle);
        if (this.document.in_r != null) {
            this.document.in_r.append((CharSequence) strSubstring, 0, strSubstring.length());
        }
    }

    public MutableAttributeSet getInputAttributes() {
        return ReplDocument.inputStyle;
    }

    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            enter();
            keyEvent.consume();
        }
    }

    public OutPort getStdout() {
        return this.document.out_stream;
    }

    public OutPort getStderr() {
        return this.document.err_stream;
    }
}
