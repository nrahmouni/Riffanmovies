package androidx.activity;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements SavedStateRegistry.SavedStateProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f30a;

    public /* synthetic */ d(ComponentActivity componentActivity) {
        this.f30a = componentActivity;
    }

    public final Bundle saveState() {
        return ComponentActivity.a(this.f30a);
    }
}
