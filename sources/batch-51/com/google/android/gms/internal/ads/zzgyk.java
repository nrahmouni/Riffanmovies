package com.google.android.gms.internal.ads;

import com.google.gson.stream.JsonScope;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgyk {
    private static final zzgyk zzb = new zzgyk(true);
    public final zzhbh zza = new zzhbc();
    private boolean zzc;
    private boolean zzd;

    private zzgyk() {
    }

    public static zzgyk zze() {
        return zzb;
    }

    private zzgyk(boolean z) {
        zzg();
        zzg();
    }

    public static int zza(zzhby zzhbyVar, int i, Object obj) {
        int iZzD = zzgya.zzD(i << 3);
        if (zzhbyVar == zzhby.zzj) {
            zzhag zzhagVar = (zzhag) obj;
            Charset charset = zzgzi.zza;
            if (zzhagVar instanceof zzgwx) {
                throw null;
            }
            iZzD += iZzD;
        }
        return iZzD + zzb(zzhbyVar, obj);
    }

    public static int zzb(zzhby zzhbyVar, Object obj) {
        int iZzd;
        int iZzD;
        zzhby zzhbyVar2 = zzhby.zza;
        zzhbz zzhbzVar = zzhbz.INT;
        switch (zzhbyVar.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                int i = zzgya.zzf;
                return 8;
            case 1:
                ((Float) obj).floatValue();
                int i2 = zzgya.zzf;
                return 4;
            case 2:
                return zzgya.zzE(((Long) obj).longValue());
            case 3:
                return zzgya.zzE(((Long) obj).longValue());
            case 4:
                return zzgya.zzE(((Integer) obj).intValue());
            case 5:
                ((Long) obj).longValue();
                int i3 = zzgya.zzf;
                return 8;
            case 6:
                ((Integer) obj).intValue();
                int i4 = zzgya.zzf;
                return 4;
            case 7:
                ((Boolean) obj).booleanValue();
                int i5 = zzgya.zzf;
                return 1;
            case JsonScope.CLOSED /* 8 */:
                if (!(obj instanceof zzgxn)) {
                    return zzgya.zzC((String) obj);
                }
                int i6 = zzgya.zzf;
                iZzd = ((zzgxn) obj).zzd();
                iZzD = zzgya.zzD(iZzd);
                break;
                break;
            case 9:
                int i7 = zzgya.zzf;
                return ((zzhag) obj).zzaY();
            case 10:
                if (!(obj instanceof zzgzq)) {
                    return zzgya.zzz((zzhag) obj);
                }
                int i8 = zzgya.zzf;
                iZzd = ((zzgzq) obj).zza();
                iZzD = zzgya.zzD(iZzd);
                break;
                break;
            case 11:
                if (!(obj instanceof zzgxn)) {
                    int i9 = zzgya.zzf;
                    iZzd = ((byte[]) obj).length;
                    iZzD = zzgya.zzD(iZzd);
                } else {
                    int i10 = zzgya.zzf;
                    iZzd = ((zzgxn) obj).zzd();
                    iZzD = zzgya.zzD(iZzd);
                }
                break;
            case 12:
                return zzgya.zzD(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzgyz ? zzgya.zzE(((zzgyz) obj).zza()) : zzgya.zzE(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).intValue();
                int i11 = zzgya.zzf;
                return 4;
            case 15:
                ((Long) obj).longValue();
                int i12 = zzgya.zzf;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzgya.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzgya.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iZzD + iZzd;
    }

    private static boolean zzk(Object obj) {
        if (obj instanceof zzhah) {
            return ((zzhah) obj).zzbw();
        }
        if (obj instanceof zzgzq) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzgyk zzgykVar = new zzgyk();
        zzhbh zzhbhVar = this.zza;
        int iZzc = zzhbhVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            Map.Entry entryZzg = zzhbhVar.zzg(i);
            zzgykVar.zzh((zzgyj) ((zzhbd) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzhbhVar.zzd()) {
            zzgykVar.zzh((zzgyj) entry.getKey(), entry.getValue());
        }
        zzgykVar.zzd = this.zzd;
        return zzgykVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzgyk) {
            return this.zza.equals(((zzgyk) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        zzhbh zzhbhVar = this.zza;
        int iZzc = zzhbhVar.zzc();
        int iZzl = 0;
        for (int i = 0; i < iZzc; i++) {
            iZzl += zzl(zzhbhVar.zzg(i));
        }
        Iterator it = zzhbhVar.zzd().iterator();
        while (it.hasNext()) {
            iZzl += zzl((Map.Entry) it.next());
        }
        return iZzl;
    }

    public final Iterator zzf() {
        zzhbh zzhbhVar = this.zza;
        if (zzhbhVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.zzd ? new zzgzo(zzhbhVar.entrySet().iterator()) : zzhbhVar.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzc) {
            return;
        }
        zzhbh zzhbhVar = this.zza;
        int iZzc = zzhbhVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            Object value = zzhbhVar.zzg(i).getValue();
            if (value instanceof zzgyv) {
                ((zzgyv) value).zzbU();
            }
        }
        Iterator it = zzhbhVar.zzd().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzgyv) {
                ((zzgyv) value2).zzbU();
            }
        }
        zzhbhVar.zza();
        this.zzc = true;
    }

    public final boolean zzi() {
        zzhbh zzhbhVar = this.zza;
        int iZzc = zzhbhVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            if (!zzj(zzhbhVar.zzg(i))) {
                return false;
            }
        }
        Iterator it = zzhbhVar.zzd().iterator();
        while (it.hasNext()) {
            if (!zzj((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static int zzc(zzgyj zzgyjVar, Object obj) {
        zzhby zzhbyVarZzb = zzgyjVar.zzb();
        int iZza = zzgyjVar.zza();
        if (zzgyjVar.zze()) {
            List list = (List) obj;
            int size = list.size();
            int i = 0;
            if (zzgyjVar.zzd()) {
                if (list.isEmpty()) {
                    return 0;
                }
                int iZzb = 0;
                while (i < size) {
                    iZzb += zzb(zzhbyVarZzb, list.get(i));
                    i++;
                }
                return zzgya.zzD(iZza << 3) + iZzb + zzgya.zzD(iZzb);
            }
            int iZza2 = 0;
            while (i < size) {
                iZza2 += zza(zzhbyVarZzb, iZza, list.get(i));
                i++;
            }
            return iZza2;
        }
        return zza(zzhbyVarZzb, iZza, obj);
    }

    private static boolean zzj(Map.Entry entry) {
        zzgyj zzgyjVar = (zzgyj) entry.getKey();
        if (zzgyjVar.zzc() == zzhbz.MESSAGE) {
            if (zzgyjVar.zze()) {
                List list = (List) entry.getValue();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (!zzk(list.get(i))) {
                        return false;
                    }
                }
                return true;
            }
            return zzk(entry.getValue());
        }
        return true;
    }

    private static final int zzl(Map.Entry entry) {
        int i;
        int iZzD;
        int iZzD2;
        zzgyj zzgyjVar = (zzgyj) entry.getKey();
        Object value = entry.getValue();
        if (zzgyjVar.zzc() == zzhbz.MESSAGE && !zzgyjVar.zze() && !zzgyjVar.zzd()) {
            if (value instanceof zzgzq) {
                int iZza = ((zzgyj) entry.getKey()).zza();
                int iZzD3 = zzgya.zzD(8);
                i = iZzD3 + iZzD3;
                iZzD = zzgya.zzD(16) + zzgya.zzD(iZza);
                int iZzD4 = zzgya.zzD(24);
                int iZza2 = ((zzgzq) value).zza();
                iZzD2 = iZzD4 + zzgya.zzD(iZza2) + iZza2;
            } else {
                int iZza3 = ((zzgyj) entry.getKey()).zza();
                int iZzD5 = zzgya.zzD(8);
                i = iZzD5 + iZzD5;
                iZzD = zzgya.zzD(16) + zzgya.zzD(iZza3);
                iZzD2 = zzgya.zzD(24) + zzgya.zzz((zzhag) value);
            }
            return i + iZzD + iZzD2;
        }
        return zzc(zzgyjVar, value);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:? */
    private static final void zzm(zzgyj zzgyjVar, Object obj) {
        boolean z;
        zzhby zzhbyVarZzb = zzgyjVar.zzb();
        Charset charset = zzgzi.zza;
        obj.getClass();
        zzhby zzhbyVar = zzhby.zza;
        zzhbz zzhbzVar = zzhbz.INT;
        switch (zzhbyVarZzb.zza().ordinal()) {
            case 0:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
            case 1:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
            case 2:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
            case 3:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
            case 4:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
            case 5:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
            case 6:
                if ((obj instanceof zzgxn) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
            case 7:
                if ((obj instanceof Integer) || (obj instanceof zzgyz)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
            case JsonScope.CLOSED /* 8 */:
                if ((obj instanceof zzhag) || (obj instanceof zzgzq)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzgyjVar.zza()), zzgyjVar.zzb().zza(), obj.getClass().getName()));
        }
    }

    public final void zzh(zzgyj zzgyjVar, Object obj) {
        if (zzgyjVar.zze()) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Object obj2 = list.get(i);
                    zzm(zzgyjVar, obj2);
                    arrayList.add(obj2);
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            zzm(zzgyjVar, obj);
        }
        if (obj instanceof zzgzq) {
            this.zzd = true;
        }
        this.zza.put(zzgyjVar, obj);
    }
}
