package gnu.xml;

import gnu.lists.Consumable;
import gnu.lists.Consumer;
import gnu.lists.FilterConsumer;
import gnu.lists.SeqPosition;
import gnu.lists.TreeList;
import gnu.mapping.Symbol;

/* loaded from: classes.dex */
public class NamedChildrenFilter extends FilterConsumer {
    int level;
    String localName;
    int matchLevel;
    String namespaceURI;

    public static NamedChildrenFilter make(String str, String str2, Consumer consumer) {
        return new NamedChildrenFilter(str, str2, consumer);
    }

    public NamedChildrenFilter(String str, String str2, Consumer consumer) {
        super(consumer);
        this.namespaceURI = str;
        this.localName = str2;
        this.skipping = true;
    }

    @Override // gnu.lists.FilterConsumer, gnu.lists.Consumer
    public void startDocument() {
        this.level++;
        super.startDocument();
    }

    @Override // gnu.lists.FilterConsumer, gnu.lists.Consumer
    public void endDocument() {
        this.level--;
        super.endDocument();
    }

    @Override // gnu.lists.FilterConsumer, gnu.lists.Consumer
    public void startElement(Object obj) {
        String strIntern;
        String namespaceURI;
        String str;
        if (this.skipping && this.level == 1) {
            if (obj instanceof Symbol) {
                Symbol symbol = (Symbol) obj;
                namespaceURI = symbol.getNamespaceURI();
                strIntern = symbol.getLocalName();
            } else {
                strIntern = obj.toString().intern();
                namespaceURI = "";
            }
            String str2 = this.localName;
            if ((str2 == strIntern || str2 == null) && ((str = this.namespaceURI) == namespaceURI || str == null)) {
                this.skipping = false;
                this.matchLevel = this.level;
            }
        }
        super.startElement(obj);
        this.level++;
    }

    @Override // gnu.lists.FilterConsumer, gnu.lists.Consumer
    public void endElement() {
        this.level--;
        super.endElement();
        if (this.skipping || this.matchLevel != this.level) {
            return;
        }
        this.skipping = true;
    }

    @Override // gnu.lists.FilterConsumer, gnu.lists.Consumer
    public void writeObject(Object obj) {
        if (obj instanceof SeqPosition) {
            SeqPosition seqPosition = (SeqPosition) obj;
            if (seqPosition.sequence instanceof TreeList) {
                ((TreeList) seqPosition.sequence).consumeNext(seqPosition.ipos, this);
                return;
            }
        }
        if (obj instanceof Consumable) {
            ((Consumable) obj).consume(this);
        } else {
            super.writeObject(obj);
        }
    }
}
