package com.applovin.impl;

import android.util.Xml;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d8 {
    private final com.applovin.impl.sdk.o a;
    private Stack b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f25c;
    private long d;
    private b e;

    public class a implements ContentHandler {
        @Override // org.xml.sax.ContentHandler
        public void endPrefixMapping(String str) {
        }

        @Override // org.xml.sax.ContentHandler
        public void ignorableWhitespace(char[] cArr, int i, int i2) {
        }

        @Override // org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
        }

        @Override // org.xml.sax.ContentHandler
        public void setDocumentLocator(Locator locator) {
        }

        @Override // org.xml.sax.ContentHandler
        public void skippedEntity(String str) {
        }

        @Override // org.xml.sax.ContentHandler
        public void startPrefixMapping(String str, String str2) {
        }

        public a() {
        }

        @Override // org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) {
            String strTrim = new String(Arrays.copyOfRange(cArr, i, i2)).trim();
            if (StringUtils.isValidString(strTrim)) {
                d8.this.f25c.append(strTrim);
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void endDocument() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - d8.this.d;
            com.applovin.impl.sdk.o unused = d8.this.a;
            if (com.applovin.impl.sdk.o.a()) {
                d8.this.a.a("XmlParser", "Finished parsing in " + seconds + " seconds");
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            d8 d8Var = d8.this;
            d8Var.e = (b) d8Var.b.pop();
            d8.this.e.d(d8.this.f25c.toString().trim());
            d8.this.f25c.setLength(0);
        }

        @Override // org.xml.sax.ContentHandler
        public void startDocument() {
            com.applovin.impl.sdk.o unused = d8.this.a;
            if (com.applovin.impl.sdk.o.a()) {
                d8.this.a.a("XmlParser", "Begin parsing...");
            }
            d8.this.d = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        }

        @Override // org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            try {
                b bVar = !d8.this.b.isEmpty() ? (b) d8.this.b.peek() : null;
                b bVar2 = new b(str2, d8.this.a(attributes), bVar);
                if (bVar != null) {
                    bVar.a(bVar2);
                }
                d8.this.b.push(bVar2);
            } catch (Exception e) {
                com.applovin.impl.sdk.o unused = d8.this.a;
                if (com.applovin.impl.sdk.o.a()) {
                    d8.this.a.a("XmlParser", "Unable to process element <" + str2 + ">", e);
                }
                throw new SAXException("Failed to start element", e);
            }
        }
    }

    public static class b extends c8 {
        public void a(c8 c8Var) {
            if (c8Var == null) {
                throw new IllegalArgumentException("None specified.");
            }
            ((c8) this).e.add(c8Var);
        }

        public void d(String str) {
            ((c8) this).d = str;
        }

        public b(String str, Map map, c8 c8Var) {
            super(str, map, c8Var);
        }
    }

    public d8(com.applovin.impl.sdk.k kVar) {
        if (kVar != null) {
            this.a = kVar.O();
            return;
        }
        throw new IllegalArgumentException("No sdk specified.");
    }

    public static c8 a(String str, com.applovin.impl.sdk.k kVar) {
        return new d8(kVar).a(str);
    }

    public c8 a(String str) throws SAXException {
        if (str != null) {
            this.f25c = new StringBuilder();
            this.b = new Stack();
            this.e = null;
            Xml.parse(str, new a());
            b bVar = this.e;
            if (bVar != null) {
                return bVar;
            }
            throw new SAXException("Unable to parse XML into node");
        }
        throw new IllegalArgumentException("Unable to parse. No XML specified.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map a(Attributes attributes) {
        if (attributes != null) {
            int length = attributes.getLength();
            HashMap map = new HashMap(length);
            for (int i = 0; i < length; i++) {
                map.put(attributes.getQName(i), attributes.getValue(i));
            }
            return map;
        }
        return Collections.emptyMap();
    }
}
