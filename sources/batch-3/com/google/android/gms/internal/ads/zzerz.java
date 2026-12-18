package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzerz implements zzett {
    private final zzfco zza;

    @Nullable
    private final PackageInfo zzb;
    private final com.google.android.gms.ads.internal.util.zzg zzc;

    public zzerz(zzfco zzfcoVar, @Nullable PackageInfo packageInfo, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = zzfcoVar;
        this.zzb = packageInfo;
        this.zzc = zzgVar;
    }

    private final void zzc(Bundle bundle) {
        int i;
        zzbgc zzbgcVar = this.zza.zzi;
        if (zzbgcVar == null || (i = zzbgcVar.zzi) == 0) {
            return;
        }
        bundle.putBoolean("sccg_tap", zzbgcVar.zzj);
        bundle.putInt("sccg_dir", i);
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        ArrayList arrayList = this.zza.zzg;
        zzcut zzcutVar = (zzcut) obj;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        zzc(zzcutVar.zzb);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0101 */
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        JSONArray jSONArrayOptJSONArray;
        String str;
        zzfco zzfcoVar = this.zza;
        ArrayList<String> arrayList = zzfcoVar.zzg;
        zzcut zzcutVar = (zzcut) obj;
        if (arrayList == null) {
            return;
        }
        if (arrayList.isEmpty()) {
            zzcutVar.zza.putInt("native_version", 0);
            return;
        }
        Bundle bundle = zzcutVar.zza;
        bundle.putInt("native_version", 3);
        bundle.putStringArrayList("native_templates", arrayList);
        bundle.putStringArrayList("native_custom_templates", zzfcoVar.zzh);
        zzbgc zzbgcVar = zzfcoVar.zzi;
        if (zzbgcVar != null) {
            String str2 = "landscape";
            if (zzbgcVar.zza > 3) {
                bundle.putBoolean("enable_native_media_orientation", true);
                int i = zzbgcVar.zzh;
                if (i == 1) {
                    str = "any";
                } else if (i == 2) {
                    str = "landscape";
                } else if (i != 3) {
                    str = i != 4 ? "unknown" : "square";
                } else {
                    str = "portrait";
                }
                if (!"unknown".equals(str)) {
                    bundle.putString("native_media_orientation", str);
                }
            }
            int i2 = zzbgcVar.zzc;
            if (i2 == 0) {
                str2 = "any";
            } else if (i2 == 1) {
                str2 = "portrait";
            } else if (i2 != 2) {
                str2 = "unknown";
            }
            if (!"unknown".equals(str2)) {
                bundle.putString("native_image_orientation", str2);
            }
            bundle.putBoolean("native_multiple_images", zzbgcVar.zzd);
            bundle.putBoolean("use_custom_mute", zzbgcVar.zzg);
            zzc(bundle);
        }
        PackageInfo packageInfo = this.zzb;
        int i3 = packageInfo != null ? packageInfo.versionCode : 0;
        com.google.android.gms.ads.internal.util.zzg zzgVar = this.zzc;
        if (i3 > zzgVar.zza()) {
            zzgVar.zzq();
            zzgVar.zzt(i3);
        }
        JSONObject jSONObjectZzn = zzgVar.zzn();
        String string = null;
        if (jSONObjectZzn != null && (jSONArrayOptJSONArray = jSONObjectZzn.optJSONArray(zzfcoVar.zzf)) != null) {
            string = jSONArrayOptJSONArray.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            bundle.putString("native_advanced_settings", string);
        }
        int i4 = zzfcoVar.zzk;
        if (i4 > 1) {
            bundle.putInt("max_num_ads", i4);
        }
        zzbmn zzbmnVar = zzfcoVar.zzb;
        if (zzbmnVar != null) {
            String str3 = zzbmnVar.zzc;
            if (TextUtils.isEmpty(str3)) {
                String str4 = "p";
                if (zzbmnVar.zza >= 2) {
                    int i5 = zzbmnVar.zzd;
                    if (i5 == 2 || i5 != 3) {
                        str4 = "l";
                    }
                } else {
                    int i6 = zzbmnVar.zzb;
                    if (i6 == 1) {
                        str4 = "l";
                    } else if (i6 != 2) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Instream ad video aspect ratio " + i6 + " is wrong.");
                        str4 = "l";
                    }
                }
                bundle.putString("ia_var", str4);
            } else {
                bundle.putString("ad_tag", str3);
            }
            bundle.putBoolean("instr", true);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmd)).booleanValue() || zzbgcVar == null) {
            return;
        }
        com.google.android.gms.ads.internal.client.zzgc zzgcVar = zzbgcVar.zzf;
        if (zzgcVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("startMuted", zzgcVar.zza);
            bundle2.putBoolean("clickToExpandRequested", zzgcVar.zzc);
            bundle2.putBoolean("customControlsRequested", zzgcVar.zzb);
            bundle.putBundle("video", bundle2);
        }
        bundle.putBoolean("disable_image_loading", zzbgcVar.zzb);
        bundle.putInt("preferred_ad_choices_position", zzbgcVar.zze);
    }
}
