package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import c5.f;
import c5.h;
import c5.q;
import e5.h0;
import e5.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DefaultDataSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a implements f {
    public final Context a;
    public final List<q> b = new ArrayList();
    public final f c;

    @Nullable
    public f d;

    @Nullable
    public f e;

    @Nullable
    public f f;

    @Nullable
    public f g;

    @Nullable
    public f h;

    @Nullable
    public f i;

    @Nullable
    public f j;

    @Nullable
    public f k;

    public final void c(f fVar) {
        for (int i = 0; i < this.b.size(); i++) {
            fVar.a(this.b.get(i));
        }
    }

    public void a(q qVar) {
        this.c.a(qVar);
        this.b.add(qVar);
        k(this.d, qVar);
        k(this.e, qVar);
        k(this.f, qVar);
        k(this.g, qVar);
        k(this.h, qVar);
        k(this.i, qVar);
        k(this.j, qVar);
    }

    public long b(h hVar) throws IOException {
        e5.a.f(this.k == null);
        String scheme = hVar.a.getScheme();
        if (h0.b0(hVar.a)) {
            String path = hVar.a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.k = g();
            } else {
                this.k = d();
            }
        } else if ("asset".equals(scheme)) {
            this.k = d();
        } else if ("content".equals(scheme)) {
            this.k = e();
        } else if ("rtmp".equals(scheme)) {
            this.k = i();
        } else if ("udp".equals(scheme)) {
            this.k = j();
        } else if ("data".equals(scheme)) {
            this.k = f();
        } else if ("rawresource".equals(scheme)) {
            this.k = h();
        } else {
            this.k = this.c;
        }
        return this.k.b(hVar);
    }

    public void close() throws IOException {
        f fVar = this.k;
        if (fVar != null) {
            try {
                fVar.close();
            } finally {
                this.k = null;
            }
        }
    }

    public final f d() {
        if (this.e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.a);
            this.e = assetDataSource;
            c(assetDataSource);
        }
        return this.e;
    }

    public final f e() {
        if (this.f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.a);
            this.f = contentDataSource;
            c(contentDataSource);
        }
        return this.f;
    }

    public final f f() {
        if (this.i == null) {
            c5.e eVar = new c5.e();
            this.i = eVar;
            c(eVar);
        }
        return this.i;
    }

    public final f g() {
        if (this.d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.d = fileDataSource;
            c(fileDataSource);
        }
        return this.d;
    }

    public Map<String, List<String>> getResponseHeaders() {
        f fVar = this.k;
        return fVar == null ? Collections.emptyMap() : fVar.getResponseHeaders();
    }

    @Nullable
    public Uri getUri() {
        f fVar = this.k;
        if (fVar == null) {
            return null;
        }
        return fVar.getUri();
    }

    public final f h() {
        if (this.j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.a);
            this.j = rawResourceDataSource;
            c(rawResourceDataSource);
        }
        return this.j;
    }

    public final f i() {
        if (this.g == null) {
            try {
                f fVar = (f) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.g = fVar;
                c(fVar);
            } catch (ClassNotFoundException unused) {
                k.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.g == null) {
                this.g = this.c;
            }
        }
        return this.g;
    }

    public final f j() {
        if (this.h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.h = udpDataSource;
            c(udpDataSource);
        }
        return this.h;
    }

    public final void k(@Nullable f fVar, q qVar) {
        if (fVar != null) {
            fVar.a(qVar);
        }
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        return ((f) e5.a.e(this.k)).read(bArr, i, i2);
    }

    public a(Context context, f fVar) {
        this.a = context.getApplicationContext();
        this.c = (f) e5.a.e(fVar);
    }
}
