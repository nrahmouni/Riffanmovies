package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class zzts implements Comparator {
    public final /* synthetic */ zzua zza;

    public /* synthetic */ zzts(zzua zzuaVar) {
        this.zza = zzuaVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = zzuc.zza;
        zzua zzuaVar = this.zza;
        return zzuaVar.zza(obj2) - zzuaVar.zza(obj);
    }
}
