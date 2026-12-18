package io.bidmachine.iab.vast;

import androidx.annotation.NonNull;
import com.vungle.ads.internal.signals.SignalKey;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class VastSpecError {
    private final int a;

    @NonNull
    public static final VastSpecError XML_PARSING = new VastSpecError(100);

    @NonNull
    public static final VastSpecError XML_VALIDATE = new VastSpecError(SignalKey.SESSION_ID);

    @NonNull
    public static final VastSpecError DURATION = new VastSpecError(202);

    @NonNull
    public static final VastSpecError GENERAL_WRAPPER = new VastSpecError(300);

    @NonNull
    public static final VastSpecError BAD_URI = new VastSpecError(301);

    @NonNull
    public static final VastSpecError EXCEEDED_WRAPPER_LIMIT = new VastSpecError(302);

    @NonNull
    public static final VastSpecError WRAPPER_RESPONSE_NO_AD = new VastSpecError(303);

    @NonNull
    public static final VastSpecError GENERAL_LINEAR = new VastSpecError(400);

    @NonNull
    public static final VastSpecError NO_FILE = new VastSpecError(401);

    @NonNull
    public static final VastSpecError BAD_FILE = new VastSpecError(403);

    @NonNull
    public static final VastSpecError SHOWING = new VastSpecError(405);

    @NonNull
    public static final VastSpecError GENERAL_COMPANION = new VastSpecError(600);

    @NonNull
    public static final VastSpecError UNKNOWN = new VastSpecError(900);

    private VastSpecError(int i2) {
        this.a = i2;
    }

    public int getCode() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return String.format("%s", Integer.valueOf(this.a));
    }
}
