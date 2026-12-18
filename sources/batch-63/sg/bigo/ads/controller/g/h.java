package sg.bigo.ads.controller.g;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h extends a<sg.bigo.ads.controller.a.f> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final sg.bigo.ads.controller.b f87j;

    public h(@NonNull sg.bigo.ads.common.g gVar, @NonNull sg.bigo.ads.controller.a.b bVar, long j2, @NonNull sg.bigo.ads.controller.b bVar2) {
        super(gVar, bVar, j2);
        this.f87j = bVar2;
    }

    @Override // sg.bigo.ads.controller.g.a
    public final void a(int i, int i2, String str) {
        this.f87j.a(a(), i, i2, str, null);
    }

    @Override // sg.bigo.ads.controller.g.a
    public final void a(@NonNull String str, @NonNull Map<String, Object> map) {
        this.f87j.a(a(), new String[]{str});
    }

    @Override // sg.bigo.ads.controller.g.a
    public final void a(@NonNull a.b bVar) {
        bVar.a("req_status", Integer.valueOf(sg.bigo.ads.common.f.b.c()));
        sg.bigo.ads.common.b bVarAc = this.b.ac();
        String strValueOf = kf.b.ANONYMOUS_REGION_ID;
        bVar.a("bat_stat", bVarAc != null ? String.valueOf(bVarAc.c) : kf.b.ANONYMOUS_REGION_ID);
        bVar.a("bat_num", bVarAc != null ? String.valueOf(bVarAc.a) : kf.b.ANONYMOUS_REGION_ID);
        if (bVarAc != null) {
            strValueOf = String.valueOf(bVarAc.b);
        }
        bVar.a("bat_scale", strValueOf);
        bVar.a("coppa", Integer.valueOf(sg.bigo.ads.common.x.a.p()));
    }

    @Override // sg.bigo.ads.controller.g.a
    @Nullable
    public final sg.bigo.ads.common.n.e c() {
        return sg.bigo.ads.common.u.a.e.d();
    }

    @Override // sg.bigo.ads.controller.g.a
    public final long e() {
        sg.bigo.ads.controller.a.b bVar = this.c;
        return bVar != null ? bVar.a.l.d : super.e();
    }

    @Override // sg.bigo.ads.controller.g.a
    @NonNull
    public final /* synthetic */ sg.bigo.ads.common.u.a f() {
        String str = this.i;
        return str != null ? this.c.b("/Ad/GetUniConfig", str) : this.c.b("/Ad/GetUniConfig", null);
    }

    @Override // sg.bigo.ads.controller.g.a
    public final void i() {
        sg.bigo.ads.common.x.a.w();
    }

    @Override // sg.bigo.ads.controller.g.a
    public final boolean j() {
        return sg.bigo.ads.api.a.i.a.c() && sg.bigo.ads.common.x.a.v();
    }
}
