package kotlinx.coroutines.flow;

import hi.i0;
import ih.s;
import ki.b;
import ki.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import oh.d;
import vh.l;
import vh.q;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {221, 416}, m = "invokeSuspend")
public final class FlowKt__DelayKt$debounceInternal$1<T> extends SuspendLambda implements q<i0, c<? super T>, mh.c<? super s>, Object> {
    public final /* synthetic */ b<T> $this_debounceInternal;
    public final /* synthetic */ l<T, Long> $timeoutMillisSelector;
    private /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$debounceInternal$1(l<? super T, Long> lVar, b<? extends T> bVar, mh.c<? super FlowKt__DelayKt$debounceInternal$1> cVar) {
        super(3, cVar);
        this.$timeoutMillisSelector = lVar;
        this.$this_debounceInternal = bVar;
    }

    public final Object invoke(i0 i0Var, c<? super T> cVar, mh.c<? super s> cVar2) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, cVar2);
        flowKt__DelayKt$debounceInternal$1.L$0 = i0Var;
        flowKt__DelayKt$debounceInternal$1.L$1 = cVar;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(s.a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0071 */
    /* JADX WARN: Code duplicated, block: B:15:0x007a */
    /* JADX WARN: Code duplicated, block: B:17:0x0080 */
    /* JADX WARN: Code duplicated, block: B:20:0x0093 */
    /* JADX WARN: Code duplicated, block: B:21:0x0095 */
    /* JADX WARN: Code duplicated, block: B:23:0x0098 */
    /* JADX WARN: Code duplicated, block: B:25:0x009c */
    /* JADX WARN: Code duplicated, block: B:27:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:30:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:40:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fa -> B:11:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions stack size limit reached
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
