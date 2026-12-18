package androidx.fragment.app;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class j implements SavedStateRegistry.SavedStateProvider {
    public final /* synthetic */ FragmentManager a;

    public /* synthetic */ j(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    public final Bundle saveState() {
        return FragmentManager.e(this.a);
    }
}
