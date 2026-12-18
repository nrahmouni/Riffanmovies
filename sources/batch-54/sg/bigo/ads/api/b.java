package sg.bigo.ads.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.UUID;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.api.b;
import sg.bigo.ads.api.core.h;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b<T extends b> {
    public final String a;
    public final String b;
    public int c;
    public int d;
    public int e;
    public long f;

    @NonNull
    public final a g = new a((byte) 0);

    public static class a implements h {
        public String a;

        @Nullable
        public final String b;

        @Nullable
        public String c;

        @Nullable
        public String d;

        @Nullable
        public String e;
        public long f;
        public int g;
        public String h;
        public int i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f57j;
        public long k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f58l;
        private long m;

        private a() {
            this.b = UUID.randomUUID().toString();
            this.a = "";
            this.c = "";
            this.d = "";
            this.e = "";
            this.g = 0;
            this.i = 0;
            this.h = "";
            this.f57j = 0L;
            this.k = 0L;
            this.f58l = 0L;
            this.m = 0L;
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        public final void a() {
            if (this.f58l == 0) {
                this.f58l = System.currentTimeMillis();
            }
        }

        public final void b() {
            if (this.m == 0) {
                this.m = System.currentTimeMillis();
            }
        }

        @Nullable
        public final String c() {
            return this.b;
        }

        @Nullable
        public final String d() {
            return this.c;
        }

        @Nullable
        public final String e() {
            return this.d;
        }

        @Nullable
        public final String f() {
            return this.e;
        }

        public final String g() {
            return this.a;
        }

        public final int h() {
            return this.g;
        }

        public final String i() {
            return this.h;
        }

        public final int j() {
            return this.i;
        }

        public final long k() {
            return this.f;
        }

        public final long l() {
            return this.f57j;
        }

        public final long m() {
            return this.k;
        }

        public final long n() {
            return this.f58l;
        }

        public final long o() {
            return this.m;
        }
    }

    public b(String str, @Nullable String str2) {
        this.a = str;
        this.b = str2;
    }

    @Nullable
    public T a() {
        return null;
    }

    public final void a(String str) {
        this.g.a = str;
    }

    public final void a(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        a aVar = this.g;
        aVar.c = str;
        aVar.d = str2;
        aVar.e = str3;
    }

    public boolean a(int i) {
        return i != c();
    }

    @Nullable
    public sg.bigo.ads.api.core.d b() {
        if (q.a((CharSequence) this.a)) {
            return new sg.bigo.ads.api.core.d(1019, 10001, "Please pass slot id when constructing an ad request");
        }
        return null;
    }

    public final void b(int i) {
        a aVar = this.g;
        if (aVar.f57j == 0) {
            aVar.i = i;
            aVar.f57j = System.currentTimeMillis();
        }
    }

    public final void b(String str) {
        a aVar = this.g;
        if (aVar != null) {
            aVar.h = str;
        }
    }

    public abstract int c();

    public final void c(int i) {
        this.g.g = i;
    }

    @Nullable
    public Map<String, Object> d() {
        return null;
    }

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public l h() {
        return null;
    }
}
