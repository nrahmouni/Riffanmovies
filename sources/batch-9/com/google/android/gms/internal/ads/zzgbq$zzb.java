package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzgbq$zzb extends zzgbq$zza {
    private static final AtomicReferenceFieldUpdater<zzgbq$zze, Thread> zza = AtomicReferenceFieldUpdater.newUpdater(zzgbq$zze.class, Thread.class, "thread");
    private static final AtomicReferenceFieldUpdater<zzgbq$zze, zzgbq$zze> zzb = AtomicReferenceFieldUpdater.newUpdater(zzgbq$zze.class, zzgbq$zze.class, "next");
    private static final AtomicReferenceFieldUpdater<? super zzgbq<?>, zzgbq$zze> zzc = AtomicReferenceFieldUpdater.newUpdater(zzgbq.class, zzgbq$zze.class, "waitersField");
    private static final AtomicReferenceFieldUpdater<? super zzgbq<?>, zzgbp.zzd> zzd = AtomicReferenceFieldUpdater.newUpdater(zzgbq.class, zzgbp.zzd.class, "listenersField");
    private static final AtomicReferenceFieldUpdater<? super zzgbq<?>, Object> zze = AtomicReferenceFieldUpdater.newUpdater(zzgbq.class, Object.class, "valueField");

    private zzgbq$zzb() {
        throw null;
    }

    public /* synthetic */ zzgbq$zzb(zzgbu zzgbuVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final zzgbp.zzd zza(zzgbq zzgbqVar, zzgbp.zzd zzdVar) {
        return zzd.getAndSet(zzgbqVar, zzdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final zzgbq$zze zzb(zzgbq zzgbqVar, zzgbq$zze zzgbq_zze) {
        return zzc.getAndSet(zzgbqVar, zzgbq_zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final void zzc(zzgbq$zze zzgbq_zze, zzgbq$zze zzgbq_zze2) {
        zzb.lazySet(zzgbq_zze, zzgbq_zze2);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final void zzd(zzgbq$zze zzgbq_zze, Thread thread) {
        zza.lazySet(zzgbq_zze, thread);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final boolean zze(zzgbq zzgbqVar, zzgbp.zzd zzdVar, zzgbp.zzd zzdVar2) {
        return zzgbr.zza(zzd, zzgbqVar, zzdVar, zzdVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final boolean zzf(zzgbq zzgbqVar, Object obj, Object obj2) {
        return zzgbr.zza(zze, zzgbqVar, obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final boolean zzg(zzgbq zzgbqVar, zzgbq$zze zzgbq_zze, zzgbq$zze zzgbq_zze2) {
        return zzgbr.zza(zzc, zzgbqVar, zzgbq_zze, zzgbq_zze2);
    }
}
