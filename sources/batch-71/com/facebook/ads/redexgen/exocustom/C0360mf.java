package com.facebook.ads.redexgen.exocustom;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.5N;
import com.facebook.ads.redexgen.X.AN;
import com.facebook.ads.redexgen.X.AO;
import com.facebook.ads.redexgen.X.Az;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0360mf implements AO {
    public static String[] A03 = {"TBh0kDiSO0F5FU8B8W6", "Wu96YBEbp5", "GXHkztSg0E", "SVf9uR0CS1ZMhrygTfVGTHtgONFy9fbr", "ToJtFxraFZDV0Nhg1oJyUAeavZbRFz0H", "e4ZNDN8Q6QOy3wABZV9fSILWPV6YlB7H", "vAs40s3kLNqKh27SimoH5s3SjKwld5mw", "MzWq8aWYtfnIiGPN6xqzLuzHDFClSOvg"};
    public ByteBuffer[] A00;
    public ByteBuffer[] A01;
    public final MediaCodec A02;

    @MetaExoPlayerCustomization("This constructor is private in Exo r2.18.6 and builder pattern should be used.This can be fixed after MediaCodecPool.Java dependency is removed.Because the Factory calls start before allocating the adapter it can call getInputBuffers here. Butdo not do it while the constructor is public because start hasn't been called yet.See S358180")
    public C0360mf(MediaCodec mediaCodec) {
        this.A02 = mediaCodec;
    }

    public final /* synthetic */ void A00(AN an, MediaCodec mediaCodec, long j, long j2) {
        an.ADL(this, j, j2);
    }

    @MetaExoPlayerCustomization("Override is customization due to dependency on MediaCodec[Audio/Video]Renderer")
    public final void A50(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i, Object obj) {
        this.A02.configure(mediaFormat, surface, mediaCrypto, i);
    }

    public final int A5k() {
        return this.A02.dequeueInputBuffer(0L);
    }

    public final int A5m(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.A02.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && 4a.A02 < 21) {
                this.A01 = this.A02.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    public final ByteBuffer A8B(int i) {
        if (4a.A02 >= 21) {
            return this.A02.getInputBuffer(i);
        }
        ByteBuffer[] byteBufferArr = this.A00;
        if (A03[0].length() == 9) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[2] = "7Nv94jZvV7";
        strArr[1] = "iAeXpyFDwx";
        return ((ByteBuffer[]) 4a.A0f(byteBufferArr))[i];
    }

    public final ByteBuffer A8W(int i) {
        if (4a.A02 >= 21) {
            return this.A02.getOutputBuffer(i);
        }
        return ((ByteBuffer[]) 4a.A0f(this.A01))[i];
    }

    public final MediaFormat A8X() {
        return this.A02.getOutputFormat();
    }

    @MetaExoPlayerCustomization("Added in D39791066")
    public final Pair<Long, Integer> A8b() {
        return new Pair<>(0L, 0);
    }

    @MetaExoPlayerCustomization("Added in D39791066")
    public final int A9C() {
        return 0;
    }

    public final void AGY(int i, int i2, int i3, long j, int i4) {
        this.A02.queueInputBuffer(i, i2, i3, j, i4);
    }

    public final void AGa(int i, int i2, 5N r10, long j, int i3) {
        this.A02.queueSecureInputBuffer(i, i2, r10.A00(), j, i3);
    }

    public final void AGr() {
        this.A00 = null;
        this.A01 = null;
        this.A02.release();
    }

    public final void AGx(int i, long j) {
        this.A02.releaseOutputBuffer(i, j);
    }

    public final void AGy(int i, boolean z) {
        this.A02.releaseOutputBuffer(i, z);
    }

    public final void AIq(AN an, Handler handler) {
        this.A02.setOnFrameRenderedListener(new Az(this, an), handler);
    }

    public final void AIr(Surface surface) {
        this.A02.setOutputSurface(surface);
    }

    public final void AJ8(int i) {
        this.A02.setVideoScalingMode(i);
    }

    public final void flush() {
        this.A02.flush();
    }

    @MetaExoPlayerCustomization
    public final void reset() {
        this.A02.reset();
    }

    @MetaExoPlayerCustomization("Could be revisited after upgrading MediaCodecRenderer")
    public final void start() {
        this.A02.start();
    }

    @MetaExoPlayerCustomization
    public final void stop() {
        this.A02.stop();
    }
}
