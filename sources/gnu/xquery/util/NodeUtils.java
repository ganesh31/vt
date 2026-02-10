package gnu.xquery.util;

import gnu.bytecode.ClassType;
import gnu.kawa.reflect.ClassMethods;
import gnu.kawa.xml.Document;
import gnu.kawa.xml.KDocument;
import gnu.kawa.xml.KElement;
import gnu.kawa.xml.KNode;
import gnu.kawa.xml.Nodes;
import gnu.kawa.xml.SortedNodes;
import gnu.kawa.xml.UntypedAtomic;
import gnu.lists.Consumer;
import gnu.lists.PositionConsumer;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.Procedure;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.text.Path;
import gnu.xml.NamespaceBinding;
import gnu.xml.NodeTree;
import gnu.xml.TextUtils;
import gnu.xml.XName;
import gnu.xquery.lang.XQuery;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Stack;

/* loaded from: classes.dex */
public class NodeUtils {
    static String collectionNamespace = "http://gnu.org/kawa/cached-collections";
    public static final Symbol collectionResolverSymbol = Symbol.make(XQuery.LOCAL_NAMESPACE, "collection-resolver", "qexo");

    public static Object nodeName(Object obj) {
        if (obj == Values.empty || obj == null) {
            return obj;
        }
        if (!(obj instanceof KNode)) {
            throw new WrongType("node-name", 1, obj, "node()?");
        }
        Symbol nodeSymbol = ((KNode) obj).getNodeSymbol();
        return nodeSymbol == null ? Values.empty : nodeSymbol;
    }

    public static String name(Object obj) {
        Object nodeNameObject;
        return (obj == Values.empty || obj == null || (nodeNameObject = ((KNode) obj).getNodeNameObject()) == null || nodeNameObject == Values.empty) ? "" : nodeNameObject.toString();
    }

    public static String localName(Object obj) {
        if (obj == Values.empty || obj == null) {
            return "";
        }
        if (!(obj instanceof KNode)) {
            throw new WrongType("local-name", 1, obj, "node()?");
        }
        Object nodeNameObject = ((KNode) obj).getNodeNameObject();
        if (nodeNameObject == null || nodeNameObject == Values.empty) {
            return "";
        }
        if (nodeNameObject instanceof Symbol) {
            return ((Symbol) nodeNameObject).getName();
        }
        return nodeNameObject.toString();
    }

    public static Object namespaceURI(Object obj) {
        if (obj == Values.empty || obj == null) {
            return "";
        }
        if (!(obj instanceof KNode)) {
            throw new WrongType("namespace-uri", 1, obj, "node()?");
        }
        Object nodeNameObject = ((KNode) obj).getNodeNameObject();
        return nodeNameObject instanceof Symbol ? QNameUtils.namespaceURIFromQName(nodeNameObject) : "";
    }

    public static void prefixesFromNodetype(XName xName, Consumer consumer) {
        NamespaceBinding namespaceNodes = xName.getNamespaceNodes();
        for (NamespaceBinding next = namespaceNodes; next != null; next = next.getNext()) {
            if (next.getUri() != null) {
                String prefix = next.getPrefix();
                NamespaceBinding next2 = namespaceNodes;
                while (true) {
                    if (next2 == next) {
                        if (prefix == null) {
                            prefix = "";
                        }
                        consumer.writeObject(prefix);
                    } else if (next2.getPrefix() == prefix) {
                        break;
                    } else {
                        next2 = next2.getNext();
                    }
                }
            }
        }
    }

    public static void inScopePrefixes$X(Object obj, CallContext callContext) {
        Object nodeNameObject = ((KElement) obj).getNodeNameObject();
        if (nodeNameObject instanceof XName) {
            prefixesFromNodetype((XName) nodeNameObject, callContext.consumer);
        } else {
            callContext.consumer.writeObject("xml");
        }
    }

    public static void data$X(Object obj, CallContext callContext) {
        Consumer consumer = callContext.consumer;
        if (obj instanceof Values) {
            Values values = (Values) obj;
            int iStartPos = values.startPos();
            while (true) {
                iStartPos = values.nextPos(iStartPos);
                if (iStartPos == 0) {
                    return;
                } else {
                    consumer.writeObject(KNode.atomicValue(values.getPosPrevious(iStartPos)));
                }
            }
        } else {
            consumer.writeObject(KNode.atomicValue(obj));
        }
    }

    public static Object root(Object obj) {
        if (obj == null || obj == Values.empty) {
            return obj;
        }
        if (!(obj instanceof KNode)) {
            throw new WrongType("root", 1, obj, "node()?");
        }
        KNode kNode = (KNode) obj;
        return Nodes.root((NodeTree) kNode.sequence, kNode.getPos());
    }

    public static KDocument rootDocument(Object obj) {
        if (!(obj instanceof KNode)) {
            throw new WrongType("root-document", 1, obj, "node()?");
        }
        KNode kNode = (KNode) obj;
        KNode kNodeRoot = Nodes.root((NodeTree) kNode.sequence, kNode.getPos());
        if (!(kNodeRoot instanceof KDocument)) {
            throw new WrongType("root-document", 1, obj, "document()");
        }
        return (KDocument) kNodeRoot;
    }

