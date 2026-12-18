package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzfyh {
    public Object[] zza;
    public int zzb;
    public zzfyg zzc;

    public zzfyh() {
        this(4);
    }

    public zzfyh(int i) {
        this.zza = new Object[i + i];
        this.zzb = 0;
    }

    private final void zzd(int i) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.zza = Arrays.copyOf(objArr, zzfxz.zze(length, i2));
        }
    }

    public final zzfyh zza(Object obj, Object obj2) {
        zzd(this.zzb + 1);
        zzfxc.zzb(obj, obj2);
        Object[] objArr = this.zza;
        int i = this.zzb;
        int i2 = i + i;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        this.zzb = i + 1;
        return this;
    }

    public final zzfyh zzb(Iterable iterable) {
        if (iterable instanceof Collection) {
            zzd(this.zzb + ((Collection) iterable).size());
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zza(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final zzfyi zzc() {
        zzfyg zzfygVar = this.zzc;
        if (zzfygVar != null) {
            throw zzfygVar.zza();
        }
        zzfzw zzfzwVarZzj = zzfzw.zzj(this.zzb, this.zza, this);
        zzfyg zzfygVar2 = this.zzc;
        if (zzfygVar2 == null) {
            return zzfzwVarZzj;
        }
        throw zzfygVar2.zza();
    }
}
