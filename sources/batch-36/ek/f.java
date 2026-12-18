package ek;

import io.bidmachine.media3.extractor.MpegAudioUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import tk.o;

/* JADX INFO: compiled from: ContentExchange.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class f extends e {
    public int A;
    public String B;
    public ByteArrayOutputStream C;
    public File D;

    public f() {
        super(false);
        this.A = MpegAudioUtil.MAX_FRAME_SIZE_BYTES;
        this.B = "utf-8";
    }

    @Override // ek.i
    public synchronized void E(ik.d dVar) throws IOException {
        super.E(dVar);
        if (this.C == null) {
            this.C = new ByteArrayOutputStream(this.A);
        }
        dVar.writeTo(this.C);
    }

    @Override // ek.e, ek.i
    public synchronized void F(ik.d dVar, ik.d dVar2) throws IOException {
        String strB;
        int iIndexOf;
        super.F(dVar, dVar2);
        int iE = hk.i.d.e(dVar);
        if (iE == 12) {
            this.A = ik.g.h(dVar2);
        } else if (iE == 16 && (iIndexOf = (strB = o.b(dVar2.toString())).indexOf("charset=")) > 0) {
            String strSubstring = strB.substring(iIndexOf + 8);
            this.B = strSubstring;
            int iIndexOf2 = strSubstring.indexOf(59);
            if (iIndexOf2 > 0) {
                this.B = this.B.substring(0, iIndexOf2);
            }
        }
    }

    @Override // ek.e, ek.i
    public synchronized void H(ik.d dVar, int i, ik.d dVar2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = this.C;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.reset();
        }
        super.H(dVar, i, dVar2);
    }

    @Override // ek.i
    public synchronized void I() throws IOException {
        if (this.D != null) {
            P(null);
            Q(g0());
        } else {
            super.I();
        }
    }

    public final synchronized InputStream g0() throws IOException {
        return new FileInputStream(this.D);
    }

    public synchronized byte[] h0() {
        ByteArrayOutputStream byteArrayOutputStream = this.C;
        if (byteArrayOutputStream == null) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public f(boolean z) {
        super(z);
        this.A = MpegAudioUtil.MAX_FRAME_SIZE_BYTES;
        this.B = "utf-8";
    }
}
