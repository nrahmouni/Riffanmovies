package wb;

import android.app.Activity;
import android.content.Context;
import android.widget.RelativeLayout;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.List;

/* JADX INFO: compiled from: IScarAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface e {
    void a(Context context, String str, UnityAdFormat unityAdFormat, zb.b bVar);

    void b(Context context, boolean z, zb.b bVar);

    void c(Context context, List<UnityAdFormat> list, zb.b bVar);

    void d(Context context, yb.c cVar, g gVar);

    void e(Activity activity, String str, String str2);

    void f(Context context, RelativeLayout relativeLayout, yb.c cVar, int i, int i2, f fVar);

    void g(Context context, yb.c cVar, h hVar);
}
