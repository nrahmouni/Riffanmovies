package com.facebook.video.heroplayer.exocustom;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public interface AO {
    @MetaExoPlayerCustomization("No longer in upstream exo")
    void A50(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i, Object obj);

    int A5k();

    int A5m(MediaCodec.BufferInfo bufferInfo);

    ByteBuffer A8B(int i);

    ByteBuffer A8W(int i);

    MediaFormat A8X();

    @MetaExoPlayerCustomization("Added in D39791066")
    Pair<Long, Integer> A8b();

    @MetaExoPlayerCustomization("Added in D39791066")
    int A9C();

    void AGY(int i, int i2, int i3, long j, int i4);

    void AGa(int i, int i2, C5N c5n, long j, int i3);

    void AGr();

    void AGx(int i, long j);

    void AGy(int i, boolean z);

    void AIq(AN an, Handler handler);

    void AIr(Surface surface);

    void AJ8(int i);

    void flush();

    @MetaExoPlayerCustomization("No longer in upstream exo")
    @Deprecated
    void reset();

    @MetaExoPlayerCustomization("No longer in upstream exo")
    void start();

    @MetaExoPlayerCustomization("No longer in upstream exo")
    @Deprecated
    void stop();
}
