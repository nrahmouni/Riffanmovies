package l;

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
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: MintegralNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends r {
    public Activity A;
    public MainNativeAdCallBack B;
    public MBNativeAdvancedHandler C;
    public int D;
    public int E;
    public String F = "";
    public String G = "";
    public String H = "";
    public String I = "";
    public a J = new a();

    /* JADX INFO: compiled from: MintegralNative.java */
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
            b.this.B.onAdClick();
        }

        public final void onClose(MBridgeIds mBridgeIds) {
            b.this.B.onAdClose();
        }

        public final void onLoadFailed(MBridgeIds mBridgeIds, String str) {
            b.this.B(str);
        }

        public final void onLoadSuccessed(MBridgeIds mBridgeIds) {
            if (b.this.C != null) {
                View viewInflate = LayoutInflater.from(b.this.A).inflate(IDUtil.getLayoutID(b.this.A, "main_layout_native_mintergral"), (ViewGroup) null);
                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(IDUtil.getViewID(b.this.A, "main_min_native_root_rl"));
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(IDUtil.getViewID(b.this.A, "main_min_native_content_ly"));
                if (b.this.C.getAdViewGroup() == null) {
                    b.this.B("Mintegral adView is null");
                    return;
                }
                linearLayout.addView(b.this.C.getAdViewGroup());
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                layoutParams.width = b.this.D;
                layoutParams.height = b.this.E;
                viewInflate.setLayoutParams(layoutParams);
                b.this.B.onAdLoaded(viewInflate);
            }
        }

        public final void onLogImpression(MBridgeIds mBridgeIds) {
            b bVar = b.this;
            bVar.B.onAdShow(aj.l.f(null, ((j.d) bVar).e));
        }
    }

    public static void O(b bVar, int i, int i2) {
        int i3 = bVar.D;
        if (i3 == 0) {
            bVar.D = (bVar.E * i) / i2;
        } else {
            int i4 = bVar.E;
            if (i4 == 0) {
                bVar.E = (i3 * i2) / i;
            } else {
                bVar.D = (int) (i * (i4 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(bVar.A);
        if (bVar.D == 0 && bVar.E == 0) {
            bVar.D = screenWidth;
            bVar.E = (i2 * screenWidth) / i;
        }
        if (bVar.D >= screenWidth) {
            bVar.D = screenWidth;
            bVar.E = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(bVar.A);
        if (bVar.E >= screenHeight) {
            bVar.E = screenHeight;
            bVar.D = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(bVar.D);
        AdLog.d(sbIL1Iii.toString());
        AdLog.d("expressHeight " + bVar.E);
    }

    public final void L(Activity activity, int i, int i2, j.j.a aVar) {
        this.A = activity;
        this.B = aVar;
        this.D = i;
        this.E = i2;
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
            ILil.IL1Iii(activity.getApplicationContext(), this.G, this.F, new p(this, activity));
            Constant.addFragmentListener(activity, new q(this));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            B(e.getMessage());
        }
    }
}
