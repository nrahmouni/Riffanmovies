package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Deprecated
public class zzags implements zzau {
    public final String zza;
    public final String zzb;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzags zzagsVar = (zzags) obj;
            if (this.zza.equals(zzagsVar.zza) && this.zzb.equals(zzagsVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza.hashCode() + 527) * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        return "VC: " + this.zza + "=" + this.zzb;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0071 */
    public final void zza(zzar zzarVar) {
        switch (this.zza) {
            case "TITLE":
                zzarVar.zzr(this.zzb);
                break;
            case "ARTIST":
                zzarVar.zze(this.zzb);
                break;
            case "ALBUM":
                zzarVar.zzd(this.zzb);
                break;
            case "ALBUMARTIST":
                zzarVar.zzc(this.zzb);
                break;
            case "TRACKNUMBER":
                Integer numZzg = zzgbi.zzg(this.zzb, 10);
                if (numZzg != null) {
                    zzarVar.zzu(numZzg);
                    break;
                }
                break;
            case "TOTALTRACKS":
                Integer numZzg2 = zzgbi.zzg(this.zzb, 10);
                if (numZzg2 != null) {
                    zzarVar.zzt(numZzg2);
                    break;
                }
                break;
            case "DISCNUMBER":
                Integer numZzg3 = zzgbi.zzg(this.zzb, 10);
                if (numZzg3 != null) {
                    zzarVar.zzi(numZzg3);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numZzg4 = zzgbi.zzg(this.zzb, 10);
                if (numZzg4 != null) {
                    zzarVar.zzs(numZzg4);
                    break;
                }
                break;
            case "GENRE":
                zzarVar.zzj(this.zzb);
                break;
            case "DESCRIPTION":
                zzarVar.zzh(this.zzb);
                break;
        }
    }

    public zzags(String str, String str2) {
        this.zza = zzfuk.zzb(str);
        this.zzb = str2;
    }
}
