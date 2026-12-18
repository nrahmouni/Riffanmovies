package sg.bigo.ads.ad.interstitial.e;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import sg.bigo.ads.R;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.view.RealtimeBlurLinearLayout;
import sg.bigo.ads.common.view.ViewFlow;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {

    @NonNull
    public final RealtimeBlurLinearLayout a;

    @NonNull
    public final ViewFlow b;

    @NonNull
    public final int c;

    private a(RealtimeBlurLinearLayout realtimeBlurLinearLayout, int i) {
        this.a = realtimeBlurLinearLayout;
        this.b = (ViewFlow) realtimeBlurLinearLayout.findViewById(R.id.inter_icon_ads_view_flow);
        this.c = i;
    }

    @NonNull
    public static a a(Context context, @NonNull sg.bigo.ads.ad.interstitial.e.a.b bVar, @NonNull List<NativeAd> list) {
        int i;
        d fVar;
        ViewFlow viewFlow;
        int iA = 0;
        a aVar = new a((RealtimeBlurLinearLayout) sg.bigo.ads.common.utils.a.a(context, R.layout.bigo_ad_layout_interstitial_icon_view_flow, null, false), (int) bVar.h());
        aVar.b.setViewStyle(3);
        aVar.b.setDividerWidth(0);
        switch (bVar.c()) {
            case 1:
            case 3:
                viewFlow = aVar.b;
                iA = sg.bigo.ads.common.utils.e.a(context, 20);
                viewFlow.setContentMaxWidthSpace(iA);
                break;
            case 2:
            case 4:
                viewFlow = aVar.b;
                viewFlow.setContentMaxWidthSpace(iA);
                break;
            case 5:
            case 6:
                aVar.b.setContentMaxWidthSpace(sg.bigo.ads.common.utils.e.a(context, 47));
                ((ViewGroup.MarginLayoutParams) aVar.b.getLayoutParams()).bottomMargin = 0;
                break;
        }
        while (!k.a((Collection) list)) {
            sg.bigo.ads.ad.interstitial.e.b.a aVar2 = new sg.bigo.ads.ad.interstitial.e.b.a(context);
            if (!k.a((Collection) list)) {
                int iC = bVar.c();
                if (iC == 3 || iC == 4) {
                    i = 2;
                } else if (iC != 5) {
                    i = iC != 6 ? 4 : 6;
                } else {
                    i = 3;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (NativeAd nativeAd : list) {
                    if (arrayList.size() < i) {
                        arrayList.add(nativeAd);
                    } else {
                        arrayList2.add(nativeAd);
                    }
                }
                int iC2 = bVar.c();
                if (iC2 == 2) {
                    fVar = new f(aVar2, arrayList, bVar);
                } else if (iC2 == 3) {
                    fVar = new g(aVar2, arrayList, bVar);
                } else if (iC2 == 4) {
                    fVar = new h(aVar2, arrayList, bVar);
                } else if (iC2 != 5) {
                    fVar = iC2 != 6 ? new e(aVar2, arrayList, bVar) : new j(aVar2, arrayList, bVar);
                } else {
                    fVar = new i(aVar2, arrayList, bVar);
                }
                fVar.a(aVar);
                aVar2.a = fVar;
                list = arrayList2;
            }
            ViewFlow.b bVar2 = new ViewFlow.b();
            ((ViewGroup.LayoutParams) bVar2).width = -1;
            ((ViewGroup.LayoutParams) bVar2).height = -2;
            bVar2.e = 48;
            bVar2.d = 3;
            aVar.b.addView(aVar2, bVar2);
        }
        return aVar;
    }
}
