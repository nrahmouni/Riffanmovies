package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzow implements zzpf {
    public static final zzfvw zza = new zzfvw() { // from class: com.google.android.gms.internal.ads.zzou
        public final Object zza() {
            return zzow.zzn();
        }
    };
    private static final Random zzb = new Random();
    private final zzbk zzc;
    private final zzbj zzd;
    private final HashMap zze;
    private zzpe zzf;
    private zzbl zzg;

    @Nullable
    private String zzh;
    private long zzi;

    public zzow() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzpf
    @Nullable
    public final synchronized String zze() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzpf
    public final synchronized String zzf(zzbl zzblVar, zzvh zzvhVar) {
        return zzm(zzblVar.zzn(zzvhVar.zza, this.zzd).zzc, zzvhVar).zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzpf
    public final synchronized void zzg(zzmp zzmpVar) {
        zzpe zzpeVar;
        String str = this.zzh;
        if (str != null) {
            zzov zzovVar = (zzov) this.zze.get(str);
            zzovVar.getClass();
            zzo(zzovVar);
        }
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zzov zzovVar2 = (zzov) it.next();
            it.remove();
            if (zzovVar2.zzf && (zzpeVar = this.zzf) != null) {
                zzpeVar.zzv(zzmpVar, zzovVar2.zzb, false);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpf
    public final void zzh(zzpe zzpeVar) {
        this.zzf = zzpeVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c */
    /* JADX WARN: Code duplicated, block: B:20:0x0046 */
    /* JADX WARN: Code duplicated, block: B:27:0x006a */
    /* JADX WARN: Code duplicated, block: B:30:0x008c */
    @Override // com.google.android.gms.internal.ads.zzpf
    public final synchronized void zzi(zzmp zzmpVar) {
        int i;
        zzov zzovVarZzm;
        Object obj;
        int i2;
        zzov zzovVarZzm2;
        zzov zzovVar;
        this.zzf.getClass();
        zzbl zzblVar = zzmpVar.zzb;
        if (!zzblVar.zzo()) {
            zzvh zzvhVar = zzmpVar.zzd;
            if (zzvhVar == null) {
                i = zzmpVar.zzc;
                zzovVarZzm = zzm(i, zzvhVar);
                if (this.zzh == null) {
                    this.zzh = zzovVarZzm.zzb;
                }
                if (zzvhVar != null) {
                    obj = zzvhVar.zza;
                    long j = zzvhVar.zzd;
                    i2 = zzvhVar.zzb;
                    zzovVarZzm2 = zzm(i, new zzvh(obj, j, i2));
                    if (!zzovVarZzm2.zzf) {
                        zzovVarZzm2.zzf = true;
                        zzbj zzbjVar = this.zzd;
                        zzblVar.zzn(obj, zzbjVar);
                        zzbjVar.zzg(i2);
                        Math.max(0L, zzex.zzv(0L) + zzex.zzv(0L));
                        String unused = zzovVarZzm2.zzb;
                    }
                }
                if (!zzovVarZzm.zzf) {
                    zzovVarZzm.zzf = true;
                    String unused2 = zzovVarZzm.zzb;
                }
                if (zzovVarZzm.zzb.equals(this.zzh)) {
                    zzovVarZzm.zzg = true;
                    this.zzf.zzu(zzmpVar, zzovVarZzm.zzb);
                }
            } else if (zzvhVar.zzd >= zzl() && ((zzovVar = (zzov) this.zze.get(this.zzh)) == null || zzovVar.zzd != -1 || zzovVar.zzc == zzmpVar.zzc)) {
                i = zzmpVar.zzc;
                zzovVarZzm = zzm(i, zzvhVar);
                if (this.zzh == null) {
                    this.zzh = zzovVarZzm.zzb;
                }
                if (zzvhVar != null && zzvhVar.zzb()) {
                    obj = zzvhVar.zza;
                    long j2 = zzvhVar.zzd;
                    i2 = zzvhVar.zzb;
                    zzovVarZzm2 = zzm(i, new zzvh(obj, j2, i2));
                    if (!zzovVarZzm2.zzf) {
                        zzovVarZzm2.zzf = true;
                        zzbj zzbjVar2 = this.zzd;
                        zzblVar.zzn(obj, zzbjVar2);
                        zzbjVar2.zzg(i2);
                        Math.max(0L, zzex.zzv(0L) + zzex.zzv(0L));
                        String unused3 = zzovVarZzm2.zzb;
                    }
                }
                if (!zzovVarZzm.zzf) {
                    zzovVarZzm.zzf = true;
                    String unused4 = zzovVarZzm.zzb;
                }
                if (zzovVarZzm.zzb.equals(this.zzh) && !zzovVarZzm.zzg) {
                    zzovVarZzm.zzg = true;
                    this.zzf.zzu(zzmpVar, zzovVarZzm.zzb);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpf
    public final synchronized void zzj(zzmp zzmpVar, int i) {
        this.zzf.getClass();
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zzov zzovVar = (zzov) it.next();
            if (zzovVar.zzk(zzmpVar)) {
                it.remove();
                if (zzovVar.zzf) {
                    boolean zEquals = zzovVar.zzb.equals(this.zzh);
                    boolean z = false;
                    if (i == 0 && zEquals && zzovVar.zzg) {
                        z = true;
                    }
                    if (zEquals) {
                        zzo(zzovVar);
                    }
                    this.zzf.zzv(zzmpVar, zzovVar.zzb, z);
                }
            }
        }
        zzp(zzmpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpf
    public final synchronized void zzk(zzmp zzmpVar) {
        this.zzf.getClass();
        zzbl zzblVar = this.zzg;
        this.zzg = zzmpVar.zzb;
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zzov zzovVar = (zzov) it.next();
            if (!zzovVar.zzl(zzblVar, this.zzg) || zzovVar.zzk(zzmpVar)) {
                it.remove();
                if (zzovVar.zzf) {
                    if (zzovVar.zzb.equals(this.zzh)) {
                        zzo(zzovVar);
                    }
                    this.zzf.zzv(zzmpVar, zzovVar.zzb, false);
                }
            }
        }
        zzp(zzmpVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzl() {
        zzov zzovVar = (zzov) this.zze.get(this.zzh);
        return (zzovVar == null || zzovVar.zzd == -1) ? this.zzi + 1 : zzovVar.zzd;
    }

    private final zzov zzm(int i, @Nullable zzvh zzvhVar) {
        HashMap map = this.zze;
        long j = Long.MAX_VALUE;
        zzov zzovVar = null;
        for (zzov zzovVar2 : map.values()) {
            zzovVar2.zzg(i, zzvhVar);
            if (zzovVar2.zzj(i, zzvhVar)) {
                long j2 = zzovVar2.zzd;
                if (j2 == -1 || j2 < j) {
                    zzovVar = zzovVar2;
                    j = j2;
                } else if (j2 == j) {
                    String str = zzex.zza;
                    if (zzovVar.zze != null && zzovVar2.zze != null) {
                        zzovVar = zzovVar2;
                    }
                }
            }
        }
        if (zzovVar != null) {
            return zzovVar;
        }
        String strZzn = zzn();
        zzov zzovVar3 = new zzov(this, strZzn, i, zzvhVar);
        map.put(strZzn, zzovVar3);
        return zzovVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzn() {
        byte[] bArr = new byte[12];
        zzb.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private final void zzp(zzmp zzmpVar) {
        if (zzmpVar.zzb.zzo()) {
            String str = this.zzh;
            if (str != null) {
                zzov zzovVar = (zzov) this.zze.get(str);
                zzovVar.getClass();
                zzo(zzovVar);
                return;
            }
            return;
        }
        zzov zzovVar2 = (zzov) this.zze.get(this.zzh);
        int i = zzmpVar.zzc;
        zzvh zzvhVar = zzmpVar.zzd;
        zzov zzovVarZzm = zzm(i, zzvhVar);
        this.zzh = zzovVarZzm.zzb;
        zzi(zzmpVar);
        if (zzvhVar == null || !zzvhVar.zzb()) {
            return;
        }
        if (zzovVar2 != null) {
            if (zzovVar2.zzd == zzvhVar.zzd && zzovVar2.zze != null && zzovVar2.zze.zzb == zzvhVar.zzb && zzovVar2.zze.zzc == zzvhVar.zzc) {
                return;
            }
        }
        String unused = zzm(i, new zzvh(zzvhVar.zza, zzvhVar.zzd)).zzb;
        String unused2 = zzovVarZzm.zzb;
    }

    public zzow(zzfvw zzfvwVar) {
        this.zzc = new zzbk();
        this.zzd = new zzbj();
        this.zze = new HashMap();
        this.zzg = zzbl.zza;
        this.zzi = -1L;
    }

    private final void zzo(zzov zzovVar) {
        if (zzovVar.zzd != -1) {
            this.zzi = zzovVar.zzd;
        }
        this.zzh = null;
    }
}
