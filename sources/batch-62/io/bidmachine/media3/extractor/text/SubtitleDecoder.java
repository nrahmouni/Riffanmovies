package io.bidmachine.media3.extractor.text;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.decoder.Decoder;
import io.bidmachine.media3.decoder.DecoderException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
public interface SubtitleDecoder extends Decoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> {
    @Nullable
    /* synthetic */ Object dequeueInputBuffer() throws DecoderException;

    @Nullable
    /* synthetic */ Object dequeueOutputBuffer() throws DecoderException;

    /* synthetic */ void flush();

    /* synthetic */ String getName();

    /* synthetic */ void queueInputBuffer(Object obj) throws DecoderException;

    /* synthetic */ void release();

    /* synthetic */ void setOutputStartTimeUs(long j);

    void setPositionUs(long j);
}
