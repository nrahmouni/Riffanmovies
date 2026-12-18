package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import e5.h0;
import e5.k;
import j3.k0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import l3.n;
import l3.o;
import o3.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class DefaultAudioSink implements AudioSink {
    public static boolean S;
    public static boolean T;
    public int A;
    public int B;
    public long C;
    public float D;
    public AudioProcessor[] E;
    public ByteBuffer[] F;

    @Nullable
    public ByteBuffer G;

    @Nullable
    public ByteBuffer H;
    public byte[] I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public n P;
    public boolean Q;
    public long R;

    @Nullable
    public final l3.e a;
    public final c b;
    public final boolean c;
    public final com.google.android.exoplayer2.audio.d d;
    public final j e;
    public final AudioProcessor[] f;
    public final AudioProcessor[] g;
    public final ConditionVariable h;
    public final com.google.android.exoplayer2.audio.b i;
    public final ArrayDeque<f> j;

    @Nullable
    public AudioSink.a k;

    @Nullable
    public AudioTrack l;

    @Nullable
    public d m;
    public d n;
    public AudioTrack o;
    public l3.d p;

    @Nullable
    public k0 q;
    public k0 r;
    public long s;
    public long t;

    @Nullable
    public ByteBuffer u;
    public int v;
    public long w;
    public long x;
    public long y;
    public long z;

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public /* synthetic */ InvalidAudioTrackTimestampException(String str, a aVar) {
            this(str);
        }

        public InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    public class a extends Thread {
        public final /* synthetic */ AudioTrack a;

        public a(AudioTrack audioTrack) {
            this.a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.a.flush();
                this.a.release();
            } finally {
                DefaultAudioSink.this.h.open();
            }
        }
    }

    public class b extends Thread {
        public final /* synthetic */ AudioTrack a;

        public b(AudioTrack audioTrack) {
            this.a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.a.release();
        }
    }

    public interface c {
        k0 a(k0 k0Var);

        AudioProcessor[] getAudioProcessors();

        long getMediaDuration(long j);

        long getSkippedOutputFrameCount();
    }

    public static final class d {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final boolean j;
        public final AudioProcessor[] k;

        public AudioTrack a(boolean z, l3.d dVar, int i) throws AudioSink.InitializationException {
            AudioTrack audioTrack;
            if (h0.a >= 21) {
                audioTrack = c(z, dVar, i);
            } else {
                int iP = h0.P(dVar.c);
                audioTrack = i == 0 ? new AudioTrack(iP, this.e, this.f, this.g, this.h, 1) : new AudioTrack(iP, this.e, this.f, this.g, this.h, 1, i);
            }
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new AudioSink.InitializationException(state, this.e, this.f, this.h);
        }

        public boolean b(d dVar) {
            return dVar.g == this.g && dVar.e == this.e && dVar.f == this.f;
        }

        @TargetApi(21)
        public final AudioTrack c(boolean z, l3.d dVar, int i) {
            AudioAttributes audioAttributesBuild = z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : dVar.a();
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.f).setEncoding(this.g).setSampleRate(this.e).build();
            int i2 = this.h;
            if (i == 0) {
                i = 0;
            }
            return new AudioTrack(audioAttributesBuild, audioFormatBuild, i2, 1, i);
        }

        public long d(long j) {
            return (j * ((long) this.e)) / 1000000;
        }

        public final int f() {
            if (this.a) {
                int minBufferSize = AudioTrack.getMinBufferSize(this.e, this.f, this.g);
                e5.a.f(minBufferSize != -2);
                return h0.q(minBufferSize * 4, ((int) d(250000L)) * this.d, (int) Math.max(minBufferSize, d(750000L) * ((long) this.d)));
            }
            int iS = DefaultAudioSink.s(this.g);
            if (this.g == 5) {
                iS *= 2;
            }
            return (int) ((((long) iS) * 250000) / 1000000);
        }

        public d(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, AudioProcessor[] audioProcessorArr) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7 == 0 ? f() : i7;
            this.i = z2;
            this.j = z3;
            this.k = audioProcessorArr;
        }

        public long e(long j) {
            return (j * 1000000) / ((long) this.e);
        }

        public long g(long j) {
            return (j * 1000000) / ((long) this.c);
        }
    }

    public static class e implements c {
        public final AudioProcessor[] a;
        public final h b;
        public final i c;

        public e(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new h(), new i());
        }

        public e(AudioProcessor[] audioProcessorArr, h hVar, i iVar) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.b = hVar;
            this.c = iVar;
            audioProcessorArr2[audioProcessorArr.length] = hVar;
            audioProcessorArr2[audioProcessorArr.length + 1] = iVar;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public k0 a(k0 k0Var) {
            this.b.q(k0Var.c);
            return new k0(this.c.d(k0Var.a), this.c.c(k0Var.b), k0Var.c);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public AudioProcessor[] getAudioProcessors() {
            return this.a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public long getMediaDuration(long j) {
            return this.c.b(j);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public long getSkippedOutputFrameCount() {
            return this.b.k();
        }
    }

    public static final class f {
        public final k0 a;
        public final long b;
        public final long c;

        public /* synthetic */ f(k0 k0Var, long j, long j2, a aVar) {
            this(k0Var, j, j2);
        }

        public f(k0 k0Var, long j, long j2) {
            this.a = k0Var;
            this.b = j;
            this.c = j2;
        }
    }

    public final class g implements com.google.android.exoplayer2.audio.b.a {
        public g() {
        }

        public /* synthetic */ g(DefaultAudioSink defaultAudioSink, a aVar) {
            this();
        }

        public void onInvalidLatency(long j) {
            k.h("AudioTrack", "Ignoring impossibly large audio latency: " + j);
        }

        public void onPositionFramesMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.t() + ", " + DefaultAudioSink.this.u();
            if (DefaultAudioSink.T) {
                throw new InvalidAudioTrackTimestampException(str, null);
            }
            k.h("AudioTrack", str);
        }

        public void onSystemTimeUsMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.t() + ", " + DefaultAudioSink.this.u();
            if (DefaultAudioSink.T) {
                throw new InvalidAudioTrackTimestampException(str, null);
            }
            k.h("AudioTrack", str);
        }

        public void onUnderrun(int i, long j) {
            if (DefaultAudioSink.this.k != null) {
                DefaultAudioSink.this.k.onUnderrun(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.R);
            }
        }
    }

    public DefaultAudioSink(@Nullable l3.e eVar, AudioProcessor[] audioProcessorArr) {
        this(eVar, audioProcessorArr, false);
    }

    @TargetApi(21)
    public static int G(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    public static int s(int i) {
        if (i == 5) {
            return 80000;
        }
        if (i == 6) {
            return 768000;
        }
        if (i == 7) {
            return 192000;
        }
        if (i == 8) {
            return 2250000;
        }
        if (i == 14) {
            return 3062500;
        }
        if (i == 17) {
            return 336000;
        }
        if (i == 18) {
            return 768000;
        }
        throw new IllegalArgumentException();
    }

    public final long n(long j) {
        long j2;
        long J;
        f fVarRemove = null;
        while (!this.j.isEmpty() && j >= this.j.getFirst().c) {
            fVarRemove = this.j.remove();
        }
        if (fVarRemove != null) {
            this.r = fVarRemove.a;
            this.t = fVarRemove.c;
            this.s = fVarRemove.b - this.C;
        }
        if (this.r.a == 1.0f) {
            return (j + this.s) - this.t;
        }
        if (this.j.isEmpty()) {
            j2 = this.s;
            J = this.b.getMediaDuration(j - this.t);
        } else {
            j2 = this.s;
            J = h0.J(j - this.t, this.r.a);
        }
        return j2 + J;
    }

    public final void p() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.E;
            if (i >= audioProcessorArr.length) {
                return;
            }
            AudioProcessor audioProcessor = audioProcessorArr[i];
            audioProcessor.flush();
            this.F[i] = audioProcessor.getOutput();
            i++;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.N = false;
        if (x() && this.i.p()) {
            this.o.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.N = true;
        if (x()) {
            this.i.t();
            this.o.play();
        }
    }

    public DefaultAudioSink(@Nullable l3.e eVar, AudioProcessor[] audioProcessorArr, boolean z) {
        this(eVar, new e(audioProcessorArr), z);
    }

    public static int q(int i, boolean z) {
        int i2 = h0.a;
        if (i2 <= 28 && !z) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (i2 <= 26 && "fugu".equals(h0.b) && !z && i == 1) {
            i = 2;
        }
        return h0.B(i);
    }

    public static int r(int i, ByteBuffer byteBuffer) {
        if (i == 14) {
            int iA = l3.a.a(byteBuffer);
            if (iA == -1) {
                return 0;
            }
            return l3.a.h(byteBuffer, iA) * 16;
        }
        if (i == 17) {
            return l3.b.c(byteBuffer);
        }
        if (i != 18) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    return o.e(byteBuffer);
                case CREATIVE_ATTRIBUTE_PROVOCATIVE_SUGGESTIVE_IMAGERY_VALUE:
                    return q.a(byteBuffer.get(byteBuffer.position()));
                default:
                    throw new IllegalStateException("Unexpected audio encoding: " + i);
            }
        }
        return l3.a.d(byteBuffer);
    }

    public static AudioTrack w(int i) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i);
    }

    public final void A() {
        AudioTrack audioTrack = this.l;
        if (audioTrack == null) {
            return;
        }
        this.l = null;
        new b(audioTrack).start();
    }

    public final void E() {
        AudioProcessor[] audioProcessorArr = this.n.k;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : audioProcessorArr) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.E = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.F = new ByteBuffer[size];
        p();
    }

    @TargetApi(21)
    public final int H(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (h0.a >= 26) {
            return audioTrack.write(byteBuffer, i, 1, j * 1000);
        }
        if (this.u == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.u = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.u.putInt(1431633921);
        }
        if (this.v == 0) {
            this.u.putInt(4, i);
            this.u.putLong(8, j * 1000);
            this.u.position(0);
            this.v = i;
        }
        int iRemaining = this.u.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.u, iRemaining, 1);
            if (iWrite < 0) {
                this.v = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iG = G(audioTrack, byteBuffer, i);
        if (iG < 0) {
            this.v = 0;
            return iG;
        }
        this.v -= iG;
        return iG;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void b(k0 k0Var) {
        d dVar = this.n;
        if (dVar != null && !dVar.j) {
            this.r = k0.e;
        } else {
            if (k0Var.equals(getPlaybackParameters())) {
                return;
            }
            if (x()) {
                this.q = k0Var;
            } else {
                this.r = k0Var;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void configure(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6) throws AudioSink.ConfigurationException {
        int[] iArr2;
        int i7;
        int i8;
        int i9;
        boolean z = false;
        if (h0.a < 21 && i2 == 8 && iArr == null) {
            iArr2 = new int[6];
            for (int i10 = 0; i10 < 6; i10++) {
                iArr2[i10] = i10;
            }
        } else {
            iArr2 = iArr;
        }
        boolean Z = h0.Z(i);
        boolean z2 = this.c && c(i2, 4) && h0.Y(i);
        AudioProcessor[] audioProcessorArr = z2 ? this.g : this.f;
        if (Z) {
            this.e.j(i5, i6);
            this.d.h(iArr2);
            AudioProcessor.a aVar = new AudioProcessor.a(i3, i2, i);
            for (AudioProcessor audioProcessor : audioProcessorArr) {
                try {
                    AudioProcessor.a aVarA = audioProcessor.a(aVar);
                    if (audioProcessor.isActive()) {
                        aVar = aVarA;
                    }
                } catch (AudioProcessor.UnhandledAudioFormatException e2) {
                    throw new AudioSink.ConfigurationException(e2);
                }
            }
            int i11 = aVar.a;
            i7 = aVar.b;
            i8 = aVar.c;
            i9 = i11;
        } else {
            i7 = i2;
            i8 = i;
            i9 = i3;
        }
        int iQ = q(i7, Z);
        if (iQ == 0) {
            throw new AudioSink.ConfigurationException("Unsupported channel count: " + i7);
        }
        int iN = Z ? h0.N(i, i2) : -1;
        int iN2 = Z ? h0.N(i8, i7) : -1;
        if (Z && !z2) {
            z = true;
        }
        d dVar = new d(Z, iN, i3, iN2, i9, iQ, i8, i4, Z, z, audioProcessorArr);
        if (x()) {
            this.m = dVar;
        } else {
            this.n = dVar;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void d(n nVar) {
        if (this.P.equals(nVar)) {
            return;
        }
        int i = nVar.a;
        float f2 = nVar.b;
        AudioTrack audioTrack = this.o;
        if (audioTrack != null) {
            if (this.P.a != i) {
                audioTrack.attachAuxEffect(i);
            }
            if (i != 0) {
                this.o.setAuxEffectSendLevel(f2);
            }
        }
        this.P = nVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void disableTunneling() {
        if (this.Q) {
            this.Q = false;
            this.O = 0;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void e(AudioSink.a aVar) {
        this.k = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void enableTunnelingV21(int i) {
        e5.a.f(h0.a >= 21);
        if (this.Q && this.O == i) {
            return;
        }
        this.Q = true;
        this.O = i;
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void f(l3.d dVar) {
        if (this.p.equals(dVar)) {
            return;
        }
        this.p = dVar;
        if (this.Q) {
            return;
        }
        flush();
        this.O = 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public k0 getPlaybackParameters() {
        k0 k0Var = this.q;
        if (k0Var != null) {
            return k0Var;
        }
        return !this.j.isEmpty() ? this.j.getLast().a : this.r;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean handleBuffer(ByteBuffer byteBuffer, long j) throws AudioSink.WriteException, AudioSink.InitializationException {
        ByteBuffer byteBuffer2 = this.G;
        e5.a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.m != null) {
            if (!o()) {
                return false;
            }
            if (this.m.b(this.n)) {
                this.n = this.m;
                this.m = null;
            } else {
                y();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            l(this.r, j);
        }
        if (!x()) {
            v(j);
            if (this.N) {
                play();
            }
        }
        if (!this.i.k(u())) {
            return false;
        }
        if (this.G == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            d dVar = this.n;
            if (!dVar.a && this.A == 0) {
                int iR = r(dVar.g, byteBuffer);
                this.A = iR;
                if (iR == 0) {
                    return true;
                }
            }
            if (this.q != null) {
                if (!o()) {
                    return false;
                }
                k0 k0Var = this.q;
                this.q = null;
                l(k0Var, j);
            }
            if (this.B == 0) {
                this.C = Math.max(0L, j);
                this.B = 1;
            } else {
                long jG = this.C + this.n.g(t() - this.e.h());
                if (this.B == 1 && Math.abs(jG - j) > 200000) {
                    k.c("AudioTrack", "Discontinuity detected [expected " + jG + ", got " + j + "]");
                    this.B = 2;
                }
                if (this.B == 2) {
                    long j2 = j - jG;
                    this.C += j2;
                    this.B = 1;
                    AudioSink.a aVar = this.k;
                    if (aVar != null && j2 != 0) {
                        aVar.onPositionDiscontinuity();
                    }
                }
            }
            if (this.n.a) {
                this.w += (long) byteBuffer.remaining();
            } else {
                this.x += (long) this.A;
            }
            this.G = byteBuffer;
        }
        if (this.n.i) {
            z(j);
        } else {
            F(this.G, j);
        }
        if (!this.G.hasRemaining()) {
            this.G = null;
            return true;
        }
        if (!this.i.j(u())) {
            return false;
        }
        k.h("AudioTrack", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void handleDiscontinuity() {
        if (this.B == 1) {
            this.B = 2;
        }
    }

    public final void l(k0 k0Var, long j) {
        this.j.add(new f(this.n.j ? this.b.a(k0Var) : k0.e, Math.max(0L, j), this.n.e(u()), null));
        E();
    }

    public final long m(long j) {
        return j + this.n.e(this.b.getSkippedOutputFrameCount());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023 */
    /* JADX WARN: Code duplicated, block: B:15:0x0027 */
    /* JADX WARN: Code duplicated, block: B:18:0x0033 */
    /* JADX WARN: Code duplicated, block: B:19:0x0034 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0034 -> B:9:0x0014). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions stack size limit reached
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    public final boolean o() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
        /*
            r9 = this;
            int r0 = r9.K
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L16
            com.google.android.exoplayer2.audio.DefaultAudioSink$d r0 = r9.n
            boolean r0 = r0.i
            if (r0 == 0) goto Lf
            r0 = r3
            goto L12
        Lf:
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r9.E
            int r0 = r0.length
        L12:
            r9.K = r0
        L14:
            r0 = r2
            goto L17
        L16:
            r0 = r3
        L17:
            int r4 = r9.K
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.E
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L3a
            r4 = r5[r4]
            if (r0 == 0) goto L2a
            r4.queueEndOfStream()
        L2a:
            r9.z(r7)
            boolean r0 = r4.isEnded()
            if (r0 != 0) goto L34
            return r3
        L34:
            int r0 = r9.K
            int r0 = r0 + r2
            r9.K = r0
            goto L14
        L3a:
            java.nio.ByteBuffer r0 = r9.H
            if (r0 == 0) goto L46
            r9.F(r0, r7)
            java.nio.ByteBuffer r0 = r9.H
            if (r0 == 0) goto L46
            return r3
        L46:
            r9.K = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.o():boolean");
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void playToEndOfStream() throws AudioSink.WriteException {
        if (!this.L && x() && o()) {
            y();
            this.L = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setVolume(float f2) {
        if (this.D != f2) {
            this.D = f2;
            B();
        }
    }

    public final long t() {
        d dVar = this.n;
        return dVar.a ? this.w / ((long) dVar.b) : this.x;
    }

    public final long u() {
        d dVar = this.n;
        return dVar.a ? this.y / ((long) dVar.d) : this.z;
    }

    public final void v(long j) throws AudioSink.InitializationException {
        this.h.block();
        AudioTrack audioTrackA = ((d) e5.a.e(this.n)).a(this.Q, this.p, this.O);
        this.o = audioTrackA;
        int audioSessionId = audioTrackA.getAudioSessionId();
        if (S && h0.a < 21) {
            AudioTrack audioTrack = this.l;
            if (audioTrack != null && audioSessionId != audioTrack.getAudioSessionId()) {
                A();
            }
            if (this.l == null) {
                this.l = w(audioSessionId);
            }
        }
        if (this.O != audioSessionId) {
            this.O = audioSessionId;
            AudioSink.a aVar = this.k;
            if (aVar != null) {
                aVar.onAudioSessionId(audioSessionId);
            }
        }
        l(this.r, j);
        com.google.android.exoplayer2.audio.b bVar = this.i;
        AudioTrack audioTrack2 = this.o;
        d dVar = this.n;
        bVar.s(audioTrack2, dVar.g, dVar.d, dVar.h);
        B();
        int i = this.P.a;
        if (i != 0) {
            this.o.attachAuxEffect(i);
            this.o.setAuxEffectSendLevel(this.P.b);
        }
    }

    public final boolean x() {
        return this.o != null;
    }

    public final void y() {
        if (this.M) {
            return;
        }
        this.M = true;
        this.i.g(u());
        this.o.stop();
        this.v = 0;
    }

    public final void z(long j) throws AudioSink.WriteException {
        ByteBuffer byteBuffer;
        int length = this.E.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.F[i - 1];
            } else {
                byteBuffer = this.G;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.a;
                }
            }
            if (i == length) {
                F(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.E[i];
                audioProcessor.queueInput(byteBuffer);
                ByteBuffer output = audioProcessor.getOutput();
                this.F[i] = output;
                if (output.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    public DefaultAudioSink(@Nullable l3.e eVar, c cVar, boolean z) {
        this.a = eVar;
        this.b = (c) e5.a.e(cVar);
        this.c = z;
        this.h = new ConditionVariable(true);
        this.i = new com.google.android.exoplayer2.audio.b(new g(this, null));
        com.google.android.exoplayer2.audio.d dVar = new com.google.android.exoplayer2.audio.d();
        this.d = dVar;
        j jVar = new j();
        this.e = jVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new com.google.android.exoplayer2.audio.g(), dVar, jVar);
        Collections.addAll(arrayList, cVar.getAudioProcessors());
        this.f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.g = new AudioProcessor[]{new com.google.android.exoplayer2.audio.e()};
        this.D = 1.0f;
        this.B = 0;
        this.p = l3.d.f;
        this.O = 0;
        this.P = new n(0, 0.0f);
        this.r = k0.e;
        this.K = -1;
        this.E = new AudioProcessor[0];
        this.F = new ByteBuffer[0];
        this.j = new ArrayDeque<>();
    }

    @TargetApi(21)
    public static void C(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }

    public static void D(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    public final void B() {
        if (x()) {
            if (h0.a >= 21) {
                C(this.o, this.D);
            } else {
                D(this.o, this.D);
            }
        }
    }

    public final void F(ByteBuffer byteBuffer, long j) throws AudioSink.WriteException {
        boolean z;
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.H;
        boolean z2 = true;
        int iG = 0;
        if (byteBuffer2 != null) {
            if (byteBuffer2 == byteBuffer) {
                z = true;
            } else {
                z = false;
            }
            e5.a.a(z);
        } else {
            this.H = byteBuffer;
            if (h0.a < 21) {
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = this.I;
                if (bArr == null || bArr.length < iRemaining) {
                    this.I = new byte[iRemaining];
                }
                int iPosition = byteBuffer.position();
                byteBuffer.get(this.I, 0, iRemaining);
                byteBuffer.position(iPosition);
                this.J = 0;
            }
        }
        int iRemaining2 = byteBuffer.remaining();
        if (h0.a < 21) {
            int iC = this.i.c(this.y);
            if (iC > 0) {
                iG = this.o.write(this.I, this.J, Math.min(iRemaining2, iC));
                if (iG > 0) {
                    this.J += iG;
                    byteBuffer.position(byteBuffer.position() + iG);
                }
            }
        } else if (this.Q) {
            if (j == -9223372036854775807L) {
                z2 = false;
            }
            e5.a.f(z2);
            iG = H(this.o, byteBuffer, iRemaining2, j);
        } else {
            iG = G(this.o, byteBuffer, iRemaining2);
        }
        this.R = SystemClock.elapsedRealtime();
        if (iG >= 0) {
            boolean z3 = this.n.a;
            if (z3) {
                this.y += (long) iG;
            }
            if (iG == iRemaining2) {
                if (!z3) {
                    this.z += (long) this.A;
                }
                this.H = null;
                return;
            }
            return;
        }
        throw new AudioSink.WriteException(iG);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean c(int i, int i2) {
        if (h0.Z(i2)) {
            if (i2 != 4 || h0.a >= 21) {
                return true;
            }
            return false;
        }
        l3.e eVar = this.a;
        if (eVar != null && eVar.e(i2) && (i == -1 || i <= this.a.d())) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
        if (x()) {
            this.w = 0L;
            this.x = 0L;
            this.y = 0L;
            this.z = 0L;
            this.A = 0;
            k0 k0Var = this.q;
            if (k0Var != null) {
                this.r = k0Var;
                this.q = null;
            } else if (!this.j.isEmpty()) {
                this.r = this.j.getLast().a;
            }
            this.j.clear();
            this.s = 0L;
            this.t = 0L;
            this.e.i();
            p();
            this.G = null;
            this.H = null;
            this.M = false;
            this.L = false;
            this.K = -1;
            this.u = null;
            this.v = 0;
            this.B = 0;
            if (this.i.i()) {
                this.o.pause();
            }
            AudioTrack audioTrack = this.o;
            this.o = null;
            d dVar = this.m;
            if (dVar != null) {
                this.n = dVar;
                this.m = null;
            }
            this.i.q();
            this.h.close();
            new a(audioTrack).start();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long getCurrentPositionUs(boolean z) {
        if (x() && this.B != 0) {
            return this.C + m(n(Math.min(this.i.d(z), this.n.e(u()))));
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean hasPendingData() {
        if (x() && this.i.h(u())) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean isEnded() {
        if (x() && (!this.L || hasPendingData())) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        flush();
        A();
        for (AudioProcessor audioProcessor : this.f) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.g) {
            audioProcessor2.reset();
        }
        this.O = 0;
        this.N = false;
    }
}
