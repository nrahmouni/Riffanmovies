package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import nh.a;
import oh.d;

/* JADX INFO: compiled from: InitializeStateCreate.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateCreate", f = "InitializeStateCreate.kt", l = {28}, m = "doWork-gIAlu-s")
public final class InitializeStateCreate$doWork$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InitializeStateCreate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateCreate$doWork$1(InitializeStateCreate initializeStateCreate, c<? super InitializeStateCreate$doWork$1> cVar) {
        super(cVar);
        this.this$0 = initializeStateCreate;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo10doWorkgIAlus = this.this$0.mo10doWorkgIAlus((InitializeStateCreate.Params) null, (c<? super Result<? extends Configuration>>) this);
        return objMo10doWorkgIAlus == a.f() ? objMo10doWorkgIAlus : Result.box-impl(objMo10doWorkgIAlus);
    }
}
