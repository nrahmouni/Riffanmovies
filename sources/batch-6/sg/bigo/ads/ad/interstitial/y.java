package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.Settings;
import okio.internal.ZipKt;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.multi_img.view.IconListView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.controller.landing.LandingPageStyleConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class y extends sg.bigo.ads.ad.interstitial.a implements sg.bigo.ads.ad.interstitial.b.a.a, VideoController.a {
    public final sg.bigo.ads.ad.interstitial.b.a G;
    private boolean H;
    private boolean L;
    private int M;
    private boolean N;
    private boolean O;
    private Runnable P;
    private Runnable Q;
    private int R;

    @Nullable
    private sg.bigo.ads.ad.interstitial.c.a S;
    private final AtomicBoolean T;
    private boolean U;
    private boolean V;
    private volatile boolean W;
    private final Runnable X;
    private final b Y;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.y$18, reason: invalid class name */
    public class AnonymousClass18 extends sg.bigo.ads.common.utils.n {
        public final /* synthetic */ View a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass18(long j, View view) {
            super(j, 1000L);
            this.a = view;
        }

        public final void a() {
            y yVar = y.this;
            yVar.a(((sg.bigo.ads.ad.interstitial.a) yVar).u, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.18.1
                @Override // java.lang.Runnable
                public final void run() {
                    y.e(y.this);
                    AnonymousClass18.this.a.setVisibility(0);
                    c.a(AnonymousClass18.this.a, new sg.bigo.ads.common.utils.b.c() { // from class: sg.bigo.ads.ad.interstitial.y.18.1.1
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                            if (((q) y.this).E == null || anonymousClass18.a.getTop() <= 0 || ((q) y.this).E.getBottom() <= AnonymousClass18.this.a.getTop()) {
                                return;
                            }
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((q) y.this).E.getLayoutParams();
                            layoutParams.addRule(8, 0);
                            layoutParams.addRule(2, R.id.inter_ad_info);
                            ((q) y.this).E.setLayoutParams(layoutParams);
                        }
                    });
                    y.this.E();
                    y.this.at();
                }
            });
        }

        public final void a(long j) {
        }
    }

    public class a implements sg.bigo.ads.ad.banner.g {
        private int b;
        private int c = 9;

        public a(int i) {
            this.b = i;
        }

        public final void a() {
            if (y.this.c() == 5 || y.this.c() == 1 || y.this.c() == 7 || y.this.c() == 8) {
                y.this.e(true);
            }
        }

        public final void a(String str) {
        }

        public final void a(sg.bigo.ads.common.i iVar, sg.bigo.ads.api.core.e eVar) {
            ((s) ((i) y.this).y).x.a(iVar, this.b, this.c, eVar);
        }

        public final void b() {
        }
    }

    public final class b {
        private final List<View> b;

        private b() {
            this.b = new ArrayList();
        }

        public /* synthetic */ b(y yVar, byte b) {
            this();
        }

        @MainThread
        public final void a() {
            if (((q) y.this).D != null) {
                Iterator<View> it = this.b.iterator();
                while (it.hasNext()) {
                    ((q) y.this).D.removeView(it.next());
                }
            }
        }

        @MainThread
        public final void a(View view) {
            this.b.add(view);
        }
    }

    public y(@NonNull Activity activity) {
        super(activity);
        this.H = false;
        this.L = true;
        this.M = 1;
        this.N = false;
        this.O = false;
        this.R = 9;
        this.G = new sg.bigo.ads.ad.interstitial.b.a();
        this.T = new AtomicBoolean(false);
        this.V = true;
        this.X = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.11
            @Override // java.lang.Runnable
            public final void run() {
                if (sg.bigo.ads.ad.c.a(((i) y.this).y)) {
                    return;
                }
                y.this.l(5);
                y.m(y.this);
            }
        };
        this.Y = new b(this, (byte) 0);
    }

    private void a(View view, View view2) {
        sg.bigo.ads.api.a.m mVar;
        if (((q) this).D == null) {
            return;
        }
        if (!((sg.bigo.ads.ad.interstitial.a) this).d && ((sg.bigo.ads.ad.interstitial.a) this).b.c("interstitial_video_style.endpage.is_global_click")) {
            ViewGroup viewGroup = ((q) this).D;
            if (viewGroup != null) {
                viewGroup.setTag(11);
                a(((q) this).D, 4, ((s) ((i) this).y).x, 0);
                return;
            }
            return;
        }
        if (!((sg.bigo.ads.ad.interstitial.a) this).d || (mVar = ((sg.bigo.ads.ad.interstitial.a) this).c) == null) {
            return;
        }
        if (mVar.c("endpage.media_view_clickable_switch")) {
            a(view, 9, ((s) ((i) this).y).x, ((sg.bigo.ads.ad.interstitial.a) this).c.a("endpage.click_type"));
        } else {
            a(view, 9, q.F, 0);
        }
        if (((sg.bigo.ads.ad.interstitial.a) this).c.c("endpage.other_space_clickable_switch")) {
            a(view2, 9, ((s) ((i) this).y).x, ((sg.bigo.ads.ad.interstitial.a) this).c.a("endpage.click_type"));
        } else {
            a(view2, 9, q.F, 0);
        }
    }

    private void a(@NonNull sg.bigo.ads.ad.interstitial.a.a aVar, @NonNull View view) {
        sg.bigo.ads.api.a.m mVar;
        String str;
        ViewGroup viewGroup = ((q) this).D;
        if (viewGroup != null) {
            sg.bigo.ads.common.utils.u.a(view, viewGroup, new FrameLayout.LayoutParams(-1, -1, 17), -1);
            view.setTag(20);
            ((q) this).D.setTag(20);
            a(view, ((q) this).D);
            aVar.a(1);
            if (((sg.bigo.ads.ad.interstitial.a) this).d) {
                mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
                str = "endpage.close_click_seconds";
            } else {
                mVar = ((sg.bigo.ads.ad.interstitial.a) this).b;
                str = "interstitial_video_style.endpage.impression_close_seconds";
            }
            a(((long) mVar.a(str)) * 1000);
            AdCountDownButton adCountDownButton = ((i) this).A;
            if (adCountDownButton != null) {
                adCountDownButton.d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(sg.bigo.ads.ad.interstitial.a.b bVar) {
        if (bVar == null || !ar()) {
            return;
        }
        bVar.d = new sg.bigo.ads.ad.interstitial.a.b.b() { // from class: sg.bigo.ads.ad.interstitial.y.20
            public final void a() {
                sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.20.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdCountDownButton adCountDownButton;
                        if (y.this.c() != 5 || (adCountDownButton = ((i) y.this).A) == null || adCountDownButton.getVisibility() == 0) {
                            return;
                        }
                        y.g(y.this);
                        y.this.y();
                    }
                });
            }
        };
        bVar.a(new a(13));
        sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "begin to preload PlayableResource resource : ".concat(String.valueOf(bVar)));
        bVar.a(((BaseAdActivityImpl) this).I);
    }

    private void a(sg.bigo.ads.core.a.a aVar, boolean z, int i) {
        final int iA;
        if (z) {
            iA = w.a(i);
            if (iA == 0) {
                sg.bigo.ads.common.t.a.a(0, 4, "Interstitial Video", "fill strategy config no auto click, so return");
                return;
            }
        } else {
            if (aVar.aK() <= 5000) {
                sg.bigo.ads.common.t.a.a(0, 4, "Interstitial Video", "Video duration is less than 5s，can't trigger auto click");
                return;
            }
            iA = 5;
        }
        sg.bigo.ads.common.utils.n nVar = new sg.bigo.ads.common.utils.n(((long) iA) * 1000) { // from class: sg.bigo.ads.ad.interstitial.y.4
            public final void a() {
                if (y.this.U) {
                    return;
                }
                y yVar = y.this;
                if (((sg.bigo.ads.ad.interstitial.a) yVar).e) {
                    return;
                }
                ((sg.bigo.ads.ad.interstitial.a) yVar).e = true;
                sg.bigo.ads.common.t.a.a(0, 4, "Interstitial Video", "auto click after " + iA);
                y yVar2 = y.this;
                ((s) ((i) yVar2).y).x.a(y.i(yVar2), 22);
            }

            public final void a(long j) {
            }
        };
        ((sg.bigo.ads.ad.interstitial.a) this).w = nVar;
        nVar.c();
    }

    private boolean ar() {
        return J() || ((sg.bigo.ads.ad.interstitial.a) this).p.get();
    }

    private void as() {
        Z().a();
        sg.bigo.ads.common.utils.n nVar = ((sg.bigo.ads.ad.interstitial.a) this).u;
        if (nVar != null) {
            nVar.b();
        }
        sg.bigo.ads.common.utils.n nVar2 = ((sg.bigo.ads.ad.interstitial.a) this).v;
        if (nVar2 != null) {
            nVar2.b();
        }
        if (this.T.get()) {
            c(new Object[]{((sg.bigo.ads.ad.interstitial.a) this).u, ((sg.bigo.ads.ad.interstitial.a) this).v, Z()});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void at() {
        if (Z() instanceof sg.bigo.ads.ad.interstitial.d.a) {
            return;
        }
        boolean z = this.N;
        if (!z && !((sg.bigo.ads.ad.interstitial.a) this).d && this.M == 1) {
            ((sg.bigo.ads.ad.interstitial.a) this).k.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.5
                @Override // java.lang.Runnable
                public final void run() {
                    if (sg.bigo.ads.ad.c.a(((i) y.this).y)) {
                        return;
                    }
                    y.this.au();
                }
            }, ((long) ((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.video_play_page.cta_animation_show_wait_time")) * 1000);
            return;
        }
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
        if (mVar == null || z || !((sg.bigo.ads.ad.interstitial.a) this).d || !mVar.c("video_play_page.is_cta_show_animation")) {
            return;
        }
        au();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void au() {
        View viewFindViewById;
        if ((Z() instanceof sg.bigo.ads.ad.interstitial.d.a) || ((q) this).D == null || c() != 0 || !this.H || (viewFindViewById = ((q) this).D.findViewById(R.id.inter_btn_cta_layout)) == null) {
            return;
        }
        c.e(viewFindViewById);
        this.N = true;
    }

    private void av() {
        View viewFindViewById;
        ViewGroup viewGroup = ((q) this).D;
        if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(R.id.inter_layout_end_page)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    private int aw() {
        sg.bigo.ads.api.a.m mVar;
        int iA = 1;
        if (aq()) {
            if (((sg.bigo.ads.ad.interstitial.a) this).d && (mVar = ((sg.bigo.ads.ad.interstitial.a) this).c) != null) {
                iA = mVar.a("endpage.ad_component_layout");
            }
            return iA != 2 ? R.layout.bigo_ad_activity_interstitial_rich_video_end_landscape : R.layout.bigo_ad_activity_interstitial_rich_video_end_landscape_2;
        }
        if (this.O) {
            return R.layout.bigo_ad_activity_interstitial_rich_video_end;
        }
        iA = ((sg.bigo.ads.ad.interstitial.a) this).d ? ((sg.bigo.ads.ad.interstitial.a) this).c.a("endpage.ad_component_layout") : 1;
        if (iA == 2) {
            return R.layout.bigo_ad_activity_interstitial_rich_video_end_2;
        }
        if (iA != 3) {
            return iA != 4 ? R.layout.bigo_ad_activity_interstitial_rich_video_end : R.layout.bigo_ad_activity_interstitial_rich_video_end_4;
        }
        return R.layout.bigo_ad_activity_interstitial_rich_video_end_3;
    }

    private void ax() {
        View viewFindViewById;
        Z().f();
        ViewGroup viewGroup = ((q) this).D;
        if (viewGroup == null) {
            return;
        }
        if (this.H) {
            View viewFindViewById2 = viewGroup.findViewById(R.id.inter_ad_info);
            if (viewFindViewById2 != null) {
                this.H = false;
                c.a(viewFindViewById2);
            }
            View viewFindViewById3 = ((q) this).D.findViewById(R.id.inter_ad_info_new);
            if (viewFindViewById3 != null) {
                this.H = false;
                c.a(viewFindViewById3);
            }
            View viewFindViewById4 = ((q) this).D.findViewById(R.id.inter_ad_info_down);
            if (viewFindViewById4 != null) {
                this.H = false;
                c.a(viewFindViewById4);
            }
        }
        if (!this.L || (viewFindViewById = ((q) this).D.findViewById(R.id.inter_media_container)) == null) {
            return;
        }
        this.L = false;
        c.c(viewFindViewById);
        MediaView mediaView = (MediaView) viewFindViewById.findViewById(R.id.inter_media);
        if (mediaView != null) {
            mediaView.c();
        }
    }

    public static /* synthetic */ boolean e(y yVar) {
        yVar.H = true;
        return true;
    }

    public static /* synthetic */ int g(y yVar) {
        yVar.R = 8;
        return 8;
    }

    public static /* synthetic */ int i(y yVar) {
        switch (yVar.c()) {
            case Settings.HEADER_TABLE_SIZE /* 1 */:
            case Settings.MAX_CONCURRENT_STREAMS /* 4 */:
            case Settings.MAX_FRAME_SIZE /* 5 */:
            case Settings.MAX_HEADER_LIST_SIZE /* 6 */:
            case Settings.INITIAL_WINDOW_SIZE /* 7 */:
            case ZipKt.COMPRESSION_METHOD_DEFLATED /* 8 */:
                return 9;
            case Settings.ENABLE_PUSH /* 2 */:
            case 9:
                return 10;
            case 3:
            default:
                return 8;
            case Settings.COUNT /* 10 */:
                return 11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(boolean z) {
        Button button = ((q) this).E;
        if (button != null) {
            button.setBackgroundResource(z ? R.drawable.bigo_ad_ic_media_mute : R.drawable.bigo_ad_ic_media_unmute);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01e3 */
    /* JADX WARN: Code duplicated, block: B:107:0x01e5 */
    private void k(boolean z) {
        int i;
        View viewA;
        int iB;
        TextView textView;
        sg.bigo.ads.api.a.m mVar;
        ViewGroup viewGroup = ((q) this).D;
        if (viewGroup == null) {
            return;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.inter_layout_playable_loading);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        Runnable runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.10
            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.api.a.m mVar2;
                String str;
                y yVar = y.this;
                if (((sg.bigo.ads.ad.interstitial.a) yVar).d) {
                    mVar2 = ((sg.bigo.ads.ad.interstitial.a) yVar).c;
                    str = "endpage.close_click_seconds";
                } else {
                    mVar2 = ((sg.bigo.ads.ad.interstitial.a) yVar).b;
                    str = "interstitial_video_style.endpage.impression_close_seconds";
                }
                y.this.a(((long) mVar2.a(str)) * 1000);
                AdCountDownButton adCountDownButton = ((i) y.this).A;
                if (adCountDownButton != null) {
                    adCountDownButton.d();
                }
            }
        };
        sg.bigo.ads.ad.interstitial.c.a aVar = this.S;
        if (aVar != null) {
            viewA = aVar.a(this, ((q) this).D, Y());
            runnable.run();
            i = 0;
        } else {
            ViewGroup viewGroup2 = ((q) this).D;
            int i2 = R.id.inter_end_page;
            View viewFindViewById2 = viewGroup2.findViewById(i2);
            if (viewFindViewById2 == null) {
                Context context = ((q) this).D.getContext();
                int iAw = aw();
                ViewGroup viewGroup3 = ((q) this).D;
                sg.bigo.ads.common.utils.a.a(context, iAw, viewGroup3, viewGroup3 != null);
            }
            View viewFindViewById3 = ((q) this).D.findViewById(R.id.inter_layout_end_page);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            if (viewFindViewById2 == null) {
                View viewFindViewById4 = ((q) this).D.findViewById(i2);
                View viewFindViewById5 = ((q) this).D.findViewById(R.id.inter_end_page_image);
                if (viewFindViewById4 == null || viewFindViewById3 == null) {
                    i = 0;
                } else {
                    int i3 = ((sg.bigo.ads.ad.interstitial.a) this).d ? 9 : 4;
                    t tVarZ = Z();
                    ViewGroup viewGroup4 = ((q) this).D;
                    int iY = Y();
                    sg.bigo.ads.api.a.m mVar2 = ((sg.bigo.ads.ad.interstitial.a) this).c;
                    tVarZ.a(viewGroup4, viewFindViewById3, iY, i3, mVar2 == null ? 0 : mVar2.a("endpage.click_type"), new View[]{viewFindViewById3});
                    View view = viewFindViewById5 == null ? viewFindViewById4 : viewFindViewById5;
                    View view2 = viewFindViewById5 == null ? viewFindViewById3 : viewFindViewById4;
                    view.setTag(5);
                    view2.setTag(9);
                    a(view, view2);
                    TextView textView2 = (TextView) viewFindViewById4.findViewById(R.id.inter_advertiser);
                    TextView textView3 = (TextView) viewFindViewById4.findViewById(R.id.inter_ad_label);
                    if (TextUtils.isEmpty(((sg.bigo.ads.ad.interstitial.a) this).l)) {
                        textView2.setVisibility(8);
                    } else {
                        textView2.setText(((sg.bigo.ads.ad.interstitial.a) this).l);
                        textView3.setText(R.string.bigo_ad_tag);
                    }
                    c.d(viewFindViewById4);
                    View viewFindViewById6 = viewFindViewById4.findViewById(R.id.inter_btn_cta);
                    boolean z2 = !((sg.bigo.ads.ad.interstitial.a) this).d || ((sg.bigo.ads.ad.interstitial.a) this).c.c("endpage.is_cta_show_animation");
                    if (z2 && viewFindViewById6 != null) {
                        if (((sg.bigo.ads.ad.interstitial.a) this).d) {
                            viewFindViewById6.setBackgroundColor(((sg.bigo.ads.ad.interstitial.a) this).n);
                        }
                        c.e(viewFindViewById6);
                    }
                    runnable.run();
                    sg.bigo.ads.ad.interstitial.e.c cVar = ((sg.bigo.ads.ad.interstitial.a) this).s;
                    if (cVar != null) {
                        cVar.a((ViewGroup) viewFindViewById3);
                    }
                    if (aq()) {
                        Context context2 = viewFindViewById4.getContext();
                        if (!TextUtils.isEmpty(((sg.bigo.ads.ad.interstitial.a) this).l) && textView3 != null && context2 != null) {
                            textView3.setText(((sg.bigo.ads.ad.interstitial.a) this).l + " · " + context2.getString(R.string.bigo_ad_tag));
                        }
                        View viewFindViewById7 = viewFindViewById4.findViewById(R.id.inter_btn_end_page_cta_layout);
                        if (z2 && viewFindViewById7 != null) {
                            if (viewFindViewById6 != null) {
                                viewFindViewById6.clearAnimation();
                            }
                            c.e(viewFindViewById7);
                        }
                        if (((sg.bigo.ads.ad.interstitial.a) this).d && (textView = (TextView) viewFindViewById4.findViewById(R.id.inter_company)) != null) {
                            textView.setTextColor(((sg.bigo.ads.ad.interstitial.a) this).n);
                        }
                        d dVar = new d();
                        TextView textView4 = (TextView) viewFindViewById4.findViewById(R.id.inter_title);
                        if (textView4 != null) {
                            dVar.b(textView4);
                        }
                        TextView textView5 = (TextView) viewFindViewById4.findViewById(R.id.inter_description);
                        if (textView5 != null) {
                            dVar.b(textView5);
                        }
                        sg.bigo.ads.api.a.m mVar3 = ((sg.bigo.ads.ad.interstitial.a) this).c;
                        if (mVar3 != null) {
                            int iA = mVar3.a("video_play_page.background_colour");
                            if (iA == 1) {
                                iB = -1;
                            } else if (iA == 2) {
                                iB = -16777216;
                            } else if (iA == 4) {
                                iB = ((sg.bigo.ads.ad.interstitial.a) this).m;
                            } else if (iA == 5) {
                                Z().a(((q) this).D);
                            } else {
                                iB = sg.bigo.ads.common.utils.q.b("#262E33", -7829368);
                            }
                            dVar.a(iB);
                        }
                        IconListView iconListView = (IconListView) viewFindViewById4.findViewById(R.id.inter_iconlist_download_msg_list);
                        if (((sg.bigo.ads.ad.interstitial.a) this).j == null || iconListView == null) {
                            i = 0;
                        } else {
                            iconListView.setThemeWhite(dVar.c == d.a);
                            iconListView.a(((sg.bigo.ads.ad.interstitial.a) this).j);
                            i = 0;
                            iconListView.setVisibility(0);
                        }
                    } else {
                        i = 0;
                    }
                }
            } else {
                i = 0;
            }
            viewA = viewFindViewById3;
        }
        if (!z || viewA == null || (mVar = ((sg.bigo.ads.ad.interstitial.a) this).c) == null) {
            return;
        }
        a(viewA, ((sg.bigo.ads.ad.interstitial.a) this).d ? mVar.a("endpage.below_area_dp") : i, (((sg.bigo.ads.ad.interstitial.a) this).d && ((sg.bigo.ads.ad.interstitial.a) this).c.a("endpage.below_area_clickable") == 1) ? 1 : i, ((sg.bigo.ads.ad.interstitial.a) this).d ? ((sg.bigo.ads.ad.interstitial.a) this).c.a("endpage.up_area_dp") : i, (((sg.bigo.ads.ad.interstitial.a) this).d && ((sg.bigo.ads.ad.interstitial.a) this).c.a("endpage.up_area_clickable") == 1) ? 1 : i, 9, ((sg.bigo.ads.ad.interstitial.a) this).c.a("video_play_page.click_type"));
    }

    public static /* synthetic */ boolean m(y yVar) {
        yVar.W = false;
        return false;
    }

    private int p(int i) {
        sg.bigo.ads.ad.interstitial.a.a aVar;
        sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "try to show end page view.");
        if (aj() && (aVar = ((s) ((i) this).y).z) != null) {
            if (aVar.a && aVar.b()) {
                sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "[VastCompanion] companion resource is available and ready.");
                View viewA = aVar.a();
                if (viewA != null) {
                    if ((viewA instanceof ViewGroup) && !((sg.bigo.ads.ad.interstitial.a) this).b.c("interstitial_video_style.endpage.is_global_click")) {
                        viewA.setOnClickListener(null);
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "[VastCompanion] show companion end page view.");
                    a(aVar, viewA);
                    return 7;
                }
            }
            if (!aVar.b()) {
                aVar.f();
            }
        }
        sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "show video end page view.");
        if (((sg.bigo.ads.ad.interstitial.a) this).p.get()) {
            q(i);
            return 1;
        }
        this.O = false;
        k(true);
        return 1;
    }

    private void q(int i) {
        String str;
        if (((s) ((i) this).y).E() instanceof sg.bigo.ads.core.a.a) {
            sg.bigo.ads.core.a.a aVarE = ((s) ((i) this).y).E();
            if (aVarE.bg() == null || ((q) this).D == null) {
                sg.bigo.ads.ad.interstitial.a.b bVar = ((s) ((i) this).y).y;
                if (bVar == null || !bVar.b()) {
                    this.O = true;
                    k(true);
                    return;
                } else {
                    sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "video is not ready, endpage show HTML for backup.");
                    aVarE.j(3);
                    a(i, bVar);
                    return;
                }
            }
            ImageView imageView = new ImageView(((q) this).D.getContext());
            imageView.setImageBitmap((Bitmap) aVarE.bg().first);
            sg.bigo.ads.common.utils.u.a(imageView, ((q) this).D, new FrameLayout.LayoutParams(-1, -1, 17), -1);
            imageView.setTag(15);
            ((q) this).D.setTag(20);
            a(imageView, ((q) this).D);
            sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
            if (mVar != null) {
                str = "endpage.close_click_seconds";
            } else {
                mVar = ((sg.bigo.ads.ad.interstitial.a) this).b;
                str = "interstitial_video_style.endpage.impression_close_seconds";
            }
            a(((long) mVar.a(str)) * 1000);
            AdCountDownButton adCountDownButton = ((i) this).A;
            if (adCountDownButton != null) {
                adCountDownButton.d();
            }
        }
    }

    public void C() {
        sg.bigo.ads.ad.b.c cVar = ((s) ((i) this).y).x;
        boolean z = false;
        if (cVar != null && ((sg.bigo.ads.ad.c) cVar).o == 22) {
            z = true;
        }
        if (((sg.bigo.ads.ad.interstitial.a) this).d || c() != 0 || z) {
            super.C();
        } else {
            l(3);
        }
    }

    public final void D() {
        k kVar = ((i) this).y;
        if (kVar != null) {
            s sVar = (s) kVar;
            sg.bigo.ads.ad.interstitial.a.b bVar = sVar.y;
            if (bVar != null) {
                bVar.e();
                sVar.y = null;
            }
            s sVar2 = (s) ((i) this).y;
            sg.bigo.ads.ad.interstitial.a.a aVar = sVar2.z;
            if (aVar != null) {
                aVar.e();
                sVar2.z = null;
            }
        }
        Runnable runnable = this.P;
        if (runnable != null) {
            sg.bigo.ads.common.n.d.a(runnable);
        }
        Runnable runnable2 = this.Q;
        if (runnable2 != null) {
            sg.bigo.ads.common.n.d.a(runnable2);
        }
        super.D();
    }

    public final void H() {
        sg.bigo.ads.common.utils.n nVar = ((sg.bigo.ads.ad.interstitial.a) this).w;
        if (nVar != null) {
            nVar.b();
            ((sg.bigo.ads.ad.interstitial.a) this).w = null;
        }
        if (((s) ((i) this).y).E() instanceof sg.bigo.ads.core.a.a) {
            sg.bigo.ads.core.a.a aVarE = ((s) ((i) this).y).E();
            if (((sg.bigo.ads.ad.interstitial.a) this).p.get()) {
                if (aVarE.bg() == null) {
                    a(aVarE, true, ((sg.bigo.ads.ad.interstitial.a) this).h.m);
                }
            } else {
                int i = ((sg.bigo.ads.ad.interstitial.a) this).h.j;
                if (i != 2) {
                    return;
                }
                a(aVarE, false, i);
            }
        }
    }

    public int R() {
        int iN = n();
        if (!aq()) {
            switch (iN) {
                case Settings.ENABLE_PUSH /* 2 */:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_2;
                case 3:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_3;
                case Settings.MAX_CONCURRENT_STREAMS /* 4 */:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_4;
                case Settings.MAX_FRAME_SIZE /* 5 */:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_5;
                case Settings.MAX_HEADER_LIST_SIZE /* 6 */:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_download_6;
                case Settings.INITIAL_WINDOW_SIZE /* 7 */:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_download_7;
                case ZipKt.COMPRESSION_METHOD_DEFLATED /* 8 */:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_download_8;
                case 9:
                case Settings.COUNT /* 10 */:
                case 11:
                case 12:
                default:
                    return R.layout.bigo_ad_activity_interstitial_rich_video;
                case 13:
                case 18:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_13;
                case 14:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_14;
                case 15:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_15;
                case 16:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_16;
                case 17:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_17;
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    return R.layout.bigo_ad_activity_interstitial_rich_video_19_29;
                case 30:
                    return R.layout.bigo_ad_activity_interstitial_percent_warning;
                case 31:
                case 32:
                    return r.a(r.a(((q) this).C), iN);
            }
        }
        k kVar = ((i) this).y;
        sg.bigo.ads.core.a.a aVar = null;
        if (kVar != null && ((s) kVar).x != null) {
            aVar = (sg.bigo.ads.core.a.a) ((s) kVar).x.f();
        }
        boolean z = false;
        if (aVar != null) {
            sg.bigo.ads.api.core.n nVarAU = aVar.aU();
            Activity activity = ((BaseAdActivityImpl) this).I;
            if (nVarAU != null && activity != null && (nVarAU.a * 1.0f) / nVarAU.b == (activity.getResources().getDisplayMetrics().widthPixels * 1.0f) / sg.bigo.ads.common.utils.e.c(activity)) {
                z = true;
            }
        }
        if (iN == 1) {
            return z ? R.layout.bigo_ad_activity_interstitial_style_landscape_1_full_media : R.layout.bigo_ad_activity_interstitial_style_landscape_1;
        }
        if (iN != 3) {
            if (iN == 4) {
                return z ? R.layout.bigo_ad_activity_interstitial_style_landscape_4_full_media : R.layout.bigo_ad_activity_interstitial_style_landscape_4;
            }
            if (iN != 5) {
                return z ? R.layout.bigo_ad_activity_interstitial_style_landscape_2_full_media : R.layout.bigo_ad_activity_interstitial_style_landscape_2;
            }
            return R.layout.bigo_ad_activity_interstitial_percent_warning_landscape;
        }
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
        if (mVar == null) {
            mVar = ((sg.bigo.ads.ad.interstitial.a) this).b;
        }
        if (mVar != null && aVar != null) {
            int iA = mVar.a("video_play_page.gp_element");
            if ((!TextUtils.isEmpty(aVar.n()) || (iA != 0 && iA != 1 && iA != 4)) && ((sg.bigo.ads.ad.interstitial.a) this).j != null) {
                return R.layout.bigo_ad_activity_interstitial_style_landscape_3;
            }
        }
        return R.layout.bigo_ad_activity_interstitial_style_landscape_3_no_gp_element;
    }

    public final boolean S() {
        return ((sg.bigo.ads.ad.interstitial.a) this).d;
    }

    public int Y() {
        return ((sg.bigo.ads.ad.interstitial.a) this).p.get() ? 3 : 1;
    }

    public final LandingPageStyleConfig a(Context context, String str, int i, boolean z) {
        LandingPageStyleConfig landingPageStyleConfigAn;
        if (c() != 1) {
            return super.a(context, str, i, z);
        }
        if (z) {
            sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
            if (mVar == null || !((sg.bigo.ads.ad.interstitial.a) this).d) {
                mVar = null;
            }
            int iA = sg.bigo.ads.ad.interstitial.c.a.a(mVar);
            if (sg.bigo.ads.ad.interstitial.a.i(iA)) {
                iA = 0;
            }
            int i2 = iA;
            landingPageStyleConfigAn = new LandingPageStyleConfig(sg.bigo.ads.ad.interstitial.a.h(i2), 1, i2, sg.bigo.ads.ad.interstitial.c.a.b(mVar), 0, 0, 0.0f);
        } else {
            landingPageStyleConfigAn = an();
        }
        sg.bigo.ads.ad.interstitial.f.b.a(landingPageStyleConfigAn);
        return landingPageStyleConfigAn;
    }

    public final void a(int i) {
        super.a(i);
        this.U = true;
        sg.bigo.ads.common.utils.n nVar = ((sg.bigo.ads.ad.interstitial.a) this).w;
        if (nVar != null) {
            nVar.b();
            ((sg.bigo.ads.ad.interstitial.a) this).w = null;
        }
        if (c() == 0 && i == 0 && k() && !l()) {
            ((e) Z()).b = new e.a() { // from class: sg.bigo.ads.ad.interstitial.y.2
                public final boolean a(Runnable runnable) {
                    y yVar = y.this;
                    return yVar.a(yVar.Z(), runnable);
                }
            };
            p pVar = ((sg.bigo.ads.ad.interstitial.a) this).r;
            if (pVar != null) {
                pVar.C = new p.c() { // from class: sg.bigo.ads.ad.interstitial.y.3
                    public final boolean a(Runnable runnable) {
                        y yVar = y.this;
                        return yVar.a(((sg.bigo.ads.ad.interstitial.a) yVar).r, runnable);
                    }
                };
            }
            this.T.set(true);
            a(new Object[]{((sg.bigo.ads.ad.interstitial.a) this).x, ((sg.bigo.ads.ad.interstitial.a) this).r, this.G, ((sg.bigo.ads.ad.interstitial.a) this).u, ((sg.bigo.ads.ad.interstitial.a) this).v, Z()});
        }
    }

    public void a(boolean z, boolean z2) {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            adCountDownButton.d();
        }
        if (z2 && c() == 0) {
            if (L()) {
                j(R.drawable.bigo_ad_ic_close);
            }
            a(this.G, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.6
                @Override // java.lang.Runnable
                public final void run() {
                    y.this.ag();
                    p pVar = ((sg.bigo.ads.ad.interstitial.a) y.this).r;
                    if (pVar != null) {
                        if (pVar.D) {
                            return;
                        }
                        if (((sg.bigo.ads.ad.interstitial.a) y.this).r.y.a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.6.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                y.this.l(1);
                            }
                        })) {
                            return;
                        }
                    }
                    y.this.l(1);
                }
            });
        }
    }

    public final boolean a(int i, @NonNull sg.bigo.ads.ad.interstitial.a.b bVar) {
        View view = bVar.f.i;
        if (!bVar.b()) {
            sg.bigo.ads.common.t.a.a(0, "RichInterstitialVideoActivityImpl", "playableAdCompanion is not ResourceReady");
            bVar.f.f();
            return false;
        }
        if (((q) this).D == null) {
            sg.bigo.ads.common.t.a.a(0, "RichInterstitialVideoActivityImpl", "nativeAdView == null.");
            return false;
        }
        if (view == null) {
            sg.bigo.ads.common.t.a.a(0, "RichInterstitialVideoActivityImpl", "playableView == null.");
            return false;
        }
        if (c() != 0 && c() != 10 && c() != 4) {
            sg.bigo.ads.common.t.a.a(0, "RichInterstitialVideoActivityImpl", "playable page can be shown but current page is not main or playable loading or mid page.");
            return false;
        }
        f(5);
        ax();
        av();
        sg.bigo.ads.common.utils.u.a(view, ((q) this).D, new FrameLayout.LayoutParams(-1, -1, 17), -1);
        view.setTag(19);
        ((q) this).D.setTag(19);
        a(view, ((q) this).D);
        if (((i) this).A != null) {
            sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
            a(((long) (mVar != null ? mVar.a("endpage.close_click_seconds") : sg.bigo.ads.api.a.i.a.p().c())) * 1000);
            ((i) this).A.d();
        }
        this.Y.a(view);
        bVar.a(1);
        sg.bigo.ads.core.d.b.a(((s) ((i) this).y).E(), c(), i);
        return true;
    }

    public final boolean a(@NonNull MotionEvent motionEvent, @Nullable sg.bigo.ads.ad.interstitial.f.b.a aVar, int i) {
        Object objZ = Z();
        if ((objZ instanceof sg.bigo.ads.ad.interstitial.f.c) && (objZ instanceof sg.bigo.ads.ad.interstitial.d.a)) {
            sg.bigo.ads.ad.interstitial.d.a aVar2 = (sg.bigo.ads.ad.interstitial.d.a) objZ;
            sg.bigo.ads.ad.interstitial.f.c cVar = (sg.bigo.ads.ad.interstitial.f.c) objZ;
            if (cVar.J() && !cVar.K()) {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                Button buttonM = aVar2.m();
                if (buttonM != null && sg.bigo.ads.common.utils.u.b(buttonM, rawX, rawY)) {
                    if (motionEvent.getAction() == 1) {
                        buttonM.performClick();
                    }
                    return true;
                }
                MediaView mediaViewL = aVar2.l();
                MediaView.a aVarB = mediaViewL != null ? mediaViewL.b() : null;
                if (aVarB != null && aVarB.a() && sg.bigo.ads.common.utils.u.b(mediaViewL, rawX, rawY)) {
                    if (motionEvent.getAction() == 1) {
                        aVarB.b();
                    }
                    return true;
                }
            }
        }
        return super.a(motionEvent, aVar, i);
    }

    public boolean ad() {
        sg.bigo.ads.ad.interstitial.g.a aVar = ((sg.bigo.ads.ad.interstitial.a) this).t;
        if (aVar == null || !aVar.d()) {
            return sg.bigo.ads.ad.interstitial.c.a.a(this.S, ((sg.bigo.ads.ad.interstitial.a) this).d ? ((sg.bigo.ads.ad.interstitial.a) this).c : null);
        }
        return true;
    }

    public final void ae() {
        Z().a(((q) this).D);
    }

    public final void af() {
        sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "begin to Load backup HTML events called");
        if (aj() || !ar()) {
            return;
        }
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.19
            @Override // java.lang.Runnable
            public final void run() {
                k kVar = ((i) y.this).y;
                if (kVar != null) {
                    ((sg.bigo.ads.core.a.a) ((s) kVar).x.f()).d(3);
                    s sVar = (s) ((i) y.this).y;
                    sg.bigo.ads.ad.b.c cVar = sVar.x;
                    if (cVar instanceof sg.bigo.ads.ad.b.d) {
                        sg.bigo.ads.ad.b.d dVar = (sg.bigo.ads.ad.b.d) cVar;
                        sVar.y = new sg.bigo.ads.ad.interstitial.a.b(sVar, ((sg.bigo.ads.ad.c) sVar).b.b, ((sg.bigo.ads.core.a.a) dVar.f()).bm(), ((sg.bigo.ads.ad.c) sVar).b.a, dVar.I, dVar.J);
                    }
                    y.this.a(sVar.y);
                }
            }
        });
    }

    public final boolean ag() {
        w wVar;
        if (this.U || ((sg.bigo.ads.ad.interstitial.a) this).e || (wVar = ((sg.bigo.ads.ad.interstitial.a) this).h) == null || wVar.j != 3) {
            return false;
        }
        ((sg.bigo.ads.ad.interstitial.a) this).e = true;
        sg.bigo.ads.common.t.a.a(0, 4, "Interstitial Video", "auto click.");
        ((s) ((i) this).y).x.a(8, 22);
        return true;
    }

    public final void ah() {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton == null || adCountDownButton.c) {
            return;
        }
        adCountDownButton.c();
    }

    public final void ai() {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton == null || adCountDownButton.c) {
            return;
        }
        adCountDownButton.b();
    }

    public boolean aj() {
        sg.bigo.ads.api.a.m mVar;
        sg.bigo.ads.ad.interstitial.c.a aVar;
        sg.bigo.ads.api.a.m mVar2;
        if (((i) this).y == null) {
            return false;
        }
        return (aq() && ((sg.bigo.ads.ad.interstitial.a) this).d && (mVar2 = ((sg.bigo.ads.ad.interstitial.a) this).c) != null && mVar2.a("endpage.ad_component_layout") == 3) || !((sg.bigo.ads.ad.interstitial.a) this).d || ((mVar = ((sg.bigo.ads.ad.interstitial.a) this).c) != null && mVar.a("endpage.ad_component_layout") == 5) || ((aVar = this.S) != null && aVar.g());
    }

    public final void ak() {
        if (c() != 0 || this.W) {
            return;
        }
        ((sg.bigo.ads.ad.interstitial.a) this).k.postDelayed(this.X, 5000L);
        this.W = true;
    }

    public final void al() {
        sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "midpage is shown when video ready, all timer paused");
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            sg.bigo.ads.common.utils.n nVar = adCountDownButton.b;
            if (nVar != null) {
                nVar.b();
            }
            adCountDownButton.c = true;
            adCountDownButton.d = true;
            adCountDownButton.a(true);
        }
        VideoController videoControllerAa = aa();
        sg.bigo.ads.common.utils.n nVar2 = ((sg.bigo.ads.ad.interstitial.a) this).u;
        if (nVar2 != null) {
            nVar2.d();
        }
        sg.bigo.ads.common.utils.n nVar3 = ((sg.bigo.ads.ad.interstitial.a) this).w;
        if (nVar3 != null) {
            nVar3.d();
        }
        sg.bigo.ads.common.utils.n nVar4 = ((sg.bigo.ads.ad.interstitial.a) this).x;
        if (nVar4 != null) {
            nVar4.d();
        }
        sg.bigo.ads.common.utils.n nVar5 = ((sg.bigo.ads.ad.interstitial.a) this).v;
        if (nVar5 != null) {
            nVar5.d();
        }
        if (videoControllerAa == null || !videoControllerAa.isPlaying()) {
            return;
        }
        videoControllerAa.pause();
    }

    public final void am() {
        if (this.W) {
            ((sg.bigo.ads.ad.interstitial.a) this).k.removeCallbacks(this.X);
            this.W = false;
        }
    }

    @NonNull
    public LandingPageStyleConfig an() {
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
        if (mVar == null || !((sg.bigo.ads.ad.interstitial.a) this).d) {
            mVar = null;
        }
        int iA = sg.bigo.ads.ad.interstitial.c.a.a(mVar);
        int iB = sg.bigo.ads.ad.interstitial.c.a.b(mVar);
        int iA2 = sg.bigo.ads.ad.interstitial.c.a.a(this.S, mVar) ? Z().i : 0;
        if (iA2 == 0) {
            iA2 = r.a(((q) this).C, 0);
        }
        int i = iA2;
        Class clsH = sg.bigo.ads.ad.interstitial.a.h(iA);
        ViewGroup viewGroup = ((q) this).D;
        return new LandingPageStyleConfig(clsH, 1, iA, iB, viewGroup != null ? viewGroup.getMeasuredHeight() : 0, i, 0.8f);
    }

    @NonNull
    public w b() {
        w wVar = new w();
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
        if (mVar == null) {
            ((sg.bigo.ads.ad.interstitial.a) this).d = false;
            wVar.j = 1;
            wVar.a = ((sg.bigo.ads.ad.interstitial.a) this).b.c("interstitial_video_style.video_play_page.is_global_click");
            wVar.b = ((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.video_play_page.impression_close_seconds");
            wVar.c = ((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.video_play_page.close_click_seconds");
            wVar.d = ((sg.bigo.ads.ad.interstitial.a) this).b.c("interstitial_video_style.video_play_page.is_jump_layer");
            wVar.e = ((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.layer.impression_layer_close_seconds");
            return wVar;
        }
        ((sg.bigo.ads.ad.interstitial.a) this).d = true;
        wVar.f = mVar.c("video_play_page.media_view_clickable_switch");
        wVar.h = ((sg.bigo.ads.ad.interstitial.a) this).c.c("video_play_page.ad_component_clickable_switch");
        wVar.g = ((sg.bigo.ads.ad.interstitial.a) this).c.c("video_play_page.other_space_clickable_switch");
        wVar.i = ((sg.bigo.ads.ad.interstitial.a) this).c.a("video_play_page.click_type");
        wVar.k = ((sg.bigo.ads.ad.interstitial.a) this).c.c("layer.other_space_clickable_switch");
        wVar.l = ((sg.bigo.ads.ad.interstitial.a) this).c.a("layer.click_type");
        wVar.a = false;
        wVar.b = 0;
        wVar.c = ((sg.bigo.ads.ad.interstitial.a) this).c.a("video_play_page.force_staying_time");
        wVar.d = ((sg.bigo.ads.ad.interstitial.a) this).c.c("layer.is_show_layer");
        wVar.e = ((sg.bigo.ads.ad.interstitial.a) this).c.a("layer.force_staying_time");
        wVar.j = ((sg.bigo.ads.ad.interstitial.a) this).c.a("video_play_page.auto_click");
        wVar.m = ((sg.bigo.ads.ad.interstitial.a) this).c.a("video_play_page.time_for_auto_click", -1);
        wVar.n = ((sg.bigo.ads.ad.interstitial.a) this).c.a("video_play_page.time_for_show_backup", -1);
        return wVar;
    }

    public final void b(long j) {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            adCountDownButton.a(j);
        }
    }

    public void b(String str) {
        am();
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.13
            @Override // java.lang.Runnable
            public final void run() {
                y.this.l(4);
            }
        });
    }

    public final void c(boolean z) {
        super.c(z);
        ((sg.bigo.ads.ad.interstitial.a) this).q = z;
    }

    public final void d(int i) {
        super.d(i);
        if (c() != 0) {
            as();
            c(new Object[]{((sg.bigo.ads.ad.interstitial.a) this).u, ((sg.bigo.ads.ad.interstitial.a) this).v, Z()});
        }
        if (this.T.compareAndSet(true, false)) {
            b(new Object[]{((sg.bigo.ads.ad.interstitial.a) this).x, ((sg.bigo.ads.ad.interstitial.a) this).r, this.G, ((sg.bigo.ads.ad.interstitial.a) this).u, ((sg.bigo.ads.ad.interstitial.a) this).v, Z()});
            if (this.G.d) {
                c(new Object[]{((sg.bigo.ads.ad.interstitial.a) this).u, ((sg.bigo.ads.ad.interstitial.a) this).v, Z()});
            }
            e();
        }
    }

    public final void f(int i) {
        ViewGroup viewGroup;
        super.f(i);
        if (i != 9 || J() || (viewGroup = ((q) this).D) == null) {
            return;
        }
        viewGroup.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.9
            @Override // java.lang.Runnable
            public final void run() {
                if (((BaseAdActivityImpl) y.this).I.isFinishing()) {
                    return;
                }
                y.this.j();
            }
        }, 50L);
    }

    public boolean f(boolean z) {
        p pVar;
        k kVar;
        sg.bigo.ads.api.a.m mVar;
        String str;
        int iC = c();
        if (!J() && !((sg.bigo.ads.ad.interstitial.a) this).p.get() && iC == 0) {
            as();
            v();
            b(true);
            AdCountDownButton adCountDownButton = ((i) this).A;
            if (adCountDownButton != null) {
                adCountDownButton.d();
            }
            p pVar2 = ((sg.bigo.ads.ad.interstitial.a) this).r;
            if (pVar2 != null && (pVar2.y.a() || ((sg.bigo.ads.ad.interstitial.a) this).r.D)) {
                return false;
            }
            j();
            return !A();
        }
        if (iC == 0 || iC == 10) {
            as();
            if (iC == 10 || (pVar = ((sg.bigo.ads.ad.interstitial.a) this).r) == null || !(pVar.y.a() || ((sg.bigo.ads.ad.interstitial.a) this).r.D)) {
                l(2);
                return false;
            }
            f(10);
            return false;
        }
        if (iC == 5) {
            boolean zA = A();
            AdCountDownButton adCountDownButton2 = ((i) this).A;
            if (adCountDownButton2 != null) {
                adCountDownButton2.d();
                if (!zA) {
                    if (((sg.bigo.ads.ad.interstitial.a) this).d) {
                        mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
                        str = "endpage.close_click_seconds";
                    } else {
                        mVar = ((sg.bigo.ads.ad.interstitial.a) this).b;
                        str = "interstitial_video_style.endpage.impression_close_seconds";
                    }
                    a(((long) mVar.a(str)) * 1000);
                }
            }
            if (zA && (kVar = ((i) this).y) != null) {
                sg.bigo.ads.core.d.b.a(((s) kVar).E(), 9, this.R);
                return false;
            }
        }
        if (iC != 1 && iC != 7) {
            return z;
        }
        boolean zA2 = A();
        if (zA2) {
            sg.bigo.ads.core.d.b.a(((s) ((i) this).y).E(), 9, 10);
        }
        return z && !zA2;
    }

    public void g(@LayoutRes int i) {
        View viewFindViewById;
        sg.bigo.ads.ad.interstitial.a.a aVar;
        super.g(i);
        if (((q) this).D == null) {
            return;
        }
        if (ad() && (J() || ((sg.bigo.ads.ad.interstitial.a) this).p.get())) {
            Z().i();
        }
        a(aj());
        I();
        this.M = ((sg.bigo.ads.ad.interstitial.a) this).b.a("interstitial_video_style.video_play_page.cta_animation_show_way");
        k(i);
        sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) ((s) ((i) this).y).x.f();
        if (aj()) {
            if (((i) this).y != null && ar()) {
                a(((s) ((i) this).y).y);
                if (((i) this).y != null && ar() && (aVar = ((s) ((i) this).y).z) != null) {
                    aVar.a(new a(15));
                    aVar.a(new sg.bigo.ads.ad.interstitial.a.b.c.a() { // from class: sg.bigo.ads.ad.interstitial.y.21
                        public final void a(sg.bigo.ads.common.i iVar, sg.bigo.ads.api.core.e eVar) {
                            ((s) ((i) y.this).y).x.a(iVar, 15, 9, eVar);
                        }
                    });
                    sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "begin to preload EndPageCompanion resource : ".concat(String.valueOf(aVar)));
                    aVar.a(((BaseAdActivityImpl) this).I);
                }
            }
        } else if (((sg.bigo.ads.ad.interstitial.a) this).p.get() && aVar2.bh()) {
            af();
        }
        if (((sg.bigo.ads.ad.interstitial.a) this).p.get() && aVar2.bg() == null) {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.17
                @Override // java.lang.Runnable
                public final void run() {
                    p pVar = ((sg.bigo.ads.ad.interstitial.a) y.this).r;
                    if (pVar != null) {
                        pVar.d();
                    }
                }
            });
            if (!aq() || (viewFindViewById = ((q) this).D.findViewById(R.id.inter_ad_info)) == null) {
                return;
            }
            viewFindViewById.setVisibility(0);
            return;
        }
        sg.bigo.ads.common.utils.n nVar = ((sg.bigo.ads.ad.interstitial.a) this).u;
        if (nVar != null) {
            nVar.c();
        }
        sg.bigo.ads.common.utils.n nVar2 = ((sg.bigo.ads.ad.interstitial.a) this).v;
        if (nVar2 != null) {
            nVar2.c();
        }
    }

    public void h() {
        VideoController videoControllerAa;
        super.h();
        int iC = c();
        if (iC != 10) {
            if (!(((sg.bigo.ads.ad.interstitial.a) this).p.get() && ((sg.bigo.ads.core.a.a) ((s) ((i) this).y).x.f()).bg() == null)) {
                sg.bigo.ads.common.utils.n nVar = ((sg.bigo.ads.ad.interstitial.a) this).u;
                if (nVar != null && nVar.e()) {
                    ((sg.bigo.ads.ad.interstitial.a) this).u.c();
                }
                sg.bigo.ads.common.utils.n nVar2 = ((sg.bigo.ads.ad.interstitial.a) this).v;
                if (nVar2 != null && nVar2.e()) {
                    ((sg.bigo.ads.ad.interstitial.a) this).v.c();
                }
            }
        }
        sg.bigo.ads.ad.interstitial.a.b bVar = ((s) ((i) this).y).y;
        if (bVar != null) {
            bVar.f.c();
        }
        sg.bigo.ads.ad.interstitial.c.a aVar = this.S;
        if (aVar != null) {
            aVar.b();
        }
        this.G.a(false);
        if ((iC == 0 || iC == 3) && (videoControllerAa = aa()) != null && videoControllerAa.isPaused() && this.V) {
            videoControllerAa.play();
            this.V = false;
        }
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null && !adCountDownButton.c) {
            adCountDownButton.c();
        }
        sg.bigo.ads.common.utils.n nVar3 = ((sg.bigo.ads.ad.interstitial.a) this).x;
        if (nVar3 != null && nVar3.e()) {
            ((sg.bigo.ads.ad.interstitial.a) this).x.c();
        }
        sg.bigo.ads.common.utils.n nVar4 = ((sg.bigo.ads.ad.interstitial.a) this).w;
        if (nVar4 == null || !nVar4.e()) {
            return;
        }
        ((sg.bigo.ads.ad.interstitial.a) this).w.c();
    }

    @CallSuper
    public void i(boolean z) {
        sg.bigo.ads.common.t.a.a(0, 4, "RichInterstitialVideoActivityImpl", "backup image loaded when show default backup style, so cancel this timer, isVideoReady=".concat(String.valueOf(z)));
        sg.bigo.ads.common.utils.n nVar = ((sg.bigo.ads.ad.interstitial.a) this).x;
        if (nVar != null) {
            nVar.b();
            ((sg.bigo.ads.ad.interstitial.a) this).x = null;
        }
        sg.bigo.ads.common.utils.n nVar2 = ((sg.bigo.ads.ad.interstitial.a) this).w;
        if (nVar2 != null) {
            nVar2.b();
            ((sg.bigo.ads.ad.interstitial.a) this).w = null;
        }
    }

    public void j() {
        super.j();
        sg.bigo.ads.common.utils.n nVar = ((sg.bigo.ads.ad.interstitial.a) this).u;
        if (nVar != null) {
            nVar.d();
        }
        sg.bigo.ads.common.utils.n nVar2 = ((sg.bigo.ads.ad.interstitial.a) this).v;
        if (nVar2 != null) {
            nVar2.d();
        }
        sg.bigo.ads.common.utils.n nVar3 = ((sg.bigo.ads.ad.interstitial.a) this).w;
        if (nVar3 != null) {
            nVar3.d();
        }
        sg.bigo.ads.common.utils.n nVar4 = ((sg.bigo.ads.ad.interstitial.a) this).x;
        if (nVar4 != null) {
            nVar4.d();
        }
        sg.bigo.ads.ad.interstitial.a.b bVar = ((s) ((i) this).y).y;
        if (bVar != null) {
            bVar.f.d();
        }
        sg.bigo.ads.ad.interstitial.c.a aVar = this.S;
        if (aVar != null) {
            aVar.c();
        }
        boolean z = false;
        this.G.b(false);
        VideoController videoControllerAa = aa();
        if (videoControllerAa != null && videoControllerAa.isPlaying()) {
            z = true;
        }
        this.V = z;
        if (z) {
            videoControllerAa.pause();
        }
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton == null || adCountDownButton.c) {
            return;
        }
        adCountDownButton.b();
    }

    public void k(int i) {
        sg.bigo.ads.api.a.m mVar;
        String str;
        RoundedFrameLayout roundedFrameLayout;
        if (Z() instanceof sg.bigo.ads.ad.interstitial.d.a) {
            return;
        }
        e(i);
        View viewFindViewById = ((q) this).D.findViewById(R.id.inter_ad_info);
        if (viewFindViewById != null) {
            int i2 = o().a;
            if (i2 > 0) {
                Context context = viewFindViewById.getContext();
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = sg.bigo.ads.common.utils.e.a(context, 10);
                    marginLayoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 10);
                    marginLayoutParams.bottomMargin = sg.bigo.ads.common.utils.e.a(context, i2);
                }
                View viewFindViewById2 = ((q) this).D.findViewById(R.id.inter_ad_info_background);
                if (viewFindViewById2 != null) {
                    if (viewFindViewById2 instanceof RoundedFrameLayout) {
                        roundedFrameLayout = (RoundedFrameLayout) viewFindViewById2;
                        roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 16));
                    }
                } else if (viewFindViewById instanceof RoundedFrameLayout) {
                    roundedFrameLayout = (RoundedFrameLayout) viewFindViewById;
                    roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 16));
                }
            }
            if (t() || M()) {
                this.H = true;
                at();
                return;
            }
            if (((sg.bigo.ads.ad.interstitial.a) this).d) {
                mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
                str = "video_play_page.ad_component_show_time";
            } else {
                mVar = ((sg.bigo.ads.ad.interstitial.a) this).b;
                str = "interstitial_video_style.video_play_page.impression_ad_seconds";
            }
            ((sg.bigo.ads.ad.interstitial.a) this).u = new AnonymousClass18(((long) mVar.a(str)) * 1000, viewFindViewById);
        }
    }

    public void l(int i) {
        View viewFindViewById;
        v();
        boolean z = true;
        b(!((sg.bigo.ads.ad.interstitial.a) this).p.get());
        final sg.bigo.ads.ad.interstitial.a.b bVar = ((s) ((i) this).y).y;
        if (J() && aj() && bVar != null && !bVar.b && bVar.a) {
            if (bVar.b()) {
                a(i, bVar);
                return;
            }
            if (sg.bigo.ads.api.a.i.a.p().a()) {
                Runnable runnable = this.Q;
                if (runnable == null) {
                    runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.7
                        @Override // java.lang.Runnable
                        public final void run() {
                            sg.bigo.ads.common.n.d.a(y.this.P);
                            bVar.a(this);
                            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.7.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                    y.this.a(7, bVar);
                                }
                            });
                        }
                    };
                    this.Q = runnable;
                }
                bVar.c = runnable;
                int iB = sg.bigo.ads.api.a.i.a.p().b();
                if (((q) this).D != null && c() == 0 && c() == 10) {
                    f(4);
                    ax();
                    k(false);
                    z();
                    ViewGroup viewGroup = ((q) this).D;
                    if (viewGroup != null && (viewFindViewById = viewGroup.findViewById(R.id.inter_layout_playable_loading)) != null) {
                        viewFindViewById.setVisibility(0);
                        if (iB <= 0) {
                            iB = 1;
                        }
                        Runnable runnable2 = this.P;
                        if (runnable2 == null) {
                            runnable2 = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.8
                                public final /* synthetic */ int b = 7;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (sg.bigo.ads.ad.c.a(((i) y.this).y)) {
                                        return;
                                    }
                                    if (y.this.Q != null) {
                                        bVar.a(y.this.Q);
                                    }
                                    y.this.m(this.b);
                                }
                            };
                            this.P = runnable2;
                        }
                        sg.bigo.ads.common.n.d.a(2, runnable2, ((long) iB) * 1000);
                    }
                    sg.bigo.ads.core.d.b.a(((s) ((i) this).y).E(), c(), 7);
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            } else if (a(i, bVar)) {
                return;
            }
        }
        m(i);
    }

    public void m() {
        super.m();
        sg.bigo.ads.ad.interstitial.b.a aVar = this.G;
        sg.bigo.ads.ad.b.c cVar = ((s) ((i) this).y).x;
        w wVar = ((sg.bigo.ads.ad.interstitial.a) this).h;
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).d ? ((sg.bigo.ads.ad.interstitial.a) this).c : null;
        aVar.a = cVar;
        aVar.b = wVar;
        aVar.c = mVar != null ? mVar.a("video_play_page.countdown_way", 1) : 1;
        this.G.g = this;
        if (!((sg.bigo.ads.ad.interstitial.a) this).d || ((sg.bigo.ads.ad.interstitial.a) this).c == null) {
            return;
        }
        if (J() || ((sg.bigo.ads.ad.interstitial.a) this).p.get()) {
            this.S = sg.bigo.ads.ad.interstitial.c.a.a(((q) this).C, ((sg.bigo.ads.ad.interstitial.a) this).c, ((s) ((i) this).y).D(), ((sg.bigo.ads.ad.interstitial.a) this).s, aq());
        }
    }

    public final void m(int i) {
        if (((q) this).D == null) {
            return;
        }
        if (c() != 0 && c() != 10 && c() != 4) {
            sg.bigo.ads.common.t.a.a(0, "RichInterstitialVideoActivityImpl", "end page can be shown but current page is not main or playable loading or mid page.");
            return;
        }
        if (!J() && !((sg.bigo.ads.ad.interstitial.a) this).p.get()) {
            A();
            return;
        }
        this.Y.a();
        ax();
        f(p(i));
        sg.bigo.ads.core.d.b.a(((s) ((i) this).y).E(), c(), i);
    }

    public final void r() {
        final VideoController videoController;
        Button button;
        super.r();
        final sg.bigo.ads.ad.b.c cVar = ((q) this).C;
        if (cVar == null || (videoController = cVar.getVideoController()) == null) {
            return;
        }
        t tVarZ = Z();
        final boolean zN = tVarZ instanceof sg.bigo.ads.ad.interstitial.d.a ? ((sg.bigo.ads.ad.interstitial.d.a) tVarZ).n() : false;
        ((q) this).E = (Button) o(R.id.inter_btn_mute);
        if (!((sg.bigo.ads.ad.interstitial.a) this).p.get() && (button = ((q) this).E) != null && !zN) {
            button.setVisibility(0);
            j(videoController.isMuted());
            ((q) this).E.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.y.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoController videoController2 = videoController;
                    videoController2.mute(!videoController2.isMuted());
                }
            });
        }
        videoController.setVideoLifeCallback(new sg.bigo.ads.ad.interstitial.b.a.1(this.G, new VideoController.b() { // from class: sg.bigo.ads.ad.interstitial.y.12
            public final void a() {
                y.this.ak();
            }

            public final void b() {
                y.this.am();
            }

            public final void onMuteChange(boolean z) {
                y.this.j(z);
            }

            public final void onVideoEnd() {
            }

            public final void onVideoPause() {
                p pVar = ((sg.bigo.ads.ad.interstitial.a) y.this).r;
                if (pVar != null) {
                    pVar.d();
                }
            }

            public final void onVideoPlay() {
                p pVar = ((sg.bigo.ads.ad.interstitial.a) y.this).r;
                if (pVar != null) {
                    pVar.c();
                }
                if (y.this.c() == 10) {
                    y.this.al();
                }
            }

            public final void onVideoStart() {
                Context context;
                int i;
                if (((sg.bigo.ads.ad.interstitial.a) y.this).p.compareAndSet(true, false)) {
                    AdCountDownButton adCountDownButton = ((i) y.this).A;
                    if (adCountDownButton != null) {
                        adCountDownButton.d();
                        ((i) y.this).A.setTakeoverTickEvent(true);
                        y yVar = y.this;
                        yVar.G.h = true;
                        yVar.y();
                    }
                    videoController.notifyPlayViewRegister();
                    y.this.H();
                    sg.bigo.ads.common.utils.n nVar = ((sg.bigo.ads.ad.interstitial.a) y.this).x;
                    if (nVar != null) {
                        nVar.b();
                        ((sg.bigo.ads.ad.interstitial.a) y.this).x = null;
                    }
                    y yVar2 = y.this;
                    if (((sg.bigo.ads.ad.interstitial.a) yVar2).q) {
                        sg.bigo.ads.common.utils.n nVar2 = ((sg.bigo.ads.ad.interstitial.a) yVar2).u;
                        if (nVar2 != null) {
                            nVar2.c();
                        }
                        sg.bigo.ads.common.utils.n nVar3 = ((sg.bigo.ads.ad.interstitial.a) y.this).v;
                        if (nVar3 != null) {
                            nVar3.c();
                        }
                    }
                    Button button2 = ((q) y.this).E;
                    if (button2 != null && !zN) {
                        button2.setVisibility(0);
                    }
                    y yVar3 = y.this;
                    if (((q) yVar3).D != null) {
                        t tVarZ2 = yVar3.Z();
                        y yVar4 = y.this;
                        ViewGroup viewGroup = ((q) yVar4).D;
                        int iY = yVar4.Y();
                        sg.bigo.ads.api.core.c.d popPage = tVarZ2.c.getPopPage();
                        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.inter_icon);
                        if (imageView != null && !tVarZ2.c.hasIcon()) {
                            String strA = popPage == null ? "" : popPage.a();
                            if (sg.bigo.ads.common.utils.q.a(strA) || !URLUtil.isNetworkUrl(strA)) {
                                if (iY == 2) {
                                    context = imageView.getContext();
                                    i = R.drawable.bigo_ad_icon_default;
                                } else if (iY == 1) {
                                    tVarZ2.a(imageView);
                                } else if (iY == 3) {
                                    context = imageView.getContext();
                                    i = R.drawable.bigo_ad_icon_novideo_default;
                                }
                                imageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, i));
                            } else {
                                sg.bigo.ads.ad.b.c cVar2 = tVarZ2.c;
                                sg.bigo.ads.common.p.e.a(((sg.bigo.ads.ad.c) cVar2).b.e, strA, ((sg.bigo.ads.core.a.a) cVar2.f()).al(), new t.10(tVarZ2, imageView));
                            }
                        }
                        y.this.I();
                    }
                    y.this.j(videoController.isMuted());
                    Button button3 = ((q) y.this).E;
                    if (button3 != null) {
                        button3.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.y.12.1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                VideoController videoController2 = videoController;
                                videoController2.mute(!videoController2.isMuted());
                            }
                        });
                    }
                }
                if ((cVar instanceof sg.bigo.ads.ad.b.d) && (y.this.K() || y.this.L())) {
                    ((sg.bigo.ads.ad.b.d) cVar).K = true;
                }
                t tVarZ3 = y.this.Z();
                tVarZ3.d();
                if (tVarZ3 instanceof sg.bigo.ads.ad.interstitial.d.a) {
                    ((sg.bigo.ads.ad.interstitial.d.a) tVarZ3).p();
                }
                if (y.this.S != null) {
                    y.this.S.c(y.this);
                }
                y yVar5 = y.this;
                sg.bigo.ads.ad.interstitial.g.a aVar = ((sg.bigo.ads.ad.interstitial.a) yVar5).t;
                if (aVar != null) {
                    aVar.c(yVar5);
                }
            }
        }));
        videoController.setLoadHTMLCallback(new VideoController.c() { // from class: sg.bigo.ads.ad.interstitial.y.15
            public final void a() {
                y.this.af();
            }
        });
        videoController.setProgressChangeListener(new sg.bigo.ads.ad.interstitial.b.a.2(this.G, new VideoController.d() { // from class: sg.bigo.ads.ad.interstitial.y.16
            public final void a(int i, int i2) {
                t tVarZ2 = y.this.Z();
                tVarZ2.d();
                if (tVarZ2 instanceof sg.bigo.ads.ad.interstitial.d.a) {
                    ((sg.bigo.ads.ad.interstitial.d.a) tVarZ2).p();
                }
                if (y.this.S != null) {
                    y.this.S.c(y.this);
                }
                y yVar = y.this;
                sg.bigo.ads.ad.interstitial.g.a aVar = ((sg.bigo.ads.ad.interstitial.a) yVar).t;
                if (aVar != null) {
                    aVar.c(yVar);
                }
                if (!y.this.N) {
                    y yVar2 = y.this;
                    if (!((sg.bigo.ads.ad.interstitial.a) yVar2).d && yVar2.M == 2 && i / i2 >= ((sg.bigo.ads.ad.interstitial.a) y.this).b.b("interstitial_video_style.video_play_page.cta_animation_show_wait_progress")) {
                        y.this.au();
                    }
                }
                y yVar3 = y.this;
                if (((sg.bigo.ads.ad.interstitial.a) yVar3).c == null || yVar3.N) {
                    return;
                }
                y yVar4 = y.this;
                if (((sg.bigo.ads.ad.interstitial.a) yVar4).d && ((sg.bigo.ads.ad.interstitial.a) yVar4).c.c("video_play_page.is_cta_show_animation")) {
                    y.this.au();
                }
            }
        }));
        videoController.setBackupLoadCallback(this);
    }

    public void s() {
        p pVar;
        if (((sg.bigo.ads.core.a.a) ((s) ((i) this).y).x.f()).ba() && (pVar = ((sg.bigo.ads.ad.interstitial.a) this).r) != null && pVar.y.a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.y.14
            @Override // java.lang.Runnable
            public final void run() {
                y.this.l(1);
            }
        })) {
            sg.bigo.ads.common.t.a.a(0, 3, "RichInterstitialVideoActivityImpl", "backup image show mid_page success");
        } else {
            l(4);
        }
    }

    public final boolean t() {
        int iA;
        sg.bigo.ads.api.a.m mVar = ((sg.bigo.ads.ad.interstitial.a) this).c;
        if (mVar != null) {
            iA = ((sg.bigo.ads.ad.interstitial.a) this).d ? mVar.a("video_play_page.ad_component_layout") : 1;
        } else {
            iA = 0;
        }
        if (iA == 6 || iA == 7) {
            return !aq();
        }
        return iA == 8;
    }

    public void x() {
        super.x();
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton != null) {
            adCountDownButton.setShowCloseButtonInCountdown(true);
            ((i) this).A.setTakeoverTickEvent(!((sg.bigo.ads.ad.interstitial.a) this).p.get());
            this.G.h = true ^ ((sg.bigo.ads.ad.interstitial.a) this).p.get();
            if (K()) {
                j(R.drawable.bigo_ad_ic_close);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045 */
    /* JADX WARN: Code duplicated, block: B:28:0x0049 */
    /* JADX WARN: Code duplicated, block: B:29:0x004c */
    /* JADX WARN: Code duplicated, block: B:31:0x004f */
    /* JADX WARN: Code duplicated, block: B:32:0x0058 */
    public final void y() {
        w wVar;
        int i;
        long jA;
        long j;
        super.y();
        if (c() == 0) {
            sg.bigo.ads.ad.interstitial.b.a aVar = this.G;
            if (aVar.a() && aVar.h) {
                sg.bigo.ads.common.utils.n nVar = aVar.f;
                if (nVar != null) {
                    nVar.b();
                }
                sg.bigo.ads.ad.b.c cVar = aVar.a;
                sg.bigo.ads.core.a.a aVar2 = cVar != null ? (sg.bigo.ads.core.a.a) cVar.f() : null;
                if (aVar2 == null) {
                    wVar = aVar.b;
                    if (wVar != null) {
                        i = wVar.c;
                    } else {
                        i = 0;
                    }
                    if (i < 0) {
                        jA = sg.bigo.ads.common.utils.r.a.a(15);
                    } else {
                        jA = ((long) i) * 1000;
                    }
                    j = jA;
                } else {
                    sg.bigo.ads.api.core.n nVarAU = aVar2.aU();
                    long j2 = nVarAU != null ? nVarAU.c : 0L;
                    if (j2 > 0) {
                        j = j2;
                    } else {
                        jA = aVar2.aT();
                        if (jA <= 0) {
                            wVar = aVar.b;
                            if (wVar != null) {
                                i = wVar.c;
                            } else {
                                i = 0;
                            }
                            if (i < 0) {
                                jA = sg.bigo.ads.common.utils.r.a.a(15);
                            } else {
                                jA = ((long) i) * 1000;
                            }
                        }
                        j = jA;
                    }
                }
                sg.bigo.ads.ad.interstitial.b.a.3 r8 = new sg.bigo.ads.ad.interstitial.b.a.3(aVar, j, sg.bigo.ads.common.utils.r.a.a(1));
                aVar.f = r8;
                r8.c();
            }
        }
    }
}
