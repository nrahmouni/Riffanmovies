package k4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e5.h0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: DataChunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class j extends d {
    public byte[] i;
    public volatile boolean j;

    public final void cancelLoad() {
        this.j = true;
    }

    public abstract void e(byte[] bArr, int i) throws IOException;

    public byte[] f() {
        return this.i;
    }

    public final void g(int i) {
        byte[] bArr = this.i;
        if (bArr == null) {
            this.i = new byte[16384];
        } else if (bArr.length < i + 16384) {
            this.i = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    public final void load() throws InterruptedException, IOException {
        try {
            this.h.b(this.a);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.j) {
                g(i2);
                i = this.h.read(this.i, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.j) {
                e(this.i, i2);
            }
        } finally {
            h0.m(this.h);
        }
    }

    public j(c5.f fVar, c5.h hVar, int i, Format format, int i2, @Nullable Object obj, byte[] bArr) {
        super(fVar, hVar, i, format, i2, obj, -9223372036854775807L, -9223372036854775807L);
        this.i = bArr;
    }
}
