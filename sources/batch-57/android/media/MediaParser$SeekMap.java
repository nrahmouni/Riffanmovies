package android.media;

import android.annotation.NonNull;
import android.util.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class MediaParser$SeekMap {
    static {
        throw new NoClassDefFoundError();
    }

    public native /* synthetic */ long getDurationMicros();

    @NonNull
    public native /* synthetic */ Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> getSeekPoints(long j);

    public native /* synthetic */ boolean isSeekable();
}
