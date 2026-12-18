package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzic implements zzma, zzmd {
    private final int zzb;

    @Nullable
    private zzme zzd;
    private int zze;
    private zzph zzf;
    private zzdj zzg;
    private int zzh;

    @Nullable
    private zzwz zzi;

    @Nullable
    private zzz[] zzj;
    private long zzk;
    private long zzl;
    private boolean zzn;
    private boolean zzo;

    @Nullable
    private zzvh zzq;

    @Nullable
    @GuardedBy("lock")
    private zzmc zzr;
    private final Object zza = new Object();
    private final zzkv zzc = new zzkv();
    private long zzm = Long.MIN_VALUE;
    private zzbl zzp = zzbl.zza;

    private final void zzZ(long j, boolean z) throws zzin {
        this.zzn = false;
        this.zzl = j;
        this.zzm = j;
        zzz(j, z);
    }

    public void zzA() {
    }

    public void zzC() {
    }

    public void zzD() throws zzin {
    }

    public void zzE() {
    }

    public void zzF(zzz[] zzzVarArr, long j, long j2, zzvh zzvhVar) throws zzin {
    }

    public final void zzJ(long j) throws zzin {
        zzZ(j, false);
    }

    public final void zzK() {
        this.zzn = true;
    }

    public /* synthetic */ void zzM(float f, float f2) {
    }

    public final boolean zzQ() {
        return this.zzm == Long.MIN_VALUE;
    }

    public final boolean zzR() {
        return this.zzn;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzcU() {
        return this.zzh;
    }

    public final long zzcW() {
        return this.zzm;
    }

    public final zzin zzcX(Throwable th, @Nullable zzz zzzVar, boolean z, int i) {
        int iZzY = 4;
        if (zzzVar != null && !this.zzo) {
            this.zzo = true;
            try {
                iZzY = zzY(zzzVar) & 7;
            } catch (zzin unused) {
            } finally {
                this.zzo = false;
            }
        }
        return zzin.zzb(th, zzU(), this.zze, zzzVar, iZzY, this.zzq, z, i);
    }

    public int zze() throws zzin {
        return 0;
    }

    public final long zzf() {
        return this.zzl;
    }

    public final zzbl zzh() {
        return this.zzp;
    }

    public final zzkv zzk() {
        zzkv zzkvVar = this.zzc;
        zzkvVar.zzb = null;
        zzkvVar.zza = null;
        return zzkvVar;
    }

    @Nullable
    public zzlb zzl() {
        return null;
    }

    public final zzmd zzm() {
        return this;
    }

    @Nullable
    public final zzwz zzp() {
        return this.zzi;
    }

    public final void zzs(zzme zzmeVar, zzz[] zzzVarArr, zzwz zzwzVar, long j, boolean z, boolean z2, long j2, long j3, zzvh zzvhVar) throws zzin {
        zzdd.zzf(this.zzh == 0);
        this.zzd = zzmeVar;
        this.zzq = zzvhVar;
        this.zzh = 1;
        zzy(z, z2);
        zzH(zzzVarArr, zzwzVar, j2, j3, zzvhVar);
        zzZ(j2, z);
    }

    public /* synthetic */ void zzt() {
    }

    public void zzu(int i, @Nullable Object obj) throws zzin {
    }

    public final void zzv(int i, zzph zzphVar, zzdj zzdjVar) {
        this.zze = i;
        this.zzf = zzphVar;
        this.zzg = zzdjVar;
    }

    public void zzx() {
        throw null;
    }

    public void zzy(boolean z, boolean z2) throws zzin {
    }

    public void zzz(long j, boolean z) throws zzin {
        throw null;
    }

    public final void zzB() {
        zzmc zzmcVar;
        synchronized (this.zza) {
            zzmcVar = this.zzr;
        }
        if (zzmcVar != null) {
            zzmcVar.zza(this);
        }
    }

    public final void zzG() {
        zzdd.zzf(this.zzh == 0);
        zzA();
    }

    public final void zzH(zzz[] zzzVarArr, zzwz zzwzVar, long j, long j2, zzvh zzvhVar) throws zzin {
        zzdd.zzf(!this.zzn);
        this.zzi = zzwzVar;
        this.zzq = zzvhVar;
        if (this.zzm == Long.MIN_VALUE) {
            this.zzm = j;
        }
        this.zzj = zzzVarArr;
        this.zzk = j2;
        zzF(zzzVarArr, j, j2, zzvhVar);
    }

    public final void zzI() {
        zzdd.zzf(this.zzh == 0);
        zzkv zzkvVar = this.zzc;
        zzkvVar.zzb = null;
        zzkvVar.zza = null;
        zzC();
    }

    public final void zzL(zzmc zzmcVar) {
        synchronized (this.zza) {
            this.zzr = zzmcVar;
        }
    }

    public final void zzN(zzbl zzblVar) {
        if (Objects.equals(this.zzp, zzblVar)) {
            return;
        }
        this.zzp = zzblVar;
    }

    public final void zzO() throws zzin {
        zzdd.zzf(this.zzh == 1);
        this.zzh = 2;
        zzD();
    }

    public final void zzP() {
        zzdd.zzf(this.zzh == 2);
        this.zzh = 1;
        zzE();
    }

    public final zzz[] zzT() {
        zzz[] zzzVarArr = this.zzj;
        zzzVarArr.getClass();
        return zzzVarArr;
    }

    public final int zzcV(zzkv zzkvVar, zzhs zzhsVar, int i) {
        zzwz zzwzVar = this.zzi;
        zzwzVar.getClass();
        int iZza = zzwzVar.zza(zzkvVar, zzhsVar, i);
        if (iZza == -4) {
            if (zzhsVar.zzf()) {
                this.zzm = Long.MIN_VALUE;
                return this.zzn ? -4 : -3;
            }
            long j = zzhsVar.zze + this.zzk;
            zzhsVar.zze = j;
            this.zzm = Math.max(this.zzm, j);
        } else if (iZza == -5) {
            zzz zzzVar = zzkvVar.zza;
            zzzVar.getClass();
            long j2 = zzzVar.zzt;
            if (j2 != Long.MAX_VALUE) {
                zzx zzxVarZzb = zzzVar.zzb();
                zzxVarZzb.zzal(j2 + this.zzk);
                zzkvVar.zza = zzxVarZzb.zzan();
                return -5;
            }
        }
        return iZza;
    }

    public final int zzd(long j) {
        zzwz zzwzVar = this.zzi;
        zzwzVar.getClass();
        return zzwzVar.zzb(j - this.zzk);
    }

    public final zzdj zzi() {
        zzdj zzdjVar = this.zzg;
        zzdjVar.getClass();
        return zzdjVar;
    }

    public final zzme zzn() {
        zzme zzmeVar = this.zzd;
        zzmeVar.getClass();
        return zzmeVar;
    }

    public final zzph zzo() {
        zzph zzphVar = this.zzf;
        zzphVar.getClass();
        return zzphVar;
    }

    public final void zzq() {
        synchronized (this.zza) {
            this.zzr = null;
        }
    }

    public final void zzr() {
        zzdd.zzf(this.zzh == 1);
        zzkv zzkvVar = this.zzc;
        zzkvVar.zzb = null;
        zzkvVar.zza = null;
        this.zzh = 0;
        this.zzi = null;
        this.zzj = null;
        this.zzn = false;
        zzx();
        this.zzq = null;
    }

    public final void zzw() throws IOException {
        zzwz zzwzVar = this.zzi;
        zzwzVar.getClass();
        zzwzVar.zzd();
    }

    public zzic(int i) {
        this.zzb = i;
    }

    public final boolean zzS() {
        if (zzQ()) {
            return this.zzn;
        }
        zzwz zzwzVar = this.zzi;
        zzwzVar.getClass();
        return zzwzVar.zze();
    }
}
