package hi;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a0 {
    public final Object a;
    public final l b;
    public final vh.l<Throwable, ih.s> c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f55e;

    /* JADX WARN: Multi-variable type inference failed */
    public a0(Object obj, l lVar, vh.l<? super Throwable, ih.s> lVar2, Object obj2, Throwable th) {
        this.a = obj;
        this.b = lVar;
        this.c = lVar2;
        this.d = obj2;
        this.f55e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a0 b(a0 a0Var, Object obj, l lVar, vh.l lVar2, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = a0Var.a;
        }
        if ((i & 2) != 0) {
            lVar = a0Var.b;
        }
        l lVar3 = lVar;
        if ((i & 4) != 0) {
            lVar2 = a0Var.c;
        }
        vh.l lVar4 = lVar2;
        if ((i & 8) != 0) {
            obj2 = a0Var.d;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = a0Var.f55e;
        }
        return a0Var.a(obj, lVar3, lVar4, obj4, th);
    }

    public final a0 a(Object obj, l lVar, vh.l<? super Throwable, ih.s> lVar2, Object obj2, Throwable th) {
        return new a0(obj, lVar, lVar2, obj2, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return wh.p.b(this.a, a0Var.a) && wh.p.b(this.b, a0Var.b) && wh.p.b(this.c, a0Var.c) && wh.p.b(this.d, a0Var.d) && wh.p.b(this.f55e, a0Var.f55e);
    }

    public int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        l lVar = this.b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        vh.l<Throwable, ih.s> lVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (lVar2 == null ? 0 : lVar2.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f55e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.f55e + ')';
    }

    public final boolean c() {
        return this.f55e != null;
    }

    public final void d(o<?> oVar, Throwable th) {
        l lVar = this.b;
        if (lVar != null) {
            oVar.m(lVar, th);
        }
        vh.l<Throwable, ih.s> lVar2 = this.c;
        if (lVar2 != null) {
            oVar.o(lVar2, th);
        }
    }

    public /* synthetic */ a0(Object obj, l lVar, vh.l lVar2, Object obj2, Throwable th, int i, wh.i iVar) {
        this(obj, (i & 2) != 0 ? null : lVar, (i & 4) != 0 ? null : lVar2, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
