package com.unity3d.ads.core.domain;

import android.app.Activity;
import android.os.Bundle;
import hi.i0;
import ih.s;
import java.lang.ref.WeakReference;
import ji.j;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidGetLifecycleFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$2$listener$1$onActivitySaveInstanceState$1", f = "AndroidGetLifecycleFlow.kt", l = {54}, m = "invokeSuspend")
public final class AndroidGetLifecycleFlow$invoke$2$listener$1$onActivitySaveInstanceState$1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
    public final /* synthetic */ j<LifecycleEvent> $$this$channelFlow;
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Bundle $bundle;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AndroidGetLifecycleFlow$invoke$2$listener$1$onActivitySaveInstanceState$1(j<? super LifecycleEvent> jVar, Activity activity, Bundle bundle, c<? super AndroidGetLifecycleFlow$invoke$2$listener$1$onActivitySaveInstanceState$1> cVar) {
        super(2, cVar);
        this.$$this$channelFlow = jVar;
        this.$activity = activity;
        this.$bundle = bundle;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new AndroidGetLifecycleFlow$invoke$2$listener$1$onActivitySaveInstanceState$1(this.$$this$channelFlow, this.$activity, this.$bundle, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super s> cVar) {
        return ((AndroidGetLifecycleFlow$invoke$2$listener$1$onActivitySaveInstanceState$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            j<LifecycleEvent> jVar = this.$$this$channelFlow;
            LifecycleEvent.SaveInstanceState saveInstanceState = new LifecycleEvent.SaveInstanceState(new WeakReference(this.$activity), this.$bundle);
            this.label = 1;
            if (jVar.w(saveInstanceState, this) == objF) {
                return objF;
            }
        }
        return s.a;
    }
}
