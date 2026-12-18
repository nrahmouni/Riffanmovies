package com.bykv.vk.openvk.IlO.IlO.MY.EO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class IlO implements EO {
    private EO.EO Bc;
    private EO.vCE Cc;
    private EO.MY EO;
    public boolean IlO = false;
    private EO.Cc MY;
    private EO.tV lEW;
    private EO.IlO tV;
    private EO.Bc vCE;

    public final void IlO(EO.Cc cc) {
        this.MY = cc;
    }

    public final void MY() {
        try {
            EO.Cc cc = this.MY;
            if (cc != null) {
                cc.MY(this);
            }
        } catch (Throwable unused) {
        }
    }

    public final void EO() {
        try {
            EO.MY my = this.EO;
            if (my != null) {
                my.IlO(this);
            }
        } catch (Throwable unused) {
        }
    }

    public final void IlO(EO.MY my) {
        this.EO = my;
    }

    public final void tV() {
        try {
            EO.vCE vce = this.Cc;
            if (vce != null) {
                vce.EO(this);
            }
        } catch (Throwable unused) {
        }
    }

    public final void IlO(EO.IlO ilO) {
        this.tV = ilO;
    }

    public final boolean MY(int i, int i2) {
        try {
            EO.tV tVVar = this.lEW;
            if (tVVar == null || !tVVar.MY(this, i, i2)) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
        }
    }

    public final void IlO(EO.vCE vce) {
        this.Cc = vce;
    }

    public final void IlO(EO.EO eo) {
        this.Bc = eo;
    }

    public final void IlO(EO.tV tVVar) {
        this.lEW = tVVar;
    }

    public final void IlO(EO.Bc bc) {
        this.vCE = bc;
    }

    public void IlO() {
        this.MY = null;
        this.tV = null;
        this.EO = null;
        this.Cc = null;
        this.vCE = null;
        this.Bc = null;
        this.lEW = null;
    }

    public final void IlO(int i) {
        try {
            EO.IlO ilO = this.tV;
            if (ilO != null) {
                ilO.IlO(this, i);
            }
        } catch (Throwable unused) {
        }
    }

    public final void IlO(int i, int i2, int i3, int i4) {
        try {
            EO.Bc bc = this.vCE;
            if (bc != null) {
                bc.IlO(this, i, i2, i3, i4);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean IlO(int i, int i2) {
        try {
            EO.EO eo = this.Bc;
            if (eo == null || !eo.IlO(this, i, i2)) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
        }
    }

    public void IlO(boolean z) {
        this.IlO = z;
    }
}
