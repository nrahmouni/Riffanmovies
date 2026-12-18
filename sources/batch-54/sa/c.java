package sa;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mgs.carparking.ui.mine.share.ExtensionShareActivity;
import com.safedk.android.utils.Logger;
import da.l0;
import org.chromium.net.R;

/* JADX INFO: compiled from: ShowAdDownloadPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c extends PopupWindow {
    public ImageView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public RelativeLayout e;
    public LinearLayout f;
    public ImageView g;
    public Context h;
    public AnimationDrawable i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f46j;

    /* JADX INFO: compiled from: ShowAdDownloadPop.java */
    public class a implements View.OnClickListener {
        public final /* synthetic */ fa.h a;
        public final /* synthetic */ ea.c b;

        public a(fa.h hVar, ea.c cVar) {
            this.a = hVar;
            this.b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            fa.h hVar = this.a;
            if (hVar != null) {
                hVar.a();
            }
            ea.c cVar = this.b;
            if (cVar != null) {
                cVar.a();
            }
            c.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ShowAdDownloadPop.java */
    public class b implements View.OnClickListener {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c cVar = c.this;
            d dVar = cVar.f46j;
            if (dVar != null) {
                dVar.a(true, cVar.e, c.this.f, this.a);
            }
        }
    }

    /* JADX INFO: renamed from: sa.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ShowAdDownloadPop.java */
    public class ViewOnClickListenerC0020c implements View.OnClickListener {
        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p2 == null) {
                return;
            }
            p0.startActivity(p2);
        }

        public ViewOnClickListenerC0020c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(c.this.h, new Intent(c.this.h, (Class<?>) ExtensionShareActivity.class));
        }
    }

    /* JADX INFO: compiled from: ShowAdDownloadPop.java */
    public interface d {
        void a(boolean z, RelativeLayout relativeLayout, LinearLayout linearLayout, Context context);
    }

    public void d(d dVar) {
        this.f46j = dVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public c(Context context, fa.h hVar, ea.c cVar) {
        super(context);
        this.h = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_show_ad_download, (ViewGroup) null);
        this.a = (ImageView) viewInflate.findViewById(R.id.iv_feedback_close);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_feedback_submit);
        this.c = (TextView) viewInflate.findViewById(R.id.tv_extension_share);
        this.d = (TextView) viewInflate.findViewById(R.id.tv_tips);
        this.e = (RelativeLayout) viewInflate.findViewById(R.id.rl_show);
        this.f = (LinearLayout) viewInflate.findViewById(R.id.ll_loading);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.loadingImageView);
        this.g = imageView;
        this.i = (AnimationDrawable) imageView.getBackground();
        this.d.setText(context.getResources().getString(R.string.str_look_ad_tips2, l0.e() + ""));
        this.a.setOnClickListener(new a(hVar, cVar));
        this.b.setOnClickListener(new b(context));
        this.c.setOnClickListener(new ViewOnClickListenerC0020c());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(false);
        setFocusable(true);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background1));
    }
}
