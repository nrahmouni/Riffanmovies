package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.ClientLibraryUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcad {
    public static final zzgdm zza;
    public static final zzgdm zzb;
    public static final zzgdm zzc;
    public static final ScheduledExecutorService zzd;
    public static final zzgdn zze;
    public static final zzgdm zzf;
    public static final zzgdm zzg;

    /* JADX WARN: Code duplicated, block: B:14:0x0091 */
    static {
        Executor threadPoolExecutor;
        ExecutorService executorServiceZzc;
        ExecutorService executorServiceZzb;
        if (ClientLibraryUtils.isPackageSide()) {
            zzfrm.zza();
            threadPoolExecutor = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new zzbzz("Default")));
        } else {
            zzbct zzbctVar = zzbdc.zzlz;
            if (com.google.android.gms.ads.internal.client.zzbd.zzc().zzc(zzbctVar) != null && ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzc(zzbctVar)).booleanValue()) {
                zzbct zzbctVar2 = zzbdc.zzlA;
                if (com.google.android.gms.ads.internal.client.zzbd.zzc().zzc(zzbctVar2) != null) {
                    zzbct zzbctVar3 = zzbdc.zzlB;
                    if (com.google.android.gms.ads.internal.client.zzbd.zzc().zzc(zzbctVar3) != null) {
                        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzc(zzbctVar2)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzc(zzbctVar2)).intValue(), 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzbzz("Default"));
                        threadPoolExecutor2.allowCoreThreadTimeOut(((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzc(zzbctVar3)).booleanValue());
                        threadPoolExecutor = threadPoolExecutor2;
                    } else {
                        threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzbzz("Default"));
                    }
                } else {
                    threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzbzz("Default"));
                }
            } else {
                threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzbzz("Default"));
            }
        }
        zza = new zzcab(threadPoolExecutor, null);
        if (ClientLibraryUtils.isPackageSide()) {
            executorServiceZzc = zzfrm.zza().zzc(5, new zzbzz("Loader"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(5, 5, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzbzz("Loader"));
            threadPoolExecutor3.allowCoreThreadTimeOut(true);
            executorServiceZzc = threadPoolExecutor3;
        }
        zzb = new zzcab(executorServiceZzc, null);
        if (ClientLibraryUtils.isPackageSide()) {
            executorServiceZzb = zzfrm.zza().zzb(new zzbzz("Activeview"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor4 = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzbzz("Activeview"));
            threadPoolExecutor4.allowCoreThreadTimeOut(true);
            executorServiceZzb = threadPoolExecutor4;
        }
        zzc = new zzcab(executorServiceZzb, null);
        zzbzy zzbzyVar = new zzbzy(3, new zzbzz("Schedule"));
        zzd = zzbzyVar;
        zze = zzgdt.zzb(zzbzyVar);
        zzf = new zzcab(new zzcaa(), null);
        zzg = new zzcab(zzgdt.zzc(), null);
    }
}
