package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.CookieManager;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdww implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzdww(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
    }

    public final /* synthetic */ Object zzb() {
        zzfgs zzfgsVar = (zzfgs) this.zza.zzb();
        final CookieManager cookieManagerZza = com.google.android.gms.ads.internal.zzv.zzs().zza((Context) this.zzb.zzb());
        return zzfgc.zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                CookieManager cookieManager = cookieManagerZza;
                if (cookieManager == null) {
                    return "";
                }
                return cookieManager.getCookie((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzba));
            }
        }, zzfgm.zzv, zzfgsVar).zzi(1L, TimeUnit.SECONDS).zzc(Exception.class, new zzfgd(new zzffw() { // from class: com.google.android.gms.internal.ads.zzdwr
            public final Object zza(Object obj) {
                return "";
            }
        })).zza();
    }
}
