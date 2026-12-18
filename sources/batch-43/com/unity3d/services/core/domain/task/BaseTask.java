package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.domain.task.BaseParams;
import kotlin.Result;
import mh.c;
import nh.a;

/* JADX INFO: compiled from: BaseTask.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface BaseTask<P extends BaseParams, R> extends IServiceComponent {

    /* JADX INFO: compiled from: BaseTask.kt */
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:7:0x0013 */
        /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
        public static <P extends BaseParams, R> Object m12invokegIAlus(BaseTask<? super P, R> baseTask, P p, c<? super Result<? extends R>> cVar) {
            BaseTask$invoke$1 baseTask$invoke$1;
            if (cVar instanceof BaseTask$invoke$1) {
                baseTask$invoke$1 = (BaseTask$invoke$1) cVar;
                int i = baseTask$invoke$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    baseTask$invoke$1.label = i - Integer.MIN_VALUE;
                } else {
                    baseTask$invoke$1 = new BaseTask$invoke$1(cVar);
                }
            } else {
                baseTask$invoke$1 = new BaseTask$invoke$1(cVar);
            }
            Object obj = baseTask$invoke$1.result;
            Object objF = a.f();
            int i2 = baseTask$invoke$1.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                return ((Result) obj).unbox-impl();
            }
            kotlin.c.b(obj);
            baseTask$invoke$1.label = 1;
            Object objMo10doWorkgIAlus = baseTask.mo10doWorkgIAlus(p, baseTask$invoke$1);
            return objMo10doWorkgIAlus == objF ? objF : objMo10doWorkgIAlus;
        }

        public static <P extends BaseParams, R> IServiceProvider getServiceProvider(BaseTask<? super P, R> baseTask) {
            return IServiceComponent.DefaultImpls.getServiceProvider(baseTask);
        }
    }

    /* JADX INFO: renamed from: doWork-gIAlu-s, reason: not valid java name */
    Object mo10doWorkgIAlus(P p, c<? super Result<? extends R>> cVar);

    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    Object m11invokegIAlus(P p, c<? super Result<? extends R>> cVar);
}
