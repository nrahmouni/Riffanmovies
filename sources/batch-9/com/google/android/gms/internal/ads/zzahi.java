package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzahi extends zzahd {

    @Nullable
    public final String zza;
    public final zzfyf zzb;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahi.class == obj.getClass()) {
            zzahi zzahiVar = (zzahi) obj;
            if (Objects.equals(this.zzf, zzahiVar.zzf) && Objects.equals(this.zza, zzahiVar.zza) && this.zzb.equals(zzahiVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    private static List zzb(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final int hashCode() {
        int iHashCode = this.zzf.hashCode() + 527;
        String str = this.zza;
        return (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + this.zzb.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzahd
    public final String toString() {
        return this.zzf + ": description=" + this.zza + ": values=" + String.valueOf(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzahd
    public final void zza(zzar zzarVar) {
        switch (this.zzf) {
            case "TT2":
            case "TIT2":
                zzarVar.zzr((CharSequence) this.zzb.get(0));
                break;
            case "TP1":
            case "TPE1":
                zzarVar.zze((CharSequence) this.zzb.get(0));
                break;
            case "TP2":
            case "TPE2":
                zzarVar.zzc((CharSequence) this.zzb.get(0));
                break;
            case "TAL":
            case "TALB":
                zzarVar.zzd((CharSequence) this.zzb.get(0));
                break;
            case "TRK":
            case "TRCK":
                String str = (String) this.zzb.get(0);
                String str2 = zzex.zza;
                String[] strArrSplit = str.split("/", -1);
                try {
                    int i = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    zzarVar.zzu(Integer.valueOf(i));
                    zzarVar.zzt(numValueOf);
                    break;
                } catch (NumberFormatException unused) {
                    return;
                }
                break;
            case "TYE":
            case "TYER":
                try {
                    zzarVar.zzm(Integer.valueOf(Integer.parseInt((String) this.zzb.get(0))));
                    break;
                } catch (NumberFormatException unused2) {
                    return;
                }
                break;
            case "TDA":
            case "TDAT":
                try {
                    String str3 = (String) this.zzb.get(0);
                    int i2 = Integer.parseInt(str3.substring(2, 4));
                    int i3 = Integer.parseInt(str3.substring(0, 2));
                    zzarVar.zzl(Integer.valueOf(i2));
                    zzarVar.zzk(Integer.valueOf(i3));
                    break;
                } catch (NumberFormatException | StringIndexOutOfBoundsException unused3) {
                    return;
                }
                break;
            case "TDRC":
                List listZzb = zzb((String) this.zzb.get(0));
                int size = listZzb.size();
                if (size != 1) {
                    if (size != 2) {
                        if (size == 3) {
                            zzarVar.zzk((Integer) listZzb.get(2));
                        }
                    }
                    zzarVar.zzl((Integer) listZzb.get(1));
                }
                zzarVar.zzm((Integer) listZzb.get(0));
                break;
            case "TDRL":
                List listZzb2 = zzb((String) this.zzb.get(0));
                int size2 = listZzb2.size();
                if (size2 != 1) {
                    if (size2 != 2) {
                        if (size2 == 3) {
                            zzarVar.zzn((Integer) listZzb2.get(2));
                        }
                    }
                    zzarVar.zzo((Integer) listZzb2.get(1));
                }
                zzarVar.zzp((Integer) listZzb2.get(0));
                break;
            case "TCM":
            case "TCOM":
                zzarVar.zzf((CharSequence) this.zzb.get(0));
                break;
            case "TP3":
            case "TPE3":
                zzarVar.zzg((CharSequence) this.zzb.get(0));
                break;
            case "TXT":
            case "TEXT":
                zzarVar.zzv((CharSequence) this.zzb.get(0));
                break;
            case "TCON":
                zzfyf zzfyfVar = this.zzb;
                Integer numZzg = zzgbi.zzg((String) zzfyfVar.get(0), 10);
                if (numZzg == null) {
                    zzarVar.zzj((CharSequence) zzfyfVar.get(0));
                    break;
                } else {
                    String strZza = zzahe.zza(numZzg.intValue());
                    if (strZza != null) {
                        zzarVar.zzj(strZza);
                    }
                    break;
                }
                break;
        }
    }

    public zzahi(String str, @Nullable String str2, List list) {
        super(str);
        zzdd.zzd(!list.isEmpty());
        this.zza = str2;
        zzfyf zzfyfVarZzl = zzfyf.zzl(list);
        this.zzb = zzfyfVarZzl;
    }
}
