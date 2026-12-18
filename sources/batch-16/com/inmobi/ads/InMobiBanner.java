package com.inmobi.ads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.annotation.IntRange;
import androidx.annotation.UiThread;
import com.google.android.gms.internal.ads.zzbch$zzq;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.InvalidPlacementIdException;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.media.B1;
import com.inmobi.media.F1;
import com.inmobi.media.G1;
import com.inmobi.media.I6;
import com.inmobi.media.Kb;
import com.inmobi.media.Lb;
import com.inmobi.media.M1;
import com.inmobi.media.N1;
import com.inmobi.media.N3;
import com.inmobi.media.O3;
import com.inmobi.media.P1;
import com.inmobi.media.Y4;
import com.inmobi.media.Y9;
import com.inmobi.media.Z4;
import com.inmobi.media.a5;
import com.inmobi.media.f5;
import com.inmobi.media.fc;
import com.inmobi.media.g5;
import com.inmobi.media.y2;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import fi.y;
import java.lang.ref.WeakReference;
import java.util.Map;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class InMobiBanner extends RelativeLayout {
    public static final Y4 Companion = new Y4();
    public F1 a;
    public AudioListener b;
    public B1 c;
    public P1 d;
    public final a e;
    public int f;
    public boolean g;
    public final N1 h;
    public int i;
    public int j;
    public AnimationType k;
    public long l;
    public WeakReference m;
    public final Y9 n;
    public final e o;

    public enum AnimationType {
        ANIMATION_OFF,
        ROTATE_HORIZONTAL_AXIS,
        ANIMATION_ALPHA,
        ROTATE_VERTICAL_AXIS;

        private static final /* synthetic */ ph.a $ENTRIES = kotlin.enums.a.a(values());

        public static ph.a<AnimationType> getEntries() {
            return $ENTRIES;
        }
    }

    public static final class a extends M1 {
        public byte getType() {
            return (byte) 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InMobiBanner inMobiBanner) {
            super(inMobiBanner);
            p.g(inMobiBanner, "banner");
        }

        public void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            p.g(inMobiAdRequestStatus, "status");
            InMobiBanner inMobiBanner = (InMobiBanner) a().get();
            if (inMobiBanner == null) {
                return;
            }
            F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
            if (mPubListener$media_release != null) {
                mPubListener$media_release.a(inMobiBanner, inMobiAdRequestStatus);
            }
            inMobiBanner.scheduleRefresh$media_release();
        }

        public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
            p.g(adMetaInfo, "info");
            super.onAdFetchSuccessful(adMetaInfo);
            InMobiBanner inMobiBanner = (InMobiBanner) a().get();
            if (inMobiBanner != null) {
                try {
                    P1 mAdManager$media_release = inMobiBanner.getMAdManager$media_release();
                    if (mAdManager$media_release != null) {
                        mAdManager$media_release.G();
                    }
                } catch (IllegalStateException e) {
                    String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
                    p.f(strAccess$getTAG$cp, "access$getTAG$cp(...)");
                    I6.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
                    F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
                    if (mPubListener$media_release != null) {
                        mPubListener$media_release.a(inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobiBanner(Context context, AttributeSet attributeSet) {
        f5 f5VarP;
        f5 f5VarP2;
        long j;
        f5 f5VarP3;
        super(context, attributeSet);
        p.g(context, "context");
        p.g(attributeSet, "attributeSet");
        this.c = B1.d;
        this.e = new a(this);
        this.g = true;
        this.k = AnimationType.ROTATE_HORIZONTAL_AXIS;
        this.n = new Y9();
        this.o = new e(this);
        if (!Kb.q()) {
            p.f("InMobiBanner", "TAG");
            throw new SdkNotInitializedException("InMobiBanner");
        }
        if (context instanceof Activity) {
            this.m = new WeakReference(context);
        }
        this.d = new P1();
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "placementId");
        String attributeValue2 = attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "refreshInterval");
        if (attributeValue != null) {
            try {
                int length = attributeValue.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = p.i(attributeValue.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                StringBuilder sb = new StringBuilder(attributeValue.subSequence(i, length + 1).toString());
                if (y.B("plid-", sb.substring(0, 5), true)) {
                    String strSubstring = sb.substring(5, sb.length());
                    p.d(strSubstring);
                    int length2 = strSubstring.length() - 1;
                    int i2 = 0;
                    boolean z3 = false;
                    while (i2 <= length2) {
                        boolean z4 = p.i(strSubstring.charAt(!z3 ? i2 : length2), 32) <= 0;
                        if (z3) {
                            if (!z4) {
                                break;
                            } else {
                                length2--;
                            }
                        } else if (z4) {
                            i2++;
                        } else {
                            z3 = true;
                        }
                    }
                    j = Long.parseLong(strSubstring.subSequence(i2, length2 + 1).toString());
                } else {
                    P1 p1 = this.d;
                    if (p1 != null && (f5VarP3 = p1.p()) != null) {
                        p.f("InMobiBanner", "TAG");
                        ((g5) f5VarP3).b("InMobiBanner", "Invalid Placement id: " + attributeValue);
                    }
                    j = Long.MIN_VALUE;
                }
            } catch (NumberFormatException unused) {
                P1 p2 = this.d;
                if (p2 != null && (f5VarP2 = p2.p()) != null) {
                    p.f("InMobiBanner", "TAG");
                    ((g5) f5VarP2).b("InMobiBanner", "Invalid Placement id: ".concat(attributeValue));
                }
            } catch (StringIndexOutOfBoundsException unused2) {
                P1 p3 = this.d;
                if (p3 != null && (f5VarP = p3.p()) != null) {
                    p.f("InMobiBanner", "TAG");
                    ((g5) f5VarP).b("InMobiBanner", "Invalid Placement id: ".concat(attributeValue));
                }
            }
            if (j == Long.MIN_VALUE) {
                throw new InvalidPlacementIdException();
            }
            this.n.a = j;
        }
        Context context2 = getContext();
        p.f(context2, "getContext(...)");
        a(context2, "banner");
        P1 p4 = this.d;
        this.f = p4 != null ? p4.A() : 0;
        this.h = new N1(this);
        if (attributeValue2 != null) {
            try {
                int length3 = attributeValue2.length() - 1;
                int i3 = 0;
                boolean z5 = false;
                while (i3 <= length3) {
                    boolean z6 = p.i(attributeValue2.charAt(!z5 ? i3 : length3), 32) <= 0;
                    if (z5) {
                        if (!z6) {
                            break;
                        } else {
                            length3--;
                        }
                    } else if (z6) {
                        i3++;
                    } else {
                        z5 = true;
                    }
                }
                String string = attributeValue2.subSequence(i3, length3 + 1).toString();
                p.d(string);
                setRefreshInterval(Integer.parseInt(string));
            } catch (NumberFormatException unused3) {
                p.f("InMobiBanner", "TAG");
                I6.a((byte) 1, "InMobiBanner", "Refresh interval value supplied in XML layout is not valid. Falling back to default value.");
            }
        }
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiBanner";
    }

    public static /* synthetic */ void getPreloadManager$annotations() {
    }

    public final boolean a(boolean z) {
        f5 f5VarP;
        f5 f5VarP2;
        P1 p1 = this.d;
        if (p1 != null && (f5VarP2 = p1.p()) != null) {
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP2).c("InMobiBanner", "checkStateAndLogError");
        }
        if (!z || this.a != null) {
            return true;
        }
        P1 p2 = this.d;
        if (p2 != null && (f5VarP = p2.p()) != null) {
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).b("InMobiBanner", "Listener supplied is null, Ignoring your call.");
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me);
        return super.dispatchTouchEvent(me);
    }

    public final void getSignals() {
        f5 f5VarP;
        if (a(true)) {
            if (!a("getSignals()")) {
                this.e.onRequestPayloadCreationFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
                return;
            }
            P1 p1 = this.d;
            if (p1 == null || !p1.D()) {
                Context context = getContext();
                p.f(context, "getContext(...)");
                a(context, "getToken");
            }
            P1 p2 = this.d;
            if (p2 != null && (f5VarP = p2.p()) != null) {
                p.f("InMobiBanner", "TAG");
                ((g5) f5VarP).a("InMobiBanner", "getSignals");
            }
            setEnableAutoRefresh(false);
            P1 p3 = this.d;
            if (p3 != null) {
                p3.a(this.e);
            }
        }
    }

    public final void load(byte[] bArr) {
        P1 p1;
        P1 p2;
        if (a(false)) {
            this.n.e = "AB";
            if (getLayoutParams() != null) {
                this.i = y2.b(getLayoutParams().width / N3.b());
                this.j = y2.b(getLayoutParams().height / N3.b());
            }
            P1 p3 = this.d;
            if (p3 == null || !p3.D() || ((p1 = this.d) != null && p1.D() && (p2 = this.d) != null && p2.q() == 0)) {
                Context context = getContext();
                p.f(context, "getContext(...)");
                a(context, "banner");
            }
            P1 p4 = this.d;
            if (p4 != null) {
                p4.w();
            }
            a("load(byte[])", new d(this, bArr));
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public static final boolean access$checkForRefreshRate(InMobiBanner inMobiBanner) {
        P1 p1;
        long j = inMobiBanner.l;
        if (j != 0 && (p1 = inMobiBanner.d) != null && !p1.a(j)) {
            return false;
        }
        inMobiBanner.l = SystemClock.elapsedRealtime();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFrameSizeString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.i);
        sb.append('x');
        sb.append(this.j);
        return sb.toString();
    }

    public final boolean b() {
        return this.i > 0 && this.j > 0;
    }

    public final void disableHardwareAcceleration() {
        this.n.d = true;
    }

    public final B1 getAudioStatusInternal$media_release() {
        return this.c;
    }

    public final P1 getMAdManager$media_release() {
        return this.d;
    }

    public final AudioListener getMAudioListener$media_release() {
        return this.b;
    }

    public final F1 getMPubListener$media_release() {
        return this.a;
    }

    public final Y9 getMPubSettings$media_release() {
        return this.n;
    }

    public final long getPlacementId() {
        return this.n.a;
    }

    public final PreloadManager getPreloadManager() {
        return this.o;
    }

    public final boolean isAudioAd() {
        P1 p1 = this.d;
        if (p1 != null) {
            return p1.C();
        }
        return false;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        f5 f5VarP;
        p.g(view, "changedView");
        try {
            super.onVisibilityChanged(view, i);
            if (i == 0) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e) {
            P1 p1 = this.d;
            if (p1 == null || (f5VarP = p1.p()) == null) {
                return;
            }
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).a("InMobiBanner", "InMobiBanner$1.onVisibilityChanged() handler threw unexpected error: ", e);
        }
    }

    public final void pause() {
        f5 f5VarP;
        P1 p1;
        try {
            if (this.m != null || (p1 = this.d) == null) {
                return;
            }
            p1.E();
        } catch (Exception e) {
            P1 p2 = this.d;
            if (p2 == null || (f5VarP = p2.p()) == null) {
                return;
            }
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).a("InMobiBanner", "SDK encountered unexpected error in pausing ad; ", e);
        }
    }

    public final void refreshBanner$media_release() {
        a(this.e, "NonAB", true);
    }

    public final void resume() {
        f5 f5VarP;
        P1 p1;
        try {
            if (this.m != null || (p1 = this.d) == null) {
                return;
            }
            p1.H();
        } catch (Exception e) {
            P1 p2 = this.d;
            if (p2 == null || (f5VarP = p2.p()) == null) {
                return;
            }
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).a("InMobiBanner", "SDK encountered unexpected error in resuming ad; ", e);
        }
    }

    public final void setAnimationType(AnimationType animationType) {
        p.g(animationType, "animationType");
        this.k = animationType;
    }

    public final void setAudioListener(AudioListener audioListener) {
        AudioStatus audioStatus;
        p.g(audioListener, "audioListener");
        this.b = audioListener;
        B1 b1 = this.c;
        if (b1 == B1.d || audioListener == null) {
            return;
        }
        B1.b.getClass();
        p.g(b1, "item");
        int iOrdinal = b1.ordinal();
        if (iOrdinal != 1) {
            audioStatus = iOrdinal != 2 ? AudioStatus.COMPLETED : AudioStatus.PAUSED;
        } else {
            audioStatus = AudioStatus.PLAYING;
        }
        audioListener.onAudioStatusChanged(this, audioStatus);
    }

    public final void setAudioStatusInternal$media_release(B1 b1) {
        p.g(b1, "<set-?>");
        this.c = b1;
    }

    public final void setBannerSize(@IntRange(from = 1) int i, @IntRange(from = 1) int i2) {
        this.i = i;
        this.j = i2;
    }

    public final void setContentUrl(String str) {
        p.g(str, "contentUrl");
        this.n.f = str;
    }

    public final void setEnableAutoRefresh(boolean z) {
        f5 f5VarP;
        try {
            if (this.g == z) {
                return;
            }
            this.g = z;
            if (z) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e) {
            P1 p1 = this.d;
            if (p1 == null || (f5VarP = p1.p()) == null) {
                return;
            }
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).a("InMobiBanner", "Setting up auto-refresh failed with unexpected error: ", e);
        }
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            Lb.a(map.get("tp"));
            Lb.b(map.get("tp-v"));
        }
        this.n.c = map;
    }

    public final void setKeywords(String str) {
        this.n.b = str;
    }

    public final void setListener(BannerAdEventListener bannerAdEventListener) {
        p.g(bannerAdEventListener, "listener");
        this.a = new G1(bannerAdEventListener);
    }

    public final void setMAdManager$media_release(P1 p1) {
        this.d = p1;
    }

    public final void setMAudioListener$media_release(AudioListener audioListener) {
        this.b = audioListener;
    }

    public final void setMPubListener$media_release(F1 f1) {
        this.a = f1;
    }

    public final void setRefreshInterval(int i) {
        f5 f5VarP;
        try {
            this.n.e = "NonAB";
            Context context = getContext();
            p.f(context, "getContext(...)");
            a(context, "banner");
            P1 p1 = this.d;
            this.f = p1 != null ? p1.a(i, this.f) : 0;
        } catch (Exception e) {
            P1 p2 = this.d;
            if (p2 == null || (f5VarP = p2.p()) == null) {
                return;
            }
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).a("InMobiBanner", "Setting refresh interval failed with unexpected error: ", e);
        }
    }

    public final void setWatermarkData(WatermarkData watermarkData) {
        p.g(watermarkData, "watermarkData");
        P1 p1 = this.d;
        if (p1 != null) {
            p1.a(watermarkData);
        }
    }

    @UiThread
    public final void swapAdUnitsAndDisplayAd$media_release() {
        f5 f5VarP;
        P1 p1 = this.d;
        if (p1 != null) {
            p1.K();
        }
        try {
            Animation animationA = b.a(this.k, getWidth(), getHeight());
            P1 p2 = this.d;
            if (p2 != null) {
                p2.a(this);
            }
            if (animationA != null) {
                startAnimation(animationA);
            }
        } catch (Exception e) {
            P1 p3 = this.d;
            if (p3 == null || (f5VarP = p3.p()) == null) {
                return;
            }
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).a("InMobiBanner", "Unexpected error while displaying Banner Ad : ", e);
        }
    }

    @UiThread
    public final void destroy() {
        a();
        removeAllViews();
        P1 p1 = this.d;
        if (p1 != null) {
            p1.z();
        }
        this.a = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        f5 f5VarP;
        try {
            super.onAttachedToWindow();
            P1 p1 = this.d;
            if (p1 != null) {
                p1.F();
            }
            if (getLayoutParams() != null) {
                this.i = y2.b(getLayoutParams().width / N3.b());
                this.j = y2.b(getLayoutParams().height / N3.b());
            }
            if (!b()) {
                setupBannerSizeObserver();
            }
            scheduleRefresh$media_release();
            if (Build.VERSION.SDK_INT >= 29) {
                O3 o3 = N3.a;
                Context context = getContext();
                WindowInsets rootWindowInsets = getRootWindowInsets();
                p.f(rootWindowInsets, "getRootWindowInsets(...)");
                N3.a(rootWindowInsets, context);
            }
        } catch (Exception e) {
            P1 p2 = this.d;
            if (p2 != null && (f5VarP = p2.p()) != null) {
                p.f("InMobiBanner", "TAG");
                ((g5) f5VarP).a("InMobiBanner", "InMobiBanner#onAttachedToWindow() handler threw unexpected error: ", e);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        f5 f5VarP;
        try {
            super.onDetachedFromWindow();
            a();
            P1 p1 = this.d;
            if (p1 != null) {
                p1.L();
            }
        } catch (Exception e) {
            P1 p2 = this.d;
            if (p2 != null && (f5VarP = p2.p()) != null) {
                p.f("InMobiBanner", "TAG");
                ((g5) f5VarP).a("InMobiBanner", "InMobiBanner.onDetachedFromWindow() handler threw unexpected error: ", e);
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        f5 f5VarP;
        try {
            super.onWindowFocusChanged(z);
            if (z) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e) {
            P1 p1 = this.d;
            if (p1 != null && (f5VarP = p1.p()) != null) {
                p.f("InMobiBanner", "TAG");
                ((g5) f5VarP).a("InMobiBanner", "InMobiBanner$1.onWindowFocusChanged() handler threw unexpected error: ", e);
            }
        }
    }

    public final void scheduleRefresh$media_release() {
        N1 n1;
        if (isShown() && hasWindowFocus()) {
            N1 n2 = this.h;
            if (n2 != null) {
                n2.removeMessages(1);
            }
            P1 p1 = this.d;
            if (p1 != null && p1.y() && this.g && (n1 = this.h) != null) {
                n1.sendEmptyMessageDelayed(1, this.f * zzbch$zzq.zzf);
            }
        }
    }

    @TargetApi(16)
    public final void setupBannerSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new a5(this));
    }

    public final void a(PublisherCallbacks publisherCallbacks, String str, boolean z) {
        f5 f5VarP;
        f5 f5VarP2;
        f5 f5VarP3;
        f5 f5VarP4;
        f5 f5VarP5;
        try {
            this.n.e = str;
            P1 p1 = this.d;
            if (p1 != null && p1.B()) {
                P1 p2 = this.d;
                if (p2 != null) {
                    p2.w();
                }
                P1 p3 = this.d;
                if (p3 != null && (f5VarP5 = p3.p()) != null) {
                    p.f("InMobiBanner", "TAG");
                    ((g5) f5VarP5).a("InMobiBanner", "load called - placementType - " + str + ' ' + this);
                }
                P1 p4 = this.d;
                if (p4 != null && (f5VarP4 = p4.p()) != null) {
                    p.f("InMobiBanner", "TAG");
                    ((g5) f5VarP4).b("InMobiBanner", "load already in progress");
                }
                P1 p5 = this.d;
                if (p5 != null) {
                    p5.b((short) 2169);
                }
                F1 f1 = this.a;
                if (f1 != null) {
                    f1.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                }
                P1 p6 = this.d;
                if (p6 != null && (f5VarP3 = p6.p()) != null) {
                    p.f("InMobiBanner", "TAG");
                    ((g5) f5VarP3).b("InMobiBanner", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                }
                I6.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                return;
            }
            Context context = getContext();
            p.f(context, "getContext(...)");
            a(context, "banner");
            P1 p7 = this.d;
            if (p7 != null) {
                p7.w();
            }
            P1 p8 = this.d;
            if (p8 != null && (f5VarP2 = p8.p()) != null) {
                p.f("InMobiBanner", "TAG");
                ((g5) f5VarP2).a("InMobiBanner", "load called - placementType - " + str + ' ' + this);
            }
            a("load", new Z4(this, publisherCallbacks, z));
        } catch (Exception e) {
            P1 p9 = this.d;
            if (p9 != null) {
                p9.a((short) 2172);
            }
            F1 f2 = this.a;
            if (f2 != null) {
                f2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            P1 p10 = this.d;
            if (p10 == null || (f5VarP = p10.p()) == null) {
                return;
            }
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).a("InMobiBanner", "Load failed with unexpected error: ", e);
        }
    }

    @UiThread
    public final void load() {
        if (a(false)) {
            a(this.e, "NonAB", false);
        }
    }

    @UiThread
    public final void load(Context context) {
        p.g(context, "context");
        if (a(false)) {
            this.m = context instanceof Activity ? new WeakReference(context) : null;
            a(this.e, "NonAB", false);
        }
    }

    public final void a(String str, vh.a aVar) {
        f5 f5VarP;
        f5 f5VarP2;
        P1 p1 = this.d;
        if (p1 != null && (f5VarP2 = p1.p()) != null) {
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP2).c("InMobiBanner", "validateSizeAndLoad");
        }
        if (!a(str)) {
            P1 p2 = this.d;
            if (p2 != null && (f5VarP = p2.p()) != null) {
                p.f("InMobiBanner", "TAG");
                ((g5) f5VarP).b("InMobiBanner", "invalid banner size. fail.");
            }
            P1 p3 = this.d;
            if (p3 != null) {
                p3.a((short) 2170);
            }
            F1 f1 = this.a;
            if (f1 != null) {
                f1.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
                return;
            }
            return;
        }
        if (!b()) {
            fc.a(new x6.b(this, aVar), 200L);
        } else {
            aVar.invoke();
        }
    }

    public static final void a(InMobiBanner inMobiBanner, vh.a aVar) {
        f5 f5VarP;
        f5 f5VarP2;
        p.g(inMobiBanner, "this$0");
        p.g(aVar, "$onSuccess");
        try {
            if (inMobiBanner.b()) {
                aVar.invoke();
                return;
            }
            P1 p1 = inMobiBanner.d;
            if (p1 != null && (f5VarP2 = p1.p()) != null) {
                p.f("InMobiBanner", "TAG");
                ((g5) f5VarP2).b("InMobiBanner", "The height or width of the banner can not be determined");
            }
            P1 p2 = inMobiBanner.d;
            if (p2 != null) {
                p2.a((short) 2171);
            }
            F1 f1 = inMobiBanner.a;
            if (f1 != null) {
                f1.a(inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
            }
        } catch (Exception e) {
            P1 p3 = inMobiBanner.d;
            if (p3 != null) {
                p3.a((short) 2172);
            }
            F1 f2 = inMobiBanner.a;
            if (f2 != null) {
                f2.a(inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            P1 p4 = inMobiBanner.d;
            if (p4 == null || (f5VarP = p4.p()) == null) {
                return;
            }
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).a("InMobiBanner", "InMobiBanner$4.run() threw unexpected error: ", e);
        }
    }

    public final boolean a(String str) {
        f5 f5VarP;
        f5 f5VarP2;
        if (b()) {
            return true;
        }
        if (getLayoutParams() == null) {
            P1 p1 = this.d;
            if (p1 != null && (f5VarP2 = p1.p()) != null) {
                p.f("InMobiBanner", "TAG");
                ((g5) f5VarP2).b("InMobiBanner", "The layout params of the banner must be set before calling " + str + " or call setBannerSize(int widthInDp, int heightInDp) before " + str);
            }
            return false;
        }
        if (getLayoutParams().width != -2 && getLayoutParams().height != -2) {
            if (getLayoutParams() == null) {
                return true;
            }
            this.i = y2.b(getLayoutParams().width / N3.b());
            this.j = y2.b(getLayoutParams().height / N3.b());
            return true;
        }
        P1 p2 = this.d;
        if (p2 != null && (f5VarP = p2.p()) != null) {
            p.f("InMobiBanner", "TAG");
            ((g5) f5VarP).b("InMobiBanner", "The height or width of a Banner ad can't be WRAP_CONTENT or call setBannerSize(int widthInDp, int heightInDp) before ".concat(str));
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobiBanner(Context context, long j) {
        super(context);
        p.g(context, "context");
        this.c = B1.d;
        this.e = new a(this);
        this.g = true;
        this.k = AnimationType.ROTATE_HORIZONTAL_AXIS;
        Y9 y9 = new Y9();
        this.n = y9;
        this.o = new e(this);
        if (Kb.q()) {
            if (context instanceof Activity) {
                this.m = new WeakReference(context);
            }
            this.d = new P1();
            y9.a = j;
            a(context, "banner");
            P1 p1 = this.d;
            this.f = p1 != null ? p1.A() : 0;
            this.h = new N1(this);
            return;
        }
        p.f("InMobiBanner", "TAG");
        throw new SdkNotInitializedException("InMobiBanner");
    }

    public final void a(Context context, String str) {
        int iA;
        P1 p1 = this.d;
        if (p1 != null) {
            p1.a(context, this.n, getFrameSizeString(), str);
        }
        P1 p2 = this.d;
        if (p2 != null) {
            int i = this.f;
            iA = p2.a(i, i);
        } else {
            iA = 0;
        }
        this.f = iA;
    }

    public final void a() {
        N1 n1 = this.h;
        if (n1 != null) {
            n1.removeMessages(1);
        }
    }
}
