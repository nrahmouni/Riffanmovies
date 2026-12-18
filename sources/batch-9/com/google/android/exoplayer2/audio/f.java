package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import e5.h0;
import e5.k;
import e5.m;
import j3.e0;
import j3.k0;
import j3.p0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l3.n;

/* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class f extends MediaCodecRenderer implements m {
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public MediaFormat D0;

    @Nullable
    public Format E0;
    public long F0;
    public boolean G0;
    public boolean H0;
    public long I0;
    public int J0;
    public final Context v0;
    public final com.google.android.exoplayer2.audio.a.a w0;
    public final AudioSink x0;
    public final long[] y0;
    public int z0;

    /* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
    public final class b implements AudioSink.a {
        public b() {
        }

        public void onAudioSessionId(int i) {
            f.this.w0.g(i);
            f.this.V0(i);
        }

        public void onPositionDiscontinuity() {
            f.this.W0();
            f.this.H0 = true;
        }

        public void onUnderrun(int i, long j, long j2) {
            f.this.w0.h(i, j, j2);
            f.this.X0(i, j, j2);
        }
    }

    @Deprecated
    public f(Context context, com.google.android.exoplayer2.mediacodec.b bVar, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, boolean z, boolean z2, @Nullable Handler handler, @Nullable com.google.android.exoplayer2.audio.a aVar2, AudioSink audioSink) {
        super(1, bVar, aVar, z, z2, 44100.0f);
        this.v0 = context.getApplicationContext();
        this.x0 = audioSink;
        this.I0 = -9223372036854775807L;
        this.y0 = new long[10];
        this.w0 = new com.google.android.exoplayer2.audio.a.a(handler, aVar2);
        audioSink.e(new b());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public float U(float f, Format format, Format[] formatArr) {
        int iMax = -1;
        for (Format format2 : formatArr) {
            int i = format2.w;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f * iMax;
    }

    public void V0(int i) {
    }

    public void W0() {
    }

    public void X0(int i, long j, long j2) {
    }

    @Nullable
    public m getMediaClock() {
        return this;
    }

    public void handleMessage(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.x0.setVolume(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            this.x0.f((l3.d) obj);
        } else if (i != 5) {
            super.handleMessage(i, obj);
        } else {
            this.x0.d((n) obj);
        }
    }

    public static boolean N0(String str) {
        if (h0.a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(h0.c)) {
            String str2 = h0.b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    public static boolean O0(String str) {
        if (h0.a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(h0.c)) {
            String str2 = h0.b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    public static boolean P0() {
        if (h0.a == 23) {
            String str = h0.d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static int U0(Format format) {
        if ("audio/raw".equals(format.i)) {
            return format.x;
        }
        return 2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int F0(com.google.android.exoplayer2.mediacodec.b bVar, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        String str = format.i;
        if (!e5.n.l(str)) {
            return p0.create(0);
        }
        int i = h0.a >= 21 ? 32 : 0;
        boolean z = format.l == null || n3.j.class.equals(format.C) || (format.C == null && j3.e.w(aVar, format.l));
        int i2 = 8;
        if (z && L0(format.v, str) && bVar.getPassthroughDecoderInfo() != null) {
            return p0.create(4, 8, i);
        }
        if (("audio/raw".equals(str) && !this.x0.c(format.v, format.x)) || !this.x0.c(format.v, 2)) {
            return p0.create(1);
        }
        List<com.google.android.exoplayer2.mediacodec.a> listV = V(bVar, format, false);
        if (listV.isEmpty()) {
            return p0.create(1);
        }
        if (!z) {
            return p0.create(2);
        }
        com.google.android.exoplayer2.mediacodec.a aVar2 = listV.get(0);
        boolean zL = aVar2.l(format);
        if (zL && aVar2.n(format)) {
            i2 = 16;
        }
        return p0.create(zL ? 4 : 3, i2, i);
    }

    public boolean M0(Format format, Format format2) {
        return h0.c(format.i, format2.i) && format.v == format2.v && format.w == format2.w && format.x == format2.x && format.E(format2) && !"audio/opus".equals(format.i);
    }

    public final int Q0(com.google.android.exoplayer2.mediacodec.a aVar, Format format) {
        int i;
        if (!"OMX.google.raw.decoder".equals(aVar.a) || (i = h0.a) >= 24 || (i == 23 && h0.c0(this.v0))) {
            return format.j;
        }
        return -1;
    }

    @SuppressLint({"InlinedApi"})
    public MediaFormat S0(Format format, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", format.v);
        mediaFormat.setInteger("sample-rate", format.w);
        z3.g.e(mediaFormat, format.k);
        z3.g.d(mediaFormat, "max-input-size", i);
        int i2 = h0.a;
        if (i2 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f && !P0()) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(format.i)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        return mediaFormat;
    }

    public int T0(int i, String str) {
        if ("audio/eac3-joc".equals(str)) {
            if (this.x0.c(-1, 18)) {
                return e5.n.d("audio/eac3-joc");
            }
            str = "audio/eac3";
        }
        int iD = e5.n.d(str);
        if (this.x0.c(i, iD)) {
            return iD;
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public List<com.google.android.exoplayer2.mediacodec.a> V(com.google.android.exoplayer2.mediacodec.b bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        com.google.android.exoplayer2.mediacodec.a passthroughDecoderInfo;
        String str = format.i;
        if (str == null) {
            return Collections.emptyList();
        }
        if (L0(format.v, str) && (passthroughDecoderInfo = bVar.getPassthroughDecoderInfo()) != null) {
            return Collections.singletonList(passthroughDecoderInfo);
        }
        List listP = MediaCodecUtil.p(bVar.getDecoderInfos(str, z, false), format);
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList = new ArrayList(listP);
            arrayList.addAll(bVar.getDecoderInfos("audio/eac3", z, false));
            listP = arrayList;
        }
        return Collections.unmodifiableList(listP);
    }

    public final void Y0() {
        long currentPositionUs = this.x0.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.H0) {
                currentPositionUs = Math.max(this.F0, currentPositionUs);
            }
            this.F0 = currentPositionUs;
            this.H0 = false;
        }
    }

    public void b(k0 k0Var) {
        this.x0.b(k0Var);
    }

    public k0 getPlaybackParameters() {
        return this.x0.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean isReady() {
        return this.x0.hasPendingData() || super.isReady();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void j0(String str, long j, long j2) {
        this.w0.i(str, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void l0(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iM;
        int[] iArr;
        int i;
        MediaFormat mediaFormat2 = this.D0;
        if (mediaFormat2 != null) {
            iM = T0(mediaFormat2.getInteger("channel-count"), mediaFormat2.getString("mime"));
            mediaFormat = mediaFormat2;
        } else {
            iM = mediaFormat.containsKey("v-bits-per-sample") ? h0.M(mediaFormat.getInteger("v-bits-per-sample")) : U0(this.E0);
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (this.B0 && integer == 6 && (i = this.E0.v) < 6) {
            iArr = new int[i];
            for (int i2 = 0; i2 < this.E0.v; i2++) {
                iArr[i2] = i2;
            }
        } else {
            iArr = null;
        }
        int[] iArr2 = iArr;
        try {
            AudioSink audioSink = this.x0;
            Format format = this.E0;
            audioSink.configure(iM, integer, integer2, 0, iArr2, format.y, format.z);
        } catch (AudioSink.ConfigurationException e) {
            throw g(e, this.E0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void m0(long j) {
        while (this.J0 != 0 && j >= this.y0[0]) {
            this.x0.handleDiscontinuity();
            int i = this.J0 - 1;
            this.J0 = i;
            long[] jArr = this.y0;
            System.arraycopy(jArr, 1, jArr, 0, i);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void n0(m3.e eVar) {
        if (this.G0 && !eVar.isDecodeOnly()) {
            if (Math.abs(eVar.d - this.F0) > 500000) {
                this.F0 = eVar.d;
            }
            this.G0 = false;
        }
        this.I0 = Math.max(eVar.d, this.I0);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean p0(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException {
        if (this.C0 && j3 == 0 && (i2 & 4) != 0) {
            long j4 = this.I0;
            if (j4 != -9223372036854775807L) {
                j3 = j4;
            }
        }
        if (this.A0 && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.t0.f++;
            this.x0.handleDiscontinuity();
            return true;
        }
        try {
            if (!this.x0.handleBuffer(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            this.t0.e++;
            return true;
        } catch (AudioSink.InitializationException | AudioSink.WriteException e) {
            throw g(e, this.E0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void v0() throws ExoPlaybackException {
        try {
            this.x0.playToEndOfStream();
        } catch (AudioSink.WriteException e) {
            throw g(e, this.E0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void H(com.google.android.exoplayer2.mediacodec.a aVar, MediaCodec mediaCodec, Format format, @Nullable MediaCrypto mediaCrypto, float f) {
        String str;
        this.z0 = R0(aVar, format, k());
        this.B0 = N0(aVar.a);
        this.C0 = O0(aVar.a);
        boolean z = aVar.h;
        this.A0 = z;
        if (z) {
            str = "audio/raw";
        } else {
            str = aVar.c;
        }
        MediaFormat mediaFormatS0 = S0(format, str, this.z0, f);
        mediaCodec.configure(mediaFormatS0, (Surface) null, mediaCrypto, 0);
        if (this.A0) {
            this.D0 = mediaFormatS0;
            mediaFormatS0.setString("mime", format.i);
        } else {
            this.D0 = null;
        }
    }

    public boolean L0(int i, String str) {
        if (T0(i, str) != 0) {
            return true;
        }
        return false;
    }

    public int R0(com.google.android.exoplayer2.mediacodec.a aVar, Format format, Format[] formatArr) {
        int iQ0 = Q0(aVar, format);
        if (formatArr.length == 1) {
            return iQ0;
        }
        for (Format format2 : formatArr) {
            if (aVar.o(format, format2, false)) {
                iQ0 = Math.max(iQ0, Q0(aVar, format2));
            }
        }
        return iQ0;
    }

    public long getPositionUs() {
        if (getState() == 2) {
            Y0();
        }
        return this.F0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean isEnded() {
        if (super.isEnded() && this.x0.isEnded()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void k0(e0 e0Var) throws ExoPlaybackException {
        super.k0(e0Var);
        Format format = e0Var.c;
        this.E0 = format;
        this.w0.l(format);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void o(boolean z) throws ExoPlaybackException {
        super.o(z);
        this.w0.k(this.t0);
        int i = h().a;
        if (i != 0) {
            this.x0.enableTunnelingV21(i);
        } else {
            this.x0.disableTunneling();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void p(long j, boolean z) throws ExoPlaybackException {
        super.p(j, z);
        this.x0.flush();
        this.F0 = j;
        this.G0 = true;
        this.H0 = true;
        this.I0 = -9223372036854775807L;
        this.J0 = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void q() {
        try {
            super.q();
        } finally {
            this.x0.reset();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void r() {
        super.r();
        this.x0.play();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void s() {
        Y0();
        this.x0.pause();
        super.s();
    }

    public void t(Format[] formatArr, long j) throws ExoPlaybackException {
        super.t(formatArr, j);
        if (this.I0 != -9223372036854775807L) {
            int i = this.J0;
            if (i == this.y0.length) {
                k.h("MediaCodecAudioRenderer", "Too many stream changes, so dropping change at " + this.y0[this.J0 - 1]);
            } else {
                this.J0 = i + 1;
            }
            this.y0[this.J0 - 1] = this.I0;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int x(MediaCodec mediaCodec, com.google.android.exoplayer2.mediacodec.a aVar, Format format, Format format2) {
        if (Q0(aVar, format2) <= this.z0 && format.y == 0 && format.z == 0 && format2.y == 0 && format2.z == 0) {
            if (aVar.o(format, format2, true)) {
                return 3;
            }
            if (M0(format, format2)) {
                return 1;
            }
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void n() {
        try {
            this.I0 = -9223372036854775807L;
            this.J0 = 0;
            this.x0.flush();
            try {
                super.n();
            } finally {
                this.w0.j(this.t0);
            }
        } catch (Throwable th) {
            try {
                super.n();
                throw th;
            } finally {
                this.w0.j(this.t0);
            }
        }
    }
}
