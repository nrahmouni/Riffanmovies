package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.core.misc.EventSubject;
import wb.g;
import yb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ScarInterstitialAdHandler extends ScarAdHandlerBase implements g {
    public void onAdClosed() {
        if (!((ScarAdHandlerBase) this)._eventSubject.eventQueueIsEmpty()) {
            onAdSkipped();
        }
        super.onAdClosed();
    }

    public void onAdFailedToShow(int i, String str) {
        ((ScarAdHandlerBase) this)._gmaEventSender.send(GMAEvent.INTERSTITIAL_SHOW_ERROR, new Object[]{((ScarAdHandlerBase) this)._scarAdMetadata.c(), ((ScarAdHandlerBase) this)._scarAdMetadata.d(), str, Integer.valueOf(i)});
    }

    public void onAdImpression() {
        ((ScarAdHandlerBase) this)._gmaEventSender.send(GMAEvent.INTERSTITIAL_IMPRESSION_RECORDED, new Object[0]);
    }

    public void onAdLeftApplication() {
        ((ScarAdHandlerBase) this)._gmaEventSender.send(GMAEvent.AD_LEFT_APPLICATION, new Object[0]);
    }

    public void onAdSkipped() {
        ((ScarAdHandlerBase) this)._gmaEventSender.send(GMAEvent.AD_SKIPPED, new Object[0]);
    }

    public ScarInterstitialAdHandler(c cVar, EventSubject<GMAEvent> eventSubject, GMAEventSender gMAEventSender) {
        super(cVar, eventSubject, gMAEventSender);
    }
}
