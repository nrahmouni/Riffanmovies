package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfdk {

    @GuardedBy("LiteSdkInfoRetriever.class")
    private static zzfdk zza;
    private final Context zzb;
    private final com.google.android.gms.ads.internal.client.zzcy zzc;
    private final AtomicReference zzd = new AtomicReference();

    public static zzfdk zzd(Context context) {
        synchronized (zzfdk.class) {
            zzfdk zzfdkVar = zza;
            if (zzfdkVar != null) {
                return zzfdkVar;
            }
            Context applicationContext = context.getApplicationContext();
            long jLongValue = ((Long) zzbfd.zzb.zze()).longValue();
            com.google.android.gms.ads.internal.client.zzcy zzcyVarZza = null;
            if (jLongValue > 0 && jLongValue <= 252130000) {
                zzcyVarZza = zza(applicationContext);
            }
            zzfdk zzfdkVar2 = new zzfdk(applicationContext, zzcyVarZza);
            zza = zzfdkVar2;
            return zzfdkVar2;
        }
    }

    private final com.google.android.gms.ads.internal.client.zzfd zzg() {
        com.google.android.gms.ads.internal.client.zzcy zzcyVar = this.zzc;
        if (zzcyVar != null) {
            try {
                return zzcyVar.getLiteSdkVersion();
            } catch (RemoteException unused) {
            }
        }
        return null;
    }

    public final zzbpo zzb() {
        return (zzbpo) this.zzd.get();
    }

    public final void zzf(zzbpo zzbpoVar) {
        zzbpo adapterCreator;
        if (!((Boolean) zzbfd.zza.zze()).booleanValue()) {
            zzfdj.zza(this.zzd, null, zzbpoVar);
            return;
        }
        com.google.android.gms.ads.internal.client.zzcy zzcyVar = this.zzc;
        if (zzcyVar == null) {
            adapterCreator = null;
        } else {
            try {
                adapterCreator = zzcyVar.getAdapterCreator();
            } catch (RemoteException unused) {
                adapterCreator = null;
            }
        }
        AtomicReference atomicReference = this.zzd;
        if (adapterCreator != null) {
            zzbpoVar = adapterCreator;
        }
        zzfdj.zza(atomicReference, null, zzbpoVar);
    }

    @VisibleForTesting
    public zzfdk(Context context, com.google.android.gms.ads.internal.client.zzcy zzcyVar) {
        this.zzb = context;
        this.zzc = zzcyVar;
    }

    @VisibleForTesting
    public static com.google.android.gms.ads.internal.client.zzcy zza(Context context) {
        try {
            return com.google.android.gms.ads.internal.client.zzcx.asInterface((IBinder) context.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(Context.class).newInstance(context));
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Failed to retrieve lite SDK info.", e);
            return null;
        }
    }

    public final VersionInfoParcel zzc(int i, boolean z, int i2) {
        com.google.android.gms.ads.internal.client.zzfd zzfdVarZzg;
        com.google.android.gms.ads.internal.zzv.zzr();
        boolean zZzF = com.google.android.gms.ads.internal.util.zzs.zzF(this.zzb);
        VersionInfoParcel versionInfoParcel = new VersionInfoParcel(252130000, i2, true, zZzF);
        if (((Boolean) zzbfd.zzc.zze()).booleanValue() && (zzfdVarZzg = zzg()) != null) {
            return new VersionInfoParcel(252130000, zzfdVarZzg.zza(), true, zZzF);
        }
        return versionInfoParcel;
    }

    public final String zze() {
        com.google.android.gms.ads.internal.client.zzfd zzfdVarZzg = zzg();
        if (zzfdVarZzg != null) {
            return zzfdVarZzg.zzb();
        }
        return null;
    }
}
