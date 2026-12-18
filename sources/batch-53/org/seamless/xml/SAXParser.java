package org.seamless.xml;

import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.logging.Logger;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.Source;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class SAXParser {
    public static final Logger b = Logger.getLogger(SAXParser.class.getName());
    public static final URI c = URI.create("http://www.w3.org/2001/xml.xsd");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final URL f183d = Thread.currentThread().getContextClassLoader().getResource("org/seamless/schemas/xml.xsd");
    public final XMLReader a;

    public static class a<I> extends DefaultHandler {
        public SAXParser a;
        public I b;
        public a c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public StringBuilder f184d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Attributes f185e;

        public a(I i, SAXParser sAXParser) {
            this(i, sAXParser, null);
        }

        public boolean d(String str, String str2, String str3) {
            return false;
        }

        public a(I i, a aVar) {
            this(i, aVar.c(), aVar);
        }

        public String a() {
            return this.f184d.toString();
        }

        public I b() {
            return this.b;
        }

        public SAXParser c() {
            return this.a;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) throws SAXException {
            this.f184d.append(cArr, i, i2);
        }

        public void e() {
            a aVar;
            SAXParser sAXParser = this.a;
            if (sAXParser == null || (aVar = this.c) == null) {
                return;
            }
            sAXParser.g(aVar);
            this.f185e = null;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            this.f184d = new StringBuilder();
            this.f185e = new AttributesImpl(attributes);
            SAXParser.b.finer(getClass().getSimpleName() + " starting: " + str2);
        }

        public a(I i, SAXParser sAXParser, a aVar) {
            this.f184d = new StringBuilder();
            this.b = i;
            this.a = sAXParser;
            this.c = aVar;
            if (sAXParser != null) {
                sAXParser.g(this);
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) throws SAXException {
            if (d(str, str2, str3)) {
                SAXParser.b.finer(getClass().getSimpleName() + ": last element, switching to parent: " + str2);
                e();
                return;
            }
            SAXParser.b.finer(getClass().getSimpleName() + " ending: " + str2);
        }
    }

    public class b implements ErrorHandler {
        public b() {
        }

        @Override // org.xml.sax.ErrorHandler
        public void error(SAXParseException sAXParseException) throws SAXException {
            throw new SAXException(sAXParseException);
        }

        @Override // org.xml.sax.ErrorHandler
        public void fatalError(SAXParseException sAXParseException) throws SAXException {
            throw new SAXException(sAXParseException);
        }

        @Override // org.xml.sax.ErrorHandler
        public void warning(SAXParseException sAXParseException) throws SAXException {
            throw new SAXException(sAXParseException);
        }
    }

    public SAXParser() {
        this(null);
    }

    public Source[] e() {
        return null;
    }

    public SAXParser(DefaultHandler defaultHandler) {
        XMLReader xMLReaderB = b();
        this.a = xMLReaderB;
        if (defaultHandler != null) {
            xMLReaderB.setContentHandler(defaultHandler);
        }
    }

    public Schema c(Source[] sourceArr) {
        try {
            SchemaFactory schemaFactoryNewInstance = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
            schemaFactoryNewInstance.setResourceResolver(new qm.a(new HashMap<URI, URL>() { // from class: org.seamless.xml.SAXParser.1
                {
                    put(SAXParser.c, SAXParser.f183d);
                }
            }));
            return schemaFactoryNewInstance.newSchema(sourceArr);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public ErrorHandler d() {
        return new b();
    }

    public void f(InputSource inputSource) throws ParserException {
        try {
            this.a.parse(inputSource);
        } catch (Exception e2) {
            throw new ParserException(e2);
        }
    }

    public void g(ContentHandler contentHandler) {
        this.a.setContentHandler(contentHandler);
    }

    public XMLReader b() {
        try {
            if (e() != null) {
                SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
                sAXParserFactoryNewInstance.setNamespaceAware(true);
                sAXParserFactoryNewInstance.setSchema(c(e()));
                XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
                xMLReader.setErrorHandler(d());
                return xMLReader;
            }
            return XMLReaderFactory.createXMLReader();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
