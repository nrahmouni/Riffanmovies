package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzege {

    @GuardedBy("this")
    private final zzgdv zzc;

    @GuardedBy("this")
    private zzegu zzf;
    private final String zzh;
    private final int zzi;
    private final zzegt zzj;
    private zzfbt zzk;

    @GuardedBy("this")
    private final Map zza = new HashMap();

    @GuardedBy("this")
    private final List zzb = new ArrayList();

    @GuardedBy("this")
    private final List zzd = new ArrayList();

    @GuardedBy("this")
    private final Set zze = new HashSet();

    @GuardedBy("this")
    private int zzg = Integer.MAX_VALUE;

    @GuardedBy("this")
    private boolean zzl = false;

    private final synchronized void zze() {
        this.zzj.zzi(this.zzk);
        zzegu zzeguVar = this.zzf;
        if (zzeguVar != null) {
            this.zzc.zzc(zzeguVar);
        } else {
            this.zzc.zzd(new zzegx(3, this.zzh));
        }
    }

    private final synchronized boolean zzf(boolean z) {
        for (zzfbt zzfbtVar : this.zzb) {
            Integer num = (Integer) this.zza.get(zzfbtVar);
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
            if (z || !this.zze.contains(zzfbtVar.zzat)) {
                if (numValueOf.intValue() < this.zzg) {
                    return true;
                }
                if (numValueOf.intValue() > this.zzg) {
                    break;
                }
            }
        }
        return false;
    }

    private final synchronized boolean zzg() {
        boolean z;
        Iterator it = this.zzd.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) this.zza.get((zzfbt) it.next());
            if (Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE).intValue() < this.zzg) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    private final synchronized boolean zzh() {
        return zzf(true) || zzg();
    }

    private final synchronized boolean zzi() {
        if (this.zzl) {
            return false;
        }
        List list = this.zzb;
        if (!list.isEmpty() && ((zzfbt) list.get(0)).zzav && !this.zzd.isEmpty()) {
            return false;
        }
        if (!zzd()) {
            List list2 = this.zzd;
            if (list2.size() < this.zzi && zzf(false)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized zzfbt zza() {
        if (zzi()) {
            int i = 0;
            while (true) {
                List list = this.zzb;
                if (i >= list.size()) {
                    break;
                }
                zzfbt zzfbtVar = (zzfbt) list.get(i);
                String str = zzfbtVar.zzat;
                Set set = this.zze;
                if (!set.contains(str)) {
                    if (zzfbtVar.zzav) {
                        this.zzl = true;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        set.add(str);
                    }
                    this.zzd.add(zzfbtVar);
                    return (zzfbt) list.remove(i);
                }
                i++;
            }
        }
        return null;
    }

    public final synchronized void zzb(Throwable th, zzfbt zzfbtVar) {
        this.zzl = false;
        this.zzd.remove(zzfbtVar);
        this.zze.remove(zzfbtVar.zzat);
        if (zzd() || zzh()) {
            return;
        }
        zze();
    }

    public final synchronized void zzc(zzegu zzeguVar, zzfbt zzfbtVar) {
        this.zzl = false;
        this.zzd.remove(zzfbtVar);
        if (zzd()) {
            zzeguVar.zzq();
            return;
        }
        Integer num = (Integer) this.zza.get(zzfbtVar);
        Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
        if (numValueOf.intValue() > this.zzg) {
            this.zzj.zzm(zzfbtVar);
            return;
        }
        if (this.zzf != null) {
            this.zzj.zzm(this.zzk);
        }
        this.zzg = numValueOf.intValue();
        this.zzf = zzeguVar;
        this.zzk = zzfbtVar;
        if (zzh()) {
            return;
        }
        zze();
    }

    public final synchronized boolean zzd() {
        return this.zzc.isDone();
    }

    public zzege(zzfcf zzfcfVar, zzegt zzegtVar, zzgdv zzgdvVar) {
        this.zzi = zzfcfVar.zzb.zzb.zzr;
        this.zzj = zzegtVar;
        this.zzc = zzgdvVar;
        this.zzh = zzeha.zzc(zzfcfVar);
        List list = zzfcfVar.zzb.zza;
        for (int i = 0; i < list.size(); i++) {
            this.zza.put((zzfbt) list.get(i), Integer.valueOf(i));
        }
        this.zzb.addAll(list);
    }
}
