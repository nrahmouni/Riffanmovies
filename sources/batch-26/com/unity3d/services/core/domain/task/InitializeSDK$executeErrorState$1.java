package com.unity3d.services.core.domain.task;

import com.safedk.android.analytics.brandsafety.b;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import nh.a;
import oh.d;

/* JADX INFO: compiled from: InitializeSDK.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeSDK", f = "InitializeSDK.kt", l = {b.v}, m = "executeErrorState-BWLJW6A")
public final class InitializeSDK$executeErrorState$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InitializeSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeSDK$executeErrorState$1(InitializeSDK initializeSDK, c<? super InitializeSDK$executeErrorState$1> cVar) {
        super(cVar);
        this.this$0 = initializeSDK;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM231executeErrorStateBWLJW6A = this.this$0.m231executeErrorStateBWLJW6A(null, null, null, this);
        return objM231executeErrorStateBWLJW6A == a.f() ? objM231executeErrorStateBWLJW6A : Result.box-impl(objM231executeErrorStateBWLJW6A);
    }
}
