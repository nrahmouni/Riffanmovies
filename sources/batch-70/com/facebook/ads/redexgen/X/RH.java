package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.NativeAd;
import com.facebook.ads.VideoAutoplayBehavior;
import com.facebook.ads.VideoStartReason;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class RH implements MediaViewVideoRendererApi {
    public static byte[] A0G;
    public static String[] A0H = {"4Iqv8cTE9pbJV", "CYHnjvYzZ1Zp8VPlfffkEyqwlctrpQBL", "X8G7CA2UCcBTYjTzfkqICRpH9C9x48uG", "IuynGJFHahmt0", "YKtJTe5IUh", "gPGIa6LKGgSGxdMiTt4aCF2OLs57juUg", "T83", "DMaEshMk8cfihQw150z6d7U8VPkriS4i"};
    public static final String A0I;
    public MediaViewVideoRenderer A00;
    public VideoAutoplayBehavior A01;
    public dL A03;
    public InterfaceC0319Um A04;
    public 64 A05;
    public boolean A06;
    public boolean A07;
    public NativeAd A08;
    public final DN A0D = new 6e(this);
    public final DP A0C = new 6d(this);
    public final DR A0B = new 6b(this);
    public final DK A0E = new 6a(this);
    public final DX A09 = new 6V(this);
    public final DE A0F = new 6U(this);
    public final DV A0A = new 6T(this);
    public R8 A02 = new R8();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0G = new byte[]{31, 56, 32, 55, 58, 63, 50, 118, 0, 63, 51, 33, 118, 53, 57, 56, 37, 34, 36, 35, 53, 34, 57, 36, 118, 38, 55, 36, 55, 59, 37, 118, 34, 47, 38, 51, 120, 126, 72, 72, 70, 68, 67, 74, 13, 64, 88, 94, 89, 13, 79, 72, 13, 93, 95, 72, 78, 72, 73, 72, 73, 13, 79, 84, 13, 76, 13, 78, 76, 65, 65, 13, 89, 66, 13, 72, 67, 74, 76, 74, 72, 126, 72, 72, 70, 1, 13, 76, 67, 73, 13, 75, 66, 65, 65, 66, 90, 72, 73, 13, 79, 84, 13, 76, 13, 78, 76, 65, 65, 13, 89, 66, 13, 73, 68, 94, 72, 67, 74, 76, 74, 72, 126, 72, 72, 70, 3, 38, 43, 49, 39, 44, 37, 35, 37, 39, 17, 39, 39, 41, 98, 33, 35, 46, 46, 39, 38, 98, 53, 43, 54, 42, 45, 55, 54, 98, 39, 44, 37, 35, 37, 39, 17, 39, 39, 41, 108, 108, 103, 110, 104, 110, 108, 90, 108, 108, 98, 41, 106, 104, 101, 101, 108, 109, 41, 126, 96, 125, 97, 102, 124, 125, 41, 109, 96, 122, 108, 103, 110, 104, 110, 108, 90, 108, 108, 98, 39};
    }

    static {
        A02();
        A0I = MediaViewVideoRenderer.class.getSimpleName();
    }

    public final void A03() {
        this.A00.pause(false);
        this.A05.setClientToken(null);
        this.A05.setVideoMPD(null);
        this.A05.setVideoURI(null);
        this.A05.setVideoCTA(null);
        this.A05.setNativeAd(null);
        this.A01 = VideoAutoplayBehavior.DEFAULT;
        if (this.A08 != null) {
            C0207Qc.A0L(this.A08.getInternalNativeAd()).A1f(false, false);
        }
        this.A08 = null;
        if (this.A04 != null) {
            InterfaceC0319Um interfaceC0319Um = this.A04;
            if (A0H[6].length() != 3) {
                throw new RuntimeException();
            }
            A0H[6] = "qaG";
            interfaceC0319Um.AJn();
        }
    }

    public final void A04(NativeAd nativeAd) {
        this.A08 = nativeAd;
        dL dLVarA12 = ((C0207Qc) nativeAd.getInternalNativeAd()).A12();
        dL adObjectContext = this.A03;
        adObjectContext.A0L(dLVarA12);
        RK rk = (RK) nativeAd.getNativeAdApi();
        this.A05.setClientToken(C0207Qc.A0L(nativeAd.getInternalNativeAd()).A1C());
        this.A05.setVideoMPD(rk.A01());
        this.A05.setVideoURI(rk.A02());
        iN iNVarA0z = C0207Qc.A0L(nativeAd.getInternalNativeAd()).A0z();
        if (iNVarA0z != null) {
            this.A05.setVideoProgressReportIntervalMs(iNVarA0z.A0B());
        }
        this.A05.setVideoCTA(nativeAd.getAdCallToAction());
        this.A05.setNativeAd(nativeAd);
        this.A01 = rk.getVideoAutoplayBehavior();
        if (this.A04 != null) {
            this.A04.AIp(nativeAd);
        }
    }

    public final void A05(US us) {
        this.A05.setAdEventManager(us);
    }

    public final void A06(InterfaceC0319Um interfaceC0319Um) {
        this.A04 = interfaceC0319Um;
    }

    public final void A07(Y1 y1) {
        this.A05.setListener(y1);
    }

    public final void destroy() {
        this.A05.A0Z();
    }

    public final void disengageSeek(VideoStartReason videoStartReason) {
        if (!this.A06) {
            if (AdInternalSettings.isDebugBuild()) {
                String str = A0I;
                String strA01 = A01(127, 40, 65);
                if (A0H[6].length() != 3) {
                    throw new RuntimeException();
                }
                String[] strArr = A0H;
                strArr[0] = "GDpgiWeynUT3r";
                strArr[4] = "Fcrjr5dO1W";
                Log.w(str, strA01);
                return;
            }
            return;
        }
        this.A06 = false;
        if (this.A07) {
            this.A05.A0h(XL.A00(videoStartReason), 3);
        }
        this.A00.onSeekDisengaged();
    }

    public final void engageSeek() {
        if (this.A06) {
            if (AdInternalSettings.isDebugBuild()) {
                Log.w(A0I, A01(167, 40, 10));
            }
        } else {
            this.A06 = true;
            this.A07 = eU.A0A.equals(this.A05.getState());
            this.A05.A0l(false, 1);
            this.A00.onSeekEngaged();
        }
    }

    public final AdComponentViewApi getAdComponentViewApi() {
        return this.A02;
    }

    public final int getCurrentTimeMs() {
        return this.A05.getCurrentPositionInMillis();
    }

    public final int getDuration() {
        return this.A05.getDuration();
    }

    public final View getVideoView() {
        return this.A05.getVideoView();
    }

    public final float getVolume() {
        return this.A05.getVolume();
    }

    public final void initialize(AdViewConstructorParams adViewConstructorParams, MediaViewVideoRenderer mediaViewVideoRenderer) {
        dL dLVarA03;
        this.A00 = mediaViewVideoRenderer;
        Context context = adViewConstructorParams.getContext();
        if (context instanceof dL) {
            dLVarA03 = (dL) context;
        } else {
            dLVarA03 = RB.A03(context);
        }
        this.A03 = dLVarA03;
        switch (adViewConstructorParams.getInitializationType()) {
            case 0:
                this.A05 = new 64(dLVarA03);
                break;
            case 1:
                this.A05 = new 64(dLVarA03, adViewConstructorParams.getAttributeSet());
                break;
            case 2:
                this.A05 = new 64(dLVarA03, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleAttr());
                break;
            case 3:
                this.A05 = new 64(dLVarA03, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleRes());
                break;
            default:
                throw new IllegalArgumentException(A01(0, 37, 85));
        }
        this.A05.setEnableBackgroundVideo(mediaViewVideoRenderer.shouldAllowBackgroundPlayback());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.A05.setLayoutParams(layoutParams);
        this.A02.addView(this.A05, -1, layoutParams);
        EnumC0372Wq.A04(this.A05, EnumC0372Wq.A0B);
        this.A05.getEventBus().A03(this.A0D, this.A0C, this.A0B, this.A0E, this.A09, this.A0F, this.A0A);
    }

    public final void pause(boolean z) {
        this.A05.A0l(z, 2);
    }

    public final void play(VideoStartReason videoStartReason) {
        this.A05.A0h(XL.A00(videoStartReason), 2);
    }

    public final void seekTo(int i) {
        if (!this.A06) {
            boolean zIsDebugBuild = AdInternalSettings.isDebugBuild();
            String[] strArr = A0H;
            if (strArr[0].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            A0H[1] = "0wh1LQIbECU2tB2xLmMlqLa216eizCy3";
            if (zIsDebugBuild) {
                Log.w(A0I, A01(37, 90, 46));
                return;
            }
            return;
        }
        this.A05.A0d(i);
    }

    public final void setVolume(float f) {
        this.A05.setVolume(f);
    }

    public final boolean shouldAutoplay() {
        if (this.A05 == null || this.A05.getState() == eU.A06) {
            return false;
        }
        return this.A01 == VideoAutoplayBehavior.ON || this.A01 == VideoAutoplayBehavior.DEFAULT;
    }
}
