package sg.bigo.ads.api;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class SplashAdRequest extends b {

    @DrawableRes
    public final int h;
    public final String i;

    public static class Builder extends c<Builder, SplashAdRequest> {

        @DrawableRes
        private int mAppLogoResId;
        private String mAppName;

        /* JADX INFO: renamed from: createAdRequest, reason: from bridge method before code generation */
        public SplashAdRequest m180createAdRequest() {
            return new SplashAdRequest(((c) this).mSlotId, this.mAppLogoResId, this.mAppName, ((c) this).mServerBidPayload);
        }

        @NonNull
        public Builder withAppLogo(@DrawableRes int i) {
            this.mAppLogoResId = i;
            return this;
        }

        @NonNull
        public Builder withAppName(String str) {
            this.mAppName = str;
            return this;
        }
    }

    public SplashAdRequest(String str, @DrawableRes int i, String str2, String str3) {
        super(str, str3);
        this.h = i;
        this.i = str2;
    }

    public final int c() {
        return 12;
    }

    @Nullable
    public final Map<String, Object> d() {
        return null;
    }
}
