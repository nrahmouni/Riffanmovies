package gl;

import com.vungle.ads.internal.Constants;
import il.g;
import il.m;
import java.io.StringReader;
import java.net.URI;
import java.net.URL;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.fourthline.cling.binding.xml.Descriptor;
import org.fourthline.cling.binding.xml.DescriptorBindingException;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.types.InvalidValueException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import ql.i;
import ql.k;
import ql.l;
import ul.h;
import ul.r;
import ul.s;
import ul.z;

/* JADX INFO: compiled from: UDA10DeviceDescriptorBinderImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d implements a, ErrorHandler {
    public static Logger a = Logger.getLogger(a.class.getName());

    public static URI r(String str) {
        if (str.startsWith("www.")) {
            str = "http://" + str;
        }
        if (str.contains(" ")) {
            str = str.replaceAll(" ", "%20");
        }
        try {
            return URI.create(str);
        } catch (Throwable th) {
            a.fine("Illegal URI, trying with ./ prefix: " + om.a.a(th));
            try {
                return URI.create("./" + str);
            } catch (IllegalArgumentException e2) {
                a.warning("Illegal URI '" + str + "', ignoring value: " + om.a.a(e2));
                return null;
            }
        }
    }

    @Override // gl.a
    public String a(ql.a aVar, rl.c cVar, g gVar) throws DescriptorBindingException {
        try {
            a.fine("Generating XML descriptor from device model: " + aVar);
            return m.i(c(aVar, cVar, gVar));
        } catch (Exception e2) {
            throw new DescriptorBindingException("Could not build DOM: " + e2.getMessage(), e2);
        }
    }

    @Override // gl.a
    public <D extends ql.a> D b(D d2, String str) throws ValidationException, DescriptorBindingException {
        if (str == null || str.length() == 0) {
            throw new DescriptorBindingException("Null or empty descriptor");
        }
        try {
            a.fine("Populating device from XML descriptor: " + d2);
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setNamespaceAware(true);
            DocumentBuilder documentBuilderNewDocumentBuilder = documentBuilderFactoryNewInstance.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setErrorHandler(this);
            return (D) e(d2, documentBuilderNewDocumentBuilder.parse(new InputSource(new StringReader(str.trim()))));
        } catch (ValidationException e2) {
            throw e2;
        } catch (Exception e4) {
            throw new DescriptorBindingException("Could not parse device descriptor: " + e4.toString(), e4);
        }
    }

    public Document c(ql.a aVar, rl.c cVar, g gVar) throws DescriptorBindingException {
        try {
            a.fine("Generating DOM from device model: " + aVar);
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setNamespaceAware(true);
            Document documentNewDocument = documentBuilderFactoryNewInstance.newDocumentBuilder().newDocument();
            i(gVar, aVar, documentNewDocument, cVar);
            return documentNewDocument;
        } catch (Exception e2) {
            throw new DescriptorBindingException("Could not generate device descriptor: " + e2.getMessage(), e2);
        }
    }

    public <D extends ql.a> D e(D d2, Document document) throws ValidationException, DescriptorBindingException {
        try {
            a.fine("Populating device from DOM: " + d2);
            fl.d dVar = new fl.d();
            o(dVar, document.getDocumentElement());
            return (D) d(d2, dVar);
        } catch (ValidationException e2) {
            throw e2;
        } catch (Exception e4) {
            throw new DescriptorBindingException("Could not parse device DOM: " + e4.toString(), e4);
        }
    }

    public void f(g gVar, ql.a aVar, Document document, Element element, rl.c cVar) {
        Element elementA = m.a(document, element, Descriptor.Device.ELEMENT.device);
        m.e(document, elementA, Descriptor.Device.ELEMENT.deviceType, aVar.getType());
        ql.b bVarN = aVar.n(cVar);
        m.e(document, elementA, Descriptor.Device.ELEMENT.friendlyName, bVarN.d());
        if (bVarN.e() != null) {
            m.e(document, elementA, Descriptor.Device.ELEMENT.manufacturer, bVarN.e().a());
            m.e(document, elementA, Descriptor.Device.ELEMENT.manufacturerURL, bVarN.e().b());
        }
        if (bVarN.f() != null) {
            m.e(document, elementA, Descriptor.Device.ELEMENT.modelDescription, bVarN.f().a());
            m.e(document, elementA, Descriptor.Device.ELEMENT.modelName, bVarN.f().b());
            m.e(document, elementA, Descriptor.Device.ELEMENT.modelNumber, bVarN.f().c());
            m.e(document, elementA, Descriptor.Device.ELEMENT.modelURL, bVarN.f().d());
        }
        m.e(document, elementA, Descriptor.Device.ELEMENT.serialNumber, bVarN.i());
        m.e(document, elementA, Descriptor.Device.ELEMENT.UDN, aVar.r().b());
        m.e(document, elementA, Descriptor.Device.ELEMENT.presentationURL, bVarN.g());
        m.e(document, elementA, Descriptor.Device.ELEMENT.UPC, bVarN.j());
        if (bVarN.c() != null) {
            for (h hVar : bVarN.c()) {
                m.g(document, elementA, "dlna:" + Descriptor.Device.ELEMENT.X_DLNADOC, hVar, "urn:schemas-dlna-org:device-1-0");
            }
        }
        m.g(document, elementA, "dlna:" + Descriptor.Device.ELEMENT.X_DLNACAP, bVarN.b(), "urn:schemas-dlna-org:device-1-0");
        m.g(document, elementA, "sec:" + Descriptor.Device.ELEMENT.ProductCap, bVarN.h(), "http://www.sec.co.kr/dlna");
        m.g(document, elementA, "sec:" + Descriptor.Device.ELEMENT.X_ProductCap, bVarN.h(), "http://www.sec.co.kr/dlna");
        h(gVar, aVar, document, elementA);
        j(gVar, aVar, document, elementA);
        g(gVar, aVar, document, elementA, cVar);
    }

    public void i(g gVar, ql.a aVar, Document document, rl.c cVar) {
        Element elementCreateElementNS = document.createElementNS("urn:schemas-upnp-org:device-1-0", Descriptor.Device.ELEMENT.root.toString());
        document.appendChild(elementCreateElementNS);
        k(gVar, aVar, document, elementCreateElementNS);
        f(gVar, aVar, document, elementCreateElementNS, cVar);
    }

    public void k(g gVar, ql.a aVar, Document document, Element element) {
        Element elementA = m.a(document, element, Descriptor.Device.ELEMENT.specVersion);
        m.e(document, elementA, Descriptor.Device.ELEMENT.major, Integer.valueOf(aVar.v().a()));
        m.e(document, elementA, Descriptor.Device.ELEMENT.minor, Integer.valueOf(aVar.v().b()));
    }

    @Override // org.xml.sax.ErrorHandler
    public void warning(SAXParseException sAXParseException) throws SAXException {
        a.warning(sAXParseException.toString());
    }

    public <D extends ql.a> D d(D d2, fl.d dVar) throws ValidationException {
        return (D) dVar.a(d2);
    }

    public void g(g gVar, ql.a aVar, Document document, Element element, rl.c cVar) {
        if (!aVar.w()) {
            return;
        }
        Element elementA = m.a(document, element, Descriptor.Device.ELEMENT.deviceList);
        for (ql.a aVar2 : aVar.p()) {
            f(gVar, aVar2, document, elementA, cVar);
        }
    }

    public void h(g gVar, ql.a aVar, Document document, Element element) {
        if (!aVar.x()) {
            return;
        }
        Element elementA = m.a(document, element, Descriptor.Device.ELEMENT.iconList);
        for (ql.d dVar : aVar.q()) {
            Element elementA2 = m.a(document, elementA, Descriptor.Device.ELEMENT.icon);
            m.e(document, elementA2, Descriptor.Device.ELEMENT.mimetype, dVar.f());
            m.e(document, elementA2, Descriptor.Device.ELEMENT.width, Integer.valueOf(dVar.h()));
            m.e(document, elementA2, Descriptor.Device.ELEMENT.height, Integer.valueOf(dVar.e()));
            m.e(document, elementA2, Descriptor.Device.ELEMENT.depth, Integer.valueOf(dVar.c()));
            if (aVar instanceof i) {
                m.e(document, elementA2, Descriptor.Device.ELEMENT.url, dVar.g());
            } else if (aVar instanceof ql.e) {
                m.e(document, elementA2, Descriptor.Device.ELEMENT.url, gVar.k(dVar));
            }
        }
    }

    public void j(g gVar, ql.a aVar, Document document, Element element) {
        if (!aVar.y()) {
            return;
        }
        Element elementA = m.a(document, element, Descriptor.Device.ELEMENT.serviceList);
        for (l lVar : aVar.u()) {
            Element elementA2 = m.a(document, elementA, Descriptor.Device.ELEMENT.service);
            m.e(document, elementA2, Descriptor.Device.ELEMENT.serviceType, lVar.g());
            m.e(document, elementA2, Descriptor.Device.ELEMENT.serviceId, lVar.f());
            if (lVar instanceof k) {
                k kVar = (k) lVar;
                m.e(document, elementA2, Descriptor.Device.ELEMENT.SCPDURL, kVar.o());
                m.e(document, elementA2, Descriptor.Device.ELEMENT.controlURL, kVar.n());
                m.e(document, elementA2, Descriptor.Device.ELEMENT.eventSubURL, kVar.p());
            } else if (lVar instanceof ql.f) {
                ql.f fVar = (ql.f) lVar;
                m.e(document, elementA2, Descriptor.Device.ELEMENT.SCPDURL, gVar.e(fVar));
                m.e(document, elementA2, Descriptor.Device.ELEMENT.controlURL, gVar.c(fVar));
                m.e(document, elementA2, Descriptor.Device.ELEMENT.eventSubURL, gVar.j(fVar));
            }
        }
    }

    public void l(fl.d dVar, Node node) throws DescriptorBindingException {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1) {
                if (Descriptor.Device.ELEMENT.deviceType.equals(nodeItem)) {
                    dVar.f111d = m.m(nodeItem);
                } else if (Descriptor.Device.ELEMENT.friendlyName.equals(nodeItem)) {
                    dVar.f112e = m.m(nodeItem);
                } else if (Descriptor.Device.ELEMENT.manufacturer.equals(nodeItem)) {
                    dVar.f = m.m(nodeItem);
                } else if (Descriptor.Device.ELEMENT.manufacturerURL.equals(nodeItem)) {
                    dVar.g = r(m.m(nodeItem));
                } else if (Descriptor.Device.ELEMENT.modelDescription.equals(nodeItem)) {
                    dVar.i = m.m(nodeItem);
                } else if (Descriptor.Device.ELEMENT.modelName.equals(nodeItem)) {
                    dVar.f113h = m.m(nodeItem);
                } else if (Descriptor.Device.ELEMENT.modelNumber.equals(nodeItem)) {
                    dVar.j = m.m(nodeItem);
                } else if (Descriptor.Device.ELEMENT.modelURL.equals(nodeItem)) {
                    dVar.k = r(m.m(nodeItem));
                } else if (Descriptor.Device.ELEMENT.presentationURL.equals(nodeItem)) {
                    dVar.n = r(m.m(nodeItem));
                } else if (Descriptor.Device.ELEMENT.UPC.equals(nodeItem)) {
                    dVar.m = m.m(nodeItem);
                } else if (Descriptor.Device.ELEMENT.serialNumber.equals(nodeItem)) {
                    dVar.l = m.m(nodeItem);
                } else if (Descriptor.Device.ELEMENT.UDN.equals(nodeItem)) {
                    dVar.a = z.b(m.m(nodeItem));
                } else if (Descriptor.Device.ELEMENT.iconList.equals(nodeItem)) {
                    n(dVar, nodeItem);
                } else if (Descriptor.Device.ELEMENT.serviceList.equals(nodeItem)) {
                    p(dVar, nodeItem);
                } else if (Descriptor.Device.ELEMENT.deviceList.equals(nodeItem)) {
                    m(dVar, nodeItem);
                } else if (Descriptor.Device.ELEMENT.X_DLNADOC.equals(nodeItem) && "dlna".equals(nodeItem.getPrefix())) {
                    String strM = m.m(nodeItem);
                    try {
                        dVar.o.add(h.c(strM));
                    } catch (InvalidValueException unused) {
                        a.info("Invalid X_DLNADOC value, ignoring value: " + strM);
                    }
                } else if (Descriptor.Device.ELEMENT.X_DLNACAP.equals(nodeItem) && "dlna".equals(nodeItem.getPrefix())) {
                    dVar.p = ul.g.b(m.m(nodeItem));
                }
            }
        }
    }

    public void m(fl.d dVar, Node node) throws DescriptorBindingException {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1 && Descriptor.Device.ELEMENT.device.equals(nodeItem)) {
                fl.d dVar2 = new fl.d();
                dVar2.t = dVar;
                dVar.s.add(dVar2);
                l(dVar2, nodeItem);
            }
        }
    }

    public void n(fl.d dVar, Node node) throws DescriptorBindingException {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1 && Descriptor.Device.ELEMENT.icon.equals(nodeItem)) {
                fl.e eVar = new fl.e();
                NodeList childNodes2 = nodeItem.getChildNodes();
                for (int i2 = 0; i2 < childNodes2.getLength(); i2++) {
                    Node nodeItem2 = childNodes2.item(i2);
                    if (nodeItem2.getNodeType() == 1) {
                        if (Descriptor.Device.ELEMENT.width.equals(nodeItem2)) {
                            eVar.b = Integer.valueOf(m.m(nodeItem2)).intValue();
                        } else if (Descriptor.Device.ELEMENT.height.equals(nodeItem2)) {
                            eVar.c = Integer.valueOf(m.m(nodeItem2)).intValue();
                        } else if (Descriptor.Device.ELEMENT.depth.equals(nodeItem2)) {
                            String strM = m.m(nodeItem2);
                            try {
                                eVar.f114d = Integer.valueOf(strM).intValue();
                            } catch (NumberFormatException e2) {
                                a.warning("Invalid icon depth '" + strM + "', using 16 as default: " + e2);
                                eVar.f114d = 16;
                            }
                        } else if (Descriptor.Device.ELEMENT.url.equals(nodeItem2)) {
                            eVar.f115e = r(m.m(nodeItem2));
                        } else if (Descriptor.Device.ELEMENT.mimetype.equals(nodeItem2)) {
                            try {
                                String strM2 = m.m(nodeItem2);
                                eVar.a = strM2;
                                om.c.f(strM2);
                            } catch (IllegalArgumentException unused) {
                                a.warning("Ignoring invalid icon mime type: " + eVar.a);
                                eVar.a = "";
                            }
                        }
                    }
                }
                dVar.q.add(eVar);
            }
        }
    }

    public void o(fl.d dVar, Element element) throws DescriptorBindingException {
        if (element.getNamespaceURI() == null || !element.getNamespaceURI().equals("urn:schemas-upnp-org:device-1-0")) {
            a.warning("Wrong XML namespace declared on root element: " + element.getNamespaceURI());
        }
        if (element.getNodeName().equals(Descriptor.Device.ELEMENT.root.name())) {
            NodeList childNodes = element.getChildNodes();
            Node node = null;
            for (int i = 0; i < childNodes.getLength(); i++) {
                Node nodeItem = childNodes.item(i);
                if (nodeItem.getNodeType() == 1) {
                    if (Descriptor.Device.ELEMENT.specVersion.equals(nodeItem)) {
                        q(dVar, nodeItem);
                    } else if (Descriptor.Device.ELEMENT.URLBase.equals(nodeItem)) {
                        try {
                            String strM = m.m(nodeItem);
                            if (strM != null && strM.length() > 0) {
                                dVar.c = new URL(strM);
                            }
                        } catch (Exception e2) {
                            throw new DescriptorBindingException("Invalid URLBase: " + e2.getMessage());
                        }
                    } else if (Descriptor.Device.ELEMENT.device.equals(nodeItem)) {
                        if (node == null) {
                            node = nodeItem;
                        } else {
                            throw new DescriptorBindingException("Found multiple <device> elements in <root>");
                        }
                    } else {
                        a.finer("Ignoring unknown element: " + nodeItem.getNodeName());
                    }
                }
            }
            if (node != null) {
                l(dVar, node);
                return;
            }
            throw new DescriptorBindingException("No <device> element in <root>");
        }
        throw new DescriptorBindingException("Root element name is not <root>: " + element.getNodeName());
    }

    public void p(fl.d dVar, Node node) throws DescriptorBindingException {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1 && Descriptor.Device.ELEMENT.service.equals(nodeItem)) {
                NodeList childNodes2 = nodeItem.getChildNodes();
                try {
                    fl.f fVar = new fl.f();
                    for (int i2 = 0; i2 < childNodes2.getLength(); i2++) {
                        Node nodeItem2 = childNodes2.item(i2);
                        if (nodeItem2.getNodeType() == 1) {
                            if (Descriptor.Device.ELEMENT.serviceType.equals(nodeItem2)) {
                                fVar.a = s.d(m.m(nodeItem2));
                            } else if (Descriptor.Device.ELEMENT.serviceId.equals(nodeItem2)) {
                                fVar.b = r.c(m.m(nodeItem2));
                            } else if (Descriptor.Device.ELEMENT.SCPDURL.equals(nodeItem2)) {
                                fVar.c = r(m.m(nodeItem2));
                            } else if (Descriptor.Device.ELEMENT.controlURL.equals(nodeItem2)) {
                                fVar.f116d = r(m.m(nodeItem2));
                            } else if (Descriptor.Device.ELEMENT.eventSubURL.equals(nodeItem2)) {
                                fVar.f117e = r(m.m(nodeItem2));
                            }
                        }
                    }
                    dVar.r.add(fVar);
                } catch (InvalidValueException e2) {
                    a.warning("UPnP specification violation, skipping invalid service declaration. " + e2.getMessage());
                }
            }
        }
    }

    public void q(fl.d dVar, Node node) throws DescriptorBindingException {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1) {
                if (Descriptor.Device.ELEMENT.major.equals(nodeItem)) {
                    String strTrim = m.m(nodeItem).trim();
                    if (!strTrim.equals(Constants.AD_VISIBILITY_INVISIBLE)) {
                        a.warning("Unsupported UDA major version, ignoring: " + strTrim);
                        strTrim = Constants.AD_VISIBILITY_INVISIBLE;
                    }
                    dVar.b.a = Integer.valueOf(strTrim).intValue();
                } else if (Descriptor.Device.ELEMENT.minor.equals(nodeItem)) {
                    String strTrim2 = m.m(nodeItem).trim();
                    if (!strTrim2.equals("0")) {
                        a.warning("Unsupported UDA minor version, ignoring: " + strTrim2);
                        strTrim2 = "0";
                    }
                    dVar.b.b = Integer.valueOf(strTrim2).intValue();
                }
            }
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
