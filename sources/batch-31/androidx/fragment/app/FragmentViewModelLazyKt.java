package androidx.fragment.app;

import androidx.annotation.MainThread;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Lambda;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: FragmentViewModelLazy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class FragmentViewModelLazyKt {

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$1, reason: invalid class name */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class AnonymousClass1 extends Lambda implements vh.a<ViewModelStore> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelStore m7invoke() {
            ViewModelStore viewModelStore = this.$this_activityViewModels.requireActivity().getViewModelStore();
            p.f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class AnonymousClass2 extends Lambda implements vh.a<CreationExtras> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final CreationExtras m8invoke() {
            CreationExtras defaultViewModelCreationExtras = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            p.f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$3, reason: invalid class name */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class AnonymousClass3 extends Lambda implements vh.a<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelProvider.Factory m9invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            p.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$4, reason: invalid class name */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class AnonymousClass4 extends Lambda implements vh.a<ViewModelStore> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelStore m10invoke() {
            ViewModelStore viewModelStore = this.$this_activityViewModels.requireActivity().getViewModelStore();
            p.f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$5, reason: invalid class name */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class AnonymousClass5 extends Lambda implements vh.a<CreationExtras> {
        public final /* synthetic */ vh.a<CreationExtras> $extrasProducer;
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(vh.a<? extends CreationExtras> aVar, Fragment fragment) {
            super(0);
            this.$extrasProducer = aVar;
            this.$this_activityViewModels = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final CreationExtras m11invoke() {
            CreationExtras creationExtras;
            vh.a<CreationExtras> aVar = this.$extrasProducer;
            if (aVar != null && (creationExtras = (CreationExtras) aVar.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            p.f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$6, reason: invalid class name */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class AnonymousClass6 extends Lambda implements vh.a<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelProvider.Factory m12invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            p.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class C00162 extends Lambda implements vh.a<ViewModelStore> {
        public final /* synthetic */ ih.h<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00162(ih.h<? extends ViewModelStoreOwner> hVar) {
            super(0);
            this.$owner$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelStore m17invoke() {
            ViewModelStore viewModelStore = FragmentViewModelLazyKt.m5viewModels$lambda0(this.$owner$delegate).getViewModelStore();
            p.f(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class C00173 extends Lambda implements vh.a<CreationExtras> {
        public final /* synthetic */ ih.h<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00173(ih.h<? extends ViewModelStoreOwner> hVar) {
            super(0);
            this.$owner$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final CreationExtras m18invoke() {
            ViewModelStoreOwner viewModelStoreOwnerM5viewModels$lambda0 = FragmentViewModelLazyKt.m5viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM5viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM5viewModels$lambda0 : null;
            CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class C00184 extends Lambda implements vh.a<ViewModelProvider.Factory> {
        public final /* synthetic */ ih.h<ViewModelStoreOwner> $owner$delegate;
        public final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00184(Fragment fragment, ih.h<? extends ViewModelStoreOwner> hVar) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelProvider.Factory m19invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM5viewModels$lambda0 = FragmentViewModelLazyKt.m5viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM5viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM5viewModels$lambda0 : null;
            if (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                defaultViewModelProviderFactory = this.$this_viewModels.getDefaultViewModelProviderFactory();
            }
            p.f(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$6, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class C00206 extends Lambda implements vh.a<ViewModelStore> {
        public final /* synthetic */ ih.h<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00206(ih.h<? extends ViewModelStoreOwner> hVar) {
            super(0);
            this.$owner$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelStore m21invoke() {
            ViewModelStore viewModelStore = FragmentViewModelLazyKt.m6viewModels$lambda1(this.$owner$delegate).getViewModelStore();
            p.f(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$7, reason: invalid class name */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class AnonymousClass7 extends Lambda implements vh.a<CreationExtras> {
        public final /* synthetic */ vh.a<CreationExtras> $extrasProducer;
        public final /* synthetic */ ih.h<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass7(vh.a<? extends CreationExtras> aVar, ih.h<? extends ViewModelStoreOwner> hVar) {
            super(0);
            this.$extrasProducer = aVar;
            this.$owner$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final CreationExtras m22invoke() {
            CreationExtras creationExtras;
            vh.a<CreationExtras> aVar = this.$extrasProducer;
            if (aVar != null && (creationExtras = (CreationExtras) aVar.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM6viewModels$lambda1 = FragmentViewModelLazyKt.m6viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM6viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM6viewModels$lambda1 : null;
            CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$8, reason: invalid class name */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    public static final class AnonymousClass8 extends Lambda implements vh.a<ViewModelProvider.Factory> {
        public final /* synthetic */ ih.h<ViewModelStoreOwner> $owner$delegate;
        public final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass8(Fragment fragment, ih.h<? extends ViewModelStoreOwner> hVar) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = hVar;
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final ViewModelProvider.Factory m23invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM6viewModels$lambda1 = FragmentViewModelLazyKt.m6viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM6viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM6viewModels$lambda1 : null;
            if (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                defaultViewModelProviderFactory = this.$this_viewModels.getDefaultViewModelProviderFactory();
            }
            p.f(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> ih.h<VM> activityViewModels(Fragment fragment, vh.a<? extends ViewModelProvider.Factory> aVar) {
        p.g(fragment, "<this>");
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(fragment);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(fragment);
        if (aVar == null) {
            aVar = new AnonymousClass3(fragment);
        }
        return createViewModelLazy(fragment, cVarB, anonymousClass1, anonymousClass2, aVar);
    }

    public static /* synthetic */ ih.h activityViewModels$default(Fragment fragment, vh.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = null;
        }
        p.g(fragment, "<this>");
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(fragment);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(fragment);
        if (aVar == null) {
            aVar = new AnonymousClass3(fragment);
        }
        return createViewModelLazy(fragment, cVarB, anonymousClass1, anonymousClass2, aVar);
    }

    @MainThread
    public static final /* synthetic */ ih.h createViewModelLazy(final Fragment fragment, di.c cVar, vh.a aVar, vh.a aVar2) {
        p.g(fragment, "<this>");
        p.g(cVar, "viewModelClass");
        p.g(aVar, "storeProducer");
        return createViewModelLazy(fragment, cVar, aVar, new vh.a<CreationExtras>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final CreationExtras m13invoke() {
                CreationExtras defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                p.f(defaultViewModelCreationExtras, "defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, aVar2);
    }

    public static /* synthetic */ ih.h createViewModelLazy$default(Fragment fragment, di.c cVar, vh.a aVar, vh.a aVar2, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar2 = null;
        }
        return createViewModelLazy(fragment, cVar, aVar, aVar2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> ih.h<VM> viewModels(Fragment fragment, vh.a<? extends ViewModelStoreOwner> aVar, vh.a<? extends ViewModelProvider.Factory> aVar2) {
        p.g(fragment, "<this>");
        p.g(aVar, "ownerProducer");
        ih.h hVarA = kotlin.b.a(LazyThreadSafetyMode.NONE, new FragmentViewModelLazyKt$viewModels$owner$2(aVar));
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        C00162 c00162 = new C00162(hVarA);
        C00173 c00173 = new C00173(hVarA);
        if (aVar2 == null) {
            aVar2 = new C00184(fragment, hVarA);
        }
        return createViewModelLazy(fragment, cVarB, c00162, c00173, aVar2);
    }

    public static /* synthetic */ ih.h viewModels$default(final Fragment fragment, vh.a aVar, vh.a aVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = new vh.a<Fragment>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt.viewModels.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                public final Fragment m16invoke() {
                    return fragment;
                }
            };
        }
        if ((i & 2) != 0) {
            aVar2 = null;
        }
        p.g(fragment, "<this>");
        p.g(aVar, "ownerProducer");
        ih.h hVarA = kotlin.b.a(LazyThreadSafetyMode.NONE, new FragmentViewModelLazyKt$viewModels$owner$2(aVar));
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        C00162 c00162 = new C00162(hVarA);
        C00173 c00173 = new C00173(hVarA);
        if (aVar2 == null) {
            aVar2 = new C00184(fragment, hVarA);
        }
        return createViewModelLazy(fragment, cVarB, c00162, c00173, aVar2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> ih.h<VM> activityViewModels(Fragment fragment, vh.a<? extends CreationExtras> aVar, vh.a<? extends ViewModelProvider.Factory> aVar2) {
        p.g(fragment, "<this>");
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(fragment);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(aVar, fragment);
        if (aVar2 == null) {
            aVar2 = new AnonymousClass6(fragment);
        }
        return createViewModelLazy(fragment, cVarB, anonymousClass4, anonymousClass5, aVar2);
    }

    @MainThread
    public static final <VM extends ViewModel> ih.h<VM> createViewModelLazy(final Fragment fragment, di.c<VM> cVar, vh.a<? extends ViewModelStore> aVar, vh.a<? extends CreationExtras> aVar2, vh.a<? extends ViewModelProvider.Factory> aVar3) {
        p.g(fragment, "<this>");
        p.g(cVar, "viewModelClass");
        p.g(aVar, "storeProducer");
        p.g(aVar2, "extrasProducer");
        if (aVar3 == null) {
            aVar3 = new vh.a<ViewModelProvider.Factory>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$factoryPromise$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                public final ViewModelProvider.Factory m15invoke() {
                    ViewModelProvider.Factory defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
                    p.f(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                    return defaultViewModelProviderFactory;
                }
            };
        }
        return new ViewModelLazy(cVar, aVar, aVar3, aVar2);
    }

    public static /* synthetic */ ih.h createViewModelLazy$default(final Fragment fragment, di.c cVar, vh.a aVar, vh.a aVar2, vh.a aVar3, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar2 = new vh.a<CreationExtras>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                public final CreationExtras m14invoke() {
                    CreationExtras defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    p.f(defaultViewModelCreationExtras, "defaultViewModelCreationExtras");
                    return defaultViewModelCreationExtras;
                }
            };
        }
        if ((i & 8) != 0) {
            aVar3 = null;
        }
        return createViewModelLazy(fragment, cVar, aVar, aVar2, aVar3);
    }

    public static /* synthetic */ ih.h activityViewModels$default(Fragment fragment, vh.a aVar, vh.a aVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = null;
        }
        if ((i & 2) != 0) {
            aVar2 = null;
        }
        p.g(fragment, "<this>");
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(fragment);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(aVar, fragment);
        if (aVar2 == null) {
            aVar2 = new AnonymousClass6(fragment);
        }
        return createViewModelLazy(fragment, cVarB, anonymousClass4, anonymousClass5, aVar2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> ih.h<VM> viewModels(Fragment fragment, vh.a<? extends ViewModelStoreOwner> aVar, vh.a<? extends CreationExtras> aVar2, vh.a<? extends ViewModelProvider.Factory> aVar3) {
        p.g(fragment, "<this>");
        p.g(aVar, "ownerProducer");
        ih.h hVarA = kotlin.b.a(LazyThreadSafetyMode.NONE, new FragmentViewModelLazyKt$viewModels$owner$4(aVar));
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        C00206 c00206 = new C00206(hVarA);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(aVar2, hVarA);
        if (aVar3 == null) {
            aVar3 = new AnonymousClass8(fragment, hVarA);
        }
        return createViewModelLazy(fragment, cVarB, c00206, anonymousClass7, aVar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: viewModels$lambda-0, reason: not valid java name */
    public static final ViewModelStoreOwner m5viewModels$lambda0(ih.h<? extends ViewModelStoreOwner> hVar) {
        return (ViewModelStoreOwner) hVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: viewModels$lambda-1, reason: not valid java name */
    public static final ViewModelStoreOwner m6viewModels$lambda1(ih.h<? extends ViewModelStoreOwner> hVar) {
        return (ViewModelStoreOwner) hVar.getValue();
    }

    public static /* synthetic */ ih.h viewModels$default(final Fragment fragment, vh.a aVar, vh.a aVar2, vh.a aVar3, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = new vh.a<Fragment>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt.viewModels.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                public final Fragment m20invoke() {
                    return fragment;
                }
            };
        }
        if ((i & 2) != 0) {
            aVar2 = null;
        }
        if ((i & 4) != 0) {
            aVar3 = null;
        }
        p.g(fragment, "<this>");
        p.g(aVar, "ownerProducer");
        ih.h hVarA = kotlin.b.a(LazyThreadSafetyMode.NONE, new FragmentViewModelLazyKt$viewModels$owner$4(aVar));
        p.m(4, "VM");
        di.c cVarB = s.b(ViewModel.class);
        C00206 c00206 = new C00206(hVarA);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(aVar2, hVarA);
        if (aVar3 == null) {
            aVar3 = new AnonymousClass8(fragment, hVarA);
        }
        return createViewModelLazy(fragment, cVarB, c00206, anonymousClass7, aVar3);
    }
}
