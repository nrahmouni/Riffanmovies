package com.vungle.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.vungle.ads.internal.ui.VungleWebClient;
import wh.p;

/* JADX INFO: compiled from: RingerModeReceiver.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class RingerModeReceiver extends BroadcastReceiver {
    private VungleWebClient webClient;

    public final VungleWebClient getWebClient() {
        return this.webClient;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        VungleWebClient vungleWebClient;
        try {
            if (p.b(intent != null ? intent.getAction() : null, "android.media.RINGER_MODE_CHANGED")) {
                int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", -1);
                Logger.Companion.d("RingerModeReceiver", "receive ringermode: " + intExtra);
                if (intExtra == 0) {
                    VungleWebClient vungleWebClient2 = this.webClient;
                    if (vungleWebClient2 != null) {
                        vungleWebClient2.notifySilentModeChange(true);
                        return;
                    }
                    return;
                }
                if (intExtra != 1) {
                    if (intExtra == 2 && (vungleWebClient = this.webClient) != null) {
                        vungleWebClient.notifySilentModeChange(false);
                        return;
                    }
                    return;
                }
                VungleWebClient vungleWebClient3 = this.webClient;
                if (vungleWebClient3 != null) {
                    vungleWebClient3.notifySilentModeChange(true);
                }
            }
        } catch (Exception e3) {
            String localizedMessage = e3.getLocalizedMessage();
            if (localizedMessage != null) {
                Logger.Companion.e("RingerModeReceiver", localizedMessage);
            }
        }
    }

    public final void setWebClient(VungleWebClient vungleWebClient) {
        this.webClient = vungleWebClient;
    }
}
