package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import c5.q;

/* JADX INFO: compiled from: DefaultHttpDataSourceFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c extends HttpDataSource.a {
    public final String b;

    @Nullable
    public final q c;
    public final int d;
    public final int e;
    public final boolean f;

    public c(String str, @Nullable q qVar) {
        this(str, qVar, 8000, 8000, false);
    }

    public c(String str, @Nullable q qVar, int i, int i2, boolean z) {
        this.b = e5.a.d(str);
        this.c = qVar;
        this.d = i;
        this.e = i2;
        this.f = z;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public b b(HttpDataSource.b bVar) {
        b bVar2 = new b(this.b, this.d, this.e, this.f, bVar);
        q qVar = this.c;
        if (qVar != null) {
            bVar2.a(qVar);
        }
        return bVar2;
    }
}
