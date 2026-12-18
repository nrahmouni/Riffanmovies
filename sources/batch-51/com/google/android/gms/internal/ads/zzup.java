package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class zzup extends zzug {
    private final HashMap zza = new HashMap();

    @Nullable
    private Handler zzb;

    @Nullable
    private zzhj zzc;

    public abstract void zzA(Object obj, zzvj zzvjVar, zzbl zzblVar);

    public int zzw(Object obj, int i) {
        return 0;
    }

    public long zzx(Object obj, long j, @Nullable zzvh zzvhVar) {
        return j;
    }

    @Nullable
    public zzvh zzy(Object obj, zzvh zzvhVar) {
        throw null;
    }

    public final void zzB(final Object obj, zzvj zzvjVar) {
        HashMap map = this.zza;
        zzdd.zzd(!map.containsKey(obj));
        zzvi zzviVar = new zzvi() { // from class: com.google.android.gms.internal.ads.zzum
            public final void zza(zzvj zzvjVar2, zzbl zzblVar) {
                this.zza.zzA(obj, zzvjVar2, zzblVar);
            }
        };
        zzun zzunVar = new zzun(this, obj);
        map.put(obj, new zzuo(zzvjVar, zzviVar, zzunVar));
        Handler handler = this.zzb;
        handler.getClass();
        zzvjVar.zzh(handler, zzunVar);
        Handler handler2 = this.zzb;
        handler2.getClass();
        zzvjVar.zzg(handler2, zzunVar);
        zzvjVar.zzm(zzviVar, this.zzc, zzb());
        if (zzu()) {
            return;
        }
        zzvjVar.zzi(zzviVar);
    }

    @Override // com.google.android.gms.internal.ads.zzug
    @CallSuper
    public final void zzj() {
        for (zzuo zzuoVar : this.zza.values()) {
            zzuoVar.zza.zzi(zzuoVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzug
    @CallSuper
    public final void zzl() {
        for (zzuo zzuoVar : this.zza.values()) {
            zzuoVar.zza.zzk(zzuoVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzug
    @CallSuper
    public void zzn(@Nullable zzhj zzhjVar) {
        this.zzc = zzhjVar;
        this.zzb = zzex.zzy(null);
    }

    @Override // com.google.android.gms.internal.ads.zzug
    @CallSuper
    public void zzq() {
        HashMap map = this.zza;
        for (zzuo zzuoVar : map.values()) {
            zzvj zzvjVar = zzuoVar.zza;
            zzvjVar.zzp(zzuoVar.zzb);
            zzun zzunVar = zzuoVar.zzc;
            zzvjVar.zzs(zzunVar);
            zzvjVar.zzr(zzunVar);
        }
        map.clear();
    }

    @CallSuper
    public void zzz() throws IOException {
        Iterator it = this.zza.values().iterator();
        while (it.hasNext()) {
            ((zzuo) it.next()).zza.zzz();
        }
    }
}
