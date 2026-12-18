package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbqu implements NativeMediationAdRequest {
    private final Date zza;
    private final int zzb;
    private final Set zzc;
    private final boolean zzd;
    private final Location zze;
    private final int zzf;
    private final zzbgc zzg;
    private final boolean zzi;
    private final List zzh = new ArrayList();
    private final Map zzj = new HashMap();

    @Deprecated
    public final Date getBirthday() {
        return this.zza;
    }

    @Deprecated
    public final int getGender() {
        return this.zzb;
    }

    public final Set<String> getKeywords() {
        return this.zzc;
    }

    public final Location getLocation() {
        return this.zze;
    }

    @Deprecated
    public final boolean isDesignedForFamilies() {
        return this.zzi;
    }

    public final boolean isTesting() {
        return this.zzd;
    }

    public final int taggedForChildDirectedTreatment() {
        return this.zzf;
    }

    public final Map zza() {
        return this.zzj;
    }

    public final NativeAdOptions getNativeAdOptions() {
        Parcelable.Creator<zzbgc> creator = zzbgc.CREATOR;
        NativeAdOptions.Builder builder = new NativeAdOptions.Builder();
        zzbgc zzbgcVar = this.zzg;
        if (zzbgcVar == null) {
            return builder.build();
        }
        int i = zzbgcVar.zza;
        if (i == 2) {
            builder.setAdChoicesPlacement(zzbgcVar.zze);
        } else {
            if (i != 3) {
                if (i == 4) {
                    builder.setRequestCustomMuteThisAd(zzbgcVar.zzg);
                    builder.setMediaAspectRatio(zzbgcVar.zzh);
                }
            }
            com.google.android.gms.ads.internal.client.zzgc zzgcVar = zzbgcVar.zzf;
            if (zzgcVar != null) {
                builder.setVideoOptions(new VideoOptions(zzgcVar));
            }
            builder.setAdChoicesPlacement(zzbgcVar.zze);
        }
        builder.setReturnUrlsForImageAssets(zzbgcVar.zzb);
        builder.setImageOrientation(zzbgcVar.zzc);
        builder.setRequestMultipleImages(zzbgcVar.zzd);
        return builder.build();
    }

    @NonNull
    public final com.google.android.gms.ads.nativead.NativeAdOptions getNativeAdRequestOptions() {
        return zzbgc.zza(this.zzg);
    }

    public final boolean isUnifiedNativeAdRequested() {
        return this.zzh.contains("6");
    }

    public final boolean zzb() {
        return this.zzh.contains("3");
    }

    public zzbqu(@Nullable Date date, int i, @Nullable Set set, @Nullable Location location, boolean z, int i2, zzbgc zzbgcVar, List list, boolean z2, int i3, String str) {
        this.zza = date;
        this.zzb = i;
        this.zzc = set;
        this.zze = location;
        this.zzd = z;
        this.zzf = i2;
        this.zzg = zzbgcVar;
        this.zzi = z2;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2.startsWith("custom:")) {
                    String[] strArrSplit = str2.split(":", 3);
                    if (strArrSplit.length == 3) {
                        if ("true".equals(strArrSplit[2])) {
                            this.zzj.put(strArrSplit[1], Boolean.TRUE);
                        } else if ("false".equals(strArrSplit[2])) {
                            this.zzj.put(strArrSplit[1], Boolean.FALSE);
                        }
                    }
                } else {
                    this.zzh.add(str2);
                }
            }
        }
    }

    public final float getAdVolume() {
        return com.google.android.gms.ads.internal.client.zzey.zzf().zza();
    }

    public final boolean isAdMuted() {
        return com.google.android.gms.ads.internal.client.zzey.zzf().zzy();
    }
}
