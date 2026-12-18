package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgcd extends zzgcc {
    private static final AtomicReferenceFieldUpdater zza = AtomicReferenceFieldUpdater.newUpdater(zzgcg.class, Set.class, "seenExceptionsField");
    private static final AtomicIntegerFieldUpdater zzb = AtomicIntegerFieldUpdater.newUpdater(zzgcg.class, "remainingField");

    private zzgcd() {
        throw null;
    }

    public /* synthetic */ zzgcd(zzgcf zzgcfVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgcc
    public final int zza(zzgcg zzgcgVar) {
        return zzb.decrementAndGet(zzgcgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgcc
    public final void zzb(zzgcg zzgcgVar, Set set, Set set2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zza;
        while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, zzgcgVar, null, set2) && atomicReferenceFieldUpdater.get(zzgcgVar) == null) {
        }
    }
}
