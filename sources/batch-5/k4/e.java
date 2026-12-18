package k4;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e5.r;
import java.io.IOException;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: ChunkExtractorWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e implements o3.i {
    public final o3.g a;
    public final int b;
    public final Format c;
    public final SparseArray<a> d = new SparseArray<>();
    public boolean e;
    public b f;
    public long g;
    public s h;
    public Format[] i;

    /* JADX INFO: compiled from: ChunkExtractorWrapper.java */
    public static final class a implements u {
        public final int a;
        public final int b;
        public final Format c;
        public final o3.f d = new o3.f();
        public Format e;
        public u f;
        public long g;

        public void a(Format format) {
            Format format2 = this.c;
            if (format2 != null) {
                format = format.i(format2);
            }
            this.e = format;
            this.f.a(format);
        }

        public int b(o3.h hVar, int i, boolean z) throws InterruptedException, IOException {
            return this.f.b(hVar, i, z);
        }

        public void c(long j, int i, int i2, int i3, u.a aVar) {
            long j2 = this.g;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f = this.d;
            }
            this.f.c(j, i, i2, i3, aVar);
        }

        public void d(r rVar, int i) {
            this.f.d(rVar, i);
        }

        public void e(b bVar, long j) {
            if (bVar == null) {
                this.f = this.d;
                return;
            }
            this.g = j;
            u uVarTrack = bVar.track(this.a, this.b);
            this.f = uVarTrack;
            Format format = this.e;
            if (format != null) {
                uVarTrack.a(format);
            }
        }

        public a(int i, int i2, Format format) {
            this.a = i;
            this.b = i2;
            this.c = format;
        }
    }

    /* JADX INFO: compiled from: ChunkExtractorWrapper.java */
    public interface b {
        u track(int i, int i2);
    }

    public Format[] a() {
        return this.i;
    }

    public s b() {
        return this.h;
    }

    public void c(s sVar) {
        this.h = sVar;
    }

    public void d(@Nullable b bVar, long j, long j2) {
        this.f = bVar;
        this.g = j2;
        if (!this.e) {
            this.a.c(this);
            if (j != -9223372036854775807L) {
                this.a.seek(0L, j);
            }
            this.e = true;
            return;
        }
        o3.g gVar = this.a;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        gVar.seek(0L, j);
        for (int i = 0; i < this.d.size(); i++) {
            this.d.valueAt(i).e(bVar, j2);
        }
    }

    public void endTracks() {
        Format[] formatArr = new Format[this.d.size()];
        for (int i = 0; i < this.d.size(); i++) {
            formatArr[i] = this.d.valueAt(i).e;
        }
        this.i = formatArr;
    }

    public u track(int i, int i2) {
        a aVar = this.d.get(i);
        if (aVar == null) {
            e5.a.f(this.i == null);
            aVar = new a(i, i2, i2 == this.b ? this.c : null);
            aVar.e(this.f, this.g);
            this.d.put(i, aVar);
        }
        return aVar;
    }

    public e(o3.g gVar, int i, Format format) {
        this.a = gVar;
        this.b = i;
        this.c = format;
    }
}
