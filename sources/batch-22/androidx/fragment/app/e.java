package androidx.fragment.app;

import android.os.Bundle;
import vh.p;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class e implements FragmentResultListener {
    public final /* synthetic */ p a;

    public /* synthetic */ e(p pVar) {
        this.a = pVar;
    }

    public final void onFragmentResult(String str, Bundle bundle) {
        FragmentKt.a(this.a, str, bundle);
    }
}
