package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgvv implements zzgvy {
    private final zzgwi zza;

    public /* synthetic */ zzgvv(zzgwi zzgwiVar, zzgvz zzgvzVar) {
        this.zza = zzgwiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgvy
    public final Object zza(String str) throws GeneralSecurityException {
        Iterator it = zzgwa.zzb("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
        while (it.hasNext()) {
            try {
                return this.zza.zza(str, (Provider) it.next());
            } catch (Exception unused) {
            }
        }
        return this.zza.zza(str, null);
    }
}
