package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbqs extends zzbpt {
    private final Adapter zza;
    private final zzbwl zzb;

    public final void zzh(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
    }

    public final void zzi(int i, String str) throws RemoteException {
    }

    public final void zzj(int i) throws RemoteException {
    }

    public final void zzk(com.google.android.gms.ads.internal.client.zze zzeVar) {
    }

    public final void zzl(String str) {
    }

    public final void zzm() throws RemoteException {
    }

    public final void zzn() throws RemoteException {
    }

    public final void zzq(String str, String str2) throws RemoteException {
    }

    public final void zzr(zzbhh zzbhhVar, String str) throws RemoteException {
    }

    public final void zzs(@Nullable zzbwm zzbwmVar) throws RemoteException {
    }

    public final void zzw() throws RemoteException {
    }

    public final void zzx() throws RemoteException {
    }

    public final void zzy() throws RemoteException {
    }

    public final void zze() throws RemoteException {
        zzbwl zzbwlVar = this.zzb;
        if (zzbwlVar != null) {
            zzbwlVar.zze(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzf() throws RemoteException {
        zzbwl zzbwlVar = this.zzb;
        if (zzbwlVar != null) {
            zzbwlVar.zzf(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzg(int i) throws RemoteException {
        zzbwl zzbwlVar = this.zzb;
        if (zzbwlVar != null) {
            zzbwlVar.zzg(ObjectWrapper.wrap(this.zza), i);
        }
    }

    public final void zzo() throws RemoteException {
        zzbwl zzbwlVar = this.zzb;
        if (zzbwlVar != null) {
            zzbwlVar.zzi(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzp() throws RemoteException {
        zzbwl zzbwlVar = this.zzb;
        if (zzbwlVar != null) {
            zzbwlVar.zzj(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzt(zzbwq zzbwqVar) throws RemoteException {
        zzbwl zzbwlVar = this.zzb;
        if (zzbwlVar != null) {
            zzbwlVar.zzm(ObjectWrapper.wrap(this.zza), new zzbwm(zzbwqVar.zzf(), zzbwqVar.zze()));
        }
    }

    public final void zzu() throws RemoteException {
        zzbwl zzbwlVar = this.zzb;
        if (zzbwlVar != null) {
            zzbwlVar.zzn(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzv() throws RemoteException {
        zzbwl zzbwlVar = this.zzb;
        if (zzbwlVar != null) {
            zzbwlVar.zzo(ObjectWrapper.wrap(this.zza));
        }
    }

    public final void zzz() throws RemoteException {
        zzbwl zzbwlVar = this.zzb;
        if (zzbwlVar != null) {
            zzbwlVar.zzp(ObjectWrapper.wrap(this.zza));
        }
    }

    public zzbqs(Adapter adapter, zzbwl zzbwlVar) {
        this.zza = adapter;
        this.zzb = zzbwlVar;
    }
}
