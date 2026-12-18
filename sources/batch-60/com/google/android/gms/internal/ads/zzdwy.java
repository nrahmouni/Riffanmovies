package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.protobuf.k0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdwy implements zzhfy {
    private final zzhgh zza;

    public zzdwy(zzhgh zzhghVar) {
        this.zza = zzhghVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d */
    /* JADX WARN: Code duplicated, block: B:20:0x003c */
    /* JADX WARN: Code duplicated, block: B:9:0x0036 */
    public final /* bridge */ /* synthetic */ Object zzb() {
        String strValueOf;
        com.google.android.gms.ads.internal.client.zzc zzcVar;
        zzfco zzfcoVarZza = ((zzcvi) this.zza).zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhs)).booleanValue()) {
            String str = zzfcoVarZza.zzd.zzx;
            if (TextUtils.isEmpty(str)) {
                zzcVar = zzfcoVarZza.zzd.zzs;
                if (zzcVar != null) {
                    try {
                        strValueOf = new JSONObject(zzcVar.zza).getString("request_id");
                        if (TextUtils.isEmpty(strValueOf)) {
                            strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzbb.zze().nextInt() & k0.READ_DONE);
                        }
                    } catch (JSONException unused) {
                    }
                } else {
                    strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzbb.zze().nextInt() & k0.READ_DONE);
                }
            } else {
                try {
                    strValueOf = new JSONObject(str).getString("request_id");
                    if (TextUtils.isEmpty(strValueOf)) {
                        zzcVar = zzfcoVarZza.zzd.zzs;
                        if (zzcVar != null) {
                            try {
                                strValueOf = new JSONObject(zzcVar.zza).getString("request_id");
                                if (TextUtils.isEmpty(strValueOf)) {
                                    strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzbb.zze().nextInt() & k0.READ_DONE);
                                }
                            } catch (JSONException unused2) {
                            }
                        } else {
                            strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzbb.zze().nextInt() & k0.READ_DONE);
                        }
                    }
                } catch (JSONException unused3) {
                }
            }
        } else {
            strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzbb.zze().nextInt() & k0.READ_DONE);
        }
        zzhgg.zzb(strValueOf);
        return strValueOf;
    }
}
