package o3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: DummyTrackOutput.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f implements u {
    public void a(Format format) {
    }

    public void c(long j4, int i, int i2, int i3, @Nullable u.a aVar) {
    }

    public int b(h hVar, int i, boolean z) throws InterruptedException, IOException {
        int iSkip = hVar.skip(i);
        if (iSkip == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return iSkip;
    }

    public void d(e5.r rVar, int i) {
        rVar.M(i);
    }
}
