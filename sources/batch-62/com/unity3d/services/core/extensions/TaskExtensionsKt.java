package com.unity3d.services.core.extensions;

import io.bidmachine.media3.exoplayer.dash.manifest.BaseUrl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;

/* JADX INFO: compiled from: TaskExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class TaskExtensionsKt {

    /* JADX INFO: renamed from: com.unity3d.services.core.extensions.TaskExtensionsKt$withRetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskExtensions.kt */
    @d(c = "com.unity3d.services.core.extensions.TaskExtensionsKt", f = "TaskExtensions.kt", l = {17, 30}, m = "withRetry")
    public static final class AnonymousClass1<T> extends ContinuationImpl {
        public double D$0;
        public int I$0;
        public int I$1;
        public int I$2;
        public long J$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= BaseUrl.PRIORITY_UNSET;
            return TaskExtensionsKt.withRetry(0L, 0, 0.0d, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:35:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:37:0x00ed */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:43:0x012b */
    /* JADX WARN: Code duplicated, block: B:44:0x012c */
    /* JADX WARN: Code duplicated, block: B:46:0x0145 */
    /* JADX WARN: Code duplicated, block: B:47:0x0146 */
    /* JADX WARN: Code duplicated, block: B:48:0x0147 */
    /* JADX WARN: Code duplicated, block: B:54:0x0083 */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x012c -> B:45:0x0132). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0147 -> B:49:0x0153). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions stack size limit reached
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    public static final <T> java.lang.Object withRetry(long r20, int r22, double r23, java.lang.Exception r25, vh.p<? super java.lang.Integer, ? super mh.c<? super T>, ? extends java.lang.Object> r26, mh.c<? super T> r27) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.core.extensions.TaskExtensionsKt.withRetry(long, int, double, java.lang.Exception, vh.p, mh.c):java.lang.Object");
    }
}
