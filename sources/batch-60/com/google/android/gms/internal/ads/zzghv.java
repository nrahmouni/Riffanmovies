package com.google.android.gms.internal.ads;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzghv implements zzgeh {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = new byte[0];
    private static final Set zzc;
    private final String zzd;
    private final zzgeh zze;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzc = Collections.unmodifiableSet(hashSet);
    }

    @Deprecated
    public zzghv(zzgtt zzgttVar, zzgeh zzgehVar) throws GeneralSecurityException {
        if (zzc.contains(zzgttVar.zzi())) {
            this.zzd = zzgttVar.zzi();
            zzgtr zzgtrVarZzb = zzgtt.zzb(zzgttVar);
            zzgtrVarZzb.zza(zzgut.RAW);
            zzgfc.zza(((zzgtt) zzgtrVarZzb.zzbn()).zzaV());
            this.zze = zzgehVar;
            return;
        }
        throw new IllegalArgumentException("Unsupported DEK key type: " + zzgttVar.zzi() + ". Only Tink AEAD key types are supported.");
    }

    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i > 0 && i <= 4096 && i <= bArr.length - 4) {
                byte[] bArr3 = new byte[i];
                byteBufferWrap.get(bArr3, 0, i);
                byte[] bArr4 = new byte[byteBufferWrap.remaining()];
                byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
                byte[] bArrZza = this.zze.zza(bArr3, zzb);
                String str = this.zzd;
                zzgxn zzgxnVar = zzgxn.zzb;
                return ((zzgeh) zzgnj.zza().zzb(zzgnm.zzc().zza(zzgol.zza(str, zzgxn.zzv(bArrZza, 0, bArrZza.length), zzgtn.SYMMETRIC, zzgut.RAW, null), zzgem.zza()), zzgeh.class)).zza(bArr4, bArr2);
            }
            throw new GeneralSecurityException("length of encrypted DEK too large");
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e) {
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
