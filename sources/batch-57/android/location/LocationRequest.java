package android.location;

import android.annotation.NonNull;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class LocationRequest implements Parcelable {

    public final /* synthetic */ class Builder {
        static {
            throw new NoClassDefFoundError();
        }

        public /* synthetic */ Builder(long j) {
        }

        @NonNull
        public native /* synthetic */ LocationRequest build();

        @NonNull
        public native /* synthetic */ Builder setDurationMillis(long j);

        @NonNull
        public native /* synthetic */ Builder setMaxUpdateDelayMillis(long j);

        @NonNull
        public native /* synthetic */ Builder setMaxUpdates(int i);

        @NonNull
        public native /* synthetic */ Builder setMinUpdateDistanceMeters(float f);

        @NonNull
        public native /* synthetic */ Builder setMinUpdateIntervalMillis(long j);

        @NonNull
        public native /* synthetic */ Builder setQuality(int i);
    }

    static {
        throw new NoClassDefFoundError();
    }
}
