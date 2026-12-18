package sg.bigo.ads.core.f.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b {
    public final int a;
    public final int b;
    public final String c;

    @Nullable
    public final String d;
    public final String e;
    private final int f;
    private final int g;

    public b(int i, int i2, int i3, int i4, @NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.a = i;
        this.b = i2;
        this.g = i4;
        this.c = str;
        this.f = i3;
        this.d = str2;
        this.e = str3;
    }

    public final boolean a() {
        return TextUtils.equals(this.d, "application/javascript");
    }
}
