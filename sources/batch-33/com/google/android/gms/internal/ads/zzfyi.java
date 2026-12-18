package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzfyi implements Map, Serializable {
    private transient zzfyk zza;
    private transient zzfyk zzb;
    private transient zzfya zzc;

    public static zzfyi zzd() {
        return zzfzw.zza;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract zzfya zza();

    public abstract zzfyk zzf();

    public abstract zzfyk zzg();

    public static zzfyi zze(Object obj, Object obj2) {
        zzfxc.zzb("dialog_not_shown_reason", obj2);
        return zzfzw.zzj(1, new Object[]{"dialog_not_shown_reason", obj2}, null);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzb, reason: from bridge method before code generation */
    public final zzfya values() {
        zzfya zzfyaVar = this.zzc;
        if (zzfyaVar != null) {
            return zzfyaVar;
        }
        zzfya zzfyaVarZza = zza();
        this.zzc = zzfyaVarZza;
        return zzfyaVarZza;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzh, reason: from bridge method before code generation */
    public final zzfyk entrySet() {
        zzfyk zzfykVar = this.zza;
        if (zzfykVar != null) {
            return zzfykVar;
        }
        zzfyk zzfykVarZzf = zzf();
        this.zza = zzfykVarZzf;
        return zzfykVarZzf;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzi, reason: from bridge method before code generation */
    public final zzfyk keySet() {
        zzfyk zzfykVar = this.zzb;
        if (zzfykVar != null) {
            return zzfykVar;
        }
        zzfyk zzfykVarZzg = zzg();
        this.zzb = zzfykVarZzg;
        return zzfykVarZzg;
    }

    public static zzfyi zzc(Map map) {
        int size;
        Set setEntrySet = map.entrySet();
        if (setEntrySet instanceof Collection) {
            size = setEntrySet.size();
        } else {
            size = 4;
        }
        zzfyh zzfyhVar = new zzfyh(size);
        zzfyhVar.zzb(setEntrySet);
        return zzfyhVar.zzc();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return zzfzc.zzb(this, obj);
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 != null) {
            return obj3;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzgah.zza(entrySet());
    }

    public final String toString() {
        int size = size();
        zzfxc.zza(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
