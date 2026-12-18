package gl;

import fl.g;
import il.m;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Locale;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.fourthline.cling.binding.xml.Descriptor;
import org.fourthline.cling.binding.xml.DescriptorBindingException;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.types.Datatype;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import ql.k;
import ql.l;
import ql.o;

/* JADX INFO: compiled from: UDA10ServiceDescriptorBinderImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class e implements c, ErrorHandler {
    public static Logger a = Logger.getLogger(c.class.getName());

    @Override // gl.c
    public <S extends l> S a(S s, String str) throws ValidationException, DescriptorBindingException {
        if (str == null || str.length() == 0) {
            throw new DescriptorBindingException("Null or empty descriptor");
        }
        try {
            a.fine("Populating service from XML descriptor: " + s);
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setNamespaceAware(true);
            DocumentBuilder documentBuilderNewDocumentBuilder = documentBuilderFactoryNewInstance.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setErrorHandler(this);
            return (S) e(s, documentBuilderNewDocumentBuilder.parse(new InputSource(new StringReader(str.trim()))));
        } catch (ValidationException e2) {
            throw e2;
        } catch (Exception e4) {
            throw new DescriptorBindingException("Could not parse service descriptor: " + e4.toString(), e4);
        }
    }

    @Override // gl.c
    public String b(l lVar) throws DescriptorBindingException {
        try {
            a.fine("Generating XML descriptor from service model: " + lVar);
            return m.i(c(lVar));
        } catch (Exception e2) {
            throw new DescriptorBindingException("Could not build DOM: " + e2.getMessage(), e2);
        }
    }

    public Document c(l lVar) throws DescriptorBindingException {
        try {
            a.fine("Generating XML descriptor from service model: " + lVar);
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setNamespaceAware(true);
            Document documentNewDocument = documentBuilderFactoryNewInstance.newDocumentBuilder().newDocument();
            i(lVar, documentNewDocument);
            return documentNewDocument;
        } catch (Exception e2) {
            throw new DescriptorBindingException("Could not generate service descriptor: " + e2.getMessage(), e2);
        }
    }

    public <S extends l> S e(S s, Document document) throws ValidationException, DescriptorBindingException {
        try {
            a.fine("Populating service from DOM: " + s);
            fl.f fVar = new fl.f();
            p(fVar, s);
            q(fVar, document.getDocumentElement());
            return (S) d(s, fVar);
        } catch (ValidationException e2) {
            throw e2;
        } catch (Exception e4) {
            throw new DescriptorBindingException("Could not parse service DOM: " + e4.toString(), e4);
        }
    }

    public final void f(org.fourthline.cling.model.meta.a aVar, Document document, Element element) {
        Element elementA = m.a(document, element, Descriptor.Service.ELEMENT.action);
        m.e(document, elementA, Descriptor.Service.ELEMENT.name, aVar.d());
        if (aVar.h()) {
            Element elementA2 = m.a(document, elementA, Descriptor.Service.ELEMENT.argumentList);
            for (ActionArgument actionArgument : aVar.a()) {
                g(actionArgument, document, elementA2);
            }
        }
    }

    public final void g(ActionArgument actionArgument, Document document, Element element) {
        Element elementA = m.a(document, element, Descriptor.Service.ELEMENT.argument);
        m.e(document, elementA, Descriptor.Service.ELEMENT.name, actionArgument.e());
        m.e(document, elementA, Descriptor.Service.ELEMENT.direction, actionArgument.d().toString().toLowerCase(Locale.ROOT));
        if (actionArgument.h()) {
            a.warning("UPnP specification violation: Not producing <retval> element to be compatible with WMP12: " + actionArgument);
        }
        m.e(document, elementA, Descriptor.Service.ELEMENT.relatedStateVariable, actionArgument.f());
    }

    public final void h(l lVar, Document document, Element element) {
        Element elementA = m.a(document, element, Descriptor.Service.ELEMENT.actionList);
        for (org.fourthline.cling.model.meta.a aVar : lVar.b()) {
            if (!aVar.d().equals("QueryStateVariable")) {
                f(aVar, document, elementA);
            }
        }
    }

    public final void i(l lVar, Document document) {
        Element elementCreateElementNS = document.createElementNS("urn:schemas-upnp-org:service-1-0", Descriptor.Service.ELEMENT.scpd.toString());
        document.appendChild(elementCreateElementNS);
        k(lVar, document, elementCreateElementNS);
        if (lVar.j()) {
            h(lVar, document, elementCreateElementNS);
        }
        j(lVar, document, elementCreateElementNS);
    }

    public final void j(l lVar, Document document, Element element) {
        Element elementA = m.a(document, element, Descriptor.Service.ELEMENT.serviceStateTable);
        for (ql.m mVar : lVar.i()) {
            l(mVar, document, elementA);
        }
    }

    public final void k(l lVar, Document document, Element element) {
        Element elementA = m.a(document, element, Descriptor.Service.ELEMENT.specVersion);
        m.e(document, elementA, Descriptor.Service.ELEMENT.major, Integer.valueOf(lVar.d().v().a()));
        m.e(document, elementA, Descriptor.Service.ELEMENT.minor, Integer.valueOf(lVar.d().v().b()));
    }

    public final void l(ql.m mVar, Document document, Element element) {
        Element elementA = m.a(document, element, Descriptor.Service.ELEMENT.stateVariable);
        m.e(document, elementA, Descriptor.Service.ELEMENT.name, mVar.b());
        if (mVar.d().d() instanceof ul.f) {
            m.e(document, elementA, Descriptor.Service.ELEMENT.dataType, ((ul.f) mVar.d().d()).i());
        } else {
            m.e(document, elementA, Descriptor.Service.ELEMENT.dataType, mVar.d().d().b().getDescriptorName());
        }
        m.e(document, elementA, Descriptor.Service.ELEMENT.defaultValue, mVar.d().e());
        if (mVar.a().c()) {
            elementA.setAttribute(Descriptor.Service.ATTRIBUTE.sendEvents.toString(), "yes");
        } else {
            elementA.setAttribute(Descriptor.Service.ATTRIBUTE.sendEvents.toString(), "no");
        }
        if (mVar.d().c() != null) {
            Element elementA2 = m.a(document, elementA, Descriptor.Service.ELEMENT.allowedValueList);
            for (String str : mVar.d().c()) {
                m.e(document, elementA2, Descriptor.Service.ELEMENT.allowedValue, str);
            }
        }
        if (mVar.d().b() != null) {
            Element elementA3 = m.a(document, elementA, Descriptor.Service.ELEMENT.allowedValueRange);
            m.e(document, elementA3, Descriptor.Service.ELEMENT.minimum, Long.valueOf(mVar.d().b().b()));
            m.e(document, elementA3, Descriptor.Service.ELEMENT.maximum, Long.valueOf(mVar.d().b().a()));
            if (mVar.d().b().c() >= 1) {
                m.e(document, elementA3, Descriptor.Service.ELEMENT.step, Long.valueOf(mVar.d().b().c()));
            }
        }
    }

    public void q(fl.f fVar, Element element) throws DescriptorBindingException {
        if (!Descriptor.Service.ELEMENT.scpd.equals((Node) element)) {
            throw new DescriptorBindingException("Root element name is not <scpd>: " + element.getNodeName());
        }
        NodeList childNodes = element.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1 && !Descriptor.Service.ELEMENT.specVersion.equals(nodeItem)) {
                if (Descriptor.Service.ELEMENT.actionList.equals(nodeItem)) {
                    o(fVar, nodeItem);
                } else if (Descriptor.Service.ELEMENT.serviceStateTable.equals(nodeItem)) {
                    r(fVar, nodeItem);
                } else {
                    a.finer("Ignoring unknown element: " + nodeItem.getNodeName());
                }
            }
        }
    }

    public void s(g gVar, Element element) {
        gVar.f = new o(element.getAttribute("sendEvents") != null && element.getAttribute(Descriptor.Service.ATTRIBUTE.sendEvents.toString()).toUpperCase(Locale.ROOT).equals("YES"));
        NodeList childNodes = element.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1) {
                if (Descriptor.Service.ELEMENT.name.equals(nodeItem)) {
                    gVar.a = m.m(nodeItem);
                } else if (Descriptor.Service.ELEMENT.dataType.equals(nodeItem)) {
                    String strM = m.m(nodeItem);
                    Datatype.Builtin byDescriptorName = Datatype.Builtin.getByDescriptorName(strM);
                    gVar.b = byDescriptorName != null ? byDescriptorName.getDatatype() : new ul.f(strM);
                } else if (Descriptor.Service.ELEMENT.defaultValue.equals(nodeItem)) {
                    gVar.c = m.m(nodeItem);
                } else if (Descriptor.Service.ELEMENT.allowedValueList.equals(nodeItem)) {
                    ArrayList arrayList = new ArrayList();
                    NodeList childNodes2 = nodeItem.getChildNodes();
                    for (int i2 = 0; i2 < childNodes2.getLength(); i2++) {
                        Node nodeItem2 = childNodes2.item(i2);
                        if (nodeItem2.getNodeType() == 1 && Descriptor.Service.ELEMENT.allowedValue.equals(nodeItem2)) {
                            arrayList.add(m.m(nodeItem2));
                        }
                    }
                    gVar.f118d = arrayList;
                } else if (Descriptor.Service.ELEMENT.allowedValueRange.equals(nodeItem)) {
                    fl.c cVar = new fl.c();
                    NodeList childNodes3 = nodeItem.getChildNodes();
                    for (int i3 = 0; i3 < childNodes3.getLength(); i3++) {
                        Node nodeItem3 = childNodes3.item(i3);
                        if (nodeItem3.getNodeType() == 1) {
                            try {
                                if (Descriptor.Service.ELEMENT.minimum.equals(nodeItem3)) {
                                    cVar.a = Long.valueOf(m.m(nodeItem3));
                                } else if (Descriptor.Service.ELEMENT.maximum.equals(nodeItem3)) {
                                    cVar.b = Long.valueOf(m.m(nodeItem3));
                                } else if (Descriptor.Service.ELEMENT.step.equals(nodeItem3)) {
                                    cVar.c = Long.valueOf(m.m(nodeItem3));
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    gVar.f119e = cVar;
                }
            }
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void warning(SAXParseException sAXParseException) throws SAXException {
        a.warning(sAXParseException.toString());
    }

    public <S extends l> S d(S s, fl.f fVar) throws ValidationException {
        return (S) fVar.a(s.d());
    }

    public void m(fl.a aVar, Node node) {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1) {
                if (Descriptor.Service.ELEMENT.name.equals(nodeItem)) {
                    aVar.a = m.m(nodeItem);
                } else if (Descriptor.Service.ELEMENT.argumentList.equals(nodeItem)) {
                    NodeList childNodes2 = nodeItem.getChildNodes();
                    for (int i2 = 0; i2 < childNodes2.getLength(); i2++) {
                        Node nodeItem2 = childNodes2.item(i2);
                        if (nodeItem2.getNodeType() == 1) {
                            fl.b bVar = new fl.b();
                            n(bVar, nodeItem2);
                            aVar.b.add(bVar);
                        }
                    }
                }
            }
        }
    }

    public void n(fl.b bVar, Node node) {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1) {
                if (Descriptor.Service.ELEMENT.name.equals(nodeItem)) {
                    bVar.a = m.m(nodeItem);
                } else if (Descriptor.Service.ELEMENT.direction.equals(nodeItem)) {
                    String strM = m.m(nodeItem);
                    try {
                        bVar.c = ActionArgument.Direction.valueOf(strM.toUpperCase(Locale.ROOT));
                    } catch (IllegalArgumentException unused) {
                        a.warning("UPnP specification violation: Invalid action argument direction, assuming 'IN': " + strM);
                        bVar.c = ActionArgument.Direction.IN;
                    }
                } else if (Descriptor.Service.ELEMENT.relatedStateVariable.equals(nodeItem)) {
                    bVar.b = m.m(nodeItem);
                } else if (Descriptor.Service.ELEMENT.retval.equals(nodeItem)) {
                    bVar.f110d = true;
                }
            }
        }
    }

    public void o(fl.f fVar, Node node) throws DescriptorBindingException {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1 && Descriptor.Service.ELEMENT.action.equals(nodeItem)) {
                fl.a aVar = new fl.a();
                m(aVar, nodeItem);
                fVar.f.add(aVar);
            }
        }
    }

    public void p(fl.f fVar, l lVar) {
        fVar.b = lVar.f();
        fVar.a = lVar.g();
        if (lVar instanceof k) {
            k kVar = (k) lVar;
            fVar.f116d = kVar.n();
            fVar.f117e = kVar.p();
            fVar.c = kVar.o();
        }
    }

    public void r(fl.f fVar, Node node) {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1 && Descriptor.Service.ELEMENT.stateVariable.equals(nodeItem)) {
                g gVar = new g();
                s(gVar, (Element) nodeItem);
                fVar.g.add(gVar);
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
