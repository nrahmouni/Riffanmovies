package com.unity3d.ads.core.domain;

import com.unity3d.ads.UnityAds;
import com.unity3d.services.core.properties.SdkProperties;
import hi.h;
import hi.i0;
import hi.j0;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: TriggerInitializeListener.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class TriggerInitializeListener {
    private final CoroutineDispatcher coroutineDispatcher;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.TriggerInitializeListener$error$1, reason: invalid class name */
    /* JADX INFO: compiled from: TriggerInitializeListener.kt */
    @d(c = "com.unity3d.ads.core.domain.TriggerInitializeListener$error$1", f = "TriggerInitializeListener.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ String $errorMsg;
        public final /* synthetic */ UnityAds.UnityAdsInitializationError $unityAdsInitializationError;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$unityAdsInitializationError = unityAdsInitializationError;
            this.$errorMsg = str;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.$unityAdsInitializationError, this.$errorMsg, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                SdkProperties.notifyInitializationFailed(this.$unityAdsInitializationError, this.$errorMsg);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.TriggerInitializeListener$success$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TriggerInitializeListener.kt */
    @d(c = "com.unity3d.ads.core.domain.TriggerInitializeListener$success$1", f = "TriggerInitializeListener.kt", l = {}, m = "invokeSuspend")
    public static final class C00221 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public C00221(c<? super C00221> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new C00221(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((C00221) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                SdkProperties.notifyInitializationComplete();
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public TriggerInitializeListener(CoroutineDispatcher coroutineDispatcher) {
        wh.p.g(coroutineDispatcher, "coroutineDispatcher");
        this.coroutineDispatcher = coroutineDispatcher;
    }

    public final void error(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        wh.p.g(unityAdsInitializationError, "unityAdsInitializationError");
        wh.p.g(str, "errorMsg");
        h.d(j0.a(this.coroutineDispatcher), null, null, new AnonymousClass1(unityAdsInitializationError, str, null), 3, null);
    }

    public final void success() {
        h.d(j0.a(this.coroutineDispatcher), null, null, new C00221(null), 3, null);
    }
}
