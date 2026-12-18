package c5;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: StatsDataSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p implements f {
    public final f a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f20c = Uri.EMPTY;
    public Map<String, List<String>> d = Collections.emptyMap();

    @Override // c5.f
    public void a(q qVar) {
        this.a.a(qVar);
    }

    @Override // c5.f
    public long b(h hVar) throws IOException {
        this.f20c = hVar.a;
        this.d = Collections.emptyMap();
        long jB = this.a.b(hVar);
        this.f20c = (Uri) e5.a.e(getUri());
        this.d = getResponseHeaders();
        return jB;
    }

    public long c() {
        return this.b;
    }

    @Override // c5.f
    public void close() throws IOException {
        this.a.close();
    }

    public Uri d() {
        return this.f20c;
    }

    public Map<String, List<String>> e() {
        return this.d;
    }

    public void f() {
        this.b = 0L;
    }

    @Override // c5.f
    public Map<String, List<String>> getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // c5.f
    @Nullable
    public Uri getUri() {
        return this.a.getUri();
    }

    @Override // c5.f
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a.read(bArr, i, i2);
        if (i3 != -1) {
            this.b += (long) i3;
        }
        return i3;
    }

    public p(f fVar) {
        this.a = (f) e5.a.e(fVar);
    }
}
