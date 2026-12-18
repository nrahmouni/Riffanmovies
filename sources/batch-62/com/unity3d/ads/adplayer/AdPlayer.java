package com.unity3d.ads.adplayer;

import androidx.annotation.CallSuper;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.OfferwallShowEvent;
import com.unity3d.ads.core.data.model.ScarEvent;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.banners.bridge.BannerBridge;
import hi.i0;
import hi.j0;
import ih.s;
import java.util.Map;
import ki.g;
import ki.m;
import kotlin.NotImplementedError;
import mh.c;
import wh.p;

/* JADX INFO: compiled from: AdPlayer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface AdPlayer {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;
    public static final int SCAR_EVENT_QUEUE_SIZE = 10;

    /* JADX INFO: compiled from: AdPlayer.kt */
    public static final class Companion {
        public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;
        public static final int SCAR_EVENT_QUEUE_SIZE = 10;
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final g<String> broadcastEventChannel = m.b(0, 0, null, 7, null);

        private Companion() {
        }

        public final g<String> getBroadcastEventChannel() {
            return broadcastEventChannel;
        }
    }

    /* JADX INFO: compiled from: AdPlayer.kt */
    public static final class DefaultImpls {
        public static void show(AdPlayer adPlayer, ShowOptions showOptions) {
            p.g(showOptions, "showOptions");
            throw new NotImplementedError(null, 1, null);
        }

        @CallSuper
        public static Object destroy(AdPlayer adPlayer, c<? super s> cVar) {
            j0.d(adPlayer.getScope(), null, 1, null);
            return s.a;
        }
    }

    @CallSuper
    Object destroy(c<? super s> cVar);

    void dispatchShowCompleted();

    ki.b<LoadEvent> getOnLoadEvent();

    ki.b<OfferwallShowEvent> getOnOfferwallEvent();

    ki.b<ScarEvent> getOnScarEvent();

    ki.b<ShowEvent> getOnShowEvent();

    i0 getScope();

    WebViewContainer getWebViewContainer();

    Object onAllowedPiiChange(byte[] bArr, c<? super s> cVar);

    Object onBroadcastEvent(String str, c<? super s> cVar);

    Object requestShow(Map<String, ? extends Object> map, c<? super s> cVar);

    Object sendActivityDestroyed(c<? super s> cVar);

    Object sendFocusChange(boolean z, c<? super s> cVar);

    Object sendGmaEvent(GMAEvent gMAEvent, c<? super s> cVar);

    Object sendMuteChange(boolean z, c<? super s> cVar);

    Object sendOfferwallEvent(OfferwallEvent offerwallEvent, c<? super s> cVar);

    Object sendPrivacyFsmChange(byte[] bArr, c<? super s> cVar);

    Object sendScarBannerEvent(BannerBridge.BannerEvent bannerEvent, c<? super s> cVar);

    Object sendUserConsentChange(byte[] bArr, c<? super s> cVar);

    Object sendVisibilityChange(boolean z, c<? super s> cVar);

    Object sendVolumeChange(double d, c<? super s> cVar);

    void show(ShowOptions showOptions);
}
