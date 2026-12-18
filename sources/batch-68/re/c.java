package re;

import io.bidmachine.media3.common.util.NetworkTypeObserver;
import io.bidmachine.media3.exoplayer.upstream.DefaultBandwidthMeter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class c implements NetworkTypeObserver.Listener {
    public final /* synthetic */ DefaultBandwidthMeter a;

    public /* synthetic */ c(DefaultBandwidthMeter defaultBandwidthMeter) {
        this.a = defaultBandwidthMeter;
    }

    public final void onNetworkTypeChanged(int i) {
        DefaultBandwidthMeter.a(this.a, i);
    }
}
