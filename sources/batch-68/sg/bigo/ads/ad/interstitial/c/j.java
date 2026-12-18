package sg.bigo.ads.ad.interstitial.c;

import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class j extends i {

    @Nullable
    private Button t;

    public j(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, i, mVar, cVar2);
    }

    public final void a(int i) {
        super.a(i);
        Button button = (Button) ((a) this).k.findViewById(R.id.inter_btn_cta_main);
        this.t = button;
        if (button != null) {
            button.setVisibility(0);
            float fA = sg.bigo.ads.common.utils.e.a(((a) this).k.getContext(), 8);
            this.t.setBackground(sg.bigo.ads.common.utils.d.a(fA, fA, fA, fA, null, -16724924));
            this.t.setTextColor(sg.bigo.ads.ad.interstitial.d.a);
            sg.bigo.ads.ad.interstitial.b.a.a(this.t);
        }
    }

    public final void m() {
        super.m();
        if (this.t == null || !j()) {
            return;
        }
        sg.bigo.ads.ad.interstitial.c.e(this.t);
    }
}
