package com.fyber.inneractive.sdk.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class q extends p {
    private static final long serialVersionUID = 1;
    public final byte[] d;

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public void a(int i, byte[] bArr) {
        System.arraycopy(this.d, 0, bArr, 0, i);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public byte c(int i) {
        return this.d[i];
    }

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public byte d(int i) {
        return this.d[i];
    }

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public final AbstractC0001s e(int i) {
        int iA = AbstractC0001s.a(0, i, size());
        return iA == 0 ? AbstractC0001s.b : new n(this.d, g(), iA);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0001s) || size() != ((AbstractC0001s) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof q)) {
            return obj.equals(this);
        }
        q qVar = (q) obj;
        int i = this.a;
        int i2 = qVar.a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > qVar.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > qVar.size()) {
            StringBuilder sbA = com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.l.a("Ran off end of other: 0, ", size, ", ");
            sbA.append(qVar.size());
            throw new IllegalArgumentException(sbA.toString());
        }
        byte[] bArr = this.d;
        byte[] bArr2 = qVar.d;
        int iG = g() + size;
        int iG2 = g();
        int iG3 = qVar.g();
        while (iG2 < iG) {
            if (bArr[iG2] != bArr2[iG3]) {
                return false;
            }
            iG2++;
            iG3++;
        }
        return true;
    }

    public int g() {
        return 0;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public final void a(k kVar) {
        kVar.a(this.d, g(), size());
    }

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public final boolean c() {
        int iG = g();
        return E1.a.b(this.d, iG, size() + iG);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public final AbstractC0004w d() {
        byte[] bArr = this.d;
        int iG = g();
        int size = size();
        C0002t c0002t = new C0002t(bArr, iG, size, true);
        try {
            c0002t.d(size);
            return c0002t;
        } catch (o0 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public int size() {
        return this.d.length;
    }

    public q(byte[] bArr) {
        bArr.getClass();
        this.d = bArr;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public final int a(int i, int i2) {
        byte[] bArr = this.d;
        int iG = g();
        Charset charset = m0.a;
        for (int i3 = iG; i3 < iG + i2; i3++) {
            i = (i * 31) + bArr[i3];
        }
        return i;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.AbstractC0001s
    public final String e() {
        return new String(this.d, g(), size(), m0.a);
    }
}
