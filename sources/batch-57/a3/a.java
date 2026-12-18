package a3;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import x2.f;
import x2.g;

/* JADX INFO: compiled from: MintegralWaterfallAppOpenAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a extends y2.a {
    public void a() {
        Bundle serverParameters = ((y2.a) this).a.getServerParameters();
        String string = serverParameters.getString("ad_unit_id");
        String string2 = serverParameters.getString("placement_id");
        AdError adErrorF = g.f(string, string2);
        if (adErrorF != null) {
            ((y2.a) this).b.onFailure(adErrorF);
            return;
        }
        f fVarC = x2.c.c();
        ((y2.a) this).d = fVarC;
        fVarC.b(string2, string);
        ((y2.a) this).d.c(this);
        ((y2.a) this).d.f(this);
        ((y2.a) this).d.a();
    }

    public void showAd(@NonNull Context context) {
        Activity activity = (Activity) context;
        if (((y2.a) this).d != null) {
            RelativeLayout relativeLayout = new RelativeLayout(activity);
            ((ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content)).addView(relativeLayout);
            ((y2.a) this).d.g(relativeLayout);
        }
    }

    public a(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        super(mediationAppOpenAdConfiguration, mediationAdLoadCallback);
    }
}
