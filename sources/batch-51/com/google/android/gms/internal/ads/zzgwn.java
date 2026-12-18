package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgwn extends ThreadLocal {
    public final /* synthetic */ zzgwo zza;

    public zzgwn(zzgwo zzgwoVar) {
        this.zza = zzgwoVar;
    }

    @Override // java.lang.ThreadLocal
    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final Mac initialValue() {
        try {
            zzgwa zzgwaVar = zzgwa.zzb;
            zzgwo zzgwoVar = this.zza;
            Mac mac = (Mac) zzgwaVar.zza(zzgwoVar.zzb);
            mac.init(zzgwoVar.zzc);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
