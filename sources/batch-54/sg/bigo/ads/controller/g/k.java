package sg.bigo.ads.controller.g;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class k extends sg.bigo.ads.controller.g.a<sg.bigo.ads.controller.a.f> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f74j;

    public interface a {
        void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map);

        void a(String str, int i, String str2, @Nullable Map<String, Object> map);
    }

    public k(@NonNull sg.bigo.ads.common.g gVar, @NonNull sg.bigo.ads.controller.a.b bVar, a aVar) {
        super(gVar, bVar);
        this.f74j = aVar;
    }

    public final void a(int i, int i2, String str) {
    }

    public final void a(String str, int i, int i2, String str2, @Nullable Map<String, Object> map) {
        super.a(str, i, i2, str2, map);
        a aVar = this.f74j;
        if (aVar != null) {
            aVar.a(str, a(), i, i2, str2, map);
        }
    }

    public final void a(String str, @NonNull String str2, @NonNull Map<String, Object> map) {
        super.a(str, str2, map);
        a aVar = this.f74j;
        if (aVar != null) {
            aVar.a(str, a(), str2, map);
        }
    }

    public final void a(@NonNull String str, @NonNull Map<String, Object> map) {
    }

    public final void a(@NonNull sg.bigo.ads.controller.g.a.b bVar) {
    }

    @Nullable
    public final sg.bigo.ads.common.n.e c() {
        return sg.bigo.ads.common.u.a.e.b();
    }

    public final sg.bigo.ads.common.u.f d() {
        return sg.bigo.ads.common.u.f.a("application/json");
    }

    public final long e() {
        sg.bigo.ads.controller.a.b bVar = ((sg.bigo.ads.controller.g.a) this).c;
        return bVar != null ? bVar.a.l.a : super.e();
    }

    @NonNull
    public final /* synthetic */ sg.bigo.ads.common.u.a f() {
        String str = ((sg.bigo.ads.controller.g.a) this).i;
        return str != null ? ((sg.bigo.ads.controller.g.a) this).c.b("/Ad/GetSDKConfig", str) : ((sg.bigo.ads.controller.g.a) this).c.b("/Ad/GetSDKConfig", null);
    }

    public final boolean h() {
        return false;
    }

    public final void i() {
    }

    public final boolean j() {
        return false;
    }
}
