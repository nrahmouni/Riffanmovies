package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.inmobi.media.C7;
import com.inmobi.media.I6;
import com.inmobi.media.Kb;
import com.inmobi.media.Lb;
import com.inmobi.media.N3;
import com.inmobi.media.Y9;
import com.inmobi.media.c5;
import com.inmobi.media.f5;
import com.inmobi.media.g5;
import com.inmobi.media.h8;
import com.inmobi.media.rc;
import com.inmobi.media.u7;
import com.inmobi.media.v7;
import com.inmobi.media.v8;
import com.inmobi.media.w5;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class InMobiNative {
    public static final Companion Companion = new Companion(null);
    public static final String j = "InMobiNative";
    public final v8 a;
    public final NativeCallbacks b;
    public u7 c;
    public VideoEventListener d;
    public WeakReference e;
    public boolean f;
    public final Y9 g;
    public WeakReference h;
    public LockScreenListener i;

    public interface LockScreenListener {
        void onActionRequired(InMobiNative inMobiNative);
    }

    public static final class NativeCallbacks extends h8 {
        private boolean b;

        public byte getType() {
            return (byte) 0;
        }

        public final void resetHasGivenCallbackFlag() {
            this.b = false;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NativeCallbacks(InMobiNative inMobiNative) {
            super(inMobiNative);
            p.g(inMobiNative, "inMobiNative");
            this.b = true;
        }

        public void onAdClicked(Map<Object, ? extends Object> map) {
            p.g(map, "params");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    p.g(inMobiNative, "ad");
                    ((v7) mPubListener).a.onAdClicked(inMobiNative);
                }
            }
        }

        public void onAdDisplayed(AdMetaInfo adMetaInfo) {
            p.g(adMetaInfo, "info");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    p.g(inMobiNative, "ad");
                    ((v7) mPubListener).a.onAdFullScreenDisplayed(inMobiNative);
                }
            }
        }

        public void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            p.g(inMobiAdRequestStatus, "status");
            onAdLoadFailed(inMobiAdRequestStatus);
        }

        public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
            p.g(adMetaInfo, "info");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    mPubListener.a(inMobiNative, adMetaInfo);
                }
            }
        }

        public void onAdLoadFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            p.g(inMobiAdRequestStatus, "status");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                if (this.b) {
                    return;
                }
                this.b = true;
                u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    mPubListener.a(inMobiNative, inMobiAdRequestStatus);
                }
            }
        }

        public void onAdLoadSucceeded(AdMetaInfo adMetaInfo) {
            p.g(adMetaInfo, "info");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                if (this.b) {
                    return;
                }
                this.b = true;
                u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    mPubListener.b(inMobiNative, adMetaInfo);
                }
            }
        }

        public void onRequestPayloadCreated(byte[] bArr) {
            p.g(bArr, "request");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    ((v7) mPubListener).a.onRequestPayloadCreated(bArr);
                }
            }
        }

        public void onRequestPayloadCreationFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            p.g(inMobiAdRequestStatus, "reason");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    p.g(inMobiAdRequestStatus, "status");
                    ((v7) mPubListener).a.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
                }
            }
        }

        public void onAdDismissed() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    p.g(inMobiNative, "ad");
                    ((v7) mPubListener).a.onAdFullScreenDismissed(inMobiNative);
                }
            }
        }

        public void onAdImpressed() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    p.g(inMobiNative, "ad");
                    ((v7) mPubListener).a.onAdImpressed(inMobiNative);
                }
            }
        }

        public void onAdImpression(rc rcVar) {
            u7 mPubListener;
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative != null) {
                mPubListener = inMobiNative.getMPubListener();
            } else {
                mPubListener = null;
            }
            if (mPubListener == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                if (rcVar != null) {
                    rcVar.c();
                    return;
                }
                return;
            }
            mPubListener.a(inMobiNative);
            if (rcVar != null) {
                rcVar.d();
            }
        }

        public void onAdWillDisplay() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            LockScreenListener lockScreenListener = inMobiNative.i;
            if (lockScreenListener != null) {
                lockScreenListener.onActionRequired(inMobiNative);
            }
            u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                p.g(inMobiNative, "ad");
                ((v7) mPubListener).a.onAdFullScreenWillDisplay(inMobiNative);
            }
        }

        public void onAudioStateChanged(boolean z) {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                VideoEventListener videoEventListener = inMobiNative.d;
                if (videoEventListener != null) {
                    videoEventListener.onAudioStateChanged(inMobiNative, z);
                }
            }
        }

        public void onUserLeftApplication() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            LockScreenListener lockScreenListener = inMobiNative.i;
            if (lockScreenListener != null) {
                lockScreenListener.onActionRequired(inMobiNative);
            }
            u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                p.g(inMobiNative, "ad");
                ((v7) mPubListener).a.onUserWillLeaveApplication(inMobiNative);
            }
        }

        public void onVideoCompleted() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                VideoEventListener videoEventListener = inMobiNative.d;
                if (videoEventListener != null) {
                    videoEventListener.onVideoCompleted(inMobiNative);
                }
            }
        }

        public void onVideoSkipped() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.j;
                p.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                VideoEventListener videoEventListener = inMobiNative.d;
                if (videoEventListener != null) {
                    videoEventListener.onVideoSkipped(inMobiNative);
                }
            }
        }
    }

    public final void getSignals() {
        if (a(false)) {
            this.b.resetHasGivenCallbackFlag();
            Context context = (Context) this.h.get();
            if (context != null) {
                this.a.a(this.g, context, false, "getToken");
            }
            this.a.a(this.b);
        }
    }

    public final void load(byte[] bArr) {
        if (a(false)) {
            if (Build.VERSION.SDK_INT >= 29) {
                N3.b((Context) this.h.get());
            }
            this.g.e = "AB";
            Context context = (Context) this.h.get();
            if (context != null) {
                this.a.a(this.g, context, true, "native");
            }
            this.b.resetHasGivenCallbackFlag();
            this.a.a(bArr, this.b);
        }
    }

    public static final class Companion {
        public Companion(i iVar) {
        }
    }

    public InMobiNative(Context context, long j2, NativeAdEventListener nativeAdEventListener) {
        p.g(context, "context");
        p.g(nativeAdEventListener, "listener");
        Y9 y9 = new Y9();
        this.g = y9;
        if (!Kb.q()) {
            String str = j;
            p.f(str, "TAG");
            throw new SdkNotInitializedException(str);
        }
        y9.a = j2;
        this.h = new WeakReference(context);
        this.c = new v7(nativeAdEventListener);
        NativeCallbacks nativeCallbacks = new NativeCallbacks(this);
        this.b = nativeCallbacks;
        this.a = new v8(nativeCallbacks);
    }

    public final boolean a(boolean z) {
        if (!z && this.c == null) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Listener supplied is null, your call is ignored.");
            return false;
        }
        if (this.h.get() != null) {
            return true;
        }
        String str2 = j;
        p.f(str2, "TAG");
        I6.a((byte) 1, str2, "Context supplied is null, your call is ignored.");
        return false;
    }

    public final void destroy() {
        View view;
        try {
            WeakReference weakReference = this.e;
            if (weakReference == null) {
                view = null;
            } else {
                p.d(weakReference);
                view = (View) weakReference.get();
            }
            if (view != null) {
                ((ViewGroup) view).removeAllViews();
            }
            this.a.x();
            this.c = null;
            this.d = null;
            this.f = false;
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Failed to destroy ad; SDK encountered an unexpected error");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final String getAdCtaText() {
        try {
            return this.a.y();
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not get the ctaText; SDK encountered unexpected error");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        }
    }

    public final String getAdDescription() {
        try {
            return this.a.z();
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not get the description; SDK encountered unexpected error");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        }
    }

    public final String getAdIconUrl() {
        try {
            return this.a.A();
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not get the iconUrl; SDK encountered unexpected error");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        }
    }

    public final String getAdLandingPageUrl() {
        try {
            return this.a.B();
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not get the adLandingPageUrl; SDK encountered unexpected error");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        }
    }

    public final float getAdRating() {
        try {
            return this.a.C();
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            I6.a((byte) 1, "InMobi", "Could not get rating; SDK encountered an unexpected error");
            p.f(j, "TAG");
            return 0.0f;
        }
    }

    public final String getAdTitle() {
        try {
            return this.a.D();
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not get the ad title; SDK encountered unexpected error");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        }
    }

    public final JSONObject getCustomAdContent() {
        try {
            return this.a.E();
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not get the ad customJson ; SDK encountered unexpected error");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        }
    }

    public final u7 getMPubListener() {
        return this.c;
    }

    public final View getPrimaryViewOfWidth(Context context, View view, ViewGroup viewGroup, int i) {
        try {
            if (context == null) {
                String str = j;
                p.f(str, "TAG");
                I6.a((byte) 1, str, "View can not be rendered using null context");
                return null;
            }
            C7 c7 = this.a.j() == null ? null : (C7) this.a.j();
            if (c7 == null) {
                String str2 = j;
                p.f(str2, "TAG");
                I6.a((byte) 1, str2, "InMobiNative is not initialized. Ignoring InMobiNative.getPrimaryView()");
                return null;
            }
            this.h = new WeakReference(context);
            c7.a(context);
            p.d(viewGroup);
            WeakReference weakReference = new WeakReference(c7.a(view, viewGroup, i));
            this.e = weakReference;
            View view2 = (View) weakReference.get();
            if (view2 == null) {
                p.f(j, "TAG");
                return null;
            }
            this.f = true;
            return view2;
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            I6.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
            p.f(j, "TAG");
            return null;
        }
    }

    public final boolean isAppDownload() {
        try {
            return this.a.G();
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not get isAppDownload; SDK encountered unexpected error");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return false;
        }
    }

    public final boolean isReady() {
        return this.a.F();
    }

    public final Boolean isVideo() {
        try {
            return this.a.I();
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not get isVideo; SDK encountered unexpected error");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            return null;
        }
    }

    public final void pause() {
        try {
            this.a.K();
        } catch (Exception unused) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not pause ad; SDK encountered an unexpected error");
            p.f(str, "TAG");
        }
    }

    public final void reportAdClickAndOpenLandingPage() {
        try {
            this.a.L();
        } catch (Exception e) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "reportAdClickAndOpenLandingPage failed; SDK encountered unexpected error");
            p.f(str, "TAG");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void resume() {
        try {
            this.a.M();
        } catch (Exception unused) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "Could not resume ad; SDK encountered an unexpected error");
            p.f(str, "TAG");
        }
    }

    public final void setContentUrl(String str) {
        this.g.f = str;
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            Lb.a(map.get("tp"));
            Lb.b(map.get("tp-v"));
        }
        this.g.c = map;
    }

    public final void setKeywords(String str) {
        this.g.b = str;
    }

    public final void setListener(NativeAdEventListener nativeAdEventListener) {
        p.g(nativeAdEventListener, "listener");
        this.c = new v7(nativeAdEventListener);
    }

    public final void setMPubListener(u7 u7Var) {
        this.c = u7Var;
    }

    @VisibleForTesting
    public final void setPrimaryViewReturned(boolean z) {
        this.f = z;
    }

    public final void setVideoEventListener(VideoEventListener videoEventListener) {
        p.g(videoEventListener, "listener");
        this.d = videoEventListener;
    }

    public final void showOnLockScreen(LockScreenListener lockScreenListener) {
        p.g(lockScreenListener, "lockScreenListener");
        if (this.h.get() == null) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "InMobiNative is not initialized. Provided context is null. Ignoring showOnLockScreen");
            return;
        }
        try {
            v8 v8Var = this.a;
            Y9 y9 = this.g;
            Object obj = this.h.get();
            p.d(obj);
            v8Var.a(y9, (Context) obj);
            this.i = lockScreenListener;
        } catch (Exception unused) {
            String str2 = j;
            p.f(str2, "TAG");
            I6.a((byte) 1, str2, "SDK encountered unexpected error in showOnLockScreen");
        }
    }

    public final void takeAction() {
        try {
            this.a.N();
        } catch (Exception unused) {
            String str = j;
            p.f(str, "TAG");
            I6.a((byte) 1, str, "SDK encountered unexpected error in takeAction");
        }
    }

    public final void load() {
        try {
            if (a(true)) {
                this.b.resetHasGivenCallbackFlag();
                if (this.f) {
                    v8 v8Var = this.a;
                    v8Var.a(v8Var.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
                    String str = j;
                    p.f(str, "TAG");
                    I6.a((byte) 1, str, "You can call load() on an instance of InMobiNative only once if the ad request has been successful. Ignoring InMobiNative.load()");
                    return;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    N3.b((Context) this.h.get());
                }
                this.g.e = "NonAB";
                Context context = (Context) this.h.get();
                if (context != null) {
                    this.a.a(this.g, context, true, "native");
                }
                this.a.J();
            }
        } catch (Exception e) {
            this.a.a((short) 2192);
            u7 u7Var = this.c;
            if (u7Var != null) {
                u7Var.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            f5 f5VarP = this.a.p();
            if (f5VarP != null) {
                String str2 = j;
                p.f(str2, "TAG");
                ((g5) f5VarP).a(str2, "Load failed with unexpected error: ", e);
            }
        }
    }

    public final void load(Context context) {
        p.g(context, "context");
        if (a(true)) {
            this.h = new WeakReference(context);
            load();
        }
    }
}
