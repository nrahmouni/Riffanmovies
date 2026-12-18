package io.bidmachine.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.internal.ads.k;
import com.google.android.gms.internal.ads.l;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.ui.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@UnstableApi
public final class DefaultAudioOffloadSupportProvider implements DefaultAudioSink.AudioOffloadSupportProvider {
    private static final String OFFLOAD_VARIABLE_RATE_SUPPORTED_KEY = "offloadVariableRateSupported";

    @Nullable
    private final Context context;
    private Boolean isOffloadVariableRateSupported;

    public DefaultAudioOffloadSupportProvider() {
        this(null);
    }

    @RequiresApi(29)
    public static final class a {
        private a() {
        }

        @DoNotInline
        public static AudioOffloadSupport getOffloadedPlaybackSupport(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
            if (!l.a(audioFormat, audioAttributes)) {
                return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
            }
            return new AudioOffloadSupport.Builder().setIsFormatSupported(true).setIsSpeedChangeSupported(z).build();
        }
    }

    @RequiresApi(R.styleable.PlayerView_rewind_icon)
    public static final class b {
        private b() {
        }

        @DoNotInline
        public static AudioOffloadSupport getOffloadedPlaybackSupport(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
            boolean z2;
            int iA = k.a(audioFormat, audioAttributes);
            if (iA == 0) {
                return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
            }
            AudioOffloadSupport.Builder builder = new AudioOffloadSupport.Builder();
            if (Util.SDK_INT > 32 && iA == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            return builder.setIsFormatSupported(true).setIsGaplessSupported(z2).setIsSpeedChangeSupported(z).build();
        }
    }

    public DefaultAudioOffloadSupportProvider(@Nullable Context context) {
        this.context = context;
    }

    private boolean isOffloadVariableRateSupported(@Nullable Context context) {
        AudioManager audioManager;
        Boolean bool = this.isOffloadVariableRateSupported;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            this.isOffloadVariableRateSupported = Boolean.FALSE;
        } else {
            String parameters = audioManager.getParameters(OFFLOAD_VARIABLE_RATE_SUPPORTED_KEY);
            this.isOffloadVariableRateSupported = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        }
        return this.isOffloadVariableRateSupported.booleanValue();
    }

    public AudioOffloadSupport getAudioOffloadSupport(Format format, io.bidmachine.media3.common.AudioAttributes audioAttributes) {
        Assertions.checkNotNull(format);
        Assertions.checkNotNull(audioAttributes);
        int i = Util.SDK_INT;
        if (i >= 29 && format.sampleRate != -1) {
            boolean zIsOffloadVariableRateSupported = isOffloadVariableRateSupported(this.context);
            int encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.sampleMimeType), format.codecs);
            if (encoding != 0 && i >= Util.getApiLevelThatAudioFormatIntroducedAudioEncoding(encoding)) {
                int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(format.channelCount);
                if (audioTrackChannelConfig == 0) {
                    return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
                }
                try {
                    AudioFormat audioFormat = Util.getAudioFormat(format.sampleRate, audioTrackChannelConfig, encoding);
                    if (i >= 31) {
                        return b.getOffloadedPlaybackSupport(audioFormat, audioAttributes.getAudioAttributesV21().audioAttributes, zIsOffloadVariableRateSupported);
                    }
                    return a.getOffloadedPlaybackSupport(audioFormat, audioAttributes.getAudioAttributesV21().audioAttributes, zIsOffloadVariableRateSupported);
                } catch (IllegalArgumentException unused) {
                    return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
                }
            }
            return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
        }
        return AudioOffloadSupport.DEFAULT_UNSUPPORTED;
    }
}
