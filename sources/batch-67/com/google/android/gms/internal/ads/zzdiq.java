package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdiq extends zzdir {
    private final JSONObject zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final boolean zze;
    private final boolean zzf;
    private final String zzg;

    @Nullable
    private final JSONObject zzh;

    @Override // com.google.android.gms.internal.ads.zzdir
    public final String zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzdir
    public final boolean zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzdir
    public final boolean zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzdir
    public final boolean zzf() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzdir
    public final boolean zzg() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzdir
    public final zzfcr zza() {
        JSONObject jSONObject = this.zzh;
        return jSONObject != null ? new zzfcr(jSONObject) : this.zza.zzV;
    }

    @Override // com.google.android.gms.internal.ads.zzdir
    @Nullable
    public final JSONObject zzc() {
        JSONObject jSONObject = this.zzb;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            return new JSONObject(this.zza.zzz);
        } catch (JSONException unused) {
            return null;
        }
    }

    public zzdiq(zzfbt zzfbtVar, JSONObject jSONObject) {
        super(zzfbtVar);
        this.zzb = com.google.android.gms.ads.internal.util.zzbs.zzh(jSONObject, new String[]{"tracking_urls_and_actions", "active_view"});
        this.zzc = com.google.android.gms.ads.internal.util.zzbs.zzl(false, jSONObject, new String[]{"allow_pub_owned_ad_view"});
        this.zzd = com.google.android.gms.ads.internal.util.zzbs.zzl(false, jSONObject, new String[]{"attribution", "allow_pub_rendering"});
        this.zze = com.google.android.gms.ads.internal.util.zzbs.zzl(false, jSONObject, new String[]{"enable_omid"});
        this.zzg = com.google.android.gms.ads.internal.util.zzbs.zzb("", jSONObject, new String[]{"watermark_overlay_png_base64"});
        this.zzf = jSONObject.optJSONObject("overlay") != null;
        this.zzh = jSONObject.optJSONObject("omid_settings");
    }
}
