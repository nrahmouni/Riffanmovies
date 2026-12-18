package he;

import android.media.MediaCodec;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.decoder.CryptoInfo;

/* JADX INFO: compiled from: SynchronousMediaCodecBufferEnqueuer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@RequiresApi(23)
public class o implements h {
    private final MediaCodec codec;

    @Override // he.h
    public void flush() {
    }

    @Override // he.h
    public void maybeThrowException() {
    }

    @Override // he.h
    public void shutdown() {
    }

    @Override // he.h
    public void start() {
    }

    @Override // he.h
    public void waitUntilQueueingComplete() {
    }

    @Override // he.h
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.codec.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // he.h
    public void queueSecureInputBuffer(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        this.codec.queueSecureInputBuffer(i, i2, cryptoInfo.getFrameworkCryptoInfo(), j, i3);
    }

    @Override // he.h
    public void setParameters(Bundle bundle) {
        this.codec.setParameters(bundle);
    }

    public o(MediaCodec mediaCodec) {
        this.codec = mediaCodec;
    }
}
