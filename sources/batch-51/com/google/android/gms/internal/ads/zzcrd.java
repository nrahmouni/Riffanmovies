package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcrd implements zzegu {
    public final List zza;

    public zzcrd(List list) {
        this.zza = list;
    }

    public final void zzq() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            zzgdb.zzr((o5.i) it.next(), new zzcrc(this), zzgdt.zzc());
        }
    }

    public zzcrd(zzcqv zzcqvVar) {
        this.zza = Collections.singletonList(zzgdb.zzh(zzcqvVar));
    }
}
