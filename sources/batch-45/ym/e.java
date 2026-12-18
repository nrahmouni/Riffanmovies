package ym;

/* JADX INFO: compiled from: VideoViewConfig.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final c e;
    public final int f;
    public final zm.c g;
    public final boolean h;

    /* JADX INFO: compiled from: VideoViewConfig.java */
    public static final class b {
        public boolean a;
        public boolean c;
        public c e;
        public int f;
        public zm.c g;
        public boolean b = true;
        public boolean d = true;
        public boolean h = true;

        public e j() {
            return new e(this);
        }

        public b k(c cVar) {
            this.e = cVar;
            return this;
        }

        public static /* synthetic */ d e(b bVar) {
            bVar.getClass();
            return null;
        }
    }

    public e(b bVar) {
        this.d = bVar.a;
        this.b = bVar.c;
        this.a = bVar.b;
        this.c = bVar.d;
        b.e(bVar);
        this.f = bVar.f;
        if (bVar.e == null) {
            this.e = ym.a.a();
        } else {
            this.e = bVar.e;
        }
        if (bVar.g == null) {
            this.g = zm.e.b();
        } else {
            this.g = bVar.g;
        }
        this.h = bVar.h;
    }

    public static b a() {
        return new b();
    }
}
