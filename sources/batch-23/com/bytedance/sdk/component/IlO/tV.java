package com.bytedance.sdk.component.IlO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class tV<P, R> extends com.bytedance.sdk.component.IlO.MY<P, R> {
    private vCE EO;
    private boolean IlO = true;
    private IlO MY;

    public interface IlO {
        void IlO(Object obj);

        void IlO(Throwable th);
    }

    public interface MY {
        tV IlO();
    }

    public final void EO() {
        IlO((Throwable) null);
    }

    public /* bridge */ /* synthetic */ String IlO() {
        return super.IlO();
    }

    public abstract void IlO(P p, vCE vce) throws Exception;

    public void tV() {
        this.IlO = false;
        this.EO = null;
    }

    private boolean vCE() {
        if (this.IlO) {
            return true;
        }
        DmF.IlO(new IllegalStateException("Jsb async call already finished: " + IlO() + ", hashcode: " + hashCode()));
        return false;
    }

    public final void IlO(R r) {
        if (vCE()) {
            this.MY.IlO(r);
            tV();
        }
    }

    public void Cc() {
        tV();
    }

    public final void IlO(Throwable th) {
        if (vCE()) {
            this.MY.IlO(th);
            tV();
        }
    }

    public void IlO(P p, vCE vce, IlO ilO) throws Exception {
        this.EO = vce;
        this.MY = ilO;
        IlO(p, vce);
    }
}
