package com.unity3d.ads.core.data.datasource;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import hi.i0;
import ih.s;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import mh.f;
import nh.a;
import oh.d;
import vh.l;
import vh.p;

/* JADX INFO: compiled from: AndroidFIdDataSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1", f = "AndroidFIdDataSource.kt", l = {19}, m = "invokeSuspend")
public final class AndroidFIdDataSource$invoke$1$1 extends SuspendLambda implements p<i0, c<? super String>, Object> {
    public final /* synthetic */ Task<String> $task;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidFIdDataSource$invoke$1$1(Task<String> task, c<? super AndroidFIdDataSource$invoke$1$1> cVar) {
        super(2, cVar);
        this.$task = task;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new AndroidFIdDataSource$invoke$1$1(this.$task, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super String> cVar) {
        return ((AndroidFIdDataSource$invoke$1$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            Task<String> task = this.$task;
            this.L$0 = task;
            this.label = 1;
            final f fVar = new f(IntrinsicsKt__IntrinsicsJvmKt.d(this));
            final l<String, s> lVar = new l<String, s>() { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return s.a;
                }

                public final void invoke(String str) {
                    fVar.resumeWith(Result.constructor-impl(str));
                }
            };
            task.addOnSuccessListener(new OnSuccessListener(lVar) { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$sam$com_google_android_gms_tasks_OnSuccessListener$0
                private final /* synthetic */ l function;

                {
                    wh.p.g(lVar, "function");
                    this.function = lVar;
                }

                public final /* synthetic */ void onSuccess(Object obj2) {
                    this.function.invoke(obj2);
                }
            });
            task.addOnFailureListener(new OnFailureListener() { // from class: com.unity3d.ads.core.data.datasource.AndroidFIdDataSource$invoke$1$1$1$2
                public final void onFailure(Exception exc) {
                    wh.p.g(exc, "it");
                    c<String> cVar = fVar;
                    Result.a aVar = Result.Companion;
                    cVar.resumeWith(Result.constructor-impl(kotlin.c.a(exc)));
                }
            });
            obj = fVar.a();
            if (obj == a.f()) {
                oh.f.c(this);
            }
            if (obj == objF) {
                return objF;
            }
        }
        return obj;
    }
}
