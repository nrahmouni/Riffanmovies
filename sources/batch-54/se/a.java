package se;

import io.bidmachine.media3.common.util.NetworkTypeObserver;
import io.bidmachine.media3.exoplayer.upstream.experimental.ExperimentalBandwidthMeter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements NetworkTypeObserver.Listener {
    public final /* synthetic */ ExperimentalBandwidthMeter a;

    public /* synthetic */ a(ExperimentalBandwidthMeter experimentalBandwidthMeter) {
        this.a = experimentalBandwidthMeter;
    }

    public final void onNetworkTypeChanged(int i) {
        ExperimentalBandwidthMeter.a(this.a, i);
    }
}
