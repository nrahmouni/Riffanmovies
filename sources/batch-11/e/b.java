package e;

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
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: MintegralWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends q {
    public Activity K;
    public MainWdNativeAdCallback L;
    public MBNativeAdvancedHandler M;
    public String N = "";
    public String O = "";
    public String P = "";
    public String Q = "";
    public a R = new a();

    /* JADX INFO: compiled from: MintegralWorldNative.java */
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
            b.this.L.onAdClick();
        }

        public final void onClose(MBridgeIds mBridgeIds) {
            b.this.L.onAdClose();
        }

        public final void onLoadFailed(MBridgeIds mBridgeIds, String str) {
            b.this.B(str);
        }

        public final void onLoadSuccessed(MBridgeIds mBridgeIds) {
            if (b.this.M != null) {
                View viewInflate = LayoutInflater.from(b.this.K).inflate(IDUtil.getLayoutID(b.this.K, "main_layout_native_mintergral"), (ViewGroup) null);
                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(IDUtil.getViewID(b.this.K, "main_min_native_root_rl"));
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(IDUtil.getViewID(b.this.K, "main_min_native_content_ly"));
                if (b.this.M.getAdViewGroup() == null) {
                    b.this.B("Mintegral adView is null");
                    return;
                }
                linearLayout.addView(b.this.M.getAdViewGroup());
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                b bVar = b.this;
                layoutParams.width = ((q) bVar).A;
                layoutParams.height = ((q) bVar).B;
                viewInflate.setLayoutParams(layoutParams);
                b.this.L.onAdLoaded(viewInflate);
            }
        }

        public final void onLogImpression(MBridgeIds mBridgeIds) {
            b bVar = b.this;
            bVar.L.onAdShow(aj.l.f(null, ((j.d) bVar).e));
        }
    }

    public static void Y(b bVar, int i) {
        int i2 = ((q) bVar).A;
        if (i2 == 0) {
            ((q) bVar).A = (((q) bVar).B * (-1)) / i;
        } else {
            int i3 = ((q) bVar).B;
            if (i3 == 0) {
                ((q) bVar).B = (i2 * i) / (-1);
            } else {
                ((q) bVar).A = (int) ((-1) * (i3 / i));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(bVar.K);
        if (((q) bVar).A == 0 && ((q) bVar).B == 0) {
            ((q) bVar).A = screenWidth;
            ((q) bVar).B = (i * screenWidth) / (-1);
        }
        if (((q) bVar).A >= screenWidth) {
            ((q) bVar).A = screenWidth;
            ((q) bVar).B = (screenWidth * i) / (-1);
        }
        int screenHeight = ScreenUtil.getScreenHeight(bVar.K);
        if (((q) bVar).B >= screenHeight) {
            ((q) bVar).B = screenHeight;
            ((q) bVar).A = (screenHeight * (-1)) / i;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(((q) bVar).A);
        AdLog.d(sbIL1Iii.toString());
        AdLog.d("expressHeight " + ((q) bVar).B);
    }

    public final void O(Activity activity, j.n.a aVar) {
        this.K = activity;
        this.L = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            String str = eVar.b;
            this.N = str;
            String str2 = eVar.a;
            this.O = str2;
            String str3 = eVar.c;
            this.P = str3;
            String str4 = eVar.f;
            this.Q = str4;
            AdLog.i(String.format("appKey %s, appID %s, placementId %s, unitID %s", str, str2, str3, str4));
            ILil.IL1Iii(activity.getApplicationContext(), this.O, this.N, new o(this, activity));
            Constant.addFragmentListener(activity, new p(this));
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            B(e2.getMessage());
        }
    }
}
