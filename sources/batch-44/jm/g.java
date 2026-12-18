package jm;

import java.io.StringReader;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.message.UpnpMessage;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

/* JADX INFO: compiled from: GENAEventProcessorImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g implements lm.e, ErrorHandler {
    public static Logger a = Logger.getLogger(lm.e.class.getName());

    public void a(ol.e eVar) throws UnsupportedDataException {
        a.fine("Writing body of: " + eVar);
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setNamespaceAware(true);
            Document documentNewDocument = documentBuilderFactoryNewInstance.newDocumentBuilder().newDocument();
            i(documentNewDocument, j(documentNewDocument), eVar);
            eVar.r(UpnpMessage.BodyType.STRING, h(documentNewDocument));
            if (a.isLoggable(Level.FINER)) {
                a.finer("===================================== GENA BODY BEGIN ============================================");
                a.finer(eVar.e().toString());
                a.finer("====================================== GENA BODY END =============================================");
            }
        } catch (Exception e) {
            throw new UnsupportedDataException("Can't transform message payload: " + e.getMessage(), e);
        }
    }

    public void b(ol.a aVar) throws UnsupportedDataException {
        a.fine("Reading body of: " + aVar);
        if (a.isLoggable(Level.FINER)) {
            a.finer("===================================== GENA BODY BEGIN ============================================");
            a.finer(aVar.e() != null ? aVar.e().toString() : "null");
            a.finer("-===================================== GENA BODY END ============================================");
        }
        String strD = d(aVar);
        try {
            DocumentBuilderFactory documentBuilderFactoryC = c();
            documentBuilderFactoryC.setNamespaceAware(true);
            DocumentBuilder documentBuilderNewDocumentBuilder = documentBuilderFactoryC.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setErrorHandler(this);
            f(g(documentBuilderNewDocumentBuilder.parse(new InputSource(new StringReader(strD)))), aVar);
        } catch (Exception e) {
            throw new UnsupportedDataException("Can't transform message payload: " + e.getMessage(), e, strD);
        }
    }

    public Element j(Document document) {
        Element elementCreateElementNS = document.createElementNS("urn:schemas-upnp-org:event-1-0", "e:propertyset");
        document.appendChild(elementCreateElementNS);
        return elementCreateElementNS;
    }

    @Override // org.xml.sax.ErrorHandler
    public void warning(SAXParseException sAXParseException) throws SAXException {
        a.warning(sAXParseException.toString());
    }

    public DocumentBuilderFactory c() throws FactoryConfigurationError {
        return DocumentBuilderFactory.newInstance();
    }

    public String d(UpnpMessage upnpMessage) throws UnsupportedDataException {
        if (upnpMessage.c()) {
            return upnpMessage.d().trim();
        }
        throw new UnsupportedDataException("Can't transform null or non-string/zero-length body of: " + upnpMessage);
    }

    public String e(Node node) {
        if (node.getPrefix() != null) {
            return node.getNodeName().substring(node.getPrefix().length() + 1);
        }
        return node.getNodeName();
    }

    public void f(Element element, ol.a aVar) {
        NodeList childNodes = element.getChildNodes();
        ql.m[] mVarArrI = aVar.z().i();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1 && e(nodeItem).equals("property")) {
                NodeList childNodes2 = nodeItem.getChildNodes();
                for (int i2 = 0; i2 < childNodes2.getLength(); i2++) {
                    Node nodeItem2 = childNodes2.item(i2);
                    if (nodeItem2.getNodeType() == 1) {
                        String strE = e(nodeItem2);
                        for (ql.m mVar : mVarArrI) {
                            if (mVar.b().equals(strE)) {
                                a.fine("Reading state variable value: " + strE);
                                aVar.A().add(new tl.d(mVar, il.m.m(nodeItem2)));
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    public Element g(Document document) {
        Element documentElement = document.getDocumentElement();
        if (documentElement != null && e(documentElement).equals("propertyset")) {
            return documentElement;
        }
        throw new RuntimeException("Root element was not 'propertyset'");
    }

    public String h(Document document) throws Exception {
        String strI = il.m.i(document);
        while (true) {
            if (!strI.endsWith("\n") && !strI.endsWith("\r")) {
                return strI;
            }
            strI = strI.substring(0, strI.length() - 1);
        }
    }

    public void i(Document document, Element element, ol.e eVar) {
        for (tl.d dVar : eVar.y()) {
            Element elementCreateElementNS = document.createElementNS("urn:schemas-upnp-org:event-1-0", "e:property");
            element.appendChild(elementCreateElementNS);
            il.m.c(document, elementCreateElementNS, dVar.d().b(), dVar.toString());
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void error(SAXParseException sAXParseException) throws SAXException {
        throw sAXParseException;
    }

    @Override // org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException sAXParseException) throws SAXException {
        throw sAXParseException;
    }
}
