package io.bidmachine.iab.mraid;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class MraidNativeFeature {

    @NonNull
    public static final String FEATURE_SMS = "sms";

    @NonNull
    public static final String FEATURE_TEL = "tel";

    @NonNull
    public static final String FEATURE_INLINE_VIDEO = "inlineVideo";

    @NonNull
    public static final String FEATURE_CALENDAR = "calendar";

    @NonNull
    public static final String FEATURE_STORE_PICTURE = "storePicture";
    private static final String[] a = {FEATURE_SMS, FEATURE_TEL, FEATURE_INLINE_VIDEO, FEATURE_CALENDAR, FEATURE_STORE_PICTURE};

    private MraidNativeFeature() {
    }

    private static ArrayList a(MraidNativeFeatureManager mraidNativeFeatureManager) {
        ArrayList arrayList = new ArrayList();
        if (mraidNativeFeatureManager.isTelFeatureAvailable()) {
            arrayList.add(FEATURE_TEL);
        }
        if (mraidNativeFeatureManager.isSmsFeatureAvailable()) {
            arrayList.add(FEATURE_SMS);
        }
        if (mraidNativeFeatureManager.isInlineVideoFeatureAvailable()) {
            arrayList.add(FEATURE_INLINE_VIDEO);
        }
        if (mraidNativeFeatureManager.isCalendarFeatureAvailable()) {
            arrayList.add(FEATURE_CALENDAR);
        }
        if (mraidNativeFeatureManager.isStorePictureFeatureAvailable()) {
            arrayList.add(FEATURE_STORE_PICTURE);
        }
        return arrayList;
    }

    @NonNull
    public static String[] getSupportedFeatures(@NonNull Context context) {
        return (String[]) a(new MraidNativeFeatureManager(context, a)).toArray(new String[0]);
    }
}
