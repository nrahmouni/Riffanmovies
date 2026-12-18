package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbxt implements zzbxy {
    public static final /* synthetic */ int zzb = 0;
    private static final List zzc = Collections.synchronizedList(new ArrayList());

    @VisibleForTesting
    public boolean zza;
    private final zzhcu zzd;
    private final LinkedHashMap zze;
    private final Context zzh;
    private final zzbxv zzi;
    private final List zzf = new ArrayList();
    private final List zzg = new ArrayList();
    private final Object zzj = new Object();
    private HashSet zzk = new HashSet();
    private boolean zzl = false;
    private boolean zzm = false;

    public static /* synthetic */ o5.i zzb(zzbxt zzbxtVar, Map map) {
        o5.i iVarZzm;
        int length;
        zzhei zzheiVar;
        try {
            if (map != null) {
                for (String str : map.keySet()) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (jSONArrayOptJSONArray != null) {
                        Object obj = zzbxtVar.zzj;
                        synchronized (obj) {
                            length = jSONArrayOptJSONArray.length();
                            synchronized (obj) {
                                try {
                                    zzheiVar = (zzhei) zzbxtVar.zze.get(str);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (zzheiVar == null) {
                            zzbxx.zza("Cannot find the corresponding resource object for " + str);
                        } else {
                            for (int i = 0; i < length; i++) {
                                zzheiVar.zza(jSONArrayOptJSONArray.getJSONObject(i).getString("threat_type"));
                            }
                            zzbxtVar.zza = (length > 0) | zzbxtVar.zza;
                        }
                    }
                }
            }
            if (zzbxtVar.zza) {
                synchronized (zzbxtVar.zzj) {
                    zzbxtVar.zzd.zzn(10);
                }
            }
            boolean z = zzbxtVar.zza;
            if (!(z && zzbxtVar.zzi.zzg) && (!(zzbxtVar.zzm && zzbxtVar.zzi.zzf) && (z || !zzbxtVar.zzi.zzd))) {
                return zzgdb.zzh(null);
            }
            synchronized (zzbxtVar.zzj) {
                Iterator it = zzbxtVar.zze.values().iterator();
                while (it.hasNext()) {
                    zzbxtVar.zzd.zzc((zzhej) ((zzhei) it.next()).zzbn());
                }
                zzhcu zzhcuVar = zzbxtVar.zzd;
                zzhcuVar.zza(zzbxtVar.zzf);
                zzhcuVar.zzb(zzbxtVar.zzg);
                if (zzbxx.zzb()) {
                    StringBuilder sb = new StringBuilder("Sending SB report\n  url: " + zzhcuVar.zzl() + "\n  clickUrl: " + zzhcuVar.zzk() + "\n  resources: \n");
                    for (zzhej zzhejVar : zzhcuVar.zzm()) {
                        sb.append("    [");
                        sb.append(zzhejVar.zzc());
                        sb.append("] ");
                        sb.append(zzhejVar.zzg());
                    }
                    zzbxx.zza(sb.toString());
                }
                o5.i iVarZzb = new com.google.android.gms.ads.internal.util.zzbo(zzbxtVar.zzh).zzb(1, zzbxtVar.zzi.zzb, null, ((zzhet) zzhcuVar.zzbn()).zzaV());
                if (zzbxx.zzb()) {
                    iVarZzb.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbxq
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = zzbxt.zzb;
                            zzbxx.zza("Pinged SB successfully.");
                        }
                    }, zzcad.zza);
                }
                iVarZzm = zzgdb.zzm(iVarZzb, new zzfut() { // from class: com.google.android.gms.internal.ads.zzbxr
                    public final Object apply(Object obj2) {
                        int i2 = zzbxt.zzb;
                        return null;
                    }
                }, zzcad.zzg);
            }
            return iVarZzm;
        } catch (JSONException e) {
            if (((Boolean) zzbfk.zza.zze()).booleanValue()) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to get SafeBrowsing metadata", e);
            }
            return zzgdb.zzg(new Exception("Safebrowsing report transmission failed."));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxy
    public final zzbxv zza() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbxy
    public final void zze(String str, Map map, int i) {
        synchronized (this.zzj) {
            if (i == 3) {
                this.zzm = true;
            }
            LinkedHashMap linkedHashMap = this.zze;
            if (linkedHashMap.containsKey(str)) {
                if (i == 3) {
                    ((zzhei) linkedHashMap.get(str)).zze(4);
                }
                return;
            }
            zzhei zzheiVarZzd = zzhej.zzd();
            int iZza = zzheh.zza(i);
            if (iZza != 0) {
                zzheiVarZzd.zze(iZza);
            }
            zzheiVarZzd.zzb(linkedHashMap.size());
            zzheiVarZzd.zzd(str);
            zzhdh zzhdhVarZzc = zzhdk.zzc();
            if (!this.zzk.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.zzk.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        zzhdf zzhdfVarZzc = zzhdg.zzc();
                        zzhdfVarZzc.zza(zzgxn.zzw(str2));
                        zzhdfVarZzc.zzb(zzgxn.zzw(str3));
                        zzhdhVarZzc.zza((zzhdg) zzhdfVarZzc.zzbn());
                    }
                }
            }
            zzheiVarZzd.zzc((zzhdk) zzhdhVarZzc.zzbn());
            linkedHashMap.put(str, zzheiVarZzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxy
    public final void zzf() {
        synchronized (this.zzj) {
            this.zze.keySet();
            o5.i iVarZzh = zzgdb.zzh(Collections.emptyMap());
            zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.internal.ads.zzbxo
                public final o5.i zza(Object obj) {
                    return zzbxt.zzb(this.zza, (Map) obj);
                }
            };
            zzgdm zzgdmVar = zzcad.zzg;
            o5.i iVarZzn = zzgdb.zzn(iVarZzh, zzgciVar, zzgdmVar);
            o5.i iVarZzo = zzgdb.zzo(iVarZzn, 10L, TimeUnit.SECONDS, zzcad.zzd);
            zzgdb.zzr(iVarZzn, new zzbxs(this, iVarZzo), zzgdmVar);
            zzc.add(iVarZzo);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxy
    public final void zzg(View view) {
        RuntimeException e;
        Bitmap bitmapCreateBitmap;
        if (this.zzi.zzc && !this.zzl) {
            com.google.android.gms.ads.internal.zzv.zzr();
            final Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e2) {
                        e = e2;
                        int i = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e3) {
                    e = e3;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzj("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e4) {
                        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("Fail to capture the webview", e4);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                zzbxx.zza("Failed to capture the webview bitmap.");
            } else {
                this.zzl = true;
                com.google.android.gms.ads.internal.util.zzs.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbxp
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzbxt.zzd(this.zza, bitmap);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxy
    public final void zzh(String str) {
        synchronized (this.zzj) {
            try {
                if (str == null) {
                    this.zzd.zzd();
                } else {
                    this.zzd.zze(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public zzbxt(Context context, VersionInfoParcel versionInfoParcel, zzbxv zzbxvVar, @Nullable String str, zzbxu zzbxuVar) {
        Preconditions.checkNotNull(zzbxvVar, "SafeBrowsing config is not present.");
        this.zzh = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zze = new LinkedHashMap();
        this.zzi = zzbxvVar;
        Iterator it = zzbxvVar.zze.iterator();
        while (it.hasNext()) {
            this.zzk.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.zzk.remove("cookie".toLowerCase(Locale.ENGLISH));
        zzhcu zzhcuVarZzc = zzhet.zzc();
        zzhcuVarZzc.zzn(9);
        if (str != null) {
            zzhcuVarZzc.zzj(str);
            zzhcuVarZzc.zzh(str);
        }
        zzhcv zzhcvVarZzc = zzhcw.zzc();
        String str2 = this.zzi.zza;
        if (str2 != null) {
            zzhcvVarZzc.zza(str2);
        }
        zzhcuVarZzc.zzg((zzhcw) zzhcvVarZzc.zzbn());
        zzhek zzhekVarZzc = zzhel.zzc();
        zzhekVarZzc.zzc(Wrappers.packageManager(this.zzh).isCallerInstantApp());
        String str3 = versionInfoParcel.afmaVersion;
        if (str3 != null) {
            zzhekVarZzc.zza(str3);
        }
        long apkVersion = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzh);
        if (apkVersion > 0) {
            zzhekVarZzc.zzb(apkVersion);
        }
        zzhcuVarZzc.zzf((zzhel) zzhekVarZzc.zzbn());
        this.zzd = zzhcuVarZzc;
    }

    public static /* synthetic */ void zzd(zzbxt zzbxtVar, Bitmap bitmap) {
        zzgxl zzgxlVarZzt = zzgxn.zzt();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, zzgxlVarZzt);
        synchronized (zzbxtVar.zzj) {
            zzhcu zzhcuVar = zzbxtVar.zzd;
            zzhec zzhecVarZzc = zzhee.zzc();
            zzhecVarZzc.zza(zzgxlVarZzt.zzb());
            zzhecVarZzc.zzb("image/png");
            zzhecVarZzc.zzc(2);
            zzhcuVar.zzi((zzhee) zzhecVarZzc.zzbn());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxy
    public final boolean zzi() {
        if (PlatformVersion.isAtLeastKitKat() && this.zzi.zzc && !this.zzl) {
            return true;
        }
        return false;
    }
}
