package android.media.metrics;

import android.annotation.NonNull;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class TrackChangeEvent extends Event implements Parcelable {

    public final /* synthetic */ class Builder {
        static {
            throw new NoClassDefFoundError();
        }

        public /* synthetic */ Builder(int i) {
        }

        @NonNull
        public native /* synthetic */ TrackChangeEvent build();

        @NonNull
        public native /* synthetic */ Builder setAudioSampleRate(int i);

        @NonNull
        public native /* synthetic */ Builder setBitrate(int i);

        @NonNull
        public native /* synthetic */ Builder setChannelCount(int i);

        @NonNull
        public native /* synthetic */ Builder setCodecName(@NonNull String str);

        @NonNull
        public native /* synthetic */ Builder setContainerMimeType(@NonNull String str);

        @NonNull
        public native /* synthetic */ Builder setHeight(int i);

        @NonNull
        public native /* synthetic */ Builder setLanguage(@NonNull String str);

        @NonNull
        public native /* synthetic */ Builder setLanguageRegion(@NonNull String str);

        @NonNull
        public native /* synthetic */ Builder setSampleMimeType(@NonNull String str);

        @NonNull
        public native /* synthetic */ Builder setTimeSinceCreatedMillis(long j);

        @NonNull
        public native /* synthetic */ Builder setTrackChangeReason(int i);

        @NonNull
        public native /* synthetic */ Builder setTrackState(int i);

        @NonNull
        public native /* synthetic */ Builder setVideoFrameRate(float f);

        @NonNull
        public native /* synthetic */ Builder setWidth(int i);
    }

    static {
        throw new NoClassDefFoundError();
    }
}
