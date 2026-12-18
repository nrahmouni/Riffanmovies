package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.AudioStatus;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class M1 extends PublisherCallbacks {
    private WeakReference<InMobiBanner> a;

    public final WeakReference<InMobiBanner> a() {
        return this.a;
    }

    public byte getType() {
        return (byte) 1;
    }

    public M1(InMobiBanner inMobiBanner) {
        wh.p.g(inMobiBanner, "banner");
        this.a = new WeakReference<>(inMobiBanner);
    }

    public final void a(WeakReference<InMobiBanner> weakReference) {
        wh.p.g(weakReference, "<set-?>");
        this.a = weakReference;
    }

    public void onAdClicked(Map<Object, ? extends Object> map) {
        F1 mPubListener$media_release;
        wh.p.g(map, "params");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.a(inMobiBanner, map);
    }

    public void onAdDismissed() {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null) {
            return;
        }
        F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
        if (mPubListener$media_release != null) {
            wh.p.g(inMobiBanner, "ad");
            ((G1) mPubListener$media_release).a.onAdDismissed(inMobiBanner);
        }
        inMobiBanner.scheduleRefresh$media_release();
    }

    public void onAdDisplayed(AdMetaInfo adMetaInfo) {
        F1 mPubListener$media_release;
        wh.p.g(adMetaInfo, "info");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        wh.p.g(inMobiBanner, "ad");
        ((G1) mPubListener$media_release).a.onAdDisplayed(inMobiBanner);
    }

    public void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        F1 mPubListener$media_release;
        wh.p.g(inMobiAdRequestStatus, "status");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        wh.p.g(inMobiBanner, "ad");
        wh.p.g(inMobiAdRequestStatus, "status");
        ((G1) mPubListener$media_release).a.onAdFetchFailed(inMobiBanner, inMobiAdRequestStatus);
    }

    public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
        F1 mPubListener$media_release;
        wh.p.g(adMetaInfo, "info");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.a(inMobiBanner, adMetaInfo);
    }

    public void onAdImpression(rc rcVar) {
        InMobiBanner inMobiBanner = this.a.get();
        F1 mPubListener$media_release = inMobiBanner != null ? inMobiBanner.getMPubListener$media_release() : null;
        if (mPubListener$media_release == null) {
            if (rcVar != null) {
                rcVar.c();
            }
        } else {
            mPubListener$media_release.a(inMobiBanner);
            if (rcVar != null) {
                rcVar.d();
            }
        }
    }

    public void onAdLoadFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(inMobiAdRequestStatus, "status");
        wh.p.f(M1.class.getSimpleName(), "getSimpleName(...)");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null) {
            return;
        }
        F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
        if (mPubListener$media_release != null) {
            mPubListener$media_release.a(inMobiBanner, inMobiAdRequestStatus);
        }
        inMobiBanner.scheduleRefresh$media_release();
    }

    public void onAdLoadSucceeded(AdMetaInfo adMetaInfo) {
        P1 mAdManager$media_release;
        wh.p.g(adMetaInfo, "info");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mAdManager$media_release = inMobiBanner.getMAdManager$media_release()) == null) {
            return;
        }
        if (!mAdManager$media_release.B() && mAdManager$media_release.x()) {
            inMobiBanner.swapAdUnitsAndDisplayAd$media_release();
            F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
            if (mPubListener$media_release != null) {
                mPubListener$media_release.b(inMobiBanner, adMetaInfo);
            }
            inMobiBanner.scheduleRefresh$media_release();
            return;
        }
        if (mAdManager$media_release.B()) {
            Q0 q0J = mAdManager$media_release.j();
            if (q0J != null) {
                q0J.b((short) 2173);
                return;
            }
            return;
        }
        Q0 q0J2 = mAdManager$media_release.j();
        if (q0J2 != null) {
            q0J2.b((short) 2174);
        }
    }

    public void onAudioStatusChanged(B1 b1) {
        AudioStatus audioStatus;
        wh.p.g(b1, "audioStatusInternal");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null) {
            return;
        }
        inMobiBanner.setAudioStatusInternal$media_release(b1);
        AudioListener mAudioListener$media_release = inMobiBanner.getMAudioListener$media_release();
        if (mAudioListener$media_release != null) {
            B1.b.getClass();
            wh.p.g(b1, "item");
            int iOrdinal = b1.ordinal();
            if (iOrdinal != 1) {
                audioStatus = iOrdinal != 2 ? AudioStatus.COMPLETED : AudioStatus.PAUSED;
            } else {
                audioStatus = AudioStatus.PLAYING;
            }
            mAudioListener$media_release.onAudioStatusChanged(inMobiBanner, audioStatus);
        }
    }

    public void onImraidLog(String str) {
        F1 mPubListener$media_release;
        wh.p.g(str, "log");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        mPubListener$media_release.a(inMobiBanner, str);
    }

    public void onRequestPayloadCreated(byte[] bArr) {
        F1 mPubListener$media_release;
        wh.p.g(bArr, "request");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        ((G1) mPubListener$media_release).a.onRequestPayloadCreated(bArr);
    }

    public void onRequestPayloadCreationFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        F1 mPubListener$media_release;
        wh.p.g(inMobiAdRequestStatus, "reason");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        wh.p.g(inMobiAdRequestStatus, "status");
        ((G1) mPubListener$media_release).a.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
    }

    public void onRewardsUnlocked(Map<Object, ? extends Object> map) {
        F1 mPubListener$media_release;
        wh.p.g(map, "rewards");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        wh.p.g(inMobiBanner, "ad");
        wh.p.g(map, "rewards");
        ((G1) mPubListener$media_release).a.onRewardsUnlocked(inMobiBanner, map);
    }

    public void onUserLeftApplication() {
        F1 mPubListener$media_release;
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner == null || (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) == null) {
            return;
        }
        wh.p.g(inMobiBanner, "ad");
        ((G1) mPubListener$media_release).a.onUserLeftApplication(inMobiBanner);
    }
}
