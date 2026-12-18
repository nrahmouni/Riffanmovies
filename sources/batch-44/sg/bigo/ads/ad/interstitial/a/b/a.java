package sg.bigo.ads.ad.interstitial.a.b;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface a {

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.a.b.a$a, reason: collision with other inner class name */
    public static final class C0023a {
        public Set<Integer> a = new HashSet();

        public final void a(sg.bigo.ads.api.core.c cVar, int i, long j2) {
            if (this.a.contains(Integer.valueOf(i))) {
                return;
            }
            this.a.add(Integer.valueOf(i));
            sg.bigo.ads.core.d.b.a(cVar, i, j2, null, -1, null, null);
        }

        public final void a(sg.bigo.ads.api.core.c cVar, int i, long j2, @Nullable String str, int i2, @Nullable String str2, @Nullable String str3) {
            if (this.a.contains(Integer.valueOf(i))) {
                return;
            }
            this.a.add(Integer.valueOf(i));
            sg.bigo.ads.core.d.b.a(cVar, i, j2, str, i2, str2, str3);
        }
    }

    @Nullable
    View a();

    void a(int i);

    void a(int i, int i2);

    boolean a(Context context);

    boolean b();

    void c();

    void d();

    void e();

    void f();
}
