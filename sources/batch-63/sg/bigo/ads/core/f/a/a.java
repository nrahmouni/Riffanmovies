package sg.bigo.ads.core.f.a;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    public final List<C0017a> a = new ArrayList();
    public final List<C0017a> b = new ArrayList();

    /* JADX INFO: renamed from: sg.bigo.ads.core.f.a.a$a, reason: collision with other inner class name */
    public static final class C0017a {
        public final String a;
        public final String b;
        public final int c;
        public final int d;

        @Nullable
        public final String e;

        public C0017a(String str, int i, int i2, @Nullable String str2, String str3) {
            this.b = str;
            this.c = i;
            this.d = i2;
            this.e = str2;
            this.a = str3;
        }

        public final boolean a() {
            return !TextUtils.isEmpty(this.b);
        }

        public final boolean b() {
            return "image/jpeg".equalsIgnoreCase(this.e) || "image/png".equalsIgnoreCase(this.e);
        }

        public final boolean c() {
            return "image/gif".equalsIgnoreCase(this.e);
        }
    }

    public static C0017a a(List<C0017a> list) {
        if (list == null) {
            return null;
        }
        for (C0017a c0017a : list) {
            if (c0017a != null) {
                return c0017a;
            }
        }
        return null;
    }

    @Nullable
    public final C0017a a() {
        return a(this.a);
    }
}
