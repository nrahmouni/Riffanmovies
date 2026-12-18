package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzeav implements zzgcx {
    public final /* synthetic */ boolean zza;
    public final /* synthetic */ zzeaw zzb;

    public zzeav(zzeaw zzeawVar, boolean z) {
        this.zza = z;
        this.zzb = zzeawVar;
    }

    public final void zza(Throwable th) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzg("Failed to get signals bundle");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x005d */
    /* JADX WARN: Code duplicated, block: B:25:0x006e */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 */
    /* JADX WARN: Code duplicated, block: B:28:0x0078 */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 */
    /* JADX WARN: Code duplicated, block: B:31:0x0082 */
    /* JADX WARN: Code duplicated, block: B:33:0x008a */
    /* JADX WARN: Code duplicated, block: B:34:0x008c */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 */
    /* JADX WARN: Code duplicated, block: B:39:0x0099 */
    /* JADX WARN: Code duplicated, block: B:40:0x009b */
    /* JADX WARN: Code duplicated, block: B:41:0x009d */
    /* JADX WARN: Code duplicated, block: B:42:0x009f */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab */
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        List<String> listEmptyList;
        List listAsList;
        final ArrayList arrayList;
        byte b;
        zzbch.zzd.zza zzaVar;
        zzeaw zzeawVar = this.zzb;
        zzcut zzcutVar = (zzcut) obj;
        if (zzeawVar.zzf()) {
            return;
        }
        Bundle bundle = zzcutVar.zza;
        Object obj2 = bundle.get("ad_types");
        if (!(obj2 instanceof List)) {
            if (obj2 instanceof String[]) {
                listAsList = Arrays.asList((String[]) obj2);
            } else {
                listEmptyList = Collections.emptyList();
            }
            arrayList = new ArrayList();
            for (String str : listEmptyList) {
                switch (str.hashCode()) {
                    case -1396342996:
                        if (str.equals("banner")) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                        break;
                    case -1052618729:
                        if (str.equals("native")) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                        break;
                    case -239580146:
                        if (str.equals("rewarded")) {
                            b = 3;
                        } else {
                            b = -1;
                        }
                        break;
                    case 604727084:
                        if (str.equals("interstitial")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                if (b != 0) {
                    zzaVar = zzbch.zzd.zza.zzb;
                } else if (b != 1) {
                    zzaVar = zzbch.zzd.zza.zzc;
                } else if (b != 2) {
                    zzaVar = zzbch.zzd.zza.zzf;
                } else if (b != 3) {
                    zzaVar = zzbch.zzd.zza.zza;
                } else {
                    zzaVar = zzbch.zzd.zza.zzj;
                }
                arrayList.add(zzaVar);
            }
            final zzbch.zzaf.zzd zzdVarZzb = zzeaw.zzb(zzeawVar, bundle);
            final zzbch.zzab zzabVarZza = zzeaw.zza(zzeawVar, bundle);
            final boolean z = this.zza;
            zzeawVar.zza.zza(new zzffw() { // from class: com.google.android.gms.internal.ads.zzeau
                public final Object zza(Object obj3) {
                    zzeaw zzeawVar2 = this.zza.zzb;
                    SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj3;
                    if (zzeawVar2.zzf()) {
                        return null;
                    }
                    zzbch.zzaf.zzd zzdVar = zzdVarZzb;
                    zzbch.zzab zzabVar = zzabVarZza;
                    ArrayList arrayList2 = arrayList;
                    boolean z2 = z;
                    byte[] bArrZze = zzeaw.zze(zzeawVar2, z2, arrayList2, zzabVar, zzdVar);
                    zzeaz.zzf(sQLiteDatabase, z2, true);
                    zzeaz.zzc(sQLiteDatabase, zzeawVar2.zzf.zzd(), bArrZze);
                    return null;
                }
            });
        }
        listAsList = (List) obj2;
        ArrayList arrayList2 = new ArrayList(listAsList.size());
        for (Object obj3 : listAsList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        listEmptyList = Collections.unmodifiableList(arrayList2);
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            switch (str.hashCode()) {
                case -1396342996:
                    if (str.equals("banner")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    break;
                case -1052618729:
                    if (str.equals("native")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case -239580146:
                    if (str.equals("rewarded")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    break;
                case 604727084:
                    if (str.equals("interstitial")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b != 0) {
                zzaVar = zzbch.zzd.zza.zzb;
            } else if (b != 1) {
                zzaVar = zzbch.zzd.zza.zzc;
            } else if (b != 2) {
                zzaVar = zzbch.zzd.zza.zzf;
            } else if (b != 3) {
                zzaVar = zzbch.zzd.zza.zza;
            } else {
                zzaVar = zzbch.zzd.zza.zzj;
            }
            arrayList.add(zzaVar);
        }
        final zzbch.zzaf.zzd zzdVarZzb2 = zzeaw.zzb(zzeawVar, bundle);
        final zzbch.zzab zzabVarZza2 = zzeaw.zza(zzeawVar, bundle);
        final boolean z2 = this.zza;
        zzeawVar.zza.zza(new zzffw() { // from class: com.google.android.gms.internal.ads.zzeau
            public final Object zza(Object obj4) {
                zzeaw zzeawVar2 = this.zza.zzb;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj4;
                if (zzeawVar2.zzf()) {
                    return null;
                }
                zzbch.zzaf.zzd zzdVar = zzdVarZzb2;
                zzbch.zzab zzabVar = zzabVarZza2;
                ArrayList arrayList3 = arrayList;
                boolean z3 = z2;
                byte[] bArrZze = zzeaw.zze(zzeawVar2, z3, arrayList3, zzabVar, zzdVar);
                zzeaz.zzf(sQLiteDatabase, z3, true);
                zzeaz.zzc(sQLiteDatabase, zzeawVar2.zzf.zzd(), bArrZze);
                return null;
            }
        });
    }
}
