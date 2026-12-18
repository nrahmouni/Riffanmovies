package androidx.navigation.fragment;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentOnAttachListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements FragmentOnAttachListener {
    public final /* synthetic */ DialogFragmentNavigator a;

    public /* synthetic */ a(DialogFragmentNavigator dialogFragmentNavigator) {
        this.a = dialogFragmentNavigator;
    }

    public final void onAttachFragment(FragmentManager fragmentManager, Fragment fragment) {
        DialogFragmentNavigator.a(this.a, fragmentManager, fragment);
    }
}
