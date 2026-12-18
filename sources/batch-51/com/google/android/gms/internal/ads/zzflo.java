package com.google.android.gms.internal.ads;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Timer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzflo {
    private final zzflq zza;
    private final WebView zzb;
    private zzfnq zzc;
    private final HashMap zzd;
    private final zzfmd zze;

    public static zzflo zzb(zzflq zzflqVar, WebView webView, boolean z) {
        return new zzflo(zzflqVar, webView, true);
    }

    public static /* bridge */ /* synthetic */ void zzc(zzflo zzfloVar, String str) {
        HashMap map = zzfloVar.zzd;
        zzfld zzfldVar = (zzfld) map.get(str);
        if (zzfldVar != null) {
            zzfldVar.zzc();
            map.remove(str);
        }
    }

    public static /* bridge */ /* synthetic */ void zze(zzflo zzfloVar, String str) {
        zzfli zzfliVar = zzfli.DEFINED_BY_JAVASCRIPT;
        zzfll zzfllVar = zzfll.DEFINED_BY_JAVASCRIPT;
        zzflp zzflpVar = zzflp.JAVASCRIPT;
        zzflh zzflhVar = new zzflh(zzfle.zza(zzfliVar, zzfllVar, zzflpVar, zzflpVar, false), zzflf.zzb(zzfloVar.zza, zzfloVar.zzb, null, null), str);
        zzfloVar.zzd.put(str, zzflhVar);
        zzflhVar.zzd(zzfloVar.zza());
        for (zzfmc zzfmcVar : zzfloVar.zze.zza()) {
            zzflhVar.zzb((View) zzfmcVar.zzb().get(), zzfmcVar.zza(), zzfmcVar.zzc());
        }
        zzflhVar.zze();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh() {
        WebViewCompat.removeWebMessageListener(this.zzb, "omidJsSessionService");
    }

    @Nullable
    public final View zza() {
        zzfnq zzfnqVar = this.zzc;
        if (zzfnqVar == null) {
            return null;
        }
        return (View) zzfnqVar.get();
    }

    public final void zzf(View view, zzflk zzflkVar, @Nullable String str) {
        Iterator it = this.zzd.values().iterator();
        while (it.hasNext()) {
            ((zzfld) it.next()).zzb(view, zzflkVar, "Ad overlay");
        }
        this.zze.zzb(view, zzflkVar, "Ad overlay");
    }

    public final void zzg(zzcfv zzcfvVar) {
        Iterator it = this.zzd.values().iterator();
        while (it.hasNext()) {
            ((zzfld) it.next()).zzc();
        }
        Timer timer = new Timer();
        timer.schedule(new zzflm(this, zzcfvVar, timer), 1000L);
    }

    private zzflo(zzflq zzflqVar, WebView webView, boolean z) {
        HashMap map = new HashMap();
        this.zzd = map;
        this.zze = new zzfmd();
        zzfmz.zza();
        this.zza = zzflqVar;
        this.zzb = webView;
        if (zza() != webView) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((zzfld) it.next()).zzd(webView);
            }
            this.zzc = new zzfnq(webView);
        }
        if (WebViewFeature.isFeatureSupported("WEB_MESSAGE_LISTENER")) {
            zzh();
            WebViewCompat.addWebMessageListener(this.zzb, "omidJsSessionService", new HashSet(Arrays.asList("*")), new zzfln(this));
            return;
        }
        throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
    }
}
