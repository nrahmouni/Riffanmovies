package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import c5.f;
import c5.g;
import c5.h;
import c5.p;
import e5.h0;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ParsingLoadable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e<T> implements Loader.e {
    public final h a;
    public final int b;
    public final p c;
    public final a<? extends T> d;

    @Nullable
    public volatile T e;

    /* JADX INFO: compiled from: ParsingLoadable.java */
    public interface a<T> {
        T parse(Uri uri, InputStream inputStream) throws IOException;
    }

    public e(f fVar, Uri uri, int i, a<? extends T> aVar) {
        this(fVar, new h(uri, 1), i, aVar);
    }

    public final void cancelLoad() {
    }

    public e(f fVar, h hVar, int i, a<? extends T> aVar) {
        this.c = new p(fVar);
        this.a = hVar;
        this.b = i;
        this.d = aVar;
    }

    public long a() {
        return this.c.c();
    }

    public Map<String, List<String>> b() {
        return this.c.e();
    }

    @Nullable
    public final T c() {
        return this.e;
    }

    public Uri d() {
        return this.c.d();
    }

    public final void load() throws IOException {
        this.c.f();
        g gVar = new g(this.c, this.a);
        try {
            gVar.h();
            this.e = this.d.parse((Uri) e5.a.e(this.c.getUri()), gVar);
        } finally {
            h0.n(gVar);
        }
    }
}
