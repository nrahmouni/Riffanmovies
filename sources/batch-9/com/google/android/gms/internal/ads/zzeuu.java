package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzeuu implements zzetu {
    private final Context zza;
    private final ScheduledExecutorService zzb;
    private final Executor zzc;
    private final int zzd;
    private final boolean zze;
    private final boolean zzf;
    private final zzbzh zzg;

    public zzeuu(zzbzh zzbzhVar, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i, boolean z, boolean z2) {
        this.zzg = zzbzhVar;
        this.zza = context;
        this.zzb = scheduledExecutorService;
        this.zzc = executor;
        this.zzd = i;
        this.zze = z;
        this.zzf = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final int zza() {
        return 40;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f */
    public static /* synthetic */ zzeuv zzc(zzeuu zzeuuVar, AdvertisingIdClient.Info info) {
        zzfrr zzfrrVar = new zzfrr();
        if (zzeuuVar.zze) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzds)).booleanValue()) {
                try {
                    Context context = zzeuuVar.zza;
                    zzfrv zzfrvVarZzj = zzfrv.zzj(context);
                    Objects.requireNonNull(info);
                    String id = info.getId();
                    Objects.requireNonNull(id);
                    zzfrrVar = zzfrvVarZzj.zzi(id, context.getPackageName(), ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdx)).longValue(), zzeuuVar.zzf);
                } catch (IOException | IllegalArgumentException e) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdIdInfoSignalSource.getPaidV1");
                    zzfrrVar = new zzfrr();
                }
            }
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdr)).booleanValue()) {
                try {
                    Context context2 = zzeuuVar.zza;
                    zzfrv zzfrvVarZzj2 = zzfrv.zzj(context2);
                    Objects.requireNonNull(info);
                    String id2 = info.getId();
                    Objects.requireNonNull(id2);
                    zzfrrVar = zzfrvVarZzj2.zzi(id2, context2.getPackageName(), ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdx)).longValue(), zzeuuVar.zzf);
                } catch (IOException | IllegalArgumentException e2) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "AdIdInfoSignalSource.getPaidV1");
                    zzfrrVar = new zzfrr();
                }
            }
        }
        return new zzeuv(info, null, zzfrrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final o5.i zzb() {
        zzgcs zzgcsVarZzw = zzgcs.zzw(this.zzg.zza(this.zza, this.zzd));
        zzfut zzfutVar = new zzfut() { // from class: com.google.android.gms.internal.ads.zzeus
            public final Object apply(Object obj) {
                return zzeuu.zzc(this.zza, (AdvertisingIdClient.Info) obj);
            }
        };
        Executor executor = this.zzc;
        return (zzgcs) zzgdb.zze((zzgcs) zzgdb.zzo((zzgcs) zzgdb.zzm(zzgcsVarZzw, zzfutVar, executor), ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbg)).longValue(), TimeUnit.MILLISECONDS, this.zzb), Throwable.class, new zzfut() { // from class: com.google.android.gms.internal.ads.zzeut
            public final Object apply(Object obj) {
                return zzeuu.zzd(this.zza, (Throwable) obj);
            }
        }, executor);
    }

    public static /* synthetic */ zzeuv zzd(zzeuu zzeuuVar, Throwable th) {
        String string;
        com.google.android.gms.ads.internal.client.zzbb.zzb();
        ContentResolver contentResolver = zzeuuVar.zza.getContentResolver();
        if (contentResolver == null) {
            string = null;
        } else {
            string = Settings.Secure.getString(contentResolver, "android_id");
        }
        return new zzeuv(null, string, new zzfrr());
    }
}
