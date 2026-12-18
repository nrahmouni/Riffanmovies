package aj;

import android.app.Activity;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class b0 implements ConsentForm.OnConsentFormDismissedListener {
    public final /* synthetic */ c0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConsentInformation f1b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ IComCallback d;

    public /* synthetic */ b0(c0 c0Var, ConsentInformation consentInformation, Activity activity, IComCallback iComCallback) {
        this.a = c0Var;
        this.f1b = consentInformation;
        this.c = activity;
        this.d = iComCallback;
    }

    public final void onConsentFormDismissed(FormError formError) {
        c0.c(this.a, this.f1b, this.c, this.d, formError);
    }
}
