package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface zzecu {
    @Nullable
    zzecz zza(String str, WebView webView, String str2, String str3, @Nullable String str4, zzecw zzecwVar, zzecv zzecvVar, @Nullable String str5);

    @Nullable
    zzecz zzb(String str, WebView webView, String str2, String str3, @Nullable String str4, String str5, zzecw zzecwVar, zzecv zzecvVar, @Nullable String str6);

    @Nullable
    zzflo zze(VersionInfoParcel versionInfoParcel, WebView webView, boolean z);

    @Nullable
    String zzf(Context context);

    void zzg(zzfld zzfldVar, View view);

    void zzh(zzflo zzfloVar, View view);

    void zzi(zzfld zzfldVar);

    void zzj(zzfld zzfldVar, View view);

    void zzk(zzfld zzfldVar);

    boolean zzl(Context context);

    void zzm(zzflo zzfloVar, zzcfv zzcfvVar);
}
