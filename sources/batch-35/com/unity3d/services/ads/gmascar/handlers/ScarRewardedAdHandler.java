package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.core.misc.EventSubject;
import wb.h;
import yb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ScarRewardedAdHandler extends ScarAdHandlerBase implements h {
    private boolean _hasEarnedReward;

    public void onUserEarnedReward() {
        this._hasEarnedReward = true;
        ((ScarAdHandlerBase) this)._gmaEventSender.send(GMAEvent.AD_EARNED_REWARD, new Object[0]);
    }

    public void onAdClosed() {
        if (!this._hasEarnedReward) {
            onAdSkipped();
        }
        super.onAdClosed();
    }

    public void onAdFailedToShow(int i, String str) {
        ((ScarAdHandlerBase) this)._gmaEventSender.send(GMAEvent.REWARDED_SHOW_ERROR, ((ScarAdHandlerBase) this)._scarAdMetadata.c(), ((ScarAdHandlerBase) this)._scarAdMetadata.d(), str, Integer.valueOf(i));
    }

    public void onAdImpression() {
        ((ScarAdHandlerBase) this)._gmaEventSender.send(GMAEvent.REWARDED_IMPRESSION_RECORDED, new Object[0]);
    }

    public void onAdSkipped() {
        ((ScarAdHandlerBase) this)._gmaEventSender.send(GMAEvent.AD_SKIPPED, new Object[0]);
    }

    public ScarRewardedAdHandler(c cVar, EventSubject<GMAEvent> eventSubject, GMAEventSender gMAEventSender) {
        super(cVar, eventSubject, gMAEventSender);
        this._hasEarnedReward = false;
    }
}
