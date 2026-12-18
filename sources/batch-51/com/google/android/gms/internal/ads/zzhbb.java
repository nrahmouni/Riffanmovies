package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhbb {
    public static final /* synthetic */ int zza = 0;
    private static final zzhbl zzb;

    public static boolean zzJ(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static zzhbl zzm() {
        return zzb;
    }

    static {
        int i = zzhaq.zza;
        zzb = new zzhbn();
    }

    public static void zzA(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzu(i, list, z);
    }

    public static void zzB(int i, List list, zzhca zzhcaVar, zzhaz zzhazVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzgyb) zzhcaVar).zzv(i, list.get(i2), zzhazVar);
        }
    }

    public static void zzC(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzy(i, list, z);
    }

    public static void zzD(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzA(i, list, z);
    }

    public static void zzE(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzC(i, list, z);
    }

    public static void zzF(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzE(i, list, z);
    }

    public static void zzG(int i, List list, zzhca zzhcaVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzH(i, list);
    }

    public static void zzH(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzJ(i, list, z);
    }

    public static void zzI(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzL(i, list, z);
    }

    public static int zzh(int i, Object obj, zzhaz zzhazVar) {
        int i2 = i << 3;
        if (!(obj instanceof zzgzr)) {
            return zzgya.zzD(i2) + zzgya.zzA((zzhag) obj, zzhazVar);
        }
        int iZzD = zzgya.zzD(i2);
        int iZza = ((zzgzr) obj).zza();
        return iZzD + zzgya.zzD(iZza) + iZza;
    }

    public static Object zzn(Object obj, int i, List list, zzgzb zzgzbVar, Object obj2, zzhbl zzhblVar) {
        if (zzgzbVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                if (zzgzbVar.zza(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    obj2 = zzo(obj, i, iIntValue, obj2, zzhblVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!zzgzbVar.zza(iIntValue2)) {
                    obj2 = zzo(obj, i, iIntValue2, obj2, zzhblVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    public static Object zzo(Object obj, int i, int i2, Object obj2, zzhbl zzhblVar) {
        if (obj2 == null) {
            obj2 = zzhblVar.zza(obj);
        }
        zzhblVar.zzh(obj2, i, i2);
        return obj2;
    }

    public static void zzp(zzgyg zzgygVar, Object obj, Object obj2) {
        if (((zzgyr) obj2).zza.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzq(zzhbl zzhblVar, Object obj, Object obj2) {
        zzgyv zzgyvVar = (zzgyv) obj;
        zzhbm zzhbmVarZze = zzgyvVar.zzt;
        zzhbm zzhbmVar = ((zzgyv) obj2).zzt;
        if (!zzhbm.zzc().equals(zzhbmVar)) {
            if (zzhbm.zzc().equals(zzhbmVarZze)) {
                zzhbmVarZze = zzhbm.zze(zzhbmVarZze, zzhbmVar);
            } else {
                zzhbmVarZze.zzd(zzhbmVar);
            }
        }
        zzgyvVar.zzt = zzhbmVarZze;
    }

    public static void zzr(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzc(i, list, z);
    }

    public static void zzs(int i, List list, zzhca zzhcaVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zze(i, list);
    }

    public static void zzt(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzg(i, list, z);
    }

    public static void zzu(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzj(i, list, z);
    }

    public static void zzv(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzl(i, list, z);
    }

    public static void zzw(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzn(i, list, z);
    }

    public static void zzx(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzp(i, list, z);
    }

    public static void zzy(int i, List list, zzhca zzhcaVar, zzhaz zzhazVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzgyb) zzhcaVar).zzq(i, list.get(i2), zzhazVar);
        }
    }

    public static void zzz(int i, List list, zzhca zzhcaVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcaVar.zzs(i, list, z);
    }

    public static int zza(List list) {
        int iZzE;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgyw) {
            zzgyw zzgywVar = (zzgyw) list;
            iZzE = 0;
            while (i < size) {
                iZzE += zzgya.zzE(zzgywVar.zzd(i));
                i++;
            }
        } else {
            iZzE = 0;
            while (i < size) {
                iZzE += zzgya.zzE(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzE;
    }

    public static int zzb(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgya.zzD(i << 3) + 4);
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgya.zzD(i << 3) + 8);
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int iZzE;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgyw) {
            zzgyw zzgywVar = (zzgyw) list;
            iZzE = 0;
            while (i < size) {
                iZzE += zzgya.zzE(zzgywVar.zzd(i));
                i++;
            }
        } else {
            iZzE = 0;
            while (i < size) {
                iZzE += zzgya.zzE(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzE;
    }

    public static int zzg(List list) {
        int iZzE;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzv) {
            zzgzv zzgzvVar = (zzgzv) list;
            iZzE = 0;
            while (i < size) {
                iZzE += zzgya.zzE(zzgzvVar.zza(i));
                i++;
            }
        } else {
            iZzE = 0;
            while (i < size) {
                iZzE += zzgya.zzE(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iZzE;
    }

    public static int zzi(List list) {
        int iZzD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgyw) {
            zzgyw zzgywVar = (zzgyw) list;
            iZzD = 0;
            while (i < size) {
                int iZzd = zzgywVar.zzd(i);
                iZzD += zzgya.zzD((iZzd >> 31) ^ (iZzd + iZzd));
                i++;
            }
        } else {
            iZzD = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iZzD += zzgya.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iZzD;
    }

    public static int zzj(List list) {
        int iZzE;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzv) {
            zzgzv zzgzvVar = (zzgzv) list;
            iZzE = 0;
            while (i < size) {
                long jZza = zzgzvVar.zza(i);
                iZzE += zzgya.zzE((jZza >> 63) ^ (jZza + jZza));
                i++;
            }
        } else {
            iZzE = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iZzE += zzgya.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
        }
        return iZzE;
    }

    public static int zzk(List list) {
        int iZzD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgyw) {
            zzgyw zzgywVar = (zzgyw) list;
            iZzD = 0;
            while (i < size) {
                iZzD += zzgya.zzD(zzgywVar.zzd(i));
                i++;
            }
        } else {
            iZzD = 0;
            while (i < size) {
                iZzD += zzgya.zzD(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzD;
    }

    public static int zzl(List list) {
        int iZzE;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzv) {
            zzgzv zzgzvVar = (zzgzv) list;
            iZzE = 0;
            while (i < size) {
                iZzE += zzgya.zzE(zzgzvVar.zza(i));
                i++;
            }
        } else {
            iZzE = 0;
            while (i < size) {
                iZzE += zzgya.zzE(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iZzE;
    }
}
