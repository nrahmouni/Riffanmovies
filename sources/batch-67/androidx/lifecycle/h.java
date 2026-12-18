package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class h implements SavedStateRegistry.SavedStateProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SavedStateHandle f33a;

    public /* synthetic */ h(SavedStateHandle savedStateHandle) {
        this.f33a = savedStateHandle;
    }

    public final Bundle saveState() {
        return SavedStateHandle.a(this.f33a);
    }
}
