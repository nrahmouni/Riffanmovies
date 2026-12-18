package f;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.out.MBNativeAdvancedHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: MintegralBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q extends l {
    public Activity C;
    public MainBannerCallBack D;
    public MBNativeAdvancedHandler E;
    public String F = "";
    public String G = "";
    public String H = "";
    public String I = "";
    public a J = new a();

    /* JADX INFO: compiled from: MintegralBanner.java */
    public class a implements NativeAdvancedAdListener {
        public final void closeFullScreen(MBridgeIds mBridgeIds) {
        }

        public final void onLeaveApp(MBridgeIds mBridgeIds) {
        }

        public final void showFullScreen(MBridgeIds mBridgeIds) {
        }

        public a() {
        }

        public final void onClick(MBridgeIds mBridgeIds) {
            q.this.D.onAdClick();
        }

        public final void onClose(MBridgeIds mBridgeIds) {
            q.this.D.onAdClose();
        }

        public final void onLoadFailed(MBridgeIds mBridgeIds, String str) {
            q.this.B(str);
        }

        public final void onLoadSuccessed(MBridgeIds mBridgeIds) {
            if (q.this.E != null) {
                View viewInflate = LayoutInflater.from(q.this.C).inflate(IDUtil.getLayoutID(q.this.C, "main_layout_native_mintergral"), (ViewGroup) null);
                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(IDUtil.getViewID(q.this.C, "main_min_native_root_rl"));
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(IDUtil.getViewID(q.this.C, "main_min_native_content_ly"));
                if (q.this.E.getAdViewGroup() == null) {
                    q.this.B("Mintegral adView is null");
                    return;
                }
                aj.w.a(q.this.E.getAdViewGroup());
                linearLayout.addView(q.this.E.getAdViewGroup());
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                q qVar = q.this;
                layoutParams.width = qVar.A;
                layoutParams.height = qVar.B;
                viewInflate.setLayoutParams(layoutParams);
                q.this.D.onAdLoaded(viewInflate);
            }
        }

        public final void onLogImpression(MBridgeIds mBridgeIds) {
            q qVar = q.this;
            qVar.D.onAdShow(aj.l.f(null, ((j.d) qVar).e));
        }
    }

    public static void Q(q qVar, int i, int i2) {
        int i3 = qVar.A;
        if (i3 == 0) {
            qVar.A = (qVar.B * i) / i2;
        } else {
            int i5 = qVar.B;
            if (i5 == 0) {
                qVar.B = (i3 * i2) / i;
            } else {
                qVar.A = (int) (i * (i5 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(qVar.C);
        if (qVar.A == 0 && qVar.B == 0) {
            qVar.A = screenWidth;
            qVar.B = (i2 * screenWidth) / i;
        }
        if (qVar.A >= screenWidth) {
            qVar.A = screenWidth;
            qVar.B = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(qVar.C);
        if (qVar.B >= screenHeight) {
            qVar.B = screenHeight;
            qVar.A = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(qVar.A);
        AdLog.d(sbIL1Iii.toString());
        AdLog.d("expressHeight " + qVar.B);
    }

    @Override // f.l
    public final void M(Activity activity, j.k.a aVar) {
        this.C = activity;
        this.D = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            String str = eVar.b;
            this.F = str;
            String str2 = eVar.a;
            this.G = str2;
            String str3 = eVar.c;
            this.H = str3;
            String str4 = eVar.f;
            this.I = str4;
            AdLog.i(String.format("appKey %s, appID %s, placementId %s, unitID %s", str, str2, str3, str4));
            ILil.IL1Iii(activity.getApplicationContext(), this.G, this.F, new x(this, activity));
            Constant.addFragmentListener(activity, new w(this));
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            B(e2.getMessage());
        }
    }
}
