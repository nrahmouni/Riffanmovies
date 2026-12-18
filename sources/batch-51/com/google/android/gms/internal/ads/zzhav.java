package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhav {
    private final ArrayDeque zza = new ArrayDeque();

    private zzhav() {
    }

    public /* synthetic */ zzhav(zzhax zzhaxVar) {
    }

    private static final int zzc(int i) {
        int iBinarySearch = Arrays.binarySearch(zzhay.zza, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    public static /* bridge */ /* synthetic */ zzgxn zza(zzhav zzhavVar, zzgxn zzgxnVar, zzgxn zzgxnVar2) {
        zzhavVar.zzb(zzgxnVar);
        zzhavVar.zzb(zzgxnVar2);
        ArrayDeque arrayDeque = zzhavVar.zza;
        zzgxn zzhayVar = (zzgxn) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            zzhayVar = new zzhay((zzgxn) arrayDeque.pop(), zzhayVar);
        }
        return zzhayVar;
    }

    private final void zzb(zzgxn zzgxnVar) {
        zzhax zzhaxVar;
        if (zzgxnVar.zzh()) {
            int iZzc = zzc(zzgxnVar.zzd());
            ArrayDeque arrayDeque = this.zza;
            int iZzc2 = zzhay.zzc(iZzc + 1);
            if (!arrayDeque.isEmpty() && ((zzgxn) arrayDeque.peek()).zzd() < iZzc2) {
                int iZzc3 = zzhay.zzc(iZzc);
                zzgxn zzhayVar = (zzgxn) arrayDeque.pop();
                while (true) {
                    zzhaxVar = null;
                    if (arrayDeque.isEmpty() || ((zzgxn) arrayDeque.peek()).zzd() >= iZzc3) {
                        break;
                    } else {
                        zzhayVar = new zzhay((zzgxn) arrayDeque.pop(), zzhayVar);
                    }
                }
                zzhay zzhayVar2 = new zzhay(zzhayVar, zzgxnVar);
                while (!arrayDeque.isEmpty()) {
                    if (((zzgxn) arrayDeque.peek()).zzd() >= zzhay.zzc(zzc(zzhayVar2.zzd()) + 1)) {
                        break;
                    } else {
                        zzhayVar2 = new zzhay((zzgxn) arrayDeque.pop(), zzhayVar2);
                    }
                }
                arrayDeque.push(zzhayVar2);
                return;
            }
            arrayDeque.push(zzgxnVar);
            return;
        }
        if (zzgxnVar instanceof zzhay) {
            zzhay zzhayVar3 = (zzhay) zzgxnVar;
            zzb(zzhayVar3.zzd);
            zzb(zzhayVar3.zze);
            return;
        }
        throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzgxnVar.getClass())));
    }
}
