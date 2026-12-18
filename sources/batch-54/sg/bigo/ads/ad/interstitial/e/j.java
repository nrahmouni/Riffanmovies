package sg.bigo.ads.ad.interstitial.e;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.R;
import sg.bigo.ads.api.NativeAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class j extends d {
    public final int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final b f47j;

    public j(@NonNull sg.bigo.ads.ad.interstitial.e.b.a aVar, @NonNull List<NativeAd> list, @NonNull sg.bigo.ads.ad.interstitial.e.a.b bVar) {
        super(aVar, list, bVar);
        this.i = sg.bigo.ads.common.utils.e.a(this.d, 72);
        this.f47j = new b(sg.bigo.ads.common.utils.e.a(this.d, 8), this.h, this.g);
    }

    private List<View> a(@NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull View view4, @NonNull View view5, @Nullable View view6) {
        c();
        this.a.setOrientation(1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(view2);
        arrayList.add(view3);
        arrayList.add(view4);
        arrayList.add(view5);
        a(0, 0, 0, 16);
        LinearLayout linearLayout = new LinearLayout(this.d);
        linearLayout.setOrientation(0);
        this.a.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
        linearLayout.addView(view, new LinearLayout.LayoutParams(this.i, -2));
        linearLayout.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
        linearLayout.addView(view2, new LinearLayout.LayoutParams(this.i, -2));
        linearLayout.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
        linearLayout.addView(view3, new LinearLayout.LayoutParams(this.i, -2));
        linearLayout.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(this.d);
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(this.d, 12);
        this.a.addView(linearLayout2, layoutParams);
        linearLayout2.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
        linearLayout2.addView(view4, new LinearLayout.LayoutParams(this.i, -2));
        linearLayout2.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
        linearLayout2.addView(view5, new LinearLayout.LayoutParams(this.i, -2));
        linearLayout2.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
        if (view6 != null) {
            arrayList.add(view6);
            linearLayout2.addView(view6, new LinearLayout.LayoutParams(this.i, -2));
        } else {
            linearLayout2.addView(new Space(this.d), new LinearLayout.LayoutParams(this.i, -2));
        }
        linearLayout2.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
        return arrayList;
    }

    @Override // sg.bigo.ads.ad.interstitial.e.d
    public final b a() {
        float fA = sg.bigo.ads.common.utils.e.a(this.d, 8);
        return new b(fA, fA, fA, fA, new Rect(0, sg.bigo.ads.common.utils.e.a(this.d, 12), 0, 0), this.h, null, this.g);
    }

    @Override // sg.bigo.ads.ad.interstitial.e.d
    @Nullable
    public final List<View> b(@NonNull a aVar) {
        ArrayList arrayList;
        LinearLayout linearLayout;
        View space;
        ViewGroup.LayoutParams layoutParams;
        View viewA;
        View viewA2;
        View viewA3;
        View viewA4;
        View viewA5;
        View viewA6;
        int size = this.b.size();
        if (size == 0) {
            return new ArrayList();
        }
        if (size == 1) {
            this.f = true;
            View viewA7 = sg.bigo.ads.common.utils.a.a(this.d, R.layout.bigo_ad_layout_interstitial_icon_item_cta_des_style1, this.a, false);
            a(this.f47j);
            this.a.setOrientation(0);
            arrayList = new ArrayList();
            arrayList.add(viewA7);
            a(20, 16, 20, 16);
            this.a.addView(viewA7, new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(this.d, 60)));
        } else if (size != 2) {
            if (size == 3) {
                Context context = this.d;
                int i = R.layout.bigo_ad_layout_interstitial_icon_item_style;
                View viewA8 = sg.bigo.ads.common.utils.a.a(context, i, this.a, false);
                View viewA9 = sg.bigo.ads.common.utils.a.a(this.d, i, this.a, false);
                View viewA10 = sg.bigo.ads.common.utils.a.a(this.d, i, this.a, false);
                c();
                this.a.setOrientation(0);
                arrayList = new ArrayList();
                arrayList.add(viewA8);
                arrayList.add(viewA9);
                arrayList.add(viewA10);
                a(0, 0, 0, 16);
                this.a.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
                this.a.addView(viewA8, new LinearLayout.LayoutParams(this.i, -2));
                this.a.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
                this.a.addView(viewA9, new LinearLayout.LayoutParams(this.i, -2));
                this.a.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
                this.a.addView(viewA10, new LinearLayout.LayoutParams(this.i, -2));
                linearLayout = this.a;
                space = new Space(this.d);
                layoutParams = new LinearLayout.LayoutParams(0, 60, 1.0f);
            } else {
                if (size != 4) {
                    if (size != 5) {
                        Context context2 = this.d;
                        int i2 = R.layout.bigo_ad_layout_interstitial_icon_item_style;
                        viewA = sg.bigo.ads.common.utils.a.a(context2, i2, this.a, false);
                        viewA2 = sg.bigo.ads.common.utils.a.a(this.d, i2, this.a, false);
                        viewA3 = sg.bigo.ads.common.utils.a.a(this.d, i2, this.a, false);
                        viewA4 = sg.bigo.ads.common.utils.a.a(this.d, i2, this.a, false);
                        viewA5 = sg.bigo.ads.common.utils.a.a(this.d, i2, this.a, false);
                        viewA6 = sg.bigo.ads.common.utils.a.a(this.d, i2, this.a, false);
                    } else {
                        Context context3 = this.d;
                        int i3 = R.layout.bigo_ad_layout_interstitial_icon_item_style;
                        viewA = sg.bigo.ads.common.utils.a.a(context3, i3, this.a, false);
                        viewA2 = sg.bigo.ads.common.utils.a.a(this.d, i3, this.a, false);
                        viewA3 = sg.bigo.ads.common.utils.a.a(this.d, i3, this.a, false);
                        viewA4 = sg.bigo.ads.common.utils.a.a(this.d, i3, this.a, false);
                        viewA5 = sg.bigo.ads.common.utils.a.a(this.d, i3, this.a, false);
                        viewA6 = null;
                    }
                    return a(viewA, viewA2, viewA3, viewA4, viewA5, viewA6);
                }
                Context context4 = this.d;
                int i4 = R.layout.bigo_ad_layout_interstitial_icon_item_style;
                View viewA11 = sg.bigo.ads.common.utils.a.a(context4, i4, this.a, false);
                View viewA12 = sg.bigo.ads.common.utils.a.a(this.d, i4, this.a, false);
                View viewA13 = sg.bigo.ads.common.utils.a.a(this.d, i4, this.a, false);
                View viewA14 = sg.bigo.ads.common.utils.a.a(this.d, i4, this.a, false);
                c();
                this.a.setOrientation(1);
                this.a.setGravity(1);
                arrayList = new ArrayList();
                arrayList.add(viewA11);
                arrayList.add(viewA12);
                arrayList.add(viewA13);
                arrayList.add(viewA14);
                arrayList.add(viewA14);
                a(0, 0, 0, 16);
                LinearLayout linearLayout2 = new LinearLayout(this.d);
                linearLayout2.setOrientation(0);
                this.a.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
                linearLayout2.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
                linearLayout2.addView(viewA11, new LinearLayout.LayoutParams(this.i, -2));
                linearLayout2.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
                linearLayout2.addView(viewA12, new LinearLayout.LayoutParams(this.i, -2));
                linearLayout2.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
                linearLayout = new LinearLayout(this.d);
                linearLayout.setOrientation(0);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.topMargin = sg.bigo.ads.common.utils.e.a(this.d, 12);
                this.a.addView(linearLayout, layoutParams2);
                linearLayout.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
                linearLayout.addView(viewA13, new LinearLayout.LayoutParams(this.i, -1));
                linearLayout.addView(new Space(this.d), new LinearLayout.LayoutParams(0, 60, 1.0f));
                linearLayout.addView(viewA14, new LinearLayout.LayoutParams(this.i, -2));
                space = new Space(this.d);
                layoutParams = new LinearLayout.LayoutParams(0, 60, 1.0f);
            }
            linearLayout.addView(space, layoutParams);
        } else {
            this.f = true;
            Context context5 = this.d;
            int i5 = R.layout.bigo_ad_layout_interstitial_icon_item_cta_des_style1;
            View viewA15 = sg.bigo.ads.common.utils.a.a(context5, i5, this.a, false);
            View viewA16 = sg.bigo.ads.common.utils.a.a(this.d, i5, this.a, false);
            a(this.f47j);
            this.a.setOrientation(1);
            arrayList = new ArrayList();
            arrayList.add(viewA15);
            arrayList.add(viewA16);
            a(20, 16, 20, 16);
            int iA = sg.bigo.ads.common.utils.e.a(this.d, 60);
            this.a.addView(viewA15, new LinearLayout.LayoutParams(-1, iA));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, iA);
            layoutParams3.topMargin = sg.bigo.ads.common.utils.e.a(this.d, 20);
            this.a.addView(viewA16, layoutParams3);
        }
        return arrayList;
    }
}
