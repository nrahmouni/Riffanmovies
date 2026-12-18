package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmSession;
import e5.c0;
import e5.h0;
import e5.k;
import e5.o;
import j3.e;
import j3.e0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import m3.d;
import n3.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class MediaCodecRenderer extends e {
    public static final byte[] u0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    @Nullable
    public MediaCrypto A;
    public boolean B;
    public long C;
    public float D;

    @Nullable
    public MediaCodec E;

    @Nullable
    public Format F;
    public float G;

    @Nullable
    public ArrayDeque<a> H;

    @Nullable
    public DecoderInitializationException I;

    @Nullable
    public a J;
    public int K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public ByteBuffer[] V;
    public ByteBuffer[] W;
    public long X;
    public int Y;
    public int Z;
    public ByteBuffer a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public long k0;
    public final b l;
    public long l0;

    @Nullable
    public final com.google.android.exoplayer2.drm.a<j> m;
    public boolean m0;
    public final boolean n;
    public boolean n0;
    public final boolean o;
    public boolean o0;
    public final float p;
    public boolean p0;
    public final m3.e q;
    public boolean q0;
    public final m3.e r;
    public boolean r0;
    public final c0<Format> s;
    public boolean s0;
    public final ArrayList<Long> t;
    public d t0;
    public final MediaCodec.BufferInfo u;
    public boolean v;

    @Nullable
    public Format w;
    public Format x;

    @Nullable
    public DrmSession<j> y;

    @Nullable
    public DrmSession<j> z;

    public static class DecoderInitializationException extends Exception {

        @Nullable
        public final a codecInfo;

        @Nullable
        public final String diagnosticInfo;

        @Nullable
        public final DecoderInitializationException fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + format, th, format.i, z, null, a(i), null);
        }

        public static String a(int i) {
            return "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        @TargetApi(21)
        public static String c(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        @CheckResult
        public final DecoderInitializationException b(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, decoderInitializationException);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z, a aVar) {
            this("Decoder init failed: " + aVar.a + ", " + format, th, format.i, z, aVar, h0.a >= 21 ? c(th) : null, null);
        }

        public DecoderInitializationException(String str, Throwable th, String str2, boolean z, @Nullable a aVar, @Nullable String str3, @Nullable DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.mimeType = str2;
            this.secureDecoderRequired = z;
            this.codecInfo = aVar;
            this.diagnosticInfo = str3;
            this.fallbackDecoderInitializationException = decoderInitializationException;
        }
    }

    public final void A0() {
        this.s0 = true;
    }

    public boolean D0(a aVar) {
        return true;
    }

    public abstract int F0(b bVar, @Nullable com.google.android.exoplayer2.drm.a<j> aVar, Format format) throws MediaCodecUtil.DecoderQueryException;

    public abstract void H(a aVar, MediaCodec mediaCodec, Format format, @Nullable MediaCrypto mediaCrypto, float f);

    public boolean T() {
        return false;
    }

    public abstract float U(float f, Format format, Format[] formatArr);

    public abstract List<a> V(b bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException;

    public long W() {
        return 0L;
    }

    public void a0(m3.e eVar) throws ExoPlaybackException {
    }

    public abstract void j0(String str, long j, long j2);

    /* JADX WARN: Code duplicated, block: B:52:0x00a3 */
    public void k0(e0 e0Var) throws ExoPlaybackException {
        boolean z = true;
        this.q0 = true;
        Format format = (Format) e5.a.e(e0Var.c);
        if (e0Var.a) {
            B0(e0Var.b);
        } else {
            this.z = l(this.w, format, this.m, this.z);
        }
        this.w = format;
        if (this.E == null) {
            g0();
            return;
        }
        DrmSession<j> drmSession = this.z;
        if ((drmSession == null && this.y != null) || ((drmSession != null && this.y == null) || ((drmSession != this.y && !this.J.g && i0(drmSession, format)) || (h0.a < 23 && this.z != this.y)))) {
            J();
            return;
        }
        int iX = x(this.E, this.J, this.F, format);
        if (iX == 0) {
            J();
            return;
        }
        if (iX == 1) {
            this.F = format;
            G0();
            if (this.z != this.y) {
                K();
                return;
            } else {
                I();
                return;
            }
        }
        if (iX != 2) {
            if (iX != 3) {
                throw new IllegalStateException();
            }
            this.F = format;
            G0();
            if (this.z != this.y) {
                K();
                return;
            }
            return;
        }
        if (this.L) {
            J();
            return;
        }
        this.d0 = true;
        this.e0 = 1;
        int i = this.K;
        if (i != 2) {
            if (i == 1) {
                int i2 = format.n;
                Format format2 = this.F;
                if (i2 != format2.n || format.o != format2.o) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        this.S = z;
        this.F = format;
        G0();
        if (this.z != this.y) {
            K();
        }
    }

    public abstract void l0(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException;

    public abstract void m0(long j);

    public void n() {
        this.w = null;
        if (this.z == null && this.y == null) {
            O();
        } else {
            q();
        }
    }

    public abstract void n0(m3.e eVar);

    public void p(long j, boolean z) throws ExoPlaybackException {
        this.m0 = false;
        this.n0 = false;
        this.s0 = false;
        N();
        this.s.c();
    }

    public abstract boolean p0(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException;

    public void q() {
        try {
            u0();
            B0(null);
            com.google.android.exoplayer2.drm.a<j> aVar = this.m;
            if (aVar == null || !this.v) {
                return;
            }
            this.v = false;
            aVar.release();
        } catch (Throwable th) {
            B0(null);
            throw th;
        }
    }

    public void r() {
    }

    public final void r0() throws ExoPlaybackException {
        this.j0 = true;
        MediaFormat outputFormat = this.E.getOutputFormat();
        if (this.K != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.T = true;
            return;
        }
        if (this.R) {
            outputFormat.setInteger("channel-count", 1);
        }
        l0(this.E, outputFormat);
    }

    public void s() {
    }

    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    public void u0() {
        this.H = null;
        this.J = null;
        this.F = null;
        this.j0 = false;
        x0();
        y0();
        w0();
        this.o0 = false;
        this.X = -9223372036854775807L;
        this.t.clear();
        this.k0 = -9223372036854775807L;
        this.l0 = -9223372036854775807L;
        try {
            MediaCodec mediaCodec = this.E;
            if (mediaCodec != null) {
                this.t0.b++;
                try {
                    if (!this.r0) {
                        mediaCodec.stop();
                    }
                    this.E.release();
                } catch (Throwable th) {
                    this.E.release();
                    throw th;
                }
            }
            this.E = null;
            try {
                MediaCrypto mediaCrypto = this.A;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.A = null;
                this.B = false;
                z0(null);
            }
        } catch (Throwable th2) {
            this.E = null;
            try {
                MediaCrypto mediaCrypto2 = this.A;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
                this.A = null;
                this.B = false;
                z0(null);
            }
        }
    }

    public void v0() throws ExoPlaybackException {
    }

    public abstract int x(MediaCodec mediaCodec, a aVar, Format format, Format format2);

    public final void x0() {
        this.Y = -1;
        this.q.b = null;
    }

    public final void y0() {
        this.Z = -1;
        this.a0 = null;
    }

    public static boolean A(String str) {
        int i = h0.a;
        if (i > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i <= 19) {
                String str2 = h0.b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean B(String str) {
        return h0.a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    public static boolean C(a aVar) {
        String str = aVar.a;
        int i = h0.a;
        return (i <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ("Amazon".equals(h0.c) && "AFTS".equals(h0.d) && aVar.g);
    }

    public static boolean D(String str) {
        int i = h0.a;
        return i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i == 19 && h0.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    public static boolean E(String str, Format format) {
        return h0.a <= 18 && format.v == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    public static boolean F(String str) {
        return h0.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    public static boolean G(String str) {
        return h0.a == 29 && "c2.android.aac.decoder".equals(str);
    }

    public static MediaCodec.CryptoInfo X(m3.e eVar, int i) {
        MediaCodec.CryptoInfo cryptoInfoA = eVar.a.a();
        if (i == 0) {
            return cryptoInfoA;
        }
        if (cryptoInfoA.numBytesOfClearData == null) {
            cryptoInfoA.numBytesOfClearData = new int[1];
        }
        int[] iArr = cryptoInfoA.numBytesOfClearData;
        iArr[0] = iArr[0] + i;
        return cryptoInfoA;
    }

    public static boolean e0(IllegalStateException illegalStateException) {
        if (h0.a >= 21 && f0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    @TargetApi(21)
    public static boolean f0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    public static boolean z(String str, Format format) {
        return h0.a < 21 && format.k.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    public final void B0(@Nullable DrmSession<j> drmSession) {
        DrmSession.a(this.z, drmSession);
        this.z = drmSession;
    }

    public final boolean C0(long j) {
        return this.C == -9223372036854775807L || SystemClock.elapsedRealtime() - j < this.C;
    }

    public final boolean E0(boolean z) throws ExoPlaybackException {
        DrmSession<j> drmSession = this.y;
        if (drmSession == null || (!z && (this.n || drmSession.playClearSamplesWithoutKeys()))) {
            return false;
        }
        int state = this.y.getState();
        if (state != 1) {
            return state != 4;
        }
        throw g(this.y.getError(), this.w);
    }

    public final void G0() throws ExoPlaybackException {
        if (h0.a < 23) {
            return;
        }
        float fU = U(this.D, this.F, k());
        float f = this.G;
        if (f == fU) {
            return;
        }
        if (fU == -1.0f) {
            J();
            return;
        }
        if (f != -1.0f || fU > this.p) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fU);
            this.E.setParameters(bundle);
            this.G = fU;
        }
    }

    @TargetApi(23)
    public final void H0() throws ExoPlaybackException {
        j jVar = (j) this.z.getMediaCrypto();
        if (jVar == null) {
            t0();
            return;
        }
        if (j3.j.e.equals(jVar.a)) {
            t0();
            return;
        }
        if (N()) {
            return;
        }
        try {
            this.A.setMediaDrmSession(jVar.b);
            z0(this.z);
            this.f0 = 0;
            this.g0 = 0;
        } catch (MediaCryptoException e) {
            throw g(e, this.w);
        }
    }

    public final void I() {
        if (this.h0) {
            this.f0 = 1;
            this.g0 = 1;
        }
    }

    @Nullable
    public final Format I0(long j) {
        Format format = (Format) this.s.h(j);
        if (format != null) {
            this.x = format;
        }
        return format;
    }

    public final void J() throws ExoPlaybackException {
        if (!this.h0) {
            t0();
        } else {
            this.f0 = 1;
            this.g0 = 3;
        }
    }

    public final void K() throws ExoPlaybackException {
        if (h0.a < 23) {
            J();
        } else if (!this.h0) {
            H0();
        } else {
            this.f0 = 1;
            this.g0 = 2;
        }
    }

    public final boolean L(long j, long j2) throws ExoPlaybackException {
        boolean z;
        boolean zP0;
        int iDequeueOutputBuffer;
        if (!b0()) {
            if (this.Q && this.i0) {
                try {
                    iDequeueOutputBuffer = this.E.dequeueOutputBuffer(this.u, W());
                } catch (IllegalStateException unused) {
                    o0();
                    if (this.n0) {
                        u0();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBuffer = this.E.dequeueOutputBuffer(this.u, W());
            }
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer == -2) {
                    r0();
                    return true;
                }
                if (iDequeueOutputBuffer == -3) {
                    q0();
                    return true;
                }
                if (this.U && (this.m0 || this.f0 == 2)) {
                    o0();
                }
                return false;
            }
            if (this.T) {
                this.T = false;
                this.E.releaseOutputBuffer(iDequeueOutputBuffer, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.u;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                o0();
                return false;
            }
            this.Z = iDequeueOutputBuffer;
            ByteBuffer byteBufferZ = Z(iDequeueOutputBuffer);
            this.a0 = byteBufferZ;
            if (byteBufferZ != null) {
                byteBufferZ.position(this.u.offset);
                ByteBuffer byteBuffer = this.a0;
                MediaCodec.BufferInfo bufferInfo2 = this.u;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            this.b0 = d0(this.u.presentationTimeUs);
            long j3 = this.l0;
            long j4 = this.u.presentationTimeUs;
            this.c0 = j3 == j4;
            I0(j4);
        }
        if (this.Q && this.i0) {
            try {
                MediaCodec mediaCodec = this.E;
                ByteBuffer byteBuffer2 = this.a0;
                int i = this.Z;
                MediaCodec.BufferInfo bufferInfo3 = this.u;
                z = false;
                try {
                    zP0 = p0(j, j2, mediaCodec, byteBuffer2, i, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.b0, this.c0, this.x);
                } catch (IllegalStateException unused2) {
                    o0();
                    if (this.n0) {
                        u0();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            MediaCodec mediaCodec2 = this.E;
            ByteBuffer byteBuffer3 = this.a0;
            int i2 = this.Z;
            MediaCodec.BufferInfo bufferInfo4 = this.u;
            zP0 = p0(j, j2, mediaCodec2, byteBuffer3, i2, bufferInfo4.flags, bufferInfo4.presentationTimeUs, this.b0, this.c0, this.x);
        }
        if (zP0) {
            m0(this.u.presentationTimeUs);
            boolean z2 = (this.u.flags & 4) != 0 ? true : z;
            y0();
            if (!z2) {
                return true;
            }
            o0();
        }
        return z;
    }

    public final boolean M() throws ExoPlaybackException {
        int iPosition;
        int iU;
        MediaCodec mediaCodec = this.E;
        if (mediaCodec == null || this.f0 == 2 || this.m0) {
            return false;
        }
        if (this.Y < 0) {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            this.Y = iDequeueInputBuffer;
            if (iDequeueInputBuffer < 0) {
                return false;
            }
            this.q.b = Y(iDequeueInputBuffer);
            this.q.clear();
        }
        if (this.f0 == 1) {
            if (!this.U) {
                this.i0 = true;
                this.E.queueInputBuffer(this.Y, 0, 0, 0L, 4);
                x0();
            }
            this.f0 = 2;
            return false;
        }
        if (this.S) {
            this.S = false;
            ByteBuffer byteBuffer = this.q.b;
            byte[] bArr = u0;
            byteBuffer.put(bArr);
            this.E.queueInputBuffer(this.Y, 0, bArr.length, 0L, 0);
            x0();
            this.h0 = true;
            return true;
        }
        e0 e0VarI = i();
        if (this.o0) {
            iU = -4;
            iPosition = 0;
        } else {
            if (this.e0 == 1) {
                for (int i = 0; i < this.F.k.size(); i++) {
                    this.q.b.put((byte[]) this.F.k.get(i));
                }
                this.e0 = 2;
            }
            iPosition = this.q.b.position();
            iU = u(e0VarI, this.q, false);
        }
        if (hasReadStreamToEnd()) {
            this.l0 = this.k0;
        }
        if (iU == -3) {
            return false;
        }
        if (iU == -5) {
            if (this.e0 == 2) {
                this.q.clear();
                this.e0 = 1;
            }
            k0(e0VarI);
            return true;
        }
        if (this.q.isEndOfStream()) {
            if (this.e0 == 2) {
                this.q.clear();
                this.e0 = 1;
            }
            this.m0 = true;
            if (!this.h0) {
                o0();
                return false;
            }
            try {
                if (!this.U) {
                    this.i0 = true;
                    this.E.queueInputBuffer(this.Y, 0, 0, 0L, 4);
                    x0();
                }
                return false;
            } catch (MediaCodec.CryptoException e) {
                throw g(e, this.w);
            }
        }
        if (this.p0 && !this.q.isKeyFrame()) {
            this.q.clear();
            if (this.e0 == 2) {
                this.e0 = 1;
            }
            return true;
        }
        this.p0 = false;
        boolean zD = this.q.d();
        boolean zE0 = E0(zD);
        this.o0 = zE0;
        if (zE0) {
            return false;
        }
        if (this.M && !zD) {
            o.b(this.q.b);
            if (this.q.b.position() == 0) {
                return true;
            }
            this.M = false;
        }
        try {
            m3.e eVar = this.q;
            long j = eVar.d;
            if (eVar.isDecodeOnly()) {
                this.t.add(Long.valueOf(j));
            }
            if (this.q0) {
                this.s.a(j, this.w);
                this.q0 = false;
            }
            this.k0 = Math.max(this.k0, j);
            this.q.c();
            if (this.q.hasSupplementalData()) {
                a0(this.q);
            }
            n0(this.q);
            if (zD) {
                this.E.queueSecureInputBuffer(this.Y, 0, X(this.q, iPosition), j, 0);
            } else {
                this.E.queueInputBuffer(this.Y, 0, this.q.b.limit(), j, 0);
            }
            x0();
            this.h0 = true;
            this.e0 = 0;
            this.t0.c++;
            return true;
        } catch (MediaCodec.CryptoException e2) {
            throw g(e2, this.w);
        }
    }

    public boolean O() {
        MediaCodec mediaCodec = this.E;
        if (mediaCodec == null) {
            return false;
        }
        if (this.g0 == 3 || this.N || ((this.O && !this.j0) || (this.P && this.i0))) {
            u0();
            return true;
        }
        mediaCodec.flush();
        x0();
        y0();
        this.X = -9223372036854775807L;
        this.i0 = false;
        this.h0 = false;
        this.p0 = true;
        this.S = false;
        this.T = false;
        this.b0 = false;
        this.c0 = false;
        this.o0 = false;
        this.t.clear();
        this.k0 = -9223372036854775807L;
        this.l0 = -9223372036854775807L;
        this.f0 = 0;
        this.g0 = 0;
        this.e0 = this.d0 ? 1 : 0;
        return false;
    }

    public final List<a> P(boolean z) throws MediaCodecUtil.DecoderQueryException {
        List<a> listV = V(this.l, this.w, z);
        if (listV.isEmpty() && z) {
            listV = V(this.l, this.w, false);
            if (!listV.isEmpty()) {
                k.h("MediaCodecRenderer", "Drm session requires secure decoder for " + this.w.i + ", but no secure decoder available. Trying to proceed with " + listV + ".");
            }
        }
        return listV;
    }

    public final MediaCodec Q() {
        return this.E;
    }

    public final void R(MediaCodec mediaCodec) {
        if (h0.a < 21) {
            this.V = mediaCodec.getInputBuffers();
            this.W = mediaCodec.getOutputBuffers();
        }
    }

    @Nullable
    public final a S() {
        return this.J;
    }

    public final ByteBuffer Y(int i) {
        return h0.a >= 21 ? this.E.getInputBuffer(i) : this.V[i];
    }

    public final ByteBuffer Z(int i) {
        return h0.a >= 21 ? this.E.getOutputBuffer(i) : this.W[i];
    }

    public final int a(Format format) throws ExoPlaybackException {
        try {
            return F0(this.l, this.m, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw g(e, format);
        }
    }

    public final boolean b0() {
        return this.Z >= 0;
    }

    public final void c(float f) throws ExoPlaybackException {
        this.D = f;
        if (this.E == null || this.g0 == 3 || getState() == 0) {
            return;
        }
        G0();
    }

    public final void c0(a aVar, MediaCrypto mediaCrypto) throws Exception {
        Exception e;
        String str = aVar.a;
        float fU = h0.a < 23 ? -1.0f : U(this.D, this.w, k());
        float f = fU <= this.p ? -1.0f : fU;
        MediaCodec mediaCodec = null;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            e5.e0.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                e5.e0.c();
                e5.e0.a("configureCodec");
                H(aVar, mediaCodecCreateByCodecName, this.w, mediaCrypto, f);
                e5.e0.c();
                e5.e0.a("startCodec");
                mediaCodecCreateByCodecName.start();
                e5.e0.c();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                R(mediaCodecCreateByCodecName);
                this.E = mediaCodecCreateByCodecName;
                this.J = aVar;
                this.G = f;
                this.F = this.w;
                this.K = y(str);
                this.L = F(str);
                this.M = z(str, this.F);
                this.N = D(str);
                this.O = G(str);
                this.P = A(str);
                this.Q = B(str);
                this.R = E(str, this.F);
                this.U = C(aVar) || T();
                x0();
                y0();
                this.X = getState() == 2 ? SystemClock.elapsedRealtime() + 1000 : -9223372036854775807L;
                this.d0 = false;
                this.e0 = 0;
                this.i0 = false;
                this.h0 = false;
                this.k0 = -9223372036854775807L;
                this.l0 = -9223372036854775807L;
                this.f0 = 0;
                this.g0 = 0;
                this.S = false;
                this.T = false;
                this.b0 = false;
                this.c0 = false;
                this.p0 = true;
                this.t0.a++;
                j0(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            } catch (Exception e2) {
                e = e2;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    w0();
                    mediaCodec.release();
                }
                throw e;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final boolean d0(long j) {
        int size = this.t.size();
        for (int i = 0; i < size; i++) {
            if (this.t.get(i).longValue() == j) {
                this.t.remove(i);
                return true;
            }
        }
        return false;
    }

    public final void g0() throws ExoPlaybackException {
        if (this.E != null || this.w == null) {
            return;
        }
        z0(this.z);
        String str = this.w.i;
        DrmSession<j> drmSession = this.y;
        if (drmSession != null) {
            if (this.A == null) {
                j jVar = (j) drmSession.getMediaCrypto();
                if (jVar != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(jVar.a, jVar.b);
                        this.A = mediaCrypto;
                        this.B = !jVar.c && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e) {
                        throw g(e, this.w);
                    }
                } else if (this.y.getError() == null) {
                    return;
                }
            }
            if (j.d) {
                int state = this.y.getState();
                if (state == 1) {
                    throw g(this.y.getError(), this.w);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            h0(this.A, this.B);
        } catch (DecoderInitializationException e2) {
            throw g(e2, this.w);
        }
    }

    public final void h0(MediaCrypto mediaCrypto, boolean z) throws DecoderInitializationException {
        if (this.H == null) {
            try {
                List<a> listP = P(z);
                ArrayDeque<a> arrayDeque = new ArrayDeque<>();
                this.H = arrayDeque;
                if (this.o) {
                    arrayDeque.addAll(listP);
                } else if (!listP.isEmpty()) {
                    this.H.add(listP.get(0));
                }
                this.I = null;
            } catch (MediaCodecUtil.DecoderQueryException e) {
                throw new DecoderInitializationException(this.w, e, z, -49998);
            }
        }
        if (this.H.isEmpty()) {
            throw new DecoderInitializationException(this.w, (Throwable) null, z, -49999);
        }
        while (this.E == null) {
            a aVarPeekFirst = this.H.peekFirst();
            if (!D0(aVarPeekFirst)) {
                return;
            }
            try {
                c0(aVarPeekFirst, mediaCrypto);
            } catch (Exception e2) {
                k.i("MediaCodecRenderer", "Failed to initialize decoder: " + aVarPeekFirst, e2);
                this.H.removeFirst();
                DecoderInitializationException decoderInitializationException = new DecoderInitializationException(this.w, e2, z, aVarPeekFirst);
                if (this.I == null) {
                    this.I = decoderInitializationException;
                } else {
                    this.I = this.I.b(decoderInitializationException);
                }
                if (this.H.isEmpty()) {
                    throw this.I;
                }
            }
        }
        this.H = null;
    }

    public boolean isEnded() {
        return this.n0;
    }

    public boolean isReady() {
        return (this.w == null || this.o0 || (!m() && !b0() && (this.X == -9223372036854775807L || SystemClock.elapsedRealtime() >= this.X))) ? false : true;
    }

    public void o(boolean z) throws ExoPlaybackException {
        com.google.android.exoplayer2.drm.a<j> aVar = this.m;
        if (aVar != null && !this.v) {
            this.v = true;
            aVar.prepare();
        }
        this.t0 = new d();
    }

    public final void o0() throws ExoPlaybackException {
        int i = this.g0;
        if (i == 1) {
            N();
            return;
        }
        if (i == 2) {
            H0();
        } else if (i == 3) {
            t0();
        } else {
            this.n0 = true;
            v0();
        }
    }

    public final void q0() {
        if (h0.a < 21) {
            this.W = this.E.getOutputBuffers();
        }
    }

    public void render(long j, long j2) throws ExoPlaybackException {
        if (this.s0) {
            this.s0 = false;
            o0();
        }
        try {
            if (this.n0) {
                v0();
                return;
            }
            if (this.w != null || s0(true)) {
                g0();
                if (this.E != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    e5.e0.a("drainAndFeed");
                    while (L(j, j2)) {
                    }
                    while (M() && C0(jElapsedRealtime)) {
                    }
                    e5.e0.c();
                } else {
                    this.t0.d += v(j);
                    s0(false);
                }
                this.t0.a();
            }
        } catch (IllegalStateException e) {
            if (!e0(e)) {
                throw e;
            }
            throw g(e, this.w);
        }
    }

    public final void w0() {
        if (h0.a < 21) {
            this.V = null;
            this.W = null;
        }
    }

    public final int y(String str) {
        int i = h0.a;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = h0.d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = h0.b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    public final void z0(@Nullable DrmSession<j> drmSession) {
        DrmSession.a(this.y, drmSession);
        this.y = drmSession;
    }

    public MediaCodecRenderer(int i, b bVar, @Nullable com.google.android.exoplayer2.drm.a<j> aVar, boolean z, boolean z2, float f) {
        super(i);
        this.l = (b) e5.a.e(bVar);
        this.m = aVar;
        this.n = z;
        this.o = z2;
        this.p = f;
        this.q = new m3.e(0);
        this.r = m3.e.f();
        this.s = new c0<>();
        this.t = new ArrayList<>();
        this.u = new MediaCodec.BufferInfo();
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = 0;
        this.G = -1.0f;
        this.D = 1.0f;
        this.C = -9223372036854775807L;
    }

    public static boolean i0(DrmSession<j> drmSession, Format format) {
        j jVar = (j) drmSession.getMediaCrypto();
        if (jVar == null) {
            return true;
        }
        if (jVar.c) {
            return false;
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(jVar.a, jVar.b);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(format.i);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    public final boolean N() throws ExoPlaybackException {
        boolean zO = O();
        if (zO) {
            g0();
        }
        return zO;
    }

    public final boolean s0(boolean z) throws ExoPlaybackException {
        e0 e0VarI = i();
        this.r.clear();
        int iU = u(e0VarI, this.r, z);
        if (iU == -5) {
            k0(e0VarI);
            return true;
        }
        if (iU == -4 && this.r.isEndOfStream()) {
            this.m0 = true;
            o0();
            return false;
        }
        return false;
    }

    public final void t0() throws ExoPlaybackException {
        u0();
        g0();
    }
}
