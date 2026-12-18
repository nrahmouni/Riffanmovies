package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzaoq implements zzaor {
    private static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final zzadw zzc;
    private final zzaez zzd;
    private final zzaou zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzen zzh;
    private final int zzi;
    private final zzz zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    private final int zze(int i) {
        return (i + i) * this.zze.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaor
    public final void zzb(long j) {
        this.zzk = 0;
        this.zzl = j;
        this.zzm = 0;
        this.zzn = 0L;
    }

    private final int zzd(int i) {
        int i2 = this.zze.zzb;
        return i / (i2 + i2);
    }

    private final void zzf(int i) {
        long jZzu = this.zzl + zzex.zzu(this.zzn, 1000000L, this.zze.zzc, RoundingMode.DOWN);
        int iZze = zze(i);
        this.zzd.zzt(jZzu, 1, iZze, this.zzm - iZze, null);
        this.zzn += (long) i;
        this.zzm -= iZze;
    }

    @Override // com.google.android.gms.internal.ads.zzaor
    public final void zza(int i, long j) {
        zzaox zzaoxVar = new zzaox(this.zze, this.zzf, i, j);
        this.zzc.zzP(zzaoxVar);
        zzaez zzaezVar = this.zzd;
        zzaezVar.zzm(this.zzj);
        zzaezVar.zzl(zzaoxVar.zza());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f */
    /* JADX WARN: Code duplicated, block: B:42:0x0045 */
    /* JADX WARN: Code duplicated, block: B:44:0x0021 */
    /* JADX WARN: Code duplicated, block: B:7:0x0026 */
    /* JADX WARN: Code duplicated, block: B:9:0x002a */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003c -> B:4:0x0021). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions stack size limit reached
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    @Override // com.google.android.gms.internal.ads.zzaor
    public final boolean zzc(com.google.android.gms.internal.ads.zzadu r26, long r27) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaoq.zzc(com.google.android.gms.internal.ads.zzadu, long):boolean");
    }

    public zzaoq(zzadw zzadwVar, zzaez zzaezVar, zzaou zzaouVar) throws zzaz {
        this.zzc = zzadwVar;
        this.zzd = zzaezVar;
        this.zze = zzaouVar;
        int iMax = Math.max(1, zzaouVar.zzc / 10);
        this.zzi = iMax;
        zzen zzenVar = new zzen(zzaouVar.zzf);
        zzenVar.zzk();
        int iZzk = zzenVar.zzk();
        this.zzf = iZzk;
        int i = zzaouVar.zzb;
        int i2 = zzaouVar.zzd;
        int i3 = (((i2 - (i * 4)) * 8) / (zzaouVar.zze * i)) + 1;
        if (iZzk == i3) {
            String str = zzex.zza;
            int i4 = ((iMax + iZzk) - 1) / iZzk;
            this.zzg = new byte[i2 * i4];
            this.zzh = new zzen(i4 * (iZzk + iZzk) * i);
            int i5 = ((zzaouVar.zzc * zzaouVar.zzd) * 8) / iZzk;
            zzx zzxVar = new zzx();
            zzxVar.zzah("audio/raw");
            zzxVar.zzC(i5);
            zzxVar.zzac(i5);
            zzxVar.zzX((iMax + iMax) * i);
            zzxVar.zzD(zzaouVar.zzb);
            zzxVar.zzai(zzaouVar.zzc);
            zzxVar.zzab(2);
            this.zzj = zzxVar.zzan();
            return;
        }
        throw zzaz.zza("Expected frames per block: " + i3 + "; got: " + iZzk, null);
    }
}
