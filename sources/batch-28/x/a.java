package x;

import java.util.Map;
import org.fourthline.cling.model.message.UpnpResponse;

/* JADX INFO: compiled from: ServiceExecutor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a extends hl.a {
    public final hl.a c;
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(hl.a aVar, boolean z) {
        super(aVar.e());
        wh.p.g(aVar, "actionCallback");
        this.c = aVar;
        this.d = z;
    }

    public void d(jl.d<? extends ql.l<?, ?>> dVar, UpnpResponse upnpResponse, String str) {
        org.fourthline.cling.model.meta.a aVarA;
        if (this.d) {
            v.b bVarA = q.a();
            StringBuilder sb = new StringBuilder();
            sb.append((dVar == null || (aVarA = dVar.a()) == null) ? null : aVarA.d());
            sb.append(" [failure] ");
            sb.append(str);
            v.b.i(bVarA, sb.toString(), null, 2, null);
        }
        this.c.d(dVar, upnpResponse, str);
    }

    public void h(jl.d<? extends ql.l<?, ?>> dVar) {
        Map mapH;
        org.fourthline.cling.model.meta.a aVarA;
        if (this.d) {
            v.b bVarA = q.a();
            StringBuilder sb = new StringBuilder();
            sb.append((dVar == null || (aVarA = dVar.a()) == null) ? null : aVarA.d());
            sb.append(" [success] ");
            sb.append((dVar == null || (mapH = dVar.h()) == null) ? null : mapH.toString());
            v.b.f(bVarA, sb.toString(), null, 2, null);
        }
        this.c.h(dVar);
    }
}
