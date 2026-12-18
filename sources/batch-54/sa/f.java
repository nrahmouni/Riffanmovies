package sa;

import ak.o;
import ak.r;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import org.chromium.net.R;

/* JADX INFO: compiled from: ShowOneVideoPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f extends PopupWindow {
    public ImageView a;
    public TextView b;
    public Context c;
    public RecommandVideosEntity d;
    public RoundedImageView e;
    public TextView f;
    public TextView g;
    public c h;

    /* JADX INFO: compiled from: ShowOneVideoPop.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            da.i.a();
            f.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ShowOneVideoPop.java */
    public class b implements View.OnClickListener {
        public final /* synthetic */ RecommandVideosEntity a;

        public b(RecommandVideosEntity recommandVideosEntity) {
            this.a = recommandVideosEntity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c cVar = f.this.h;
            if (cVar != null) {
                cVar.a(this.a.getId());
            }
        }
    }

    /* JADX INFO: compiled from: ShowOneVideoPop.java */
    public interface c {
        void a(int i);
    }

    public void a(c cVar) {
        this.h = cVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public f(Context context, RecommandVideosEntity recommandVideosEntity) {
        super(context);
        this.c = context;
        this.d = recommandVideosEntity;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_show_once_video, (ViewGroup) null);
        this.a = (ImageView) viewInflate.findViewById(R.id.iv_feedback_close);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_feedback_submit);
        this.e = (RoundedImageView) viewInflate.findViewById(R.id.iv_image);
        this.f = (TextView) viewInflate.findViewById(R.id.tv_name);
        this.g = (TextView) viewInflate.findViewById(R.id.tv_actor);
        if (recommandVideosEntity != null && !o.b(recommandVideosEntity.getVod_pic()) && recommandVideosEntity.getVod_pic().startsWith("http")) {
            ua.c.c(context, recommandVideosEntity.getVod_pic(), R.drawable.ic_video_default, R.drawable.ic_video_default, this.e, false);
        }
        if (!o.b(recommandVideosEntity.getVod_name())) {
            this.f.setText(recommandVideosEntity.getVod_name());
        }
        if (o.b(recommandVideosEntity.getVod_actor())) {
            this.g.setText(r.a().getResources().getString(R.string.text_actor) + "：" + r.a().getResources().getString(R.string.text_unknow));
        } else {
            this.g.setText(r.a().getResources().getString(R.string.text_actor) + "：" + recommandVideosEntity.getVod_actor());
        }
        this.a.setOnClickListener(new a());
        this.b.setOnClickListener(new b(recommandVideosEntity));
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(false);
        setFocusable(false);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background1));
    }
}
