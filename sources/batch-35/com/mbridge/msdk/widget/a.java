package com.mbridge.msdk.widget;

import android.view.View;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.util.Calendar;

/* JADX INFO: compiled from: MBridgeNoDoubleClick.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class a implements View.OnClickListener {
    private long a = 0L;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.a > MBInterstitialActivity.WATI_JS_INVOKE) {
            this.a = timeInMillis;
            a(view);
        }
    }
}
