package io.bidmachine.models;

import android.location.Location;
import androidx.annotation.Nullable;
import io.bidmachine.utils.Gender;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface TargetingInfo {
    @Nullable
    String getCity();

    @Nullable
    String getCountry();

    @Nullable
    Location getDeviceLocation();

    @Nullable
    Gender getGender();

    @Nullable
    String[] getKeywords();

    @Nullable
    String getStoreUrl();

    @Nullable
    Integer getUserAge();

    @Nullable
    Integer getUserBirthdayYear();

    @Nullable
    String getUserId();

    @Nullable
    String getZip();

    @Nullable
    Boolean isPaid();
}
