package bm;

import dm.b;
import il.f;
import java.util.Set;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable;
import org.fourthline.cling.support.lastchange.LastChangeParser;

/* JADX INFO: compiled from: AVTransportLastChangeParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a extends LastChangeParser {
    public String o() {
        return "urn:schemas-upnp-org:metadata-1-0/AVT/";
    }

    public Source[] e() {
        if (f.a) {
            return null;
        }
        return new Source[]{new StreamSource(Thread.currentThread().getContextClassLoader().getResourceAsStream("org/fourthline/cling/support/avtransport/metadata-1.01-avt.xsd"))};
    }

    public Set<Class<? extends b>> n() {
        return AVTransportVariable.a;
    }
}
