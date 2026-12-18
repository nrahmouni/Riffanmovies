package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgce extends zzgcc {
    private zzgce() {
        throw null;
    }

    public /* synthetic */ zzgce(zzgcf zzgcfVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgcc
    public final int zza(zzgcg zzgcgVar) {
        int i;
        synchronized (zzgcgVar) {
            i = zzgcgVar.remainingField - 1;
            zzgcgVar.remainingField = i;
        }
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzgcc
    public final void zzb(zzgcg zzgcgVar, Set set, Set set2) {
        synchronized (zzgcgVar) {
            if (zzgcgVar.seenExceptionsField == null) {
                zzgcgVar.seenExceptionsField = set2;
            }
        }
    }
}
