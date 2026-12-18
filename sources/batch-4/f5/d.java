package f5;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.video.DummySurface;
import e5.e0;
import e5.h0;
import j3.p0;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d extends MediaCodecRenderer {
    public static final int[] j1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean k1;
    public static boolean l1;
    public final boolean A0;
    public final long[] B0;
    public final long[] C0;
    public a D0;
    public boolean E0;
    public boolean F0;
    public Surface G0;
    public Surface H0;
    public int I0;
    public boolean J0;
    public long K0;
    public long L0;
    public long M0;
    public int N0;
    public int O0;
    public int P0;
    public long Q0;
    public int R0;
    public float S0;

    @Nullable
    public MediaFormat T0;
    public int U0;
    public int V0;
    public int W0;
    public float X0;
    public int Y0;
    public int Z0;
    public int a1;
    public float b1;
    public boolean c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int f21d1;

    @Nullable
    public b e1;
    public long f1;
    public long g1;
    public int h1;

    @Nullable
    public g i1;
    public final Context v0;
    public final h w0;
    public final q.a x0;
    public final long y0;
    public final int z0;

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    @TargetApi(23)
    public final class b implements MediaCodec.OnFrameRenderedListener, Handler.Callback {
        public final Handler a;

        public b(MediaCodec mediaCodec) {
            Handler handler = new Handler(this);
            this.a = handler;
            mediaCodec.setOnFrameRenderedListener(this, handler);
        }

        public final void a(long j) {
            d dVar = d.this;
            if (this != dVar.e1) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                dVar.g1();
            } else {
                dVar.f1(j);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            a(h0.A0(message.arg1, message.arg2));
            return true;
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
            if (h0.a >= 30) {
                a(j);
            } else {
                this.a.sendMessageAtFrontOfQueue(Message.obtain(this.a, 0, (int) (j >> 32), (int) j));
            }
        }
    }

    @Deprecated
    public d(Context context, com.google.android.exoplayer2.mediacodec.b bVar, long j, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, boolean z, boolean z2, @Nullable Handler handler, @Nullable q qVar, int i) {
        super(2, bVar, aVar, z, z2, 30.0f);
        this.y0 = j;
        this.z0 = i;
        Context applicationContext = context.getApplicationContext();
        this.v0 = applicationContext;
        this.w0 = new h(applicationContext);
        this.x0 = new q.a(handler, qVar);
        this.A0 = O0();
        this.B0 = new long[10];
        this.C0 = new long[10];
        this.g1 = -9223372036854775807L;
        this.f1 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        this.U0 = -1;
        this.V0 = -1;
        this.X0 = -1.0f;
        this.S0 = -1.0f;
        this.I0 = 1;
        L0();
    }

    public static int Q0(com.google.android.exoplayer2.mediacodec.a aVar, String str, int i, int i2) {
        int iK;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        str.hashCode();
        int i3 = 4;
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iK = i * i2;
                i3 = 2;
                return (iK * 3) / (i3 * 2);
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iK = i * i2;
                return (iK * 3) / (i3 * 2);
            case "video/avc":
                String str2 = h0.d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(h0.c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && aVar.g)))) {
                    return -1;
                }
                iK = h0.k(i, 16) * h0.k(i2, 16) * 16 * 16;
                i3 = 2;
                return (iK * 3) / (i3 * 2);
            default:
                return -1;
        }
    }

    public static boolean W0(long j) {
        return j < -30000;
    }

    public static boolean X0(long j) {
        return j < -500000;
    }

    public final void K0() {
        MediaCodec mediaCodecQ;
        this.J0 = false;
        if (h0.a < 23 || !this.c1 || (mediaCodecQ = Q()) == null) {
            return;
        }
        this.e1 = new b(mediaCodecQ);
    }

    public final void L0() {
        this.Y0 = -1;
        this.Z0 = -1;
        this.b1 = -1.0f;
        this.a1 = -1;
    }

    /* JADX WARN: Code duplicated, block: B:400:0x0616 */
    /* JADX WARN: Code duplicated, block: B:420:0x0650 */
    public boolean M0(String str) {
        byte b2 = 0;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (d.class) {
            if (!k1) {
                String str2 = h0.b;
                if ("dangal".equals(str2)) {
                    l1 = true;
                } else {
                    int i = h0.a;
                    if (i <= 27 && "HWEML".equals(str2)) {
                        l1 = true;
                    } else if (i < 27) {
                        switch (str2) {
                            case "1601":
                            case "1713":
                            case "1714":
                            case "A10-70F":
                            case "A10-70L":
                            case "A1601":
                            case "A2016a40":
                            case "A7000-a":
                            case "A7000plus":
                            case "A7010a48":
                            case "A7020a48":
                            case "AquaPowerM":
                            case "ASUS_X00AD_2":
                            case "Aura_Note_2":
                            case "BLACK-1X":
                            case "BRAVIA_ATV2":
                            case "BRAVIA_ATV3_4K":
                            case "C1":
                            case "ComioS1":
                            case "CP8676_I02":
                            case "CPH1609":
                            case "CPY83_I00":
                            case "cv1":
                            case "cv3":
                            case "deb":
                            case "E5643":
                            case "ELUGA_A3_Pro":
                            case "ELUGA_Note":
                            case "ELUGA_Prim":
                            case "ELUGA_Ray_X":
                            case "EverStar_S":
                            case "F3111":
                            case "F3113":
                            case "F3116":
                            case "F3211":
                            case "F3213":
                            case "F3215":
                            case "F3311":
                            case "flo":
                            case "fugu":
                            case "GiONEE_CBL7513":
                            case "GiONEE_GBL7319":
                            case "GIONEE_GBL7360":
                            case "GIONEE_SWW1609":
                            case "GIONEE_SWW1627":
                            case "GIONEE_SWW1631":
                            case "GIONEE_WBL5708":
                            case "GIONEE_WBL7365":
                            case "GIONEE_WBL7519":
                            case "griffin":
                            case "htc_e56ml_dtul":
                            case "hwALE-H":
                            case "HWBLN-H":
                            case "HWCAM-H":
                            case "HWVNS-H":
                            case "HWWAS-H":
                            case "i9031":
                            case "iball8735_9806":
                            case "Infinix-X572":
                            case "iris60":
                            case "itel_S41":
                            case "j2xlteins":
                            case "JGZ":
                            case "K50a40":
                            case "kate":
                            case "l5460":
                            case "le_x6":
                            case "LS-5017":
                            case "M5c":
                            case "manning":
                            case "marino_f":
                            case "MEIZU_M5":
                            case "mh":
                            case "mido":
                            case "MX6":
                            case "namath":
                            case "nicklaus_f":
                            case "NX541J":
                            case "NX573J":
                            case "OnePlus5T":
                            case "p212":
                            case "P681":
                            case "P85":
                            case "panell_d":
                            case "panell_dl":
                            case "panell_ds":
                            case "panell_dt":
                            case "PB2-670M":
                            case "PGN528":
                            case "PGN610":
                            case "PGN611":
                            case "Phantom6":
                            case "Pixi4-7_3G":
                            case "Pixi5-10_4G":
                            case "PLE":
                            case "PRO7S":
                            case "Q350":
                            case "Q4260":
                            case "Q427":
                            case "Q4310":
                            case "Q5":
                            case "QM16XE_U":
                            case "QX1":
                            case "santoni":
                            case "Slate_Pro":
                            case "SVP-DTV15":
                            case "s905x018":
                            case "taido_row":
                            case "TB3-730F":
                            case "TB3-730X":
                            case "TB3-850F":
                            case "TB3-850M":
                            case "tcl_eu":
                            case "V1":
                            case "V23GB":
                            case "V5":
                            case "vernee_M5":
                            case "watson":
                            case "whyred":
                            case "woods_f":
                            case "woods_fn":
                            case "X3_HK":
                            case "XE2X":
                            case "XT1663":
                            case "Z12_PRO":
                            case "Z80":
                                l1 = true;
                                break;
                        }
                        String str3 = h0.d;
                        int iHashCode = str3.hashCode();
                        if (iHashCode != -594534941) {
                            if (iHashCode != 2006354) {
                                if (iHashCode == 2006367 && str3.equals("AFTN")) {
                                    b2 = 1;
                                } else {
                                    b2 = -1;
                                }
                            } else if (!str3.equals("AFTA")) {
                                b2 = -1;
                            }
                        } else if (str3.equals("JSN-L21")) {
                            b2 = 2;
                        } else {
                            b2 = -1;
                        }
                        if (b2 == 0 || b2 == 1 || b2 == 2) {
                            l1 = true;
                        }
                    }
                }
                k1 = true;
            }
        }
        return l1;
    }

    @CallSuper
    public boolean O() {
        try {
            return super.O();
        } finally {
            this.P0 = 0;
        }
    }

    public float U(float f2, Format format, Format[] formatArr) {
        float fMax = -1.0f;
        for (Format format2 : formatArr) {
            float f3 = format2.p;
            if (f3 != -1.0f) {
                fMax = Math.max(fMax, f3);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f2;
    }

    public void handleMessage(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 1) {
            n1((Surface) obj);
            return;
        }
        if (i != 4) {
            if (i == 6) {
                this.i1 = (g) obj;
                return;
            } else {
                super.handleMessage(i, obj);
                return;
            }
        }
        this.I0 = ((Integer) obj).intValue();
        MediaCodec mediaCodecQ = Q();
        if (mediaCodecQ != null) {
            mediaCodecQ.setVideoScalingMode(this.I0);
        }
    }

    public void q() {
        Surface surface;
        try {
            super.q();
            surface = this.H0;
            if (surface != null) {
                if (this.G0 == surface) {
                    this.G0 = null;
                }
            }
        } finally {
            if (this.H0 != null) {
                Surface surface2 = this.G0;
                surface = this.H0;
                if (surface2 == surface) {
                    this.G0 = null;
                }
                surface.release();
                this.H0 = null;
            }
        }
    }

    @CallSuper
    public void u0() {
        try {
            super.u0();
        } finally {
            this.P0 = 0;
        }
    }

    public int x(MediaCodec mediaCodec, com.google.android.exoplayer2.mediacodec.a aVar, Format format, Format format2) {
        if (!aVar.o(format, format2, true)) {
            return 0;
        }
        int i = format2.n;
        a aVar2 = this.D0;
        if (i > aVar2.a || format2.o > aVar2.b || U0(aVar, format2) > this.D0.c) {
            return 0;
        }
        return format.E(format2) ? 3 : 2;
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    public static final class a {
        public final int a;
        public final int b;
        public final int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    @TargetApi(21)
    public static void N0(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    public static boolean O0() {
        return "NVIDIA".equals(h0.c);
    }

    public static Point R0(com.google.android.exoplayer2.mediacodec.a aVar, Format format) {
        int i = format.o;
        int i2 = format.n;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f2 = i / i3;
        for (int i4 : j1) {
            int i5 = (int) (i4 * f2);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            if (h0.a >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point pointB = aVar.b(i6, i4);
                if (aVar.t(pointB.x, pointB.y, format.p)) {
                    return pointB;
                }
            } else {
                try {
                    int iK = h0.k(i4, 16) * 16;
                    int iK2 = h0.k(i5, 16) * 16;
                    if (iK * iK2 <= MediaCodecUtil.H()) {
                        int i7 = z ? iK2 : iK;
                        if (!z) {
                            iK = iK2;
                        }
                        return new Point(i7, iK);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    public static List<com.google.android.exoplayer2.mediacodec.a> T0(com.google.android.exoplayer2.mediacodec.b bVar, Format format, boolean z, boolean z2) throws MediaCodecUtil.DecoderQueryException {
        Pair pairL;
        String str = format.i;
        if (str == null) {
            return Collections.emptyList();
        }
        List listP = MediaCodecUtil.p(bVar.getDecoderInfos(str, z, z2), format);
        if ("video/dolby-vision".equals(str) && (pairL = MediaCodecUtil.l(format)) != null) {
            int iIntValue = ((Integer) pairL.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                listP.addAll(bVar.getDecoderInfos("video/hevc", z, z2));
            } else if (iIntValue == 512) {
                listP.addAll(bVar.getDecoderInfos("video/avc", z, z2));
            }
        }
        return Collections.unmodifiableList(listP);
    }

    public static int U0(com.google.android.exoplayer2.mediacodec.a aVar, Format format) {
        if (format.j == -1) {
            return Q0(aVar, format.i, format.n, format.o);
        }
        int size = format.k.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += ((byte[]) format.k.get(i)).length;
        }
        return format.j + length;
    }

    @TargetApi(29)
    public static void k1(MediaCodec mediaCodec, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodec.setParameters(bundle);
    }

    public boolean D0(com.google.android.exoplayer2.mediacodec.a aVar) {
        return this.G0 != null || r1(aVar);
    }

    public int F0(com.google.android.exoplayer2.mediacodec.b bVar, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        int i = 0;
        if (!e5.n.n(format.i)) {
            return p0.create(0);
        }
        DrmInitData drmInitData = format.l;
        boolean z = drmInitData != null;
        List<com.google.android.exoplayer2.mediacodec.a> listT0 = T0(bVar, format, z, false);
        if (z && listT0.isEmpty()) {
            listT0 = T0(bVar, format, false, false);
        }
        if (listT0.isEmpty()) {
            return p0.create(1);
        }
        if (!(drmInitData == null || n3.j.class.equals(format.C) || (format.C == null && j3.e.w(aVar, drmInitData)))) {
            return p0.create(2);
        }
        com.google.android.exoplayer2.mediacodec.a aVar2 = listT0.get(0);
        boolean zL = aVar2.l(format);
        int i2 = aVar2.n(format) ? 16 : 8;
        if (zL) {
            List<com.google.android.exoplayer2.mediacodec.a> listT1 = T0(bVar, format, z, true);
            if (!listT1.isEmpty()) {
                com.google.android.exoplayer2.mediacodec.a aVar3 = listT1.get(0);
                if (aVar3.l(format) && aVar3.n(format)) {
                    i = 32;
                }
            }
        }
        return p0.create(zL ? 4 : 3, i2, i);
    }

    public void H(com.google.android.exoplayer2.mediacodec.a aVar, MediaCodec mediaCodec, Format format, @Nullable MediaCrypto mediaCrypto, float f2) {
        String str = aVar.c;
        a aVarS0 = S0(aVar, format, k());
        this.D0 = aVarS0;
        MediaFormat mediaFormatV0 = V0(format, str, aVarS0, f2, this.A0, this.f21d1);
        if (this.G0 == null) {
            e5.a.f(r1(aVar));
            if (this.H0 == null) {
                this.H0 = DummySurface.d(this.v0, aVar.g);
            }
            this.G0 = this.H0;
        }
        mediaCodec.configure(mediaFormatV0, this.G0, mediaCrypto, 0);
        if (h0.a < 23 || !this.c1) {
            return;
        }
        this.e1 = new b(mediaCodec);
    }

    public void P0(MediaCodec mediaCodec, int i, long j) {
        e0.a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        e0.c();
        t1(1);
    }

    public a S0(com.google.android.exoplayer2.mediacodec.a aVar, Format format, Format[] formatArr) {
        int iQ0;
        int iMax = format.n;
        int iMax2 = format.o;
        int iU0 = U0(aVar, format);
        if (formatArr.length == 1) {
            if (iU0 != -1 && (iQ0 = Q0(aVar, format.i, format.n, format.o)) != -1) {
                iU0 = Math.min((int) (iU0 * 1.5f), iQ0);
            }
            return new a(iMax, iMax2, iU0);
        }
        boolean z = false;
        for (Format format2 : formatArr) {
            if (aVar.o(format, format2, false)) {
                int i = format2.n;
                z |= i == -1 || format2.o == -1;
                iMax = Math.max(iMax, i);
                iMax2 = Math.max(iMax2, format2.o);
                iU0 = Math.max(iU0, U0(aVar, format2));
            }
        }
        if (z) {
            e5.k.h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointR0 = R0(aVar, format);
            if (pointR0 != null) {
                iMax = Math.max(iMax, pointR0.x);
                iMax2 = Math.max(iMax2, pointR0.y);
                iU0 = Math.max(iU0, Q0(aVar, format.i, iMax, iMax2));
                e5.k.h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new a(iMax, iMax2, iU0);
    }

    public boolean T() {
        return this.c1 && h0.a < 23;
    }

    public List<com.google.android.exoplayer2.mediacodec.a> V(com.google.android.exoplayer2.mediacodec.b bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return T0(bVar, format, z, this.c1);
    }

    @SuppressLint({"InlinedApi"})
    public MediaFormat V0(Format format, String str, a aVar, float f2, boolean z, int i) {
        Pair pairL;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.n);
        mediaFormat.setInteger("height", format.o);
        z3.g.e(mediaFormat, format.k);
        z3.g.c(mediaFormat, "frame-rate", format.p);
        z3.g.d(mediaFormat, "rotation-degrees", format.q);
        z3.g.b(mediaFormat, format.u);
        if ("video/dolby-vision".equals(format.i) && (pairL = MediaCodecUtil.l(format)) != null) {
            z3.g.d(mediaFormat, "profile", ((Integer) pairL.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.a);
        mediaFormat.setInteger("max-height", aVar.b);
        z3.g.d(mediaFormat, "max-input-size", aVar.c);
        if (h0.a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f2 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f2);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            N0(mediaFormat, i);
        }
        return mediaFormat;
    }

    public final void Z0() {
        if (this.N0 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.x0.j(this.N0, jElapsedRealtime - this.M0);
            this.N0 = 0;
            this.M0 = jElapsedRealtime;
        }
    }

    public void a0(m3.e eVar) throws ExoPlaybackException {
        if (this.F0) {
            ByteBuffer byteBuffer = (ByteBuffer) e5.a.e(eVar.e);
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 == -75 && s == 60 && s2 == 1 && b3 == 4 && b4 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    k1(Q(), bArr);
                }
            }
        }
    }

    public void a1() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        this.x0.t(this.G0);
    }

    public final void b1() {
        int i = this.U0;
        if (i == -1 && this.V0 == -1) {
            return;
        }
        if (this.Y0 == i && this.Z0 == this.V0 && this.a1 == this.W0 && this.b1 == this.X0) {
            return;
        }
        this.x0.u(i, this.V0, this.W0, this.X0);
        this.Y0 = this.U0;
        this.Z0 = this.V0;
        this.a1 = this.W0;
        this.b1 = this.X0;
    }

    public final void c1() {
        if (this.J0) {
            this.x0.t(this.G0);
        }
    }

    public final void d1() {
        int i = this.Y0;
        if (i == -1 && this.Z0 == -1) {
            return;
        }
        this.x0.u(i, this.Z0, this.a1, this.b1);
    }

    public final void e1(long j, long j2, Format format, MediaFormat mediaFormat) {
        g gVar = this.i1;
        if (gVar != null) {
            gVar.a(j, j2, format, mediaFormat);
        }
    }

    public final void h1(MediaCodec mediaCodec, int i, int i2) {
        this.U0 = i;
        this.V0 = i2;
        float f2 = this.S0;
        this.X0 = f2;
        if (h0.a >= 21) {
            int i3 = this.R0;
            if (i3 == 90 || i3 == 270) {
                this.U0 = i2;
                this.V0 = i;
                this.X0 = 1.0f / f2;
            }
        } else {
            this.W0 = this.R0;
        }
        mediaCodec.setVideoScalingMode(this.I0);
    }

    public void j0(String str, long j, long j2) {
        this.x0.h(str, j, j2);
        this.E0 = M0(str);
        this.F0 = ((com.google.android.exoplayer2.mediacodec.a) e5.a.e(S())).m();
    }

    public void l0(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        this.T0 = mediaFormat;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        h1(mediaCodec, z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width"), z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height"));
    }

    public final void l1() {
        this.L0 = this.y0 > 0 ? SystemClock.elapsedRealtime() + this.y0 : -9223372036854775807L;
    }

    @CallSuper
    public void m0(long j) {
        if (!this.c1) {
            this.P0--;
        }
        while (true) {
            int i = this.h1;
            if (i == 0 || j < this.C0[0]) {
                return;
            }
            long[] jArr = this.B0;
            this.g1 = jArr[0];
            int i2 = i - 1;
            this.h1 = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.C0;
            System.arraycopy(jArr2, 1, jArr2, 0, this.h1);
            K0();
        }
    }

    @CallSuper
    public void n0(m3.e eVar) {
        if (!this.c1) {
            this.P0++;
        }
        this.f1 = Math.max(eVar.d, this.f1);
        if (h0.a >= 23 || !this.c1) {
            return;
        }
        f1(eVar.d);
    }

    public final void n1(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.H0;
            if (surface2 != null) {
                surface = surface2;
            } else {
                com.google.android.exoplayer2.mediacodec.a aVarS = S();
                if (aVarS != null && r1(aVarS)) {
                    surface = DummySurface.d(this.v0, aVarS.g);
                    this.H0 = surface;
                }
            }
        }
        if (this.G0 == surface) {
            if (surface == null || surface == this.H0) {
                return;
            }
            d1();
            c1();
            return;
        }
        this.G0 = surface;
        int state = getState();
        MediaCodec mediaCodecQ = Q();
        if (mediaCodecQ != null) {
            if (h0.a < 23 || surface == null || this.E0) {
                u0();
                g0();
            } else {
                m1(mediaCodecQ, surface);
            }
        }
        if (surface == null || surface == this.H0) {
            L0();
            K0();
            return;
        }
        d1();
        K0();
        if (state == 2) {
            l1();
        }
    }

    public boolean p0(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException {
        if (this.K0 == -9223372036854775807L) {
            this.K0 = j;
        }
        long j4 = j3 - this.g1;
        if (z && !z2) {
            s1(mediaCodec, i, j4);
            return true;
        }
        long j5 = j3 - j;
        if (this.G0 == this.H0) {
            if (!W0(j5)) {
                return false;
            }
            s1(mediaCodec, i, j4);
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j6 = jElapsedRealtime - this.Q0;
        boolean z3 = getState() == 2;
        if (this.L0 == -9223372036854775807L && j >= this.g1 && (!this.J0 || (z3 && q1(j5, j6)))) {
            long jNanoTime = System.nanoTime();
            e1(j4, jNanoTime, format, this.T0);
            if (h0.a >= 21) {
                j1(mediaCodec, i, j4, jNanoTime);
                return true;
            }
            i1(mediaCodec, i, j4);
            return true;
        }
        if (z3 && j != this.K0) {
            long jNanoTime2 = System.nanoTime();
            long jB = this.w0.b(j3, ((j5 - (jElapsedRealtime - j2)) * 1000) + jNanoTime2);
            long j7 = (jB - jNanoTime2) / 1000;
            boolean z4 = this.L0 != -9223372036854775807L;
            if (o1(j7, j2, z2) && Y0(mediaCodec, i, j4, j, z4)) {
                return false;
            }
            if (p1(j7, j2, z2)) {
                if (z4) {
                    s1(mediaCodec, i, j4);
                    return true;
                }
                P0(mediaCodec, i, j4);
                return true;
            }
            if (h0.a >= 21) {
                if (j7 < 50000) {
                    e1(j4, jB, format, this.T0);
                    j1(mediaCodec, i, j4, jB);
                    return true;
                }
            } else if (j7 < 30000) {
                if (j7 > 11000) {
                    try {
                        Thread.sleep((j7 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                e1(j4, jB, format, this.T0);
                i1(mediaCodec, i, j4);
                return true;
            }
        }
        return false;
    }

    public final boolean r1(com.google.android.exoplayer2.mediacodec.a aVar) {
        return h0.a >= 23 && !this.c1 && !M0(aVar.a) && (!aVar.g || DummySurface.c(this.v0));
    }

    public void s1(MediaCodec mediaCodec, int i, long j) {
        e0.a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        e0.c();
        ((MediaCodecRenderer) this).t0.f++;
    }

    public void t(Format[] formatArr, long j) throws ExoPlaybackException {
        if (this.g1 == -9223372036854775807L) {
            this.g1 = j;
        } else {
            int i = this.h1;
            if (i == this.B0.length) {
                e5.k.h("MediaCodecVideoRenderer", "Too many stream changes, so dropping offset: " + this.B0[this.h1 - 1]);
            } else {
                this.h1 = i + 1;
            }
            long[] jArr = this.B0;
            int i2 = this.h1;
            jArr[i2 - 1] = j;
            this.C0[i2 - 1] = this.f1;
        }
        super.t(formatArr, j);
    }

    public void t1(int i) {
        m3.d dVar = ((MediaCodecRenderer) this).t0;
        dVar.g += i;
        this.N0 += i;
        int i2 = this.O0 + i;
        this.O0 = i2;
        dVar.h = Math.max(i2, dVar.h);
        int i3 = this.z0;
        if (i3 <= 0 || this.N0 < i3) {
            return;
        }
        Z0();
    }

    @TargetApi(23)
    public static void m1(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    public boolean Y0(MediaCodec mediaCodec, int i, long j, long j2, boolean z) throws ExoPlaybackException {
        int iV = v(j2);
        if (iV == 0) {
            return false;
        }
        m3.d dVar = ((MediaCodecRenderer) this).t0;
        dVar.i++;
        int i2 = this.P0 + iV;
        if (z) {
            dVar.f += i2;
        } else {
            t1(i2);
        }
        N();
        return true;
    }

    public void f1(long j) {
        Format formatI0 = I0(j);
        if (formatI0 != null) {
            h1(Q(), formatI0.n, formatI0.o);
        }
        b1();
        ((MediaCodecRenderer) this).t0.e++;
        a1();
        m0(j);
    }

    public final void g1() {
        A0();
    }

    public void i1(MediaCodec mediaCodec, int i, long j) {
        b1();
        e0.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        e0.c();
        this.Q0 = SystemClock.elapsedRealtime() * 1000;
        ((MediaCodecRenderer) this).t0.e++;
        this.O0 = 0;
        a1();
    }

    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.J0 || (((surface = this.H0) != null && this.G0 == surface) || Q() == null || this.c1))) {
            this.L0 = -9223372036854775807L;
            return true;
        }
        if (this.L0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.L0) {
            return true;
        }
        this.L0 = -9223372036854775807L;
        return false;
    }

    @TargetApi(21)
    public void j1(MediaCodec mediaCodec, int i, long j, long j2) {
        b1();
        e0.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        e0.c();
        this.Q0 = SystemClock.elapsedRealtime() * 1000;
        ((MediaCodecRenderer) this).t0.e++;
        this.O0 = 0;
        a1();
    }

    public void k0(j3.e0 e0Var) throws ExoPlaybackException {
        super.k0(e0Var);
        Format format = e0Var.c;
        this.x0.l(format);
        this.S0 = format.r;
        this.R0 = format.q;
    }

    public void o(boolean z) throws ExoPlaybackException {
        boolean z2;
        super.o(z);
        int i = this.f21d1;
        int i2 = h().a;
        this.f21d1 = i2;
        if (i2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c1 = z2;
        if (i2 != i) {
            u0();
        }
        this.x0.k(((MediaCodecRenderer) this).t0);
        this.w0.e();
    }

    public boolean o1(long j, long j2, boolean z) {
        if (X0(j) && !z) {
            return true;
        }
        return false;
    }

    public void p(long j, boolean z) throws ExoPlaybackException {
        super.p(j, z);
        K0();
        this.K0 = -9223372036854775807L;
        this.O0 = 0;
        this.f1 = -9223372036854775807L;
        int i = this.h1;
        if (i != 0) {
            this.g1 = this.B0[i - 1];
            this.h1 = 0;
        }
        if (z) {
            l1();
        } else {
            this.L0 = -9223372036854775807L;
        }
    }

    public boolean p1(long j, long j2, boolean z) {
        if (W0(j) && !z) {
            return true;
        }
        return false;
    }

    public boolean q1(long j, long j2) {
        if (W0(j) && j2 > 100000) {
            return true;
        }
        return false;
    }

    public void r() {
        super.r();
        this.N0 = 0;
        this.M0 = SystemClock.elapsedRealtime();
        this.Q0 = SystemClock.elapsedRealtime() * 1000;
    }

    public void n() {
        this.f1 = -9223372036854775807L;
        this.g1 = -9223372036854775807L;
        this.h1 = 0;
        this.T0 = null;
        L0();
        K0();
        this.w0.d();
        this.e1 = null;
        try {
            super.n();
        } finally {
            this.x0.i(((MediaCodecRenderer) this).t0);
        }
    }

    public void s() {
        this.L0 = -9223372036854775807L;
        Z0();
        super.s();
    }
}
