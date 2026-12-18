package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzafg implements zzadt {
    private static final int[] zza = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] zzb = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] zzc;
    private static final byte[] zzd;
    private final byte[] zze;
    private final zzaez zzf;
    private boolean zzg;
    private long zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private zzadw zzn;
    private zzaez zzo;
    private zzaez zzp;
    private zzaes zzq;
    private long zzr;
    private boolean zzs;

    public zzafg() {
        throw null;
    }

    public zzafg(int i) {
        this.zze = new byte[1];
        this.zzk = -1;
        zzadp zzadpVar = new zzadp();
        this.zzf = zzadpVar;
        this.zzp = zzadpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final void zzf(long j, long j2) {
        this.zzh = 0L;
        this.zzi = 0;
        this.zzj = 0;
        this.zzr = j2;
        this.zzm = 0L;
    }

    static {
        String str = zzex.zza;
        zzc = "#!AMR\n".getBytes(StandardCharsets.UTF_8);
        zzd = "#!AMR-WB\n".getBytes(StandardCharsets.UTF_8);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 */
    /* JADX WARN: Code duplicated, block: B:15:0x002a */
    /* JADX WARN: Code duplicated, block: B:39:0x007b */
    private final int zza(zzadu zzaduVar) throws IOException {
        int i = this.zzj;
        if (i == 0) {
            try {
                zzaduVar.zzj();
                byte[] bArr = this.zze;
                zzaduVar.zzh(bArr, 0, 1);
                byte b = bArr[0];
                if ((b & 131) > 0) {
                    throw zzaz.zza("Invalid padding bits for frame header " + ((int) b), null);
                }
                boolean z = this.zzg;
                int i2 = (b >> 3) & 15;
                if (!z) {
                    if (!z) {
                        if (i2 >= 12 && i2 <= 14) {
                        }
                    }
                    throw zzaz.zza("Illegal AMR " + (true != z ? "NB" : "WB") + " frame type " + i2, null);
                }
                if (i2 >= 10 && i2 <= 13) {
                    if (!z) {
                        if (i2 >= 12) {
                        }
                    }
                    if (true != z) {
                    }
                    throw zzaz.zza("Illegal AMR " + (true != z ? "NB" : "WB") + " frame type " + i2, null);
                }
                i = z ? zzb[i2] : zza[i2];
                this.zzi = i;
                this.zzj = i;
                int i3 = this.zzk;
                if (i3 == -1) {
                    this.zzk = i;
                    i3 = i;
                }
                if (i3 == i) {
                    this.zzl++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iZzf = this.zzp.zzf(zzaduVar, i, true);
        if (iZzf == -1) {
            return -1;
        }
        int i4 = this.zzj - iZzf;
        this.zzj = i4;
        if (i4 > 0) {
            return 0;
        }
        this.zzp.zzt(this.zzh, 1, this.zzi, 0, null);
        this.zzh += 20000;
        return 0;
    }

    private final boolean zzh(zzadu zzaduVar) throws IOException {
        byte[] bArr = zzc;
        if (zzg(zzaduVar, bArr)) {
            this.zzg = false;
            zzaduVar.zzk(bArr.length);
            return true;
        }
        byte[] bArr2 = zzd;
        if (!zzg(zzaduVar, bArr2)) {
            return false;
        }
        this.zzg = true;
        zzaduVar.zzk(bArr2.length);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        zzdd.zzb(this.zzo);
        String str = zzex.zza;
        if (zzaduVar.zzf() == 0 && !zzh(zzaduVar)) {
            throw zzaz.zza("Could not find AMR header.", null);
        }
        if (!this.zzs) {
            this.zzs = true;
            boolean z = this.zzg;
            String str2 = true != z ? "audio/amr" : "audio/amr-wb";
            String str3 = true != z ? "audio/3gpp" : "audio/amr-wb";
            int i = true != z ? 8000 : 16000;
            int i2 = z ? zzb[8] : zza[7];
            zzaez zzaezVar = this.zzo;
            zzx zzxVar = new zzx();
            zzxVar.zzG(str2);
            zzxVar.zzah(str3);
            zzxVar.zzX(i2);
            zzxVar.zzD(1);
            zzxVar.zzai(i);
            zzaezVar.zzm(zzxVar.zzan());
        }
        int iZza = zza(zzaduVar);
        if (this.zzq == null) {
            zzaer zzaerVar = new zzaer(-9223372036854775807L, 0L);
            this.zzq = zzaerVar;
            this.zzn.zzP(zzaerVar);
        }
        return iZza == -1 ? -1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final void zze(zzadw zzadwVar) {
        this.zzn = zzadwVar;
        zzaez zzaezVarZzw = zzadwVar.zzw(0, 1);
        this.zzo = zzaezVarZzw;
        this.zzp = zzaezVarZzw;
        zzadwVar.zzG();
    }

    private static boolean zzg(zzadu zzaduVar, byte[] bArr) throws IOException {
        zzaduVar.zzj();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        zzaduVar.zzh(bArr2, 0, length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final boolean zzi(zzadu zzaduVar) throws IOException {
        return zzh(zzaduVar);
    }
}
