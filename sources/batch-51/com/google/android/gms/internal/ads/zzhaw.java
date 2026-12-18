package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhaw implements Iterator {
    private final ArrayDeque zza;
    private zzgxj zzb;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    private final zzgxj zzb(zzgxn zzgxnVar) {
        while (zzgxnVar instanceof zzhay) {
            zzhay zzhayVar = (zzhay) zzgxnVar;
            this.zza.push(zzhayVar);
            zzgxnVar = zzhayVar.zzd;
        }
        return (zzgxj) zzgxnVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final zzgxj next() {
        zzgxj zzgxjVarZzb;
        zzgxj zzgxjVar = this.zzb;
        if (zzgxjVar == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.zza;
            zzgxjVarZzb = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            zzgxjVarZzb = zzb(((zzhay) arrayDeque.pop()).zze);
        } while (zzgxjVarZzb.zzd() == 0);
        this.zzb = zzgxjVarZzb;
        return zzgxjVar;
    }

    public /* synthetic */ zzhaw(zzgxn zzgxnVar, zzhax zzhaxVar) {
        if (zzgxnVar instanceof zzhay) {
            zzhay zzhayVar = (zzhay) zzgxnVar;
            ArrayDeque arrayDeque = new ArrayDeque(zzhayVar.zzf());
            this.zza = arrayDeque;
            arrayDeque.push(zzhayVar);
            this.zzb = zzb(zzhayVar.zzd);
            return;
        }
        this.zza = null;
        this.zzb = (zzgxj) zzgxnVar;
    }
}
