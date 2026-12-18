package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaku implements zzaez {
    private final zzaez zza;
    private final zzakp zzb;

    @Nullable
    private zzakr zzg;
    private zzz zzh;
    private boolean zzi;
    private int zzd = 0;
    private int zze = 0;
    private byte[] zzf = zzex.zzb;
    private final zzen zzc = new zzen();

    public final void zzb(boolean z) {
        this.zzi = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaez
    public final /* synthetic */ int zzf(zzl zzlVar, int i, boolean z) {
        return zzaex.zza(this, zzlVar, i, z);
    }

    @Override // com.google.android.gms.internal.ads.zzaez
    public final /* synthetic */ void zzl(long j) {
    }

    @Override // com.google.android.gms.internal.ads.zzaez
    public final /* synthetic */ void zzr(zzen zzenVar, int i) {
        zzaex.zzb(this, zzenVar, i);
    }

    public static /* synthetic */ void zza(zzaku zzakuVar, long j, int i, zzakj zzakjVar) {
        zzdd.zzb(zzakuVar.zzh);
        zzfyf zzfyfVar = zzakjVar.zza;
        long j2 = zzakjVar.zzc;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zzfyfVar.size());
        Iterator it = zzfyfVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzcu) it.next()).zza());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j2);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        zzen zzenVar = zzakuVar.zzc;
        int length = bArrMarshall.length;
        zzenVar.zzJ(bArrMarshall, length);
        zzaez zzaezVar = zzakuVar.zza;
        zzaezVar.zzr(zzenVar, length);
        long j3 = zzakjVar.zzb;
        if (j3 == -9223372036854775807L) {
            zzdd.zzf(zzakuVar.zzh.zzt == Long.MAX_VALUE);
        } else {
            long j4 = zzakuVar.zzh.zzt;
            j = j4 == Long.MAX_VALUE ? j + j3 : j3 + j4;
        }
        zzaezVar.zzt(j, i | 1, length, 0, null);
    }

    private final void zzc(int i) {
        int length = this.zzf.length;
        int i2 = this.zze;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.zzd;
        int iMax = Math.max(i3 + i3, i + i3);
        byte[] bArr = this.zzf;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.zzd, bArr2, 0, i3);
        this.zzd = 0;
        this.zze = i3;
        this.zzf = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzaez
    public final int zzg(zzl zzlVar, int i, boolean z, int i2) throws IOException {
        if (this.zzg == null) {
            return this.zza.zzg(zzlVar, i, z, 0);
        }
        zzc(i);
        int iZza = zzlVar.zza(this.zzf, this.zze, i);
        if (iZza != -1) {
            this.zze += iZza;
            return iZza;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzaez
    public final void zzm(zzz zzzVar) {
        String str = zzzVar.zzo;
        str.getClass();
        zzdd.zzd(zzay.zzb(str) == 3);
        if (!zzzVar.equals(this.zzh)) {
            this.zzh = zzzVar;
            zzakp zzakpVar = this.zzb;
            this.zzg = zzakpVar.zzc(zzzVar) ? zzakpVar.zzb(zzzVar) : null;
        }
        if (this.zzg == null) {
            this.zza.zzm(zzzVar);
            return;
        }
        zzaez zzaezVar = this.zza;
        zzx zzxVarZzb = zzzVar.zzb();
        zzxVarZzb.zzah("application/x-media3-cues");
        zzxVarZzb.zzE(str);
        zzxVarZzb.zzal(Long.MAX_VALUE);
        zzxVarZzb.zzI(this.zzb.zza(zzzVar));
        zzaezVar.zzm(zzxVarZzb.zzan());
    }

    @Override // com.google.android.gms.internal.ads.zzaez
    public final void zzs(zzen zzenVar, int i, int i2) {
        if (this.zzg == null) {
            this.zza.zzs(zzenVar, i, i2);
            return;
        }
        zzc(i);
        zzenVar.zzH(this.zzf, this.zze, i);
        this.zze += i;
    }

    @Override // com.google.android.gms.internal.ads.zzaez
    public final void zzt(final long j, final int i, int i2, int i3, @Nullable zzaey zzaeyVar) {
        if (this.zzg == null) {
            this.zza.zzt(j, i, i2, i3, zzaeyVar);
            return;
        }
        zzdd.zze(zzaeyVar == null, "DRM on subtitles is not supported");
        int i4 = (this.zze - i3) - i2;
        try {
            this.zzg.zza(this.zzf, i4, i2, zzakq.zza(), new zzdn() { // from class: com.google.android.gms.internal.ads.zzakt
                public final void zza(Object obj) {
                    zzaku.zza(this.zza, j, i, (zzakj) obj);
                }
            });
        } catch (RuntimeException e) {
            if (!this.zzi) {
                throw e;
            }
            zzea.zzg("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e);
        }
        int i5 = i4 + i2;
        this.zzd = i5;
        if (i5 == this.zze) {
            this.zzd = 0;
            this.zze = 0;
        }
    }

    public zzaku(zzaez zzaezVar, zzakp zzakpVar) {
        this.zza = zzaezVar;
        this.zzb = zzakpVar;
    }
}
