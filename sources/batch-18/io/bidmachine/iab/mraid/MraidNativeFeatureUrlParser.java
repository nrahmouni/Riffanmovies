package io.bidmachine.iab.mraid;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import pd.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class MraidNativeFeatureUrlParser {
    private final f a = new f();

    @Nullable
    public MraidCalendarEvent parseCalendarEvent(@NonNull Uri uri) {
        try {
            return this.a.a(Uri.decode(uri.getQueryParameter("eventJson")));
        } catch (Exception e2) {
            MraidLog.e("MraidNativeFeatureUrlParser", e2);
            return null;
        }
    }

    @Nullable
    public Uri parseStorePictureUri(@NonNull Uri uri) {
        try {
            return Uri.parse(Uri.decode(uri.getQueryParameter("url")));
        } catch (Exception e2) {
            MraidLog.e("MraidNativeFeatureUrlParser", e2);
            return null;
        }
    }

    @Nullable
    public MraidCalendarEvent parseCalendarEvent(@NonNull String str) {
        try {
            return parseCalendarEvent(Uri.parse(str));
        } catch (Exception e2) {
            MraidLog.e("MraidNativeFeatureUrlParser", e2);
            return null;
        }
    }

    @Nullable
    public Uri parseStorePictureUri(@NonNull String str) {
        try {
            return parseStorePictureUri(Uri.parse(str));
        } catch (Exception e2) {
            MraidLog.e("MraidNativeFeatureUrlParser", e2);
            return null;
        }
    }
}
