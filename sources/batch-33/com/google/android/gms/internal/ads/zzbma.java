package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbma implements zzapu {
    private volatile zzbln zza;
    private final Context zzb;

    public zzbma(Context context) {
        this.zzb = context;
    }

    public static /* bridge */ /* synthetic */ void zzc(zzbma zzbmaVar) {
        if (zzbmaVar.zza == null) {
            return;
        }
        zzbmaVar.zza.disconnect();
        Binder.flushPendingCommands();
    }

    @Nullable
    public final zzapx zza(zzaqb zzaqbVar) throws zzaqk {
        Parcelable.Creator<zzblo> creator = zzblo.CREATOR;
        Map mapZzl = zzaqbVar.zzl();
        int size = mapZzl.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i = 0;
        for (Map.Entry entry : mapZzl.entrySet()) {
            strArr[i] = (String) entry.getKey();
            strArr2[i] = (String) entry.getValue();
            i++;
        }
        zzblo zzbloVar = new zzblo(zzaqbVar.zzk(), strArr, strArr2);
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
        try {
            zzcai zzcaiVar = new zzcai();
            this.zza = new zzbln(this.zzb, com.google.android.gms.ads.internal.zzv.zzv().zzb(), new zzbly(this, zzcaiVar), new zzblz(this, zzcaiVar));
            this.zza.checkAvailabilityAndConnect();
            zzblw zzblwVar = new zzblw(this, zzbloVar);
            zzgdm zzgdmVar = zzcad.zza;
            o5.i iVarZzo = zzgdb.zzo(zzgdb.zzn(zzcaiVar, zzblwVar, zzgdmVar), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeG)).intValue(), TimeUnit.MILLISECONDS, zzcad.zzd);
            iVarZzo.addListener(new zzblx(this), zzgdmVar);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) iVarZzo.get();
            com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime) + "ms");
            zzblq zzblqVar = (zzblq) new zzbvm(parcelFileDescriptor).zza(zzblq.CREATOR);
            if (zzblqVar == null) {
                return null;
            }
            if (zzblqVar.zza) {
                throw new zzaqk(zzblqVar.zzb);
            }
            String[] strArr3 = zzblqVar.zze;
            String[] strArr4 = zzblqVar.zzf;
            if (strArr3.length != strArr4.length) {
                return null;
            }
            HashMap map = new HashMap();
            for (int i2 = 0; i2 < strArr3.length; i2++) {
                map.put(strArr3[i2], strArr4[i2]);
            }
            return new zzapx(zzblqVar.zzc, zzblqVar.zzd, map, zzblqVar.zzg, zzblqVar.zzh);
        } catch (InterruptedException | ExecutionException unused) {
            com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime) + "ms");
            return null;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime) + "ms");
            throw th;
        }
    }
}