    public static String getLang(KNode kNode) {
        NodeTree nodeTree = (NodeTree) kNode.sequence;
        int iAncestorAttribute = nodeTree.ancestorAttribute(kNode.ipos, NamespaceBinding.XML_NAMESPACE, "lang");
        if (iAncestorAttribute == 0) {
            return null;
        }
        return KNode.getNodeValue(nodeTree, iAncestorAttribute);
    }

    public static boolean lang(Object obj, Object obj2) {
        String strStringValue = (obj == null || obj == Values.empty) ? "" : TextUtils.stringValue(obj);
        String lang = getLang((KNode) obj2);
        if (lang == null) {
            return false;
        }
        int length = lang.length();
        int length2 = strStringValue.length();
        if (length > length2 && lang.charAt(length2) == '-') {
            lang = lang.substring(0, length2);
        }
        return lang.equalsIgnoreCase(strStringValue);
    }

    public static Object documentUri(Object obj) {
        if (obj == null || obj == Values.empty) {
            return obj;
        }
        if (!(obj instanceof KNode)) {
            throw new WrongType("xs:document-uri", 1, obj, "node()?");
        }
        KNode kNode = (KNode) obj;
        Object objDocumentUriOfPos = ((NodeTree) kNode.sequence).documentUriOfPos(kNode.ipos);
        return objDocumentUriOfPos == null ? Values.empty : objDocumentUriOfPos;
    }

    public static Object nilled(Object obj) {
        if (obj == null || obj == Values.empty) {
            return obj;
        }
        if (!(obj instanceof KNode)) {
            throw new WrongType("nilled", 1, obj, "node()?");
        }
        if (!(obj instanceof KElement)) {
            return Values.empty;
        }
        return Boolean.FALSE;
    }

