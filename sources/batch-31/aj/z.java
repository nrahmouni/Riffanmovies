package aj;

import android.app.Activity;
import com.google.android.ump.ConsentInformation;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class z implements ConsentInformation.OnConsentInfoUpdateSuccessListener {
    public final /* synthetic */ c0 a;
    public final /* synthetic */ Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConsentInformation f30c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IComCallback f31d;

    public /* synthetic */ z(c0 c0Var, Activity activity, ConsentInformation consentInformation, IComCallback iComCallback) {
        this.a = c0Var;
        this.b = activity;
        this.f30c = consentInformation;
        this.f31d = iComCallback;
    }

    public final void onConsentInfoUpdateSuccess() {
        c0.a(this.a, this.b, this.f30c, this.f31d);
    }
}
