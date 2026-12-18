package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzbv;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzavs;
import com.google.android.gms.internal.ads.zzavt;
import com.google.android.gms.internal.ads.zzbct;
import com.google.android.gms.internal.ads.zzbdc;
import com.google.android.gms.internal.ads.zzbeh;
import com.google.android.gms.internal.ads.zzbev;
import com.google.android.gms.internal.ads.zzbfh;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzbug;
import com.google.android.gms.internal.ads.zzbyv;
import com.google.android.gms.internal.ads.zzbyx;
import com.google.android.gms.internal.ads.zzbzc;
import com.google.android.gms.internal.ads.zzcad;
import com.google.android.gms.internal.ads.zzcgz;
import com.google.android.gms.internal.ads.zzcuy;
import com.google.android.gms.internal.ads.zzdbn;
import com.google.android.gms.internal.ads.zzdnr;
import com.google.android.gms.internal.ads.zzdrk;
import com.google.android.gms.internal.ads.zzdsh;
import com.google.android.gms.internal.ads.zzfcm;
import com.google.android.gms.internal.ads.zzfcs;
import com.google.android.gms.internal.ads.zzfdn;
import com.google.android.gms.internal.ads.zzfha;
import com.google.android.gms.internal.ads.zzfhb;
import com.google.android.gms.internal.ads.zzfhm;
import com.google.android.gms.internal.ads.zzfhp;
import com.google.android.gms.internal.ads.zzfjq;
import com.google.android.gms.internal.ads.zzfut;
import com.google.android.gms.internal.ads.zzfvv;
import com.google.android.gms.internal.ads.zzgch;
import com.google.android.gms.internal.ads.zzgci;
import com.google.android.gms.internal.ads.zzgcs;
import com.google.android.gms.internal.ads.zzgdb;
import com.google.android.gms.internal.ads.zzgdm;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import o5.i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzau extends zzbyx {
    public static final List zza = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));
    public static final List zzb = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));
    public static final List zzc = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));
    public static final List zzd = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));
    public static final /* synthetic */ int zze = 0;
    private final List zzB;
    private final List zzC;
    private final List zzD;
    private final List zzE;
    private final zzbeh zzI;
    private final zzo zzJ;
    private final zzf zzK;
    private final zzcgz zzf;
    private Context zzg;
    private final zzavs zzh;
    private final zzfcs zzi;
    private final zzfdn zzj;
    private final zzgdm zzk;
    private final ScheduledExecutorService zzl;

    @Nullable
    private zzbug zzm;
    private final zzdsh zzp;
    private final zzfjq zzq;
    private final VersionInfoParcel zzy;
    private String zzz;
    private Point zzn = new Point();
    private Point zzo = new Point();
    private final AtomicInteger zzx = new AtomicInteger(0);
    private final AtomicBoolean zzF = new AtomicBoolean(false);
    private final AtomicBoolean zzG = new AtomicBoolean(false);
    private final AtomicInteger zzH = new AtomicInteger(0);
    private final boolean zzr = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhr)).booleanValue();
    private final boolean zzs = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhq)).booleanValue();
    private final boolean zzt = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzht)).booleanValue();
    private final boolean zzu = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhv)).booleanValue();
    private final String zzv = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhu);
    private final String zzw = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhw);
    private final String zzA = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhx);

    public static /* synthetic */ void zzH(zzau zzauVar, zzdnr[] zzdnrVarArr) {
        zzdnr zzdnrVar = zzdnrVarArr[0];
        if (zzdnrVar != null) {
            zzauVar.zzj.zzb(zzgdb.zzh(zzdnrVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x008c */
    public final zzac zzR(Context context, String str, String str2, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, int i, @Nullable String str3, Bundle bundle, @Nullable zzbzc zzbzcVar) {
        com.google.android.gms.ads.internal.client.zzr zzrVar2;
        byte b;
        zzfcm zzfcmVar = new zzfcm();
        if ("REWARDED".equals(str2)) {
            zzfcmVar.zzp().zza(2);
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            zzfcmVar.zzp().zza(3);
        }
        zzab zzabVarZzo = this.zzf.zzo();
        zzcuy zzcuyVar = new zzcuy();
        zzcuyVar.zzf(context);
        zzfcmVar.zzt(str == null ? "adUnitId" : str);
        zzfcmVar.zzH(zzmVar == null ? new com.google.android.gms.ads.internal.client.zzn().zza() : zzmVar);
        if (zzrVar == null) {
            switch (str2) {
                case "NATIVE":
                    b = 3;
                    break;
                case "APP_OPEN_AD":
                    b = 4;
                    break;
                case "REWARDED":
                    b = 1;
                    break;
                case "REWARDED_INTERSTITIAL":
                    b = 2;
                    break;
                case "BANNER":
                    b = 0;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                zzrVar2 = new com.google.android.gms.ads.internal.client.zzr(context, AdSize.BANNER);
            } else if (b == 1 || b == 2) {
                zzrVar2 = com.google.android.gms.ads.internal.client.zzr.zzd();
            } else if (b != 3) {
                zzrVar2 = b != 4 ? new com.google.android.gms.ads.internal.client.zzr() : com.google.android.gms.ads.internal.client.zzr.zzb();
            } else {
                zzrVar2 = com.google.android.gms.ads.internal.client.zzr.zzc();
            }
        } else {
            zzrVar2 = zzrVar;
        }
        zzfcmVar.zzs(zzrVar2);
        zzfcmVar.zzz(true);
        zzfcmVar.zzA(bundle);
        zzcuyVar.zzk(zzfcmVar.zzJ());
        zzcuyVar.zzi(i);
        zzabVarZzo.zza(zzcuyVar.zzl());
        zzax zzaxVar = new zzax();
        zzaxVar.zzb(str2);
        zzaxVar.zzc(str3);
        zzaxVar.zzd(zzbzcVar);
        zzabVarZzo.zzb(new zzaz(zzaxVar, null));
        new zzdbn();
        return zzabVarZzo.zzc();
    }

    private final i zzS(final String str) {
        final zzdnr[] zzdnrVarArr = new zzdnr[1];
        i iVarZza = this.zzj.zza();
        zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaf
            public final i zza(Object obj) {
                return zzau.zzx(this.zza, zzdnrVarArr, str, (zzdnr) obj);
            }
        };
        zzgdm zzgdmVar = this.zzk;
        i iVarZzn = zzgdb.zzn(iVarZza, zzgciVar, zzgdmVar);
        iVarZzn.addListener(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzag
            @Override // java.lang.Runnable
            public final void run() {
                zzau.zzH(this.zza, zzdnrVarArr);
            }
        }, zzgdmVar);
        return (zzgcs) zzgdb.zze((zzgcs) zzgdb.zzm((zzgcs) zzgdb.zzo(zzgcs.zzw(iVarZzn), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhP)).intValue(), TimeUnit.MILLISECONDS, this.zzl), new zzfut() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzam
            public final Object apply(Object obj) {
                List list = zzau.zza;
                return ((JSONObject) obj).optString("nas");
            }
        }, zzgdmVar), Exception.class, new zzfut() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzan
            public final Object apply(Object obj) {
                List list = zzau.zza;
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("", (Exception) obj);
                return null;
            }
        }, zzgdmVar);
    }

    public static /* synthetic */ i zzx(zzau zzauVar, zzdnr[] zzdnrVarArr, String str, zzdnr zzdnrVar) throws JSONException {
        zzdnrVarArr[0] = zzdnrVar;
        Context context = zzauVar.zzg;
        zzbug zzbugVar = zzauVar.zzm;
        Map map = zzbugVar.zzb;
        JSONObject jSONObjectZzd = zzbv.zzd(context, map, map, zzbugVar.zza, null);
        JSONObject jSONObjectZzh = zzbv.zzh(zzauVar.zzg, zzauVar.zzm.zza);
        JSONObject jSONObjectZzg = zzbv.zzg(zzauVar.zzm.zza);
        JSONObject jSONObjectZze = zzbv.zze(zzauVar.zzg, zzauVar.zzm.zza);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("asset_view_signal", jSONObjectZzd);
        jSONObject.put("ad_view_signal", jSONObjectZzh);
        jSONObject.put("scroll_view_signal", jSONObjectZzg);
        jSONObject.put("lock_screen_signal", jSONObjectZze);
        if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str)) {
            jSONObject.put("click_signal", zzbv.zzc(null, zzauVar.zzg, zzauVar.zzo, zzauVar.zzn));
        }
        return zzdnrVar.zzg(str, jSONObject);
    }

    public final void zzh(List list, IObjectWrapper iObjectWrapper, zzbud zzbudVar) {
        zzV(list, iObjectWrapper, zzbudVar, true);
    }

    public final void zzi(List list, IObjectWrapper iObjectWrapper, zzbud zzbudVar) {
        zzW(list, iObjectWrapper, zzbudVar, true);
    }

    public final void zzl(List list, IObjectWrapper iObjectWrapper, zzbud zzbudVar) {
        zzV(list, iObjectWrapper, zzbudVar, false);
    }

    public final void zzm(List list, IObjectWrapper iObjectWrapper, zzbud zzbudVar) {
        zzW(list, iObjectWrapper, zzbudVar, false);
    }

    public static /* synthetic */ ArrayList zzC(zzau zzauVar, List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (!zzauVar.zzQ(uri) || TextUtils.isEmpty(str)) {
                arrayList.add(uri);
            } else {
                arrayList.add(zzaa(uri, "nas", str));
            }
        }
        return arrayList;
    }

    public static /* synthetic */ ArrayList zzD(zzau zzauVar, List list, IObjectWrapper iObjectWrapper) throws Exception {
        zzavs zzavsVar = zzauVar.zzh;
        String strZzh = zzavsVar.zzc() != null ? zzavsVar.zzc().zzh(zzauVar.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), null) : "";
        if (TextUtils.isEmpty(strZzh)) {
            throw new Exception("Failed to get view signals.");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (zzauVar.zzQ(uri)) {
                arrayList.add(zzaa(uri, "ms", strZzh));
            } else {
                String strValueOf = String.valueOf(uri);
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Not a Google URL: ".concat(strValueOf));
                arrayList.add(uri);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Exception("Empty impression URLs result.");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzT() {
        if (((Boolean) zzbfh.zze.zze()).booleanValue()) {
            this.zzJ.zze();
        } else {
            zzgdb.zzr(((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlp)).booleanValue() ? zzgdb.zzk(new zzgch() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzad
                public final i zza() {
                    zzau zzauVar = this.zza;
                    return zzauVar.zzR(zzauVar.zzg, null, AdFormat.BANNER.name(), null, null, 0, null, new Bundle(), null).zzb();
                }
            }, zzcad.zza) : zzR(this.zzg, null, AdFormat.BANNER.name(), null, null, 0, null, new Bundle(), null).zzb(), new zzat(this), this.zzf.zzA());
        }
    }

    private final void zzU() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjO)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjR)).booleanValue()) {
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjV)).booleanValue() && this.zzF.getAndSet(true)) {
                return;
            }
            zzT();
        }
    }

    private final void zzV(List list, final IObjectWrapper iObjectWrapper, zzbud zzbudVar, boolean z) {
        i iVarZzb;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhO)).booleanValue()) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("The updating URL feature is not enabled.");
            try {
                zzbudVar.zze("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.zzh("", e);
                return;
            }
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (zzP((Uri) it.next())) {
                i2++;
            }
        }
        if (i2 > 1) {
            String strValueOf = String.valueOf(list);
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Multiple google urls found: ".concat(strValueOf));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final Uri uri = (Uri) it2.next();
            if (zzP(uri)) {
                zzgdm zzgdmVar = this.zzk;
                iVarZzb = zzgdmVar.zzb(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzah
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return zzau.zzn(this.zza, uri, iObjectWrapper);
                    }
                });
                if (zzY()) {
                    iVarZzb = zzgdb.zzn(iVarZzb, new zzgci() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzai
                        public final i zza(Object obj) {
                            zzau zzauVar = this.zza;
                            return zzgdb.zzm(zzauVar.zzS("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new zzfut() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaj
                                public final Object apply(Object obj2) {
                                    return zzau.zzd(zzauVar, uri, (String) obj2);
                                }
                            }, zzauVar.zzk);
                        }
                    }, zzgdmVar);
                } else {
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Asset view map is empty.");
                }
            } else {
                String strValueOf2 = String.valueOf(uri);
                int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Not a Google URL: ".concat(strValueOf2));
                iVarZzb = zzgdb.zzh(uri);
            }
            arrayList.add(iVarZzb);
        }
        zzgdb.zzr(zzgdb.zzd(arrayList), new zzas(this, zzbudVar, z), this.zzf.zzA());
    }

    private final void zzW(final List list, final IObjectWrapper iObjectWrapper, zzbud zzbudVar, boolean z) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhO)).booleanValue()) {
            try {
                zzbudVar.zze("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("", e);
                return;
            }
        }
        zzgdm zzgdmVar = this.zzk;
        i iVarZzb = zzgdmVar.zzb(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzao
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzau.zzD(this.zza, list, iObjectWrapper);
            }
        });
        if (zzY()) {
            iVarZzb = zzgdb.zzn(iVarZzb, new zzgci() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzap
                public final i zza(Object obj) {
                    zzau zzauVar = this.zza;
                    return zzgdb.zzm(zzauVar.zzS("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new zzfut() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzae
                        public final Object apply(Object obj2) {
                            return zzau.zzC(this.zza, list, (String) obj2);
                        }
                    }, zzauVar.zzk);
                }
            }, zzgdmVar);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Asset view map is empty.");
        }
        zzgdb.zzr(iVarZzb, new zzar(this, zzbudVar, z), this.zzf.zzA());
    }

    private final boolean zzY() {
        Map map;
        zzbug zzbugVar = this.zzm;
        return (zzbugVar == null || (map = zzbugVar.zzb) == null || map.isEmpty()) ? false : true;
    }

    private static final List zzZ(String str) {
        String[] strArrSplit = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (!zzfvv.zzd(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ Uri zzn(zzau zzauVar, Uri uri, IObjectWrapper iObjectWrapper) throws Exception {
        zzfcs zzfcsVar;
        try {
            uri = (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmk)).booleanValue() || (zzfcsVar = zzauVar.zzi) == null) ? zzauVar.zzh.zza(uri, zzauVar.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), null) : zzfcsVar.zza(uri, zzauVar.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), null);
        } catch (zzavt e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("", e);
        }
        if (uri.getQueryParameter("ms") != null) {
            return uri;
        }
        throw new Exception("Failed to append spam signals to click url.");
    }

    @VisibleForTesting
    public final boolean zzP(@NonNull Uri uri) {
        return zzX(uri, this.zzB, this.zzC);
    }

    @VisibleForTesting
    public final boolean zzQ(@NonNull Uri uri) {
        return zzX(uri, this.zzD, this.zzE);
    }

    public final IObjectWrapper zze(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, String str, IObjectWrapper iObjectWrapper3) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkb)).booleanValue()) {
            return ObjectWrapper.wrap(null);
        }
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        CustomTabsClient customTabsClient = (CustomTabsClient) ObjectWrapper.unwrap(iObjectWrapper2);
        CustomTabsCallback customTabsCallback = (CustomTabsCallback) ObjectWrapper.unwrap(iObjectWrapper3);
        zzbeh zzbehVar = this.zzI;
        zzbehVar.zzg(context, customTabsClient, str, customTabsCallback);
        if (((Boolean) zzbfh.zze.zze()).booleanValue()) {
            this.zzJ.zze();
        }
        if (((Boolean) zzbfh.zzc.zze()).booleanValue()) {
            this.zzK.zzb(null);
        }
        return ObjectWrapper.wrap(zzbehVar.zzb());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007d */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:28:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:29:0x00fd */
    public final void zzf(IObjectWrapper iObjectWrapper, final zzbzc zzbzcVar, @Nullable zzbyv zzbyvVar) {
        final int i;
        i iVarZzh;
        i iVarZzb;
        i iVarZzg;
        final Bundle bundle = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzco)).booleanValue()) {
            bundle.putLong(zzdrk.zza.zza(), zzbzcVar.zzd.zzz);
            bundle.putLong(zzdrk.zzb.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        this.zzg = context;
        zzfhb zzfhbVarZza = zzfha.zza(context, 22);
        zzfhbVarZza.zzi();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhH)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzm zzmVar = zzbzcVar.zzd;
            if (zzmVar.zzc.getBoolean("optimize_for_app_start", false) && Objects.equals(zzaa.zzc(zzmVar), "requester_type_8")) {
                i = zzbzcVar.zze == 2 ? 2 : 1;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        String str = zzbzcVar.zzb;
        if ("UNKNOWN".equals(str)) {
            List arrayList = new ArrayList();
            zzbct zzbctVar = zzbdc.zzhG;
            if (!((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).isEmpty()) {
                arrayList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).split(","));
            }
            if (arrayList.contains(zzaa.zzc(zzbzcVar.zzd))) {
                iVarZzg = zzgdb.zzg(new IllegalArgumentException("Unknown format is no longer supported."));
                iVarZzb = zzgdb.zzg(new IllegalArgumentException("Unknown format is no longer supported."));
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlp)).booleanValue()) {
                    zzgdm zzgdmVar = zzcad.zza;
                    iVarZzh = zzgdmVar.zzb(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzak
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            zzau zzauVar = this.zza;
                            zzbzc zzbzcVar2 = zzbzcVar;
                            return zzauVar.zzR(zzauVar.zzg, zzbzcVar2.zza, zzbzcVar2.zzb, zzbzcVar2.zzc, zzbzcVar2.zzd, i, zzbzcVar2.zzf, bundle, zzbzcVar2);
                        }
                    });
                    iVarZzb = zzgdb.zzn(iVarZzh, new zzgci() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzal
                        public final i zza(Object obj) {
                            return ((zzac) obj).zzb();
                        }
                    }, zzgdmVar);
                } else {
                    zzac zzacVarZzR = zzR(this.zzg, zzbzcVar.zza, str, zzbzcVar.zzc, zzbzcVar.zzd, i, zzbzcVar.zzf, bundle, zzbzcVar);
                    iVarZzh = zzgdb.zzh(zzacVarZzR);
                    iVarZzb = zzacVarZzR.zzb();
                }
                iVarZzg = iVarZzh;
            }
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlp)).booleanValue()) {
                zzgdm zzgdmVar2 = zzcad.zza;
                iVarZzh = zzgdmVar2.zzb(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzak
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        zzau zzauVar = this.zza;
                        zzbzc zzbzcVar2 = zzbzcVar;
                        return zzauVar.zzR(zzauVar.zzg, zzbzcVar2.zza, zzbzcVar2.zzb, zzbzcVar2.zzc, zzbzcVar2.zzd, i, zzbzcVar2.zzf, bundle, zzbzcVar2);
                    }
                });
                iVarZzb = zzgdb.zzn(iVarZzh, new zzgci() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzal
                    public final i zza(Object obj) {
                        return ((zzac) obj).zzb();
                    }
                }, zzgdmVar2);
            } else {
                zzac zzacVarZzR2 = zzR(this.zzg, zzbzcVar.zza, str, zzbzcVar.zzc, zzbzcVar.zzd, i, zzbzcVar.zzf, bundle, zzbzcVar);
                iVarZzh = zzgdb.zzh(zzacVarZzR2);
                iVarZzb = zzacVarZzR2.zzb();
            }
            iVarZzg = iVarZzh;
        }
        zzgdb.zzr(iVarZzb, new zzaq(this, iVarZzg, zzbzcVar, zzbyvVar, zzfhbVarZza), this.zzf.zzA());
    }

    public final void zzg(zzbug zzbugVar) {
        this.zzm = zzbugVar;
        this.zzj.zzc(1);
    }

    @SuppressLint({"AddJavascriptInterface"})
    public final void zzj(IObjectWrapper iObjectWrapper) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjN)).booleanValue()) {
            zzbct zzbctVar = zzbdc.zzhF;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue()) {
                zzU();
            }
            WebView webView = (WebView) ObjectWrapper.unwrap(iObjectWrapper);
            if (webView == null) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("The webView cannot be null.");
                return;
            }
            zzf zzfVar = this.zzK;
            zzj zzjVar = new zzj(webView, zzfVar, zzcad.zzf);
            AdMobNetworkBridge.onAddedJavascriptInterface(webView, new TaggingLibraryJsInterface(webView, this.zzh, this.zzp, this.zzq, this.zzi, this.zzJ, zzfVar, zzjVar), "gmaSdk");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjX)).booleanValue()) {
                com.google.android.gms.ads.internal.zzv.zzp().zzs();
            }
            if (((Boolean) zzbfh.zzc.zze()).booleanValue()) {
                zzfVar.zzb(webView);
                if (((Boolean) zzbfh.zzd.zze()).booleanValue()) {
                    zzcad.zzd.scheduleWithFixedDelay(new zzi(zzjVar), 0L, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjY)).intValue(), TimeUnit.MILLISECONDS);
                }
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue()) {
                zzU();
            }
        }
    }

    public final void zzk(IObjectWrapper iObjectWrapper) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhO)).booleanValue()) {
            MotionEvent motionEvent = (MotionEvent) ObjectWrapper.unwrap(iObjectWrapper);
            zzbug zzbugVar = this.zzm;
            this.zzn = zzbv.zza(motionEvent, zzbugVar == null ? null : zzbugVar.zza);
            if (motionEvent.getAction() == 0) {
                this.zzo = this.zzn;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            Point point = this.zzn;
            motionEventObtain.setLocation(point.x, point.y);
            this.zzh.zzd(motionEventObtain);
            motionEventObtain.recycle();
        }
    }

    public zzau(zzcgz zzcgzVar, Context context, zzavs zzavsVar, zzfdn zzfdnVar, zzgdm zzgdmVar, ScheduledExecutorService scheduledExecutorService, zzdsh zzdshVar, zzfjq zzfjqVar, VersionInfoParcel versionInfoParcel, zzbeh zzbehVar, zzfcs zzfcsVar, zzo zzoVar, zzf zzfVar) {
        List listZzZ;
        this.zzf = zzcgzVar;
        this.zzg = context;
        this.zzh = zzavsVar;
        this.zzi = zzfcsVar;
        this.zzj = zzfdnVar;
        this.zzk = zzgdmVar;
        this.zzl = scheduledExecutorService;
        this.zzp = zzdshVar;
        this.zzq = zzfjqVar;
        this.zzy = versionInfoParcel;
        this.zzI = zzbehVar;
        this.zzJ = zzoVar;
        this.zzK = zzfVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhy)).booleanValue()) {
            this.zzB = zzZ((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhz));
            this.zzC = zzZ((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhA));
            this.zzD = zzZ((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhB));
            listZzZ = zzZ((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhC));
        } else {
            this.zzB = zza;
            this.zzC = zzb;
            this.zzD = zzc;
            listZzZ = zzd;
        }
        this.zzE = listZzZ;
    }

    public static /* bridge */ /* synthetic */ void zzJ(zzau zzauVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (zzauVar.zzP((Uri) it.next())) {
                zzauVar.zzx.getAndIncrement();
                return;
            }
        }
    }

    private static boolean zzX(@NonNull Uri uri, List list, List list2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && path != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.contains((String) it.next())) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (host.endsWith((String) it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri zzaa(Uri uri, String str, String str2) {
        String string = uri.toString();
        int iIndexOf = string.indexOf("&adurl=");
        if (iIndexOf == -1) {
            iIndexOf = string.indexOf("?adurl=");
        }
        if (iIndexOf != -1) {
            int i = iIndexOf + 1;
            return Uri.parse(string.substring(0, i) + str + "=" + str2 + "&" + string.substring(i));
        }
        return uri.buildUpon().appendQueryParameter(str, str2).build();
    }

    public static /* synthetic */ Uri zzd(zzau zzauVar, Uri uri, String str) {
        if (!TextUtils.isEmpty(str)) {
            return zzaa(uri, "nas", str);
        }
        return uri;
    }

    public static /* bridge */ /* synthetic */ zzfhm zzs(i iVar, zzbzc zzbzcVar) {
        String str;
        if (!zzfhp.zza() || !((Boolean) zzbev.zze.zze()).booleanValue()) {
            return null;
        }
        try {
            zzfhm zzfhmVarZza = ((zzac) zzgdb.zzp(iVar)).zza();
            zzfhmVarZza.zzd(new ArrayList(Collections.singletonList(zzbzcVar.zzb)));
            com.google.android.gms.ads.internal.client.zzm zzmVar = zzbzcVar.zzd;
            if (zzmVar == null) {
                str = "";
            } else {
                str = zzmVar.zzp;
            }
            zzfhmVarZza.zzb(str);
            zzfhmVarZza.zzf(zzmVar.zzm);
            return zzfhmVarZza;
        } catch (ExecutionException e) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "SignalGeneratorImpl.getConfiguredCriticalUserJourney");
            return null;
        }
    }
}
