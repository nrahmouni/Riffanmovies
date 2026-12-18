package kotlinx.coroutines.flow;

import ih.s;
import ji.l;
import ki.c;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class FlowKt__ChannelsKt {
    public static final <T> Object b(c<? super T> cVar, l<? extends T> lVar, mh.c<? super s> cVar2) {
        Object objC = c(cVar, lVar, true, cVar2);
        return objC == nh.a.f() ? objC : s.a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070 */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 */
    /* JADX WARN: Code duplicated, block: B:28:0x007e */
    /* JADX WARN: Code duplicated, block: B:30:0x0092 */
    /* JADX WARN: Code duplicated, block: B:31:0x0093 */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0090 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions stack size limit reached
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    public static final <T> java.lang.Object c(ki.c<? super T> r7, ji.l<? extends T> r8, boolean r9, mh.c<? super ih.s> r10) {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = (kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = new kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = nh.a.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L56
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            boolean r9 = r0.Z$0
            java.lang.Object r7 = r0.L$2
            ji.c r7 = (ji.c) r7
            java.lang.Object r8 = r0.L$1
            ji.l r8 = (ji.l) r8
            java.lang.Object r2 = r0.L$0
            ki.c r2 = (ki.c) r2
            kotlin.c.b(r10)     // Catch: java.lang.Throwable -> L9b
        L39:
            r10 = r7
            r7 = r2
            goto L60
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            boolean r9 = r0.Z$0
            java.lang.Object r7 = r0.L$2
            ji.c r7 = (ji.c) r7
            java.lang.Object r8 = r0.L$1
            ji.l r8 = (ji.l) r8
            java.lang.Object r2 = r0.L$0
            ki.c r2 = (ki.c) r2
            kotlin.c.b(r10)     // Catch: java.lang.Throwable -> L9b
            goto L75
        L56:
            kotlin.c.b(r10)
            ki.d.p(r7)
            ji.c r10 = r8.iterator()     // Catch: java.lang.Throwable -> L9b
        L60:
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L9b
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L9b
            r0.L$2 = r10     // Catch: java.lang.Throwable -> L9b
            r0.Z$0 = r9     // Catch: java.lang.Throwable -> L9b
            r0.label = r4     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r2 = r10.a(r0)     // Catch: java.lang.Throwable -> L9b
            if (r2 != r1) goto L71
            return r1
        L71:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L75:
            r5 = 0
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L9b
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L9b
            if (r10 == 0) goto L93
            java.lang.Object r10 = r7.next()     // Catch: java.lang.Throwable -> L9b
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L9b
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L9b
            r0.L$2 = r7     // Catch: java.lang.Throwable -> L9b
            r0.Z$0 = r9     // Catch: java.lang.Throwable -> L9b
            r0.label = r3     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L9b
            if (r10 != r1) goto L39
            return r1
        L93:
            if (r9 == 0) goto L98
            ji.g.a(r8, r5)
        L98:
            ih.s r7 = ih.s.a
            return r7
        L9b:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L9d
        L9d:
            r10 = move-exception
            if (r9 == 0) goto La3
            ji.g.a(r8, r7)
        La3:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ChannelsKt.c(ki.c, ji.l, boolean, mh.c):java.lang.Object");
    }
}
