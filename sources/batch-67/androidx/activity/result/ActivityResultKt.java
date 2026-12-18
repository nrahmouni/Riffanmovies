package androidx.activity.result;

import android.content.Intent;
import wh.p;

/* JADX INFO: compiled from: ActivityResult.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ActivityResultKt {
    public static final int component1(ActivityResult activityResult) {
        p.g(activityResult, "<this>");
        return activityResult.getResultCode();
    }

    public static final Intent component2(ActivityResult activityResult) {
        p.g(activityResult, "<this>");
        return activityResult.getData();
    }
}
