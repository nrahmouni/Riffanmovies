package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzahm implements zzau {
    public final List zza;

    public final /* synthetic */ void zza(zzar zzarVar) {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzahm.class != obj.getClass()) {
            return false;
        }
        return this.zza.equals(((zzahm) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.zza.toString());
    }

    public zzahm(List list) {
        this.zza = list;
        boolean z = false;
        if (!list.isEmpty()) {
            long j = ((zzahl) list.get(0)).zzb;
            for (int i = 1; i < list.size(); i++) {
                if (((zzahl) list.get(i)).zza < j) {
                    z = true;
                    break;
                }
                j = ((zzahl) list.get(i)).zzb;
            }
        }
        zzdd.zzd(!z);
    }
}
