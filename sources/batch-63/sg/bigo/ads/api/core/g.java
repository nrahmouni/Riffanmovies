package sg.bigo.ads.api.core;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g {

    @NonNull
    public final c a;

    @NonNull
    public final sg.bigo.ads.api.a.l b;

    @NonNull
    public final sg.bigo.ads.api.b c;

    @Nullable
    public sg.bigo.ads.common.g d;
    public final Context e;
    public final Context f;

    public static class a {

        @Nullable
        public sg.bigo.ads.common.g a;

        @NonNull
        private final c b;

        @NonNull
        private final sg.bigo.ads.api.a.l c;

        @NonNull
        private final sg.bigo.ads.api.b d;

        @NonNull
        private final Context e;
        private final Context f;

        public a(@NonNull c cVar, @NonNull sg.bigo.ads.api.a.l lVar, @NonNull sg.bigo.ads.api.b bVar, @NonNull Context context, @NonNull Context context2) {
            this.b = cVar;
            this.c = lVar;
            this.d = bVar;
            this.e = context;
            this.f = context2;
        }

        public final g a() {
            g gVar = new g(this.b, this.c, this.d, this.e, this.f, (byte) 0);
            gVar.d = this.a;
            return gVar;
        }
    }

    private g(@NonNull c cVar, @NonNull sg.bigo.ads.api.a.l lVar, @NonNull sg.bigo.ads.api.b bVar, @NonNull Context context, @NonNull Context context2) {
        this.a = cVar;
        this.b = lVar;
        this.c = bVar;
        this.e = context;
        this.f = context2;
    }

    public /* synthetic */ g(c cVar, sg.bigo.ads.api.a.l lVar, sg.bigo.ads.api.b bVar, Context context, Context context2, byte b) {
        this(cVar, lVar, bVar, context, context2);
    }

    public final g a(c cVar) {
        g gVar = new g(cVar, this.b, this.c, this.e, this.f);
        gVar.d = this.d;
        return gVar;
    }
}
