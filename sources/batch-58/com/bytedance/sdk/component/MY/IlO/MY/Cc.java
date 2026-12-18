package com.bytedance.sdk.component.MY.IlO.MY;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class Cc {
    public Cc Bc;
    public boolean Cc;
    public int EO;
    public final byte[] IlO;
    public int MY;
    public boolean tV;
    public Cc vCE;

    public Cc() {
        this.IlO = new byte[8192];
        this.Cc = true;
        this.tV = false;
    }

    public final Cc IlO() {
        this.tV = true;
        return new Cc(this.IlO, this.MY, this.EO, true, false);
    }

    public final Cc MY() {
        Cc cc = this.vCE;
        Cc cc2 = cc != this ? cc : null;
        Cc cc3 = this.Bc;
        if (cc3 != null) {
            cc3.vCE = cc;
        }
        Cc cc4 = this.vCE;
        if (cc4 != null) {
            cc4.Bc = cc3;
        }
        this.vCE = null;
        this.Bc = null;
        return cc2;
    }

    public final Cc IlO(Cc cc) {
        cc.Bc = this;
        cc.vCE = this.vCE;
        this.vCE.Bc = cc;
        this.vCE = cc;
        return cc;
    }

    public Cc(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.IlO = bArr;
        this.MY = i;
        this.EO = i2;
        this.tV = z;
        this.Cc = z2;
    }
}
