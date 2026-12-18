package ol;

import java.net.URL;
import java.util.Collection;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.NotificationSubtype;
import pl.o;
import pl.p;
import pl.y;

/* JADX INFO: compiled from: OutgoingEventRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e extends org.fourthline.cling.model.message.b {
    public final Collection<tl.d> h;

    public e(kl.a aVar, URL url, org.fourthline.cling.model.types.b bVar, Collection<tl.d> collection) {
        super(new UpnpRequest(UpnpRequest.Method.NOTIFY, url));
        j().m(UpnpHeader.Type.CONTENT_TYPE, new pl.d());
        j().m(UpnpHeader.Type.NT, new o());
        j().m(UpnpHeader.Type.NTS, new p(NotificationSubtype.PROPCHANGE));
        j().m(UpnpHeader.Type.SID, new y(aVar.I()));
        j().m(UpnpHeader.Type.SEQ, new pl.h(bVar.c().longValue()));
        this.h = collection;
    }

    public Collection<tl.d> y() {
        return this.h;
    }

    public e(kl.a aVar, URL url) {
        this(aVar, url, aVar.t(), aVar.C().values());
    }
}
