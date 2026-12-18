package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.internal.ads.zzbem;
import com.google.android.gms.internal.ads.zzbfh;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class zzbu extends QueryInfoGenerationCallback {
    public final /* synthetic */ String zza;
    public final /* synthetic */ TaggingLibraryJsInterface zzb;

    public zzbu(TaggingLibraryJsInterface taggingLibraryJsInterface, String str) {
        this.zza = str;
        this.zzb = taggingLibraryJsInterface;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onFailure(String str) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to generate query info for the tagging library, error: ".concat(String.valueOf(str)));
        String strConcat = ((Boolean) zzbfh.zzc.zze()).booleanValue() ? ",\"as\":".concat(TaggingLibraryJsInterface.zzb(this.zzb).zza().toString()) : "";
        String str2 = this.zza;
        Locale locale = Locale.getDefault();
        Object[] objArr = new Object[4];
        objArr[0] = str2;
        objArr[1] = str;
        zzbem zzbemVar = zzbfh.zze;
        objArr[2] = Long.valueOf(((Boolean) zzbemVar.zze()).booleanValue() ? ((Long) zzbfh.zzh.zze()).longValue() : 0L);
        objArr[3] = strConcat;
        final String str3 = String.format(locale, "window.postMessage({\"paw_id\":\"%1$s\",\"error\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", objArr);
        if (((Boolean) zzbemVar.zze()).booleanValue()) {
            try {
                TaggingLibraryJsInterface.zzd(this.zzb).execute(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzbs
                    @Override // java.lang.Runnable
                    public final void run() {
                        TaggingLibraryJsInterface.zza(this.zza.zzb).evaluateJavascript(str3, null);
                    }
                });
            } catch (RuntimeException e) {
                com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "TaggingLibraryJsInterface.getQueryInfo.onFailure");
            }
        } else {
            TaggingLibraryJsInterface.zza(this.zzb).evaluateJavascript(str3, null);
        }
        if (((Boolean) zzbfh.zzc.zze()).booleanValue() && ((Boolean) zzbfh.zzd.zze()).booleanValue()) {
            TaggingLibraryJsInterface.zzc(this.zzb).zzb();
        }
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public final void onSuccess(QueryInfo queryInfo) {
        String strConcat;
        final String str;
        long jLongValue;
        String query = queryInfo.getQuery();
        long jLongValue2 = 0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("paw_id", this.zza);
            if (((Boolean) zzbfh.zzc.zze()).booleanValue()) {
                jSONObject.put("as", TaggingLibraryJsInterface.zzb(this.zzb).zza());
            }
            if (((Boolean) zzbfh.zze.zze()).booleanValue()) {
                jLongValue = ((Long) zzbfh.zzh.zze()).longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.put("sdk_ttl_ms", jLongValue);
            jSONObject.put("signal", query);
            str = String.format(Locale.getDefault(), "window.postMessage(%1$s, '*');", jSONObject);
        } catch (JSONException unused) {
            if (((Boolean) zzbfh.zzc.zze()).booleanValue()) {
                strConcat = ",\"as\":".concat(TaggingLibraryJsInterface.zzb(this.zzb).zza().toString());
            } else {
                strConcat = "";
            }
            String str2 = this.zza;
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[4];
            objArr[0] = str2;
            objArr[1] = queryInfo.getQuery();
            if (((Boolean) zzbfh.zze.zze()).booleanValue()) {
                jLongValue2 = ((Long) zzbfh.zzh.zze()).longValue();
            }
            objArr[2] = Long.valueOf(jLongValue2);
            objArr[3] = strConcat;
            str = String.format(locale, "window.postMessage({\"paw_id\":\"%1$s\",\"signal\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", objArr);
        }
        if (((Boolean) zzbfh.zze.zze()).booleanValue()) {
            try {
                TaggingLibraryJsInterface.zzd(this.zzb).execute(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzbt
                    @Override // java.lang.Runnable
                    public final void run() {
                        TaggingLibraryJsInterface.zza(this.zza.zzb).evaluateJavascript(str, null);
                    }
                });
            } catch (RuntimeException e) {
                com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "TaggingLibraryJsInterface.getQueryInfo.onSuccess");
            }
        } else {
            TaggingLibraryJsInterface.zza(this.zzb).evaluateJavascript(str, null);
        }
        if (((Boolean) zzbfh.zzc.zze()).booleanValue() && ((Boolean) zzbfh.zzd.zze()).booleanValue()) {
            TaggingLibraryJsInterface.zzc(this.zzb).zzb();
        }
    }
}
