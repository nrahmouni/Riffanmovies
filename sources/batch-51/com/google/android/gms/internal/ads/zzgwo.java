package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzgwo implements zzgrc {
    private final ThreadLocal zza;
    private final String zzb;
    private final Key zzc;
    private final int zzd;

    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        if (i > this.zzd) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ThreadLocal threadLocal = this.zza;
        ((Mac) threadLocal.get()).update(bArr);
        return Arrays.copyOf(((Mac) threadLocal.get()).doFinal(), i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x005b */
    public zzgwo(String str, Key key) throws GeneralSecurityException {
        byte b;
        int i;
        zzgwn zzgwnVar = new zzgwn(this);
        this.zza = zzgwnVar;
        if (zzglu.zza(2)) {
            this.zzb = str;
            this.zzc = key;
            if (key.getEncoded().length >= 16) {
                switch (str) {
                    case "HMACSHA1":
                        b = 0;
                        break;
                    case "HMACSHA224":
                        b = 1;
                        break;
                    case "HMACSHA256":
                        b = 2;
                        break;
                    case "HMACSHA384":
                        b = 3;
                        break;
                    case "HMACSHA512":
                        b = 4;
                        break;
                    default:
                        b = -1;
                        break;
                }
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    i = 64;
                                } else {
                                    throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
                                }
                            } else {
                                i = 48;
                            }
                        } else {
                            i = 32;
                        }
                    } else {
                        i = 28;
                    }
                } else {
                    i = 20;
                }
                this.zzd = i;
                zzgwnVar.get();
                return;
            }
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
