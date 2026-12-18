package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
abstract class zzgcg extends zzgbp.zzf {
    private static final zzgcc zzbg;
    private static final zzgdk zzbh = new zzgdk(zzgcg.class);
    public volatile int remainingField;
    public volatile Set<Throwable> seenExceptionsField = null;

    public zzgcg(int i) {
        this.remainingField = i;
    }

    public abstract void zzw(Set set);

    static {
        Throwable th;
        zzgcc zzgceVar;
        zzgcf zzgcfVar = null;
        try {
            zzgceVar = new zzgcd(zzgcfVar);
            th = null;
        } catch (Throwable th2) {
            th = th2;
            zzgceVar = new zzgce(zzgcfVar);
        }
        zzbg = zzgceVar;
        if (th != null) {
            zzbh.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
    }

    public final int zzB() {
        return zzbg.zza(this);
    }

    public final Set zzC() {
        Set<Throwable> set = this.seenExceptionsField;
        if (set != null) {
            return set;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        zzw(setNewSetFromMap);
        zzbg.zzb(this, null, setNewSetFromMap);
        Set<Throwable> set2 = this.seenExceptionsField;
        Objects.requireNonNull(set2);
        return set2;
    }
}
