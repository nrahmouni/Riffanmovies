package com.unity3d.services.core.di;

import ih.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import kotlin.jvm.internal.Lambda;
import vh.a;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: IServiceComponent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class IServiceComponentKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.unity3d.services.core.di.IServiceComponentKt$inject$1, reason: invalid class name */
    /* JADX INFO: compiled from: IServiceComponent.kt */
    public static final class AnonymousClass1<T> extends Lambda implements a<T> {
        public final /* synthetic */ String $named;
        public final /* synthetic */ IServiceComponent $this_inject;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IServiceComponent iServiceComponent, String str) {
            super(0);
            this.$this_inject = iServiceComponent;
            this.$named = str;
        }

        public final T invoke() {
            IServiceComponent iServiceComponent = this.$this_inject;
            String str = this.$named;
            IServicesRegistry registry = iServiceComponent.getServiceProvider().getRegistry();
            p.m(4, "T");
            return (T) registry.getService(str, s.b(Object.class));
        }
    }

    public static final /* synthetic */ <T> T get(IServiceComponent iServiceComponent, String str) {
        p.g(iServiceComponent, "<this>");
        p.g(str, "named");
        IServicesRegistry registry = iServiceComponent.getServiceProvider().getRegistry();
        p.m(4, "T");
        return (T) registry.getService(str, s.b(Object.class));
    }

    public static /* synthetic */ Object get$default(IServiceComponent iServiceComponent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        p.g(iServiceComponent, "<this>");
        p.g(str, "named");
        IServicesRegistry registry = iServiceComponent.getServiceProvider().getRegistry();
        p.m(4, "T");
        return registry.getService(str, s.b(Object.class));
    }

    public static final /* synthetic */ <T> h<T> inject(IServiceComponent iServiceComponent, String str, LazyThreadSafetyMode lazyThreadSafetyMode) {
        p.g(iServiceComponent, "<this>");
        p.g(str, "named");
        p.g(lazyThreadSafetyMode, "mode");
        p.l();
        return b.a(lazyThreadSafetyMode, new AnonymousClass1(iServiceComponent, str));
    }

    public static /* synthetic */ h inject$default(IServiceComponent iServiceComponent, String str, LazyThreadSafetyMode lazyThreadSafetyMode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        }
        p.g(iServiceComponent, "<this>");
        p.g(str, "named");
        p.g(lazyThreadSafetyMode, "mode");
        p.l();
        return b.a(lazyThreadSafetyMode, new AnonymousClass1(iServiceComponent, str));
    }
}
