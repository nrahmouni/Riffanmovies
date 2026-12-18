package i7;

import android.widget.TextView;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: RxTextView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b {
    @NonNull
    @CheckResult
    public static f7.a<c> a(@NonNull TextView textView) {
        g7.b.b(textView, "view == null");
        return new d(textView);
    }
}
