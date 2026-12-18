package androidx.activity;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements OnContextAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f31a;

    public /* synthetic */ e(ComponentActivity componentActivity) {
        this.f31a = componentActivity;
    }

    public final void onContextAvailable(Context context) {
        ComponentActivity.b(this.f31a, context);
    }
}
