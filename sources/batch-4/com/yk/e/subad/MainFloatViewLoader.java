package com.yk.e.subad;

import aj.j;
import android.app.Activity;
import android.view.ViewGroup;
import cj.b;
import cj.c;
import com.yk.e.MainSDK;
import com.yk.e.callBack.MainFloatViewCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import j.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MainFloatViewLoader extends a {
    public c llI;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public MainFloatViewCallback f4;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public float f2l1IIi1 = 1.0f;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public float f1L1l = 0.5f;

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int f3iILLl = 0;

    public class IL1Iii implements j.f {
        public final void IL1Iii(Object... objArr) {
            MainFloatViewLoader.this.startLoadData(objArr);
        }

        public IL1Iii() {
        }

        public final void IL1Iii(int i, String str) {
            MainFloatViewLoader mainFloatViewLoader = MainFloatViewLoader.this;
            mainFloatViewLoader.IL1Iii(i, str, mainFloatViewLoader.f4);
        }
    }

    public class ILil implements MainFloatViewCallback {
        public final b IL1Iii;
        public final MainFloatViewCallback ILil;

        public class I1I implements Runnable {
            public final /* synthetic */ int IL1Iii;
            public final /* synthetic */ String ILil;

            public I1I(int i, String str) {
                this.IL1Iii = i;
                this.ILil = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ILil iLil = ILil.this;
                MainFloatViewLoader.this.IL1Iii(this.IL1Iii, this.ILil, iLil.ILil);
            }
        }

        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainFloatViewCallback mainFloatViewCallback = ILil.this.ILil;
                if (mainFloatViewCallback != null) {
                    mainFloatViewCallback.onAdLoaded();
                }
            }
        }

        /* JADX INFO: renamed from: com.yk.e.subad.MainFloatViewLoader$ILil$ILil, reason: collision with other inner class name */
        public class RunnableC0004ILil implements Runnable {
            public RunnableC0004ILil() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainFloatViewCallback mainFloatViewCallback = ILil.this.ILil;
                if (mainFloatViewCallback != null) {
                    mainFloatViewCallback.onAdClick();
                }
            }
        }

        /* JADX INFO: renamed from: com.yk.e.subad.MainFloatViewLoader$ILil$I丨L, reason: invalid class name */
        public class IL implements Runnable {
            public final /* synthetic */ AdInfo IL1Iii;

            public IL(AdInfo adInfo) {
                this.IL1Iii = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainFloatViewCallback mainFloatViewCallback = ILil.this.ILil;
                if (mainFloatViewCallback != null) {
                    mainFloatViewCallback.onAdShow(this.IL1Iii);
                }
            }
        }

        /* JADX INFO: renamed from: com.yk.e.subad.MainFloatViewLoader$ILil$iI丨LLL1, reason: invalid class name */
        public class iILLL1 implements Runnable {
            public iILLL1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainFloatViewCallback mainFloatViewCallback = ILil.this.ILil;
                if (mainFloatViewCallback != null) {
                    mainFloatViewCallback.onAdClose();
                }
            }
        }

        /* JADX INFO: renamed from: com.yk.e.subad.MainFloatViewLoader$ILil$l丨Li1LL, reason: invalid class name */
        public class lLi1LL implements Runnable {
            public lLi1LL() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainFloatViewCallback mainFloatViewCallback = ILil.this.ILil;
                if (mainFloatViewCallback != null) {
                    mainFloatViewCallback.onAdHide();
                }
            }
        }

        public ILil(b bVar, MainFloatViewCallback mainFloatViewCallback) {
            this.IL1Iii = bVar;
            this.ILil = mainFloatViewCallback;
        }

        public final void onAdClick() {
            MainFloatViewLoader mainFloatViewLoader = MainFloatViewLoader.this;
            if (((a) mainFloatViewLoader).ILL) {
                return;
            }
            ((a) mainFloatViewLoader).ILL = true;
            this.IL1Iii.h("onAdClick");
            this.IL1Iii.d(2, null);
            ((a) MainFloatViewLoader.this).IL1Iii.runOnUiThread(new RunnableC0004ILil());
        }

        public final void onAdClose() {
            MainFloatViewLoader mainFloatViewLoader = MainFloatViewLoader.this;
            if (((a) mainFloatViewLoader).Ll丨1) {
                return;
            }
            ((a) mainFloatViewLoader).Ll丨1 = true;
            this.IL1Iii.h("onAdClose");
            this.IL1Iii.d(5, null);
            ((a) MainFloatViewLoader.this).IL1Iii.runOnUiThread(new iILLL1());
        }

        public final void onAdFail(int i, String str) {
            try {
                b bVar = this.IL1Iii;
                if (bVar != null) {
                    bVar.k();
                    this.IL1Iii.h("onAdFail = " + str);
                    this.IL1Iii.e(4, ((a) MainFloatViewLoader.this).LL1IL);
                    this.IL1Iii.b(0);
                }
                ((a) MainFloatViewLoader.this).IL1Iii.runOnUiThread(new I1I(i, str));
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
            }
        }

        public final void onAdHide() {
            this.IL1Iii.h("onAdHide");
            ((a) MainFloatViewLoader.this).IL1Iii.runOnUiThread(new lLi1LL());
        }

        public final void onAdLoaded() {
            this.IL1Iii.k();
            this.IL1Iii.e(8, ((a) MainFloatViewLoader.this).LL1IL);
            this.IL1Iii.b(1);
            MainFloatViewLoader mainFloatViewLoader = MainFloatViewLoader.this;
            if (((a) mainFloatViewLoader).ll丨L1ii) {
                return;
            }
            ((a) mainFloatViewLoader).ll丨L1ii = true;
            ((a) mainFloatViewLoader).iIlLiL = false;
            this.IL1Iii.h("onAdLoaded");
            MainFloatViewLoader.this.ILil();
            ((a) MainFloatViewLoader.this).IL1Iii.runOnUiThread(new IL1Iii());
        }

        public final void onAdShow(AdInfo adInfo) {
            MainFloatViewLoader mainFloatViewLoader = MainFloatViewLoader.this;
            if (!((a) mainFloatViewLoader).丨il) {
                ((a) mainFloatViewLoader).丨il = true;
                this.IL1Iii.h("onAdShow");
                this.IL1Iii.g(adInfo, ((a) MainFloatViewLoader.this).LL1IL);
            }
            ((a) MainFloatViewLoader.this).IL1Iii.runOnUiThread(new IL(adInfo));
        }
    }

    public boolean isExpired() {
        return false;
    }

    public void isKeep(boolean z) {
    }

    public final void IL1Iii(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("platform");
            byte b = -1;
            if (strOptString.hashCode() == 3809 && strOptString.equals("wx")) {
                b = 0;
            }
            if (b != 0) {
                this.llI = null;
            } else {
                this.llI = new c();
            }
            c cVar = this.llI;
            if (cVar == null) {
                IL1Iii(this.f4);
                return;
            }
            cVar.f(((a) this).IL1Iii);
            this.llI.j(((a) this).LL1IL);
            this.llI.i(jSONObject, 27, ((a) this).curAdType, ((a) this).adPlcID, ((a) this).iI丨LLL1);
            this.llI.getClass();
            this.llI.P(this.f2l1IIi1);
            this.llI.R(this.f1L1l);
            this.llI.S(this.f3iILLl);
            c cVar2 = this.llI;
            ILil iLil = new ILil(cVar2, this.f4);
            cVar2.t(iLil);
            this.llI.Q(((a) this).IL1Iii, iLil);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.f4);
        }
    }

    public void destroyFloatView() {
        c cVar = this.llI;
        if (cVar == null) {
            IL1Iii();
        } else {
            cVar.U();
            this.llI = null;
        }
    }

    public void hide() {
        MainFloatViewCallback mainFloatViewCallback;
        c cVar = this.llI;
        if (cVar == null) {
            IL1Iii();
            return;
        }
        ViewGroup viewGroup = cVar.G;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            if (((b) cVar).C || (mainFloatViewCallback = ((b) cVar).B) == null) {
                return;
            }
            mainFloatViewCallback.onAdHide();
        }
    }

    public void setExpressSize(int i) {
        this.f3iILLl = i;
    }

    public void setLocationX(float f2) {
        this.f2l1IIi1 = f2;
    }

    public void setLocationY(float f2) {
        this.f1L1l = f2;
    }

    public void show() {
        c cVar = this.llI;
        if (cVar != null) {
            cVar.Y();
        } else {
            IL1Iii();
        }
    }

    public MainFloatViewLoader(Activity activity, String str, MainFloatViewCallback mainFloatViewCallback) {
        ((a) this).curAdType = "float";
        ((a) this).IL1Iii = activity;
        ((a) this).adPlcID = str;
        ((a) this).I丨L = 27;
        this.f4 = mainFloatViewCallback;
    }

    public void loadAd() {
        super.loadAd();
        MainSDK.getInstance().reqFloatViewAd(((a) this).IL1Iii, 27, ((a) this).curAdType, ((a) this).adPlcID, new IL1Iii());
    }
}
