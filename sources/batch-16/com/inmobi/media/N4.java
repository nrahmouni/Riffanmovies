package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class N4 implements S3 {
    public final /* synthetic */ P4 a;

    public N4(P4 p4) {
        this.a = p4;
    }

    public final void a(String str, R3 r3, float f, boolean z, long j, t6 t6Var) {
        String adType;
        String creativeId;
        String impressionId;
        Q3 q3;
        wh.p.g(str, "expandInput");
        wh.p.g(r3, "inputType");
        P4 p4 = this.a;
        Activity activity = (Activity) p4.a.get();
        if (activity == null) {
            return;
        }
        if (p4.e == null) {
            Q3 q4 = new Q3(activity);
            f5 f5Var = p4.h;
            if (f5Var != null) {
                q4.setLogger(f5Var);
            }
            q4.setId(65518);
            q4.setEmbeddedBrowserUpdateListener(p4.i);
            p4.e = q4;
        }
        x xVar = p4.b;
        if ((xVar instanceof Ya) && (q3 = p4.e) != null) {
            q3.setUserLeftApplicationListener(((Ya) xVar).getListener());
        }
        Q3 q5 = p4.e;
        if (q5 != null) {
            x xVar2 = p4.b;
            if (xVar2 == null || (adType = xVar2.getAdType()) == null) {
                adType = "banner";
            }
            String str2 = adType;
            x xVar3 = p4.b;
            String str3 = (xVar3 == null || (impressionId = xVar3.getImpressionId()) == null) ? "" : impressionId;
            x xVar4 = p4.b;
            String str4 = (xVar4 == null || (creativeId = xVar4.getCreativeId()) == null) ? "" : creativeId;
            wh.p.g(str, "expandInput");
            wh.p.g(r3, "inputType");
            wh.p.g(str2, "placementType");
            wh.p.g(str3, "impressionId");
            wh.p.g(str4, "creativeId");
            if (q5.c == null) {
                Context context = q5.getContext();
                wh.p.f(context, "getContext(...)");
                Y3 y3 = new Y3(context, j, str2, str3, str4, q5.f);
                q5.c = y3;
                y3.setId(65517);
            }
            Y3 y4 = q5.c;
            if (y4 != null) {
                y4.setLandingPageTelemetryControlInfo(t6Var);
            }
            if (q5.b != str.hashCode()) {
                if (r3 == R3.a) {
                    Y3 y5 = q5.c;
                    if (y5 != null) {
                        y5.loadUrl(str);
                    }
                } else {
                    Y3 y6 = q5.c;
                    if (y6 != null) {
                        y6.loadData(str, "text/html", "UTF-8");
                    }
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                layoutParams.addRule(2, 65533);
                Y3 y7 = q5.c;
                if (y7 != null) {
                    y7.setLayoutParams(layoutParams);
                }
                if (q5.findViewById(65517) == null) {
                    q5.addView(q5.c, layoutParams);
                }
            }
            q5.b = str.hashCode();
            if (!z) {
                View viewFindViewById = q5.findViewById(65533);
                if (viewFindViewById != null) {
                    q5.removeView(viewFindViewById);
                }
            } else if (q5.findViewById(65533) == null) {
                float f2 = N3.d().c;
                LinearLayout linearLayout = new LinearLayout(q5.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setId(65533);
                linearLayout.setWeightSum(100.0f);
                linearLayout.setBackgroundResource(R.drawable.bottom_bar);
                linearLayout.setBackgroundColor(-7829368);
                q5.setBackgroundColor(-7829368);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (48 * f2));
                layoutParams2.addRule(12);
                q5.addView(linearLayout, layoutParams2);
                if (y2.a(q5.a)) {
                    Pd pd = q5.g;
                    if (pd != null) {
                        pd.a();
                    }
                    q5.g = new Pd(q5.a, new P3(layoutParams2), q5.f);
                }
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
                layoutParams3.weight = 25.0f;
                q5.b(linearLayout, layoutParams3);
                q5.d(linearLayout, layoutParams3);
                q5.a(linearLayout, layoutParams3);
                q5.c(linearLayout, layoutParams3);
            }
        }
        float f3 = 1 - f;
        p4.g = f3;
        P p = p4.c;
        if (p != null) {
            p.c = f3;
            p.e();
        }
        p4.c();
    }
}
