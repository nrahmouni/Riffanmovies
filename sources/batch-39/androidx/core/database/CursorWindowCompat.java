package androidx.core.database;

import android.database.CursorWindow;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.MotionEventCompat;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class CursorWindowCompat {

    @RequiresApi(15)
    public static class Api15Impl {
        @DoNotInline
        public static CursorWindow createCursorWindow(String str) {
            return new CursorWindow(str);
        }

        private Api15Impl() {
        }
    }

    @RequiresApi(MotionEventCompat.AXIS_RELATIVE_Y)
    public static class Api28Impl {
        @DoNotInline
        public static CursorWindow createCursorWindow(String str, long j2) {
            return new CursorWindow(str, j2);
        }

        private Api28Impl() {
        }
    }

    @NonNull
    public static CursorWindow create(@Nullable String str, long j2) {
        return Build.VERSION.SDK_INT >= 28 ? Api28Impl.createCursorWindow(str, j2) : Api15Impl.createCursorWindow(str);
    }

    private CursorWindowCompat() {
    }
}
