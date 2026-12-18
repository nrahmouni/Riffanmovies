package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@VisibleForTesting(otherwise = 3)
public class zzcfm extends WebViewClient implements zzcgw {
    public static final /* synthetic */ int zzb = 0;

    @Nullable
    private zzdsc zzA;
    private boolean zzB;
    private boolean zzC;
    private int zzD;
    private boolean zzE;

    @Nullable
    private final zzecd zzG;
    private View.OnAttachStateChangeListener zzH;

    @Nullable
    public zzbxy zza;
    private final zzcfe zzc;

    @Nullable
    private final zzbca zzd;
    private com.google.android.gms.ads.internal.client.zza zzg;
    private com.google.android.gms.ads.internal.overlay.zzr zzh;
    private zzcgu zzi;
    private zzcgv zzj;
    private zzbit zzk;
    private zzbiv zzl;
    private zzddw zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private com.google.android.gms.ads.internal.overlay.zzad zzw;

    @Nullable
    private zzbsr zzx;
    private com.google.android.gms.ads.internal.zzb zzy;
    private final HashMap zze = new HashMap();
    private final Object zzf = new Object();
    private int zzp = 0;
    private String zzq = "";
    private String zzr = "";
    private zzbsm zzz = null;
    private final HashSet zzF = new HashSet(Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfR)).split(",")));

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcfm;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded("com.google.ads", webView, str);
        safedk_zzcfm_onLoadResource_91c8de1b5d65b1cda6ae287aea2be8f5(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Logger.d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcfm;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.google.ads", webView, str);
        safedk_zzcfm_onPageFinished_d83f58630961b0cb7aab836f2d691a61(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.zzo = true;
        this.zzp = i;
        this.zzq = str;
        this.zzr = str2;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.google.ads", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcfm;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse("com.google.ads", webView, str, safedk_zzcfm_shouldInterceptRequest_78ee515423ee1836cead246e56be18e9(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcfm;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_zzcfm_shouldOverrideUrlLoading_caa4f3c165a8c585818197a3d76fb36c = safedk_zzcfm_shouldOverrideUrlLoading_caa4f3c165a8c585818197a3d76fb36c(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.google.ads", webView, str, zSafedk_zzcfm_shouldOverrideUrlLoading_caa4f3c165a8c585818197a3d76fb36c);
        return zSafedk_zzcfm_shouldOverrideUrlLoading_caa4f3c165a8c585818197a3d76fb36c;
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzC(zzcgu zzcguVar) {
        this.zzi = zzcguVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzD(@Nullable com.google.android.gms.ads.internal.zzb zzbVar) {
        this.zzy = zzbVar;
    }

    public final void zzF(boolean z) {
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzK(zzcgv zzcgvVar) {
        this.zzj = zzcgvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzL(zzbxy zzbxyVar) {
        this.zza = zzbxyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzX(@Nullable com.google.android.gms.ads.internal.client.zza zzaVar, @Nullable zzbit zzbitVar, @Nullable com.google.android.gms.ads.internal.overlay.zzr zzrVar, @Nullable zzbiv zzbivVar, @Nullable com.google.android.gms.ads.internal.overlay.zzad zzadVar, boolean z, @Nullable zzbkg zzbkgVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzbst zzbstVar, @Nullable zzbxy zzbxyVar, @Nullable zzebs zzebsVar, @Nullable zzfjq zzfjqVar, @Nullable zzdsc zzdscVar, @Nullable zzbkx zzbkxVar, @Nullable zzddw zzddwVar, @Nullable zzbkw zzbkwVar, @Nullable zzbkq zzbkqVar, @Nullable zzbke zzbkeVar, @Nullable zzcml zzcmlVar) {
        com.google.android.gms.ads.internal.zzb zzbVar2 = zzbVar == null ? new com.google.android.gms.ads.internal.zzb(this.zzc.getContext(), zzbxyVar, null) : zzbVar;
        zzcfe zzcfeVar = this.zzc;
        this.zzz = new zzbsm(zzcfeVar, zzbstVar);
        this.zza = zzbxyVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbd)).booleanValue()) {
            zzB("/adMetadata", new zzbis(zzbitVar));
        }
        if (zzbivVar != null) {
            zzB("/appEvent", new zzbiu(zzbivVar));
        }
        zzB("/backButton", zzbkc.zzj);
        zzB("/refresh", zzbkc.zzk);
        zzB("/canOpenApp", zzbkc.zzb);
        zzB("/canOpenURLs", zzbkc.zza);
        zzB("/canOpenIntents", zzbkc.zzc);
        zzB("/close", zzbkc.zzd);
        zzB("/customClose", zzbkc.zze);
        zzB("/instrument", zzbkc.zzn);
        zzB("/delayPageLoaded", zzbkc.zzp);
        zzB("/delayPageClosed", zzbkc.zzq);
        zzB("/getLocationInfo", zzbkc.zzr);
        zzB("/log", zzbkc.zzg);
        zzB("/mraid", new zzbkk(zzbVar2, this.zzz, zzbstVar));
        zzbsr zzbsrVar = this.zzx;
        if (zzbsrVar != null) {
            zzB("/mraidLoaded", zzbsrVar);
        }
        com.google.android.gms.ads.internal.zzb zzbVar3 = zzbVar2;
        zzB("/open", new zzbkp(zzbVar2, this.zzz, zzebsVar, zzdscVar, zzcmlVar));
        zzB("/precache", new zzcdm());
        zzB("/touch", zzbkc.zzi);
        zzB("/video", zzbkc.zzl);
        zzB("/videoMeta", zzbkc.zzm);
        if (zzebsVar == null || zzfjqVar == null) {
            zzB("/click", new zzbjb(zzddwVar, zzcmlVar));
            zzB("/httpTrack", zzbkc.zzf);
        } else {
            zzB("/click", new zzfcw(zzddwVar, zzcmlVar, zzfjqVar, zzebsVar));
            zzB("/httpTrack", new zzfcx(zzfjqVar, zzebsVar));
        }
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(zzcfeVar.getContext())) {
            Map map = new HashMap();
            if (zzcfeVar.zzD() != null) {
                map = zzcfeVar.zzD().zzaw;
            }
            zzB("/logScionEvent", new zzbkj(zzcfeVar.getContext(), map));
        }
        if (zzbkgVar != null) {
            zzB("/setInterstitialProperties", new zzbkf(zzbkgVar));
        }
        if (zzbkxVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjg)).booleanValue()) {
                zzB("/inspectorNetworkExtras", zzbkxVar);
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjz)).booleanValue() && zzbkwVar != null) {
            zzB("/shareSheet", zzbkwVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjE)).booleanValue() && zzbkqVar != null) {
            zzB("/inspectorOutOfContextTest", zzbkqVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjI)).booleanValue() && zzbkeVar != null) {
            zzB("/inspectorStorage", zzbkeVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlL)).booleanValue()) {
            zzB("/bindPlayStoreOverlay", zzbkc.zzu);
            zzB("/presentPlayStoreOverlay", zzbkc.zzv);
            zzB("/expandPlayStoreOverlay", zzbkc.zzw);
            zzB("/collapsePlayStoreOverlay", zzbkc.zzx);
            zzB("/closePlayStoreOverlay", zzbkc.zzy);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdz)).booleanValue()) {
            zzB("/setPAIDPersonalizationEnabled", zzbkc.zzA);
            zzB("/resetPAID", zzbkc.zzz);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmf)).booleanValue() && zzcfeVar.zzD() != null && zzcfeVar.zzD().zzar) {
            zzB("/writeToLocalStorage", zzbkc.zzB);
            zzB("/clearLocalStorageKeys", zzbkc.zzC);
        }
        this.zzg = zzaVar;
        this.zzh = zzrVar;
        this.zzk = zzbitVar;
        this.zzl = zzbivVar;
        this.zzw = zzadVar;
        this.zzy = zzbVar3;
        this.zzm = zzddwVar;
        this.zzA = zzdscVar;
        this.zzn = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final com.google.android.gms.ads.internal.zzb zzd() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final zzdsc zze() {
        return this.zzA;
    }

    public final void zzm(boolean z) {
        this.zzE = z;
    }

    @Nullable
    private static WebResourceResponse zzY() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaW)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    @Nullable
    private final WebResourceResponse zzZ(String str, Map map) throws IOException {
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i = 0;
            while (true) {
                i++;
                if (i > 20) {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
                int i2 = zzfqr.zzb;
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(10000);
                uRLConnectionOpenConnection.setReadTimeout(10000);
                for (Map.Entry entry : map.entrySet()) {
                    uRLConnectionOpenConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                com.google.android.gms.ads.internal.util.zzs zzsVarZzr = com.google.android.gms.ads.internal.zzv.zzr();
                zzcfe zzcfeVar = this.zzc;
                zzsVarZzr.zzg(zzcfeVar.getContext(), zzcfeVar.zzm().afmaVersion, false, httpURLConnection, false, 60000);
                WebResourceResponse webResourceResponseZzb = null;
                com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                zzlVar.zzc(httpURLConnection, null);
                int iHttpUrlConnectionGetResponseCode = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                zzlVar.zze(httpURLConnection, iHttpUrlConnectionGetResponseCode);
                if (iHttpUrlConnectionGetResponseCode < 300 || iHttpUrlConnectionGetResponseCode >= 400) {
                    com.google.android.gms.ads.internal.zzv.zzr();
                    com.google.android.gms.ads.internal.zzv.zzr();
                    String contentType = httpURLConnection.getContentType();
                    String strTrim = "";
                    String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
                    com.google.android.gms.ads.internal.zzv.zzr();
                    String contentType2 = httpURLConnection.getContentType();
                    if (!TextUtils.isEmpty(contentType2)) {
                        String[] strArrSplit = contentType2.split(";");
                        if (strArrSplit.length != 1) {
                            for (int i3 = 1; i3 < strArrSplit.length; i3++) {
                                if (strArrSplit[i3].trim().startsWith("charset")) {
                                    String[] strArrSplit2 = strArrSplit[i3].trim().split("=");
                                    if (strArrSplit2.length > 1) {
                                        strTrim = strArrSplit2[1].trim();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    String str2 = strTrim;
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    HashMap map2 = new HashMap(headerFields.size());
                    for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                        if (entry2.getKey() != null && entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                            map2.put(entry2.getKey(), entry2.getValue().get(0));
                        }
                    }
                    webResourceResponseZzb = com.google.android.gms.ads.internal.zzv.zzs().zzb(strTrim2, str2, AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection), httpURLConnection.getResponseMessage(), map2, AdMobNetworkBridge.urlConnectionGetInputStream(httpURLConnection));
                } else {
                    String headerField = httpURLConnection.getHeaderField("Location");
                    if (headerField == null) {
                        throw new IOException("Missing Location header in redirect");
                    }
                    if (!headerField.startsWith("tel:")) {
                        URL url2 = new URL(url, headerField);
                        String protocol = url2.getProtocol();
                        if (protocol == null) {
                            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzj("Protocol is null");
                            webResourceResponseZzb = zzY();
                        } else if (protocol.equals("http") || protocol.equals("https")) {
                            String str3 = "Redirecting to " + headerField;
                            int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zze(str3);
                            AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            url = url2;
                        } else {
                            int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzj("Unsupported scheme: " + protocol);
                            webResourceResponseZzb = zzY();
                        }
                    }
                }
                TrafficStats.clearThreadStatsTag();
                return webResourceResponseZzb;
            }
        } catch (Throwable th) {
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    private final void zzab() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.zzH;
        if (onAttachStateChangeListener == null) {
            return;
        }
        ((View) this.zzc).removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    private static final boolean zzae(boolean z, zzcfe zzcfeVar) {
        return (!z || zzcfeVar.zzO().zzi() || zzcfeVar.zzU().equals("interstitial_mb")) ? false : true;
    }

    public static /* synthetic */ void zzh(zzcfm zzcfmVar) {
        zzcfe zzcfeVar = zzcfmVar.zzc;
        zzcfeVar.zzad();
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = zzcfeVar.zzL();
        if (zzmVarZzL != null) {
            zzmVarZzL.zzz();
        }
    }

    public final void onAdClicked() {
        com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
        if (zzaVar != null) {
            zzaVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.zzc.zzaD(renderProcessGoneDetail.didCrash(), renderProcessGoneDetail.rendererPriorityAtExit());
    }

    public void safedk_zzcfm_onPageFinished_d83f58630961b0cb7aab836f2d691a61(WebView p0, String p1) {
        synchronized (this.zzf) {
            zzcfe zzcfeVar = this.zzc;
            if (zzcfeVar.zzaE()) {
                com.google.android.gms.ads.internal.util.zze.zza("Blank page loaded, 1...");
                zzcfeVar.zzX();
                return;
            }
            this.zzB = true;
            zzcgv zzcgvVar = this.zzj;
            if (zzcgvVar != null) {
                zzcgvVar.zza();
                this.zzj = null;
            }
            zzk();
            zzcfe zzcfeVar2 = this.zzc;
            if (zzcfeVar2.zzL() != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmg)).booleanValue()) {
                    zzcfeVar2.zzL().zzG(p1);
                }
            }
        }
    }

    public final void zzA(boolean z, int i, String str, boolean z2, boolean z3) {
        zzcfe zzcfeVar = this.zzc;
        boolean zZzaF = zzcfeVar.zzaF();
        boolean zZzae = zzae(zZzaF, zzcfeVar);
        boolean z4 = true;
        if (!zZzae && z2) {
            z4 = false;
        }
        zzy(new AdOverlayInfoParcel(zZzae ? null : this.zzg, zZzaF ? null : new zzcfl(zzcfeVar, this.zzh), this.zzk, this.zzl, this.zzw, zzcfeVar, z, i, str, zzcfeVar.zzm(), z4 ? null : this.zzm, zzad(zzcfeVar) ? this.zzG : null, z3));
    }

    public final void zzB(String str, zzbkd zzbkdVar) {
        synchronized (this.zzf) {
            HashMap map = this.zze;
            List copyOnWriteArrayList = (List) map.get(str);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                map.put(str, copyOnWriteArrayList);
            }
            copyOnWriteArrayList.add(zzbkdVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzE(int i, int i2) {
        zzbsm zzbsmVar = this.zzz;
        if (zzbsmVar != null) {
            zzbsmVar.zze(i, i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzG(boolean z) {
        synchronized (this.zzf) {
            this.zzu = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzH(boolean z) {
        synchronized (this.zzf) {
            this.zzv = z;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzI() {
        synchronized (this.zzf) {
            this.zzn = false;
            this.zzs = true;
            zzcad.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfg
                @Override // java.lang.Runnable
                public final void run() {
                    zzcfm.zzh(this.zza);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzJ(boolean z) {
        synchronized (this.zzf) {
            this.zzt = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzM(zzcml zzcmlVar, @Nullable zzebs zzebsVar, @Nullable zzfjq zzfjqVar) {
        zzQ("/click");
        if (zzebsVar != null && zzfjqVar != null) {
            zzB("/click", new zzfcw(this.zzm, zzcmlVar, zzfjqVar, zzebsVar));
            return;
        }
        zzddw zzddwVar = this.zzm;
        zzbkd zzbkdVar = zzbkc.zza;
        zzB("/click", new zzbjb(zzddwVar, zzcmlVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzN(zzcml zzcmlVar) {
        zzQ("/click");
        zzddw zzddwVar = this.zzm;
        zzbkd zzbkdVar = zzbkc.zza;
        zzB("/click", new zzbjb(zzddwVar, zzcmlVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzO(zzcml zzcmlVar, @Nullable zzebs zzebsVar, @Nullable zzdsc zzdscVar) {
        zzQ("/open");
        zzB("/open", new zzbkp(this.zzy, this.zzz, zzebsVar, zzdscVar, zzcmlVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzP(zzfbt zzfbtVar) {
        zzcfe zzcfeVar = this.zzc;
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(zzcfeVar.getContext())) {
            zzQ("/logScionEvent");
            new HashMap();
            zzB("/logScionEvent", new zzbkj(zzcfeVar.getContext(), zzfbtVar.zzaw));
        }
    }

    public final void zzQ(String str) {
        synchronized (this.zzf) {
            List list = (List) this.zze.get(str);
            if (list == null) {
                return;
            }
            list.clear();
        }
    }

    public final void zzR(String str, zzbkd zzbkdVar) {
        synchronized (this.zzf) {
            List list = (List) this.zze.get(str);
            if (list == null) {
                return;
            }
            list.remove(zzbkdVar);
        }
    }

    public final void zzS(String str, Predicate predicate) {
        synchronized (this.zzf) {
            List<zzbkd> list = (List) this.zze.get(str);
            if (list == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (zzbkd zzbkdVar : list) {
                if (predicate.apply(zzbkdVar)) {
                    arrayList.add(zzbkdVar);
                }
            }
            list.removeAll(arrayList);
        }
    }

    public final boolean zzT() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzu;
        }
        return z;
    }

    public final boolean zzU() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzv;
        }
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final boolean zzV() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzs;
        }
        return z;
    }

    public final boolean zzW() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzt;
        }
        return z;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zza() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzb() {
        synchronized (this.zzf) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0095 */
    /* JADX WARN: Code duplicated, block: B:73:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:88:0x0294 */
    /* JADX WARN: Code duplicated, block: B:92:0x02a9 */
    /* JADX WARN: Code duplicated, block: B:96:0x02bc */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5 */
    @Nullable
    public final WebResourceResponse zzc(String str, Map map) {
        int i;
        InputStream inputStreamZza;
        InputStream inputStreamZzc;
        Long l;
        Throwable th;
        Throwable e;
        final boolean z;
        InterruptedException e2;
        final boolean z2;
        String str2;
        String str3 = "AdWebViewClient.interceptRequest.gcache";
        try {
            Map map2 = new HashMap();
            zzcfe zzcfeVar = this.zzc;
            if (zzcfeVar.zzD() != null) {
                map2 = zzcfeVar.zzD().zzaw;
            }
            String strZzc = zzbyo.zzc(str, zzcfeVar.getContext(), this.zzE, map2);
            if (!strZzc.equals(str)) {
                return zzZ(strZzc, map);
            }
            Parcelable.Creator creator = zzbbm.CREATOR;
            zzbbm zzbbmVarZza = zzbbm.zza(Uri.parse(str));
            if (zzbbmVarZza != null) {
                HashMap map3 = new HashMap();
                map3.put("Access-Control-Allow-Origin", "*");
                Uri uri = Uri.parse(str);
                if (uri.getQueryParameterNames().contains("range")) {
                    List listZzf = zzfvt.zzb(zzfup.zzc('-')).zzf(uri.getQueryParameter("range"));
                    if (listZzf.size() == 2) {
                        int i2 = Integer.parseInt((String) listZzf.get(0));
                        int i3 = Integer.parseInt((String) listZzf.get(1)) + 1;
                        if (i2 > 0) {
                            zzbbmVarZza.zzh = i2;
                        }
                        i = i3 - i2;
                    } else {
                        i = -1;
                    }
                } else {
                    i = -1;
                }
                final boolean z3 = "X-Afma-Gcache-CachedBytes";
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzey)).booleanValue()) {
                    zzbbmVarZza.zzi = zzfvv.zzc(zzcfeVar.zzr());
                    zzbbmVarZza.zzj = zzcfeVar.zzf();
                    if (zzbbmVarZza.zzg) {
                        l = (Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeA);
                    } else {
                        l = (Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzez);
                    }
                    try {
                        long jLongValue = l.longValue();
                        long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
                        com.google.android.gms.ads.internal.zzv.zzd();
                        Future futureZza = zzbbx.zza(zzcfeVar.getContext(), zzbbmVarZza);
                        try {
                            zzbby zzbbyVar = (zzbby) futureZza.get(jLongValue, TimeUnit.MILLISECONDS);
                            try {
                                try {
                                    map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(zzbbyVar.zzd()));
                                    map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzbbyVar.zzf()));
                                    map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzbbyVar.zze()));
                                    map3.put("X-Afma-Gcache-CachedBytes", Long.toString(zzbbyVar.zza()));
                                    inputStreamZzc = zzbbyVar.zzc();
                                    if (i != -1) {
                                        try {
                                            inputStreamZzc = zzgav.zza(inputStreamZzc, i);
                                        } catch (InterruptedException e3) {
                                            e2 = e3;
                                            z2 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeD)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureZza.cancel(true);
                                            Thread.currentThread().interrupt();
                                            final long jElapsedRealtime2 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime;
                                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    this.zza.zzc.zzv(z2, jElapsedRealtime2);
                                                }
                                            });
                                            str2 = "Cache connection took " + jElapsedRealtime2 + "ms";
                                        } catch (ExecutionException e4) {
                                            e = e4;
                                            z = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeD)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, str3);
                                            }
                                            futureZza.cancel(true);
                                            final long jElapsedRealtime3 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime;
                                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    this.zza.zzc.zzv(z, jElapsedRealtime3);
                                                }
                                            });
                                            str2 = "Cache connection took " + jElapsedRealtime3 + "ms";
                                        } catch (TimeoutException e5) {
                                            e = e5;
                                            z = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeD)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, str3);
                                            }
                                            futureZza.cancel(true);
                                            final long jElapsedRealtime4 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime;
                                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    this.zza.zzc.zzv(z, jElapsedRealtime4);
                                                }
                                            });
                                            str2 = "Cache connection took " + jElapsedRealtime4 + "ms";
                                        }
                                    }
                                    final long jElapsedRealtime5 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime;
                                    final boolean z4 = true;
                                    com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.zza.zzc.zzv(z4, jElapsedRealtime5);
                                        }
                                    });
                                    str2 = "Cache connection took " + jElapsedRealtime5 + "ms";
                                } catch (Throwable th2) {
                                    th = th2;
                                    z3 = 1;
                                    final long jElapsedRealtime6 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime;
                                    com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.zza.zzc.zzv(z3, jElapsedRealtime6);
                                        }
                                    });
                                    com.google.android.gms.ads.internal.util.zze.zza("Cache connection took " + jElapsedRealtime6 + "ms");
                                    throw th;
                                }
                            } catch (InterruptedException e6) {
                                e2 = e6;
                                inputStreamZzc = null;
                            } catch (ExecutionException e7) {
                                e = e7;
                                inputStreamZzc = null;
                                z = true;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeD)).booleanValue()) {
                                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e, str3);
                                }
                                futureZza.cancel(true);
                                final long jElapsedRealtime7 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime;
                                com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.zza.zzc.zzv(z, jElapsedRealtime7);
                                    }
                                });
                                str2 = "Cache connection took " + jElapsedRealtime7 + "ms";
                                com.google.android.gms.ads.internal.util.zze.zza(str2);
                                inputStreamZza = inputStreamZzc;
                                if (inputStreamZza != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                                }
                                if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
                                    return null;
                                }
                                return null;
                            } catch (TimeoutException e8) {
                                e = e8;
                                inputStreamZzc = null;
                                z = true;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeD)).booleanValue()) {
                                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e, str3);
                                }
                                futureZza.cancel(true);
                                final long jElapsedRealtime8 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime;
                                com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.zza.zzc.zzv(z, jElapsedRealtime8);
                                    }
                                });
                                str2 = "Cache connection took " + jElapsedRealtime8 + "ms";
                                com.google.android.gms.ads.internal.util.zze.zza(str2);
                                inputStreamZza = inputStreamZzc;
                                if (inputStreamZza != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                                }
                                if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
                                    return null;
                                }
                                return null;
                            }
                        } catch (InterruptedException e9) {
                            e2 = e9;
                            inputStreamZzc = null;
                            z2 = false;
                        } catch (ExecutionException e10) {
                            e = e10;
                            str3 = "AdWebViewClient.interceptRequest.gcache";
                            inputStreamZzc = null;
                            z = false;
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeD)).booleanValue()) {
                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, str3);
                            }
                            futureZza.cancel(true);
                            final long jElapsedRealtime9 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime;
                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.zza.zzc.zzv(z, jElapsedRealtime9);
                                }
                            });
                            str2 = "Cache connection took " + jElapsedRealtime9 + "ms";
                            com.google.android.gms.ads.internal.util.zze.zza(str2);
                            inputStreamZza = inputStreamZzc;
                            if (inputStreamZza != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                            }
                            if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
                                return null;
                            }
                            return null;
                        } catch (TimeoutException e11) {
                            e = e11;
                            str3 = "AdWebViewClient.interceptRequest.gcache";
                            inputStreamZzc = null;
                            z = false;
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeD)).booleanValue()) {
                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, str3);
                            }
                            futureZza.cancel(true);
                            final long jElapsedRealtime10 = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime;
                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfi
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.zza.zzc.zzv(z, jElapsedRealtime10);
                                }
                            });
                            str2 = "Cache connection took " + jElapsedRealtime10 + "ms";
                            com.google.android.gms.ads.internal.util.zze.zza(str2);
                            inputStreamZza = inputStreamZzc;
                            if (inputStreamZza != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                            }
                            if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
                                return null;
                            }
                            return null;
                        } catch (Throwable th3) {
                            th = th3;
                            z3 = 0;
                        }
                        com.google.android.gms.ads.internal.util.zze.zza(str2);
                        inputStreamZza = inputStreamZzc;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } else {
                    zzbbj zzbbjVarZzb = com.google.android.gms.ads.internal.zzv.zzc().zzb(zzbbmVarZza);
                    if (zzbbjVarZzb == null || !zzbbjVarZzb.zze()) {
                        inputStreamZza = null;
                    } else {
                        map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(zzbbjVarZzb.zzd()));
                        map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzbbjVarZzb.zzg()));
                        map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzbbjVarZzb.zzf()));
                        map3.put("X-Afma-Gcache-CachedBytes", Long.toString(zzbbjVarZzb.zza()));
                        inputStreamZzc = zzbbjVarZzb.zzc();
                        if (i != -1) {
                            inputStreamZza = zzgav.zza(inputStreamZzc, i);
                        } else {
                            inputStreamZza = inputStreamZzc;
                        }
                    }
                }
                if (inputStreamZza != null) {
                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                }
            }
            if (com.google.android.gms.ads.internal.util.client.zzl.zzk() || !((Boolean) zzbey.zzb.zze()).booleanValue()) {
                return null;
            }
            return zzZ(str, map);
        } catch (Exception | NoClassDefFoundError e12) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e12, "AdWebViewClient.interceptRequest");
            return zzY();
        }
    }

    public final void zzdf() {
        zzddw zzddwVar = this.zzm;
        if (zzddwVar != null) {
            zzddwVar.zzdf();
        }
    }

    public final void zzk() {
        if (this.zzi != null && ((this.zzB && this.zzD <= 0) || this.zzC || this.zzo)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzca)).booleanValue()) {
                zzcfe zzcfeVar = this.zzc;
                if (zzcfeVar.zzl() != null) {
                    zzbdj.zza(zzcfeVar.zzl().zza(), zzcfeVar.zzk(), new String[]{"awfllc"});
                }
            }
            zzcgu zzcguVar = this.zzi;
            boolean z = false;
            if (!this.zzC && !this.zzo) {
                z = true;
            }
            zzcguVar.zza(z, this.zzp, this.zzq, this.zzr);
            this.zzi = null;
        }
        this.zzc.zzaf();
    }

    public final void zzl() {
        zzbxy zzbxyVar = this.zza;
        if (zzbxyVar != null) {
            zzbxyVar.zzf();
            this.zza = null;
        }
        zzab();
        synchronized (this.zzf) {
            this.zze.clear();
            this.zzg = null;
            this.zzh = null;
            this.zzi = null;
            this.zzj = null;
            this.zzk = null;
            this.zzl = null;
            this.zzn = false;
            this.zzs = false;
            this.zzt = false;
            this.zzu = false;
            this.zzw = null;
            this.zzy = null;
            this.zzx = null;
            zzbsm zzbsmVar = this.zzz;
            if (zzbsmVar != null) {
                zzbsmVar.zzb(true);
                this.zzz = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzo() {
        zzbca zzbcaVar = this.zzd;
        if (zzbcaVar != null) {
            zzbcaVar.zzc(10005);
        }
        this.zzC = true;
        this.zzp = 10004;
        this.zzq = "Page loaded delay cancel.";
        zzk();
        this.zzc.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzp() {
        synchronized (this.zzf) {
        }
        this.zzD++;
        zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzq() {
        this.zzD--;
        zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzr(int i, int i2, boolean z) {
        zzbsr zzbsrVar = this.zzx;
        if (zzbsrVar != null) {
            zzbsrVar.zzb(i, i2);
        }
        zzbsm zzbsmVar = this.zzz;
        if (zzbsmVar != null) {
            zzbsmVar.zzd(i, i2, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzs() {
        zzbxy zzbxyVar = this.zza;
        if (zzbxyVar != null) {
            zzcfe zzcfeVar = this.zzc;
            WebView webViewZzG = zzcfeVar.zzG();
            if (ViewCompat.isAttachedToWindow(webViewZzG)) {
                zzac(webViewZzG, zzbxyVar, 10);
                return;
            }
            zzab();
            zzcfj zzcfjVar = new zzcfj(this, zzbxyVar);
            this.zzH = zzcfjVar;
            ((View) zzcfeVar).addOnAttachStateChangeListener(zzcfjVar);
        }
    }

    public final void zzu() {
        zzddw zzddwVar = this.zzm;
        if (zzddwVar != null) {
            zzddwVar.zzu();
        }
    }

    public final void zzv(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z, boolean z2, String str) {
        zzcfe zzcfeVar = this.zzc;
        boolean zZzaF = zzcfeVar.zzaF();
        boolean z3 = zzae(zZzaF, zzcfeVar) || z2;
        zzy(new AdOverlayInfoParcel(zzcVar, z3 ? null : this.zzg, zZzaF ? null : this.zzh, this.zzw, zzcfeVar.zzm(), zzcfeVar, z3 || !z ? null : this.zzm, str));
    }

    public final void zzw(String str, String str2, int i) {
        zzecd zzecdVar = this.zzG;
        zzcfe zzcfeVar = this.zzc;
        zzy(new AdOverlayInfoParcel(zzcfeVar, zzcfeVar.zzm(), str, str2, 14, zzecdVar));
    }

    public final void zzx(boolean z, int i, boolean z2) {
        zzcfe zzcfeVar = this.zzc;
        boolean zZzae = zzae(zzcfeVar.zzaF(), zzcfeVar);
        boolean z3 = true;
        if (!zZzae && z2) {
            z3 = false;
        }
        zzy(new AdOverlayInfoParcel(zZzae ? null : this.zzg, this.zzh, this.zzw, zzcfeVar, z, i, zzcfeVar.zzm(), z3 ? null : this.zzm, zzad(zzcfeVar) ? this.zzG : null));
    }

    public final void zzy(AdOverlayInfoParcel adOverlayInfoParcel) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        zzbsm zzbsmVar = this.zzz;
        boolean zZzf = zzbsmVar != null ? zzbsmVar.zzf() : false;
        com.google.android.gms.ads.internal.zzv.zzj();
        com.google.android.gms.ads.internal.overlay.zzn.zza(this.zzc.getContext(), adOverlayInfoParcel, !zZzf, this.zzA);
        zzbxy zzbxyVar = this.zza;
        if (zzbxyVar != null) {
            String str = adOverlayInfoParcel.zzl;
            if (str == null && (zzcVar = adOverlayInfoParcel.zza) != null) {
                str = zzcVar.zzb;
            }
            zzbxyVar.zzh(str);
        }
    }

    public final void zzz(boolean z, int i, String str, String str2, boolean z2) {
        zzcfe zzcfeVar = this.zzc;
        boolean zZzaF = zzcfeVar.zzaF();
        boolean zZzae = zzae(zZzaF, zzcfeVar);
        boolean z3 = true;
        if (!zZzae && z2) {
            z3 = false;
        }
        zzy(new AdOverlayInfoParcel(zZzae ? null : this.zzg, zZzaF ? null : new zzcfl(zzcfeVar, this.zzh), this.zzk, this.zzl, this.zzw, zzcfeVar, z, i, str, str2, zzcfeVar.zzm(), z3 ? null : this.zzm, zzad(zzcfeVar) ? this.zzG : null));
    }

    @VisibleForTesting
    public zzcfm(zzcfe zzcfeVar, @Nullable zzbca zzbcaVar, boolean z, zzbsr zzbsrVar, @Nullable zzbsm zzbsmVar, @Nullable zzecd zzecdVar) {
        this.zzd = zzbcaVar;
        this.zzc = zzcfeVar;
        this.zzs = z;
        this.zzx = zzbsrVar;
        this.zzG = zzecdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaa(Map map, List list, String str) {
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                com.google.android.gms.ads.internal.util.zze.zza("  " + str2 + ": " + ((String) map.get(str2)));
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbkd) it.next()).zza(this.zzc, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzac(final View view, final zzbxy zzbxyVar, final int i) {
        if (zzbxyVar.zzi() && i > 0) {
            zzbxyVar.zzg(view);
            if (zzbxyVar.zzi()) {
                com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcff
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzac(view, zzbxyVar, i - 1);
                    }
                }, 100L);
            }
        }
    }

    private static final boolean zzad(zzcfe zzcfeVar) {
        if (zzcfeVar.zzD() != null && zzcfeVar.zzD().zzb()) {
            return true;
        }
        return false;
    }

    public void safedk_zzcfm_onLoadResource_91c8de1b5d65b1cda6ae287aea2be8f5(WebView p0, String p1) {
        com.google.android.gms.ads.internal.util.zze.zza("Loading resource: ".concat(String.valueOf(p1)));
        Uri uri = Uri.parse(p1);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            zzn(uri);
        }
    }

    @Nullable
    public WebResourceResponse safedk_zzcfm_shouldInterceptRequest_78ee515423ee1836cead246e56be18e9(WebView p0, String p1) {
        return zzc(p1, Collections.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean safedk_zzcfm_shouldOverrideUrlLoading_caa4f3c165a8c585818197a3d76fb36c(WebView p0, String p1) {
        String p2;
        com.google.android.gms.ads.internal.util.zze.zza("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(p1)));
        Uri uriZza = Uri.parse(p1);
        if ("gmsg".equalsIgnoreCase(uriZza.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriZza.getHost())) {
            zzn(uriZza);
        } else {
            if (this.zzn && p0 == this.zzc.zzG()) {
                String scheme = uriZza.getScheme();
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
                    if (zzaVar != null) {
                        zzaVar.onAdClicked();
                        zzbxy zzbxyVar = this.zza;
                        if (zzbxyVar != null) {
                            zzbxyVar.zzh(p1);
                        }
                        this.zzg = null;
                    }
                    zzddw zzddwVar = this.zzm;
                    if (zzddwVar != null) {
                        zzddwVar.zzdf();
                        this.zzm = null;
                    }
                    return super.shouldOverrideUrlLoading(p0, p1);
                }
            }
            zzcfe zzcfeVar = this.zzc;
            if (!zzcfeVar.zzG().willNotDraw()) {
                try {
                    zzavs zzavsVarZzI = zzcfeVar.zzI();
                    zzfcs zzfcsVarZzS = zzcfeVar.zzS();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmk)).booleanValue() && zzfcsVarZzS != null) {
                        if (zzavsVarZzI != null && zzavsVarZzI.zzf(uriZza)) {
                            uriZza = zzfcsVarZzS.zza(uriZza, zzcfeVar.getContext(), (View) zzcfeVar, zzcfeVar.zzi());
                        }
                    } else if (zzavsVarZzI != null && zzavsVarZzI.zzf(uriZza)) {
                        uriZza = zzavsVarZzI.zza(uriZza, zzcfeVar.getContext(), (View) zzcfeVar, zzcfeVar.zzi());
                    }
                } catch (zzavt unused) {
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Unable to append parameter to URL: ".concat(String.valueOf(p1)));
                }
                com.google.android.gms.ads.internal.zzb zzbVar = this.zzy;
                if (zzbVar != null && !zzbVar.zzc()) {
                    zzbVar.zzb(p1);
                } else {
                    com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", uriZza.toString(), null, null, null, null, null, null);
                    zzcfe zzcfeVar2 = this.zzc;
                    if (zzcfeVar2 != null) {
                        p2 = zzcfeVar2.zzr();
                    } else {
                        p2 = "";
                    }
                    zzv(zzcVar, true, false, p2);
                }
            } else {
                com.google.android.gms.ads.internal.util.client.zzo.zzj("AdWebView unable to handle URL: ".concat(String.valueOf(p1)));
            }
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgw
    public final void zzn(Uri uri) {
        final String strSubstring;
        com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap map = this.zze;
        String path = uri.getPath();
        List list = (List) map.get(path);
        if (path != null && list != null) {
            String encodedQuery = uri.getEncodedQuery();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfQ)).booleanValue() && this.zzF.contains(path) && encodedQuery != null) {
                if (encodedQuery.length() >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfS)).intValue()) {
                    com.google.android.gms.ads.internal.util.zze.zza("Parsing gmsg query params on BG thread: ".concat(path));
                    zzgdb.zzr(com.google.android.gms.ads.internal.zzv.zzr().zzb(uri), new zzcfk(this, list, path, uri), zzcad.zzf);
                    return;
                }
            }
            com.google.android.gms.ads.internal.zzv.zzr();
            zzaa(com.google.android.gms.ads.internal.util.zzs.zzQ(uri), list, path);
            return;
        }
        com.google.android.gms.ads.internal.util.zze.zza("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgQ)).booleanValue() && com.google.android.gms.ads.internal.zzv.zzp().zzg() != null) {
            if (path != null && path.length() >= 2) {
                strSubstring = path.substring(1);
            } else {
                strSubstring = "null";
            }
            zzcad.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfh
                @Override // java.lang.Runnable
                public final void run() {
                    int i = zzcfm.zzb;
                    com.google.android.gms.ads.internal.zzv.zzp().zzg().zze(strSubstring);
                }
            });
        }
    }
}
