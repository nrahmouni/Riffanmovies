package io.bidmachine.media3.exoplayer.image;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.decoder.Decoder;
import io.bidmachine.media3.decoder.DecoderException;
import io.bidmachine.media3.decoder.DecoderInputBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@UnstableApi
public interface ImageDecoder extends Decoder<DecoderInputBuffer, ImageOutputBuffer, ImageDecoderException> {

    public interface Factory {
        public static final Factory DEFAULT = new BitmapFactoryImageDecoder.Factory();

        ImageDecoder createImageDecoder();

        int supportsFormat(Format format);
    }

    @Nullable
    /* synthetic */ Object dequeueInputBuffer() throws DecoderException;

    @Nullable
    /* JADX INFO: renamed from: dequeueOutputBuffer, reason: merged with bridge method [inline-methods] */
    ImageOutputBuffer m3dequeueOutputBuffer() throws ImageDecoderException;

    /* synthetic */ void flush();

    /* synthetic */ String getName();

    void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) throws ImageDecoderException;

    /* synthetic */ void release();

    /* synthetic */ void setOutputStartTimeUs(long j2);
}
