package kotlinx.coroutines.internal;

import hi.k0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference0Impl;
import mi.b;
import mi.w;
import mi.x;
import wh.p;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class LockFreeLinkedListNode {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    public static abstract class a extends b<LockFreeLinkedListNode> {
        public final LockFreeLinkedListNode b;
        public LockFreeLinkedListNode c;

        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public void b(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            boolean z = obj == null;
            LockFreeLinkedListNode lockFreeLinkedListNode2 = z ? this.b : this.c;
            if (lockFreeLinkedListNode2 != null && androidx.concurrent.futures.a.a(LockFreeLinkedListNode.a, lockFreeLinkedListNode, this, lockFreeLinkedListNode2) && z) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = this.b;
                LockFreeLinkedListNode lockFreeLinkedListNode4 = this.c;
                p.d(lockFreeLinkedListNode4);
                lockFreeLinkedListNode3.h(lockFreeLinkedListNode4);
            }
        }

        public a(LockFreeLinkedListNode lockFreeLinkedListNode) {
            this.b = lockFreeLinkedListNode;
        }
    }

    public final LockFreeLinkedListNode k() {
        LockFreeLinkedListNode lockFreeLinkedListNodeF = f(null);
        return lockFreeLinkedListNodeF == null ? g((LockFreeLinkedListNode) b.get(this)) : lockFreeLinkedListNodeF;
    }

    public final boolean e(LockFreeLinkedListNode lockFreeLinkedListNode) {
        b.lazySet(lockFreeLinkedListNode, this);
        a.lazySet(lockFreeLinkedListNode, this);
        while (i() == this) {
            if (androidx.concurrent.futures.a.a(a, this, this, lockFreeLinkedListNode)) {
                lockFreeLinkedListNode.h(this);
                return true;
            }
        }
        return false;
    }

    public final LockFreeLinkedListNode f(w wVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) b.get(this);
            LockFreeLinkedListNode lockFreeLinkedListNode2 = lockFreeLinkedListNode;
            while (true) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = a;
                    obj = atomicReferenceFieldUpdater.get(lockFreeLinkedListNode2);
                    if (obj == this) {
                        if (lockFreeLinkedListNode == lockFreeLinkedListNode2) {
                            return lockFreeLinkedListNode2;
                        }
                        if (!androidx.concurrent.futures.a.a(b, this, lockFreeLinkedListNode, lockFreeLinkedListNode2)) {
                            break;
                        }
                        return lockFreeLinkedListNode2;
                    }
                    if (l()) {
                        return null;
                    }
                    if (obj == wVar) {
                        return lockFreeLinkedListNode2;
                    }
                    if (obj instanceof w) {
                        ((w) obj).a(lockFreeLinkedListNode2);
                        break;
                    }
                    if (!(obj instanceof x)) {
                        p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        lockFreeLinkedListNode3 = lockFreeLinkedListNode2;
                        lockFreeLinkedListNode2 = (LockFreeLinkedListNode) obj;
                    } else {
                        if (lockFreeLinkedListNode3 != null) {
                            break;
                        }
                        lockFreeLinkedListNode2 = (LockFreeLinkedListNode) b.get(lockFreeLinkedListNode2);
                    }
                }
                if (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, lockFreeLinkedListNode3, lockFreeLinkedListNode2, ((x) obj).a)) {
                    break;
                }
                lockFreeLinkedListNode2 = lockFreeLinkedListNode3;
            }
        }
    }

    public final void h(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
            if (i() != lockFreeLinkedListNode) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(b, lockFreeLinkedListNode, lockFreeLinkedListNode2, this));
        if (l()) {
            lockFreeLinkedListNode.f(null);
        }
    }

    public final Object i() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof w)) {
                return obj;
            }
            ((w) obj).a(this);
        }
    }

    public final x o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        x xVar = (x) atomicReferenceFieldUpdater.get(this);
        if (xVar != null) {
            return xVar;
        }
        x xVar2 = new x(this);
        atomicReferenceFieldUpdater.lazySet(this, xVar2);
        return xVar2;
    }

    public final int p(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2, a aVar) {
        b.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        aVar.c = lockFreeLinkedListNode2;
        if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, lockFreeLinkedListNode2, aVar)) {
            return aVar.a(this) == null ? 1 : 2;
        }
        return 0;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode.toString.1
            public Object get() {
                return k0.a(((CallableReference) this).receiver);
            }
        } + '@' + k0.b(this);
    }

    public final LockFreeLinkedListNode g(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.l()) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) b.get(lockFreeLinkedListNode);
        }
        return lockFreeLinkedListNode;
    }

    public final LockFreeLinkedListNode j() {
        return mi.p.b(i());
    }

    public boolean l() {
        return i() instanceof x;
    }

    public boolean m() {
        if (n() == null) {
            return true;
        }
        return false;
    }

    public final LockFreeLinkedListNode n() {
        Object objI;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        do {
            objI = i();
            if (objI instanceof x) {
                return ((x) objI).a;
            }
            if (objI == this) {
                return (LockFreeLinkedListNode) objI;
            }
            p.e(objI, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            lockFreeLinkedListNode = (LockFreeLinkedListNode) objI;
        } while (!androidx.concurrent.futures.a.a(a, this, objI, lockFreeLinkedListNode.o()));
        lockFreeLinkedListNode.f(null);
        return null;
    }
}
