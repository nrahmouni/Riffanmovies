package org.fourthline.cling.support.lastchange;

import dm.j;
import il.m;
import java.io.StringReader;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilderFactory;
import org.fourthline.cling.support.shared.AbstractMap;
import org.seamless.xml.SAXParser;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class LastChangeParser extends SAXParser {
    public static final Logger e = Logger.getLogger(LastChangeParser.class.getName());

    public class a extends SAXParser.a<j> {
        public a(j jVar, SAXParser.a aVar) {
            super(jVar, aVar);
        }

        public boolean d(String str, String str2, String str3) {
            return CONSTANTS.InstanceID.equals(str2);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            int length = attributes.getLength();
            Map.Entry<String, String>[] entryArr = new Map.Entry[length];
            for (int i = 0; i < length; i++) {
                entryArr[i] = new AbstractMap.SimpleEntry(attributes.getLocalName(i), attributes.getValue(i));
            }
            try {
                dm.b bVarI = LastChangeParser.this.i(str2, entryArr);
                if (bVarI != null) {
                    ((j) b()).b().add(bVarI);
                }
            } catch (Exception e) {
                LastChangeParser.e.warning("Error reading event XML, ignoring value: " + om.a.a(e));
            }
        }
    }

    public class b extends SAXParser.a<dm.a> {
        public b(dm.a aVar, SAXParser sAXParser) {
            super(aVar, sAXParser);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            String value;
            super.startElement(str, str2, str3, attributes);
            if (CONSTANTS.InstanceID.equals(str2) && (value = attributes.getValue(CONSTANTS.val.name())) != null) {
                j jVar = new j(new org.fourthline.cling.model.types.b(value));
                ((dm.a) b()).a().add(jVar);
                LastChangeParser.this.new a(jVar, this);
            }
        }
    }

    public abstract String o();

    public enum CONSTANTS {
        Event,
        InstanceID,
        val;

        public boolean equals(String str) {
            return name().equals(str);
        }
    }

    public Set<Class<? extends dm.b>> n() {
        return Collections.EMPTY_SET;
    }

    public dm.a p(String str) throws Exception {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("Null or empty XML");
        }
        dm.a aVar = new dm.a();
        new b(aVar, this);
        Logger logger = e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("Parsing 'LastChange' event XML content");
            logger.fine("===================================== 'LastChange' BEGIN ============================================");
            logger.fine(str);
            logger.fine("====================================== 'LastChange' END  ============================================");
        }
        f(new InputSource(new StringReader(str)));
        logger.fine("Parsed event with instances IDs: " + aVar.a().size());
        if (logger.isLoggable(Level.FINEST)) {
            for (j jVar : aVar.a()) {
                e.finest("InstanceID '" + jVar.a() + "' has values: " + jVar.b().size());
                for (dm.b bVar : jVar.b()) {
                    e.finest(bVar.c() + " => " + bVar.d());
                }
            }
        }
        return aVar;
    }

    public Document h(dm.a aVar) throws Exception {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        Document documentNewDocument = documentBuilderFactoryNewInstance.newDocumentBuilder().newDocument();
        m(aVar, documentNewDocument);
        return documentNewDocument;
    }

    public dm.b i(String str, Map.Entry<String, String>[] entryArr) throws Exception {
        for (Class<? extends dm.b> cls : n()) {
            if (cls.getSimpleName().equals(str)) {
                return cls.getConstructor(Map.Entry[].class).newInstance(entryArr);
            }
        }
        return null;
    }

    public String j(dm.a aVar) throws Exception {
        return m.h(h(aVar));
    }

    public void k(dm.b bVar, Document document, Element element) {
        String strC = bVar.c();
        Map.Entry[] entryArrA = bVar.a();
        if (entryArrA != null && entryArrA.length > 0) {
            Element elementB = m.b(document, element, strC);
            for (Map.Entry entry : entryArrA) {
                elementB.setAttribute((String) entry.getKey(), qm.b.a((String) entry.getValue()));
            }
        }
    }

    public void l(dm.a aVar, Document document, Element element) {
        for (j jVar : aVar.a()) {
            if (jVar.a() != null) {
                Element elementB = m.b(document, element, CONSTANTS.InstanceID.name());
                elementB.setAttribute(CONSTANTS.val.name(), jVar.a().toString());
                Iterator it = jVar.b().iterator();
                while (it.hasNext()) {
                    k((dm.b) it.next(), document, elementB);
                }
            }
        }
    }

    public void m(dm.a aVar, Document document) {
        Element elementCreateElementNS = document.createElementNS(o(), CONSTANTS.Event.name());
        document.appendChild(elementCreateElementNS);
        l(aVar, document, elementCreateElementNS);
    }
}
