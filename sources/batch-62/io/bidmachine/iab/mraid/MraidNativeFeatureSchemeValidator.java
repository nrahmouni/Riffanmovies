package io.bidmachine.iab.mraid;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class MraidNativeFeatureSchemeValidator {

    @NonNull
    public static final String SCHEME_CALENDAR = "calendar";

    @NonNull
    public static final String SCHEME_SMS = "sms";

    @NonNull
    public static final String SCHEME_STORE_PICTURE = "storePicture";

    @NonNull
    public static final String SCHEME_TEL = "tel";
    private final MraidNativeFeatureManager a;

    public MraidNativeFeatureSchemeValidator(MraidNativeFeatureManager mraidNativeFeatureManager) {
        this.a = mraidNativeFeatureManager;
    }

    public boolean a(String str) {
        if (str == null) {
            return true;
        }
        if (str.startsWith(SCHEME_SMS)) {
            return this.a.isSmsFeatureAvailable();
        }
        if (str.startsWith(SCHEME_TEL)) {
            return this.a.isTelFeatureAvailable();
        }
        if (str.startsWith(SCHEME_CALENDAR)) {
            return this.a.isCalendarFeatureAvailable();
        }
        if (str.startsWith(SCHEME_STORE_PICTURE)) {
            return this.a.isStorePictureFeatureAvailable();
        }
        return true;
    }
}
