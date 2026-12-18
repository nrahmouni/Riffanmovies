package pb;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import lb.e;

/* JADX INFO: compiled from: DesignUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a {

    /* JADX INFO: renamed from: pb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DesignUtil.java */
    public class C0008a implements AppBarLayout.OnOffsetChangedListener {
        public final /* synthetic */ nb.a a;

        public C0008a(nb.a aVar) {
            this.a = aVar;
        }

        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            this.a.j(i >= 0, appBarLayout.getTotalScrollRange() + i <= 0);
        }
    }

    public static void a(View view, e eVar, nb.a aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                eVar.c().b(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).addOnOffsetChangedListener(new C0008a(aVar));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
