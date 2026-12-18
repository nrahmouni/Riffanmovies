package ol;

import java.net.URL;
import java.util.List;
import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.o;
import pl.y;
import pl.z;

/* JADX INFO: compiled from: IncomingSubscribeRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b extends org.fourthline.cling.model.message.b {
    public final ql.f h;

    public b(org.fourthline.cling.model.message.b bVar, ql.f fVar) {
        super(bVar);
        this.h = fVar;
    }

    public String A() {
        y yVar = (y) j().r(UpnpHeader.Type.SID, y.class);
        if (yVar != null) {
            return (String) yVar.b();
        }
        return null;
    }

    public boolean B() {
        if (j().r(UpnpHeader.Type.NT, o.class) != null) {
            return true;
        }
        return false;
    }

    public List<URL> y() {
        pl.b bVar = (pl.b) j().r(UpnpHeader.Type.CALLBACK, pl.b.class);
        if (bVar != null) {
            return (List) bVar.b();
        }
        return null;
    }

    public Integer z() {
        z zVar = (z) j().r(UpnpHeader.Type.TIMEOUT, z.class);
        if (zVar != null) {
            return (Integer) zVar.b();
        }
        return null;
    }
}
