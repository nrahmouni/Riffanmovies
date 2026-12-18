package sa;

import ak.r;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.esmoviecine.movie_es.R;
import da.l0;
import i9.y0;

/* JADX INFO: compiled from: VideoCommentPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class i extends PopupWindow {
    public b a;

    /* JADX INFO: compiled from: VideoCommentPop.java */
    public class a implements View.OnClickListener {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ y0 b;

        public a(TextView textView, y0 y0Var) {
            this.a = textView;
            this.b = y0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a.getText().equals(r.a().getResources().getString(R.string.text_delete))) {
                b bVar = i.this.a;
                if (bVar != null) {
                    bVar.a(this.b, 1);
                    return;
                }
                return;
            }
            b bVar2 = i.this.a;
            if (bVar2 != null) {
                bVar2.a(this.b, 2);
            }
        }
    }

    /* JADX INFO: compiled from: VideoCommentPop.java */
    public interface b {
        void a(y0 y0Var, int i);
    }

    public void a(b bVar) {
        this.a = bVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight(view.getResources().getDisplayMetrics().heightPixels - rect.bottom);
        super.showAsDropDown(view);
    }

    public i(Context context, y0 y0Var) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_comment, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_content);
        if (y0Var.c.getUser_id() == l0.Q()) {
            textView.setText(r.a().getResources().getString(R.string.text_delete));
        } else {
            textView.setText(r.a().getResources().getString(R.string.text_report));
        }
        textView.setOnClickListener(new a(textView, y0Var));
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-2);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.white));
    }
}
