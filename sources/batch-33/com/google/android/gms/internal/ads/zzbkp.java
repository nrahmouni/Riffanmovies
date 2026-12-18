package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.CustomTabsClient;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbkp implements zzbkd {

    @Nullable
    private final com.google.android.gms.ads.internal.zzb zza;

    @Nullable
    private final zzdsc zzb;

    @Nullable
    private final zzbsm zzd;

    @Nullable
    private final zzebs zze;

    @Nullable
    private final zzcml zzf;
    private com.google.android.gms.ads.internal.overlay.zzaa zzg = null;
    private final zzgdm zzh = zzcad.zzg;
    private final com.google.android.gms.ads.internal.util.client.zzu zzc = new com.google.android.gms.ads.internal.util.client.zzu(null);

    public static int zzb(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return "c".equalsIgnoreCase(str) ? 14 : -1;
    }

    @VisibleForTesting
    public static Uri zzc(Context context, zzavs zzavsVar, Uri uri, View view, @Nullable Activity activity, @Nullable zzfcs zzfcsVar) {
        if (zzavsVar == null) {
            return uri;
        }
        try {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmk)).booleanValue() || zzfcsVar == null) {
                if (zzavsVar.zze(uri)) {
                    uri = zzavsVar.zza(uri, context, view, activity);
                }
            } else if (zzavsVar.zze(uri)) {
                uri = zzfcsVar.zza(uri, context, view, activity);
            }
        } catch (zzavt unused) {
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "OpenGmsgHandler.maybeAddClickSignalsToUri");
        }
        return uri;
    }

    @VisibleForTesting
    public static Uri zzd(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e) {
            String strValueOf = String.valueOf(uri.toString());
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error adding click uptime parameter to url: ".concat(strValueOf), e);
        }
        return uri;
    }

    public static boolean zzf(Map map) {
        return "1".equals(map.get("custom_close"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:120:0x0303 */
    public final void zzh(String str, com.google.android.gms.ads.internal.client.zza zzaVar, Map map, String str2) {
        String str3;
        boolean zZzb;
        boolean z;
        String string;
        zzcfe zzcfeVar = (zzcfe) zzaVar;
        zzfbt zzfbtVarZzD = zzcfeVar.zzD();
        zzfbw zzfbwVarZzR = zzcfeVar.zzR();
        boolean zZzg = false;
        if (zzfbtVarZzD == null || zzfbwVarZzR == null) {
            str3 = "";
            zZzb = false;
        } else {
            String str4 = zzfbwVarZzR.zzb;
            zZzb = zzfbtVarZzD.zzb();
            str3 = str4;
        }
        boolean z2 = (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkW)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("0")) ? false : true;
        boolean z3 = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmV)).booleanValue() && map.containsKey("ig_cl") && ((String) map.get("ig_cl")).equals("true");
        if ("expand".equalsIgnoreCase(str2)) {
            if (zzcfeVar.zzaF()) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot expand WebView that is already expanded.");
                return;
            } else {
                zzk(false);
                ((zzcgo) zzaVar).zzaL(zzf(map), zzb(map), z2);
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str2)) {
            zzk(false);
            boolean z4 = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmg)).booleanValue() && Objects.equals(map.get("is_allowed_for_lock_screen"), "1");
            if (str != null) {
                ((zzcgo) zzaVar).zzaN(zzf(map), zzb(map), str, z2, z4);
                return;
            } else {
                ((zzcgo) zzaVar).zzaM(zzf(map), zzb(map), (String) map.get("html"), (String) map.get("baseurl"), z2);
                return;
            }
        }
        Intent uri = null;
        if ("chrome_custom_tab".equalsIgnoreCase(str2)) {
            Context context = zzcfeVar.getContext();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeT)).booleanValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("User opt out chrome custom tab.");
                zzm(10);
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeO)).booleanValue()) {
                    String packageName = CustomTabsClient.getPackageName(context, null);
                    if (packageName != null && !context.getPackageName().equals(packageName)) {
                        zZzg = true;
                    }
                } else {
                    zZzg = zzbed.zzg(context);
                }
                if (zZzg) {
                    zzk(true);
                    if (TextUtils.isEmpty(str)) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot open browser with null or empty url");
                        zzm(7);
                        return;
                    }
                    Uri uriZzd = zzd(zzc(zzcfeVar.getContext(), zzcfeVar.zzI(), Uri.parse(str), zzcfeVar.zzF(), zzcfeVar.zzi(), zzcfeVar.zzS()));
                    if (zZzb && this.zze != null && zzl(zzaVar, zzcfeVar.getContext(), uriZzd.toString(), str3)) {
                        return;
                    }
                    this.zzg = new zzbkm(this);
                    ((zzcgo) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(null, uriZzd.toString(), null, null, null, null, null, null, ObjectWrapper.wrap(this.zzg).asBinder(), true), z2, z3, str3);
                    return;
                }
                zzm(4);
            }
            map.put("use_first_package", "true");
            map.put("use_running_process", "true");
            zzj(zzaVar, map, zZzb, str3, z2, z3);
            return;
        }
        if ("app".equalsIgnoreCase(str2) && "true".equalsIgnoreCase((String) map.get("system_browser"))) {
            zzj(zzaVar, map, zZzb, str3, z2, z3);
            return;
        }
        if ("open_app".equalsIgnoreCase(str2)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziw)).booleanValue()) {
                zzk(true);
                String str5 = (String) map.get("p");
                if (str5 == null) {
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Package name missing from open app action.");
                    return;
                }
                if (zZzb && this.zze != null && zzl(zzaVar, zzcfeVar.getContext(), str5, str3)) {
                    return;
                }
                PackageManager packageManager = zzcfeVar.getContext().getPackageManager();
                if (packageManager == null) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot get package manager from open app action.");
                    return;
                } else {
                    Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str5);
                    if (launchIntentForPackage != null) {
                        ((zzcgo) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(launchIntentForPackage, this.zzg), z2, z3, str3);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        zzk(true);
        String str6 = (String) map.get("intent_url");
        if (!TextUtils.isEmpty(str6)) {
            try {
                uri = Intent.parseUri(str6, 0);
            } catch (URISyntaxException e) {
                String strValueOf = String.valueOf(str6);
                int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Error parsing the url: ".concat(strValueOf), e);
            }
        }
        Intent intent = uri;
        if (intent != null && intent.getData() != null) {
            Uri data = intent.getData();
            if (!Uri.EMPTY.equals(data)) {
                Uri uriZzd2 = zzd(zzc(zzcfeVar.getContext(), zzcfeVar.zzI(), data, zzcfeVar.zzF(), zzcfeVar.zzi(), zzcfeVar.zzS()));
                if (TextUtils.isEmpty(intent.getType())) {
                    intent.setData(uriZzd2);
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzix)).booleanValue()) {
                        intent.setDataAndType(uriZzd2, intent.getType());
                    } else {
                        intent.setData(uriZzd2);
                    }
                }
            }
        }
        boolean z5 = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziS)).booleanValue() && "intent_async".equalsIgnoreCase(str2) && map.containsKey("event_id");
        HashMap map2 = new HashMap();
        if (z5) {
            this.zzg = new zzbkn(this, z2, zzaVar, map2, map);
            z = false;
        } else {
            z = z2;
        }
        if (intent != null) {
            if (!zZzb || this.zze == null || !zzl(zzaVar, zzcfeVar.getContext(), intent.getData().toString(), str3)) {
                ((zzcgo) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(intent, this.zzg), z, z3, str3);
                return;
            } else {
                if (z5) {
                    map2.put((String) map.get("event_id"), Boolean.TRUE);
                    ((zzbmy) zzaVar).zzd("openIntentAsync", map2);
                    return;
                }
                return;
            }
        }
        boolean z6 = z3;
        if (TextUtils.isEmpty(str)) {
            string = str;
        } else {
            string = zzd(zzc(zzcfeVar.getContext(), zzcfeVar.zzI(), Uri.parse(str), zzcfeVar.zzF(), zzcfeVar.zzi(), zzcfeVar.zzS())).toString();
        }
        if (!zZzb || this.zze == null || !zzl(zzaVar, zzcfeVar.getContext(), string, str3)) {
            ((zzcgo) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc((String) map.get("i"), string, (String) map.get("m"), (String) map.get("p"), (String) map.get("c"), (String) map.get("f"), (String) map.get("e"), this.zzg), z, z6, str3);
        } else if (z5) {
            map2.put((String) map.get("event_id"), Boolean.TRUE);
            ((zzbmy) zzaVar).zzd("openIntentAsync", map2);
        }
    }

    private final void zzi(Context context, String str, String str2) {
        zzebs zzebsVar = this.zze;
        zzebsVar.zzc(str);
        zzdsc zzdscVar = this.zzb;
        if (zzdscVar != null) {
            zzecd.zzp(context, zzdscVar, zzebsVar, str, "dialog_not_shown", zzfyi.zze("dialog_not_shown_reason", str2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x010a */
    /* JADX WARN: Code duplicated, block: B:32:0x0112 */
    /* JADX WARN: Code duplicated, block: B:46:0x015c */
    /* JADX WARN: Code duplicated, block: B:48:0x0160 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    private final void zzj(com.google.android.gms.ads.internal.client.zza zzaVar, Map map, boolean z, String str, boolean z2, boolean z3) {
        ?? r2;
        ArrayList arrayList;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoZzc;
        com.google.android.gms.ads.internal.client.zza zzaVar2;
        boolean z4 = true;
        zzk(true);
        zzcfe zzcfeVar = (zzcfe) zzaVar;
        Context context = zzcfeVar.getContext();
        zzavs zzavsVarZzI = zzcfeVar.zzI();
        View viewZzF = zzcfeVar.zzF();
        zzfcs zzfcsVarZzS = zzcfeVar.zzS();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get("u");
        Object objBuild = null;
        if (TextUtils.isEmpty(str2)) {
            r2 = objBuild;
        } else {
            Uri uriZzd = zzd(zzc(context, zzavsVarZzI, Uri.parse(str2), viewZzF, null, zzfcsVarZzS));
            boolean z5 = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z6 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (!Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeK)).booleanValue()) {
                    z4 = false;
                }
            }
            if ("http".equalsIgnoreCase(uriZzd.getScheme())) {
                objBuild = uriZzd.buildUpon().scheme("https").build();
            } else if ("https".equalsIgnoreCase(uriZzd.getScheme())) {
                objBuild = uriZzd.buildUpon().scheme("http").build();
            }
            ?? r3 = objBuild;
            ArrayList arrayList2 = new ArrayList();
            Intent intentZza = zzbko.zza(uriZzd, context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
            Intent intentZza2 = zzbko.zza(r3, context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
            if (z4) {
                com.google.android.gms.ads.internal.zzv.zzr();
                com.google.android.gms.ads.internal.util.zzs.zzp(context, intentZza);
                com.google.android.gms.ads.internal.zzv.zzr();
                com.google.android.gms.ads.internal.util.zzs.zzp(context, intentZza2);
            }
            ArrayList arrayList3 = arrayList2;
            ResolveInfo resolveInfoZzd = zzbko.zzd(intentZza, arrayList2, context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
            if (resolveInfoZzd != null) {
                objBuild = zzbko.zzb(intentZza, resolveInfoZzd, context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
            } else if (intentZza2 == null || (resolveInfoZzc = zzbko.zzc(intentZza2, context, zzavsVarZzI, viewZzF, zzfcsVarZzS)) == null) {
                if (!arrayList3.isEmpty()) {
                    if (z6 || activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                        arrayList = arrayList3;
                        if (z5) {
                            objBuild = zzbko.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
                        }
                    } else {
                        int size = arrayList3.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                ArrayList arrayList4 = arrayList3;
                                ResolveInfo resolveInfo = (ResolveInfo) arrayList4.get(i);
                                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                                while (true) {
                                    int i2 = i + 1;
                                    if (!it.hasNext()) {
                                        arrayList3 = arrayList4;
                                        i = i2;
                                    } else if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                        objBuild = zzbko.zzb(intentZza, resolveInfo, context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
                                    }
                                }
                            } else {
                                arrayList = arrayList3;
                                if (z5) {
                                    objBuild = zzbko.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
                                }
                            }
                        }
                    }
                }
                r2 = intentZza;
            } else {
                Intent intentZzb = zzbko.zzb(intentZza, resolveInfoZzc, context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
                ResolveInfo resolveInfoZzc2 = zzbko.zzc(intentZzb, context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
                r2 = intentZzb;
                if (resolveInfoZzc2 == null) {
                    if (!arrayList3.isEmpty()) {
                        if (z6) {
                            arrayList = arrayList3;
                            if (z5) {
                                objBuild = zzbko.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
                            }
                        } else {
                            arrayList = arrayList3;
                            if (z5) {
                                objBuild = zzbko.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzavsVarZzI, viewZzF, zzfcsVarZzS);
                            }
                        }
                    }
                    r2 = intentZza;
                }
            }
            r2 = objBuild;
        }
        if (!z || this.zze == null || r2 == 0) {
            zzaVar2 = zzaVar;
        } else {
            zzaVar2 = zzaVar;
            if (zzl(zzaVar2, zzcfeVar.getContext(), r2.getData().toString(), str)) {
                return;
            }
        }
        try {
            ((zzcgo) zzaVar2).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(r2, this.zzg), z2, z3, str);
        } catch (ActivityNotFoundException e) {
            String message = e.getMessage();
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(message);
        }
    }

    private final void zzk(boolean z) {
        zzbsm zzbsmVar = this.zzd;
        if (zzbsmVar != null) {
            zzbsmVar.zzb(z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbdc.zziM)).booleanValue() != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c8, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT < 33 ? ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbdc.zziH)).booleanValue() : ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbdc.zziG)).booleanValue()) != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean zzl(com.google.android.gms.ads.internal.client.zza r9, android.content.Context r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbkp.zzl(com.google.android.gms.ads.internal.client.zza, android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzm(int i) {
        zzdsc zzdscVar;
        String str;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeN)).booleanValue() || (zzdscVar = this.zzb) == null) {
            return;
        }
        zzdsb zzdsbVarZza = zzdscVar.zza();
        zzdsbVarZza.zzb("action", "cct_action");
        switch (i) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case zzbch$zzaf$zza.zzf /* 6 */:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case zzbch$zzaf$zza.zzg /* 7 */:
                str = "EMPTY_URL";
                break;
            case zzbch$zzaf$zza.zzh /* 8 */:
                str = "UNKNOWN";
                break;
            case zzbch$zzaf$zza.zzi /* 9 */:
                str = "WRONG_EXP_SETUP";
                break;
            default:
                str = "OPT_OUT";
                break;
        }
        zzdsbVarZza.zzb("cct_open_status", str);
        zzdsbVarZza.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcml zzcmlVar;
        com.google.android.gms.ads.internal.client.zza zzaVar = (com.google.android.gms.ads.internal.client.zza) obj;
        String str = (String) map.get("u");
        Map map2 = new HashMap();
        zzcfe zzcfeVar = (zzcfe) zzaVar;
        if (zzcfeVar.zzD() != null) {
            map2 = zzcfeVar.zzD().zzaw;
        }
        String strZzc = zzbyo.zzc(str, zzcfeVar.getContext(), true, map2);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Action missing from an open GMSG.");
            return;
        }
        com.google.android.gms.ads.internal.zzb zzbVar = this.zza;
        if (zzbVar == null || zzbVar.zzc()) {
            zzgdb.zzr((((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkn)).booleanValue() && (zzcmlVar = this.zzf) != null && zzcml.zzj(strZzc)) ? zzcmlVar.zze(strZzc, com.google.android.gms.ads.internal.client.zzbb.zze()) : zzgdb.zzh(strZzc), new zzbkl(this, map, zzaVar, str2), this.zzh);
        } else {
            zzbVar.zzb(strZzc);
        }
    }

    public zzbkp(com.google.android.gms.ads.internal.zzb zzbVar, zzbsm zzbsmVar, zzebs zzebsVar, zzdsc zzdscVar, zzcml zzcmlVar) {
        this.zza = zzbVar;
        this.zzd = zzbsmVar;
        this.zze = zzebsVar;
        this.zzb = zzdscVar;
        this.zzf = zzcmlVar;
    }
}
