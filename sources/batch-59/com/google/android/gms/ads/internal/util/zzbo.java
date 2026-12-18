package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.internal.ads.zzapj;
import com.google.android.gms.internal.ads.zzaqe;
import com.google.android.gms.internal.ads.zzari;
import com.google.android.gms.internal.ads.zzbdc;
import com.google.android.gms.internal.ads.zzcai;
import java.util.Map;
import o5.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbo {
    private static zzaqe zza;
    private static final Object zzb = new Object();

    public final i zza(String str) {
        zzcai zzcaiVar = new zzcai();
        zza.zza(new zzbm(str, null, zzcaiVar));
        return zzcaiVar;
    }

    public final i zzb(int i, String str, @Nullable Map map, @Nullable byte[] bArr) {
        zzbk zzbkVar = new zzbk(null);
        zzbi zzbiVar = new zzbi(this, str, zzbkVar);
        com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
        zzbj zzbjVar = new zzbj(this, i, str, zzbkVar, zzbiVar, bArr, map, zzlVar);
        if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
            try {
                zzlVar.zzd(str, "GET", zzbjVar.zzl(), zzbjVar.zzx());
            } catch (zzapj e) {
                String message = e.getMessage();
                int i2 = zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj(message);
            }
        }
        zza.zza(zzbjVar);
        return zzbkVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034 */
    public zzbo(Context context) {
        zzaqe zzaqeVarZza;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (zzb) {
            if (zza == null) {
                zzbdc.zza(context);
                if (!ClientLibraryUtils.isPackageSide()) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeE)).booleanValue()) {
                        zzaqeVarZza = zzaz.zzb(context);
                    } else {
                        zzaqeVarZza = zzari.zza(context, null);
                    }
                } else {
                    zzaqeVarZza = zzari.zza(context, null);
                }
                zza = zzaqeVarZza;
            }
        }
    }
}
