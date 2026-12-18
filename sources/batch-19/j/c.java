package j;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.yk.e.callBack.MainMRECCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubMainMRECAdLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c extends j.a {
    public MainMRECCallBack a;
    public int b;
    public int c;
    public h.i d;
    public MainMRECCallBack e;

    /* JADX INFO: compiled from: SubMainMRECAdLoader.java */
    public class a implements MainMRECCallBack {
        public h.i a;
        public MainMRECCallBack b;

        /* JADX INFO: renamed from: j.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainMRECAdLoader.java */
        public class RunnableC0007a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public RunnableC0007a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                c.this.IL1Iii(this.a, this.b, aVar.b);
                MainMRECCallBack mainMRECCallBack = c.this.e;
                if (mainMRECCallBack != null) {
                    mainMRECCallBack.onAdFail(this.a, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainMRECAdLoader.java */
        public class b implements Runnable {
            public final /* synthetic */ View a;

            public b(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMRECCallBack mainMRECCallBack = a.this.b;
                if (mainMRECCallBack != null) {
                    mainMRECCallBack.onAdLoaded(this.a);
                }
                MainMRECCallBack mainMRECCallBack2 = c.this.e;
                if (mainMRECCallBack2 != null) {
                    mainMRECCallBack2.onAdLoaded(this.a);
                }
            }
        }

        /* JADX INFO: renamed from: j.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubMainMRECAdLoader.java */
        public class RunnableC0008c implements Runnable {
            public RunnableC0008c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMRECCallBack mainMRECCallBack = a.this.b;
                if (mainMRECCallBack != null) {
                    mainMRECCallBack.onAdClick();
                }
                MainMRECCallBack mainMRECCallBack2 = c.this.e;
                if (mainMRECCallBack2 != null) {
                    mainMRECCallBack2.onAdClick();
                }
            }
        }

        /* JADX INFO: compiled from: SubMainMRECAdLoader.java */
        public class d implements Runnable {
            public final /* synthetic */ AdInfo a;

            public d(AdInfo adInfo) {
                this.a = adInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMRECCallBack mainMRECCallBack = a.this.b;
                if (mainMRECCallBack != null) {
                    mainMRECCallBack.onAdShow(this.a);
                }
                MainMRECCallBack mainMRECCallBack2 = c.this.e;
                if (mainMRECCallBack2 != null) {
                    mainMRECCallBack2.onAdShow(this.a);
                }
            }
        }

        /* JADX INFO: compiled from: SubMainMRECAdLoader.java */
        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MainMRECCallBack mainMRECCallBack = a.this.b;
                if (mainMRECCallBack != null) {
                    mainMRECCallBack.onAdClose();
                }
                MainMRECCallBack mainMRECCallBack2 = c.this.e;
                if (mainMRECCallBack2 != null) {
                    mainMRECCallBack2.onAdClose();
                }
            }
        }

        public a(h.i iVar, MainMRECCallBack mainMRECCallBack) {
            this.a = iVar;
            this.b = mainMRECCallBack;
        }

        public final void onAdClick() {
            c cVar = c.this;
            if (cVar.ILL) {
                return;
            }
            cVar.ILL = true;
            this.a.h("onAdClick");
            this.a.d(2, null);
            c.this.IL1Iii.runOnUiThread(new RunnableC0008c());
        }

        public final void onAdClose() {
            c cVar = c.this;
            if (cVar.f4Ll1) {
                return;
            }
            cVar.f4Ll1 = true;
            this.a.h("onAdClose");
            this.a.d(5, null);
            c.this.IL1Iii.runOnUiThread(new e());
        }

        public final void onAdFail(int i, String str) {
            this.a.k();
            this.a.h("onAdFail = " + str);
            this.a.e(4, c.this.LL1IL);
            this.a.b(0);
            c.this.IL1Iii.runOnUiThread(new RunnableC0007a(i, str));
        }

        public final void onAdLoaded(View view) {
            this.a.k();
            this.a.e(8, c.this.LL1IL);
            this.a.b(1);
            c cVar = c.this;
            if (cVar.f11llL1ii) {
                return;
            }
            cVar.f11llL1ii = true;
            cVar.iIlLiL = false;
            this.a.h("onAdLoaded");
            c.this.setRevenue(((f) this.a).x);
            c.this.ILil();
            c.this.IL1Iii.runOnUiThread(new b(view));
        }

        public final void onAdShow(AdInfo adInfo) {
            c cVar = c.this;
            if (cVar.f13il) {
                return;
            }
            cVar.f13il = true;
            this.a.h("onAdShow");
            this.a.g(adInfo, c.this.LL1IL);
            c.this.IL1Iii.runOnUiThread(new d(adInfo));
        }
    }

    @Override // j.a
    public final int getApiAdType() {
        return 31;
    }

    @Override // j.a
    public final void IL1Iii(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("platform");
            String strOptString2 = jSONObject.optString("offline_adv");
            byte b = -1;
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 3809) {
                if (iHashCode != 92668925) {
                    if (iHashCode == 1179703863 && strOptString.equals("applovin")) {
                        b = 1;
                    }
                } else if (strOptString.equals("admob")) {
                    b = 2;
                }
            } else if (strOptString.equals("wx")) {
                b = 0;
            }
            if (b == 0) {
                this.d = new h.h();
            } else if (b == 1) {
                this.d = new h.g();
            } else if (b == 2) {
                this.d = new h.a();
            } else if (TextUtils.isEmpty(strOptString2)) {
                this.d = null;
            } else {
                this.d = new h.h();
            }
            h.i iVar = this.d;
            if (iVar == null) {
                IL1Iii(this.a);
                return;
            }
            iVar.f(this.IL1Iii);
            this.d.j(this.LL1IL);
            this.d.i(jSONObject, 31, this.curAdType, this.adPlcID, this.f7iILLL1);
            this.d.L(this.b);
            this.d.N(this.c);
            h.i iVar2 = this.d;
            a aVar = new a(iVar2, this.a);
            iVar2.t(aVar);
            this.d.r(getLoadTimeOut());
            this.d.M(this.IL1Iii, aVar);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            IL1Iii(this.a);
        }
    }

    public final void a() {
        h.i iVar = this.d;
        if (iVar != null) {
            iVar.P();
        }
    }

    public final void b(bj.a.a aVar) {
        this.e = aVar;
    }

    public final void c() {
        h.i iVar = this.d;
        if (iVar != null) {
            iVar.C = false;
        }
    }

    public final void d() {
        h.i iVar = this.d;
        if (iVar != null) {
            iVar.O();
        }
    }

    @Override // j.a
    public final String getSubPlatform() {
        h.i iVar = this.d;
        return iVar != null ? iVar.l() : "";
    }

    @Override // j.a
    public final boolean isExpired() {
        return this.d == null;
    }

    @Override // j.a
    public final boolean isSupportAdCache() {
        h.i iVar = this.d;
        if (iVar != null) {
            return iVar.C();
        }
        return false;
    }

    public c(Activity activity, String str, bj.a.c cVar) {
        this.curAdType = "MREC";
        this.IL1Iii = activity;
        this.adPlcID = str;
        this.f1IL = 31;
        this.a = cVar;
    }

    @Override // j.a
    public final void loadAd() {
        super.loadAd();
        this.d = null;
    }
}
