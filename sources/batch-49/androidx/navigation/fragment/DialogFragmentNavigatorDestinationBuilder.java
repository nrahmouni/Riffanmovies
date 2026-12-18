package androidx.navigation.fragment;

import androidx.annotation.IdRes;
import androidx.fragment.app.DialogFragment;
import androidx.navigation.NavDestinationBuilder;
import androidx.navigation.NavDestinationDsl;
import di.c;
import wh.p;

/* JADX INFO: compiled from: DialogFragmentNavigatorDestinationBuilder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@NavDestinationDsl
public final class DialogFragmentNavigatorDestinationBuilder extends NavDestinationBuilder<DialogFragmentNavigator.Destination> {
    private c<? extends DialogFragment> fragmentClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogFragmentNavigatorDestinationBuilder(DialogFragmentNavigator dialogFragmentNavigator, @IdRes int i, c<? extends DialogFragment> cVar) {
        super(dialogFragmentNavigator, i);
        p.g(dialogFragmentNavigator, "navigator");
        p.g(cVar, "fragmentClass");
        this.fragmentClass = cVar;
    }

    public DialogFragmentNavigator.Destination build() {
        DialogFragmentNavigator.Destination destination = (DialogFragmentNavigator.Destination) super.build();
        String name = uh.a.a(this.fragmentClass).getName();
        p.f(name, "fragmentClass.java.name");
        destination.setClassName(name);
        return destination;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogFragmentNavigatorDestinationBuilder(DialogFragmentNavigator dialogFragmentNavigator, String str, c<? extends DialogFragment> cVar) {
        super(dialogFragmentNavigator, str);
        p.g(dialogFragmentNavigator, "navigator");
        p.g(str, "route");
        p.g(cVar, "fragmentClass");
        this.fragmentClass = cVar;
    }
}
