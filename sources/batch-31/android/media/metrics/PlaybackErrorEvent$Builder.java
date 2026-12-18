package android.media.metrics;

import android.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class PlaybackErrorEvent$Builder {
    static {
        throw new NoClassDefFoundError();
    }

    @NonNull
    public native /* synthetic */ PlaybackErrorEvent build();

    @NonNull
    public native /* synthetic */ PlaybackErrorEvent$Builder setErrorCode(int i);

    @NonNull
    public native /* synthetic */ PlaybackErrorEvent$Builder setException(@NonNull Exception exc);

    @NonNull
    public native /* synthetic */ PlaybackErrorEvent$Builder setSubErrorCode(int i);

    @NonNull
    public native /* synthetic */ PlaybackErrorEvent$Builder setTimeSinceCreatedMillis(long j);
}
