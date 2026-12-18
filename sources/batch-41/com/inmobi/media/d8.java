package com.inmobi.media;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d8 {
    public final AdConfig a;
    public final t7 b;
    public final P7 c;
    public final W7 d;
    public final V7 e;
    public final f5 f;
    public final String g;
    public final Handler h;
    public final WeakReference i;
    public l8 j;
    public int k;
    public final Z0 l;
    public final d9 m;
    public boolean n;
    public Ya o;
    public X7 p;

    /* JADX WARN: Code duplicated, block: B:7:0x0023 */
    public final ViewGroup a(ViewGroup viewGroup, H7 h7) {
        ViewGroup viewGroup2;
        wh.p.g(viewGroup, "parent");
        wh.p.g(h7, "root");
        Context context = (Context) this.i.get();
        if (context != null) {
            View viewA = this.m.a(context, h7, this.a);
            if (viewA instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewA;
            } else {
                viewGroup2 = null;
            }
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            HashMap map = d9.c;
            viewGroup2.setLayoutParams(N8.a(h7, viewGroup));
        }
        return viewGroup2;
    }

    public final void b(View view, D7 d7) {
        if (d7.f) {
            view.setOnClickListener(new z6.s4(this, d7));
        }
    }

    public d8(Context context, AdConfig adConfig, t7 t7Var, P7 p7, W7 w7, V7 v7, X7 x7, f5 f5Var) {
        d9 d9Var;
        wh.p.g(context, "context");
        wh.p.g(adConfig, "adConfig");
        wh.p.g(t7Var, "nativeAdContainer");
        wh.p.g(p7, "dataModel");
        wh.p.g(w7, "viewEventListener");
        wh.p.g(v7, "clickEventListener");
        wh.p.g(x7, "timerFinishListener");
        this.a = adConfig;
        this.b = t7Var;
        this.c = p7;
        this.d = w7;
        this.e = v7;
        this.f = f5Var;
        this.g = d8.class.getSimpleName();
        this.h = new Handler(Looper.getMainLooper());
        this.i = new WeakReference(context);
        this.l = new Z0();
        HashMap map = d9.c;
        wh.p.g(context, "context");
        WeakReference weakReference = d9.d;
        d9 d9Var2 = weakReference != null ? (d9) weakReference.get() : null;
        if (d9Var2 == null) {
            synchronized (d9.class) {
                WeakReference weakReference2 = d9.d;
                if (weakReference2 == null || (d9Var = (d9) weakReference2.get()) == null) {
                    d9Var = new d9(context);
                    d9.d = new WeakReference(d9Var);
                }
                wh.p.d(d9Var);
            }
            d9Var2 = d9Var;
        }
        this.m = d9Var2;
        this.p = x7;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0204 */
    /* JADX WARN: Code duplicated, block: B:103:0x0222 */
    /* JADX WARN: Code duplicated, block: B:104:0x0228 */
    /* JADX WARN: Code duplicated, block: B:107:0x0234 */
    /* JADX WARN: Code duplicated, block: B:108:0x0238 */
    /* JADX WARN: Code duplicated, block: B:111:0x0242 */
    /* JADX WARN: Code duplicated, block: B:115:0x024f */
    /* JADX WARN: Code duplicated, block: B:127:0x027f */
    /* JADX WARN: Code duplicated, block: B:130:0x02a2 */
    /* JADX WARN: Code duplicated, block: B:138:0x02c3 */
    /* JADX WARN: Code duplicated, block: B:141:0x02d3 */
    /* JADX WARN: Code duplicated, block: B:143:0x02dc */
    /* JADX WARN: Code duplicated, block: B:148:0x02f8 */
    /* JADX WARN: Code duplicated, block: B:150:0x02fc */
    /* JADX WARN: Code duplicated, block: B:151:0x0301 */
    /* JADX WARN: Code duplicated, block: B:153:0x0304 */
    /* JADX WARN: Code duplicated, block: B:155:0x0310 */
    /* JADX WARN: Code duplicated, block: B:156:0x0313 */
    /* JADX WARN: Code duplicated, block: B:160:0x031c */
    /* JADX WARN: Code duplicated, block: B:161:0x0323 */
    /* JADX WARN: Code duplicated, block: B:164:0x033a */
    /* JADX WARN: Code duplicated, block: B:165:0x033f */
    /* JADX WARN: Code duplicated, block: B:167:0x0342 */
    /* JADX WARN: Code duplicated, block: B:168:0x0347 */
    /* JADX WARN: Code duplicated, block: B:173:0x036c */
    /* JADX WARN: Code duplicated, block: B:174:0x037e */
    /* JADX WARN: Code duplicated, block: B:183:0x03c5 */
    /* JADX WARN: Code duplicated, block: B:186:0x03d1 */
    /* JADX WARN: Code duplicated, block: B:208:0x0445 */
    /* JADX WARN: Code duplicated, block: B:209:0x0448 */
    /* JADX WARN: Code duplicated, block: B:219:0x0316 */
    /* JADX WARN: Code duplicated, block: B:66:0x0146 */
    /* JADX WARN: Code duplicated, block: B:68:0x0149 */
    /* JADX WARN: Code duplicated, block: B:70:0x0153 */
    /* JADX WARN: Code duplicated, block: B:71:0x015c */
    /* JADX WARN: Code duplicated, block: B:73:0x015f */
    /* JADX WARN: Code duplicated, block: B:75:0x0169 */
    /* JADX WARN: Code duplicated, block: B:76:0x017f */
    /* JADX WARN: Code duplicated, block: B:78:0x0185 */
    /* JADX WARN: Code duplicated, block: B:81:0x01af */
    /* JADX WARN: Code duplicated, block: B:84:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:87:0x01cc */
    /* JADX WARN: Code duplicated, block: B:90:0x01d7 */
    /* JADX WARN: Code duplicated, block: B:92:0x01dc */
    /* JADX WARN: Code duplicated, block: B:95:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:96:0x01f9 */
    /* JADX WARN: Code duplicated, block: B:98:0x01fc */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33, types: [com.inmobi.media.C8, com.inmobi.media.D7] */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r13v11, types: [android.view.TextureView, android.view.View, com.inmobi.media.L8] */
    /* JADX WARN: Type inference failed for: r13v2, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r2v41, types: [com.inmobi.media.A8] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [int] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    public final ViewGroup b(ViewGroup viewGroup, H7 h7) {
        View viewA;
        WeakReference weakReference;
        Object obj;
        String str;
        M8 m8;
        int i;
        d8 d8Var;
        M8 m9;
        Object tag;
        ?? r0;
        Exception e;
        RelativeLayout.LayoutParams layoutParams;
        kd kdVarD;
        ?? B;
        String strExtractMetadata;
        String strExtractMetadata2;
        ?? r3;
        ?? r14;
        Point point;
        double d;
        double d2;
        double dA;
        double dA2;
        C8 c8;
        ?? videoView;
        H7 h8;
        long jCurrentTimeMillis;
        Object obj2;
        kd kdVar;
        String strB;
        Uri uri;
        Object obj3;
        g8 g8VarA;
        int i2;
        int i3;
        D7 d7;
        t7 t7Var;
        g8 g8Var;
        long j;
        Context context;
        l8 nativeRecyclerViewAdapter;
        int i4;
        int i5;
        d8 d8Var2 = this;
        b((View) viewGroup, (D7) h7);
        ?? r10 = 0;
        int i6 = 0;
        while (true) {
            if ((i6 < h7.B ? 1 : r10) == 0) {
                return viewGroup;
            }
            try {
                int i7 = i6 + 1;
                D7 d8 = (D7) h7.A.get(i6);
                wh.p.d(d8);
                l8Var = null;
                l8 l8Var = null;
                if (wh.p.b("CONTAINER", d8.c)) {
                    if (fi.y.B(d8.b, "card_scrollable", true)) {
                        Context context2 = (Context) d8Var2.i.get();
                        View viewA2 = context2 != null ? d8Var2.m.a(context2, d8, d8Var2.a) : null;
                        if (viewA2 instanceof k8) {
                            k8 k8Var = (k8) viewA2;
                            byte type = k8Var.getType();
                            P7 p7 = d8Var2.c;
                            wh.p.g(p7, "dataModel");
                            wh.p.g(d8Var2, "inflater");
                            if (type == 0) {
                                nativeRecyclerViewAdapter = new Q7(p7, d8Var2);
                                l8Var = nativeRecyclerViewAdapter;
                            } else if (type == 1) {
                                try {
                                    nativeRecyclerViewAdapter = new NativeRecyclerViewAdapter(p7, d8Var2);
                                    l8Var = nativeRecyclerViewAdapter;
                                } catch (NoClassDefFoundError e2) {
                                    I6.a((byte) 1, "InMobi", "Error rendering ad! RecyclerView not found. Please check if the recyclerview support library was included");
                                    w5 w5Var = w5.a;
                                    d2 d2Var = new d2(e2);
                                    wh.p.g(d2Var, "event");
                                    w5.d.a(d2Var);
                                }
                            }
                            d8Var2.j = l8Var;
                            if (l8Var != null) {
                                wh.p.e(d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeContainerAsset");
                                H7 h9 = (H7) d8;
                                int i8 = d8Var2.k;
                                if (i8 == 0) {
                                    i5 = 8388611;
                                    i4 = i5;
                                } else if (i8 == d8Var2.c.d() - 1) {
                                    i5 = 8388613;
                                    i4 = i5;
                                } else {
                                    i4 = 1;
                                }
                                k8Var.a(h9, l8Var, i8, i4, this);
                                HashMap map = d9.c;
                                k8Var.setLayoutParams(N8.a(d8, viewGroup));
                                d8Var2.a(viewA2, d8);
                                viewGroup.addView(viewA2);
                            }
                        }
                    } else {
                        Context context3 = (Context) d8Var2.i.get();
                        View viewA3 = context3 != null ? d8Var2.m.a(context3, d8, d8Var2.a) : null;
                        if (viewA3 instanceof ViewGroup) {
                            wh.p.e(d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeContainerAsset");
                            ViewGroup viewGroupB = d8Var2.b((ViewGroup) viewA3, (H7) d8);
                            HashMap map2 = d9.c;
                            viewGroupB.setLayoutParams(N8.a(d8, viewGroup));
                            d8Var2.a(viewGroupB, d8);
                            viewGroup.addView(viewGroupB);
                        }
                    }
                    d8Var = d8Var2;
                    i = i7;
                } else if (wh.p.b("WEBVIEW", d8.c)) {
                    wh.p.e(d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeWebViewAsset");
                    f9 f9Var = (f9) d8;
                    if (f9Var.z && (viewA = d8Var2.o) != null) {
                        ViewParent parent = viewA.getParent();
                        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewA);
                        }
                        d8Var2.o = null;
                        if (viewA == null) {
                            context = (Context) d8Var2.i.get();
                            if (context != null) {
                                viewA = d8Var2.m.a(context, d8, d8Var2.a);
                            } else {
                                viewA = null;
                            }
                        }
                        if (viewA != null) {
                            weakReference = new WeakReference(viewA);
                            if (d8.n != -1) {
                                viewA.setVisibility(4);
                                obj = "WEBVIEW";
                                d8Var2.h.postDelayed(new z6.u4(weakReference), d8.n * 1000);
                            } else {
                                obj = "WEBVIEW";
                                if (d8.o != -1) {
                                    d8Var2.h.postDelayed(new z6.v4(weakReference), d8.o * 1000);
                                }
                            }
                            HashMap map3 = d9.c;
                            viewA.setLayoutParams(N8.a(d8, viewGroup));
                            d8Var2.a(viewA, d8);
                            viewGroup.addView(viewA);
                            str = "VIDEO";
                            if (wh.p.b("VIDEO", d8.c)) {
                                wh.p.e(d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                                c8 = (C8) d8;
                                videoView = ((M8) viewA).getVideoView();
                                h8 = ((D7) c8).r;
                                if (!(h8 instanceof H7)) {
                                    h8 = null;
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                if (h8 != null) {
                                    j = h8.y;
                                    if (0 == j) {
                                        j = jCurrentTimeMillis;
                                    }
                                    h8.y = j;
                                }
                                videoView.setClickable(r10);
                                videoView.setId(Integer.MAX_VALUE);
                                wh.p.g(c8, "videoAsset");
                                ((L8) videoView).e = r10;
                                ((L8) videoView).f = r10;
                                obj2 = ((D7) c8).e;
                                if (obj2 instanceof kd) {
                                    kdVar = (kd) obj2;
                                } else {
                                    kdVar = null;
                                }
                                if (kdVar != null) {
                                    strB = "";
                                } else {
                                    strB = "";
                                }
                                uri = Uri.parse(strB);
                                ((L8) videoView).a = uri;
                                obj3 = ((D7) c8).t.get("placementType");
                                wh.p.e(obj3, "null cannot be cast to non-null type kotlin.Byte");
                                if (1 == ((Byte) obj3).byteValue()) {
                                    g8VarA = new g8();
                                } else {
                                    Object obj4 = g8.d;
                                    g8VarA = f8.a();
                                }
                                ((L8) videoView).c = g8VarA;
                                i2 = ((L8) videoView).d;
                                if (i2 != 0) {
                                    g8VarA.setAudioSessionId(i2);
                                } else {
                                    ((L8) videoView).d = g8VarA.getAudioSessionId();
                                }
                                try {
                                    g8Var = ((L8) videoView).c;
                                    if (g8Var != null) {
                                        m8 = null;
                                        try {
                                            g8Var.setDataSource(videoView.getContext().getApplicationContext(), uri, (Map<String, String>) null);
                                        } catch (IOException unused) {
                                            g8 g8Var2 = ((L8) videoView).c;
                                            if (g8Var2 == null) {
                                                i3 = -1;
                                            } else {
                                                i3 = -1;
                                                g8Var2.a = -1;
                                            }
                                            if (g8Var2 != null) {
                                                g8Var2.b = i3;
                                            }
                                        }
                                    } else {
                                        m8 = null;
                                    }
                                    videoView.setTag(c8);
                                    ((L8) videoView).m = new I8(videoView);
                                    videoView.setSurfaceTextureListener(((L8) videoView).B);
                                    videoView.setFocusable(true);
                                    videoView.setFocusableInTouchMode(true);
                                    videoView.requestFocus();
                                } catch (IOException unused2) {
                                    m8 = null;
                                }
                                d7 = ((D7) c8).w;
                                if (d7 instanceof C8) {
                                    c8.a((C8) d7);
                                }
                                videoView.setQuartileCompletedListener(new Z7(d8Var2, c8));
                                videoView.setPlaybackEventListener(new a8(d8Var2, c8));
                                videoView.setMediaErrorListener(new b8(d8Var2, c8));
                                t7Var = d8Var2.b;
                                if (!t7Var.t) {
                                    try {
                                        ((A8) t7Var).b(c8, videoView);
                                    } catch (Exception e3) {
                                        f5 f5Var = d8Var2.f;
                                        if (f5Var != null) {
                                            String str2 = d8Var2.g;
                                            ((g5) f5Var).b(str2, Ed.a(e3, j6.a(str2, "TAG", "SDK encountered unexpected error in handling the onVideoViewCreated event; ")));
                                        }
                                    }
                                }
                            } else {
                                str = "VIDEO";
                                m8 = null;
                            }
                            d8Var2.b(viewA, d8);
                            if (wh.p.b("TIMER", d8.c)) {
                                viewA.setTag("timerView");
                                if (d8 instanceof q8) {
                                    ((t8) viewA).setTimerEventsListener(new c8(d8Var2, (q8) d8));
                                }
                            }
                            if (wh.p.b(str, d8.c)) {
                                if (viewA instanceof M8) {
                                    m9 = (M8) viewA;
                                } else {
                                    m9 = m8;
                                }
                                if (m9 != null) {
                                    tag = m9.getVideoView().getTag();
                                    if (tag instanceof C8) {
                                        r0 = (C8) tag;
                                    } else {
                                        r0 = m8;
                                    }
                                    if (r0 != 0) {
                                        try {
                                            kdVarD = r0.d();
                                            if (kdVarD != null) {
                                                B = ((jd) kdVarD).b();
                                            } else {
                                                B = m8;
                                            }
                                            ?? mediaMetadataRetriever = new MediaMetadataRetriever();
                                            mediaMetadataRetriever.setDataSource(B);
                                            strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                                            strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                                            if (strExtractMetadata != null) {
                                                r3 = Integer.parseInt(strExtractMetadata);
                                            } else {
                                                r3 = r10;
                                            }
                                            if (strExtractMetadata2 != null) {
                                                r14 = Integer.parseInt(strExtractMetadata2);
                                            } else {
                                                r14 = r10;
                                            }
                                            mediaMetadataRetriever.release();
                                            point = ((D7) r0).d.a;
                                            HashMap map4 = d9.c;
                                            i = i7;
                                            try {
                                                d = (double) r3;
                                                d2 = (double) r14;
                                                if (((double) N8.a(point.x)) / ((double) N8.a(point.y)) > d / d2) {
                                                    dA2 = ((((double) N8.a(point.y)) * 1.0d) / d2) * d;
                                                    dA = N8.a(point.y);
                                                } else {
                                                    double dA3 = N8.a(point.x);
                                                    dA = ((((double) N8.a(point.x)) * 1.0d) / d) * d2;
                                                    dA2 = dA3;
                                                }
                                                layoutParams = new RelativeLayout.LayoutParams((int) dA2, (int) dA);
                                            } catch (Exception e4) {
                                                e = e4;
                                                wh.p.f(m9.a, "TAG");
                                                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                                                w5 w5Var2 = w5.a;
                                                w5.d.a(c5.a(e, "event"));
                                                layoutParams = layoutParams2;
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            i = i7;
                                        }
                                        layoutParams.addRule(13);
                                        m9.getVideoView().setLayoutParams(layoutParams);
                                    } else {
                                        i = i7;
                                    }
                                } else {
                                    i = i7;
                                }
                            } else {
                                i = i7;
                            }
                            if (wh.p.b(obj, d8.c)) {
                                d8Var = this;
                            } else {
                                d8Var = this;
                            }
                        } else {
                            d8Var = d8Var2;
                            i = i7;
                        }
                    } else if (wh.p.b("UNKNOWN", f9Var.y)) {
                        d8Var = d8Var2;
                        i = i7;
                    } else {
                        viewA = null;
                        if (viewA == null) {
                            context = (Context) d8Var2.i.get();
                            if (context != null) {
                                viewA = d8Var2.m.a(context, d8, d8Var2.a);
                            } else {
                                viewA = null;
                            }
                        }
                        if (viewA != null) {
                            weakReference = new WeakReference(viewA);
                            if (d8.n != -1) {
                                viewA.setVisibility(4);
                                obj = "WEBVIEW";
                                d8Var2.h.postDelayed(new z6.u4(weakReference), d8.n * 1000);
                            } else {
                                obj = "WEBVIEW";
                                if (d8.o != -1) {
                                    d8Var2.h.postDelayed(new z6.v4(weakReference), d8.o * 1000);
                                }
                            }
                            HashMap map5 = d9.c;
                            viewA.setLayoutParams(N8.a(d8, viewGroup));
                            d8Var2.a(viewA, d8);
                            viewGroup.addView(viewA);
                            str = "VIDEO";
                            if (wh.p.b("VIDEO", d8.c)) {
                                wh.p.e(d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                                c8 = (C8) d8;
                                videoView = ((M8) viewA).getVideoView();
                                h8 = ((D7) c8).r;
                                if (!(h8 instanceof H7)) {
                                    h8 = null;
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                if (h8 != null) {
                                    j = h8.y;
                                    if (0 == j) {
                                        j = jCurrentTimeMillis;
                                    }
                                    h8.y = j;
                                }
                                videoView.setClickable(r10);
                                videoView.setId(Integer.MAX_VALUE);
                                wh.p.g(c8, "videoAsset");
                                ((L8) videoView).e = r10;
                                ((L8) videoView).f = r10;
                                obj2 = ((D7) c8).e;
                                if (obj2 instanceof kd) {
                                    kdVar = (kd) obj2;
                                } else {
                                    kdVar = null;
                                }
                                if (kdVar != null || (strB = ((jd) kdVar).b()) == null) {
                                    strB = "";
                                }
                                uri = Uri.parse(strB);
                                ((L8) videoView).a = uri;
                                obj3 = ((D7) c8).t.get("placementType");
                                wh.p.e(obj3, "null cannot be cast to non-null type kotlin.Byte");
                                if (1 == ((Byte) obj3).byteValue()) {
                                    g8VarA = new g8();
                                } else {
                                    Object obj5 = g8.d;
                                    g8VarA = f8.a();
                                }
                                ((L8) videoView).c = g8VarA;
                                i2 = ((L8) videoView).d;
                                if (i2 != 0) {
                                    g8VarA.setAudioSessionId(i2);
                                } else {
                                    ((L8) videoView).d = g8VarA.getAudioSessionId();
                                }
                                try {
                                    g8Var = ((L8) videoView).c;
                                    if (g8Var != null) {
                                        m8 = null;
                                        try {
                                            g8Var.setDataSource(videoView.getContext().getApplicationContext(), uri, (Map<String, String>) null);
                                        } catch (IOException unused3) {
                                            g8 g8Var3 = ((L8) videoView).c;
                                            if (g8Var3 == null) {
                                                i3 = -1;
                                            } else {
                                                i3 = -1;
                                                g8Var3.a = -1;
                                            }
                                            if (g8Var3 != null) {
                                                g8Var3.b = i3;
                                            }
                                        }
                                    } else {
                                        m8 = null;
                                    }
                                    videoView.setTag(c8);
                                    ((L8) videoView).m = new I8(videoView);
                                    videoView.setSurfaceTextureListener(((L8) videoView).B);
                                    videoView.setFocusable(true);
                                    videoView.setFocusableInTouchMode(true);
                                    videoView.requestFocus();
                                } catch (IOException unused4) {
                                    m8 = null;
                                }
                                d7 = ((D7) c8).w;
                                if (d7 instanceof C8) {
                                    c8.a((C8) d7);
                                }
                                videoView.setQuartileCompletedListener(new Z7(d8Var2, c8));
                                videoView.setPlaybackEventListener(new a8(d8Var2, c8));
                                videoView.setMediaErrorListener(new b8(d8Var2, c8));
                                t7Var = d8Var2.b;
                                if (!t7Var.t && (t7Var instanceof A8)) {
                                    try {
                                        ((A8) t7Var).b(c8, videoView);
                                    } catch (Exception e6) {
                                        f5 f5Var2 = d8Var2.f;
                                        if (f5Var2 != null) {
                                            String str3 = d8Var2.g;
                                            ((g5) f5Var2).b(str3, Ed.a(e6, j6.a(str3, "TAG", "SDK encountered unexpected error in handling the onVideoViewCreated event; ")));
                                        }
                                    }
                                }
                            } else {
                                str = "VIDEO";
                                m8 = null;
                            }
                            d8Var2.b(viewA, d8);
                            if (wh.p.b("TIMER", d8.c)) {
                                viewA.setTag("timerView");
                                if ((d8 instanceof q8) && (viewA instanceof t8)) {
                                    ((t8) viewA).setTimerEventsListener(new c8(d8Var2, (q8) d8));
                                }
                            }
                            if (wh.p.b(str, d8.c)) {
                                i = i7;
                            } else {
                                if (viewA instanceof M8) {
                                    m9 = (M8) viewA;
                                } else {
                                    m9 = m8;
                                }
                                if (m9 != null) {
                                    tag = m9.getVideoView().getTag();
                                    if (tag instanceof C8) {
                                        r0 = (C8) tag;
                                    } else {
                                        r0 = m8;
                                    }
                                    if (r0 != 0) {
                                        try {
                                            kdVarD = r0.d();
                                            if (kdVarD != null) {
                                                B = ((jd) kdVarD).b();
                                            } else {
                                                B = m8;
                                            }
                                            ?? mediaMetadataRetriever2 = new MediaMetadataRetriever();
                                            mediaMetadataRetriever2.setDataSource(B);
                                            strExtractMetadata = mediaMetadataRetriever2.extractMetadata(18);
                                            strExtractMetadata2 = mediaMetadataRetriever2.extractMetadata(19);
                                            if (strExtractMetadata != null) {
                                                r3 = Integer.parseInt(strExtractMetadata);
                                            } else {
                                                r3 = r10;
                                            }
                                            if (strExtractMetadata2 != null) {
                                                r14 = Integer.parseInt(strExtractMetadata2);
                                            } else {
                                                r14 = r10;
                                            }
                                            mediaMetadataRetriever2.release();
                                            point = ((D7) r0).d.a;
                                            HashMap map6 = d9.c;
                                            i = i7;
                                            try {
                                                d = (double) r3;
                                                d2 = (double) r14;
                                                if (((double) N8.a(point.x)) / ((double) N8.a(point.y)) > d / d2) {
                                                    dA2 = ((((double) N8.a(point.y)) * 1.0d) / d2) * d;
                                                    dA = N8.a(point.y);
                                                } else {
                                                    double dA4 = N8.a(point.x);
                                                    dA = ((((double) N8.a(point.x)) * 1.0d) / d) * d2;
                                                    dA2 = dA4;
                                                }
                                                layoutParams = new RelativeLayout.LayoutParams((int) dA2, (int) dA);
                                            } catch (Exception e7) {
                                                e = e7;
                                                wh.p.f(m9.a, "TAG");
                                                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                                                w5 w5Var3 = w5.a;
                                                w5.d.a(c5.a(e, "event"));
                                                layoutParams = layoutParams3;
                                            }
                                        } catch (Exception e8) {
                                            e = e8;
                                            i = i7;
                                        }
                                        layoutParams.addRule(13);
                                        m9.getVideoView().setLayoutParams(layoutParams);
                                    } else {
                                        i = i7;
                                    }
                                } else {
                                    i = i7;
                                }
                            }
                            if (wh.p.b(obj, d8.c) || !(viewA instanceof Ya)) {
                                d8Var = this;
                            } else {
                                Ya ya = (Ya) viewA;
                                boolean z = d8 instanceof f9;
                                if (z) {
                                    ya.setScrollable(((f9) d8).x);
                                }
                                d8Var = this;
                                ya.setReferenceContainer(d8Var.b.v);
                                t7 t7Var2 = d8Var.b;
                                s7 s7Var = t7Var2.L;
                                if (s7Var == null) {
                                    s7Var = new s7(t7Var2);
                                    t7Var2.L = s7Var;
                                }
                                ya.setRenderViewEventListener(s7Var);
                                ya.setPlacementId(d8Var.b.e);
                                ya.setAllowAutoRedirection(d8Var.b.f);
                                ya.setCreativeId(d8Var.b.getCreativeId());
                                ya.setImpressionId(d8Var.b.getImpressionId());
                                if (z && ((f9) d8).z) {
                                    t7 t7Var3 = d8Var.b;
                                    f5 f5Var3 = t7Var3.j;
                                    if (f5Var3 != null) {
                                        String str4 = t7Var3.m;
                                        wh.p.f(str4, "TAG");
                                        ((g5) f5Var3).c(str4, "setHTMLTrackedView");
                                    }
                                    if (t7Var3.K == 0 && t7Var3.I == null && t7Var3.H == null) {
                                        t7Var3.I = ya;
                                    }
                                }
                            }
                        } else {
                            d8Var = d8Var2;
                            i = i7;
                        }
                    }
                } else if (wh.p.b("IMAGE", d8.c) && d8.e == null) {
                    d8Var = d8Var2;
                    i = i7;
                } else {
                    viewA = null;
                    if (viewA == null) {
                        context = (Context) d8Var2.i.get();
                        if (context != null) {
                            viewA = d8Var2.m.a(context, d8, d8Var2.a);
                        } else {
                            viewA = null;
                        }
                    }
                    if (viewA != null) {
                        weakReference = new WeakReference(viewA);
                        if (d8.n != -1) {
                            viewA.setVisibility(4);
                            obj = "WEBVIEW";
                            d8Var2.h.postDelayed(new z6.u4(weakReference), d8.n * 1000);
                        } else {
                            obj = "WEBVIEW";
                            if (d8.o != -1) {
                                d8Var2.h.postDelayed(new z6.v4(weakReference), d8.o * 1000);
                            }
                        }
                        HashMap map7 = d9.c;
                        viewA.setLayoutParams(N8.a(d8, viewGroup));
                        d8Var2.a(viewA, d8);
                        viewGroup.addView(viewA);
                        str = "VIDEO";
                        if (wh.p.b("VIDEO", d8.c)) {
                            wh.p.e(d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                            c8 = (C8) d8;
                            videoView = ((M8) viewA).getVideoView();
                            h8 = ((D7) c8).r;
                            if (!(h8 instanceof H7)) {
                                h8 = null;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (h8 != null) {
                                j = h8.y;
                                if (0 == j) {
                                    j = jCurrentTimeMillis;
                                }
                                h8.y = j;
                            }
                            videoView.setClickable(r10);
                            videoView.setId(Integer.MAX_VALUE);
                            wh.p.g(c8, "videoAsset");
                            ((L8) videoView).e = r10;
                            ((L8) videoView).f = r10;
                            obj2 = ((D7) c8).e;
                            if (obj2 instanceof kd) {
                                kdVar = (kd) obj2;
                            } else {
                                kdVar = null;
                            }
                            if (kdVar != null) {
                                strB = "";
                            } else {
                                strB = "";
                            }
                            uri = Uri.parse(strB);
                            ((L8) videoView).a = uri;
                            obj3 = ((D7) c8).t.get("placementType");
                            wh.p.e(obj3, "null cannot be cast to non-null type kotlin.Byte");
                            if (1 == ((Byte) obj3).byteValue()) {
                                g8VarA = new g8();
                            } else {
                                Object obj6 = g8.d;
                                g8VarA = f8.a();
                            }
                            ((L8) videoView).c = g8VarA;
                            i2 = ((L8) videoView).d;
                            if (i2 != 0) {
                                g8VarA.setAudioSessionId(i2);
                            } else {
                                ((L8) videoView).d = g8VarA.getAudioSessionId();
                            }
                            try {
                                g8Var = ((L8) videoView).c;
                                if (g8Var != null) {
                                    m8 = null;
                                    try {
                                        g8Var.setDataSource(videoView.getContext().getApplicationContext(), uri, (Map<String, String>) null);
                                    } catch (IOException unused5) {
                                        g8 g8Var4 = ((L8) videoView).c;
                                        if (g8Var4 == null) {
                                            i3 = -1;
                                        } else {
                                            i3 = -1;
                                            g8Var4.a = -1;
                                        }
                                        if (g8Var4 != null) {
                                            g8Var4.b = i3;
                                        }
                                    }
                                } else {
                                    m8 = null;
                                }
                                videoView.setTag(c8);
                                ((L8) videoView).m = new I8(videoView);
                                videoView.setSurfaceTextureListener(((L8) videoView).B);
                                videoView.setFocusable(true);
                                videoView.setFocusableInTouchMode(true);
                                videoView.requestFocus();
                            } catch (IOException unused6) {
                                m8 = null;
                            }
                            d7 = ((D7) c8).w;
                            if (d7 instanceof C8) {
                                c8.a((C8) d7);
                            }
                            videoView.setQuartileCompletedListener(new Z7(d8Var2, c8));
                            videoView.setPlaybackEventListener(new a8(d8Var2, c8));
                            videoView.setMediaErrorListener(new b8(d8Var2, c8));
                            t7Var = d8Var2.b;
                            if (!t7Var.t) {
                                try {
                                    ((A8) t7Var).b(c8, videoView);
                                } catch (Exception e9) {
                                    f5 f5Var4 = d8Var2.f;
                                    if (f5Var4 != null) {
                                        String str5 = d8Var2.g;
                                        ((g5) f5Var4).b(str5, Ed.a(e9, j6.a(str5, "TAG", "SDK encountered unexpected error in handling the onVideoViewCreated event; ")));
                                    }
                                }
                            }
                        } else {
                            str = "VIDEO";
                            m8 = null;
                        }
                        d8Var2.b(viewA, d8);
                        if (wh.p.b("TIMER", d8.c)) {
                            viewA.setTag("timerView");
                            if (d8 instanceof q8) {
                                ((t8) viewA).setTimerEventsListener(new c8(d8Var2, (q8) d8));
                            }
                        }
                        if (wh.p.b(str, d8.c)) {
                            i = i7;
                        } else {
                            if (viewA instanceof M8) {
                                m9 = (M8) viewA;
                            } else {
                                m9 = m8;
                            }
                            if (m9 != null) {
                                tag = m9.getVideoView().getTag();
                                if (tag instanceof C8) {
                                    r0 = (C8) tag;
                                } else {
                                    r0 = m8;
                                }
                                if (r0 != 0) {
                                    try {
                                        kdVarD = r0.d();
                                        if (kdVarD != null) {
                                            B = ((jd) kdVarD).b();
                                        } else {
                                            B = m8;
                                        }
                                        ?? mediaMetadataRetriever3 = new MediaMetadataRetriever();
                                        mediaMetadataRetriever3.setDataSource(B);
                                        strExtractMetadata = mediaMetadataRetriever3.extractMetadata(18);
                                        strExtractMetadata2 = mediaMetadataRetriever3.extractMetadata(19);
                                        if (strExtractMetadata != null) {
                                            r3 = Integer.parseInt(strExtractMetadata);
                                        } else {
                                            r3 = r10;
                                        }
                                        if (strExtractMetadata2 != null) {
                                            r14 = Integer.parseInt(strExtractMetadata2);
                                        } else {
                                            r14 = r10;
                                        }
                                        mediaMetadataRetriever3.release();
                                        point = ((D7) r0).d.a;
                                        HashMap map8 = d9.c;
                                        i = i7;
                                        try {
                                            d = (double) r3;
                                            d2 = (double) r14;
                                            if (((double) N8.a(point.x)) / ((double) N8.a(point.y)) > d / d2) {
                                                dA2 = ((((double) N8.a(point.y)) * 1.0d) / d2) * d;
                                                dA = N8.a(point.y);
                                            } else {
                                                double dA5 = N8.a(point.x);
                                                dA = ((((double) N8.a(point.x)) * 1.0d) / d) * d2;
                                                dA2 = dA5;
                                            }
                                            layoutParams = new RelativeLayout.LayoutParams((int) dA2, (int) dA);
                                        } catch (Exception e10) {
                                            e = e10;
                                            wh.p.f(m9.a, "TAG");
                                            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
                                            w5 w5Var4 = w5.a;
                                            w5.d.a(c5.a(e, "event"));
                                            layoutParams = layoutParams4;
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        i = i7;
                                    }
                                    layoutParams.addRule(13);
                                    m9.getVideoView().setLayoutParams(layoutParams);
                                } else {
                                    i = i7;
                                }
                            } else {
                                i = i7;
                            }
                        }
                        if (wh.p.b(obj, d8.c)) {
                            d8Var = this;
                        } else {
                            d8Var = this;
                        }
                    } else {
                        d8Var = d8Var2;
                        i = i7;
                    }
                }
                d8Var2 = d8Var;
                i6 = i;
                r10 = 0;
            } catch (IndexOutOfBoundsException e12) {
                throw new NoSuchElementException(e12.getMessage());
            }
        }
    }

    public final j8 a(j8 j8Var, ViewGroup viewGroup, Ya ya) {
        wh.p.g(viewGroup, "parent");
        this.o = ya;
        j8 j8VarA = a(j8Var, viewGroup);
        this.h.post(new z6.t4(this, j8VarA, viewGroup));
        return j8VarA;
    }

    public static final void a(d8 d8Var, j8 j8Var, ViewGroup viewGroup) {
        wh.p.g(d8Var, "this$0");
        wh.p.g(viewGroup, "$parent");
        if (d8Var.n) {
            return;
        }
        H7 h7 = d8Var.c.e;
        if (j8Var == null || h7 == null) {
            return;
        }
        wh.p.g(j8Var, "container");
        wh.p.g(viewGroup, "parent");
        wh.p.g(h7, "root");
        d8Var.b((ViewGroup) j8Var, h7);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021 */
    public final j8 a(j8 j8Var, ViewGroup viewGroup) {
        j8 j8Var2;
        H7 h7 = this.c.e;
        if (j8Var == null) {
            Context context = (Context) this.i.get();
            if (context == null || h7 == null) {
                j8Var2 = null;
            } else {
                View viewA = this.m.a(context, h7, this.a);
                if (viewA instanceof j8) {
                    j8Var2 = (j8) viewA;
                } else {
                    j8Var2 = null;
                }
            }
        } else {
            j8Var2 = j8Var;
        }
        if (j8Var2 != null && j8Var != null) {
            ViewParent parent = j8Var2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(j8Var2);
            }
            d9 d9Var = this.m;
            d9Var.getClass();
            wh.p.g(j8Var2, "viewGroup");
            int childCount = j8Var2.getChildCount();
            while (true) {
                childCount--;
                if (-1 >= childCount) {
                    break;
                }
                View childAt = j8Var2.getChildAt(childCount);
                j8Var2.removeViewAt(childCount);
                wh.p.d(childAt);
                d9Var.a(childAt);
            }
            if (h7 != null) {
                HashMap map = d9.c;
                N8.a(j8Var2, ((D7) h7).d);
            }
        }
        if (h7 != null) {
            d9 d9Var2 = this.m;
            int i = ((D7) h7).d.a.x;
            d9Var2.getClass();
            d9.g = i;
        }
        if (j8Var2 != null && h7 != null) {
            HashMap map2 = d9.c;
            j8Var2.setLayoutParams(N8.a(h7, viewGroup));
        }
        return j8Var2;
    }

    public final void a(View view, D7 d7) {
        Z0 z0 = this.l;
        z0.getClass();
        wh.p.g(view, "view");
        wh.p.g(d7, "nativeAsset");
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        try {
            HashMap map = d9.c;
            float fA = N8.a(d7.d.c.x);
            float fA2 = N8.a(d7.d.d.x);
            if (fA != fA2) {
                arrayList.add(Z0.a(Z0.a(view, fA, fA2), d7));
            }
            float fA3 = N8.a(d7.d.c.y);
            float fA4 = N8.a(d7.d.d.y);
            if (fA3 != fA4) {
                arrayList.add(Z0.a(Z0.b(view, fA3, fA4), d7));
            }
            float fA5 = N8.a(d7.d.a.x);
            float fA6 = N8.a(d7.d.b.x);
            if (fA5 != fA6) {
                view.setPivotX(0.0f);
                view.setPivotY(0.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", fA6 / fA5);
                wh.p.f(objectAnimatorOfFloat, "ofFloat(...)");
                arrayList.add(Z0.a(objectAnimatorOfFloat, d7));
            }
            float fA7 = N8.a(d7.d.a.y);
            float fA8 = N8.a(d7.d.b.y);
            if (fA7 != fA8) {
                view.setPivotX(0.0f);
                view.setPivotY(0.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", fA8 / fA7);
                wh.p.f(objectAnimatorOfFloat2, "ofFloat(...)");
                arrayList.add(Z0.a(objectAnimatorOfFloat2, d7));
            }
        } catch (Exception unused) {
            wh.p.f(z0.a, "TAG");
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        wh.p.g("creativeView", "eventType");
        Iterator it = d7.s.iterator();
        do {
            if (!it.hasNext()) {
                z = false;
                break;
            }
        } while (!wh.p.b("creativeView", ((u8) it.next()).b));
        if (arrayList != null || z) {
            view.addOnAttachStateChangeListener(new Y7(this, arrayList, d7));
        }
    }

    public static final void a(WeakReference weakReference) {
        wh.p.g(weakReference, "$childViewRef");
        View view = (View) weakReference.get();
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public static final void a(d8 d8Var, D7 d7, View view) {
        wh.p.g(d8Var, "this$0");
        wh.p.g(d7, "$asset");
        V7 v7 = d8Var.e;
        wh.p.d(view);
        wh.p.g(view, "view");
        wh.p.g(d7, "asset");
        X7 x7 = v7.a;
        if (x7.a) {
            return;
        }
        x7.b.a(view, d7);
        v7.a.b.a(d7, false);
    }

    public static final void b(WeakReference weakReference) {
        wh.p.g(weakReference, "$childViewRef");
        View view = (View) weakReference.get();
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
