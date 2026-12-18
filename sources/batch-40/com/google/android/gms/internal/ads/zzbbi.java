package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbbi {
    private ScheduledFuture zza = null;
    private final Runnable zzb = new zzbbe(this);
    private final Object zzc = new Object();

    @Nullable
    private zzbbl zzd;

    @Nullable
    private Context zze;

    @Nullable
    private zzbbo zzf;

    @VisibleForTesting
    public final synchronized zzbbl zzd(BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener baseOnConnectionFailedListener) {
        return new zzbbl(this.zze, com.google.android.gms.ads.internal.zzv.zzv().zzb(), baseConnectionCallbacks, baseOnConnectionFailedListener);
    }

    public static /* bridge */ /* synthetic */ void zzh(zzbbi zzbbiVar) {
        synchronized (zzbbiVar.zzc) {
            zzbbl zzbblVar = zzbbiVar.zzd;
            if (zzbblVar == null) {
                return;
            }
            if (zzbblVar.isConnected() || zzbbiVar.zzd.isConnecting()) {
                zzbbiVar.zzd.disconnect();
            }
            zzbbiVar.zzd = null;
            zzbbiVar.zzf = null;
            Binder.flushPendingCommands();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl() {
        synchronized (this.zzc) {
            if (this.zze != null && this.zzd == null) {
                zzbbl zzbblVarZzd = zzd(new zzbbg(this), new zzbbh(this));
                this.zzd = zzbblVarZzd;
                zzbblVarZzd.checkAvailabilityAndConnect();
            }
        }
    }

    public final long zza(zzbbm zzbbmVar) {
        synchronized (this.zzc) {
            if (this.zzf == null) {
                return -2L;
            }
            if (this.zzd.zzp()) {
                try {
                    return this.zzf.zze(zzbbmVar);
                } catch (RemoteException e) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to call into cache service.", e);
                }
            }
            return -2L;
        }
    }

    public final zzbbj zzb(zzbbm zzbbmVar) {
        synchronized (this.zzc) {
            if (this.zzf == null) {
                return new zzbbj();
            }
            try {
                if (this.zzd.zzp()) {
                    return this.zzf.zzg(zzbbmVar);
                }
                return this.zzf.zzf(zzbbmVar);
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to call into cache service.", e);
                return new zzbbj();
            }
        }
    }

    public final void zzi(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.zzc) {
            if (this.zze != null) {
                return;
            }
            this.zze = context.getApplicationContext();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeu)).booleanValue()) {
                zzl();
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzet)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzv.zzb().zzc(new zzbbf(this));
                }
            }
        }
    }

    public final void zzj() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzev)).booleanValue()) {
            synchronized (this.zzc) {
                zzl();
                ScheduledFuture scheduledFuture = this.zza;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.zza = zzcad.zzd.schedule(this.zzb, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzew)).longValue(), TimeUnit.MILLISECONDS);
            }
        }
    }
}
