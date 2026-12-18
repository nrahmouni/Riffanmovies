package sa;

import ak.o;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.mgs.carparking.ui.channelcontent.SpecialDetailNewActivity;
import com.mgs.carparking.ui.homecontent.more.VideoMoreListActivity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.safedk.android.utils.Logger;
import j9.b0;
import me.jessyan.retrofiturlmanager.R;

/* JADX INFO: compiled from: ShowAppNoticePop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends PopupWindow {
    public ImageView a;
    public TextView b;
    public Context c;
    public TextView d;
    public AdInfoDetailEntry e;
    public c f;

    /* JADX INFO: compiled from: ShowAppNoticePop.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ShowAppNoticePop.java */
    public class b implements View.OnClickListener {
        public final /* synthetic */ AdInfoDetailEntry a;
        public final /* synthetic */ Context b;

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public b(AdInfoDetailEntry adInfoDetailEntry, Context context) {
            this.a = adInfoDetailEntry;
            this.b = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a.getJump_type() == 3 && !o.b(this.a.getJump_url())) {
                da.a.a(e.this.c, this.a.getJump_url());
            } else if (this.a.getJump_type() == 1) {
                Intent intent = new Intent(this.b, (Class<?>) VideoPlayDetailActivity.class);
                intent.putExtra("id", Integer.parseInt(this.a.getJump_url()));
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.b, intent);
            } else if (this.a.getJump_type() == 4) {
                Intent intent2 = new Intent(this.b, (Class<?>) VideoMoreListActivity.class);
                intent2.putExtra("videoTitle", this.a.getTitle());
                intent2.putExtra("videoModuleId", Integer.parseInt(this.a.getJump_url()));
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.b, intent2);
            } else if (this.a.getJump_type() == 7) {
                Intent intent3 = new Intent(this.b, (Class<?>) SpecialDetailNewActivity.class);
                intent3.putExtra("id", Integer.parseInt(this.a.getJump_url()));
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.b, intent3);
            } else if (this.a.getJump_type() > 100 && this.a.getJump_type() < 106) {
                nj.a.a().b(new b0(this.a.getJump_type()));
                e.this.dismiss();
            }
            if (this.a.is_allow_close() == 1) {
                e.this.dismiss();
            }
            c cVar = e.this.f;
            if (cVar != null) {
                cVar.a(true);
            }
        }
    }

    /* JADX INFO: compiled from: ShowAppNoticePop.java */
    public interface c {
        void a(boolean z);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public e(Context context, AdInfoDetailEntry adInfoDetailEntry) {
        super(context);
        this.c = context;
        this.e = adInfoDetailEntry;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_show_app_notice, (ViewGroup) null);
        this.a = (ImageView) viewInflate.findViewById(R.id.iv_feedback_close);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_submit);
        this.d = (TextView) viewInflate.findViewById(R.id.tv_content);
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        if (!o.b(adInfoDetailEntry.getTitle())) {
            textView.setText(adInfoDetailEntry.getTitle());
        }
        if (!o.b(adInfoDetailEntry.getContent())) {
            this.d.setText(adInfoDetailEntry.getContent());
        }
        this.b.setText(adInfoDetailEntry.getBtn_content());
        if (adInfoDetailEntry.is_allow_close() == 1) {
            this.a.setVisibility(0);
        } else {
            this.a.setVisibility(8);
        }
        this.a.setOnClickListener(new a());
        this.b.setOnClickListener(new b(adInfoDetailEntry, context));
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(false);
        setFocusable(false);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background1));
    }
}
