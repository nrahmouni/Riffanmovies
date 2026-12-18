package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfbw {
    public final List zza;
    public final String zzb;
    public final int zzc;
    public final int zzd;
    public final String zze;
    public final int zzf;
    public final long zzg;
    public final boolean zzh;
    public final String zzi;

    @Nullable
    public final zzfbv zzj;
    public final Bundle zzk;
    public final String zzl;
    public final String zzm;
    public final String zzn;
    public final JSONObject zzo;
    public final JSONObject zzp;
    public final String zzq;
    public final int zzr;
    public long zzs;
    public long zzt;

    private static final long zza(double d) {
        if (d > 9.223372036854776E18d || d < -9.223372036854776E18d) {
            return -1L;
        }
        return (long) d;
    }

    public zzfbw(JsonReader jsonReader) throws IllegalStateException, JSONException, IOException, NumberFormatException {
        List listEmptyList = Collections.emptyList();
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jsonReader.beginObject();
        int iNextInt = 0;
        String strNextString = "";
        String strNextString2 = strNextString;
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String strNextString5 = strNextString4;
        String strNextString6 = strNextString5;
        String strNextString7 = strNextString6;
        zzfbv zzfbvVar = null;
        long jZza = -1;
        long jZza2 = -1;
        long jNextLong = 0;
        int iNextInt2 = -1;
        int iMax = 1;
        int iNextInt3 = 0;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (Objects.equals(strNextName, "nofill_urls")) {
                listEmptyList = com.google.android.gms.ads.internal.util.zzbs.zzd(jsonReader);
            } else if ("refresh_interval".equals(strNextName)) {
                iNextInt = jsonReader.nextInt();
            } else if (Objects.equals(strNextName, "refresh_load_delay_time_interval")) {
                iNextInt2 = jsonReader.nextInt();
            } else if ("gws_query_id".equals(strNextName)) {
                strNextString3 = jsonReader.nextString();
            } else if ("analytics_query_ad_event_id".equals(strNextName)) {
                strNextString4 = jsonReader.nextString();
            } else if ("is_idless".equals(strNextName)) {
                zNextBoolean = jsonReader.nextBoolean();
            } else if ("response_code".equals(strNextName)) {
                iNextInt3 = jsonReader.nextInt();
            } else if ("latency".equals(strNextName)) {
                jNextLong = jsonReader.nextLong();
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziz)).booleanValue() && "public_error".equals(strNextName) && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                    zzfbvVar = new zzfbv(jsonReader);
                } else if ("bidding_data".equals(strNextName)) {
                    strNextString = jsonReader.nextString();
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkG)).booleanValue() && Objects.equals(strNextName, "topics_should_record_observation")) {
                        jsonReader.nextBoolean();
                    } else if ("adapter_response_replacement_key".equals(strNextName)) {
                        strNextString7 = jsonReader.nextString();
                    } else {
                        try {
                            if ("response_info_extras".equals(strNextName)) {
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgT)).booleanValue()) {
                                    try {
                                        Bundle bundleZza = com.google.android.gms.ads.internal.util.zzbs.zza(com.google.android.gms.ads.internal.util.zzbs.zzi(jsonReader));
                                        if (bundleZza != null) {
                                            bundle = bundleZza;
                                        }
                                    } catch (IllegalStateException unused) {
                                        jsonReader.skipValue();
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                            } else if ("adRequestPostBody".equals(strNextName)) {
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjz)).booleanValue()) {
                                    strNextString5 = jsonReader.nextString();
                                } else {
                                    jsonReader.skipValue();
                                }
                            } else if ("adRequestUrl".equals(strNextName)) {
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjz)).booleanValue()) {
                                    strNextString2 = jsonReader.nextString();
                                } else {
                                    jsonReader.skipValue();
                                }
                            } else {
                                zzbct zzbctVar = zzbdc.zzjA;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue() && Objects.equals(strNextName, "adResponseBody")) {
                                    strNextString6 = jsonReader.nextString();
                                } else if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue() && Objects.equals(strNextName, "adResponseHeaders")) {
                                    jSONObject = com.google.android.gms.ads.internal.util.zzbs.zzi(jsonReader);
                                } else if (Objects.equals(strNextName, "max_parallel_renderers")) {
                                    iMax = Math.max(1, jsonReader.nextInt());
                                } else {
                                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjH)).booleanValue() && Objects.equals(strNextName, "inspector_ad_transaction_extras")) {
                                        jSONObject2 = com.google.android.gms.ads.internal.util.zzbs.zzi(jsonReader);
                                    } else {
                                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcp)).booleanValue() && Objects.equals(strNextName, "latency_extras")) {
                                            try {
                                                Bundle bundleZza2 = com.google.android.gms.ads.internal.util.zzbs.zza(com.google.android.gms.ads.internal.util.zzbs.zzi(jsonReader));
                                                if (bundleZza2 != null) {
                                                    jZza2 = zza(bundleZza2.getDouble("start_time"));
                                                    jZza = zza(bundleZza2.getDouble("end_time"));
                                                }
                                            } catch (IllegalStateException unused2) {
                                                jsonReader.skipValue();
                                            }
                                        } else {
                                            jsonReader.skipValue();
                                        }
                                    }
                                }
                            }
                        } catch (IOException | JSONException unused3) {
                        }
                    }
                }
            }
        }
        jsonReader.endObject();
        this.zza = listEmptyList;
        this.zzc = iNextInt;
        if (((Boolean) zzbfi.zzc.zze()).booleanValue()) {
            this.zzd = -1;
        } else {
            zzbem zzbemVar = zzbeq.zza;
            if (((Long) zzbemVar.zze()).longValue() > -1) {
                this.zzd = ((Long) zzbemVar.zze()).intValue();
            } else {
                this.zzd = iNextInt2;
            }
        }
        this.zzb = strNextString3;
        this.zze = strNextString4;
        this.zzf = iNextInt3;
        this.zzg = jNextLong;
        this.zzj = zzfbvVar;
        this.zzh = zNextBoolean;
        this.zzi = strNextString;
        this.zzk = bundle;
        this.zzl = strNextString2;
        this.zzm = strNextString5;
        this.zzn = strNextString6;
        this.zzo = jSONObject;
        this.zzp = jSONObject2;
        this.zzq = strNextString7;
        zzbem zzbemVar2 = zzbfg.zza;
        this.zzr = ((Long) zzbemVar2.zze()).longValue() > 0 ? ((Long) zzbemVar2.zze()).intValue() : iMax;
        this.zzs = jZza2;
        this.zzt = jZza;
    }
}
