package sg.bigo.ads.ad.interstitial.d;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p extends o {
    public p(@NonNull sg.bigo.ads.ad.b.c cVar) {
        super(cVar);
    }

    public final boolean L() {
        return false;
    }

    public final void a(sg.bigo.ads.ad.interstitial.q qVar) {
        super.a(qVar);
        ((m) this).y.setVisibility(4);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((a) this).v.getLayoutParams();
        marginLayoutParams.topMargin = sg.bigo.ads.common.utils.e.a(((a) this).v.getContext(), 0);
        ((a) this).v.setLayoutParams(marginLayoutParams);
    }

    public final void b(int i) {
        super.b(i);
        if (B() == null) {
            return;
        }
        final View viewFindViewById = ((a) this).q.findViewById(R.id.inter_btn_cta_layout);
        final Button button = (Button) ((a) this).q.findViewById(R.id.inter_btn_cta);
        if (button == null) {
            return;
        }
        button.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.d.p.1
            @Override // java.lang.Runnable
            public final void run() {
                if (sg.bigo.ads.ad.c.a(((sg.bigo.ads.ad.interstitial.t) p.this).c)) {
                    return;
                }
                a.a aVarU = p.this.u();
                sg.bigo.ads.common.w.b.a aVar = new sg.bigo.ads.common.w.b.a() { // from class: sg.bigo.ads.ad.interstitial.d.p.1.1
                    public final void b(int i2) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (viewFindViewById == null || !p.this.v()) {
                            return;
                        }
                        sg.bigo.ads.ad.interstitial.c.e(viewFindViewById);
                    }
                };
                if (aVarU.b) {
                    p.this.a(button, aVar);
                } else {
                    sg.bigo.ads.ad.interstitial.d.a(button, aVarU.a, aVar);
                }
            }
        }, ((long) Math.max(1, i)) * 1000);
    }
}
