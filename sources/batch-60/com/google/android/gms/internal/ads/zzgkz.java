package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgkz extends zzgkx {
    @Override // com.google.android.gms.internal.ads.zzgkx
    public final zzgkv zza(byte[] bArr, int i) throws InvalidKeyException {
        return new zzgky(bArr, i);
    }

    public zzgkz(byte[] bArr) throws GeneralSecurityException {
        super(bArr);
    }
}
