package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfjp implements zzgcx {
    public final /* synthetic */ zzfhb zza;
    public final /* synthetic */ zzfhm zzb;
    public final /* synthetic */ zzcyb zzc;
    public final /* synthetic */ zzfjq zzd;

    public zzfjp(zzfjq zzfjqVar, zzfhb zzfhbVar, zzfhm zzfhmVar, zzcyb zzcybVar) {
        this.zza = zzfhbVar;
        this.zzb = zzfhmVar;
        this.zzc = zzcybVar;
        this.zzd = zzfjqVar;
    }

    public final void zza(@NonNull Throwable th) {
        zzfhb zzfhbVar = this.zza;
        if (zzfhbVar == null) {
            return;
        }
        zzfhbVar.zzg(false);
        zzfhm zzfhmVar = this.zzb;
        if (zzfhmVar == null) {
            this.zzd.zzf.zzc(zzfhbVar.zzm());
        } else {
            zzfhmVar.zza(zzfhbVar);
            zzfhmVar.zzh();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095 */
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        byte b;
        int i;
        long j;
        int i2;
        zzfhb zzfhbVar = this.zza;
        com.google.android.gms.ads.internal.util.client.zzt zztVar = (com.google.android.gms.ads.internal.util.client.zzt) obj;
        if (zzfhbVar != null) {
            zzfhbVar.zzg(zztVar == com.google.android.gms.ads.internal.util.client.zzt.zza);
            zzfhm zzfhmVar = this.zzb;
            if (zzfhmVar == null) {
                this.zzd.zzf.zzc(zzfhbVar.zzm());
            } else {
                zzfhmVar.zza(zzfhbVar);
                zzfhmVar.zzh();
            }
        }
        zzcyb zzcybVar = this.zzc;
        if (zzcybVar != null) {
            String strZzb = this.zzd.zzd.zzb();
            if (TextUtils.isEmpty(strZzb)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strZzb);
                Parcelable.Creator creator = com.google.android.gms.ads.internal.client.zzt.CREATOR;
                String strOptString = jSONObject.optString("type");
                String strOptString2 = jSONObject.optString("precision");
                String strOptString3 = jSONObject.optString("currency");
                long jOptLong = jSONObject.optLong("value", 0L);
                int iHashCode = strOptString.hashCode();
                byte b2 = -1;
                if (iHashCode != 66934) {
                    if (iHashCode != 66944) {
                        if (iHashCode == 1349395245 && strOptString.equals("ONE_PIXEL")) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                    } else if (strOptString.equals("CPM")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                } else if (strOptString.equals("CPC")) {
                    b = 1;
                } else {
                    b = -1;
                }
                if (b == 0) {
                    i = 1;
                    j = jOptLong;
                } else if (b != 1) {
                    if (b != 2) {
                        i = 0;
                    } else {
                        jOptLong /= 1000;
                        i = 3;
                    }
                    j = jOptLong;
                } else {
                    j = jOptLong;
                    i = 2;
                }
                int iHashCode2 = strOptString2.hashCode();
                if (iHashCode2 != -2131980260) {
                    if (iHashCode2 != 399232571) {
                        if (iHashCode2 == 1271254246 && strOptString2.equals("PUBLISHER_PROVIDED")) {
                            b2 = 1;
                        }
                    } else if (strOptString2.equals("PRECISE")) {
                        b2 = 2;
                    }
                } else if (strOptString2.equals("ESTIMATED")) {
                    b2 = 0;
                }
                if (b2 == 0) {
                    i2 = 1;
                } else if (b2 != 1) {
                    i2 = b2 != 2 ? 0 : 3;
                } else {
                    i2 = 2;
                }
                zzcybVar.zza(new com.google.android.gms.ads.internal.client.zzt(i, i2, strOptString3, j));
            } catch (JSONException e) {
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "UrlPinger.pingUrl");
            }
        }
    }
}
