package il;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: XMLUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class m {
    public static Element c(Document document, Element element, String str, Object obj) {
        return d(document, element, str, obj, null);
    }

    public static Element e(Document document, Element element, Enum r3, Object obj) {
        return f(document, element, r3, obj, null);
    }

    public static String i(Document document) throws Exception {
        return j(document, true);
    }

    public static String k(String str) {
        return l(str, true);
    }

    public static Element d(Document document, Element element, String str, Object obj, String str2) {
        Element elementCreateElementNS = str2 != null ? document.createElementNS(str2, str) : document.createElement(str);
        if (obj != null) {
            elementCreateElementNS.appendChild(document.createTextNode(obj.toString()));
        }
        element.appendChild(elementCreateElementNS);
        return elementCreateElementNS;
    }

    public static Element g(Document document, Element element, String str, Object obj, String str2) {
        return obj == null ? element : d(document, element, str, obj, str2);
    }

    public static String j(Document document, boolean z) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"");
        sb.append(z ? "yes" : "no");
        sb.append("\"?>");
        return sb.toString() + n(document.getDocumentElement(), new HashSet(), document.getDocumentElement().getNamespaceURI());
    }

    public static String l(String str, boolean z) {
        String strReplaceAll = str.replaceAll("&", "&amp;").replaceAll("<", "&lt;").replaceAll(">", "&gt;");
        return z ? strReplaceAll.replaceAll("'", "&apos;").replaceAll("\"", "&quot;") : strReplaceAll;
    }

    public static String m(Node node) {
        StringBuffer stringBuffer = new StringBuffer();
        NodeList childNodes = node.getChildNodes();
        for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
            Node nodeItem = childNodes.item(i2);
            if (nodeItem.getNodeType() == 3) {
                stringBuffer.append(nodeItem.getNodeValue());
            }
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String n(Node node, Set<String> set, String str) throws Exception {
        boolean z;
        StringBuilder sb = new StringBuilder();
        if (node == null) {
            return "";
        }
        if (node instanceof Element) {
            Element element = (Element) node;
            sb.append("<");
            sb.append(element.getNodeName());
            HashMap map = new HashMap();
            if (element.getPrefix() != null && !set.contains(element.getPrefix())) {
                map.put(element.getPrefix(), element.getNamespaceURI());
            }
            if (element.hasAttributes()) {
                NamedNodeMap attributes = element.getAttributes();
                for (int i2 = 0; i2 < attributes.getLength(); i2++) {
                    Node nodeItem = attributes.item(i2);
                    if (!nodeItem.getNodeName().startsWith("xmlns")) {
                        if (nodeItem.getPrefix() != null && !set.contains(nodeItem.getPrefix())) {
                            map.put(nodeItem.getPrefix(), element.getNamespaceURI());
                        }
                        sb.append(" ");
                        sb.append(nodeItem.getNodeName());
                        sb.append("=\"");
                        sb.append(nodeItem.getNodeValue());
                        sb.append("\"");
                    }
                }
            }
            if (str != null && !map.containsValue(str) && !str.equals(element.getParentNode().getNamespaceURI())) {
                sb.append(" xmlns=\"");
                sb.append(str);
                sb.append("\"");
            }
            for (Map.Entry entry : map.entrySet()) {
                sb.append(" xmlns:");
                sb.append((String) entry.getKey());
                sb.append("=\"");
                sb.append((String) entry.getValue());
                sb.append("\"");
                set.add(entry.getKey());
            }
            NodeList childNodes = element.getChildNodes();
            int i4 = 0;
            while (true) {
                if (i4 >= childNodes.getLength()) {
                    z = true;
                    break;
                }
                if (childNodes.item(i4).getNodeType() != 2) {
                    z = false;
                    break;
                }
                i4++;
            }
            if (z) {
                sb.append("/>");
            } else {
                sb.append(">");
                for (int i5 = 0; i5 < childNodes.getLength(); i5++) {
                    sb.append(n(childNodes.item(i5), set, childNodes.item(i5).getNamespaceURI()));
                }
                sb.append("</");
                sb.append(element.getNodeName());
                sb.append(">");
            }
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                set.remove((String) it.next());
            }
        } else if (node.getNodeValue() != null) {
            sb.append(l(node.getNodeValue(), node instanceof Attr));
        }
        return sb.toString();
    }

    public static Element a(Document document, Element element, Enum r2) {
        return b(document, element, r2.toString());
    }

    public static Element b(Document document, Element element, String str) {
        Element elementCreateElement = document.createElement(str);
        element.appendChild(elementCreateElement);
        return elementCreateElement;
    }

    public static Element f(Document document, Element element, Enum r2, Object obj, String str) {
        return g(document, element, r2.toString(), obj, str);
    }

    public static String h(Document document) throws Exception {
        return n(document.getDocumentElement(), new HashSet(), document.getDocumentElement().getNamespaceURI());
    }
}
