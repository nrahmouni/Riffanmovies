package sg.bigo.ads.ad.interstitial.e.a;

import androidx.annotation.NonNull;
import sg.bigo.ads.ad.interstitial.d;
import sg.bigo.ads.common.utils.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b {
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f57j = new a(this, (byte) 0);

    public static class a {
        public final boolean a;
        public int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f58j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f59k;
        public final int l;

        /* JADX WARN: Code duplicated, block: B:14:0x005c */
        /* JADX WARN: Code duplicated, block: B:17:0x006e */
        /* JADX WARN: Code duplicated, block: B:18:0x0070 */
        /* JADX WARN: Code duplicated, block: B:20:0x0078 */
        /* JADX WARN: Code duplicated, block: B:22:0x0080 */
        private a(@NonNull b bVar) {
            int iC;
            int iD;
            int i = d.b;
            int iE = bVar.e();
            if (iE != 2) {
                if (iE != 3) {
                    this.a = false;
                    this.b = -1;
                    this.c = sg.bigo.ads.common.w.b.a(i, 0.15f);
                    this.d = i;
                    this.f = i;
                } else {
                    this.a = true;
                    this.b = sg.bigo.ads.common.w.b.a(-16777216, 0.3f);
                }
                this.e = sg.bigo.ads.common.w.b.a(this.f, 128);
                iC = bVar.c();
                if (iC != 2 || iC == 4) {
                    this.g = 0;
                    this.h = 0;
                } else {
                    this.g = this.b;
                    this.h = this.c;
                }
                this.i = -1;
                this.f58j = sg.bigo.ads.common.w.b.a(i, 0.15f);
                iD = bVar.d();
                if (iD != 2) {
                    this.f59k = -14972829;
                    this.l = 0;
                } else if (iD != 3) {
                    this.f59k = -16736769;
                    this.l = 0;
                } else {
                    this.f59k = 872415231;
                    this.l = -1;
                }
            }
            this.a = false;
            this.b = -16777216;
            this.c = sg.bigo.ads.common.w.b.a(-1, 0.15f);
            this.d = -1;
            this.f = -1;
            this.e = sg.bigo.ads.common.w.b.a(this.f, 128);
            iC = bVar.c();
            if (iC != 2) {
                this.g = 0;
                this.h = 0;
            } else {
                this.g = 0;
                this.h = 0;
            }
            this.i = -1;
            this.f58j = sg.bigo.ads.common.w.b.a(i, 0.15f);
            iD = bVar.d();
            if (iD != 2) {
                this.f59k = -14972829;
                this.l = 0;
            } else if (iD != 3) {
                this.f59k = -16736769;
                this.l = 0;
            } else {
                this.f59k = 872415231;
                this.l = -1;
            }
        }

        public /* synthetic */ a(b bVar, byte b) {
            this(bVar);
        }
    }

    public b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
    }

    public static boolean a(b bVar) {
        return bVar == null || bVar.b() == 0;
    }

    @NonNull
    public final a a() {
        return this.f57j;
    }

    public final int b() {
        int i = this.b;
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 0;
    }

    public int c() {
        int i = this.c;
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return i;
        }
        return 1;
    }

    public final int d() {
        int i = this.d;
        if (i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 1;
    }

    public final int e() {
        int i = this.e;
        if (i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 1;
    }

    public final int f() {
        int i = this.f;
        if (i == 2 || i == 4 || i == 6 || i == 8 || i == 10 || i == 12 || i == 14 || i == 16 || i == 18 || i == 20) {
            return i;
        }
        return 20;
    }

    public final long g() {
        int i = this.g;
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            return r.a.a(i);
        }
        return 0L;
    }

    public final long h() {
        int i = this.h;
        return (i == 0 || i == 1 || i == 2 || i == 3) ? r.a.a(i) : r.a.a(2);
    }

    public final int i() {
        int i = this.i;
        if (i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 3;
    }
}
