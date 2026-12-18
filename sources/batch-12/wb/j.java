package wb;

import android.app.Activity;
import android.content.Context;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: ScarAdapterBase.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class j implements e {
    public zb.c a;
    public Map<String, yb.a> b = new ConcurrentHashMap();
    public yb.a c;
    public c<l> d;

    /* JADX INFO: compiled from: ScarAdapterBase.java */
    public class a implements Runnable {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.c.show(this.a);
        }
    }

    public void a(Context context, String str, UnityAdFormat unityAdFormat, zb.b bVar) {
        this.a.a(context, str, unityAdFormat, bVar);
    }

    public void b(Context context, boolean z, zb.b bVar) {
        this.a.b(context, z, bVar);
    }

    public void c(Context context, List<UnityAdFormat> list, zb.b bVar) {
        this.a.c(context, list, bVar);
    }

    public void e(Activity activity, String str, String str2) {
        yb.a aVar = this.b.get(str2);
        if (aVar != null) {
            this.c = aVar;
            k.a(new a(activity));
            return;
        }
        this.d.handleError(b.f(str2, str, "Could not find ad for placement '" + str2 + "'."));
    }

    public j(c<l> cVar) {
        this.d = cVar;
    }
}
