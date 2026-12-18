package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgvx implements zzgvy {
    private final zzgwi zza;

    public /* synthetic */ zzgvx(zzgwi zzgwiVar, zzgvz zzgvzVar) {
        this.zza = zzgwiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgvy
    public final Object zza(String str) throws GeneralSecurityException {
        Iterator it = zzgwa.zzb("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return this.zza.zza(str, (Provider) it.next());
            } catch (Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }
}
