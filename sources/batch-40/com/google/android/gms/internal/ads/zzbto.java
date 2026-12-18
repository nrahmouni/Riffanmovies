package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface zzbto extends IInterface {
    boolean zzH() throws RemoteException;

    void zzh(int i, int i2, Intent intent) throws RemoteException;

    void zzi() throws RemoteException;

    void zzk(IObjectWrapper iObjectWrapper) throws RemoteException;

    void zzl(@Nullable Bundle bundle) throws RemoteException;

    void zzm() throws RemoteException;

    void zzo() throws RemoteException;

    void zzp(int i, String[] strArr, int[] iArr) throws RemoteException;

    void zzq() throws RemoteException;

    void zzr() throws RemoteException;

    void zzs(Bundle bundle) throws RemoteException;

    void zzt() throws RemoteException;

    void zzu() throws RemoteException;

    void zzv() throws RemoteException;

    void zzx() throws RemoteException;
}
