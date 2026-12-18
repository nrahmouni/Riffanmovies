package com.google.android.gms.internal.ads;

import android.app.LocaleManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzeuf implements zzetu {
    private final zzgdm zza;
    private final Context zzb;

    public zzeuf(zzgdm zzgdmVar, Context context) {
        this.zza = zzgdmVar;
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final int zza() {
        return 38;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0107 */
    /* JADX WARN: Code duplicated, block: B:47:0x018b */
    /* JADX WARN: Code duplicated, block: B:8:0x005d */
    public static /* synthetic */ zzeud zzc(zzeuf zzeufVar) {
        ActivityInfo activityInfo;
        String str;
        String str2;
        boolean zEquals;
        boolean z;
        String str3;
        String string;
        Context context = zzeufVar.zzb;
        PackageManager packageManager = context.getPackageManager();
        Locale locale = Locale.getDefault();
        ResolveInfo resolveInfoZzd = zzd(packageManager, "geo:0,0?q=donuts");
        ResolveInfo resolveInfoZzd2 = zzd(packageManager, "http://www.google.com");
        String country = locale.getCountry();
        com.google.android.gms.ads.internal.zzv.zzr();
        com.google.android.gms.ads.internal.client.zzbb.zzb();
        boolean zZzw = com.google.android.gms.ads.internal.util.client.zzf.zzw();
        boolean zIsLatchsky = DeviceProperties.isLatchsky(context);
        boolean zIsSidewinder = DeviceProperties.isSidewinder(context);
        String language = locale.getLanguage();
        ArrayList arrayList = new ArrayList();
        LocaleList localeList = LocaleList.getDefault();
        for (int i = 0; i < localeList.size(); i++) {
            arrayList.add(localeList.get(i).getLanguage());
        }
        ResolveInfo resolveInfoZzd3 = zzd(packageManager, "market://details?id=com.google.android.gms.ads");
        if (resolveInfoZzd3 == null || (activityInfo = resolveInfoZzd3.activityInfo) == null) {
            str = null;
        } else {
            try {
                PackageInfo packageInfo = Wrappers.packageManager(context).getPackageInfo(activityInfo.packageName, 0);
                if (packageInfo != null) {
                    str = packageInfo.versionCode + "." + activityInfo.packageName;
                } else {
                    str = null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        try {
            PackageInfo packageInfo2 = Wrappers.packageManager(zzeufVar.zzb).getPackageInfo("com.android.vending", 128);
            if (packageInfo2 != null) {
                str2 = packageInfo2.versionCode + "." + packageInfo2.packageName;
            } else {
                str2 = null;
            }
        } catch (Exception unused2) {
        }
        String str4 = Build.FINGERPRINT;
        String language2 = Locale.getDefault().getLanguage();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznx)).booleanValue()) {
            if (Build.VERSION.SDK_INT >= 33) {
                LocaleManager localeManager = (LocaleManager) zzeufVar.zzb.getSystemService(LocaleManager.class);
                if (localeManager != null) {
                    language2 = localeManager.getSystemLocales().get(0).getLanguage();
                }
            } else {
                language2 = zzeufVar.zzb.getResources().getConfiguration().getLocales().get(0).getLanguage();
            }
        }
        String str5 = language2;
        Context context2 = zzeufVar.zzb;
        if (packageManager == null) {
            zEquals = false;
            break;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null || resolveInfoResolveActivity == null) {
            zEquals = false;
            break;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= listQueryIntentActivities.size()) {
                zEquals = false;
                break;
            }
            List<ResolveInfo> list = listQueryIntentActivities;
            if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i2).activityInfo.name)) {
                zEquals = resolveInfoResolveActivity.activityInfo.packageName.equals(zzhgo.zza(context2));
                break;
            }
            i2++;
            listQueryIntentActivities = list;
        }
        com.google.android.gms.ads.internal.zzv.zzr();
        long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlD)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzr();
            if (com.google.android.gms.ads.internal.util.zzs.zzC(context2)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlH)).booleanValue()) {
            try {
                Bundle bundle = Wrappers.packageManager(context2).getApplicationInfo(context2.getPackageName(), 128).metaData;
                if (bundle == null || !bundle.containsKey("com.google.unity.ads.UNITY_VERSION")) {
                    str3 = null;
                } else {
                    string = bundle.getString("com.google.unity.ads.UNITY_VERSION");
                    str3 = string;
                }
            } catch (PackageManager.NameNotFoundException unused3) {
            }
        } else {
            string = "";
            str3 = string;
        }
        return new zzeud(resolveInfoZzd != null, resolveInfoZzd2 != null, country, zZzw, zIsLatchsky, zIsSidewinder, language, arrayList, str, str2, str4, zEquals, Build.MODEL, availableBytes, z, str3, Build.VERSION.SDK_INT, str5);
    }

    @Nullable
    private static ResolveInfo zzd(PackageManager packageManager, String str) {
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final o5.i zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeue
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzeuf.zzc(this.zza);
            }
        });
    }
}
