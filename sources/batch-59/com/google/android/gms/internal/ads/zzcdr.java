package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcdr extends zzcdl implements zzhj {
    private static final AtomicInteger zzd = new AtomicInteger(0);
    private String zze;
    private final zzcby zzf;
    private boolean zzg;
    private final zzcdq zzh;
    private final zzccv zzi;
    private ByteBuffer zzj;
    private boolean zzk;
    private final Object zzl;
    private final String zzm;
    private final int zzn;
    private boolean zzo;

    public final void zza(zzgj zzgjVar, zzgo zzgoVar, boolean z, int i) {
    }

    public final void zzb(zzgj zzgjVar, zzgo zzgoVar, boolean z) {
    }

    public final void zzc(zzgj zzgjVar, zzgo zzgoVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void zzf() {
        this.zzg = true;
    }

    public final String zzk() {
        return this.zze;
    }

    public final boolean zzm() {
        return this.zzo;
    }

    public static int zzi() {
        return zzd.get();
    }

    private final void zzx() {
        int iZza = (int) this.zzh.zza();
        int iZza2 = (int) this.zzi.zza(this.zzj);
        int iPosition = this.zzj.position();
        int iRound = Math.round(iZza2 * (iPosition / iZza));
        int iZzs = zzcbq.zzs();
        int iZzu = zzcbq.zzu();
        String str = this.zze;
        zzn(str, zzv(str), iPosition, iZza, iRound, iZza2, iRound > 0, iZzs, iZzu);
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void release() {
        zzd.decrementAndGet();
    }

    public final void zzd(zzgj zzgjVar, zzgo zzgoVar, boolean z) {
        if (zzgjVar instanceof zzgw) {
            this.zzh.zzb((zzgw) zzgjVar);
        }
    }

    public final ByteBuffer zzl() {
        synchronized (this.zzl) {
            ByteBuffer byteBuffer = this.zzj;
            if (byteBuffer != null && !this.zzk) {
                byteBuffer.flip();
                this.zzk = true;
            }
            this.zzg = true;
        }
        return this.zzj;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0143 */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0148, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.google.android.gms.internal.ads.zzcdl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzt(java.lang.String r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcdr.zzt(java.lang.String):boolean");
    }

    public zzcdr(zzcbz zzcbzVar, zzcby zzcbyVar) {
        String strZzr;
        int iZzf;
        super(zzcbzVar);
        this.zzf = zzcbyVar;
        this.zzh = new zzcdq();
        this.zzi = new zzccv();
        this.zzl = new Object();
        if (zzcbzVar != null) {
            strZzr = zzcbzVar.zzr();
        } else {
            strZzr = null;
        }
        this.zzm = (String) zzfvc.zzd(strZzr).zzb("");
        if (zzcbzVar != null) {
            iZzf = zzcbzVar.zzf();
        } else {
            iZzf = 0;
        }
        this.zzn = iZzf;
        zzd.incrementAndGet();
    }

    public static final String zzv(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzk(str)));
    }
}
