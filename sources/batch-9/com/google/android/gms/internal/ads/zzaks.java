package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzaks implements zzadw {
    private final zzadw zzb;
    private final zzakp zzc;
    private final SparseArray zzd = new SparseArray();
    private boolean zze;

    public final zzaez zzw(int i, int i2) {
        if (i2 != 3) {
            this.zze = true;
            return this.zzb.zzw(i, i2);
        }
        SparseArray sparseArray = this.zzd;
        zzaku zzakuVar = (zzaku) sparseArray.get(i);
        if (zzakuVar != null) {
            return zzakuVar;
        }
        zzaku zzakuVar2 = new zzaku(this.zzb.zzw(i, 3), this.zzc);
        sparseArray.put(i, zzakuVar2);
        return zzakuVar2;
    }

    public final void zzG() {
        this.zzb.zzG();
        if (!this.zze) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.zzd;
            if (i >= sparseArray.size()) {
                return;
            }
            ((zzaku) sparseArray.valueAt(i)).zzb(true);
            i++;
        }
    }

    public final void zzP(zzaes zzaesVar) {
        this.zzb.zzP(zzaesVar);
    }

    public zzaks(zzadw zzadwVar, zzakp zzakpVar) {
        this.zzb = zzadwVar;
        this.zzc = zzakpVar;
    }
}
