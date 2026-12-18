package io.bidmachine.unified;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.Function;
import io.bidmachine.utils.data.DataRetriever;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface UnifiedMediationParams extends DataRetriever<String> {
    public static final String KEY_AD_LABEL = "adLabel";
    public static final String KEY_CACHE_CONTROL = "cacheControl";
    public static final String KEY_CLICK_URL = "clickUrl";
    public static final String KEY_CLOSE_BUTTON_CONTROL_ASSET = "close_button_control_asset";
    public static final String KEY_COMPANION_SKIP_OFFSET = "companionSkipOffset";
    public static final String KEY_COUNTDOWN_CONTROL_ASSET = "countdown_control_asset";
    public static final String KEY_CREATIVE_ADM = "creativeAdm";
    public static final String KEY_CREATIVE_ID = "creativeId";
    public static final String KEY_CTA = "cta";
    public static final String KEY_DESCRIPTION = "description";
    public static final String KEY_HEIGHT = "height";
    public static final String KEY_ICON_URL = "iconUrl";
    public static final String KEY_IMAGE_URL = "imageUrl";
    public static final String KEY_OM_SDK_ENABLED = "omsdk_enabled";
    public static final String KEY_PLACEHOLDER_TIMEOUT_SEC = "placeholderTimeoutSec";
    public static final String KEY_PRIVACY_SHEET = "privacySheet";
    public static final String KEY_PROGRESS_CONTROL_ASSET = "progress_control_asset";
    public static final String KEY_PROGRESS_DURATION = "progress_duration";
    public static final String KEY_R1 = "r1";
    public static final String KEY_R2 = "r2";
    public static final String KEY_RATING = "rating";
    public static final String KEY_RENDERING_CONFIGURATION = "rendering_configuration";
    public static final String KEY_SKIP_OFFSET = "skipOffset";
    public static final String KEY_STORE_URL = "store_url";
    public static final String KEY_TITLE = "title";
    public static final String KEY_USE_NATIVE_CLOSE = "useNativeClose";
    public static final String KEY_VIDEO_ADM = "videoAdm";
    public static final String KEY_VIDEO_URL = "videoUrl";
    public static final String KEY_VIEWABILITY_IGNORE_OVERLAP = "viewability_ignore_overlap";
    public static final String KEY_VIEWABILITY_IGNORE_WINDOW_FOCUS = "viewability_ignore_window_focus";
    public static final String KEY_VIEWABILITY_PIXEL_THRESHOLD = "viewability_pixel_threshold";
    public static final String KEY_VIEWABILITY_TIME_THRESHOLD_SEC = "viewability_time_threshold_sec";
    public static final String KEY_WIDTH = "width";

    /* synthetic */ boolean contains(@NonNull Object obj);

    /* bridge */ /* synthetic */ default boolean getBoolean(@NonNull Object obj) {
        return super.getBoolean(obj);
    }

    /* synthetic */ boolean getBoolean(@NonNull Object obj, boolean z);

    @Nullable
    /* bridge */ /* synthetic */ default Boolean getBooleanOrNull(@NonNull Object obj) {
        return super.getBooleanOrNull(obj);
    }

    @Nullable
    /* synthetic */ Boolean getBooleanOrNull(@NonNull Object obj, @Nullable Boolean bool);

    /* bridge */ /* synthetic */ default double getDouble(@NonNull Object obj) {
        return super.getDouble(obj);
    }

    /* synthetic */ double getDouble(@NonNull Object obj, double d);

    @Nullable
    /* bridge */ /* synthetic */ default Double getDoubleOrNull(@NonNull Object obj) {
        return super.getDoubleOrNull(obj);
    }

    @Nullable
    /* synthetic */ Double getDoubleOrNull(@NonNull Object obj, @Nullable Double d);

    /* bridge */ /* synthetic */ default float getFloat(@NonNull Object obj) {
        return super.getFloat(obj);
    }

    /* synthetic */ float getFloat(@NonNull Object obj, float f);

    @Nullable
    /* bridge */ /* synthetic */ default Float getFloatOrNull(@NonNull Object obj) {
        return super.getFloatOrNull(obj);
    }

    @Nullable
    /* synthetic */ Float getFloatOrNull(@NonNull Object obj, @Nullable Float f);

    /* bridge */ /* synthetic */ default int getInteger(@NonNull Object obj) {
        return super.getInteger(obj);
    }

    /* synthetic */ int getInteger(@NonNull Object obj, int i);

    @Nullable
    /* bridge */ /* synthetic */ default Integer getIntegerOrNull(@NonNull Object obj) {
        return super.getIntegerOrNull(obj);
    }

    @Nullable
    /* synthetic */ Integer getIntegerOrNull(@NonNull Object obj, @Nullable Integer num);

    @Nullable
    /* synthetic */ List getListOrNull(@NonNull Object obj);

    @Nullable
    /* synthetic */ Map getMapOrNull(@NonNull Object obj);

    @Nullable
    /* bridge */ /* synthetic */ default Object getObjectOrNull(@NonNull Object obj) {
        return super.getObjectOrNull(obj);
    }

    @Nullable
    /* synthetic */ Object getObjectOrNull(@NonNull Object obj, @Nullable Object obj2);

    @Nullable
    /* bridge */ /* synthetic */ default Object getOrNull(@NonNull Object obj) throws Exception {
        return super.getOrNull(obj);
    }

    @Nullable
    /* synthetic */ Object getOrNull(@NonNull Object obj, @Nullable Object obj2) throws Exception;

    @Nullable
    /* bridge */ /* synthetic */ default Object getOrNullSafely(@NonNull Object obj, @NonNull Function function) {
        return super.getOrNullSafely(obj, function);
    }

    @Nullable
    /* bridge */ /* synthetic */ default Object getOrNullSafely(@NonNull Object obj, @Nullable Object obj2, @NonNull Function function) {
        return super.getOrNullSafely(obj, obj2, function);
    }

    @Nullable
    /* bridge */ /* synthetic */ default String getStringOrNull(@NonNull Object obj) {
        return super.getStringOrNull(obj);
    }

    @Nullable
    /* synthetic */ String getStringOrNull(@NonNull Object obj, @Nullable String str);
}
