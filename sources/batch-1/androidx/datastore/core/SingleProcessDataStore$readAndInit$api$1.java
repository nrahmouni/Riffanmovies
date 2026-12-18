package androidx.datastore.core;

import kotlin.jvm.internal.Ref;
import mh.c;
import qi.a;
import vh.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: SingleProcessDataStore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class SingleProcessDataStore$readAndInit$api$1<T> implements InitializerApi<T> {
    public final /* synthetic */ Ref.ObjectRef<T> $initData;
    public final /* synthetic */ Ref.BooleanRef $initializationComplete;
    public final /* synthetic */ a $updateLock;
    public final /* synthetic */ SingleProcessDataStore<T> this$0;

    public SingleProcessDataStore$readAndInit$api$1(a aVar, Ref.BooleanRef booleanRef, Ref.ObjectRef<T> objectRef, SingleProcessDataStore<T> singleProcessDataStore) {
        this.$updateLock = aVar;
        this.$initializationComplete = booleanRef;
        this.$initData = objectRef;
        this.this$0 = singleProcessDataStore;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ba */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [qi.a] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1$updateData$1, java.lang.Object, mh.c] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [qi.a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v4, types: [vh.p] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, qi.a] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    public Object updateData(p<? super T, ? super c<? super T>, ? extends Object> pVar, c<? super T> cVar) throws Throwable {
        ?? singleProcessDataStore$readAndInit$api$1$updateData$1;
        Throwable th;
        SingleProcessDataStore<T> singleProcessDataStore;
        Ref.BooleanRef booleanRef;
        Ref.ObjectRef<T> objectRef;
        ?? r12;
        ?? r11;
        ?? r13;
        Object obj;
        Ref.ObjectRef<T> objectRef2;
        ?? r0;
        if (cVar instanceof SingleProcessDataStore$readAndInit$api$1$updateData$1) {
            SingleProcessDataStore$readAndInit$api$1$updateData$1 singleProcessDataStore$readAndInit$api$1$updateData$2 = (SingleProcessDataStore$readAndInit$api$1$updateData$1) cVar;
            int i = singleProcessDataStore$readAndInit$api$1$updateData$2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInit$api$1$updateData$2.label = i - Integer.MIN_VALUE;
                singleProcessDataStore$readAndInit$api$1$updateData$1 = singleProcessDataStore$readAndInit$api$1$updateData$2;
            } else {
                singleProcessDataStore$readAndInit$api$1$updateData$1 = new SingleProcessDataStore$readAndInit$api$1$updateData$1(this, cVar);
            }
        } else {
            singleProcessDataStore$readAndInit$api$1$updateData$1 = new SingleProcessDataStore$readAndInit$api$1$updateData$1(this, cVar);
        }
        Object obj2 = singleProcessDataStore$readAndInit$api$1$updateData$1.result;
        Object objF = nh.a.f();
        int i2 = singleProcessDataStore$readAndInit$api$1$updateData$1.label;
        ?? r4 = 2;
        try {
            try {
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            SingleProcessDataStore<T> singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$api$1$updateData$1.L$4;
                            objectRef = (Ref.ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$3;
                            booleanRef = (Ref.BooleanRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$2;
                            a aVar = (a) singleProcessDataStore$readAndInit$api$1$updateData$1.L$1;
                            p pVar2 = (p) singleProcessDataStore$readAndInit$api$1$updateData$1.L$0;
                            kotlin.c.b(obj2);
                            r12 = aVar;
                            singleProcessDataStore = singleProcessDataStore2;
                            r11 = (p<? super T, ? super c<? super T>, ? extends Object>) pVar2;
                        } else {
                            if (i2 == 2) {
                                SingleProcessDataStore singleProcessDataStore3 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$api$1$updateData$1.L$2;
                                objectRef = (Ref.ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$1;
                                a aVar2 = (a) singleProcessDataStore$readAndInit$api$1$updateData$1.L$0;
                                kotlin.c.b(obj2);
                                r4 = aVar2;
                                r13 = singleProcessDataStore3;
                                if (wh.p.b(obj2, objectRef.element)) {
                                    singleProcessDataStore$readAndInit$api$1$updateData$1 = r4;
                                } else {
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = r4;
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = objectRef;
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = obj2;
                                    singleProcessDataStore$readAndInit$api$1$updateData$1.label = 3;
                                    if (r13.writeData$datastore_core(obj2, singleProcessDataStore$readAndInit$api$1$updateData$1) == objF) {
                                        return objF;
                                    }
                                    obj = obj2;
                                    objectRef2 = objectRef;
                                    r0 = r4;
                                }
                                Object obj3 = objectRef.element;
                                singleProcessDataStore$readAndInit$api$1$updateData$1.b(null);
                                return obj3;
                            }
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = singleProcessDataStore$readAndInit$api$1$updateData$1.L$2;
                            objectRef2 = (Ref.ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.L$1;
                            a aVar3 = (a) singleProcessDataStore$readAndInit$api$1$updateData$1.L$0;
                            kotlin.c.b(obj2);
                            r0 = aVar3;
                        }
                        objectRef2.element = obj;
                        objectRef = objectRef2;
                        singleProcessDataStore$readAndInit$api$1$updateData$1 = r0;
                        Object obj4 = objectRef.element;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.b(null);
                        return obj4;
                    }
                    kotlin.c.b(obj2);
                    ?? r14 = this.$updateLock;
                    Ref.BooleanRef booleanRef2 = this.$initializationComplete;
                    Ref.ObjectRef<T> objectRef3 = this.$initData;
                    singleProcessDataStore = this.this$0;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = pVar;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = r14;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = booleanRef2;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$3 = objectRef3;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$4 = singleProcessDataStore;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.label = 1;
                    if (r14.a(null, singleProcessDataStore$readAndInit$api$1$updateData$1) == objF) {
                        return objF;
                    }
                    booleanRef = booleanRef2;
                    objectRef = objectRef3;
                    r11 = pVar;
                    r12 = r14;
                    if (booleanRef.element) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj5 = objectRef.element;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = r12;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = objectRef;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = singleProcessDataStore;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$3 = null;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.L$4 = null;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.label = 2;
                    Object objInvoke = r11.invoke(obj5, singleProcessDataStore$readAndInit$api$1$updateData$1);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    r4 = r12;
                    obj2 = objInvoke;
                    r13 = singleProcessDataStore;
                    if (wh.p.b(obj2, objectRef.element)) {
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$0 = r4;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$1 = objectRef;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.L$2 = obj2;
                        singleProcessDataStore$readAndInit$api$1$updateData$1.label = 3;
                        if (r13.writeData$datastore_core(obj2, singleProcessDataStore$readAndInit$api$1$updateData$1) == objF) {
                            return objF;
                        }
                        obj = obj2;
                        objectRef2 = objectRef;
                        r0 = r4;
                        objectRef2.element = obj;
                        objectRef = objectRef2;
                        singleProcessDataStore$readAndInit$api$1$updateData$1 = r0;
                    } else {
                        singleProcessDataStore$readAndInit$api$1$updateData$1 = r4;
                    }
                    Object obj6 = objectRef.element;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.b(null);
                    return obj6;
                } catch (Throwable th2) {
                    th = th2;
                    singleProcessDataStore$readAndInit$api$1$updateData$1 = r12;
                    singleProcessDataStore$readAndInit$api$1$updateData$1.b(null);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                singleProcessDataStore$readAndInit$api$1$updateData$1 = r4;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
