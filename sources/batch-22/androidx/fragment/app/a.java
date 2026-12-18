package androidx.fragment.app;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class a implements SavedStateRegistry.SavedStateProvider {
    public final /* synthetic */ FragmentActivity a;

    public /* synthetic */ a(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final Bundle saveState() {
        return FragmentActivity.g(this.a);
    }
}
