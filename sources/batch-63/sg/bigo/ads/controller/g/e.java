package sg.bigo.ads.controller.g;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import sg.bigo.ads.common.u.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class e<T extends sg.bigo.ads.common.u.a> extends a<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final sg.bigo.ads.controller.b f85j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final Map<String, Object> f86k;

    public e(@NonNull Map<String, Object> map, @NonNull sg.bigo.ads.common.g gVar, @Nullable sg.bigo.ads.controller.a.b bVar, @NonNull sg.bigo.ads.controller.b bVar2) {
        super(gVar, bVar);
        this.f85j = bVar2;
        this.f86k = map;
    }

    @Override // sg.bigo.ads.controller.g.a
    public final void a(int i, int i2, String str) {
        this.f85j.a(a(), i, i2, str, null);
    }

    @Override // sg.bigo.ads.controller.g.a
    public final void a(@NonNull String str, @NonNull Map<String, Object> map) {
        this.f85j.a(a(), new String[]{str});
    }

    @Override // sg.bigo.ads.controller.g.a
    @CallSuper
    public void a(@NonNull a.b bVar) {
        for (String str : this.f86k.keySet()) {
            bVar.a(str, this.f86k.get(str));
        }
    }
}
