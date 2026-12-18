package sg.bigo.ads.ad.interstitial.e.b;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import sg.bigo.ads.ad.interstitial.e.d;
import sg.bigo.ads.ad.interstitial.e.j;
import sg.bigo.ads.common.view.RealtimeBlurLinearLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a extends RealtimeBlurLinearLayout {
    public d a;

    public a(@NonNull Context context) {
        this(context, (byte) 0);
    }

    private a(@NonNull Context context, byte b) {
        this(context, (char) 0);
    }

    private a(@NonNull Context context, char c) {
        super(context, null, 0);
    }

    public final d getIconAdsRenderStyle() {
        return this.a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d dVar = this.a;
        if ((dVar instanceof j) && dVar.b() == 4) {
            int defaultSize = View.getDefaultSize(Integer.MIN_VALUE, i);
            int i3 = ((j) this.a).i;
            int i4 = (int) ((i3 * 2) + (((defaultSize - (i3 * 3.0f)) / 4.0f) * 3.0f));
            setMeasuredDimension(i4, getMeasuredHeight());
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                measureChildWithMargins(getChildAt(i5), iMakeMeasureSpec, 0, i2, 0);
            }
        }
    }
}
