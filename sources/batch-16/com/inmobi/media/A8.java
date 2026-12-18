package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.internal.ads.zzbch$zzq;
import com.iab.omid.library.inmobi.adsession.media.Position;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class A8 extends t7 {
    public final String U;
    public final String V;
    public final f5 W;
    public final String X;
    public final String Y;
    public WeakReference Z;
    public final z8 a0;
    public final y8 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A8(Context context, byte b, P7 p7, String str, Set set, AdConfig adConfig, long j, boolean z, String str2, Z2 z2, u6 u6Var, f5 f5Var) {
        super(context, b, p7, str, set, adConfig, j, z, str2, z2, u6Var, f5Var);
        wh.p.g(context, "context");
        wh.p.g(p7, "dataModel");
        wh.p.g(str, "impressionId");
        wh.p.g(adConfig, "adConfig");
        wh.p.g(str2, "creativeId");
        this.U = str;
        this.V = str2;
        this.W = f5Var;
        this.X = A8.class.getSimpleName();
        this.Y = "InMobi";
        this.a0 = new z8(this);
        this.b0 = new y8(this);
    }

    public final void a(View view, boolean z) {
        L8 l8 = (L8) view.findViewById(Integer.MAX_VALUE);
        if (l8 != null) {
            Object tag = l8.getTag();
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            if (c8 != null) {
                new Handler(Looper.getMainLooper()).post(new z6.b(c8, z, this, l8));
            }
        }
    }

    public final void b(View view) {
        if (((t7) this).r || ((t7) this).t || !(view instanceof L8)) {
            return;
        }
        ((t7) this).r = true;
        Z2 z2 = ((t7) this).h;
        if (z2 != null) {
            z2.a();
        }
        Object tag = ((L8) view).getTag();
        if (tag instanceof C8) {
            wh.p.f(this.X, "TAG");
            C8 c8 = (C8) tag;
            Object obj = c8.t.get("didImpressionFire");
            if (wh.p.b(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
                return;
            }
            ArrayList<u8> arrayList = c8.s;
            HashMap mapJ = j(c8);
            List list = null;
            for (u8 u8Var : arrayList) {
                if (wh.p.b("VideoImpression", u8Var.b)) {
                    if (fi.y.O(u8Var.d, "http", false, 2, null)) {
                        D7.a(u8Var, mapJ, (l7) null, this.W);
                    }
                    HashMap map = u8Var.e;
                    Object obj2 = map != null ? map.get("referencedEvents") : null;
                    list = obj2 instanceof List ? (List) obj2 : null;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            c8.a((String) it.next(), mapJ, (l7) null, this.W);
                        }
                    }
                }
            }
            if (list == null || list.isEmpty()) {
                c8.a("start", mapJ, (l7) null, this.W);
                c8.a("Impression", mapJ, ((t7) this).O, this.W);
            }
            H7 h7 = ((t7) this).b.e;
            if (h7 != null) {
                h7.a("Impression", j(c8), ((t7) this).O, this.W);
            }
            c8.t.put("didImpressionFire", Boolean.TRUE);
            ld ldVar = ((t7) this).p;
            if (ldVar != null) {
                ldVar.a((byte) 0);
            }
            O0 o0 = ((t7) this).w;
            if (o0 != null) {
                o0.f();
            }
        }
    }

    public final void c(D7 d7) {
        wh.p.g(d7, "asset");
        byte b = d7.k;
        if (b != 0) {
            if (b == 2) {
                try {
                    if (1 != ((t7) this).a) {
                        O0 o0 = ((t7) this).w;
                        if (o0 != null) {
                            o0.h();
                        }
                        r();
                        return;
                    }
                    super.c(d7);
                    if (wh.p.b("VIDEO", d7.c)) {
                        View videoContainerView = getVideoContainerView();
                        M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                        if (m8 != null) {
                            m8.getVideoView().c();
                            m8.getVideoView().j();
                        }
                        r();
                        return;
                    }
                    f5 f5Var = this.W;
                    if (f5Var != null) {
                        String str = this.X;
                        wh.p.f(str, "TAG");
                        ((g5) f5Var).b(str, "Action 2 not valid for asset of type: " + d7.c);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    f5 f5Var2 = this.W;
                    if (f5Var2 != null) {
                        String str2 = this.X;
                        StringBuilder sbA = j6.a(str2, "TAG", "Action 2 not valid for asset of type: ");
                        sbA.append(d7.c);
                        ((g5) f5Var2).b(str2, sbA.toString());
                    }
                    w5 w5Var = w5.a;
                    w5.d.a(c5.a(e, "event"));
                    return;
                }
            }
            if (b == 3) {
                try {
                    if (!wh.p.b("VIDEO", d7.c)) {
                        f5 f5Var3 = this.W;
                        if (f5Var3 != null) {
                            String str3 = this.X;
                            wh.p.f(str3, "TAG");
                            ((g5) f5Var3).b(str3, "Action 3 not valid for asset of type: " + d7.c);
                            return;
                        }
                        return;
                    }
                    Ya ya = ((t7) this).H;
                    if (ya != null) {
                        f5 f5Var4 = ya.i;
                        if (f5Var4 != null) {
                            String str4 = Ya.P0;
                            wh.p.f(str4, "TAG");
                            ((g5) f5Var4).a(str4, "replayToInterActive");
                        }
                        ya.b("window.imraid.broadcastEvent('replay');");
                    }
                    View viewG = g();
                    if (viewG != null) {
                        t8 t8VarA = t7.a(viewG);
                        if (t8VarA != null) {
                            t8VarA.d();
                        }
                        ViewParent parent = viewG.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(viewG);
                        }
                    }
                    View videoContainerView2 = getVideoContainerView();
                    M8 m9 = videoContainerView2 instanceof M8 ? (M8) videoContainerView2 : null;
                    if (m9 != null) {
                        m9.getVideoView().k();
                        m9.getVideoView().start();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    f5 f5Var5 = this.W;
                    if (f5Var5 != null) {
                        String str5 = this.X;
                        ((g5) f5Var5).b(str5, Ed.a(e2, j6.a(str5, "TAG", "Encountered unexpected error in handling replay action on video: ")));
                    }
                    I6.a((byte) 2, this.Y, "SDK encountered unexpected error in replaying video");
                    w5 w5Var2 = w5.a;
                    w5.d.a(c5.a(e2, "event"));
                    return;
                }
            }
            if (b == 1) {
                super.c(d7);
                return;
            }
            if (b == 4) {
                try {
                    if (((t7) this).a != 0) {
                        f5 f5Var6 = this.W;
                        if (f5Var6 != null) {
                            String str6 = this.X;
                            wh.p.f(str6, "TAG");
                            ((g5) f5Var6).b(str6, "Invalid action! Online inline videos can be expanded to fullscreen!");
                            return;
                        }
                        return;
                    }
                    View videoContainerView3 = getVideoContainerView();
                    M8 m10 = videoContainerView3 instanceof M8 ? (M8) videoContainerView3 : null;
                    if (m10 != null) {
                        L8 videoView = m10.getVideoView();
                        Object tag = videoView.getTag();
                        C8 c8 = tag instanceof C8 ? (C8) tag : null;
                        if (videoView.getState() == 1 || c8 == null) {
                            return;
                        }
                        try {
                            a(c8, videoView);
                            return;
                        } catch (Exception e3) {
                            f5 f5Var7 = this.W;
                            if (f5Var7 != null) {
                                String str7 = this.X;
                                wh.p.f(str7, "TAG");
                                ((g5) f5Var7).b(str7, "SDK encountered unexpected error in handling the onVideoRequestedFullScreen event; " + e3.getMessage());
                            }
                            w5 w5Var3 = w5.a;
                            d2 d2Var = new d2(e3);
                            wh.p.g(d2Var, "event");
                            w5.d.a(d2Var);
                            return;
                        }
                    }
                    return;
                } catch (Exception e4) {
                    f5 f5Var8 = this.W;
                    if (f5Var8 != null) {
                        String str8 = this.X;
                        ((g5) f5Var8).b(str8, Ed.a(e4, j6.a(str8, "TAG", "Encountered unexpected error in handling fullscreen action on video: ")));
                    }
                    I6.a((byte) 2, this.Y, "SDK encountered unexpected error in expanding video to fullscreen");
                    w5 w5Var4 = w5.a;
                    w5.d.a(c5.a(e4, "event"));
                    return;
                }
            }
            if (b == 5) {
                try {
                    View videoContainerView4 = getVideoContainerView();
                    M8 m11 = videoContainerView4 instanceof M8 ? (M8) videoContainerView4 : null;
                    if (m11 != null) {
                        Object tag2 = m11.getVideoView().getTag();
                        C8 c9 = tag2 instanceof C8 ? (C8) tag2 : null;
                        if (c9 != null) {
                            HashMap map = c9.t;
                            Boolean bool = Boolean.TRUE;
                            map.put("shouldAutoPlay", bool);
                            D7 d8 = c9.w;
                            if (d8 != null) {
                                d8.t.put("shouldAutoPlay", bool);
                            }
                        }
                        m11.getVideoView().start();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    f5 f5Var9 = this.W;
                    if (f5Var9 != null) {
                        String str9 = this.X;
                        ((g5) f5Var9).b(str9, Ed.a(e5, j6.a(str9, "TAG", "Encountered unexpected error in handling play action on video: ")));
                    }
                    I6.a((byte) 2, this.Y, "SDK encountered unexpected error in playing video");
                    w5 w5Var5 = w5.a;
                    w5.d.a(c5.a(e5, "event"));
                    return;
                }
            }
            try {
                if (1 != ((t7) this).a) {
                    O0 o1 = ((t7) this).w;
                    if (o1 != null) {
                        o1.h();
                    }
                    r();
                    return;
                }
                super.c(d7);
                if (wh.p.b("VIDEO", d7.c)) {
                    View videoContainerView5 = getVideoContainerView();
                    M8 m12 = videoContainerView5 instanceof M8 ? (M8) videoContainerView5 : null;
                    if (m12 != null) {
                        m12.getVideoView().c();
                        m12.getVideoView().j();
                    }
                    r();
                    return;
                }
                f5 f5Var10 = this.W;
                if (f5Var10 != null) {
                    String str10 = this.X;
                    wh.p.f(str10, "TAG");
                    ((g5) f5Var10).b(str10, "Action 2 not valid for asset of type: " + d7.c);
                }
            } catch (Exception e6) {
                f5 f5Var11 = this.W;
                if (f5Var11 != null) {
                    String str11 = this.X;
                    StringBuilder sbA2 = j6.a(str11, "TAG", "Action 2 not valid for asset of type: ");
                    sbA2.append(d7.c);
                    ((g5) f5Var11).b(str11, sbA2.toString());
                }
                w5 w5Var6 = w5.a;
                w5.d.a(c5.a(e6, "event"));
            }
        }
    }

    public final rd i() {
        return this.b0;
    }

    public final void d(C8 c8) {
        wh.p.g(c8, "videoAsset");
        f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            StringBuilder sbA = j6.a(str, "TAG", "Firing Q4 beacons for completion at ");
            sbA.append(c8.D);
            ((g5) f5Var).c(str, sbA.toString());
        }
        c8.t.put("didQ4Fire", Boolean.TRUE);
        c8.a("complete", j(c8), (l7) null, this.W);
        ld ldVar = ((t7) this).p;
        if (ldVar != null) {
            ldVar.a((byte) 12);
        }
        f5 f5Var2 = this.W;
        if (f5Var2 != null) {
            String str2 = this.X;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).c(str2, "onVideoQuartileEvent(Q4)");
        }
    }

    public final void e(C8 c8) {
        wh.p.g(c8, "videoAsset");
        if (((t7) this).t) {
            return;
        }
        c8.t.put("lastMediaVolume", 0);
        c8.a("mute", j(c8), (l7) null, this.W);
        f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onVideoMuted");
        }
        ld ldVar = ((t7) this).p;
        if (ldVar != null) {
            ldVar.a((byte) 13);
        }
    }

    public final void f(C8 c8) {
        wh.p.g(c8, "videoAsset");
        if (((t7) this).t) {
            return;
        }
        t8 t8VarA = t7.a(g());
        if (t8VarA != null) {
            t8VarA.b();
        }
        c8.a("pause", j(c8), (l7) null, this.W);
        f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onVideoPaused");
        }
        ld ldVar = ((t7) this).p;
        if (ldVar != null) {
            ldVar.a((byte) 7);
        }
    }

    public final void g(C8 c8) {
        wh.p.g(c8, "videoAsset");
        if (((t7) this).t) {
            return;
        }
        f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onVideoPlayed");
        }
        if (((t7) this).a == 0) {
            Object obj = c8.t.get("currentMediaVolume");
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 0;
            Object obj2 = c8.t.get("lastMediaVolume");
            Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            if (iIntValue > 0 && iIntValue2 == 0) {
                i(c8);
            }
            Object obj3 = c8.t.get("currentMediaVolume");
            Integer num3 = obj3 instanceof Integer ? (Integer) obj3 : null;
            int iIntValue3 = num3 != null ? num3.intValue() : 0;
            Object obj4 = c8.t.get("lastMediaVolume");
            Integer num4 = obj4 instanceof Integer ? (Integer) obj4 : null;
            int iIntValue4 = num4 != null ? num4.intValue() : 0;
            if (iIntValue3 == 0 && iIntValue4 > 0) {
                e(c8);
            }
        }
        Object obj5 = c8.t.get("didStartPlaying");
        if (wh.p.b(obj5 instanceof Boolean ? (Boolean) obj5 : null, Boolean.FALSE)) {
            c8.t.put("didStartPlaying", Boolean.TRUE);
            md viewableAd = getViewableAd();
            if (viewableAd != null) {
                viewableAd.a((byte) 6);
            }
        }
    }

    public final String getCreativeId() {
        return this.V;
    }

    public final w getFullScreenEventsListener() {
        return this.a0;
    }

    public final String getImpressionId() {
        return this.U;
    }

    public final View getVideoContainerView() {
        WeakReference weakReference = this.Z;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public final void h(C8 c8) {
        wh.p.g(c8, "videoAsset");
        if (((t7) this).t) {
            return;
        }
        t8 t8VarA = t7.a(g());
        if (t8VarA != null) {
            t8VarA.c();
        }
        c8.a("resume", j(c8), (l7) null, this.W);
        f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onVideoResumed");
        }
        ld ldVar = ((t7) this).p;
        if (ldVar != null) {
            ldVar.a((byte) 8);
        }
    }

    public final void i(C8 c8) {
        wh.p.g(c8, "videoAsset");
        if (((t7) this).t) {
            return;
        }
        c8.t.put("lastMediaVolume", 15);
        c8.a("unmute", j(c8), (l7) null, this.W);
        f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onVideoUnMuted");
        }
        ld ldVar = ((t7) this).p;
        if (ldVar != null) {
            ldVar.a((byte) 14);
        }
    }

    public final HashMap j(C8 c8) {
        String strB;
        L8 videoView;
        H7 h7 = c8.r;
        if (!(h7 instanceof H7)) {
            h7 = null;
        }
        HashMap map = new HashMap();
        WeakReference weakReference = this.Z;
        View view = weakReference != null ? (View) weakReference.get() : null;
        M8 m8 = view instanceof M8 ? (M8) view : null;
        if (m8 != null && (videoView = m8.getVideoView()) != null) {
        }
        map.put("[ERRORCODE]", "405");
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        int iNextInt = 0;
        while (iNextInt == 0) {
            iNextInt = (secureRandom.nextInt() & Integer.MAX_VALUE) % 10;
        }
        sb.append(iNextInt);
        for (int i = 1; i < 8; i++) {
            sb.append((secureRandom.nextInt() & Integer.MAX_VALUE) % 10);
        }
        String string = sb.toString();
        wh.p.f(string, "toString(...)");
        map.put("[CACHEBUSTING]", string);
        kd kdVarD = c8.d();
        if (kdVarD != null && (strB = ((jd) kdVarD).b()) != null) {
        }
        map.put("$TS", String.valueOf(System.currentTimeMillis()));
        Object obj = c8.t.get("seekPosition");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 0;
        wh.v vVar = wh.v.a;
        Locale locale = Locale.US;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = iIntValue;
        String str = String.format(locale, "%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j))), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j))), Long.valueOf(j - (timeUnit.toSeconds(j) * ((long) zzbch$zzq.zzf)))}, 4));
        wh.p.f(str, "format(locale, format, *args)");
        map.put("[CONTENTPLAYHEAD]", str);
        if (h7 != null) {
        }
        Object map2 = ((t7) this).b.t;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map.putAll(map2);
        return map;
    }

    public final boolean k() {
        return ((t7) this).a == 0 && f() != null;
    }

    public final boolean n() {
        return !((t7) this).A;
    }

    public final void r() {
        Z2 z2 = ((t7) this).h;
        if (z2 != null) {
            if (!z2.g.get()) {
                z2.d.h = 1;
                wh.p.d(z2.c);
            }
            ((t7) this).h.b();
        }
        ld ldVar = ((t7) this).p;
        if (ldVar != null) {
            ldVar.a((byte) 15);
        }
    }

    public final md getViewableAd() {
        z9 z9Var;
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        boolean zBooleanValue2;
        VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia;
        Context contextJ = j();
        if (((t7) this).p == null && contextJ != null) {
            f5 f5Var = ((t7) this).j;
            if (f5Var != null) {
                String str = ((t7) this).m;
                wh.p.f(str, "TAG");
                ((g5) f5Var).c(str, "fireLoadedAndServedBeacons");
            }
            H7 h7 = ((t7) this).b.e;
            if (h7 != null) {
                HashMap mapA = a(h7);
                a((byte) 1, mapA);
                a((byte) 2, mapA);
            }
            ((t7) this).p = new s5(this, new pd(this, this.W), this.W);
            Set<Hc> set = ((t7) this).d;
            if (set != null) {
                for (Hc hc : set) {
                    try {
                        if (hc.a == 3) {
                            Object obj = hc.b.get("omidAdSession");
                            Integer num = null;
                            if (obj instanceof z9) {
                                z9Var = (z9) obj;
                            } else {
                                z9Var = null;
                            }
                            Object obj2 = hc.b.get("videoAutoPlay");
                            if (obj2 instanceof Boolean) {
                                bool = (Boolean) obj2;
                            } else {
                                bool = null;
                            }
                            int iIntValue = 0;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            Object obj3 = hc.b.get("videoSkippable");
                            if (obj3 instanceof Boolean) {
                                bool2 = (Boolean) obj3;
                            } else {
                                bool2 = null;
                            }
                            if (bool2 != null) {
                                zBooleanValue2 = bool2.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            Object obj4 = hc.b.get("videoSkipOffset");
                            if (obj4 instanceof Integer) {
                                num = (Integer) obj4;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            if (zBooleanValue2) {
                                vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForSkippableMedia(iIntValue, zBooleanValue, Position.STANDALONE);
                            } else {
                                vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(zBooleanValue, Position.STANDALONE);
                            }
                            VastProperties vastProperties = vastPropertiesCreateVastPropertiesForNonSkippableMedia;
                            ld ldVar = ((t7) this).p;
                            if (z9Var != null && ldVar != null) {
                                wh.p.d(vastProperties);
                                ((t7) this).p = new F9(contextJ, ldVar, this, z9Var, vastProperties, this.W);
                            } else {
                                f5 f5Var2 = this.W;
                                if (f5Var2 != null) {
                                    String str2 = this.X;
                                    wh.p.f(str2, "TAG");
                                    ((g5) f5Var2).b(str2, "Did not find a OMID video ad session; the OMID decorator will not be applied.");
                                }
                            }
                        }
                    } catch (Exception e) {
                        f5 f5Var3 = this.W;
                        if (f5Var3 != null) {
                            String str3 = this.X;
                            ((g5) f5Var3).b(str3, Ed.a(e, j6.a(str3, "TAG", "Exception occurred while creating the video viewable ad : ")));
                        }
                        w5 w5Var = w5.a;
                        w5.d.a(c5.a(e, "event"));
                    }
                }
            }
        }
        return ((t7) this).p;
    }

    public final void l() {
        M8 m8;
        super.l();
        View videoContainerView = getVideoContainerView();
        if (videoContainerView instanceof M8) {
            m8 = (M8) videoContainerView;
        } else {
            m8 = null;
        }
        if (m8 != null) {
            L8 videoView = m8.getVideoView();
            if (((t7) this).a == 0 && !k() && videoView.getVideoVolume() > 0) {
                videoView.setLastVolume(-2);
                a(true);
            }
            videoView.pause();
        }
    }

    public static final void a(C8 c8, boolean z, A8 a8, L8 l8) {
        int videoVolume;
        int lastVolume;
        int videoVolume2;
        int lastVolume2;
        int videoVolume3;
        wh.p.g(a8, "this$0");
        c8.t.put("visible", Boolean.valueOf(z));
        if (z && !((t7) a8).u) {
            c8.t.put("lastVisibleTimestamp", Long.valueOf(SystemClock.uptimeMillis()));
            if (l8.getPauseScheduled() && l8.getMediaPlayer() != null) {
                if (c8.c()) {
                    l8.k();
                } else {
                    l8.c();
                }
            }
            Handler handler = l8.s;
            if (handler != null) {
                handler.removeMessages(0);
            }
            l8.t = false;
            wh.p.d(l8);
            if (((t7) a8).a == 0 && !a8.k() && (videoVolume3 = l8.getVideoVolume()) != l8.getLastVolume() && l8.isPlaying()) {
                a8.a(videoVolume3 <= 0);
                l8.setLastVolume(videoVolume3);
            }
            if (((t7) a8).a == 0 && !a8.k() && !c8.B && !l8.isPlaying() && l8.getState() == 5 && (videoVolume2 = l8.getVideoVolume()) != (lastVolume2 = l8.getLastVolume()) && lastVolume2 > 0) {
                a8.a(true);
                l8.setLastVolume(videoVolume2);
            }
            if (1 == l8.getState()) {
                g8 mediaPlayer = l8.getMediaPlayer();
                if (mediaPlayer == null) {
                    return;
                }
                mediaPlayer.b = 3;
                return;
            }
            if (2 == l8.getState() || 4 == l8.getState() || (5 == l8.getState() && c8.B)) {
                l8.start();
                return;
            }
            return;
        }
        wh.p.d(l8);
        if (((t7) a8).a == 0 && !a8.k() && !((t7) a8).u && (videoVolume = l8.getVideoVolume()) != (lastVolume = l8.getLastVolume()) && lastVolume > 0) {
            a8.a(true);
            l8.setLastVolume(videoVolume);
        }
        l8.a(c8.E);
    }

    public final void b(C8 c8, L8 l8) {
        wh.p.g(c8, "videoAsset");
        wh.p.g(l8, "videoView");
        f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onVideoViewCreated");
        }
        l8.setIsLockScreen(((t7) this).D);
        ViewParent parent = l8.getParent();
        M8 m8 = parent instanceof M8 ? (M8) parent : null;
        if (m8 != null) {
            this.Z = new WeakReference(m8);
            E8 mediaController = m8.getVideoView().getMediaController();
            if (mediaController != null) {
                mediaController.setVideoAd(this);
            }
        }
    }

    public final void b() {
        L8 videoView;
        if (((t7) this).t) {
            return;
        }
        View videoContainerView = getVideoContainerView();
        M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
        if (m8 != null && (videoView = m8.getVideoView()) != null) {
            videoView.g();
        }
        super.b();
    }

    public final void a(boolean z) {
        O0 o0;
        if (((t7) this).a != 0 || k() || (o0 = ((t7) this).w) == null) {
            return;
        }
        f5 f5Var = o0.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).a(strE, "onAudioStateChanged");
        }
        if (o0.a.Z()) {
            return;
        }
        E0 e0 = (E0) o0.b.get();
        if (e0 != null) {
            e0.a(z);
            return;
        }
        f5 f5Var2 = o0.a.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).b("InMobi", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void b(C8 c8) {
        HashMap map;
        wh.p.g(c8, "videoAsset");
        if (((t7) this).t) {
            return;
        }
        Object obj = c8.t.get("didRequestFullScreen");
        if (wh.p.b(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
            HashMap map2 = c8.t;
            Boolean bool = Boolean.FALSE;
            map2.put("didRequestFullScreen", bool);
            D7 d7 = c8.w;
            if (d7 != null && (map = d7.t) != null) {
                map.put("didRequestFullScreen", bool);
            }
            a();
            c8.t.put("isFullScreen", bool);
        }
    }

    public final void a(C8 c8, int i) {
        wh.p.g(c8, "videoAsset");
        if (((t7) this).t) {
            return;
        }
        f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            ((g5) f5Var).a(str, x8.a(str, "TAG", "Moat onVideoError + ", i));
        }
        c8.a("error", j(c8), (l7) null, this.W);
        f5 f5Var2 = this.W;
        if (f5Var2 != null) {
            String str2 = this.X;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).c(str2, "onVideoError");
        }
        ld ldVar = ((t7) this).p;
        if (ldVar != null) {
            ldVar.a((byte) 17);
        }
    }

    public final void a(C8 c8, L8 l8) {
        if (((t7) this).t || ((t7) this).x.get() == null) {
            return;
        }
        Object obj = c8.t.get("didRequestFullScreen");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null ? bool.booleanValue() : false) {
            return;
        }
        HashMap map = c8.t;
        Boolean bool2 = Boolean.TRUE;
        map.put("didRequestFullScreen", bool2);
        map.put("seekPosition", Integer.valueOf(l8.getCurrentPosition()));
        map.put("lastMediaVolume", Integer.valueOf(l8.getVolume()));
        g8 mediaPlayer = l8.getMediaPlayer();
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            g8 mediaPlayer2 = l8.getMediaPlayer();
            if (mediaPlayer2 != null) {
                mediaPlayer2.pause();
            }
            l8.getAudioFocusManager$media_release().a();
        }
        g8 mediaPlayer3 = l8.getMediaPlayer();
        if (mediaPlayer3 != null) {
            mediaPlayer3.a = 4;
        }
        c8.t.put("isFullScreen", bool2);
        HashMap map2 = c8.t;
        g8 mediaPlayer4 = l8.getMediaPlayer();
        map2.put("seekPosition", Integer.valueOf(mediaPlayer4 != null ? mediaPlayer4.getCurrentPosition() : 0));
        f5 f5Var = ((t7) this).j;
        if (f5Var != null) {
            String str = ((t7) this).m;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "launchFullscreen");
        }
        t7 t7VarC = t7.c(this);
        if (t7VarC == null) {
            return;
        }
        O0 o0 = t7VarC.w;
        if (o0 != null) {
            o0.e();
        }
        A a = ((t7) this).M;
        int iHashCode = hashCode();
        m7 m7Var = new m7(this, t7VarC);
        a.getClass();
        A.a(iHashCode, m7Var);
    }

    public final void c(C8 c8) {
        wh.p.g(c8, "videoAsset");
        f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "Video completed; rewards, if any, will be unlocked and end-card displayed");
        }
        Object obj = c8.t.get("didSignalVideoCompleted");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        Z2 z2 = ((t7) this).h;
        if (z2 != null) {
            if (!z2.g.get()) {
                z2.d.i = 1;
                wh.p.d(z2.c);
            }
            ((t7) this).h.b();
        }
        if (wh.p.b(bool, Boolean.TRUE)) {
            f5 f5Var2 = this.W;
            if (f5Var2 != null) {
                String str2 = this.X;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).c(str2, "Ignoring callback onAdRewardsUnlocked(), as it is only fired after first time video is played.");
            }
        } else {
            q();
            O0 o0 = ((t7) this).w;
            if (o0 != null) {
                f5 f5Var3 = o0.a.j;
                if (f5Var3 != null) {
                    String strE = Q0.e();
                    wh.p.f(strE, "<get-TAG>(...)");
                    ((g5) f5Var3).a(strE, "onMediaPlaybackComplete");
                }
                if (!o0.a.Z()) {
                    E0 e0 = (E0) o0.b.get();
                    if (e0 != null) {
                        e0.f();
                    } else {
                        f5 f5Var4 = o0.a.j;
                        if (f5Var4 != null) {
                            ((g5) f5Var4).b("InMobi", "Listener was garbage collected.Unable to give callback");
                        }
                    }
                }
            }
        }
        if (1 == ((t7) this).a) {
            b((D7) c8);
        }
    }
}
