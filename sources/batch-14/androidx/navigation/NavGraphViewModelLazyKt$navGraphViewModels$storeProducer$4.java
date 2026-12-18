package androidx.navigation;

import androidx.lifecycle.ViewModelStore;
import ih.h;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4 extends Lambda implements vh.a<ViewModelStore> {
    public final /* synthetic */ h<NavBackStackEntry> $backStackEntry$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4(h<NavBackStackEntry> hVar) {
        super(0);
        this.$backStackEntry$delegate = hVar;
    }

    /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
    public final ViewModelStore m36invoke() {
        return NavGraphViewModelLazyKt.m20navGraphViewModels$lambda3(this.$backStackEntry$delegate).getViewModelStore();
    }
}
