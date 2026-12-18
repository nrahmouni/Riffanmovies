package sg.bigo.ads.common.u;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g {
    public static d a;

    @NonNull
    public static c<sg.bigo.ads.common.u.c.a> a(@NonNull sg.bigo.ads.common.u.b.c cVar) {
        b.a aVar = new b.a();
        a.c(cVar, aVar);
        return new c<>(aVar.b, aVar.c);
    }

    public static void a(@NonNull sg.bigo.ads.common.u.b.a aVar, @Nullable b bVar) {
        if (bVar == null) {
            bVar = b.d;
        }
        a.b(aVar, bVar);
    }
}
