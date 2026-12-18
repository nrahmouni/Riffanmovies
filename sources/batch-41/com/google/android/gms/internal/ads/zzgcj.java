package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgcj extends zzgcl {
    public zzgcj(zzfya zzfyaVar, boolean z) {
        super(zzfyaVar, z);
        zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzgcl
    public final /* bridge */ /* synthetic */ Object zzD(List list) {
        Object obj;
        ArrayList arrayListZzb = zzfyv.zzb(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgck zzgckVar = (zzgck) it.next();
            if (zzgckVar != null) {
                obj = zzgckVar.zza;
            } else {
                obj = null;
            }
            arrayListZzb.add(obj);
        }
        return Collections.unmodifiableList(arrayListZzb);
    }
}
