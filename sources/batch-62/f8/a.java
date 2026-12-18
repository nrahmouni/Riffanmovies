package f8;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.magical.ViewParams;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BuildRecycleItemViewParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a {
    public static final List<ViewParams> a = new ArrayList();

    public static void b(List<View> list, int i2, int i4, int i5) {
        if (i4 > 0) {
            while (i4 >= 1) {
                list.add(0, null);
                i4--;
            }
        }
        if (i5 < i2) {
            for (int i7 = (i2 - 1) - i5; i7 >= 1; i7--) {
                list.add(null);
            }
        }
    }

    public static void a() {
        List<ViewParams> list = a;
        if (list.size() > 0) {
            list.clear();
        }
    }

    public static void c(ViewGroup viewGroup, int i2) {
        int childCount;
        int count;
        int firstVisiblePosition;
        int lastVisiblePosition;
        ArrayList arrayList = new ArrayList();
        boolean z = viewGroup instanceof RecyclerView;
        if (z) {
            childCount = ((RecyclerView) viewGroup).getChildCount();
        } else {
            if (!(viewGroup instanceof ListView)) {
                throw new IllegalArgumentException(viewGroup.getClass().getCanonicalName() + " Must be " + RecyclerView.class + " or " + ListView.class);
            }
            childCount = ((ListView) viewGroup).getChildCount();
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt != null) {
                arrayList.add(childAt);
            }
        }
        if (z) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) ((RecyclerView) viewGroup).getLayoutManager();
            if (gridLayoutManager == null) {
                return;
            }
            count = gridLayoutManager.getItemCount();
            firstVisiblePosition = gridLayoutManager.findFirstVisibleItemPosition();
            lastVisiblePosition = gridLayoutManager.findLastVisibleItemPosition();
        } else {
            ListView listView = (ListView) viewGroup;
            ListAdapter adapter = listView.getAdapter();
            if (adapter == null) {
                return;
            }
            count = adapter.getCount();
            firstVisiblePosition = listView.getFirstVisiblePosition();
            lastVisiblePosition = listView.getLastVisiblePosition();
        }
        if (lastVisiblePosition > count) {
            lastVisiblePosition = count - 1;
        }
        b(arrayList, count, firstVisiblePosition, lastVisiblePosition);
        a.clear();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            View view = (View) arrayList.get(i5);
            ViewParams viewParams = new ViewParams();
            if (view == null) {
                viewParams.b(0);
                viewParams.c(0);
                viewParams.d(0);
                viewParams.a(0);
            } else {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                viewParams.b(iArr[0]);
                viewParams.c(iArr[1] - i2);
                viewParams.d(view.getWidth());
                viewParams.a(view.getHeight());
            }
            a.add(viewParams);
        }
    }

    public static ViewParams d(int i2) {
        List<ViewParams> list = a;
        if (list.size() > i2) {
            return list.get(i2);
        }
        return null;
    }
}
