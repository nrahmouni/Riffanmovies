package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import ih.h;
import kotlin.jvm.internal.Lambda;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class NavGraphViewModelLazyKt {

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    public static final class AnonymousClass1 extends Lambda implements vh.a<CreationExtras> {
        public final /* synthetic */ h<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h<NavBackStackEntry> hVar) {
            super(0);
            this.$backStackEntry$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final CreationExtras m21invoke() {
            return NavGraphViewModelLazyKt.m17navGraphViewModels$lambda0(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    public static final class AnonymousClass2 extends Lambda implements vh.a<ViewModelProvider.Factory> {
        public final /* synthetic */ h<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(h<NavBackStackEntry> hVar) {
            super(0);
            this.$backStackEntry$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelProvider.Factory m22invoke() {
            return NavGraphViewModelLazyKt.m17navGraphViewModels$lambda0(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3, reason: invalid class name */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    public static final class AnonymousClass3 extends Lambda implements vh.a<CreationExtras> {
        public final /* synthetic */ h<NavBackStackEntry> $backStackEntry$delegate;
        public final /* synthetic */ vh.a<CreationExtras> $extrasProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(vh.a<? extends CreationExtras> aVar, h<NavBackStackEntry> hVar) {
            super(0);
            this.$extrasProducer = aVar;
            this.$backStackEntry$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final CreationExtras m23invoke() {
            CreationExtras creationExtras;
            vh.a<CreationExtras> aVar = this.$extrasProducer;
            return (aVar == null || (creationExtras = (CreationExtras) aVar.invoke()) == null) ? NavGraphViewModelLazyKt.m18navGraphViewModels$lambda1(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$4, reason: invalid class name */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    public static final class AnonymousClass4 extends Lambda implements vh.a<ViewModelProvider.Factory> {
        public final /* synthetic */ h<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(h<NavBackStackEntry> hVar) {
            super(0);
            this.$backStackEntry$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelProvider.Factory m24invoke() {
            return NavGraphViewModelLazyKt.m18navGraphViewModels$lambda1(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$5, reason: invalid class name */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    public static final class AnonymousClass5 extends Lambda implements vh.a<CreationExtras> {
        public final /* synthetic */ h<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(h<NavBackStackEntry> hVar) {
            super(0);
            this.$backStackEntry$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final CreationExtras m25invoke() {
            return NavGraphViewModelLazyKt.m19navGraphViewModels$lambda2(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$6, reason: invalid class name */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    public static final class AnonymousClass6 extends Lambda implements vh.a<ViewModelProvider.Factory> {
        public final /* synthetic */ h<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(h<NavBackStackEntry> hVar) {
            super(0);
            this.$backStackEntry$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelProvider.Factory m26invoke() {
            return NavGraphViewModelLazyKt.m19navGraphViewModels$lambda2(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$7, reason: invalid class name */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    public static final class AnonymousClass7 extends Lambda implements vh.a<CreationExtras> {
        public final /* synthetic */ h<NavBackStackEntry> $backStackEntry$delegate;
        public final /* synthetic */ vh.a<CreationExtras> $extrasProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass7(vh.a<? extends CreationExtras> aVar, h<NavBackStackEntry> hVar) {
            super(0);
            this.$extrasProducer = aVar;
            this.$backStackEntry$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final CreationExtras m27invoke() {
            CreationExtras creationExtras;
            vh.a<CreationExtras> aVar = this.$extrasProducer;
            return (aVar == null || (creationExtras = (CreationExtras) aVar.invoke()) == null) ? NavGraphViewModelLazyKt.m20navGraphViewModels$lambda3(this.$backStackEntry$delegate).getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$8, reason: invalid class name */
    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    public static final class AnonymousClass8 extends Lambda implements vh.a<ViewModelProvider.Factory> {
        public final /* synthetic */ h<NavBackStackEntry> $backStackEntry$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(h<NavBackStackEntry> hVar) {
            super(0);
            this.$backStackEntry$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelProvider.Factory m28invoke() {
            return NavGraphViewModelLazyKt.m20navGraphViewModels$lambda3(this.$backStackEntry$delegate).getDefaultViewModelProviderFactory();
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> h<VM> navGraphViewModels(Fragment fragment, @IdRes int i, vh.a<? extends ViewModelProvider.Factory> aVar) {
        p.g(fragment, "<this>");
        h hVarB = kotlin.b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(fragment, i));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(hVarB);
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(hVarB);
        if (aVar == null) {
            aVar = new AnonymousClass2(hVarB);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, cVarB, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1, anonymousClass1, aVar);
    }

    public static /* synthetic */ h navGraphViewModels$default(Fragment fragment, int i, vh.a aVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            aVar = null;
        }
        p.g(fragment, "<this>");
        h hVarB = kotlin.b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(fragment, i));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(hVarB);
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(hVarB);
        if (aVar == null) {
            aVar = new AnonymousClass2(hVarB);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, cVarB, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$1, anonymousClass1, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-0, reason: not valid java name */
    public static final NavBackStackEntry m17navGraphViewModels$lambda0(h<NavBackStackEntry> hVar) {
        return (NavBackStackEntry) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-1, reason: not valid java name */
    public static final NavBackStackEntry m18navGraphViewModels$lambda1(h<NavBackStackEntry> hVar) {
        return (NavBackStackEntry) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-2, reason: not valid java name */
    public static final NavBackStackEntry m19navGraphViewModels$lambda2(h<NavBackStackEntry> hVar) {
        return (NavBackStackEntry) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navGraphViewModels$lambda-3, reason: not valid java name */
    public static final NavBackStackEntry m20navGraphViewModels$lambda3(h<NavBackStackEntry> hVar) {
        return (NavBackStackEntry) hVar.getValue();
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> h<VM> navGraphViewModels(Fragment fragment, @IdRes int i, vh.a<? extends CreationExtras> aVar, vh.a<? extends ViewModelProvider.Factory> aVar2) {
        p.g(fragment, "<this>");
        h hVarB = kotlin.b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$4(fragment, i));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2(hVarB);
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(aVar, hVarB);
        if (aVar2 == null) {
            aVar2 = new AnonymousClass4(hVarB);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, cVarB, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$2, anonymousClass3, aVar2);
    }

    public static /* synthetic */ h navGraphViewModels$default(Fragment fragment, int i, vh.a aVar, vh.a aVar2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            aVar = null;
        }
        if ((i2 & 4) != 0) {
            aVar2 = null;
        }
        p.g(fragment, "<this>");
        h hVarB = kotlin.b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$4(fragment, i));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2(hVarB);
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(aVar, hVarB);
        if (aVar2 == null) {
            aVar2 = new AnonymousClass4(hVarB);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, cVarB, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$2, anonymousClass3, aVar2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> h<VM> navGraphViewModels(Fragment fragment, String str, vh.a<? extends ViewModelProvider.Factory> aVar) {
        p.g(fragment, "<this>");
        p.g(str, "navGraphRoute");
        h hVarB = kotlin.b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6(fragment, str));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3(hVarB);
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(hVarB);
        if (aVar == null) {
            aVar = new AnonymousClass6(hVarB);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, cVarB, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$3, anonymousClass5, aVar);
    }

    public static /* synthetic */ h navGraphViewModels$default(Fragment fragment, String str, vh.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = null;
        }
        p.g(fragment, "<this>");
        p.g(str, "navGraphRoute");
        h hVarB = kotlin.b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$6(fragment, str));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3(hVarB);
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(hVarB);
        if (aVar == null) {
            aVar = new AnonymousClass6(hVarB);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, cVarB, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$3, anonymousClass5, aVar);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> h<VM> navGraphViewModels(Fragment fragment, String str, vh.a<? extends CreationExtras> aVar, vh.a<? extends ViewModelProvider.Factory> aVar2) {
        p.g(fragment, "<this>");
        p.g(str, "navGraphRoute");
        h hVarB = kotlin.b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$8(fragment, str));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$4 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4(hVarB);
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(aVar, hVarB);
        if (aVar2 == null) {
            aVar2 = new AnonymousClass8(hVarB);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, cVarB, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$4, anonymousClass7, aVar2);
    }

    public static /* synthetic */ h navGraphViewModels$default(Fragment fragment, String str, vh.a aVar, vh.a aVar2, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = null;
        }
        if ((i & 4) != 0) {
            aVar2 = null;
        }
        p.g(fragment, "<this>");
        p.g(str, "navGraphRoute");
        h hVarB = kotlin.b.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$8(fragment, str));
        NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4 navGraphViewModelLazyKt$navGraphViewModels$storeProducer$4 = new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$4(hVarB);
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(aVar, hVarB);
        if (aVar2 == null) {
            aVar2 = new AnonymousClass8(hVarB);
        }
        return FragmentViewModelLazyKt.createViewModelLazy(fragment, cVarB, navGraphViewModelLazyKt$navGraphViewModels$storeProducer$4, anonymousClass7, aVar2);
    }
}
