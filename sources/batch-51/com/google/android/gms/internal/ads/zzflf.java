package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzflf {
    private final zzflq zza;
    private final WebView zzb;
    private final List zzc = new ArrayList();
    private final Map zzd = new HashMap();

    @Nullable
    private final String zze;

    @Nullable
    private final String zzf;
    private final zzflg zzg;

    public final WebView zza() {
        return this.zzb;
    }

    public final zzflg zzd() {
        return this.zzg;
    }

    public final zzflq zze() {
        return this.zza;
    }

    @Nullable
    public final String zzf() {
        return this.zzf;
    }

    @Nullable
    public final String zzg() {
        return this.zze;
    }

    public static zzflf zzb(zzflq zzflqVar, WebView webView, @Nullable String str, @Nullable String str2) {
        if (str2 != null) {
            zzfmz.zzd(str2, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new zzflf(zzflqVar, webView, null, null, str, str2, zzflg.HTML);
    }

    public static zzflf zzc(zzflq zzflqVar, WebView webView, @Nullable String str, @Nullable String str2) {
        zzfmz.zzd("", 256, "CustomReferenceData is greater than 256 characters");
        return new zzflf(zzflqVar, webView, null, null, str, "", zzflg.JAVASCRIPT);
    }

    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }

    public final Map zzi() {
        return Collections.unmodifiableMap(this.zzd);
    }

    private zzflf(zzflq zzflqVar, WebView webView, String str, List list, @Nullable String str2, @Nullable String str3, zzflg zzflgVar) {
        this.zza = zzflqVar;
        this.zzb = webView;
        this.zzg = zzflgVar;
        this.zzf = str2;
        this.zze = str3;
    }
}
