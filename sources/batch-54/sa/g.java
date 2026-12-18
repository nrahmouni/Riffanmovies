package sa;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.db.AdNumShowDao;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import da.a0;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: compiled from: ShowVideoUpdatePop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class g extends PopupWindow {
    public TextView a;
    public TextView b;
    public Handler c;
    public Context d;
    public Activity e;
    public int f;
    public int g;

    /* JADX INFO: compiled from: ShowVideoUpdatePop.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.dismiss();
        }
    }

    public void b(List<AdInfoDetailEntry> list, Activity activity, View view, Handler handler, int i) {
        int i2;
        AdInfoDetailEntry adInfoDetailEntry = list.get(i);
        if (adInfoDetailEntry.getAd_source_id() == 1) {
            if (adInfoDetailEntry.getNum() <= 0) {
                AdNumShowDao.getInstance().updateUpdateIndex(i);
                return;
            }
            if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(15)) {
                AdNumShowDao.getInstance().updateUpdateIndex(i);
                return;
            }
            int i3 = i + 1;
            i2 = i3 != list.size() ? i3 : 0;
            list.get(i2);
            AdNumShowDao.getInstance().updateUpdateIndex(i2);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() <= 0) {
                AdNumShowDao.getInstance().updateUpdateIndex(i);
                return;
            }
            if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(16)) {
                AdNumShowDao.getInstance().updateUpdateIndex(i);
                return;
            }
            int i4 = i + 1;
            i2 = i4 != list.size() ? i4 : 0;
            list.get(i2);
            AdNumShowDao.getInstance().updateUpdateIndex(i2);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() <= 0) {
                AdNumShowDao.getInstance().updateUpdateIndex(i);
                a0.a(this, new ea.c(activity, adInfoDetailEntry.getSdk_ad_id() + ""), adInfoDetailEntry, activity, view, handler, this.f, this.g);
                return;
            }
            if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(85)) {
                AdNumShowDao.getInstance().updateUpdateIndex(i);
                a0.a(this, new ea.c(activity, adInfoDetailEntry.getSdk_ad_id() + ""), adInfoDetailEntry, activity, view, handler, this.f, this.g);
                return;
            }
            int i5 = i + 1;
            i2 = i5 != list.size() ? i5 : 0;
            AdInfoDetailEntry adInfoDetailEntry2 = list.get(i2);
            AdNumShowDao.getInstance().updateUpdateIndex(i2);
            a0.a(this, new ea.c(activity, adInfoDetailEntry2.getSdk_ad_id() + ""), adInfoDetailEntry2, activity, view, handler, this.f, this.g);
        }
    }

    public void a() {
        if (AppApplication.adInfoEntry.getAd_position_10() == null || AppApplication.adInfoEntry.getAd_position_10().size() <= 0) {
            return;
        }
        List ad_position_10 = AppApplication.adInfoEntry.getAd_position_10();
        int num = AdNumShowDao.getInstance().getNum(26);
        if (num >= ad_position_10.size() - 1) {
            b(ad_position_10, this.e, this.b, this.c, 0);
        } else {
            b(ad_position_10, this.e, this.b, this.c, num + 1);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + 100);
        super.showAsDropDown(view);
    }

    public g(Context context, Activity activity, int i, int i2) {
        super(context);
        this.c = new Handler();
        this.d = context;
        this.e = activity;
        this.f = i;
        this.g = i2;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_show_video_update, (ViewGroup) null);
        this.a = (TextView) viewInflate.findViewById(R.id.tv_cancel);
        this.b = (TextView) viewInflate.findViewById(R.id.tv_sure);
        this.a.setOnClickListener(new a());
        a();
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(false);
        setFocusable(true);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background1));
    }
}
