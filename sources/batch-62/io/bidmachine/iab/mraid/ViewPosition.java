package io.bidmachine.iab.mraid;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@SuppressLint({"RtlHardcoded"})
public enum ViewPosition {
    TopLeft(51),
    TopCenter(49),
    TopRight(53),
    Center(17),
    BottomLeft(83),
    BottomCenter(81),
    BottomRight(85);

    private final int a;

    ViewPosition(int i2) {
        this.a = i2;
    }

    @NonNull
    public static ViewPosition fromJsString(@Nullable String str) {
        return fromJsString(str, TopRight);
    }

    public int getGravity() {
        return this.a;
    }

    @NonNull
    public static ViewPosition fromJsString(@Nullable String str, @NonNull ViewPosition viewPosition) {
        if (TextUtils.isEmpty(str)) {
            return viewPosition;
        }
        str.hashCode();
        switch (str) {
            case "center":
                return Center;
            case "top-right":
                return TopRight;
            case "top-left":
                return TopLeft;
            case "bottom-left":
                return BottomLeft;
            case "bottom-right":
                return BottomRight;
            case "bottom-center":
                return BottomCenter;
            case "top-center":
                return TopCenter;
            default:
                return viewPosition;
        }
    }
}
