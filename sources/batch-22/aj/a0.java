package aj;

import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class a0 implements ConsentInformation.OnConsentInfoUpdateFailureListener {
    public final /* synthetic */ c0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IComCallback f0b;

    public /* synthetic */ a0(c0 c0Var, IComCallback iComCallback) {
        this.a = c0Var;
        this.f0b = iComCallback;
    }

    public final void onConsentInfoUpdateFailure(FormError formError) {
        c0.b(this.a, this.f0b, formError);
    }
}
