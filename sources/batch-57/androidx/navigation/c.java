package androidx.navigation;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ c(int i, Bundle bundle) {
        this.f80a = i;
        this.b = bundle;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Navigation.b(this.f80a, this.b, view);
    }
}
