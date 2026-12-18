package bn;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.out.MBNativeAdvancedHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: MintegralPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class y extends q {
    public Activity E;
    public MainMaterialCallback F;
    public MBNativeAdvancedHandler G;
    public View H;
    public String I = "";
    public String J = "";
    public String K = "";
    public String L = "";
    public a M = new a();
    public b N = new b();

    /* JADX INFO: compiled from: MintegralPauseInterstitial.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            y.this.Q();
            MainMaterialCallback mainMaterialCallback = y.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdClose();
            }
        }
    }

    /* JADX INFO: compiled from: MintegralPauseInterstitial.java */
    public class b implements NativeAdvancedAdListener {
        public final void closeFullScreen(MBridgeIds mBridgeIds) {
        }

        public final void onClose(MBridgeIds mBridgeIds) {
        }

        public final void onLeaveApp(MBridgeIds mBridgeIds) {
        }

        public final void showFullScreen(MBridgeIds mBridgeIds) {
        }

        public b() {
        }

        public final void onClick(MBridgeIds mBridgeIds) {
            y.this.F.onAdClick();
            y yVar = y.this;
            if (((q) yVar).C) {
                yVar.Q();
                y.this.F.onAdClose();
            }
        }

        public final void onLoadFailed(MBridgeIds mBridgeIds, String str) {
            y.this.B(str);
        }

        public final void onLoadSuccessed(MBridgeIds mBridgeIds) {
            if (y.this.G != null) {
                int layoutID = IDUtil.getLayoutID(y.this.E, "main_layout_native_mintergral");
                y yVar = y.this;
                yVar.H = LayoutInflater.from(yVar.E).inflate(layoutID, (ViewGroup) null);
                RelativeLayout relativeLayout = (RelativeLayout) y.this.H.findViewById(IDUtil.getViewID(y.this.E, "main_min_native_root_rl"));
                LinearLayout linearLayout = (LinearLayout) y.this.H.findViewById(IDUtil.getViewID(y.this.E, "main_min_native_content_ly"));
                ImageView imageView = (ImageView) y.this.H.findViewById(IDUtil.getViewID(y.this.E, "main_min_native_im_close"));
                if (y.this.G.getAdViewGroup() == null) {
                    y.this.B("Mintegral adView is null");
                    return;
                }
                linearLayout.addView(y.this.G.getAdViewGroup());
                imageView.setVisibility(0);
                imageView.setOnClickListener(y.this.M);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                y yVar2 = y.this;
                layoutParams.width = ((q) yVar2).A;
                layoutParams.height = ((q) yVar2).B;
                yVar2.H.setLayoutParams(layoutParams);
                y.this.F.onAdLoaded(y.this.H);
            }
        }

        public final void onLogImpression(MBridgeIds mBridgeIds) {
            y yVar = y.this;
            yVar.F.onAdShow(aj.l.f(null, ((j.d) yVar).e));
        }
    }

    public static void T(y yVar, int i, int i2) {
        int i3 = ((q) yVar).A;
        if (i3 == 0) {
            ((q) yVar).A = (((q) yVar).B * i) / i2;
        } else {
            int i4 = ((q) yVar).B;
            if (i4 == 0) {
                ((q) yVar).B = (i3 * i2) / i;
            } else {
                ((q) yVar).A = (int) (i * (i4 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(yVar.E);
        if (((q) yVar).A == 0 && ((q) yVar).B == 0) {
            ((q) yVar).A = screenWidth;
            ((q) yVar).B = (i2 * screenWidth) / i;
        }
        if (((q) yVar).A >= screenWidth) {
            ((q) yVar).A = screenWidth;
            ((q) yVar).B = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(yVar.E);
        if (((q) yVar).B >= screenHeight) {
            ((q) yVar).B = screenHeight;
            ((q) yVar).A = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(((q) yVar).A);
        AdLog.d(sbIL1Iii.toString());
        AdLog.d("expressHeight " + ((q) yVar).B);
    }

    public final void N(Activity activity, j.m.a aVar) {
        this.E = activity;
        this.F = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            String str = eVar.b;
            this.I = str;
            String str2 = eVar.a;
            this.J = str2;
            String str3 = eVar.c;
            this.K = str3;
            String str4 = eVar.f;
            this.L = str4;
            AdLog.i(String.format("appKey %s, appID %s, placementId %s, unitID %s", str, str2, str3, str4));
            ILil.IL1Iii(activity.getApplicationContext(), this.J, this.I, new p(this, activity));
            Constant.addFragmentListener(activity, new bn.b(this));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            B(e.getMessage());
        }
    }

    public final void Q() {
        try {
            View view = this.H;
            if (view != null) {
                aj.w.a(view);
            }
            MBNativeAdvancedHandler mBNativeAdvancedHandler = this.G;
            if (mBNativeAdvancedHandler != null) {
                mBNativeAdvancedHandler.release();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
