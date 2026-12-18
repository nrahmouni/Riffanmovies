package sg.bigo.ads.ad.splash.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.q;
import sg.bigo.ads.ad.interstitial.r;
import sg.bigo.ads.ad.interstitial.w;
import sg.bigo.ads.ad.splash.a.i.AnonymousClass4;
import sg.bigo.ads.ad.splash.a.i.AnonymousClass5;
import sg.bigo.ads.ad.splash.a.i.AnonymousClass9;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.common.p;
import sg.bigo.ads.common.view.Indicator;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.common.view.ViewFlow;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e extends b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private i f53l;

    public e(@NonNull sg.bigo.ads.api.core.g gVar, @NonNull m mVar, @Nullable m mVar2, @NonNull sg.bigo.ads.ad.splash.b bVar) {
        super(gVar, mVar, mVar2, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:92:0x034e */
    public final void a(boolean z, @NonNull ViewGroup viewGroup, int i) {
        int i2;
        boolean z2;
        T t;
        MediaView.a aVarB;
        boolean z3;
        super.a(z, viewGroup, i);
        if (!z) {
            View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_second_tag");
            if (viewFindViewWithTag instanceof ImageView) {
                viewGroup.removeView(viewFindViewWithTag);
                return;
            }
            return;
        }
        if (this.f53l == null) {
            w wVar = new w();
            m mVar = ((b) this).c;
            if (mVar != null) {
                wVar.f = mVar.c("video_play_page.media_view_clickable_switch");
                wVar.h = ((b) this).c.c("video_play_page.ad_component_clickable_switch");
                wVar.g = ((b) this).c.c("video_play_page.other_space_clickable_switch");
                wVar.i = ((b) this).c.a("video_play_page.click_type");
                wVar.k = ((b) this).c.c("layer.other_space_clickable_switch");
                wVar.l = ((b) this).c.a("layer.click_type");
                wVar.a = false;
                wVar.b = 0;
                wVar.c = ((b) this).c.a("video_play_page.force_staying_time");
                wVar.d = ((b) this).c.c("layer.is_show_layer");
                wVar.e = ((b) this).c.a("layer.force_staying_time");
                wVar.j = ((b) this).c.a("video_play_page.auto_click");
                wVar.m = ((b) this).c.a("video_play_page.time_for_auto_click", -1);
                wVar.n = ((b) this).c.a("video_play_page.time_for_show_backup", -1);
            } else {
                wVar.j = 1;
                wVar.a = ((b) this).b.c("interstitial_video_style.video_play_page.is_global_click");
                wVar.b = ((b) this).b.a("interstitial_video_style.video_play_page.impression_close_seconds");
                wVar.c = ((b) this).b.a("interstitial_video_style.video_play_page.close_click_seconds");
                wVar.d = ((b) this).b.c("interstitial_video_style.video_play_page.is_jump_layer");
                wVar.e = ((b) this).b.a("interstitial_video_style.layer.impression_layer_close_seconds");
            }
            sg.bigo.ads.ad.b.c cVar = ((b) this).h.w;
            m mVar2 = ((b) this).c;
            if (mVar2 == null) {
                mVar2 = ((b) this).b;
            }
            this.f53l = new i(cVar, viewGroup, wVar, sg.bigo.ads.ad.interstitial.multi_img.b.c(cVar, mVar2));
        }
        i iVar = this.f53l;
        Context context = iVar.m.getContext();
        List listA = iVar.h.a();
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = iVar.h;
        boolean z4 = bVar.e;
        sg.bigo.ads.ad.interstitial.multi_img.d dVar = bVar.b;
        sg.bigo.ads.ad.interstitial.multi_img.c cVar2 = bVar.d;
        p pVarA = r.a(iVar.f55l);
        iVar.c = (ViewFlow) iVar.m.findViewById(R.id.inter_media_ad_view_flow);
        iVar.d = (Indicator) iVar.m.findViewById(R.id.vf_indicator);
        m mVar3 = iVar.h.a;
        int iA = mVar3 == null ? 1 : sg.bigo.ads.ad.interstitial.multi_img.e.a(mVar3.a("video_play_page.background_colour"));
        if (iA == 4 || iA == 5) {
            iVar.f = new sg.bigo.ads.ad.interstitial.multi_img.a(iVar.m, iVar.c, iVar.n, iA);
        }
        int i3 = iA;
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar2 = new sg.bigo.ads.ad.interstitial.multi_img.view.b(context, cVar2, false, iVar.d(), i3);
        iVar.g = bVar2;
        iVar.e = bVar2.f48j;
        ((MediaView) bVar2.f49l).setImageBlurBorder(false);
        iVar.g.a(pVarA.b, pVarA.c);
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar3 = iVar.g;
        bVar3.s = true;
        if (bVar3.c()) {
            if (((sg.bigo.ads.core.a.a) iVar.f55l.f()).aQ()) {
                Set<sg.bigo.ads.ad.interstitial.multi_img.view.d> set = i.f54j;
                synchronized (set) {
                    set.add(iVar.g);
                }
            }
            if (iVar.f != null) {
                iVar.g.r = iVar.new AnonymousClass4();
            }
        }
        iVar.c.setDividerWidth(sg.bigo.ads.common.utils.e.a(context, dVar.f));
        iVar.c.setContentMaxWidthSpace(sg.bigo.ads.common.utils.e.a(context, dVar.i));
        iVar.c.setViewStyle(dVar.j);
        iVar.c.setOnItemChangeListener(new sg.bigo.ads.ad.interstitial.multi_img.f(dVar, iVar.d, iVar.f));
        int i4 = 0;
        int i5 = 0;
        while (i4 < listA.size()) {
            String str = (String) listA.get(i4);
            if (!TextUtils.isEmpty(str) && URLUtil.isNetworkUrl(str)) {
                i5++;
                iVar.a(context, cVar2, i3, str, ((sg.bigo.ads.core.a.a) iVar.f55l.f()).al());
            }
            i4++;
            dVar = dVar;
            z4 = z4;
        }
        sg.bigo.ads.ad.interstitial.multi_img.d dVar2 = dVar;
        if (z4) {
            i5++;
            sg.bigo.ads.ad.splash.a.a(iVar.f55l, iVar.new AnonymousClass5(iVar.a(context, cVar2, i3, null, false)));
        }
        sg.bigo.ads.ad.interstitial.multi_img.d dVar3 = sg.bigo.ads.ad.interstitial.multi_img.d.c;
        int i6 = dVar2 == dVar3 ? i5 >> 1 : 0;
        ViewFlow.b bVar4 = new ViewFlow.b();
        bVar4.a = pVarA.b;
        bVar4.b = pVarA.c;
        bVar4.c = true;
        bVar4.d = cVar2.d;
        iVar.c.addView(iVar.e, Math.max(0, i6), bVar4);
        int i7 = i.AnonymousClass2.a[dVar2.ordinal()];
        int i8 = 3;
        if (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4) {
            i.AnonymousClass9 anonymousClass9 = iVar.new AnonymousClass9();
            sg.bigo.ads.ad.interstitial.multi_img.view.c cVar3 = new sg.bigo.ads.ad.interstitial.multi_img.view.c(context, true);
            iVar.o = cVar3;
            iVar.c.setStartView(cVar3.a);
            iVar.c.setOnStartViewShowListener(anonymousClass9);
            sg.bigo.ads.ad.interstitial.multi_img.view.c cVar4 = new sg.bigo.ads.ad.interstitial.multi_img.view.c(context, false);
            iVar.p = cVar4;
            iVar.c.setEndView(cVar4.a);
            iVar.c.setOnEndViewShowListener(anonymousClass9);
        }
        int iA2 = dVar2 == dVar3 ? iVar.c.a(iVar.e) : 0;
        iVar.c.b(iA2);
        sg.bigo.ads.ad.interstitial.multi_img.a aVar = iVar.f;
        if (aVar != null) {
            aVar.b(iA2);
        }
        MediaView mediaView = (MediaView) iVar.g.f49l;
        sg.bigo.ads.ad.b.c cVar5 = iVar.f55l;
        cVar5.H = iVar.i.i;
        cVar5.a(iVar.m, mediaView, null, null, null, 8, new View[]{null});
        int i9 = iVar.i.i;
        View viewFindViewById = iVar.m.findViewById(R.id.inter_media_container);
        sg.bigo.ads.ad.b.a.a(viewFindViewById, 9);
        sg.bigo.ads.ad.b.a.a(iVar.c, 9);
        if (iVar.i.g) {
            sg.bigo.ads.ad.interstitial.multi_img.view.b bVar5 = iVar.g;
            if (bVar5 != null) {
                ((MediaView) bVar5.f49l).setOtherClickAreaClick(true);
            }
            sg.bigo.ads.ad.b.a.a(iVar.m, viewFindViewById, 8, iVar.f55l, i9);
            sg.bigo.ads.ad.b.a.a(iVar.m, iVar.c, 8, iVar.f55l, i9);
        } else {
            sg.bigo.ads.ad.interstitial.multi_img.view.b bVar6 = iVar.g;
            if (bVar6 != null) {
                i2 = 0;
                ((MediaView) bVar6.f49l).setOtherClickAreaClick(false);
            } else {
                i2 = 0;
            }
            ViewGroup viewGroup2 = iVar.m;
            sg.bigo.ads.core.adview.h hVar = q.F;
            sg.bigo.ads.ad.b.a.a(viewGroup2, viewFindViewById, 8, hVar, i2);
            sg.bigo.ads.ad.b.a.a(iVar.m, iVar.c, 8, hVar, i2);
        }
        if (iVar.e()) {
            i8 = i9;
            z2 = false;
        } else {
            int iA3 = iVar.h.a.a("video_play_page.multi_click_type");
            if (iA3 == 2) {
                z2 = false;
            } else if (iA3 != 3) {
                i8 = i9;
                z2 = false;
            } else {
                z2 = i9 == 1 || i9 == 2;
            }
        }
        boolean z5 = iVar.i.f;
        sg.bigo.ads.ad.interstitial.multi_img.view.b bVar7 = iVar.g;
        if (bVar7 != null && (t = bVar7.f49l) != 0) {
            ViewGroup viewGroup3 = iVar.m;
            sg.bigo.ads.ad.b.c cVar6 = iVar.f55l;
            if (z2) {
                sg.bigo.ads.ad.b.a.a(viewGroup3, t, 8, cVar6, iVar.k);
            } else {
                sg.bigo.ads.ad.b.a.a(viewGroup3, t, 8, cVar6, i8);
            }
            if (z5) {
                ((MediaView) iVar.g.f49l).setMediaAreaClickable(true);
                aVarB = ((MediaView) iVar.g.f49l).b();
                z3 = false;
            } else {
                ((MediaView) iVar.g.f49l).setMediaAreaClickable(false);
                aVarB = ((MediaView) iVar.g.f49l).b();
                z3 = true;
            }
            aVarB.a(z3);
        }
        Iterator it = iVar.c.getItems().iterator();
        while (it.hasNext()) {
            Object tag = ((View) it.next()).getTag(sg.bigo.ads.ad.interstitial.multi_img.view.d.e);
            if (tag instanceof sg.bigo.ads.ad.interstitial.multi_img.view.d) {
                sg.bigo.ads.ad.interstitial.multi_img.view.d dVar4 = (sg.bigo.ads.ad.interstitial.multi_img.view.d) tag;
                sg.bigo.ads.ad.b.a.a(dVar4.f48j, 5);
                ViewGroup viewGroup4 = iVar.m;
                RoundedFrameLayout roundedFrameLayout = dVar4.f48j;
                if (z5) {
                    sg.bigo.ads.ad.b.c cVar7 = iVar.f55l;
                    if (z2) {
                        sg.bigo.ads.ad.b.a.a(viewGroup4, roundedFrameLayout, 8, cVar7, iVar.k);
                    } else {
                        sg.bigo.ads.ad.b.a.a(viewGroup4, roundedFrameLayout, 8, cVar7, i8);
                    }
                } else {
                    sg.bigo.ads.ad.b.a.a(viewGroup4, roundedFrameLayout, 8, q.F, 0);
                }
            }
        }
        iVar.f();
        a(this.f53l.f56q);
        m mVar4 = ((b) this).c;
        if (mVar4 != null) {
            int iA4 = mVar4.a("video_play_page.background_colour");
            TextView textView = (TextView) viewGroup.findViewById(R.id.bigo_ad_splash_title);
            if (textView != null) {
                this.f53l.n.b(textView);
            }
            if (1 == iA4) {
                this.f53l.n.a(-1);
                i iVar2 = this.f53l;
                sg.bigo.ads.ad.interstitial.multi_img.view.c cVar8 = iVar2.o;
                if (cVar8 != null) {
                    cVar8.a(false);
                }
                sg.bigo.ads.ad.interstitial.multi_img.view.c cVar9 = iVar2.p;
                if (cVar9 != null) {
                    cVar9.a(false);
                }
                i iVar3 = this.f53l;
                int iB = sg.bigo.ads.common.utils.q.b("#80202124", -7829368);
                Indicator indicator = iVar3.d;
                if (indicator != null) {
                    indicator.setColorSelected(-16777216);
                    iVar3.d.setColor(iB);
                }
            }
        }
    }

    public final void c() {
        super.c();
        i iVar = this.f53l;
        if (iVar != null) {
            iVar.f56q = null;
            this.f53l = null;
        }
    }

    public final int e() {
        return R.layout.bigo_ad_splash_style_3_multi_img;
    }
}
