package androidx.fragment.app;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class d implements OnContextAvailableListener {
    public final /* synthetic */ FragmentActivity a;

    public /* synthetic */ d(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final void onContextAvailable(Context context) {
        FragmentActivity.f(this.a, context);
    }
}
