package chuangyuan.ycj.videolibrary.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import chuangyuan.ycj.videolibrary.R;
import chuangyuan.ycj.videolibrary.R$layout;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: BelowView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f103a;
    public PopupWindow b;
    public ListView c;
    public InterfaceC0000b d;
    public d e;

    /* JADX INFO: compiled from: BelowView.java */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (b.this.d == null || i == b.this.e.b()) {
                return;
            }
            b.this.d.a(i, b.this.e.getItem(i));
            b.this.e.c(i);
        }
    }

    /* JADX INFO: renamed from: chuangyuan.ycj.videolibrary.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BelowView.java */
    public interface InterfaceC0000b {
        void a(int i, String str);
    }

    public void c() {
        PopupWindow popupWindow = this.b;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.b.dismiss();
    }

    public void d(@Nullable InterfaceC0000b interfaceC0000b) {
        this.d = interfaceC0000b;
    }

    public void e(@NonNull View view, boolean z, int i) {
        if (this.b == null) {
            int dimension = (int) (view.getResources().getDimension(R.dimen.dp30) * this.e.getCount());
            this.e.c(i);
            PopupWindow popupWindow = new PopupWindow(this.f103a, -2, dimension, false);
            this.b = popupWindow;
            popupWindow.setOutsideTouchable(z);
            this.b.setBackgroundDrawable(new ColorDrawable(0));
            if (this.d != null) {
                this.c.setOnItemClickListener(new a());
            }
        }
        this.b.setSoftInputMode(0);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.b.showAtLocation(view, 0, iArr[0] - (view.getWidth() / 6), iArr[1] - this.b.getHeight());
    }

    public b(@NonNull Context context, @Nullable List<String> list) {
        View viewInflate = View.inflate(context, R$layout.simple_exo_belowview, null);
        this.f103a = viewInflate;
        this.c = (ListView) viewInflate.findViewById(R.id.list_item);
        this.e = new d(context, list == null ? Arrays.asList(context.getResources().getStringArray(R.array.exo_video_switch_text)) : list);
        this.c.measure(0, 0);
        this.c.setAdapter((ListAdapter) this.e);
    }
}
