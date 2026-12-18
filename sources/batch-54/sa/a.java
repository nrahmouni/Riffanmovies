package sa;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import org.chromium.net.R;

/* JADX INFO: compiled from: EditMinePop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a extends PopupWindow {
    public LinearLayout a;
    public TextView b;
    public TextView c;
    public TextView d;
    public d e;

    /* JADX INFO: renamed from: sa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EditMinePop.java */
    public class ViewOnClickListenerC0018a implements View.OnClickListener {
        public ViewOnClickListenerC0018a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.dismiss();
            d dVar = a.this.e;
            if (dVar != null) {
                dVar.a(1);
            }
        }
    }

    /* JADX INFO: compiled from: EditMinePop.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.dismiss();
            d dVar = a.this.e;
            if (dVar != null) {
                dVar.a(2);
            }
        }
    }

    /* JADX INFO: compiled from: EditMinePop.java */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: EditMinePop.java */
    public interface d {
        void a(int i);
    }

    public void a(d dVar) {
        this.e = dVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public a(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_edit_mine, (ViewGroup) null);
        this.a = (LinearLayout) viewInflate.findViewById(R.id.ll_top);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_photo);
        this.c = (TextView) viewInflate.findViewById(R.id.tv_camera);
        this.d = (TextView) viewInflate.findViewById(R.id.tv_cancel);
        this.b.setOnClickListener(new ViewOnClickListenerC0018a());
        this.c.setOnClickListener(new b());
        this.a.setOnClickListener(new c());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background2));
    }
}
