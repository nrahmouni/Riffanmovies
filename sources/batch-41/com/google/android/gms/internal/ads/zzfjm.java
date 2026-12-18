package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfjm {
    private final zzegt zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final Context zze;
    private final zzfcg zzf;
    private final zzfch zzg;
    private final Clock zzh;
    private final zzavs zzi;

    public zzfjm(zzegt zzegtVar, VersionInfoParcel versionInfoParcel, String str, String str2, Context context, @Nullable zzfcg zzfcgVar, @Nullable zzfch zzfchVar, Clock clock, zzavs zzavsVar) {
        this.zza = zzegtVar;
        this.zzb = versionInfoParcel.afmaVersion;
        this.zzc = str;
        this.zzd = str2;
        this.zze = context;
        this.zzf = zzfcgVar;
        this.zzg = zzfchVar;
        this.zzh = clock;
        this.zzi = zzavsVar;
    }

    public final List zzd(zzfcf zzfcfVar, @Nullable zzfbt zzfbtVar, List list) {
        return zze(zzfcfVar, zzfbtVar, false, "", "", list);
    }

    public final List zze(zzfcf zzfcfVar, @Nullable zzfbt zzfbtVar, boolean z, @Nullable String str, @Nullable String str2, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            boolean z2 = true;
            String strZzc = zzc(zzc(zzc((String) it.next(), "@gw_adlocid@", zzfcfVar.zza.zza.zzf), "@gw_adnetrefresh@", true != z ? "0" : "1"), "@gw_sdkver@", this.zzb);
            if (zzfbtVar != null) {
                String strZzc2 = zzc(zzc(zzc(strZzc, "@gw_qdata@", zzfbtVar.zzy), "@gw_adnetid@", zzfbtVar.zzx), "@gw_allocid@", zzfbtVar.zzw);
                Context context = this.zze;
                strZzc = zzbyo.zzc(strZzc2, context, zzfbtVar.zzW, zzfbtVar.zzaw);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznz)).booleanValue() && zzfbtVar.zze == 4) {
                    com.google.android.gms.ads.internal.zzv.zzr();
                    strZzc = zzc(strZzc, "@gw_aps@", true == com.google.android.gms.ads.internal.util.zzs.zzH(context) ? "1" : "0");
                }
            }
            zzegt zzegtVar = this.zza;
            String strZzc3 = zzc(zzc(zzc(zzc(strZzc, "@gw_adnetstatus@", zzegtVar.zzg()), "@gw_ttr@", Long.toString(zzegtVar.zza(), 10)), "@gw_seqnum@", this.zzc), "@gw_sessid@", this.zzd);
            boolean z3 = false;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdM)).booleanValue() && !TextUtils.isEmpty(str)) {
                z3 = true;
            }
            boolean z4 = !TextUtils.isEmpty(str2);
            if (z3) {
                z2 = z4;
            } else {
                if (z4) {
                }
                arrayList.add(strZzc3);
            }
            if (this.zzi.zzf(Uri.parse(strZzc3))) {
                Uri.Builder builderBuildUpon = Uri.parse(strZzc3).buildUpon();
                if (z3) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                }
                if (z2) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                }
                strZzc3 = builderBuildUpon.build().toString();
            }
            arrayList.add(strZzc3);
        }
        return arrayList;
    }

    public final List zzf(zzfbt zzfbtVar, List list, zzbwa zzbwaVar) {
        zzfcg zzfcgVar;
        zzfvc zzfvcVarZzd;
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = this.zzh.currentTimeMillis();
        try {
            String strZzc = zzbwaVar.zzc();
            String string = Integer.toString(zzbwaVar.zzb());
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdN)).booleanValue()) {
                zzfch zzfchVar = this.zzg;
                if (zzfchVar == null) {
                    zzfvcVarZzd = zzfvc.zzc();
                } else {
                    zzfcgVar = zzfchVar.zza;
                    zzfvcVarZzd = zzfvc.zzd(zzfcgVar);
                }
            } else {
                zzfcgVar = this.zzf;
                zzfvcVarZzd = zzfvc.zzd(zzfcgVar);
            }
            String str = (String) zzfvcVarZzd.zza(new zzfut() { // from class: com.google.android.gms.internal.ads.zzfjk
                public final Object apply(Object obj) {
                    return zzfjm.zzg(((zzfcg) obj).zza);
                }
            }).zzb("");
            String str2 = (String) zzfvcVarZzd.zza(new zzfut() { // from class: com.google.android.gms.internal.ads.zzfjl
                public final Object apply(Object obj) {
                    return zzfjm.zzg(((zzfcg) obj).zzb);
                }
            }).zzb("");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzbyo.zzc(zzc(zzc(zzc(zzc(zzc(zzc((String) it.next(), "@gw_rwd_userid@", Uri.encode(str)), "@gw_rwd_custom_data@", Uri.encode(str2)), "@gw_tmstmp@", Long.toString(jCurrentTimeMillis)), "@gw_rwd_itm@", Uri.encode(strZzc)), "@gw_rwd_amt@", string), "@gw_sdkver@", this.zzb), this.zze, zzfbtVar.zzW, zzfbtVar.zzaw));
            }
            return arrayList;
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to determine award type and amount.", e);
            return arrayList;
        }
    }

    public static String zzc(String str, String str2, @Nullable String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String zzg(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
            return "fakeForAdDebugLog";
        }
        return str;
    }
}
