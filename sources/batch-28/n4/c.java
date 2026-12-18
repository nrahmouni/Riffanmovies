package n4;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import e5.d0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import x3.g0;

/* JADX INFO: compiled from: DefaultHlsExtractorFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c implements f {
    public final int b;
    public final boolean c;

    public c() {
        this(0, true);
    }

    public c(int i, boolean z) {
        this.b = i;
        this.c = z;
    }

    public static f.a b(o3.g gVar) {
        return new f.a(gVar, (gVar instanceof x3.h) || (gVar instanceof x3.b) || (gVar instanceof x3.e) || (gVar instanceof t3.e), h(gVar));
    }

    @Nullable
    public static f.a c(o3.g gVar, Format format, d0 d0Var) {
        if (gVar instanceof p) {
            return b(new p(format.A, d0Var));
        }
        if (gVar instanceof x3.h) {
            return b(new x3.h());
        }
        if (gVar instanceof x3.b) {
            return b(new x3.b());
        }
        if (gVar instanceof x3.e) {
            return b(new x3.e());
        }
        if (gVar instanceof t3.e) {
            return b(new t3.e());
        }
        return null;
    }

    public static u3.f e(d0 d0Var, Format format, @Nullable List<Format> list) {
        int i = g(format) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new u3.f(i, d0Var, null, list);
    }

    public static g0 f(int i, boolean z, Format format, @Nullable List<Format> list, d0 d0Var) {
        int i2 = i | 16;
        if (list != null) {
            i2 |= 32;
        } else {
            list = z ? Collections.singletonList(Format.w(null, "application/cea-608", 0, null)) : Collections.emptyList();
        }
        String str = format.f;
        if (!TextUtils.isEmpty(str)) {
            if (!"audio/mp4a-latm".equals(e5.n.b(str))) {
                i2 |= 2;
            }
            if (!"video/avc".equals(e5.n.k(str))) {
                i2 |= 4;
            }
        }
        return new g0(2, d0Var, new x3.j(i2, list));
    }

    public static boolean g(Format format) {
        Metadata metadata = format.g;
        if (metadata == null) {
            return false;
        }
        for (int i = 0; i < metadata.d(); i++) {
            Metadata.Entry entryC = metadata.c(i);
            if (entryC instanceof HlsTrackMetadataEntry) {
                return !((HlsTrackMetadataEntry) entryC).c.isEmpty();
            }
        }
        return false;
    }

    public static boolean h(o3.g gVar) {
        return (gVar instanceof g0) || (gVar instanceof u3.f);
    }

    @Override // n4.f
    public f.a a(@Nullable o3.g gVar, Uri uri, Format format, @Nullable List<Format> list, d0 d0Var, Map<String, List<String>> map, o3.h hVar) throws InterruptedException, IOException {
        if (gVar != null) {
            if (h(gVar)) {
                return b(gVar);
            }
            if (c(gVar, format, d0Var) == null) {
                throw new IllegalArgumentException("Unexpected previousExtractor type: " + gVar.getClass().getSimpleName());
            }
        }
        o3.g gVarD = d(uri, format, list, d0Var);
        hVar.resetPeekPosition();
        if (i(gVarD, hVar)) {
            return b(gVarD);
        }
        if (!(gVarD instanceof p)) {
            p pVar = new p(format.A, d0Var);
            if (i(pVar, hVar)) {
                return b(pVar);
            }
        }
        if (!(gVarD instanceof x3.h)) {
            x3.h hVar2 = new x3.h();
            if (i(hVar2, hVar)) {
                return b(hVar2);
            }
        }
        if (!(gVarD instanceof x3.b)) {
            x3.b bVar = new x3.b();
            if (i(bVar, hVar)) {
                return b(bVar);
            }
        }
        if (!(gVarD instanceof x3.e)) {
            x3.e eVar = new x3.e();
            if (i(eVar, hVar)) {
                return b(eVar);
            }
        }
        if (!(gVarD instanceof t3.e)) {
            t3.e eVar2 = new t3.e(0, 0L);
            if (i(eVar2, hVar)) {
                return b(eVar2);
            }
        }
        if (!(gVarD instanceof u3.f)) {
            u3.f fVarE = e(d0Var, format, list);
            if (i(fVarE, hVar)) {
                return b(fVarE);
            }
        }
        if (!(gVarD instanceof g0)) {
            g0 g0VarF = f(this.b, this.c, format, list, d0Var);
            if (i(g0VarF, hVar)) {
                return b(g0VarF);
            }
        }
        return b(gVarD);
    }

    public static boolean i(o3.g gVar, o3.h hVar) throws InterruptedException, IOException {
        try {
            return gVar.a(hVar);
        } catch (EOFException unused) {
            return false;
        } finally {
            hVar.resetPeekPosition();
        }
    }

    public final o3.g d(Uri uri, Format format, @Nullable List<Format> list, d0 d0Var) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        if (!"text/vtt".equals(format.i) && !lastPathSegment.endsWith(".webvtt") && !lastPathSegment.endsWith(".vtt")) {
            if (lastPathSegment.endsWith(".aac")) {
                return new x3.h();
            }
            if (!lastPathSegment.endsWith(".ac3") && !lastPathSegment.endsWith(".ec3")) {
                if (lastPathSegment.endsWith(".ac4")) {
                    return new x3.e();
                }
                if (lastPathSegment.endsWith(".mp3")) {
                    return new t3.e(0, 0L);
                }
                if (!lastPathSegment.endsWith(".mp4") && !lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) && !lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) && !lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                    return f(this.b, this.c, format, list, d0Var);
                }
                return e(d0Var, format, list);
            }
            return new x3.b();
        }
        return new p(format.A, d0Var);
    }
}
