package sg.bigo.ads.common.form;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import sg.bigo.ads.R;
import sg.bigo.ads.api.a.e;
import sg.bigo.ads.api.a.f;
import sg.bigo.ads.common.form.render.a.d;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.HeightScrollView;
import sg.bigo.ads.common.view.Indicator;
import sg.bigo.ads.common.view.ViewFlow;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {

    @NonNull
    public final sg.bigo.ads.common.form.render.b a;

    @NonNull
    public final RelativeLayout b;

    @NonNull
    public final ViewFlow c;

    @NonNull
    public final Indicator d;

    @NonNull
    public final LinearLayout e;

    private c(@NonNull RelativeLayout relativeLayout, @NonNull sg.bigo.ads.common.form.render.b bVar) {
        this.b = relativeLayout;
        this.a = bVar;
        this.c = (ViewFlow) relativeLayout.findViewById(R.id.inter_image_view_flow);
        this.d = (Indicator) relativeLayout.findViewById(R.id.inter_image_indicator);
        this.e = (LinearLayout) relativeLayout.findViewById(R.id.inter_form_content);
    }

    public static c a(Context context, @NonNull e eVar, @Nullable Map<String, Object> map, boolean z, int i, int i2, sg.bigo.ads.common.form.render.b.a aVar) {
        ViewGroup.LayoutParams layoutParams;
        int iA;
        RelativeLayout relativeLayout;
        sg.bigo.ads.common.form.render.b bVar = new sg.bigo.ads.common.form.render.b(context, eVar, map, i, i2, aVar);
        sg.bigo.ads.common.form.render.a.a bVar2 = null;
        View view = null;
        RelativeLayout relativeLayout2 = (RelativeLayout) sg.bigo.ads.common.utils.a.a(bVar.a, sg.bigo.ads.common.form.render.a.a(3), null, false);
        bVar.e = relativeLayout2;
        if (relativeLayout2 == null) {
            relativeLayout = null;
        } else {
            if (z) {
                sg.bigo.ads.common.form.render.c.a(relativeLayout2, bVar.a, bVar.b, bVar, 5);
            } else {
                sg.bigo.ads.common.form.render.b.a((TextView) relativeLayout2.findViewById(R.id.inter_form_content_title), bVar.b.a());
                sg.bigo.ads.common.form.render.b.a((TextView) bVar.e.findViewById(R.id.inter_form_content_description), bVar.b.b());
                RelativeLayout relativeLayout3 = bVar.e;
                e eVar2 = bVar.b;
                int i3 = 1;
                if (eVar2.k() == null || !q.b(eVar2.k().c())) {
                    ViewGroup viewGroup = (ViewGroup) relativeLayout3.findViewById(R.id.inter_form_icon_layout);
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                    ViewGroup viewGroup2 = (ViewGroup) relativeLayout3.findViewById(R.id.inter_form_content_layout);
                    if (viewGroup2 != null) {
                        viewGroup2.setPadding(0, 0, 0, 0);
                    }
                } else {
                    ImageView imageView = (ImageView) relativeLayout3.findViewById(R.id.inter_form_content_icon);
                    if (imageView != null) {
                        new sg.bigo.ads.common.p.b(imageView, (byte) 0).a(null, eVar2.k().c(), true);
                    }
                }
                RelativeLayout relativeLayout4 = bVar.e;
                Context context2 = bVar.a;
                e eVar3 = bVar.b;
                View viewFindViewById = relativeLayout4.findViewById(R.id.inter_blank_viewholder);
                if (viewFindViewById != null && eVar3.j() != null) {
                    int iA2 = sg.bigo.ads.common.form.render.c.a(context2, eVar3);
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                    layoutParams2.height = iA2 - sg.bigo.ads.common.utils.e.a(context2, 8);
                    viewFindViewById.setLayoutParams(layoutParams2);
                }
                FrameLayout frameLayout = (FrameLayout) relativeLayout4.findViewById(R.id.inter_form_icon_layout);
                if (frameLayout != null) {
                    if (eVar3.j() == null) {
                        iA = 0;
                    } else {
                        iA = sg.bigo.ads.common.form.render.c.a(context2, eVar3) - sg.bigo.ads.common.utils.e.a(context2, 33);
                        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams3.topMargin = iA;
                        frameLayout.setLayoutParams(layoutParams3);
                    }
                    HeightScrollView heightScrollView = (HeightScrollView) relativeLayout4.findViewById(R.id.inter_form_scroll);
                    if (heightScrollView != null) {
                        heightScrollView.setBlankView(viewFindViewById);
                        heightScrollView.setOnScrollListener(new sg.bigo.ads.common.form.render.c.AnonymousClass6(frameLayout, iA));
                    }
                }
                Button button = (Button) bVar.e.findViewById(R.id.inter_form_submit);
                bVar.d = button;
                if (button != null) {
                    button.setText(a.a(bVar.a, R.string.bigo_ad_form_submit));
                    bVar.d.setOnClickListener(new sg.bigo.ads.common.form.render.b.3(bVar));
                }
                ViewGroup viewGroup3 = (ViewGroup) bVar.e.findViewById(R.id.inter_form_content);
                if (viewGroup3 != null) {
                    sg.bigo.ads.common.form.render.a.c cVar = bVar.c;
                    View viewA = sg.bigo.ads.common.utils.a.a(cVar.a, sg.bigo.ads.common.form.render.a.a(5), null, false);
                    cVar.e = viewA;
                    if (viewA == null) {
                        layoutParams = null;
                    } else {
                        ViewGroup viewGroup4 = (ViewGroup) viewA.findViewById(R.id.bigo_ad_id_form_question);
                        e.c[] cVarArr = cVar.d;
                        if (cVarArr != null && viewGroup4 != null) {
                            int length = cVarArr.length;
                            int i4 = 0;
                            while (i4 < length) {
                                e.c cVar2 = cVarArr[i4];
                                Map map2 = cVar.b;
                                Context context3 = cVar.a;
                                if (cVar2 != null) {
                                    int i5 = cVar2.b;
                                    bVar2 = i5 != i3 ? (i5 == 2 || i5 == 3) ? new sg.bigo.ads.common.form.render.a.b(cVar2, map2, context3, cVar) : null : new d(cVar2, map2, context3, cVar);
                                }
                                if (bVar2 != null) {
                                    cVar.g.add(bVar2);
                                    View viewB = bVar2.b();
                                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
                                    layoutParams4.bottomMargin = sg.bigo.ads.common.utils.e.a(cVar.a, 27);
                                    u.a(viewB, viewGroup4, layoutParams4, -1);
                                }
                                i4++;
                                bVar2 = null;
                                i3 = 1;
                            }
                        }
                        TextView textView = (TextView) cVar.e.findViewById(R.id.inter_form_question_purpose);
                        if (textView != null) {
                            textView.setText(cVar.c.h());
                        }
                        cVar.f = sg.bigo.ads.common.form.render.c.a(cVar.e, cVar.c, cVar.b, cVar.h);
                        view = cVar.e;
                        layoutParams = null;
                    }
                    u.a(view, viewGroup3, layoutParams, -1);
                }
            }
            u.a(bVar.e, new sg.bigo.ads.common.form.render.b.2(bVar));
            relativeLayout = bVar.e;
        }
        c cVar3 = new c(relativeLayout, bVar);
        cVar3.d.setType(0);
        cVar3.d.setRadius(sg.bigo.ads.common.utils.e.a(context, 3));
        cVar3.d.setPadding(sg.bigo.ads.common.utils.e.a(context, 4), sg.bigo.ads.common.utils.e.a(context, 3), sg.bigo.ads.common.utils.e.a(context, 4), sg.bigo.ads.common.utils.e.a(context, 3));
        cVar3.c.setViewStyle(3);
        cVar3.c.setFlipInterval(5000);
        cVar3.c.setOnItemChangeListener(new ViewFlow.c() { // from class: sg.bigo.ads.common.form.c.1
            public final void a(int i6) {
                Indicator indicator;
                int i7;
                c.this.d.setNum(i6);
                if (i6 > 1) {
                    indicator = c.this.d;
                    i7 = 0;
                } else {
                    indicator = c.this.d;
                    i7 = 4;
                }
                indicator.setVisibility(i7);
            }

            public final void a(int i6, int i7) {
            }

            public final void a(@NonNull View view2, int i6) {
                c.this.d.a(i6);
            }

            public final void a(@NonNull View view2, int i6, float f) {
                c.this.d.a(f, i6);
            }
        });
        cVar3.c.getLayoutParams().height = sg.bigo.ads.common.form.render.c.a(context, eVar);
        f[] fVarArrI = eVar.i();
        if (!k.a(fVarArrI)) {
            for (f fVar : fVarArrI) {
                ImageView imageView2 = new ImageView(context);
                new sg.bigo.ads.common.p.b(imageView2).a(null, fVar.c(), false);
                imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                ViewFlow.b bVar3 = new ViewFlow.b();
                ((ViewGroup.LayoutParams) bVar3).width = -1;
                ((ViewGroup.LayoutParams) bVar3).height = -2;
                bVar3.e = 48;
                bVar3.d = 3;
                cVar3.c.addView(imageView2, bVar3);
                if (eVar.f() == 0) {
                    break;
                }
            }
        }
        return cVar3;
    }
}
