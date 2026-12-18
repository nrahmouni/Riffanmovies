package sg.bigo.ads.common.u.c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.common.utils.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d implements c<String> {
    public final a a;
    public final String b;

    public d(@NonNull a aVar) {
        this.a = aVar;
        this.b = g.a(aVar.b);
    }

    @NonNull
    public final String a() {
        return this.b;
    }

    @Nullable
    public final String a(String str) {
        return this.a.a(str);
    }
}
