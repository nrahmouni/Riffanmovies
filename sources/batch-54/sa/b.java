package sa;

import ak.r;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import org.chromium.net.R;

/* JADX INFO: compiled from: EditMineSexPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b extends PopupWindow {
    public LinearLayout a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public String f;
    public f g;

    /* JADX INFO: compiled from: EditMineSexPop.java */
    public class a implements View.OnClickListener {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.b.setTextColor(this.a.getResources().getColor(R.color.color_commen));
            b.this.c.setTextColor(this.a.getResources().getColor(R.color.color_text_commen1));
            b.this.e.setTextColor(this.a.getResources().getColor(R.color.color_text_commen1));
            b.this.dismiss();
            f fVar = b.this.g;
            if (fVar != null) {
                fVar.a(1);
            }
        }
    }

    /* JADX INFO: renamed from: sa.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EditMineSexPop.java */
    public class ViewOnClickListenerC0019b implements View.OnClickListener {
        public final /* synthetic */ Context a;

        public ViewOnClickListenerC0019b(Context context) {
            this.a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.b.setTextColor(this.a.getResources().getColor(R.color.color_text_commen1));
            b.this.c.setTextColor(this.a.getResources().getColor(R.color.color_commen));
            b.this.e.setTextColor(this.a.getResources().getColor(R.color.color_text_commen1));
            b.this.dismiss();
            f fVar = b.this.g;
            if (fVar != null) {
                fVar.a(2);
            }
        }
    }

    /* JADX INFO: compiled from: EditMineSexPop.java */
    public class c implements View.OnClickListener {
        public final /* synthetic */ Context a;

        public c(Context context) {
            this.a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.b.setTextColor(this.a.getResources().getColor(R.color.color_text_commen1));
            b.this.c.setTextColor(this.a.getResources().getColor(R.color.color_text_commen1));
            b.this.e.setTextColor(this.a.getResources().getColor(R.color.color_commen));
            b.this.dismiss();
            f fVar = b.this.g;
            if (fVar != null) {
                fVar.a(3);
            }
        }
    }

    /* JADX INFO: compiled from: EditMineSexPop.java */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: EditMineSexPop.java */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: EditMineSexPop.java */
    public interface f {
        void a(int i);
    }

    public void d(f fVar) {
        this.g = fVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public b(Context context, String str) {
        super(context);
        this.f = str;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_edit_mine_sex, (ViewGroup) null);
        this.a = (LinearLayout) viewInflate.findViewById(R.id.ll_top);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_boy);
        this.c = (TextView) viewInflate.findViewById(R.id.tv_girl);
        this.e = (TextView) viewInflate.findViewById(R.id.tv_secret);
        this.d = (TextView) viewInflate.findViewById(R.id.tv_cancel);
        if (str.equals(r.a().getResources().getString(R.string.str_man))) {
            this.b.setTextColor(context.getResources().getColor(R.color.color_commen));
            this.c.setTextColor(context.getResources().getColor(R.color.color_text_commen1));
            this.e.setTextColor(context.getResources().getColor(R.color.color_text_commen1));
        } else if (str.equals(r.a().getResources().getString(R.string.str_women))) {
            this.b.setTextColor(context.getResources().getColor(R.color.color_text_commen1));
            this.c.setTextColor(context.getResources().getColor(R.color.color_commen));
            this.e.setTextColor(context.getResources().getColor(R.color.color_text_commen1));
        } else if (str.equals(r.a().getResources().getString(R.string.str_secrecy))) {
            this.b.setTextColor(context.getResources().getColor(R.color.color_text_commen1));
            this.c.setTextColor(context.getResources().getColor(R.color.color_text_commen1));
            this.e.setTextColor(context.getResources().getColor(R.color.color_commen));
        }
        this.b.setOnClickListener(new a(context));
        this.c.setOnClickListener(new ViewOnClickListenerC0019b(context));
        this.e.setOnClickListener(new c(context));
        this.d.setOnClickListener(new d());
        this.a.setOnClickListener(new e());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background2));
    }
}
