package o3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: Id3Peeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p {
    public final e5.r a = new e5.r(10);

    @Nullable
    public Metadata a(h hVar, @Nullable d4.b.a aVar) throws InterruptedException, IOException {
        Metadata metadataD = null;
        int i = 0;
        while (true) {
            try {
                hVar.peekFully(this.a.a, 0, 10);
                this.a.L(0);
                if (this.a.B() != 4801587) {
                    break;
                }
                this.a.M(3);
                int iX = this.a.x();
                int i2 = iX + 10;
                if (metadataD == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.a.a, 0, bArr, 0, 10);
                    hVar.peekFully(bArr, 10, iX);
                    metadataD = new d4.b(aVar).d(bArr, i2);
                } else {
                    hVar.advancePeekPosition(iX);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        hVar.resetPeekPosition();
        hVar.advancePeekPosition(i);
        return metadataD;
    }
}
