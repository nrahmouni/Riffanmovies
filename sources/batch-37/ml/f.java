package ml;

import java.net.URL;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.e0;
import pl.x;
import ul.u;

/* JADX INFO: compiled from: OutgoingActionRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class f extends org.fourthline.cling.model.message.b implements b {
    public static Logger i = Logger.getLogger(f.class.getName());
    public final String h;

    public f(jl.d dVar, URL url) {
        this(dVar.a(), new UpnpRequest(UpnpRequest.Method.POST, url));
        if (!(dVar instanceof jl.g)) {
            if (dVar.b() != null) {
                j().putAll(dVar.b().a());
            }
        } else {
            jl.g gVar = (jl.g) dVar;
            if (gVar.o() == null || gVar.o().b() == null) {
                return;
            }
            j().m(UpnpHeader.Type.USER_AGENT, new e0(gVar.o().b()));
        }
    }

    @Override // ml.a
    public String a() {
        return this.h;
    }

    public f(org.fourthline.cling.model.meta.a aVar, UpnpRequest upnpRequest) {
        x xVar;
        super(upnpRequest);
        j().m(UpnpHeader.Type.CONTENT_TYPE, new pl.d(pl.d.d));
        if (aVar instanceof org.fourthline.cling.model.meta.b) {
            i.fine("Adding magic control SOAP action header for state variable query action");
            xVar = new x(new u("schemas-upnp-org", "control-1-0", null, aVar.d()));
        } else {
            xVar = new x(new u(aVar.g().g(), aVar.d()));
        }
        this.h = ((u) xVar.b()).d();
        if (((UpnpRequest) k()).d().equals(UpnpRequest.Method.POST)) {
            j().m(UpnpHeader.Type.SOAPACTION, xVar);
            i.fine("Added SOAP action header: " + xVar);
            return;
        }
        throw new IllegalArgumentException("Can't send action with request method: " + ((UpnpRequest) k()).d());
    }
}
