package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.internal.ads.zzbwt;
import com.google.android.gms.internal.ads.zzbxc;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzfc extends com.google.android.gms.ads.preload.zzb {
    @Nullable
    public final RewardedAd zza(String str) {
        zzbwt zzbwtVarZzl;
        try {
            zzbwtVarZzl = ((com.google.android.gms.ads.preload.zzb) this).zza.zzl(str);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
            zzbwtVarZzl = null;
        }
        if (zzbwtVarZzl == null) {
            return null;
        }
        return new zzbxc(zzc(), zzbwtVarZzl);
    }

    public zzfc(Context context) {
        super(context, AdFormat.REWARDED);
    }
}
