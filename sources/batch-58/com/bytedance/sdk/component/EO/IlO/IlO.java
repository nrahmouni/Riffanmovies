package com.bytedance.sdk.component.EO.IlO;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IlO {
    public long Bc;
    public long Cc;
    public long EO;
    public long IlO = SystemClock.elapsedRealtime();
    public long MY;
    public long lEW;
    public long tV;
    public long vCE;

    public long Bc() {
        return this.EO;
    }

    public long DmF() {
        return this.Cc;
    }

    public long NV() {
        return this.Bc;
    }

    public long bWL() {
        return this.MY;
    }

    public long lEW() {
        return this.tV;
    }

    public long rp() {
        return this.lEW;
    }

    public long tV() {
        return this.IlO;
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.IlO + ", asyncCallExecTs=" + this.MY + ", requestStartExecTs=" + this.EO + ", requestConnectStartTs=" + this.tV + ", requestConnectFinishTs=" + this.Cc + ", reqCallServerStartTs=" + this.Bc + ", reqCallServerFinishTs=" + this.lEW + '}';
    }

    public long vCE() {
        return this.vCE;
    }

    public void Cc() {
        this.vCE = SystemClock.elapsedRealtime();
    }

    public void EO() {
        this.Cc = SystemClock.elapsedRealtime();
    }

    public void EV() {
        this.Bc = SystemClock.elapsedRealtime();
    }

    public void IlO() {
        this.EO = SystemClock.elapsedRealtime();
    }

    public void MY() {
        this.tV = SystemClock.elapsedRealtime();
    }

    public void ea() {
        this.MY = SystemClock.elapsedRealtime();
    }

    public void hp() {
        this.lEW = SystemClock.elapsedRealtime();
    }
}
