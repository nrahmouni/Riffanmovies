package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.AudioStatus;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.listeners.AudioAdEventListener;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class y1 extends PublisherCallbacks {
    private WeakReference<InMobiAudio> a;

    public final WeakReference<InMobiAudio> a() {
        return this.a;
    }

    public y1(InMobiAudio inMobiAudio) {
        wh.p.g(inMobiAudio, "audio");
        this.a = new WeakReference<>(inMobiAudio);
    }

    public final void a(WeakReference<InMobiAudio> weakReference) {
        wh.p.g(weakReference, "<set-?>");
        this.a = weakReference;
    }

    public void onAdClicked(Map<Object, ? extends Object> map) {
        AudioAdEventListener mPubListener$media_release;
        wh.p.g(map, "params");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onAdClicked(inMobiAudio, map);
    }

    public void onAdDismissed() {
        AudioAdEventListener mPubListener$media_release;
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onAdDismissed(inMobiAudio);
    }

    public void onAdDisplayFailed() {
        AudioAdEventListener mPubListener$media_release;
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onAdDisplayFailed(inMobiAudio);
    }

    public void onAdDisplayed(AdMetaInfo adMetaInfo) {
        AudioAdEventListener mPubListener$media_release;
        wh.p.g(adMetaInfo, "info");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onAdDisplayed(inMobiAudio);
    }

    public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
        AudioAdEventListener mPubListener$media_release;
        wh.p.g(adMetaInfo, "info");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onAdFetchSuccessful(inMobiAudio, adMetaInfo);
    }

    public void onAdImpression(rc rcVar) {
        InMobiAudio inMobiAudio = this.a.get();
        AudioAdEventListener mPubListener$media_release = inMobiAudio != null ? inMobiAudio.getMPubListener$media_release() : null;
        if (mPubListener$media_release == null) {
            if (rcVar != null) {
                rcVar.c();
            }
        } else {
            mPubListener$media_release.onAdImpression(inMobiAudio);
            if (rcVar != null) {
                rcVar.d();
            }
        }
    }

    public void onAdLoadFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        AudioAdEventListener mPubListener$media_release;
        wh.p.g(inMobiAdRequestStatus, "status");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onAdLoadFailed(inMobiAudio, inMobiAdRequestStatus);
    }

    public void onAdLoadSucceeded(AdMetaInfo adMetaInfo) {
        AudioAdEventListener mPubListener$media_release;
        wh.p.g(adMetaInfo, "info");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onAdLoadSucceeded(inMobiAudio, adMetaInfo);
    }

    public void onAudioStatusChanged(B1 b1) {
        AudioAdEventListener mPubListener$media_release;
        AudioStatus audioStatus;
        wh.p.g(b1, "audioStatusInternal");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        B1.b.getClass();
        wh.p.g(b1, "item");
        int iOrdinal = b1.ordinal();
        if (iOrdinal != 1) {
            audioStatus = iOrdinal != 2 ? AudioStatus.COMPLETED : AudioStatus.PAUSED;
        } else {
            audioStatus = AudioStatus.PLAYING;
        }
        mPubListener$media_release.onAudioStatusChanged(inMobiAudio, audioStatus);
    }

    public void onRequestPayloadCreated(byte[] bArr) {
        AudioAdEventListener mPubListener$media_release;
        wh.p.g(bArr, "request");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onRequestPayloadCreated(bArr);
    }

    public void onRequestPayloadCreationFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        AudioAdEventListener mPubListener$media_release;
        wh.p.g(inMobiAdRequestStatus, "reason");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
    }

    public void onRewardsUnlocked(Map<Object, ? extends Object> map) {
        AudioAdEventListener mPubListener$media_release;
        wh.p.g(map, "rewards");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onRewardsUnlocked(inMobiAudio, map);
    }

    public void onUserLeftApplication() {
        AudioAdEventListener mPubListener$media_release;
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.onUserLeftApplication(inMobiAudio);
    }
}
