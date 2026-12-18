package i7;

import android.widget.TextView;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: TextViewTextChangeEvent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@AutoValue
public abstract class c {
    public abstract int a();

    public abstract int b();

    public abstract int d();

    @NonNull
    public abstract CharSequence e();

    @NonNull
    public abstract TextView f();

    @NonNull
    @CheckResult
    public static c c(@NonNull TextView textView, @NonNull CharSequence charSequence, int i, int i2, int i3) {
        return new a(textView, charSequence, i, i2, i3);
    }
}
