package com.google.android.gms.internal.ads;

import android.graphics.Insets;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzemj implements zzett {
    public final com.google.android.gms.ads.internal.client.zzr zza;

    @Nullable
    public final String zzb;
    public final boolean zzc;
    public final String zzd;
    public final float zze;
    public final int zzf;
    public final int zzg;

    @Nullable
    public final String zzh;
    public final boolean zzi;

    @Nullable
    public final Insets zzj;

    private final void zzc(Bundle bundle) {
        Insets insets;
        com.google.android.gms.ads.internal.client.zzr zzrVar = this.zza;
        int i = zzrVar.zze;
        zzfdc.zzf(bundle, "smart_w", "full", i == -1);
        int i2 = zzrVar.zzb;
        zzfdc.zzf(bundle, "smart_h", "auto", i2 == -2);
        zzfdc.zzg(bundle, "ene", true, zzrVar.zzj);
        zzfdc.zzf(bundle, "rafmt", "102", zzrVar.zzm);
        zzfdc.zzf(bundle, "rafmt", "103", zzrVar.zzn);
        zzfdc.zzf(bundle, "rafmt", "105", zzrVar.zzo);
        zzfdc.zzg(bundle, "inline_adaptive_slot", true, this.zzi);
        zzfdc.zzg(bundle, "interscroller_slot", true, zzrVar.zzo);
        zzfdc.zzc(bundle, "format", this.zzb);
        zzfdc.zzf(bundle, "fluid", "height", this.zzc);
        String str = this.zzd;
        zzfdc.zzf(bundle, "sz", str, !TextUtils.isEmpty(str));
        bundle.putFloat("u_sd", this.zze);
        bundle.putInt("sw", this.zzf);
        bundle.putInt("sh", this.zzg);
        String str2 = this.zzh;
        zzfdc.zzf(bundle, "sc", str2, true ^ TextUtils.isEmpty(str2));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznw)).booleanValue() && Build.VERSION.SDK_INT >= 35 && (insets = this.zzj) != null) {
            bundle.putInt("sam_t", insets.top);
            bundle.putInt("sam_b", insets.bottom);
            bundle.putInt("sam_l", insets.left);
            bundle.putInt("sam_r", insets.right);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        com.google.android.gms.ads.internal.client.zzr[] zzrVarArr = zzrVar.zzg;
        if (zzrVarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", i2);
            bundle2.putInt("width", i);
            bundle2.putBoolean("is_fluid_height", zzrVar.zzi);
            arrayList.add(bundle2);
        } else {
            for (com.google.android.gms.ads.internal.client.zzr zzrVar2 : zzrVarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", zzrVar2.zzi);
                bundle3.putInt("height", zzrVar2.zzb);
                bundle3.putInt("width", zzrVar2.zze);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }

    public final /* synthetic */ void zza(Object obj) {
        zzc(((zzcut) obj).zzb);
    }

    public final /* synthetic */ void zzb(Object obj) {
        zzc(((zzcut) obj).zza);
    }

    public zzemj(com.google.android.gms.ads.internal.client.zzr zzrVar, @Nullable String str, boolean z, String str2, float f, int i, int i2, @Nullable String str3, boolean z2, @Nullable Insets insets) {
        Preconditions.checkNotNull(zzrVar, "the adSize must not be null");
        this.zza = zzrVar;
        this.zzb = str;
        this.zzc = z;
        this.zzd = str2;
        this.zze = f;
        this.zzf = i;
        this.zzg = i2;
        this.zzh = str3;
        this.zzi = z2;
        this.zzj = insets;
    }
}
