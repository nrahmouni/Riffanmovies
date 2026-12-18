package k4;

import android.net.Uri;
import androidx.annotation.Nullable;
import c5.p;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.Loader;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Chunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class d implements Loader.e {
    public final c5.h a;
    public final int b;
    public final Format c;
    public final int d;

    @Nullable
    public final Object e;
    public final long f;
    public final long g;
    public final p h;

    public final long a() {
        return this.h.c();
    }

    public final long b() {
        return this.g - this.f;
    }

    public final Map<String, List<String>> c() {
        return this.h.e();
    }

    public final Uri d() {
        return this.h.d();
    }

    public d(c5.f fVar, c5.h hVar, int i, Format format, int i2, @Nullable Object obj, long j, long j2) {
        this.h = new p(fVar);
        this.a = (c5.h) e5.a.e(hVar);
        this.b = i;
        this.c = format;
        this.d = i2;
        this.e = obj;
        this.f = j;
        this.g = j2;
    }
}
