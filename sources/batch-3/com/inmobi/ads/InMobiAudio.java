package com.inmobi.ads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.WindowInsets;
import android.widget.RelativeLayout;
import androidx.annotation.IntRange;
import androidx.annotation.UiThread;
import com.inmobi.ads.exceptions.InvalidPlacementIdException;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.AudioAdEventListener;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.C1;
import com.inmobi.media.D1;
import com.inmobi.media.E3;
import com.inmobi.media.Ea;
import com.inmobi.media.I2;
import com.inmobi.media.I6;
import com.inmobi.media.K2;
import com.inmobi.media.Kb;
import com.inmobi.media.Lb;
import com.inmobi.media.N3;
import com.inmobi.media.O3;
import com.inmobi.media.V4;
import com.inmobi.media.W;
import com.inmobi.media.W4;
import com.inmobi.media.Y;
import com.inmobi.media.Y9;
import com.inmobi.media.f5;
import com.inmobi.media.fc;
import com.inmobi.media.g5;
import com.inmobi.media.x1;
import com.inmobi.media.y1;
import com.inmobi.media.y2;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import fi.y;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class InMobiAudio extends RelativeLayout {
    public AudioAdEventListener a;
    public C1 b;
    public final WeakReference c;
    public final Y9 d;
    public long e;
    public int f;
    public int g;

    public static final class a extends y1 {
        public byte getType() {
            return (byte) 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InMobiAudio inMobiAudio) {
            super(inMobiAudio);
            p.g(inMobiAudio, "audio");
        }

        public void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            AudioAdEventListener mPubListener$media_release;
            p.g(inMobiAdRequestStatus, "status");
            InMobiAudio inMobiAudio = (InMobiAudio) a().get();
            if (inMobiAudio == null || (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) == null) {
                return;
            }
            mPubListener$media_release.onAdLoadFailed(inMobiAudio, inMobiAdRequestStatus);
        }

        public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
            p.g(adMetaInfo, "info");
            super.onAdFetchSuccessful(adMetaInfo);
            InMobiAudio inMobiAudio = (InMobiAudio) a().get();
            if (inMobiAudio == null) {
                return;
            }
            try {
                C1 mAdManager$media_release = inMobiAudio.getMAdManager$media_release();
                if (mAdManager$media_release != null) {
                    mAdManager$media_release.y();
                }
            } catch (IllegalStateException e) {
                I6.a((byte) 1, "InMobiAudio", e.getMessage());
                AudioAdEventListener mPubListener$media_release = inMobiAudio.getMPubListener$media_release();
                if (mPubListener$media_release != null) {
                    mPubListener$media_release.onAdLoadFailed(inMobiAudio, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobiAudio(Context context, AttributeSet attributeSet) {
        long j;
        super(context, attributeSet);
        p.g(context, "context");
        p.g(attributeSet, "attributeSet");
        a aVar = new a(this);
        this.d = new Y9();
        if (!Kb.q()) {
            throw new SdkNotInitializedException("InMobiAudio");
        }
        if (context instanceof Activity) {
            this.c = new WeakReference(context);
        }
        this.b = new C1(aVar);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "placementId");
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
                    I6.a((byte) 1, "InMobiAudio", "Placement id value supplied in XML layout is not valid. Please make sure placement id is in plid-0123456789 format.");
                    I6.a((byte) 1, "InMobiAudio", "Invalid Placement id: " + attributeValue);
                    j = Long.MIN_VALUE;
                }
            } catch (NumberFormatException unused) {
                I6.a((byte) 1, "InMobiAudio", "Placement id value supplied in XML layout is not valid. Audio creation failed.");
                I6.a((byte) 1, "InMobiAudio", "Invalid Placement id: ".concat(attributeValue));
            } catch (StringIndexOutOfBoundsException unused2) {
                I6.a((byte) 1, "InMobiAudio", "Placement id value supplied in XML layout is not valid. Please make sure placement id is in plid-0123456789 format.");
                I6.a((byte) 1, "InMobiAudio", "Invalid Placement id: ".concat(attributeValue));
            }
            if (j == Long.MIN_VALUE) {
                throw new InvalidPlacementIdException();
            }
            this.d.a = j;
        }
        Context context2 = getContext();
        p.f(context2, "getContext(...)");
        a(context2);
    }

    public static final void a(InMobiAudio inMobiAudio) {
        C1 c1;
        p.g(inMobiAudio, "this$0");
        try {
            if (inMobiAudio.b()) {
                if (!inMobiAudio.a() || (c1 = inMobiAudio.b) == null) {
                    return;
                }
                c1.b(inMobiAudio.getFrameSizeString());
                return;
            }
            I6.a((byte) 1, "InMobiAudio", "The height or width of the audio ad can not be determined");
            C1 c2 = inMobiAudio.b;
            if (c2 != null) {
                c2.a((short) 108);
            }
            C1 c3 = inMobiAudio.b;
            if (c3 != null) {
                c3.a(c3.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        } catch (Exception unused) {
            C1 c4 = inMobiAudio.b;
            if (c4 != null) {
                c4.a((short) 105);
            }
            I6.a((byte) 1, "InMobiAudio", "SDK encountered unexpected error while loading an ad");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private final String getFrameSizeString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f);
        sb.append('x');
        sb.append(this.g);
        return sb.toString();
    }

    public final boolean b() {
        return this.f > 0 && this.g > 0;
    }

    public final void d() {
        C1 c1;
        try {
            LinkedHashMap linkedHashMap = K2.a;
            Config configA = I2.a("ads", Kb.b(), null);
            p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            if (!((AdConfig) configA).getAudio().isAudioEnabled()) {
                C1 c2 = this.b;
                if (c2 != null) {
                    c2.a((short) 107);
                }
                C1 c3 = this.b;
                if (c3 != null) {
                    c3.a(c3.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.FEATURE_DISABLED));
                }
                I6.a((byte) 1, "InMobi", "");
                return;
            }
            this.d.e = "NonAB";
            Context context = getContext();
            p.f(context, "getContext(...)");
            a(context);
            C1 c4 = this.b;
            if (c4 != null) {
                x1 x1Var = c4.q;
                if (x1Var != null ? x1Var.E0() : false) {
                    C1 c5 = this.b;
                    if (c5 != null) {
                        f5 f5VarP = c5.p();
                        if (f5VarP != null) {
                            String str = D1.a;
                            p.f(str, "access$getTAG$p(...)");
                            ((g5) f5VarP).b(str, "submitAdLoadFailed " + c5);
                        }
                        x1 x1Var2 = c5.r;
                        if (x1Var2 != null) {
                            x1Var2.b((short) 15);
                        }
                    }
                    AudioAdEventListener audioAdEventListener = this.a;
                    if (audioAdEventListener != null) {
                        audioAdEventListener.onAdLoadFailed(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                    }
                    I6.a((byte) 1, "InMobiAudio", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                    return;
                }
            }
            if (!c()) {
                C1 c6 = this.b;
                if (c6 != null) {
                    c6.a((short) 108);
                }
                C1 c7 = this.b;
                if (c7 != null) {
                    c7.a(c7.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID));
                    return;
                }
                return;
            }
            Config configA2 = I2.a("ads", Kb.b(), null);
            p.e(configA2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            if (((AdConfig) configA2).getAudio().getMinDeviceVolume() > E3.a.a(Kb.d(), Kb.o())) {
                C1 c8 = this.b;
                if (c8 != null) {
                    c8.a((short) 106);
                }
                C1 c9 = this.b;
                if (c9 != null) {
                    c9.a(c9.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.DEVICE_AUDIO_LEVEL_LOW));
                    return;
                }
                return;
            }
            if (!b()) {
                fc.a(new x6.a(this), 200L);
            } else {
                if (!a() || (c1 = this.b) == null) {
                    return;
                }
                c1.b(getFrameSizeString());
            }
        } catch (Exception unused) {
            C1 c10 = this.b;
            if (c10 != null) {
                c10.a((short) 105);
            }
            I6.a((byte) 1, "InMobiAudio", "Unable to load ad; SDK encountered an unexpected error");
        }
    }

    public final void disableHardwareAcceleration() {
        this.d.d = true;
    }

    public final C1 getMAdManager$media_release() {
        return this.b;
    }

    public final AudioAdEventListener getMPubListener$media_release() {
        return this.a;
    }

    @UiThread
    public final void load() {
        C1 c1 = this.b;
        if (c1 != null) {
            c1.w();
        }
        d();
    }

    public final void pause() {
        C1 c1;
        try {
            if (this.c != null || (c1 = this.b) == null) {
                return;
            }
            f5 f5VarP = c1.p();
            if (f5VarP != null) {
                String str = D1.a;
                p.f(str, "access$getTAG$p(...)");
                ((g5) f5VarP).a(str, "pause " + c1);
            }
            x1 x1Var = c1.q;
            if (x1Var != null) {
                x1Var.F0();
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
        }
    }

    public final void resume() {
        C1 c1;
        try {
            if (this.c != null || (c1 = this.b) == null) {
                return;
            }
            f5 f5VarP = c1.p();
            if (f5VarP != null) {
                String str = D1.a;
                p.f(str, "access$getTAG$p(...)");
                ((g5) f5VarP).a(str, "resume " + c1);
            }
            x1 x1Var = c1.q;
            if (x1Var != null) {
                x1Var.G0();
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobi", "Could not resume ad; SDK encountered an unexpected error");
        }
    }

    public final void setAudioSize(@IntRange(from = 1) int i, @IntRange(from = 1) int i2) {
        this.f = i;
        this.g = i2;
    }

    public final void setContentUrl(String str) {
        p.g(str, "contentUrl");
        this.d.f = str;
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            String str = map.get("tp");
            if (str != null) {
                Lb.a(str);
            }
            String str2 = map.get("tp-v");
            if (str2 != null) {
                Lb.b(str2);
            }
        }
        this.d.c = map;
    }

    public final void setKeywords(String str) {
        this.d.b = str;
    }

    public final void setListener(AudioAdEventListener audioAdEventListener) {
        p.g(audioAdEventListener, "listener");
        this.a = audioAdEventListener;
    }

    public final void setMAdManager$media_release(C1 c1) {
        this.b = c1;
    }

    public final void setMPubListener$media_release(AudioAdEventListener audioAdEventListener) {
        this.a = audioAdEventListener;
    }

    @UiThread
    public final void show() {
        C1 c1 = this.b;
        if (c1 != null) {
            f5 f5VarP = c1.p();
            if (f5VarP != null) {
                String str = D1.a;
                p.f(str, "access$getTAG$p(...)");
                ((g5) f5VarP).a(str, "submitAdShowCalled " + c1);
            }
            x1 x1Var = c1.r;
            if (x1Var != null) {
                x1Var.w0();
            }
        }
        C1 c2 = this.b;
        if (c2 != null) {
            c2.a(this);
        }
    }

    public final boolean c() {
        if (!b()) {
            if (getLayoutParams() == null) {
                I6.a((byte) 1, "InMobiAudio", "The layout params of the audio ad view must be set before calling load or call setAudioSize(int widthInDp, int heightInDp) before load");
                return false;
            }
            if (getLayoutParams().width != -2 && getLayoutParams().height != -2) {
                if (getLayoutParams() != null) {
                    this.f = y2.b(getLayoutParams().width / N3.b());
                    this.g = y2.b(getLayoutParams().height / N3.b());
                }
            } else {
                I6.a((byte) 1, "InMobiAudio", "The height or width of a Audio ad can't be WRAP_CONTENT or call setAudioSize(int widthInDp, int heightInDp) before load");
                return false;
            }
        }
        return true;
    }

    @UiThread
    public final void destroy() {
        removeAllViews();
        C1 c1 = this.b;
        if (c1 != null) {
            f5 f5VarP = c1.p();
            if (f5VarP != null) {
                String str = D1.a;
                p.f(str, "access$getTAG$p(...)");
                ((g5) f5VarP).a(str, "clear " + c1);
            }
            f5 f5VarP2 = c1.p();
            if (f5VarP2 != null) {
                String str2 = D1.a;
                p.f(str2, "access$getTAG$p(...)");
                ((g5) f5VarP2).c(str2, "unregisterLifecycleCallbacks " + c1);
            }
            x1 x1Var = c1.o;
            if (x1Var != null) {
                x1Var.J0();
            }
            x1 x1Var2 = c1.p;
            if (x1Var2 != null) {
                x1Var2.J0();
            }
            x1 x1Var3 = c1.o;
            if (x1Var3 != null) {
                x1Var3.g();
            }
            c1.o = null;
            x1 x1Var4 = c1.p;
            if (x1Var4 != null) {
                x1Var4.g();
            }
            c1.p = null;
            c1.q = null;
            c1.r = null;
            c1.a(null);
        }
        this.a = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            C1 c1 = this.b;
            if (c1 != null) {
                c1.x();
            }
            if (getLayoutParams() != null) {
                this.f = y2.b(getLayoutParams().width / N3.b());
                this.g = y2.b(getLayoutParams().height / N3.b());
            }
            if (!b()) {
                setupViewSizeObserver();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                O3 o3 = N3.a;
                Context context = getContext();
                WindowInsets rootWindowInsets = getRootWindowInsets();
                p.f(rootWindowInsets, "getRootWindowInsets(...)");
                N3.a(rootWindowInsets, context);
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobiAudio", "InMobiAudio#onAttachedToWindow() handler threw unexpected error");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
            C1 c1 = this.b;
            if (c1 != null) {
                f5 f5VarP = c1.p();
                if (f5VarP != null) {
                    String str = D1.a;
                    p.f(str, "access$getTAG$p(...)");
                    ((g5) f5VarP).c(str, "unregisterLifecycleCallbacks " + c1);
                }
                x1 x1Var = c1.o;
                if (x1Var != null) {
                    x1Var.J0();
                }
                x1 x1Var2 = c1.p;
                if (x1Var2 != null) {
                    x1Var2.J0();
                }
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobiAudio", "InMobiAudio.onDetachedFromWindow() handler threw unexpected error");
        }
    }

    @TargetApi(16)
    public final void setupViewSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new W4(this));
    }

    public final boolean a() {
        C1 c1;
        long j = this.e;
        if (j != 0 && (c1 = this.b) != null) {
            f5 f5VarP = c1.p();
            if (f5VarP != null) {
                String str = D1.a;
                p.f(str, "access$getTAG$p(...)");
                ((g5) f5VarP).c(str, "checkForRefreshRate " + c1);
            }
            if (c1.r == null) {
                return false;
            }
            LinkedHashMap linkedHashMap = K2.a;
            int minRefreshInterval = ((AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getAudio().getMinRefreshInterval();
            if (SystemClock.elapsedRealtime() - j < minRefreshInterval * 1000) {
                c1.a((short) 2175);
                c1.b(c1.r, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + minRefreshInterval + " seconds"));
                String str2 = D1.a;
                p.f(str2, "access$getTAG$p(...)");
                StringBuilder sb = new StringBuilder("Ad cannot be refreshed before ");
                sb.append(minRefreshInterval);
                sb.append(" seconds (AdPlacement Id = ");
                x1 x1Var = c1.r;
                sb.append(x1Var != null ? x1Var.I() : null);
                sb.append(')');
                I6.a((byte) 1, str2, sb.toString());
                f5 f5VarP2 = c1.p();
                if (f5VarP2 == null) {
                    return false;
                }
                p.f(str2, "access$getTAG$p(...)");
                StringBuilder sb2 = new StringBuilder("Ad cannot be refreshed before ");
                sb2.append(minRefreshInterval);
                sb2.append(" seconds (AdPlacement Id = ");
                x1 x1Var2 = c1.r;
                sb2.append(x1Var2 != null ? x1Var2.I() : null);
                sb2.append(')');
                ((g5) f5VarP2).b(str2, sb2.toString());
                return false;
            }
        }
        this.e = SystemClock.elapsedRealtime();
        return true;
    }

    public final void a(Context context) {
        C1 c1 = this.b;
        if (c1 != null) {
            Y9 y9 = this.d;
            String frameSizeString = getFrameSizeString();
            p.g(context, "context");
            p.g(y9, "pubSettings");
            p.g(frameSizeString, "adSize");
            String str = D1.a;
            p.f(str, "access$getTAG$p(...)");
            W w = new W("audio");
            p.g(context, "context");
            Y yA = w.d(context instanceof Activity ? "activity" : "others").a(y9.a).c(y9.b).a(y9.c).a(frameSizeString).a(y9.d).e(y9.e).b(y9.f).a();
            x1 x1Var = c1.o;
            if (x1Var != null && c1.p != null) {
                x1Var.a(context, yA, c1);
                x1 x1Var2 = c1.p;
                if (x1Var2 != null) {
                    x1Var2.a(context, yA, c1);
                }
            } else {
                c1.o = new x1(context, yA, c1);
                c1.p = new x1(context, yA, c1);
                c1.r = c1.o;
            }
            String str2 = y9.e;
            if (str2 != null) {
                f5 f5VarP = c1.p();
                if (f5VarP != null) {
                    ((g5) f5VarP).a();
                }
                c1.a(Ea.a("audio", str2, false));
                f5 f5VarP2 = c1.p();
                if (f5VarP2 != null) {
                    p.f(str, "access$getTAG$p(...)");
                    ((g5) f5VarP2).a(str, "adding audioAdUnit1 to reference tracker");
                }
                x1 x1Var3 = c1.o;
                p.d(x1Var3);
                Ea.a(x1Var3, c1.p());
                f5 f5VarP3 = c1.p();
                if (f5VarP3 != null) {
                    p.f(str, "access$getTAG$p(...)");
                    ((g5) f5VarP3).a(str, "adding audioAdUnit2 to reference tracker");
                }
                x1 x1Var4 = c1.p;
                p.d(x1Var4);
                Ea.a(x1Var4, c1.p());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobiAudio(Context context, long j) {
        super(context);
        p.g(context, "context");
        a aVar = new a(this);
        Y9 y9 = new Y9();
        this.d = y9;
        if (Kb.q()) {
            if (context instanceof Activity) {
                this.c = new WeakReference(context);
            }
            this.b = new C1(aVar);
            y9.a = j;
            a(context);
            return;
        }
        throw new SdkNotInitializedException("InMobiAudio");
    }
}
