package com.ironsource;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zv extends kp {
    public static final a f = new a(null);
    private static final String g = "ViewVisibilityTrigger";
    private final b d;
    private final bw e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public static final class b implements vo {
        public b() {
        }

        public void a(boolean z) {
            zv.this.a(!z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv(View view) {
        super(false, 1, null);
        wh.p.g(view, "view");
        b bVar = new b();
        this.d = bVar;
        bw bwVar = new bw(bVar);
        this.e = bwVar;
        bwVar.a(view);
        a(!bwVar.c());
    }

    public String b() {
        return g;
    }

    public final void e() {
        this.e.b();
    }
}
