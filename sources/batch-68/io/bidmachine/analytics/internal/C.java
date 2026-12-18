package io.bidmachine.analytics.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.List;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C {
    private final byte[] a;
    private final String b;
    private final byte[] c;
    private final boolean d;
    private final byte[] e;
    private final Key f;
    private final B g;

    public C(byte[] bArr, String str, byte[] bArr2, boolean z) {
        this.a = bArr;
        this.b = str;
        this.c = bArr2;
        this.d = z;
        KeyPair keyPairB = new r().b();
        this.e = keyPairB.getPublic().getEncoded();
        this.f = keyPairB.getPrivate();
        this.g = new w();
    }

    public final Key a() {
        return a(this.f, this.e, this.a);
    }

    public /* synthetic */ C(byte[] bArr, String str, byte[] bArr2, boolean z, int i, wh.i iVar) {
        this(bArr, str, (i & 4) != 0 ? null : bArr2, (i & 8) != 0 ? false : z);
    }

    public final Key a(Key key, byte[] bArr, byte[] bArr2) {
        return new SecretKeySpec(this.g.a(a(key, bArr2), this.d ? a(bArr, bArr2) : null, this.c), this.b);
    }

    public final byte[] b() {
        return this.e;
    }

    private final byte[] a(byte[] bArr, byte[] bArr2) throws IOException {
        List listM = jh.s.m(new ByteBuffer[]{ByteBuffer.wrap(bArr), ByteBuffer.wrap(bArr2)});
        jh.w.u(listM);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(((ByteBuffer) listM.get(0)).array());
        byteArrayOutputStream.write(((ByteBuffer) listM.get(1)).array());
        return byteArrayOutputStream.toByteArray();
    }

    private final byte[] a(Key key, byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
        keyAgreement.init(key);
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        return keyAgreement.generateSecret();
    }
}
