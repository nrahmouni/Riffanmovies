package io.bidmachine.media3.exoplayer;

import android.content.Context;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Metadata;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Clock;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.analytics.PlayerId;
import io.bidmachine.media3.exoplayer.audio.AudioRendererEventListener;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.video.VideoRendererEventListener;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@UnstableApi
public final class DefaultRendererCapabilitiesList implements RendererCapabilitiesList {
    private final Renderer[] renderers;

    public static final class Factory implements RendererCapabilitiesList.Factory {
        private final RenderersFactory renderersFactory;

        public class a implements VideoRendererEventListener {
            public /* bridge */ /* synthetic */ void onDroppedFrames(int i, long j) {
                super.onDroppedFrames(i, j);
            }

            public /* bridge */ /* synthetic */ void onRenderedFirstFrame(Object obj, long j) {
                super.onRenderedFirstFrame(obj, j);
            }

            public /* bridge */ /* synthetic */ void onVideoCodecError(Exception exc) {
                super.onVideoCodecError(exc);
            }

            public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(String str, long j, long j2) {
                super.onVideoDecoderInitialized(str, j, j2);
            }

            public /* bridge */ /* synthetic */ void onVideoDecoderReleased(String str) {
                super.onVideoDecoderReleased(str);
            }

            public /* bridge */ /* synthetic */ void onVideoDisabled(DecoderCounters decoderCounters) {
                super.onVideoDisabled(decoderCounters);
            }

            public /* bridge */ /* synthetic */ void onVideoEnabled(DecoderCounters decoderCounters) {
                super.onVideoEnabled(decoderCounters);
            }

            public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(long j, int i) {
                super.onVideoFrameProcessingOffset(j, i);
            }

            public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
                super.onVideoInputFormatChanged(format, decoderReuseEvaluation);
            }

            public /* bridge */ /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
                super.onVideoSizeChanged(videoSize);
            }

            public a() {
            }
        }

        public class b implements AudioRendererEventListener {
            public /* bridge */ /* synthetic */ void onAudioCodecError(Exception exc) {
                super.onAudioCodecError(exc);
            }

            public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(String str, long j, long j2) {
                super.onAudioDecoderInitialized(str, j, j2);
            }

            public /* bridge */ /* synthetic */ void onAudioDecoderReleased(String str) {
                super.onAudioDecoderReleased(str);
            }

            public /* bridge */ /* synthetic */ void onAudioDisabled(DecoderCounters decoderCounters) {
                super.onAudioDisabled(decoderCounters);
            }

            public /* bridge */ /* synthetic */ void onAudioEnabled(DecoderCounters decoderCounters) {
                super.onAudioEnabled(decoderCounters);
            }

            public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
                super.onAudioInputFormatChanged(format, decoderReuseEvaluation);
            }

            public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(long j) {
                super.onAudioPositionAdvancing(j);
            }

            public /* bridge */ /* synthetic */ void onAudioSinkError(Exception exc) {
                super.onAudioSinkError(exc);
            }

            public /* bridge */ /* synthetic */ void onAudioTrackInitialized(AudioSink.AudioTrackConfig audioTrackConfig) {
                super.onAudioTrackInitialized(audioTrackConfig);
            }

            public /* bridge */ /* synthetic */ void onAudioTrackReleased(AudioSink.AudioTrackConfig audioTrackConfig) {
                super.onAudioTrackReleased(audioTrackConfig);
            }

            public /* bridge */ /* synthetic */ void onAudioUnderrun(int i, long j, long j2) {
                super.onAudioUnderrun(i, j, j2);
            }

            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
                super.onSkipSilenceEnabledChanged(z);
            }

            public b() {
            }
        }

        public Factory(Context context) {
            this.renderersFactory = new DefaultRenderersFactory(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$createRendererCapabilitiesList$0(CueGroup cueGroup) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$createRendererCapabilitiesList$1(Metadata metadata) {
        }

        /* JADX INFO: renamed from: createRendererCapabilitiesList, reason: from bridge method before code generation */
        public DefaultRendererCapabilitiesList m102createRendererCapabilitiesList() {
            return new DefaultRendererCapabilitiesList(this.renderersFactory.createRenderers(Util.createHandlerForCurrentOrMainLooper(), new a(), new b(), new yd.b(), new yd.c()));
        }

        public Factory(RenderersFactory renderersFactory) {
            this.renderersFactory = renderersFactory;
        }
    }

    private DefaultRendererCapabilitiesList(Renderer[] rendererArr) {
        this.renderers = (Renderer[]) Arrays.copyOf(rendererArr, rendererArr.length);
        for (int i = 0; i < rendererArr.length; i++) {
            this.renderers[i].init(i, PlayerId.UNSET, Clock.DEFAULT);
        }
    }

    public RendererCapabilities[] getRendererCapabilities() {
        RendererCapabilities[] rendererCapabilitiesArr = new RendererCapabilities[this.renderers.length];
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.renderers;
            if (i >= rendererArr.length) {
                return rendererCapabilitiesArr;
            }
            rendererCapabilitiesArr[i] = rendererArr[i].getCapabilities();
            i++;
        }
    }

    public void release() {
        for (Renderer renderer : this.renderers) {
            renderer.release();
        }
    }

    public int size() {
        return this.renderers.length;
    }
}
