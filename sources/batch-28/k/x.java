package k;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.yk.e.I1I;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.object.MainParams;
import com.yk.e.pl.OktVideoView;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.pl.PreloadManager;
import com.yk.e.util.AdLog;
import com.yk.e.util.AdPlayer;
import com.yk.e.util.IDUtil;
import com.yk.e.util.MainPreloadService;
import com.yk.e.util.StringUtil;
import java.util.Timer;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: compiled from: MainSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class x extends t {
    public int B;
    public TextView C;
    public Timer D;
    public MainSplashAdCallBack E;
    public Activity F;
    public GifImageView G;
    public AdPlayer H;
    public OktVideoView I;
    public ViewGroup L;
    public d M;
    public boolean J = false;
    public boolean K = false;
    public boolean N = false;
    public c O = new c();
    public Handler P = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: MainSplash.java */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        @SuppressLint({"SetTextI18n"})
        public final boolean handleMessage(Message message) {
            x xVar = x.this;
            int i = xVar.B;
            if (i <= 0) {
                x.P(xVar);
                x.X(x.this);
                x.this.E.onAdClose();
                return false;
            }
            xVar.B = i - 1;
            xVar.C.setText(IDUtil.getString(x.this.F, "main_skip") + " " + x.this.B);
            return false;
        }
    }

    /* JADX INFO: compiled from: MainSplash.java */
    public class b implements Runnable {

        /* JADX INFO: compiled from: MainSplash.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                x.this.E.onAdClose();
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MainSplashAdCallBack mainSplashAdCallBack = x.this.E;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdClick();
            }
            x.P(x.this);
            new Handler(Looper.getMainLooper()).postDelayed(new a(), 1000L);
        }
    }

    /* JADX INFO: compiled from: MainSplash.java */
    public class c implements View.OnClickListener {

        /* JADX INFO: compiled from: MainSplash.java */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                x.this.E.onAdClose();
            }
        }

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MainSplashAdCallBack mainSplashAdCallBack = x.this.E;
            if (mainSplashAdCallBack != null) {
                mainSplashAdCallBack.onAdClick();
            }
            x.P(x.this);
            x xVar = x.this;
            xVar.s(xVar.F, 1);
            new Handler(Looper.getMainLooper()).postDelayed(new a(), 1000L);
        }
    }

    /* JADX INFO: compiled from: MainSplash.java */
    public class d extends LinearLayout {
        public d(Activity activity) {
            super(activity);
            LayoutInflater.from(x.this.F).inflate(IDUtil.getLayoutID(x.this.F, "main_layout_okt_splash"), this);
        }

        @Override // android.view.View
        public final void onWindowVisibilityChanged(int i) {
            super.onWindowVisibilityChanged(i);
            x.this.getClass();
        }
    }

    public static void P(x xVar) {
        Timer timer = xVar.D;
        if (timer != null) {
            timer.cancel();
            xVar.D = null;
        }
        AdPlayer adPlayer = xVar.H;
        if (adPlayer != null) {
            adPlayer.release();
        }
    }

    public static void X(x xVar) {
        xVar.E.onAdComplete();
    }

    public final void K() {
        if (this.N) {
            p(aj.l.w(((j.d) this).i.webPrice));
            this.E.onAdLoaded();
            MainPreloadService.IL1Iii(this.F);
        }
    }

    @Override // k.t
    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.F = activity;
        this.E = aVar;
        this.L = viewGroup;
        d dVar = new d(this.F);
        this.M = dVar;
        this.G = (GifImageView) dVar.findViewById(IDUtil.getViewID(this.F, "main_im_gif_splash"));
        this.I = (OktVideoView) this.M.findViewById(IDUtil.getViewID(this.F, "main_splash_player_view"));
        TextView textView = (TextView) this.M.findViewById(IDUtil.getViewID(this.F, "main_txt_skip"));
        this.C = textView;
        textView.setOnClickListener(new r());
        this.M.setOnClickListener(this.O);
        this.N = false;
        try {
            if (StringUtil.isAppInstalled(this.F, ((j.d) this).i.packageName)) {
                x();
            } else {
                MainParams mainParams = ((j.d) this).i;
                this.B = mainParams.countDownTime;
                if (TextUtils.isEmpty(mainParams.videoUrl)) {
                    Activity activity2 = this.F;
                    String str = ((j.d) this).i.imgUrl;
                    new PreloadDownloadHandler().start(activity2, str, String.valueOf(System.currentTimeMillis()), new e0(this, activity2, str));
                } else {
                    this.G.setVisibility(8);
                    this.I.setVisibility(0);
                    PreloadManager.getInstance(this.F.getApplicationContext()).addSplashLoadTask(((j.d) this).i.videoUrl, (int) System.currentTimeMillis(), false, new s(this));
                    new Handler().postDelayed(new k.b(this), 60000L);
                }
            }
        } catch (Exception e) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("loadData MainSplash error, msg = ");
            sbIL1Iii.append(e.getMessage());
            AdLog.e(sbIL1Iii.toString(), e);
            v(e);
        }
    }

    @Override // k.t
    public final void N() {
        try {
            Activity activity = this.F;
            if (activity == null || activity.isFinishing()) {
                m("SplashAD activity is finish!");
                return;
            }
            if (!TextUtils.isEmpty(((j.d) this).i.videoUrl)) {
                this.H.play4PreLoad();
            }
            Y();
            this.L.removeAllViews();
            this.L.addView(this.M);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    public final void Y() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.C.getLayoutParams();
        layoutParams.width = StringUtil.dip2px(this.F, 60.0f);
        this.C.setLayoutParams(layoutParams);
        this.C.setText(IDUtil.getString(this.F, "main_skip") + " " + this.B);
        this.C.setVisibility(0);
        Timer timer = this.D;
        if (timer != null) {
            timer.cancel();
            this.D = null;
        }
        this.D = new Timer();
        this.D.schedule(new f0(this), 1000L, 1000L);
        if (this.N) {
            this.N = false;
            this.E.onAdShow(aj.l.f(null, ((j.d) this).e));
        }
        w(new b());
    }

    public static void Q(x xVar, Activity activity) {
        xVar.getClass();
        AdPlayer adPlayer = new AdPlayer();
        xVar.H = adPlayer;
        adPlayer.init(activity.getApplicationContext(), xVar.I, ((j.d) xVar).i.videoUrl);
        xVar.H.addFragmentLife(activity);
        xVar.H.setViewOnClickListener(xVar.O);
        xVar.H.setIPlayerCallback(new k.a(xVar));
        xVar.H.setIPreparedCallback(new a0(xVar));
        xVar.H.play(activity.getApplicationContext(), ((j.d) xVar).i.videoUrl, true);
        if (xVar.A) {
            xVar.H.hasVoice();
        } else {
            xVar.H.noVoice();
        }
    }
}
