package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgog {
    private final Map zza;
    private final Map zzb;

    private zzgog() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    public final zzgog zza(zzgoe zzgoeVar) throws GeneralSecurityException {
        if (zzgoeVar == null) {
            throw new NullPointerException("primitive constructor must be non-null");
        }
        zzgoh zzgohVar = new zzgoh(zzgoeVar.zzc(), zzgoeVar.zzd(), null);
        Map map = this.zza;
        if (map.containsKey(zzgohVar)) {
            zzgoe zzgoeVar2 = (zzgoe) map.get(zzgohVar);
            if (!zzgoeVar2.equals(zzgoeVar) || !zzgoeVar.equals(zzgoeVar2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(zzgohVar.toString()));
            }
        } else {
            map.put(zzgohVar, zzgoeVar);
        }
        return this;
    }

    public final zzgog zzb(zzgok zzgokVar) throws GeneralSecurityException {
        Map map = this.zzb;
        Class clsZzb = zzgokVar.zzb();
        if (map.containsKey(clsZzb)) {
            zzgok zzgokVar2 = (zzgok) map.get(clsZzb);
            if (!zzgokVar2.equals(zzgokVar) || !zzgokVar.equals(zzgokVar2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(clsZzb.toString()));
            }
        } else {
            map.put(clsZzb, zzgokVar);
        }
        return this;
    }

    public final zzgoj zzc() {
        return new zzgoj(this, null);
    }

    public /* synthetic */ zzgog(zzgoi zzgoiVar) {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    public /* synthetic */ zzgog(zzgoj zzgojVar, zzgoi zzgoiVar) {
        this.zza = new HashMap(zzgojVar.zza);
        this.zzb = new HashMap(zzgojVar.zzb);
    }
}
