package com.bytedance.sdk.openadsdk.core.EV;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DmF extends Bc {

    @NonNull
    private final MediaEvents Cc;
    private boolean vCE;

    public void IlO(boolean z, float f) {
        if (z) {
            ((Bc) this).tV = VastProperties.createVastPropertiesForSkippableMedia(f, true, Position.STANDALONE);
        } else {
            ((Bc) this).tV = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        IlO(2);
    }

    public DmF(@NonNull AdSession adSession, @NonNull AdEvents adEvents, @NonNull View view, @NonNull MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.Cc = mediaEvents;
    }

    public void MY(int i) {
        float f;
        if (!IlO()) {
        }
        switch (i) {
            case 0:
                this.Cc.pause();
                break;
            case 1:
                this.Cc.resume();
                break;
            case 2:
            case 14:
                this.Cc.skipped();
                break;
            case 4:
                this.Cc.bufferStart();
                break;
            case 5:
                this.Cc.bufferFinish();
                break;
            case 6:
                this.Cc.firstQuartile();
                break;
            case 7:
                this.Cc.midpoint();
                break;
            case 8:
                this.Cc.thirdQuartile();
                break;
            case 9:
                this.Cc.complete();
                break;
            case 10:
                this.Cc.playerStateChange(PlayerState.FULLSCREEN);
                break;
            case 11:
                this.Cc.playerStateChange(PlayerState.NORMAL);
                break;
            case 12:
                MediaEvents mediaEvents = this.Cc;
                if (this.vCE) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                mediaEvents.volumeChange(f);
                break;
            case 13:
                this.Cc.adUserInteraction(InteractionType.CLICK);
                break;
        }
    }

    public void IlO(float f, boolean z) {
        if (IlO()) {
            this.Cc.start(f, z ? 0.0f : 1.0f);
        }
    }

    public void IlO(boolean z) {
        this.vCE = z;
        MY(12);
    }
}