    public static Object baseUri(Object obj) {
        if (obj == null || obj == Values.empty) {
            return obj;
        }
        if (!(obj instanceof KNode)) {
            throw new WrongType("base-uri", 1, obj, "node()?");
        }
        Path pathBaseURI = ((KNode) obj).baseURI();
        return pathBaseURI == null ? Values.empty : pathBaseURI;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0044, code lost:
    
        r1 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object getIDs(java.lang.Object r5, java.lang.Object r6) {
        /*
            boolean r0 = r5 instanceof gnu.kawa.xml.KNode
            if (r0 == 0) goto L8
            java.lang.Object r5 = gnu.kawa.xml.KNode.atomicValue(r5)
        L8:
            boolean r0 = r5 instanceof gnu.mapping.Values
            if (r0 == 0) goto L1e
            gnu.mapping.Values r5 = (gnu.mapping.Values) r5
            java.lang.Object[] r5 = r5.getValues()
            int r0 = r5.length
        L13:
            int r0 = r0 + (-1)
            if (r0 < 0) goto L7e
            r1 = r5[r0]
            java.lang.Object r6 = getIDs(r1, r6)
            goto L13
        L1e:
            java.lang.String r0 = "fn:id"
            r1 = 1
            java.lang.String r2 = ""
            java.lang.String r5 = gnu.xquery.util.StringUtils.coerceToString(r5, r0, r1, r2)
            int r0 = r5.length()
            r1 = 0
        L2c:
            if (r1 >= r0) goto L7e
            int r2 = r1 + 1
            char r1 = r5.charAt(r1)
            boolean r3 = java.lang.Character.isWhitespace(r1)
            if (r3 == 0) goto L3c
            r1 = r2
            goto L2c
        L3c:
            boolean r1 = gnu.xml.XName.isNameStart(r1)
            if (r1 == 0) goto L5b
            int r1 = r2 + (-1)
        L44:
            if (r2 >= r0) goto L5d
            char r3 = r5.charAt(r2)
            boolean r4 = java.lang.Character.isWhitespace(r3)
            if (r4 == 0) goto L51
            goto L5d
        L51:
            int r2 = r2 + 1
            if (r1 >= r0) goto L44
            boolean r3 = gnu.xml.XName.isNamePart(r3)
            if (r3 != 0) goto L44
        L5b:
            r1 = r0
            goto L44
        L5d:
            if (r1 >= r0) goto L7b
            java.lang.String r1 = r5.substring(r1, r2)
            if (r6 != 0) goto L67
            r6 = r1
            goto L7b
        L67:
            boolean r3 = r6 instanceof java.util.Stack
            if (r3 == 0) goto L6f
            r3 = r6
            java.util.Stack r3 = (java.util.Stack) r3
            goto L78
        L6f:
            java.util.Stack r3 = new java.util.Stack
            r3.<init>()
            r3.push(r6)
            r6 = r3
        L78:
            r3.push(r1)
        L7b:
            int r1 = r2 + 1
            goto L2c
        L7e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.util.NodeUtils.getIDs(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static void id$X(Object obj, Object obj2, CallContext callContext) {
        KNode kNode = (KNode) obj2;
        NodeTree nodeTree = (NodeTree) kNode.sequence;
        Consumer consumer = callContext.consumer;
        Object iDs = getIDs(obj, null);
        if (iDs == null) {
            return;
        }
        nodeTree.makeIDtableIfNeeded();
        if ((consumer instanceof PositionConsumer) && ((iDs instanceof String) || (consumer instanceof SortedNodes))) {
            idScan(iDs, nodeTree, (PositionConsumer) consumer);
            return;
        }
        if (iDs instanceof String) {
            int iLookupID = nodeTree.lookupID((String) iDs);
            if (iLookupID != -1) {
                consumer.writeObject(KNode.make(nodeTree, iLookupID));
                return;
            }
            return;
        }
        SortedNodes sortedNodes = new SortedNodes();
        idScan(iDs, nodeTree, sortedNodes);
        Values.writeValues(sortedNodes, consumer);
    }

    private static void idScan(Object obj, NodeTree nodeTree, PositionConsumer positionConsumer) {
        if (obj instanceof String) {
            int iLookupID = nodeTree.lookupID((String) obj);
            if (iLookupID != -1) {
                positionConsumer.writePosition(nodeTree, iLookupID);
                return;
            }
            return;
        }
        if (obj instanceof Stack) {
            Stack stack = (Stack) obj;
            int size = stack.size();
            for (int i = 0; i < size; i++) {
                idScan(stack.elementAt(i), nodeTree, positionConsumer);
            }
        }
    }

    public static Object idref(Object obj, Object obj2) {
        KNode kNode = (KNode) obj2;
        return Values.empty;
    }

    public static void setSavedCollection(Object obj, Object obj2, Environment environment) {
        if (obj == null) {
            obj = "#default";
        }
        environment.put(Symbol.make(collectionNamespace, obj.toString()), null, obj2);
    }

    public static void setSavedCollection(Object obj, Object obj2) {
        setSavedCollection(obj, obj2, Environment.getCurrent());
    }

    public static Object getSavedCollection(Object obj, Environment environment) {
        if (obj == null) {
            obj = "#default";
        }
        Object obj2 = environment.get(Symbol.make(collectionNamespace, obj.toString()), null, null);
        if (obj2 != null) {
            return obj2;
        }
        throw new RuntimeException("collection '" + obj + "' not found");
    }

    public static Object getSavedCollection(Object obj) {
        return getSavedCollection(obj, Environment.getCurrent());
    }

    public static Object collection(Object obj, Object obj2) throws Throwable {
        String string;
        int iIndexOf;
        Object objResolve = resolve(obj, obj2, "collection");
        Environment current = Environment.getCurrent();
        Symbol symbol = collectionResolverSymbol;
        Object objApply = current.get(symbol, null, null);
        if (objApply == null) {
            objApply = current.get(Symbol.makeWithUnknownNamespace(symbol.getLocalName(), symbol.getPrefix()), null, null);
        }
        if (objApply == null) {
            return getSavedCollection(objResolve);
        }
        if (((objApply instanceof String) || (objApply instanceof UntypedAtomic)) && (iIndexOf = (string = objApply.toString()).indexOf(58)) > 0) {
            String strSubstring = string.substring(0, iIndexOf);
            String strSubstring2 = string.substring(iIndexOf + 1);
            try {
                objApply = ClassMethods.apply((ClassType) ClassType.make(Class.forName(strSubstring)), strSubstring2, (char) 0, XQuery.instance);
                if (objApply == null) {
                    throw new RuntimeException("invalid collection-resolver: no method " + strSubstring2 + " in " + strSubstring);
                }
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException("invalid collection-resolver: class " + strSubstring + " not found");
            } catch (Throwable th) {
                throw new RuntimeException("invalid collection-resolver: " + th);
            }
        }
        if (!(objApply instanceof Procedure)) {
            throw new RuntimeException("invalid collection-resolver: " + objApply);
        }
        return ((Procedure) objApply).apply1(objResolve);
    }

    static Object resolve(Object obj, Object obj2, String str) throws Throwable {
        if (!(obj instanceof File) && !(obj instanceof Path) && !(obj instanceof URI) && !(obj instanceof URL)) {
            obj = StringUtils.coerceToString(obj, str, 1, null);
        }
        if (obj == Values.empty || obj == null) {
            return null;
        }
        return Path.currentPath().resolve(Path.valueOf(obj));
    }

    public static Object docCached(Object obj, Object obj2) throws Throwable {
        Object objResolve = resolve(obj, obj2, "doc");
        if (objResolve == null) {
            return Values.empty;
        }
        return Document.parseCached(objResolve);
    }

    public static boolean availableCached(Object obj, Object obj2) throws Throwable {
        Object objResolve = resolve(obj, obj2, "doc-available");
        if (objResolve == null) {
            return false;
        }
        try {
            Document.parseCached(objResolve);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
