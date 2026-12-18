package h7;

import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import fg.k;

/* JADX INFO: compiled from: RxView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {
    @NonNull
    @CheckResult
    public static k<Object> a(@NonNull View view) {
        g7.b.b(view, "view == null");
        return new b(view);
    }

    @NonNull
    @CheckResult
    public static k<Object> b(@NonNull View view) {
        g7.b.b(view, "view == null");
        return new c(view, g7.a.b);
    }
}
