package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzfsp extends zzftr {
    private final int zza;

    @Nullable
    private final String zzb;

    public /* synthetic */ zzfsp(int i, String str, zzfso zzfsoVar) {
        this.zza = i;
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzftr) {
            zzftr zzftrVar = (zzftr) obj;
            if (this.zza == zzftrVar.zza() && ((str = this.zzb) != null ? str.equals(zzftrVar.zzb()) : zzftrVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzftr
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzftr
    @Nullable
    public final String zzb() {
        return this.zzb;
    }

    public final int hashCode() {
        String str = this.zzb;
        return (str == null ? 0 : str.hashCode()) ^ ((this.zza ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "OverlayDisplayState{statusCode=" + this.zza + ", sessionToken=" + this.zzb + "}";
    }
}
