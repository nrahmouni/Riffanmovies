package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.StreamKey;
import e5.f0;
import e5.h0;
import f4.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import u3.m;

/* JADX INFO: compiled from: SsManifest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a implements d<a> {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;

    @Nullable
    public final C0021a e;
    public final b[] f;
    public final long g;
    public final long h;

    /* JADX INFO: compiled from: SsManifest.java */
    public static class b {
        public final int a;
        public final String b;
        public final long c;
        public final String d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;

        @Nullable
        public final String i;
        public final Format[] j;
        public final int k;
        public final String l;
        public final String m;
        public final List<Long> n;
        public final long[] o;
        public final long p;

        public b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, @Nullable String str5, Format[] formatArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, formatArr, list, h0.s0(list, 1000000L, j), h0.r0(j2, 1000000L, j));
        }

        public Uri a(int i, int i2) {
            e5.a.f(this.j != null);
            e5.a.f(this.n != null);
            e5.a.f(i2 < this.n.size());
            String string = Integer.toString(this.j[i].e);
            String string2 = this.n.get(i2).toString();
            return f0.d(this.l, this.m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }

        public b b(Format[] formatArr) {
            return new b(this.l, this.m, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, formatArr, this.n, this.o, this.p);
        }

        public long c(int i) {
            if (i == this.k - 1) {
                return this.p;
            }
            long[] jArr = this.o;
            return jArr[i + 1] - jArr[i];
        }

        public int d(long j) {
            return h0.h(this.o, j, true, true);
        }

        public long e(int i) {
            return this.o[i];
        }

        public b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, @Nullable String str5, Format[] formatArr, List<Long> list, long[] jArr, long j2) {
            this.l = str;
            this.m = str2;
            this.a = i;
            this.b = str3;
            this.c = j;
            this.d = str4;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = str5;
            this.j = formatArr;
            this.n = list;
            this.o = jArr;
            this.p = j2;
            this.k = list.size();
        }
    }

    public a(int i, int i2, long j, long j2, long j3, int i3, boolean z, @Nullable C0021a c0021a, b[] bVarArr) {
        this(i, i2, j2 == 0 ? -9223372036854775807L : h0.r0(j2, 1000000L, j), j3 != 0 ? h0.r0(j3, 1000000L, j) : -9223372036854775807L, i3, z, c0021a, bVarArr);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsManifest.java */
    public static class C0021a {
        public final UUID a;
        public final byte[] b;
        public final m[] c;

        public C0021a(UUID uuid, byte[] bArr, m[] mVarArr) {
            this.a = uuid;
            this.b = bArr;
            this.c = mVarArr;
        }
    }

    @Override // f4.d
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final a copy(List<StreamKey> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i);
            b bVar2 = this.f[streamKey.b];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.b((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.j[streamKey.c]);
            i++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.b((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new a(this.a, this.b, this.g, this.h, this.c, this.d, this.e, (b[]) arrayList2.toArray(new b[0]));
    }

    public a(int i, int i2, long j, long j2, int i3, boolean z, @Nullable C0021a c0021a, b[] bVarArr) {
        this.a = i;
        this.b = i2;
        this.g = j;
        this.h = j2;
        this.c = i3;
        this.d = z;
        this.e = c0021a;
        this.f = bVarArr;
    }
}
