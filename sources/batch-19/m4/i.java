package m4;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Representation.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class i {
    public final long a;
    public final Format b;
    public final String c;
    public final long d;
    public final List<d> e;
    public final h f;

    /* JADX INFO: compiled from: Representation.java */
    public static class b extends i implements l4.c {
        public final j.a g;

        public b(long j2, Format format, String str, j.a aVar, @Nullable List<d> list) {
            super(j2, format, str, aVar, list);
            this.g = aVar;
        }

        @Override // m4.i
        @Nullable
        public String a() {
            return null;
        }

        @Override // m4.i
        public l4.c b() {
            return this;
        }

        @Override // m4.i
        @Nullable
        public h c() {
            return null;
        }

        public long getDurationUs(long j2, long j4) {
            return this.g.e(j2, j4);
        }

        public long getFirstSegmentNum() {
            return this.g.c();
        }

        public int getSegmentCount(long j2) {
            return this.g.d(j2);
        }

        public long getSegmentNum(long j2, long j4) {
            return this.g.f(j2, j4);
        }

        public h getSegmentUrl(long j2) {
            return this.g.h(this, j2);
        }

        public long getTimeUs(long j2) {
            return this.g.g(j2);
        }

        public boolean isExplicit() {
            return this.g.i();
        }
    }

    /* JADX INFO: compiled from: Representation.java */
    public static class c extends i {
        public final Uri g;
        public final long h;

        @Nullable
        public final String i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public final h f40j;

        @Nullable
        public final k k;

        public c(long j2, Format format, String str, j.e eVar, @Nullable List<d> list, @Nullable String str2, long j4) {
            super(j2, format, str, eVar, list);
            this.g = Uri.parse(str);
            h hVarC = eVar.c();
            this.f40j = hVarC;
            this.i = str2;
            this.h = j4;
            this.k = hVarC != null ? null : new k(new h(null, 0L, j4));
        }

        @Override // m4.i
        @Nullable
        public String a() {
            return this.i;
        }

        @Override // m4.i
        @Nullable
        public l4.c b() {
            return this.k;
        }

        @Override // m4.i
        @Nullable
        public h c() {
            return this.f40j;
        }
    }

    public static i e(long j2, Format format, String str, j jVar, @Nullable List<d> list) {
        return f(j2, format, str, jVar, list, null);
    }

    @Nullable
    public abstract String a();

    @Nullable
    public abstract l4.c b();

    @Nullable
    public abstract h c();

    public i(long j2, Format format, String str, j jVar, @Nullable List<d> list) {
        this.a = j2;
        this.b = format;
        this.c = str;
        this.e = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.f = jVar.a(this);
        this.d = jVar.b();
    }

    public static i f(long j2, Format format, String str, j jVar, @Nullable List<d> list, @Nullable String str2) {
        if (jVar instanceof j.e) {
            return new c(j2, format, str, (j.e) jVar, list, str2, -1L);
        }
        if (jVar instanceof j.a) {
            return new b(j2, format, str, (j.a) jVar, list);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    @Nullable
    public h d() {
        return this.f;
    }
}
