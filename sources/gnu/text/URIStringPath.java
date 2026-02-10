package gnu.text;

import java.net.URI;

/* compiled from: URIPath.java */
/* loaded from: classes.dex */
class URIStringPath extends URIPath {
    String uriString;

    @Override // gnu.text.URIPath, gnu.text.Path
    public String toURIString() {
        return this.uriString;
    }

    public URIStringPath(URI uri, String str) {
        super(uri);
        this.uriString = str;
    }
}
