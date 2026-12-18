package c5;

import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: BandwidthMeter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface c {

    /* JADX INFO: compiled from: BandwidthMeter.java */
    public interface a {
        void onBandwidthSample(int i, long j, long j2);
    }

    void c(a aVar);

    void f(Handler handler, a aVar);

    long getBitrateEstimate();

    @Nullable
    q getTransferListener();
}
