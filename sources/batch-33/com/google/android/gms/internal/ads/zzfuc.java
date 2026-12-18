package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzfuc implements ServiceConnection {
    public final /* synthetic */ zzfue zza;

    public /* synthetic */ zzfuc(zzfue zzfueVar, zzfud zzfudVar) {
        this.zza = zzfueVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        zzfue zzfueVar = this.zza;
        zzfueVar.zzc.zzc("LmdServiceConnectionManager.onServiceConnected(%s)", componentName);
        zzfueVar.zzo(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfua
            @Override // java.lang.Runnable
            public final void run() {
                zzfse zzfseVarZzb = zzfsd.zzb(iBinder);
                zzfuc zzfucVar = this.zza;
                zzfue zzfueVar2 = zzfucVar.zza;
                zzfueVar2.zzj = zzfseVarZzb;
                zzfueVar2.zzc.zzc("linkToDeath", new Object[0]);
                try {
                    IInterface iInterface = zzfueVar2.zzj;
                    iInterface.getClass();
                    iInterface.asBinder().linkToDeath(zzfueVar2.zzh, 0);
                } catch (RemoteException e) {
                    zzfucVar.zza.zzc.zzb(e, "linkToDeath failed", new Object[0]);
                }
                zzfue zzfueVar3 = zzfucVar.zza;
                zzfueVar3.zzf = false;
                synchronized (zzfueVar3.zze) {
                    Iterator it = zzfueVar3.zze.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zzfueVar3.zze.clear();
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzfue zzfueVar = this.zza;
        zzfueVar.zzc.zzc("LmdServiceConnectionManager.onServiceDisconnected(%s)", componentName);
        zzfueVar.zzo(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfub
            @Override // java.lang.Runnable
            public final void run() {
                zzfue zzfueVar2 = this.zza.zza;
                zzfueVar2.zzc.zzc("unlinkToDeath", new Object[0]);
                IInterface iInterface = zzfueVar2.zzj;
                iInterface.getClass();
                iInterface.asBinder().unlinkToDeath(zzfueVar2.zzh, 0);
                zzfueVar2.zzj = null;
                zzfueVar2.zzf = false;
            }
        });
    }
}
