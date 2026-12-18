package io.bidmachine.ads.networks.gam.versions;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam.GAMLoader;
import io.bidmachine.ads.networks.gam.GAMUnitData;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.utils.version.Version;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class BaseVersionWrapper implements VersionWrapper {
    private final int minDeviceApiVersion;

    @NonNull
    private final Version versionForWhichCompiled;

    @Nullable
    public abstract /* synthetic */ InternalGAMAd createAd(@NonNull GAMLoader gAMLoader, @NonNull AdsFormat adsFormat, @NonNull GAMUnitData gAMUnitData);

    @Nullable
    public abstract /* synthetic */ Version getVersion() throws Throwable;

    public abstract /* synthetic */ void initialize(@NonNull Context context) throws Throwable;

    public abstract /* synthetic */ boolean isGAMPresent(@NonNull Context context);

    public int getMinDeviceApiVersion() {
        return this.minDeviceApiVersion;
    }

    @NonNull
    public Version getVersionForWhichCompiled() {
        return this.versionForWhichCompiled;
    }

    public BaseVersionWrapper(int i, @NonNull Version version) {
        this.minDeviceApiVersion = i;
        this.versionForWhichCompiled = version;
    }
}
