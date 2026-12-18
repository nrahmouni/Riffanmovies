package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfmt extends zzfmp {
    private WebView zza;
    private Long zzb;
    private final Map zzc;

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final void zzi(zzflh zzflhVar, zzflf zzflfVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapZzi = zzflfVar.zzi();
        Iterator it = mapZzi.keySet().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzj(zzflhVar, zzflfVar, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final void zzo() {
        WebView webView = new WebView(zzfme.zzb().zza());
        this.zza = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.zza.getSettings().setAllowContentAccess(false);
        this.zza.getSettings().setAllowFileAccess(false);
        this.zza.setWebViewClient(new zzfmr(this));
        zzn(this.zza);
        zzfmg.zzk(this.zza, null);
        Map map = this.zzc;
        Iterator it = map.keySet().iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.zzb = Long.valueOf(System.nanoTime());
    }

    public zzfmt(String str, Map map, String str2) {
        super(str);
        this.zzb = null;
        this.zzc = map;
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final void zzc() {
        long jConvert;
        super.zzc();
        if (this.zzb == null) {
            jConvert = 4000;
        } else {
            jConvert = TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.zzb.longValue(), TimeUnit.NANOSECONDS);
        }
        new Handler().postDelayed(new zzfms(this), Math.max(4000 - jConvert, 2000L));
        this.zza = null;
    }
}
