package qm;

import java.io.InputStream;
import java.io.Reader;
import java.net.URI;
import java.net.URL;
import java.util.Map;
import java.util.logging.Logger;
import org.w3c.dom.ls.LSInput;
import org.w3c.dom.ls.LSResourceResolver;

/* JADX INFO: compiled from: CatalogResourceResolver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a implements LSResourceResolver {
    public static Logger b = Logger.getLogger(a.class.getName());
    public final Map<URI, URL> a;

    /* JADX INFO: renamed from: qm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CatalogResourceResolver.java */
    public static final class C0012a implements LSInput {
        public InputStream a;

        @Override // org.w3c.dom.ls.LSInput
        public String getBaseURI() {
            return null;
        }

        @Override // org.w3c.dom.ls.LSInput
        public boolean getCertifiedText() {
            return false;
        }

        @Override // org.w3c.dom.ls.LSInput
        public Reader getCharacterStream() {
            return null;
        }

        @Override // org.w3c.dom.ls.LSInput
        public String getEncoding() {
            return null;
        }

        @Override // org.w3c.dom.ls.LSInput
        public String getPublicId() {
            return null;
        }

        @Override // org.w3c.dom.ls.LSInput
        public String getStringData() {
            return null;
        }

        @Override // org.w3c.dom.ls.LSInput
        public String getSystemId() {
            return null;
        }

        @Override // org.w3c.dom.ls.LSInput
        public void setBaseURI(String str) {
        }

        @Override // org.w3c.dom.ls.LSInput
        public void setByteStream(InputStream inputStream) {
        }

        @Override // org.w3c.dom.ls.LSInput
        public void setCertifiedText(boolean z) {
        }

        @Override // org.w3c.dom.ls.LSInput
        public void setCharacterStream(Reader reader) {
        }

        @Override // org.w3c.dom.ls.LSInput
        public void setEncoding(String str) {
        }

        @Override // org.w3c.dom.ls.LSInput
        public void setPublicId(String str) {
        }

        @Override // org.w3c.dom.ls.LSInput
        public void setStringData(String str) {
        }

        @Override // org.w3c.dom.ls.LSInput
        public void setSystemId(String str) {
        }

        @Override // org.w3c.dom.ls.LSInput
        public InputStream getByteStream() {
            return this.a;
        }

        public C0012a(InputStream inputStream) {
            this.a = inputStream;
        }
    }

    @Override // org.w3c.dom.ls.LSResourceResolver
    public LSInput resolveResource(String str, String str2, String str3, String str4, String str5) {
        b.finest("Trying to resolve system identifier URI in catalog: " + str4);
        URL url = this.a.get(URI.create(str4));
        if (url == null) {
            b.info("System identifier not found in catalog, continuing with default resolution (this most likely means remote HTTP request!): " + str4);
            return null;
        }
        b.finest("Loading catalog resource: " + url);
        try {
            C0012a c0012a = new C0012a(url.openStream());
            c0012a.setBaseURI(str5);
            c0012a.setSystemId(str4);
            c0012a.setPublicId(str3);
            return c0012a;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public a(Map<URI, URL> map) {
        this.a = map;
    }
}
