package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.internal.ads.zzbmx;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzep extends com.google.android.gms.ads.preload.zzb {
    @Nullable
    public final InterstitialAd zza(String str) {
        zzbx zzbxVarZzi;
        try {
            zzbxVarZzi = ((com.google.android.gms.ads.preload.zzb) this).zza.zzi(str);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
            zzbxVarZzi = null;
        }
        if (zzbxVarZzi == null) {
            return null;
        }
        return new zzbmx(zzc(), zzbxVarZzi);
    }

    public zzep(Context context) {
        super(context, AdFormat.INTERSTITIAL);
    }
}
