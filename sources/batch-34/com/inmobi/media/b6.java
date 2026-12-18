package com.inmobi.media;

import android.app.Activity;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.widget.RelativeLayout;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b6 extends P {
    public final WeakReference e;
    public final InterfaceC0038x f;
    public final RelativeLayout g;
    public boolean h;
    public boolean i;
    public L8 j;

    public static final void a(b6 b6Var, C8 c8) {
        wh.p.g(b6Var, "this$0");
        if (b6Var.f.getPlacementType() == 1) {
            Object obj = ((D7) c8).t.get("didCompleteQ4");
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                return;
            }
        }
        L8 l8 = b6Var.j;
        if (l8 != null) {
            l8.start();
        }
    }

    @Override // com.inmobi.media.P
    public final void d() {
        this.h = true;
        L8 l8 = this.j;
        if (l8 != null) {
            l8.pause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(WeakReference weakReference, InterfaceC0038x interfaceC0038x, RelativeLayout relativeLayout) {
        super(relativeLayout);
        wh.p.g(weakReference, "activityRef");
        wh.p.g(interfaceC0038x, "adContainer");
        wh.p.g(relativeLayout, "adBackgroundView");
        this.e = weakReference;
        this.f = interfaceC0038x;
        this.g = relativeLayout;
    }

    @Override // com.inmobi.media.P
    public final void b() {
        L8 l8;
        Activity activity = (Activity) this.e.get();
        if (!(activity instanceof InMobiAdActivity) ? false : ((InMobiAdActivity) activity).e) {
            InterfaceC0038x interfaceC0038x = this.f;
            if (interfaceC0038x instanceof A8) {
                View videoContainerView = ((A8) interfaceC0038x).getVideoContainerView();
                M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                if (m8 != null) {
                    Object tag = m8.getVideoView().getTag();
                    wh.p.e(tag, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                    a((C8) tag);
                }
            } else if (interfaceC0038x instanceof t7) {
                a((C8) null);
            }
        } else {
            InterfaceC0038x interfaceC0038x2 = this.f;
            if (interfaceC0038x2 instanceof A8) {
                L8 l9 = this.j;
                Object tag2 = l9 != null ? l9.getTag() : null;
                C8 c8 = tag2 instanceof C8 ? (C8) tag2 : null;
                if (c8 != null) {
                    if (1 == ((t7) interfaceC0038x2).a && (l8 = this.j) != null) {
                        l8.f();
                    }
                    a(c8);
                }
            } else if (interfaceC0038x2 instanceof t7) {
                a((C8) null);
            }
            SparseArray sparseArray = InMobiAdActivity.k;
            InterfaceC0038x interfaceC0038x3 = this.f;
            wh.p.g(interfaceC0038x3, "container");
            InMobiAdActivity.k.remove(interfaceC0038x3.hashCode());
        }
        this.f.b();
    }

    @Override // com.inmobi.media.P
    public final void c() {
        InterfaceC0038x interfaceC0038x = this.f;
        if (interfaceC0038x instanceof A8) {
            L8 l8 = this.j;
            Object tag = l8 != null ? l8.getTag() : null;
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            if (c8 != null && this.h) {
                new Handler(Looper.getMainLooper()).postDelayed(new z6.n4(this, c8), 50L);
            }
            try {
                if (!this.i) {
                    this.i = true;
                    InterfaceC0037w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                    if (fullScreenEventsListener != null) {
                        fullScreenEventsListener.a(c8);
                    }
                }
            } catch (Exception e) {
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
            }
        } else if (interfaceC0038x instanceof t7) {
            try {
                if (!this.i) {
                    this.i = true;
                    InterfaceC0037w fullScreenEventsListener2 = interfaceC0038x.getFullScreenEventsListener();
                    if (fullScreenEventsListener2 != null) {
                        fullScreenEventsListener2.a(null);
                    }
                }
            } catch (Exception e2) {
                w5 w5Var2 = w5.a;
                w5.d.a(c5.a(e2, "event"));
            }
        }
        this.h = false;
    }

    @Override // com.inmobi.media.P
    public final void f() {
        H7 h7;
        E7 e7;
        byte placementType = this.f.getPlacementType();
        this.g.setBackgroundColor(-16777216);
        Object dataModel = this.f.getDataModel();
        R4 r4 = null;
        P7 p7 = dataModel instanceof P7 ? (P7) dataModel : null;
        Point point = (p7 == null || (h7 = p7.e) == null || (e7 = ((D7) h7).d) == null) ? null : e7.a;
        md viewableAd = this.f.getViewableAd();
        int requestedOrientation = 0;
        View viewA = viewableAd != null ? viewableAd.a(null, this.g, false) : null;
        InterfaceC0038x interfaceC0038x = this.f;
        if (interfaceC0038x instanceof A8) {
            View videoContainerView = ((A8) interfaceC0038x).getVideoContainerView();
            M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
            if (m8 != null) {
                L8 videoView = m8.getVideoView();
                this.j = videoView;
                if (videoView != null) {
                    videoView.requestFocus();
                }
                L8 l8 = this.j;
                Object tag = l8 != null ? l8.getTag() : null;
                wh.p.e(tag, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                C8 c8 = (C8) tag;
                D7 d7 = ((D7) c8).w;
                if (d7 != null) {
                    wh.p.e(d7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                    c8.a((C8) d7);
                }
                if (placementType == 0) {
                    ((D7) c8).t.put("placementType", (byte) 0);
                } else {
                    ((D7) c8).t.put("placementType", (byte) 1);
                }
            }
        }
        if (viewA != null) {
            wh.p.d(point);
            this.g.addView(viewA, new RelativeLayout.LayoutParams(point.x, point.y));
        }
        Activity activity = (Activity) this.e.get();
        if (activity == null || p7 == null) {
            return;
        }
        byte b = p7.b;
        if (b == 1) {
            requestedOrientation = 1;
        } else if (b != 2) {
            requestedOrientation = activity.getRequestedOrientation();
        }
        if (activity instanceof InMobiAdActivity) {
            R4 r5 = ((InMobiAdActivity) activity).a;
            if (r5 == null) {
                wh.p.y("orientationHandler");
            } else {
                r4 = r5;
            }
            r4.a.setRequestedOrientation(requestedOrientation);
        }
    }

    @Override // com.inmobi.media.P
    public final void g() {
        try {
            AdConfig adConfig = this.f.getAdConfig();
            md viewableAd = this.f.getViewableAd();
            if ((viewableAd != null ? viewableAd.b() : null) != null) {
                InterfaceC0038x interfaceC0038x = this.f;
                if (!(interfaceC0038x instanceof A8)) {
                    if (interfaceC0038x instanceof t7) {
                        try {
                            viewableAd.a(null);
                            return;
                        } catch (Exception unused) {
                            InterfaceC0037w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                            if (fullScreenEventsListener != null) {
                                fullScreenEventsListener.a();
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                L8 l8 = this.j;
                Object tag = l8 != null ? l8.getTag() : null;
                C8 c8 = tag instanceof C8 ? (C8) tag : null;
                if (c8 != null) {
                    AdConfig.ViewabilityConfig viewability = adConfig.getViewability();
                    int videoImpressionMinTimeViewed = viewability.getVideoImpressionMinTimeViewed();
                    HashMap map = c8.F;
                    Object obj = map != null ? map.get("time") : null;
                    if (obj instanceof Integer) {
                        videoImpressionMinTimeViewed = ((Number) obj).intValue();
                    }
                    viewability.setVideoImpressionMinTimeViewed(videoImpressionMinTimeViewed);
                    viewableAd.a(null);
                }
            }
        } catch (Exception e) {
            InterfaceC0037w fullScreenEventsListener2 = this.f.getFullScreenEventsListener();
            if (fullScreenEventsListener2 != null) {
                fullScreenEventsListener2.a();
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    @Override // com.inmobi.media.P
    public final void a() {
        if (this.f.c()) {
            return;
        }
        InterfaceC0038x interfaceC0038x = this.f;
        if (interfaceC0038x instanceof A8) {
            if (((t7) ((A8) interfaceC0038x)).b.c) {
                return;
            }
            Activity activity = (Activity) this.e.get();
            if (activity instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity).e = true;
            }
            L8 l8 = this.j;
            if (l8 == null) {
                Activity activity2 = (Activity) this.e.get();
                if (activity2 == null) {
                    return;
                }
                activity2.finish();
                return;
            }
            Object tag = l8.getTag();
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            if (c8 != null) {
                if (1 == ((t7) interfaceC0038x).a) {
                    l8.f();
                }
                try {
                    Object obj = ((D7) c8).t.get("isFullScreen");
                    wh.p.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) obj).booleanValue()) {
                        ((D7) c8).t.put("seekPosition", Integer.valueOf(l8.getCurrentPosition()));
                        ((A8) interfaceC0038x).b(c8);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in closing video");
                    w5 w5Var = w5.a;
                    w5.d.a(c5.a(e, "event"));
                    return;
                }
            }
            return;
        }
        if (interfaceC0038x instanceof t7) {
            t7 t7Var = (t7) interfaceC0038x;
            if (t7Var.b.c) {
                return;
            }
            t7Var.a();
            return;
        }
        Activity activity3 = (Activity) this.e.get();
        if (activity3 == null) {
            return;
        }
        activity3.finish();
    }

    public final void a(C8 c8) {
        try {
            InterfaceC0037w fullScreenEventsListener = this.f.getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                fullScreenEventsListener.b(c8);
            }
        } catch (Exception e) {
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
