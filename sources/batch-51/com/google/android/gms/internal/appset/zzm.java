package com.google.android.gms.internal.appset;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.gms:play-services-appset@@16.0.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class zzm implements RemoteCall {
    public final /* synthetic */ zzp zza;

    public /* synthetic */ zzm(zzp zzpVar) {
        this.zza = zzpVar;
    }

    public final void accept(Object obj, Object obj2) throws RemoteException {
        ((zzg) ((zzd) obj).getService()).zzc(new com.google.android.gms.appset.zza(null, null), new zzo(this.zza, (TaskCompletionSource) obj2));
    }
}
