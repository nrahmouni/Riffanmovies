package mi;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class p {
    public static final Object a = new d0("CONDITION_FALSE");

    public static final Object a() {
        return a;
    }

    public static final LockFreeLinkedListNode b(Object obj) {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        x xVar = obj instanceof x ? (x) obj : null;
        if (xVar != null && (lockFreeLinkedListNode = xVar.a) != null) {
            return lockFreeLinkedListNode;
        }
        wh.p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (LockFreeLinkedListNode) obj;
    }
}
