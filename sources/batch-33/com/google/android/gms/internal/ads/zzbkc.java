package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbkc {
    public static final zzbkd zza = new zzbkd() { // from class: com.google.android.gms.internal.ads.zzbja
        @Override // com.google.android.gms.internal.ads.zzbkd
        public final void zza(Object obj, Map map) {
            zzcgl zzcglVar = (zzcgl) obj;
            zzbkd zzbkdVar = zzbkc.zza;
            String str = (String) map.get("urls");
            if (TextUtils.isEmpty(str)) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("URLs missing in canOpenURLs GMSG.");
                return;
            }
            String[] strArrSplit = str.split(",");
            HashMap map2 = new HashMap();
            PackageManager packageManager = zzcglVar.getContext().getPackageManager();
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(";", 2);
                boolean z = true;
                if (packageManager.resolveActivity(new Intent(strArrSplit2.length > 1 ? strArrSplit2[1].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit2[0].trim())), 65536) == null) {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                map2.put(str2, boolValueOf);
                com.google.android.gms.ads.internal.util.zze.zza("/canOpenURLs;" + str2 + ";" + boolValueOf);
            }
            ((zzbmy) zzcglVar).zzd("openableURLs", map2);
        }
    };
    public static final zzbkd zzb = new zzbkd() { // from class: com.google.android.gms.internal.ads.zzbjc
        @Override // com.google.android.gms.internal.ads.zzbkd
        public final void zza(Object obj, Map map) {
            zzcgl zzcglVar = (zzcgl) obj;
            zzbkd zzbkdVar = zzbkc.zza;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziw)).booleanValue()) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("canOpenAppGmsgHandler disabled.");
                return;
            }
            String str = (String) map.get("package_name");
            if (TextUtils.isEmpty(str)) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Package name missing in canOpenApp GMSG.");
                return;
            }
            HashMap map2 = new HashMap();
            Boolean boolValueOf = Boolean.valueOf(zzcglVar.getContext().getPackageManager().getLaunchIntentForPackage(str) != null);
            map2.put(str, boolValueOf);
            com.google.android.gms.ads.internal.util.zze.zza("/canOpenApp;" + str + ";" + boolValueOf);
            ((zzbmy) zzcglVar).zzd("openableApp", map2);
        }
    };
    public static final zzbkd zzc = new zzbkd() { // from class: com.google.android.gms.internal.ads.zzbjf
        @Override // com.google.android.gms.internal.ads.zzbkd
        public final void zza(Object obj, Map map) {
            zzbkc.zzb((zzcgl) obj, map);
        }
    };
    public static final zzbkd zzd = new zzbju();
    public static final zzbkd zze = new zzbjv();
    public static final zzbkd zzf = new zzbkd() { // from class: com.google.android.gms.internal.ads.zzbjg
        @Override // com.google.android.gms.internal.ads.zzbkd
        public final void zza(Object obj, Map map) {
            zzcgl zzcglVar = (zzcgl) obj;
            zzbkd zzbkdVar = zzbkc.zza;
            String str = (String) map.get("u");
            if (str == null) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("URL missing from httpTrack GMSG.");
            } else {
                zzcev zzcevVar = (zzcev) zzcglVar;
                new com.google.android.gms.ads.internal.util.zzbw(zzcglVar.getContext(), ((zzcgs) zzcglVar).zzm().afmaVersion, str, null, zzcevVar.zzD() != null ? zzcevVar.zzD().zzax : null).zzb();
            }
        }
    };
    public static final zzbkd zzg = new zzbjw();
    public static final zzbkd zzh = new zzbjx();
    public static final zzbkd zzi = new zzbkd() { // from class: com.google.android.gms.internal.ads.zzbjd
        @Override // com.google.android.gms.internal.ads.zzbkd
        public final void zza(Object obj, Map map) {
            zzcgr zzcgrVar = (zzcgr) obj;
            zzbkd zzbkdVar = zzbkc.zza;
            String str = (String) map.get("tx");
            String str2 = (String) map.get("ty");
            String str3 = (String) map.get("td");
            try {
                int i = Integer.parseInt(str);
                int i2 = Integer.parseInt(str2);
                int i3 = Integer.parseInt(str3);
                zzavs zzavsVarZzI = zzcgrVar.zzI();
                if (zzavsVarZzI != null) {
                    zzavsVarZzI.zzc().zzl(i, i2, i3);
                }
            } catch (NumberFormatException unused) {
                int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not parse touch parameters from gmsg.");
            }
        }
    };
    public static final zzbkd zzj = new zzbjy();
    public static final zzbkd zzk = new zzbjz();
    public static final zzbkd zzl = new zzccz();
    public static final zzbkd zzm = new zzcda();
    public static final zzbkd zzn = new zzbiw();
    public static final zzbkt zzo = new zzbkt();
    public static final zzbkd zzp = new zzbka();
    public static final zzbkd zzq = new zzbkb();
    public static final zzbkd zzr = new zzbjh();
    public static final zzbkd zzs = new zzbji();
    public static final zzbkd zzt = new zzbjj();
    public static final zzbkd zzu = new zzbjk();
    public static final zzbkd zzv = new zzbjl();
    public static final zzbkd zzw = new zzbjm();
    public static final zzbkd zzx = new zzbjn();
    public static final zzbkd zzy = new zzbjo();
    public static final zzbkd zzz = new zzbjp();
    public static final zzbkd zzA = new zzbjq();
    public static final zzbkd zzB = new zzbjs();
    public static final zzbkd zzC = new zzbjt();

    public static /* synthetic */ void zzb(zzcgl zzcglVar, Map map) {
        Intent uri;
        PackageManager packageManager = zzcglVar.getContext().getPackageManager();
        try {
            try {
                JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                JSONObject jSONObject = new JSONObject();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject2.optString("id");
                        String strOptString2 = jSONObject2.optString("u");
                        String strOptString3 = jSONObject2.optString("i");
                        String strOptString4 = jSONObject2.optString("m");
                        String strOptString5 = jSONObject2.optString("p");
                        String strOptString6 = jSONObject2.optString("c");
                        String strOptString7 = jSONObject2.optString("intent_url");
                        ResolveInfo resolveInfoResolveActivity = null;
                        if (TextUtils.isEmpty(strOptString7)) {
                            uri = null;
                        } else {
                            try {
                                uri = Intent.parseUri(strOptString7, 0);
                            } catch (URISyntaxException e) {
                                String strValueOf = String.valueOf(strOptString7);
                                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzh("Error parsing the url: ".concat(strValueOf), e);
                                uri = null;
                            }
                        }
                        if (uri == null) {
                            uri = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                uri.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                uri.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                uri.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                uri.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split("/", 2);
                                if (strArrSplit.length == 2) {
                                    uri.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                        }
                        Intent intent = uri;
                        try {
                            resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
                        } catch (NullPointerException e2) {
                            com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, intent.toString());
                        }
                        try {
                            jSONObject.put(strOptString, resolveInfoResolveActivity != null);
                        } catch (JSONException e3) {
                            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error constructing openable urls response.", e3);
                        }
                    } catch (JSONException e4) {
                        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("Error parsing the intent data.", e4);
                    }
                }
                ((zzbmy) zzcglVar).zze("openableIntents", jSONObject);
            } catch (JSONException unused) {
                ((zzbmy) zzcglVar).zze("openableIntents", new JSONObject());
            }
        } catch (JSONException unused2) {
            ((zzbmy) zzcglVar).zze("openableIntents", new JSONObject());
        }
    }

    public static void zzc(Map map, zzddw zzddwVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkX)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && zzddwVar != null) {
            zzddwVar.zzdf();
        }
    }

    public static o5.i zza(zzcfe zzcfeVar, String str) {
        Uri uriZza = Uri.parse(str);
        try {
            zzavs zzavsVarZzI = zzcfeVar.zzI();
            zzfcs zzfcsVarZzS = zzcfeVar.zzS();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmk)).booleanValue() && zzfcsVarZzS != null) {
                if (zzavsVarZzI != null && zzavsVarZzI.zzf(uriZza)) {
                    uriZza = zzfcsVarZzS.zza(uriZza, zzcfeVar.getContext(), zzcfeVar.zzF(), zzcfeVar.zzi());
                }
            } else if (zzavsVarZzI != null && zzavsVarZzI.zzf(uriZza)) {
                uriZza = zzavsVarZzI.zza(uriZza, zzcfeVar.getContext(), zzcfeVar.zzF(), zzcfeVar.zzi());
            }
        } catch (zzavt unused) {
            String strConcat = "Unable to append parameter to URL: ".concat(str);
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(strConcat);
        }
        Map map = new HashMap();
        if (zzcfeVar.zzD() != null) {
            map = zzcfeVar.zzD().zzaw;
        }
        final String strZzb = zzbyo.zzb(uriZza, zzcfeVar.getContext(), map);
        long jLongValue = ((Long) zzbfb.zze.zze()).longValue();
        if (jLongValue > 0 && jLongValue <= 252130000) {
            zzgcs zzgcsVarZzw = zzgcs.zzw(zzcfeVar.zzT());
            zzfut zzfutVar = new zzfut() { // from class: com.google.android.gms.internal.ads.zzbix
                @Override // com.google.android.gms.internal.ads.zzfut
                public final Object apply(Object obj) {
                    Throwable th = (Throwable) obj;
                    zzbkd zzbkdVar = zzbkc.zza;
                    if (!((Boolean) zzbfb.zzi.zze()).booleanValue()) {
                        return "failure_click_attok";
                    }
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "prepareClickUrl.attestation1");
                    return "failure_click_attok";
                }
            };
            zzgdm zzgdmVar = zzcad.zzg;
            return (zzgcs) zzgdb.zze((zzgcs) zzgdb.zzm((zzgcs) zzgdb.zze(zzgcsVarZzw, Throwable.class, zzfutVar, zzgdmVar), new zzfut() { // from class: com.google.android.gms.internal.ads.zzbiy
                /* JADX WARN: Code duplicated, block: B:16:0x004f */
                /* JADX WARN: Code duplicated, block: B:19:0x0059 */
                /* JADX WARN: Code duplicated, block: B:21:0x0067 */
                @Override // com.google.android.gms.internal.ads.zzfut
                public final Object apply(Object obj) {
                    String str2;
                    String str3;
                    Uri uri;
                    String str4 = (String) obj;
                    zzbkd zzbkdVar = zzbkc.zza;
                    String strReplace = strZzb;
                    if (str4 != null) {
                        if (((Boolean) zzbfb.zzf.zze()).booleanValue()) {
                            String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                            String host = Uri.parse(strReplace).getHost();
                            for (int i2 = 0; i2 < 3; i2++) {
                                if (host.endsWith(strArr[i2])) {
                                    str2 = (String) zzbfb.zza.zze();
                                    str3 = (String) zzbfb.zzb.zze();
                                    if (!TextUtils.isEmpty(str2)) {
                                        strReplace = strReplace.replace(str2, str4);
                                    }
                                    if (!TextUtils.isEmpty(str3)) {
                                        uri = Uri.parse(strReplace);
                                        if (!TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                                            break;
                                        }
                                        return uri.buildUpon().appendQueryParameter(str3, str4).toString();
                                    }
                                    break;
                                }
                            }
                        } else {
                            str2 = (String) zzbfb.zza.zze();
                            str3 = (String) zzbfb.zzb.zze();
                            if (!TextUtils.isEmpty(str2)) {
                                strReplace = strReplace.replace(str2, str4);
                            }
                            if (!TextUtils.isEmpty(str3)) {
                                uri = Uri.parse(strReplace);
                                if (!TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                                    return uri.buildUpon().appendQueryParameter(str3, str4).toString();
                                }
                            }
                        }
                    }
                    return strReplace;
                }
            }, zzgdmVar), Throwable.class, new zzfut() { // from class: com.google.android.gms.internal.ads.zzbiz
                @Override // com.google.android.gms.internal.ads.zzfut
                public final Object apply(Object obj) {
                    Throwable th = (Throwable) obj;
                    zzbkd zzbkdVar = zzbkc.zza;
                    if (((Boolean) zzbfb.zzi.zze()).booleanValue()) {
                        com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "prepareClickUrl.attestation2");
                    }
                    return strZzb;
                }
            }, zzgdmVar);
        }
        return zzgdb.zzh(strZzb);
    }
}
