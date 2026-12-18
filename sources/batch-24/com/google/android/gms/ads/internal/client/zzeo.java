package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.internal.ads.zzbaq;
import com.google.android.gms.internal.ads.zzbau;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzeo extends com.google.android.gms.ads.preload.zzb {
    @Nullable
    public final AppOpenAd zza(String str) {
        zzbau zzbauVarZzg;
        try {
            zzbauVarZzg = ((com.google.android.gms.ads.preload.zzb) this).zza.zzg(str);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
            zzbauVarZzg = null;
        }
        if (zzbauVarZzg == null) {
            return null;
        }
        return new zzbaq(zzbauVarZzg);
    }

    public zzeo(Context context) {
        super(context, AdFormat.APP_OPEN_AD);
    }
}
