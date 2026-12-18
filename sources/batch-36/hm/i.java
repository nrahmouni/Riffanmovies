package hm;

import java.util.Set;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import org.fourthline.cling.support.lastchange.LastChangeParser;
import org.fourthline.cling.support.renderingcontrol.lastchange.RenderingControlVariable;

/* JADX INFO: compiled from: RenderingControlLastChangeParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class i extends LastChangeParser {
    public String o() {
        return "urn:schemas-upnp-org:metadata-1-0/RCS/";
    }

    public Source[] e() {
        if (il.f.a) {
            return null;
        }
        return new Source[]{new StreamSource(Thread.currentThread().getContextClassLoader().getResourceAsStream("org/fourthline/cling/support/renderingcontrol/metadata-1.0-rcs.xsd"))};
    }

    public Set<Class<? extends dm.b>> n() {
        return RenderingControlVariable.a;
    }
}
