package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzfyl {
    private static boolean zzd(List list, zzfvf zzfvfVar) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            if (!zzfvfVar.zza(obj)) {
                if (i > i2) {
                    try {
                        list.set(i2, obj);
                    } catch (IllegalArgumentException unused) {
                        zzc(list, zzfvfVar, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        zzc(list, zzfvfVar, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    public static Object zza(Iterable iterable, Object obj) {
        zzgal zzgalVarZzc = ((zzgab) iterable).zzc();
        return zzgalVarZzc.hasNext() ? zzgalVarZzc.next() : obj;
    }

    public static boolean zzb(Iterable iterable, zzfvf zzfvfVar) {
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            zzfvfVar.getClass();
            return zzd((List) iterable, zzfvfVar);
        }
        Iterator it = iterable.iterator();
        zzfvfVar.getClass();
        boolean z = false;
        while (it.hasNext()) {
            if (zzfvfVar.zza(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    private static void zzc(List list, zzfvf zzfvfVar, int i, int i2) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i2) {
                break;
            } else if (zzfvfVar.zza(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i2--;
            if (i2 >= i) {
                list.remove(i2);
            } else {
                return;
            }
        }
    }
}
