package sg.bigo.ads.controller.d;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import okhttp3.HttpUrl;
import sg.bigo.ads.common.k;
import sg.bigo.ads.controller.a.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements k {

    @Nullable
    public final sg.bigo.ads.controller.a.b a;

    public static class a implements k.b {

        @Nullable
        private final String a;

        @Nullable
        private final String b;
        private final boolean c;

        @Nullable
        private final String d;

        public a(@Nullable String str, @Nullable j jVar) {
            this.a = str;
            if (jVar != null) {
                boolean zC = jVar.c();
                this.c = zC;
                this.b = jVar.a();
                str = sg.bigo.ads.controller.a.d.a(str, zC ? jVar.b() : jVar.a());
            } else {
                this.c = false;
                this.b = HttpUrl.FRAGMENT_ENCODE_SET;
            }
            this.d = str;
        }

        @Override // sg.bigo.ads.common.k.b
        @Nullable
        public final String a() {
            return this.d;
        }

        @Override // sg.bigo.ads.common.k.b
        @Nullable
        public final String b() {
            return this.a;
        }

        @Override // sg.bigo.ads.common.k.b
        @Nullable
        public final String c() {
            return this.b;
        }

        @Override // sg.bigo.ads.common.k.b
        public final boolean d() {
            return this.c;
        }
    }

    public d(@Nullable sg.bigo.ads.controller.a.b bVar) {
        this.a = bVar;
    }

    @Override // sg.bigo.ads.common.k
    @NonNull
    public final k.b a(@Nullable String str) {
        sg.bigo.ads.controller.a.b bVar = this.a;
        return new a(str, bVar != null ? bVar.a.i.b : null);
    }
}
