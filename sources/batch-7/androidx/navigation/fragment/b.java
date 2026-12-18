package androidx.navigation.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b implements LifecycleEventObserver {
    public final /* synthetic */ DialogFragmentNavigator a;

    public /* synthetic */ b(DialogFragmentNavigator dialogFragmentNavigator) {
        this.a = dialogFragmentNavigator;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        DialogFragmentNavigator.b(this.a, lifecycleOwner, event);
    }
}
