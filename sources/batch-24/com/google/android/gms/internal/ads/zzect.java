package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzect implements zzecu {
    public static /* synthetic */ zzecz zzc(String str, String str2, String str3, zzecv zzecvVar, String str4, WebView webView, String str5, String str6, zzecw zzecwVar) {
        zzflq zzflqVarZza = zzflq.zza("Google", str2);
        zzflp zzflpVarZzp = zzp("javascript");
        zzfli zzfliVarZzn = zzn(zzecvVar.toString());
        zzflp zzflpVar = zzflp.zzc;
        if (zzflpVarZzp == zzflpVar) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzfliVarZzn == null) {
            String strValueOf = String.valueOf(zzecvVar);
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid html session error; Unable to parse creative type: ".concat(strValueOf));
            return null;
        }
        zzflp zzflpVarZzp2 = zzp(str4);
        if (zzfliVarZzn != zzfli.zzd || zzflpVarZzp2 != zzflpVar) {
            zzflf zzflfVarZzb = zzflf.zzb(zzflqVarZza, webView, str5, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            return new zzecz(zzfld.zza(zzfle.zza(zzfliVarZzn, zzo(zzecwVar.toString()), zzflpVarZzp, zzflpVarZzp2, true), zzflfVarZzb), zzflfVarZzb);
        }
        String strValueOf2 = String.valueOf(str4);
        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid html session error; Video events owner unknown for video creative: ".concat(strValueOf2));
        return null;
    }

    private static zzflp zzp(@Nullable String str) {
        if ("native".equals(str)) {
            return zzflp.zza;
        }
        return "javascript".equals(str) ? zzflp.zzb : zzflp.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    @Nullable
    public final zzecz zza(final String str, final WebView webView, String str2, String str3, @Nullable final String str4, final zzecw zzecwVar, final zzecv zzecvVar, @Nullable final String str5) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfu)).booleanValue() || !zzflb.zzb()) {
            return null;
        }
        final String str6 = "Google";
        final String str7 = "javascript";
        final String str8 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        return (zzecz) zzq(new zzecs(str6, str, str7, zzecvVar, str4, webView, str5, str8, zzecwVar) { // from class: com.google.android.gms.internal.ads.zzeci
            public final /* synthetic */ String zzb;
            public final /* synthetic */ zzecv zzd;
            public final /* synthetic */ String zze;
            public final /* synthetic */ WebView zzf;
            public final /* synthetic */ String zzg;
            public final /* synthetic */ zzecw zzi;
            public final /* synthetic */ String zza = "Google";
            public final /* synthetic */ String zzc = "javascript";
            public final /* synthetic */ String zzh = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

            {
                this.zzb = str;
                this.zzd = zzecvVar;
                this.zze = str4;
                this.zzf = webView;
                this.zzg = str5;
                this.zzi = zzecwVar;
            }

            @Override // com.google.android.gms.internal.ads.zzecs
            public final Object zza() {
                return zzect.zzc(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    @Nullable
    public final zzecz zzb(final String str, final WebView webView, String str2, String str3, @Nullable final String str4, final String str5, final zzecw zzecwVar, final zzecv zzecvVar, @Nullable final String str6) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfu)).booleanValue() || !zzflb.zzb()) {
            return null;
        }
        final String str7 = "javascript";
        final String str8 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        return (zzecz) zzq(new zzecs(str5, str, str7, str4, zzecvVar, webView, str6, str8, zzecwVar) { // from class: com.google.android.gms.internal.ads.zzecl
            public final /* synthetic */ String zza;
            public final /* synthetic */ String zzb;
            public final /* synthetic */ String zzd;
            public final /* synthetic */ zzecv zze;
            public final /* synthetic */ WebView zzf;
            public final /* synthetic */ String zzg;
            public final /* synthetic */ zzecw zzi;
            public final /* synthetic */ String zzc = "javascript";
            public final /* synthetic */ String zzh = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

            {
                this.zzd = str4;
                this.zze = zzecvVar;
                this.zzf = webView;
                this.zzg = str6;
                this.zzi = zzecwVar;
            }

            @Override // com.google.android.gms.internal.ads.zzecs
            public final Object zza() {
                return zzect.zzd(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    @Nullable
    public final zzflo zze(final VersionInfoParcel versionInfoParcel, final WebView webView, boolean z) {
        final boolean z2 = true;
        return (zzflo) zzq(new zzecs(versionInfoParcel, webView, z2) { // from class: com.google.android.gms.internal.ads.zzecq
            public final /* synthetic */ VersionInfoParcel zza;
            public final /* synthetic */ WebView zzb;

            @Override // com.google.android.gms.internal.ads.zzecs
            public final Object zza() {
                VersionInfoParcel versionInfoParcel2 = this.zza;
                return zzflo.zzb(zzflq.zza("Google", versionInfoParcel2.buddyApkVersion + "." + versionInfoParcel2.clientJarVersion), this.zzb, true);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    @Nullable
    public final String zzf(Context context) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfu)).booleanValue()) {
            return (String) zzq(new zzecs() { // from class: com.google.android.gms.internal.ads.zzeco
                @Override // com.google.android.gms.internal.ads.zzecs
                public final Object zza() {
                    return "a.1.5.2-google_20241009";
                }
            });
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    public final void zzg(final zzfld zzfldVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzech
            @Override // java.lang.Runnable
            public final void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfu)).booleanValue() && zzflb.zzb()) {
                    zzfldVar.zzb(view, zzflk.zzc, "Ad overlay");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    public final void zzh(final zzflo zzfloVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecn
            @Override // java.lang.Runnable
            public final void run() {
                zzfloVar.zzf(view, zzflk.zzc, "Ad overlay");
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    public final void zzi(final zzfld zzfldVar) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecr
            @Override // java.lang.Runnable
            public final void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfu)).booleanValue() && zzflb.zzb()) {
                    zzfldVar.zzc();
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    public final void zzj(final zzfld zzfldVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecj
            @Override // java.lang.Runnable
            public final void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfu)).booleanValue() && zzflb.zzb()) {
                    zzfldVar.zzd(view);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    public final void zzk(final zzfld zzfldVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfu)).booleanValue() && zzflb.zzb()) {
            Objects.requireNonNull(zzfldVar);
            zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeck
                @Override // java.lang.Runnable
                public final void run() {
                    zzfldVar.zze();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    public final boolean zzl(final Context context) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfu)).booleanValue()) {
            Boolean bool = (Boolean) zzq(new zzecs() { // from class: com.google.android.gms.internal.ads.zzecm
                @Override // com.google.android.gms.internal.ads.zzecs
                public final Object zza() {
                    if (zzflb.zzb()) {
                        return Boolean.TRUE;
                    }
                    zzflb.zza(context);
                    return Boolean.valueOf(zzflb.zzb());
                }
            });
            return bool != null && bool.booleanValue();
        }
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid flag is disabled");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzecu
    public final void zzm(final zzflo zzfloVar, final zzcfv zzcfvVar) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecp
            @Override // java.lang.Runnable
            public final void run() {
                zzfloVar.zzg(zzcfvVar);
            }
        });
    }

    public static /* synthetic */ zzecz zzd(String str, String str2, String str3, String str4, zzecv zzecvVar, WebView webView, String str5, String str6, zzecw zzecwVar) {
        zzflq zzflqVarZza = zzflq.zza(str, str2);
        zzflp zzflpVarZzp = zzp("javascript");
        zzflp zzflpVarZzp2 = zzp(str4);
        zzfli zzfliVarZzn = zzn(zzecvVar.toString());
        zzflp zzflpVar = zzflp.zzc;
        if (zzflpVarZzp == zzflpVar) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzfliVarZzn == null) {
            String strValueOf = String.valueOf(zzecvVar);
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid js session error; Unable to parse creative type: ".concat(strValueOf));
            return null;
        }
        if (zzfliVarZzn == zzfli.zzd && zzflpVarZzp2 == zzflpVar) {
            String strValueOf2 = String.valueOf(str4);
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid js session error; Video events owner unknown for video creative: ".concat(strValueOf2));
            return null;
        }
        zzflf zzflfVarZzc = zzflf.zzc(zzflqVarZza, webView, str5, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        return new zzecz(zzfld.zza(zzfle.zza(zzfliVarZzn, zzo(zzecwVar.toString()), zzflpVarZzp, zzflpVarZzp2, true), zzflfVarZzc), zzflfVarZzc);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034 */
    @Nullable
    private static zzfli zzn(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -382745961) {
            if (iHashCode != 112202875) {
                if (iHashCode == 714893483 && str.equals("nativeDisplay")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (str.equals("video")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (str.equals("htmlDisplay")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    return null;
                }
                return zzfli.zzd;
            }
            return zzfli.zzc;
        }
        return zzfli.zzb;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034 */
    private static zzfll zzo(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1104128070) {
            if (iHashCode != 1318088141) {
                if (iHashCode == 1988248512 && str.equals("onePixel")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str.equals("definedByJavascript")) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str.equals("beginToRender")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    return zzfll.zzb;
                }
                return zzfll.zze;
            }
            return zzfll.zza;
        }
        return zzfll.zzd;
    }

    @Nullable
    private static final Object zzq(zzecs zzecsVar) {
        try {
            return zzecsVar.zza();
        } catch (RuntimeException e) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "omid exception");
            return null;
        }
    }

    private static final void zzr(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e, "omid exception");
        }
    }
}
