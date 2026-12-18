package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzru extends zztp implements zzlb {
    private final Context zzb;
    private final zzqg zzc;
    private final zzqo zzd;

    @Nullable
    private final zztb zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;

    @Nullable
    private zzz zzi;

    @Nullable
    private zzz zzj;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private int zzo;

    public final void zzC() {
        this.zzn = false;
        try {
            super.zzC();
            if (this.zzm) {
            }
        } finally {
            if (this.zzm) {
                this.zzm = false;
                this.zzd.zzl();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzma, com.google.android.gms.internal.ads.zzmd
    public final String zzU() {
        return "MediaCodecAudioRenderer";
    }

    public final float zzZ(float f, zzz zzzVar, zzz[] zzzVarArr) {
        int iMax = -1;
        for (zzz zzzVar2 : zzzVarArr) {
            int i = zzzVar2.zzH;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @CallSuper
    public final void zzap() {
        this.zzl = true;
    }

    @Override // com.google.android.gms.internal.ads.zzlb
    public final zzbb zzc() {
        return this.zzd.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzlb
    public final boolean zzj() {
        boolean z = this.zzn;
        this.zzn = false;
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzma
    @Nullable
    public final zzlb zzl() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzlv
    public final void zzu(int i, @Nullable Object obj) throws zzin {
        zztb zztbVar;
        if (i == 2) {
            zzqo zzqoVar = this.zzd;
            obj.getClass();
            zzqoVar.zzw(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            zze zzeVar = (zze) obj;
            zzqo zzqoVar2 = this.zzd;
            zzeVar.getClass();
            zzqoVar2.zzm(zzeVar);
            return;
        }
        if (i == 6) {
            zzf zzfVar = (zzf) obj;
            zzqo zzqoVar3 = this.zzd;
            zzfVar.getClass();
            zzqoVar3.zzo(zzfVar);
            return;
        }
        if (i == 12) {
            this.zzd.zzu((AudioDeviceInfo) obj);
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.zzo = ((Integer) obj).intValue();
            zztf zztfVarZzaB = zzaB();
            if (zztfVarZzaB == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.zzo));
            zztfVarZzaB.zzq(bundle);
            return;
        }
        if (i == 9) {
            zzqo zzqoVar4 = this.zzd;
            obj.getClass();
            zzqoVar4.zzv(((Boolean) obj).booleanValue());
        } else {
            if (i != 10) {
                super.zzu(i, obj);
                return;
            }
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            this.zzd.zzn(iIntValue);
            if (Build.VERSION.SDK_INT < 35 || (zztbVar = this.zze) == null) {
                return;
            }
            zztbVar.zzd(iIntValue);
        }
    }

    public final void zzx() {
        this.zzm = true;
        this.zzi = null;
        try {
            this.zzd.zzf();
            super.zzx();
        } catch (Throwable th) {
            super.zzx();
            throw th;
        } finally {
            this.zzc.zzu(((zztp) this).zza);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzru(Context context, zztd zztdVar, zztr zztrVar, boolean z, @Nullable Handler handler, @Nullable zzqh zzqhVar, zzqo zzqoVar) {
        super(1, zztdVar, zztrVar, false, 44100.0f);
        zzrt zzrtVar = null;
        zztb zztbVar = Build.VERSION.SDK_INT >= 35 ? new zztb(zzta.zza) : null;
        this.zzb = context.getApplicationContext();
        this.zzd = zzqoVar;
        this.zze = zztbVar;
        this.zzo = -1000;
        this.zzc = new zzqg(handler, zzqhVar);
        zzqoVar.zzq(new zzrs(this, zzrtVar));
    }

    private final int zzaW(zzti zztiVar, zzz zzzVar) {
        "OMX.google.raw.decoder".equals(zztiVar.zza);
        return zzzVar.zzp;
    }

    private static List zzaX(zztr zztrVar, zzz zzzVar, boolean z, zzqo zzqoVar) throws zztw {
        zzti zztiVarZza;
        if (zzzVar.zzo == null) {
            return zzfyf.zzn();
        }
        return (!zzqoVar.zzA(zzzVar) || (zztiVarZza = zzuc.zza()) == null) ? zzuc.zze(zztrVar, zzzVar, false, false) : zzfyf.zzo(zztiVarZza);
    }

    private final void zzaY() {
        long jZzb = this.zzd.zzb(zzW());
        if (jZzb != Long.MIN_VALUE) {
            if (!this.zzl) {
                jZzb = Math.max(this.zzk, jZzb);
            }
            this.zzk = jZzb;
            this.zzl = false;
        }
    }

    public final void zzA() {
        zztb zztbVar;
        this.zzd.zzk();
        if (Build.VERSION.SDK_INT < 35 || (zztbVar = this.zze) == null) {
            return;
        }
        zztbVar.zzb();
    }

    public final void zzD() {
        this.zzd.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzma
    public final boolean zzX() {
        return this.zzd.zzy() || super.zzX();
    }

    public final int zzaa(zztr zztrVar, zzz zzzVar) throws zztw {
        int i;
        boolean z;
        String str = zzzVar.zzo;
        if (!zzay.zzh(str)) {
            return 128;
        }
        int i2 = zzzVar.zzN;
        boolean zZzaU = zztp.zzaU(zzzVar);
        int i3 = 1;
        if (!zZzaU || (i2 != 0 && zzuc.zza() == null)) {
            i = 0;
        } else {
            zzqo zzqoVar = this.zzd;
            zzps zzpsVarZzd = zzqoVar.zzd(zzzVar);
            if (zzpsVarZzd.zzb) {
                i = true != zzpsVarZzd.zzc ? 512 : 1536;
                if (zzpsVarZzd.zzd) {
                    i |= 2048;
                }
            } else {
                i = 0;
            }
            if (zzqoVar.zzA(zzzVar)) {
                return i | 172;
            }
        }
        if (!"audio/raw".equals(str) || this.zzd.zzA(zzzVar)) {
            zzqo zzqoVar2 = this.zzd;
            if (zzqoVar2.zzA(zzex.zzA(2, zzzVar.zzG, zzzVar.zzH))) {
                List listZzaX = zzaX(zztrVar, zzzVar, false, zzqoVar2);
                if (!listZzaX.isEmpty()) {
                    if (zZzaU) {
                        zzti zztiVar = (zzti) listZzaX.get(0);
                        boolean zZzf = zztiVar.zzf(zzzVar);
                        if (!zZzf) {
                            int i4 = 1;
                            while (true) {
                                if (i4 >= listZzaX.size()) {
                                    z = true;
                                    break;
                                }
                                zzti zztiVar2 = (zzti) listZzaX.get(i4);
                                if (zztiVar2.zzf(zzzVar)) {
                                    z = false;
                                    zZzf = true;
                                    zztiVar = zztiVar2;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            z = true;
                            break;
                        }
                        int i5 = true != zZzf ? 3 : 4;
                        int i6 = 8;
                        if (zZzf && zztiVar.zzg(zzzVar)) {
                            i6 = 16;
                        }
                        return i5 | i6 | 32 | (true != zztiVar.zzg ? 0 : 64) | (true != z ? 0 : 128) | i;
                    }
                    i3 = 2;
                }
            }
        }
        return i3 | 128;
    }

    @Nullable
    public final zzie zzac(zzkv zzkvVar) throws zzin {
        zzz zzzVar = zzkvVar.zza;
        zzzVar.getClass();
        this.zzi = zzzVar;
        zzie zzieVarZzac = super.zzac(zzkvVar);
        this.zzc.zzw(zzzVar, zzieVarZzac);
        return zzieVarZzac;
    }

    public final List zzah(zztr zztrVar, zzz zzzVar, boolean z) throws zztw {
        return zzuc.zzf(zzaX(zztrVar, zzzVar, false, this.zzd), zzzVar);
    }

    public final void zzak(zzhs zzhsVar) {
        zzz zzzVar;
        if (Build.VERSION.SDK_INT < 29 || (zzzVar = zzhsVar.zza) == null || !Objects.equals(zzzVar.zzo, "audio/opus") || !zzaN()) {
            return;
        }
        ByteBuffer byteBuffer = zzhsVar.zzf;
        byteBuffer.getClass();
        zzz zzzVar2 = zzhsVar.zza;
        zzzVar2.getClass();
        int i = zzzVar2.zzJ;
        if (byteBuffer.remaining() == 8) {
            this.zzd.zzr(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    public final void zzal(Exception exc) {
        zzea.zzd("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.zzc.zzn(exc);
    }

    public final void zzam(String str, zztc zztcVar, long j, long j2) {
        this.zzc.zzs(str, j, j2);
    }

    public final void zzan(String str) {
        this.zzc.zzt(str);
    }

    public final void zzao(zzz zzzVar, @Nullable MediaFormat mediaFormat) throws zzin {
        int iZzn;
        int[] iArr;
        int i;
        zzz zzzVar2 = this.zzj;
        int[] iArr2 = null;
        if (zzzVar2 != null) {
            zzzVar = zzzVar2;
        } else if (zzaB() != null) {
            mediaFormat.getClass();
            if ("audio/raw".equals(zzzVar.zzo)) {
                iZzn = zzzVar.zzI;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iZzn = mediaFormat.getInteger("pcm-encoding");
            } else {
                iZzn = mediaFormat.containsKey("v-bits-per-sample") ? zzex.zzn(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            }
            zzx zzxVar = new zzx();
            zzxVar.zzah("audio/raw");
            zzxVar.zzab(iZzn);
            zzxVar.zzM(zzzVar.zzJ);
            zzxVar.zzN(zzzVar.zzK);
            zzxVar.zzaa(zzzVar.zzl);
            zzxVar.zzS(zzzVar.zza);
            zzxVar.zzU(zzzVar.zzb);
            zzxVar.zzV(zzzVar.zzc);
            zzxVar.zzW(zzzVar.zzd);
            zzxVar.zzaj(zzzVar.zze);
            zzxVar.zzaf(zzzVar.zzf);
            zzxVar.zzD(mediaFormat.getInteger("channel-count"));
            zzxVar.zzai(mediaFormat.getInteger("sample-rate"));
            zzz zzzVarZzan = zzxVar.zzan();
            if (this.zzg && zzzVarZzan.zzG == 6 && (i = zzzVar.zzG) < 6) {
                iArr2 = new int[i];
                for (int i2 = 0; i2 < i; i2++) {
                    iArr2[i2] = i2;
                }
            } else if (this.zzh) {
                int i3 = zzzVarZzan.zzG;
                if (i3 == 3) {
                    iArr = new int[]{0, 2, 1};
                    iArr2 = iArr;
                } else if (i3 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                    iArr2 = iArr;
                } else if (i3 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                    iArr2 = iArr;
                } else if (i3 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                    iArr2 = iArr;
                } else if (i3 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                    iArr2 = iArr;
                }
            }
            zzzVar = zzzVarZzan;
        }
        try {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 29) {
                if (zzaN()) {
                    zzn();
                }
                zzdd.zzf(i4 >= 29);
            }
            this.zzd.zze(zzzVar, 0, iArr2);
        } catch (zzqj e) {
            throw zzcX(e, e.zza, false, 5001);
        }
    }

    public final void zzaq() {
        this.zzd.zzg();
    }

    public final void zzar() throws zzin {
        try {
            this.zzd.zzj();
        } catch (zzqn e) {
            throw zzcX(e, e.zzc, e.zzb, true != zzaN() ? 5002 : 5003);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlb
    public final void zzg(zzbb zzbbVar) {
        this.zzd.zzs(zzbbVar);
    }

    public final void zzE() {
        zzaY();
        this.zzd.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzma
    public final boolean zzW() {
        if (super.zzW() && this.zzd.zzz()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzlb
    public final long zza() {
        if (zzcU() == 2) {
            zzaY();
        }
        return this.zzk;
    }

    public final zzie zzab(zzti zztiVar, zzz zzzVar, zzz zzzVar2) {
        int i;
        int i2;
        zzie zzieVarZzc = zztiVar.zzc(zzzVar, zzzVar2);
        int i3 = zzieVarZzc.zze;
        if (zzaO(zzzVar2)) {
            i3 |= 32768;
        }
        if (zzaW(zztiVar, zzzVar2) > this.zzf) {
            i3 |= 64;
        }
        String str = zztiVar.zza;
        if (i3 != 0) {
            i2 = i3;
            i = 0;
        } else {
            i = zzieVarZzc.zzd;
            i2 = 0;
        }
        return new zzie(str, zzzVar, zzzVar2, i, i2);
    }

    public final zztc zzag(zzti zztiVar, zzz zzzVar, @Nullable MediaCrypto mediaCrypto, float f) {
        boolean z;
        zzz zzzVar2;
        zzz[] zzzVarArrZzT = zzT();
        int length = zzzVarArrZzT.length;
        int iZzaW = zzaW(zztiVar, zzzVar);
        if (length != 1) {
            for (zzz zzzVar3 : zzzVarArrZzT) {
                if (zztiVar.zzc(zzzVar, zzzVar3).zzd != 0) {
                    iZzaW = Math.max(iZzaW, zzaW(zztiVar, zzzVar3));
                }
            }
        }
        this.zzf = iZzaW;
        String str = zztiVar.zza;
        int i = Build.VERSION.SDK_INT;
        this.zzg = false;
        if (!str.equals("OMX.google.opus.decoder") && !str.equals("c2.android.opus.decoder") && !str.equals("OMX.google.vorbis.decoder") && !str.equals("c2.android.vorbis.decoder")) {
            z = false;
        } else {
            z = true;
        }
        this.zzh = z;
        String str2 = zztiVar.zzc;
        int i2 = this.zzf;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str2);
        int i3 = zzzVar.zzG;
        mediaFormat.setInteger("channel-count", i3);
        int i4 = zzzVar.zzH;
        mediaFormat.setInteger("sample-rate", i4);
        zzed.zzb(mediaFormat, zzzVar.zzr);
        zzed.zza(mediaFormat, "max-input-size", i2);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        String str3 = zzzVar.zzo;
        if ("audio/ac4".equals(str3)) {
            Pair pairZza = zzdk.zza(zzzVar);
            if (pairZza != null) {
                zzed.zza(mediaFormat, "profile", ((Integer) pairZza.first).intValue());
                zzed.zza(mediaFormat, "level", ((Integer) pairZza.second).intValue());
            }
            if (i <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        if (this.zzd.zza(zzex.zzA(4, i3, i4)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzo));
        }
        if ("audio/raw".equals(zztiVar.zzb) && !"audio/raw".equals(str3)) {
            zzzVar2 = zzzVar;
        } else {
            zzzVar2 = null;
        }
        this.zzj = zzzVar2;
        return zztc.zza(zztiVar, mediaFormat, zzzVar, null, this.zze);
    }

    public final boolean zzas(long j, long j2, @Nullable zztf zztfVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzz zzzVar) throws zzin {
        byteBuffer.getClass();
        if (this.zzj != null && (i2 & 2) != 0) {
            zztfVar.getClass();
            zztfVar.zzo(i, false);
            return true;
        }
        if (z) {
            if (zztfVar != null) {
                zztfVar.zzo(i, false);
            }
            ((zztp) this).zza.zzf += i3;
            this.zzd.zzg();
            return true;
        }
        try {
            if (!this.zzd.zzx(byteBuffer, j3, i3)) {
                return false;
            }
            if (zztfVar != null) {
                zztfVar.zzo(i, false);
            }
            ((zztp) this).zza.zze += i3;
            return true;
        } catch (zzqk e) {
            zzz zzzVar2 = this.zzi;
            if (zzaN()) {
                zzn();
            }
            throw zzcX(e, zzzVar2, e.zzb, 5001);
        } catch (zzqn e2) {
            if (zzaN()) {
                zzn();
            }
            throw zzcX(e2, zzzVar, e2.zzb, 5002);
        }
    }

    public final boolean zzat(zzz zzzVar) {
        zzn();
        return this.zzd.zzA(zzzVar);
    }

    public final void zzy(boolean z, boolean z2) throws zzin {
        super.zzy(z, z2);
        this.zzc.zzv(((zztp) this).zza);
        zzn();
        zzqo zzqoVar = this.zzd;
        zzqoVar.zzt(zzo());
        zzqoVar.zzp(zzi());
    }

    public final void zzz(long j, boolean z) throws zzin {
        super.zzz(j, z);
        this.zzd.zzf();
        this.zzk = j;
        this.zzn = false;
        this.zzl = true;
    }
}
