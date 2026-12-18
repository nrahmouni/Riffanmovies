package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzur implements zzxb {
    private final zzfyf zza;
    private long zzb;

    public final void zzm(long j) {
        int i = 0;
        while (true) {
            zzfyf zzfyfVar = this.zza;
            if (i >= zzfyfVar.size()) {
                return;
            }
            ((zzuq) zzfyfVar.get(i)).zzm(j);
            i++;
        }
    }

    public final boolean zzo(zzla zzlaVar) {
        boolean zZzo;
        boolean z = false;
        do {
            long jZzc = zzc();
            if (jZzc == Long.MIN_VALUE) {
                break;
            }
            int i = 0;
            zZzo = false;
            while (true) {
                zzfyf zzfyfVar = this.zza;
                if (i >= zzfyfVar.size()) {
                    break;
                }
                long jZzc2 = ((zzuq) zzfyfVar.get(i)).zzc();
                boolean z2 = jZzc2 != Long.MIN_VALUE && jZzc2 <= zzlaVar.zza;
                if (jZzc2 == jZzc || z2) {
                    zZzo |= ((zzuq) zzfyfVar.get(i)).zzo(zzlaVar);
                }
                i++;
            }
            z |= zZzo;
        } while (zZzo);
        return z;
    }

    public final boolean zzp() {
        int i = 0;
        while (true) {
            zzfyf zzfyfVar = this.zza;
            if (i >= zzfyfVar.size()) {
                return false;
            }
            if (((zzuq) zzfyfVar.get(i)).zzp()) {
                return true;
            }
            i++;
        }
    }

    public zzur(List list, List list2) {
        boolean z;
        int i = zzfyf.zzd;
        zzfyc zzfycVar = new zzfyc();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        zzdd.zzd(z);
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzfycVar.zzf(new zzuq((zzxb) list.get(i2), (List) list2.get(i2)));
        }
        this.zza = zzfycVar.zzi();
        this.zzb = -9223372036854775807L;
    }

    public final long zzb() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            zzfyf zzfyfVar = this.zza;
            if (i >= zzfyfVar.size()) {
                break;
            }
            zzuq zzuqVar = (zzuq) zzfyfVar.get(i);
            long jZzb = zzuqVar.zzb();
            if ((zzuqVar.zza().contains(1) || zzuqVar.zza().contains(2) || zzuqVar.zza().contains(4)) && jZzb != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzb);
            }
            if (jZzb != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jZzb);
            }
            i++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.zzb = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.zzb;
        if (j != -9223372036854775807L) {
            return j;
        }
        return jMin2;
    }

    public final long zzc() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            zzfyf zzfyfVar = this.zza;
            if (i >= zzfyfVar.size()) {
                break;
            }
            long jZzc = ((zzuq) zzfyfVar.get(i)).zzc();
            if (jZzc != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzc);
            }
            i++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }
}
