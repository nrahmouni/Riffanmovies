package com.google.android.exoplayer2.source.hls.playlist;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HlsMediaPlaylist.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c extends o4.d {
    public final int d;
    public final long e;
    public final long f;
    public final boolean g;
    public final int h;
    public final long i;
    public final int j;
    public final long k;
    public final boolean l;
    public final boolean m;

    @Nullable
    public final DrmInitData n;
    public final List<a> o;
    public final long p;

    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static final class a implements Comparable<Long> {
        public final String a;

        @Nullable
        public final a b;
        public final long c;
        public final String d;
        public final int e;
        public final long f;

        @Nullable
        public final DrmInitData g;

        @Nullable
        public final String h;

        @Nullable
        public final String i;
        public final long j;
        public final long k;
        public final boolean l;

        public a(String str, long j, long j2, @Nullable String str2, @Nullable String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false);
        }

        public a(String str, @Nullable a aVar, String str2, long j, int i, long j2, @Nullable DrmInitData drmInitData, @Nullable String str3, @Nullable String str4, long j3, long j4, boolean z) {
            this.a = str;
            this.b = aVar;
            this.d = str2;
            this.c = j;
            this.e = i;
            this.f = j2;
            this.g = drmInitData;
            this.h = str3;
            this.i = str4;
            this.j = j3;
            this.k = j4;
            this.l = z;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compareTo(Long l) {
            if (this.f > l.longValue()) {
                return 1;
            }
            return this.f < l.longValue() ? -1 : 0;
        }
    }

    public c(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, @Nullable DrmInitData drmInitData, List<a> list2) {
        super(str, list, z2);
        this.d = i;
        this.f = j2;
        this.g = z;
        this.h = i2;
        this.i = j3;
        this.j = i3;
        this.k = j4;
        this.l = z3;
        this.m = z4;
        this.n = drmInitData;
        this.o = Collections.unmodifiableList(list2);
        if (list2.isEmpty()) {
            this.p = 0L;
        } else {
            a aVar = list2.get(list2.size() - 1);
            this.p = aVar.f + aVar.c;
        }
        this.e = j == -9223372036854775807L ? -9223372036854775807L : j >= 0 ? j : this.p + j;
    }

    @Override // f4.d
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public c copy(List<StreamKey> list) {
        return this;
    }

    public boolean e(c cVar) {
        if (cVar == null) {
            return true;
        }
        long j = this.i;
        long j2 = cVar.i;
        if (j > j2) {
            return true;
        }
        if (j < j2) {
            return false;
        }
        int size = this.o.size();
        int size2 = cVar.o.size();
        if (size <= size2) {
            return size == size2 && this.l && !cVar.l;
        }
        return true;
    }

    public c b(long j, int i) {
        return new c(this.d, ((o4.d) this).a, ((o4.d) this).b, this.e, j, true, i, this.i, this.j, this.k, ((o4.d) this).c, this.l, this.m, this.n, this.o);
    }

    public c c() {
        return this.l ? this : new c(this.d, ((o4.d) this).a, ((o4.d) this).b, this.e, this.f, this.g, this.h, this.i, this.j, this.k, ((o4.d) this).c, true, this.m, this.n, this.o);
    }

    public long d() {
        return this.f + this.p;
    }
}
