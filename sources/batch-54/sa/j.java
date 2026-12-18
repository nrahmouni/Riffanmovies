package sa;

import ak.o;
import ak.r;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import org.chromium.net.R;

/* JADX INFO: compiled from: VideoDetailPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class j extends PopupWindow {
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public Context g;
    public Activity h;

    /* JADX INFO: compiled from: VideoDetailPop.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j.this.dismiss();
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + da.e.n(this.g));
        super.showAsDropDown(view);
    }

    public j(Activity activity, Context context, RecommandVideosEntity recommandVideosEntity) {
        super(context);
        this.g = context;
        this.h = activity;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail, (ViewGroup) null);
        this.a = (TextView) viewInflate.findViewById(R.id.tv_name);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_director);
        this.c = (TextView) viewInflate.findViewById(R.id.tv_actor);
        this.d = (TextView) viewInflate.findViewById(R.id.tv_time);
        this.e = (TextView) viewInflate.findViewById(R.id.tv_content);
        this.f = (TextView) viewInflate.findViewById(R.id.tv_intros);
        if (recommandVideosEntity != null && !o.b(recommandVideosEntity.getVod_name())) {
            this.a.setText(recommandVideosEntity.getVod_name());
            if (!o.b(recommandVideosEntity.getVod_director())) {
                this.b.setText(r.a().getResources().getString(R.string.text_director) + "：" + recommandVideosEntity.getVod_director());
            } else {
                this.b.setText(r.a().getResources().getString(R.string.text_director) + "：" + r.a().getResources().getString(R.string.text_unknow));
            }
            if (!o.b(recommandVideosEntity.getVod_actor())) {
                this.c.setText(r.a().getResources().getString(R.string.text_actor) + "：" + recommandVideosEntity.getVod_actor());
            } else {
                this.c.setText(r.a().getResources().getString(R.string.text_actor) + "：" + r.a().getResources().getString(R.string.text_unknow));
            }
            if (!o.b(recommandVideosEntity.getVod_year())) {
                this.d.setText(r.a().getResources().getString(R.string.text_year) + "：" + recommandVideosEntity.getVod_year());
            } else {
                this.d.setText(r.a().getResources().getString(R.string.text_year) + "：" + r.a().getResources().getString(R.string.text_unknow));
            }
            if (!o.b(recommandVideosEntity.getVod_blurb())) {
                this.e.setText(recommandVideosEntity.getVod_blurb());
                this.f.setVisibility(0);
            } else {
                this.e.setText(recommandVideosEntity.getVod_blurb());
                this.f.setVisibility(8);
            }
        }
        viewInflate.findViewById(R.id.rl_top).setOnClickListener(new a());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setAnimationStyle(R.style.pop_shop_anim);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background));
    }
}
