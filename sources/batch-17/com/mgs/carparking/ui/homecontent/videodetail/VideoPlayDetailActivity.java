package com.mgs.carparking.ui.homecontent.videodetail;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.media.AudioManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.format.Formatter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableField;
import chuangyuan.ycj.videolibrary.widget.VideoPlayerView;
import com.bumptech.glide.Glide;
import com.esmoviecine.movie_es.R;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityVideoPlayDetailBinding;
import com.mgs.carparking.databinding.DialogClingOpenFloatBinding;
import com.mgs.carparking.databinding.PopLayoutVideoCommentItemBinding;
import com.mgs.carparking.databinding.PopLayoutVideoSeasonItemBinding;
import com.mgs.carparking.db.AdNumShowDao;
import com.mgs.carparking.db.VideoAdLookDao;
import com.mgs.carparking.db.VideoLookHistoryDao;
import com.mgs.carparking.db.VideoShareDao;
import com.mgs.carparking.db.VideoSkipDao;
import com.mgs.carparking.db.VideoStayTimeDao;
import com.mgs.carparking.dbtable.VideoCollectionEntry;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.dbtable.VideoShareEntry;
import com.mgs.carparking.dbtable.VideoSkipEntry;
import com.mgs.carparking.dbtable.VideoStayTimeEntry;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.mgs.carparking.netbean.BarrageListEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.VideoBean;
import com.mgs.carparking.netbean.VideoShareDataEntry;
import com.mgs.carparking.ui.MainActivity;
import com.mgs.carparking.ui.channelcontent.SpecialDetailNewActivity;
import com.mgs.carparking.ui.login.LoginActivity;
import com.mgs.carparking.ui.mine.share.ExtensionShareActivity;
import com.mgs.carparking.ui.web.WebActivity;
import com.mgs.carparking.widgets.dialog.BarrageDialog;
import com.mgs.carparking.widgets.dialog.BarrageHorizonalDialog;
import com.mgs.carparking.widgets.dialog.ClingDeviceDialog;
import com.mgs.carparking.widgets.dialog.ShareDialog;
import com.safedk.android.utils.Logger;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import da.a0;
import da.d0;
import da.l0;
import j9.c0;
import j9.e0;
import j9.f0;
import j9.g0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.crash.CustomActivityOnCrash;
import okhttp3.Response;
import q9.b0;
import q9.h0;
import q9.i0;
import q9.j0;
import q9.k0;
import q9.m0;
import q9.n0;
import q9.o0;
import q9.p0;
import q9.q0;
import q9.r0;
import q9.s0;
import q9.t0;
import q9.u0;
import q9.v0;
import q9.w0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class VideoPlayDetailActivity extends BaseActivity<ActivityVideoPlayDetailBinding, VIDEOPLAYDETAILVIEWMODEL> implements View.OnClickListener {
    public VideoLookHistoryEntry C;
    public ImageView C0;
    public VideoSkipEntry D;
    public ImageView D0;
    public fa.c E;
    public DanmakuContext E0;
    public fa.h F;
    public dj.f F0;
    public ea.c G;
    public hj.a G0;
    public LinearLayout H;
    public LinearLayout I;
    public AdInfoDetailEntry I0;
    public LinearLayout J;
    public TextView J0;
    public ImageView K;
    public TextView K0;
    public ImageView L;
    public LinearLayout L0;
    public ImageView M;
    public LinearLayout M0;
    public ImageView N;
    public ImageView O;
    public ImageView P;
    public ImageView Q;
    public x.l Q0;
    public ImageView R;
    public fa.d R0;
    public ImageView S;
    public ProgressBar T;
    public ProgressBar U;
    public ImageView V;
    public TextView W;
    public TextView X;
    public TextView Y;
    public TextView Z;
    public TextView a0;
    public ConstraintLayout b0;
    public RelativeLayout c0;
    public RelativeLayout d0;
    public AppCompatTextView e0;
    public t.a f;
    public AudioManager f0;
    public RecommandVideosEntity g;
    public CommentListAdapter g0;
    public TvAndComicAdapter h0;
    public sa.j i;
    public VarietyAdapter i0;
    public com.mgs.carparking.widgets.dialog.k j;
    public RelativeLayout j0;
    public com.mgs.carparking.widgets.dialog.i k;
    public PopupWindow k0;
    public com.mgs.carparking.widgets.dialog.g l;
    public PopLayoutVideoCommentItemBinding l0;
    public com.mgs.carparking.widgets.dialog.b m;
    public com.mgs.carparking.widgets.dialog.f n;
    public com.mgs.carparking.widgets.dialog.c o;
    public com.mgs.carparking.widgets.dialog.m p;
    public VideoShareDataEntry p0;
    public com.mgs.carparking.widgets.dialog.d q;
    public sa.d q0;
    public com.mgs.carparking.widgets.dialog.e r;
    public sa.g r0;
    public com.mgs.carparking.widgets.dialog.h s;
    public com.mgs.carparking.widgets.dialog.j t;
    public Dialog t0;
    public com.mgs.carparking.widgets.dialog.l u;
    public Dialog u0;
    public BarrageDialog v;
    public ShareDialog w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public BarrageHorizonalDialog f457x;
    public int y;
    public FrameLayout y0;
    public int z;
    public PopupWindow z0;
    public List<VideoBean> h = new ArrayList();
    public int A = 0;
    public int B = 0;
    public boolean m0 = false;
    public long n0 = System.currentTimeMillis();
    public boolean o0 = false;
    public d0 s0 = null;
    public DialogClingOpenFloatBinding v0 = null;
    public boolean w0 = false;
    public boolean x0 = false;
    public String A0 = "";
    public String B0 = "";
    public boolean sendDanmaku = false;
    public Handler H0 = new Handler();
    public ClingDeviceDialog N0 = null;
    public com.mgs.carparking.widgets.dialog.a O0 = null;
    public boolean P0 = false;

    public class a implements q.m {
        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public a() {
        }

        public void a() {
            ((VIDEOPLAYDETAILVIEWMODEL) VideoPlayDetailActivity.this.b).Y.call();
        }

        public void b() {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(VideoPlayDetailActivity.this, new Intent(VideoPlayDetailActivity.this, (Class<?>) ExtensionShareActivity.class));
        }
    }

    public class b implements q.k {
        public b() {
        }

        public void a(@Nullable ExoPlaybackException exoPlaybackException) {
            Log.i("wangyi", "onPlayerError");
            if (sj.b.a(VideoPlayDetailActivity.this) && exoPlaybackException.type == 0) {
                ((VIDEOPLAYDETAILVIEWMODEL) VideoPlayDetailActivity.this.b).P(3, "", exoPlaybackException.getMessage(), VideoPlayDetailActivity.this.y, VideoPlayDetailActivity.this.z, (VideoPlayDetailActivity.this.f.z() / 1000) + "");
                if (VideoPlayDetailActivity.this.f.z() >= 0) {
                    VideoPlayDetailActivity.this.f.c0(VideoPlayDetailActivity.this.f.z() + 10000);
                } else {
                    VideoPlayDetailActivity.this.f.c0(0L);
                }
            }
        }

        public void b(long j) {
            Log.i("wangyi", "开始播放");
            try {
                DefaultTrackSelector defaultTrackSelector = (DefaultTrackSelector) VideoPlayDetailActivity.this.f.D().O();
                com.google.android.exoplayer2.trackselection.b.a aVarG = defaultTrackSelector.g();
                if (aVarG != null) {
                    for (int i = 0; i < aVarG.c(); i++) {
                        TrackGroupArray trackGroupArrayE = aVarG.e(i);
                        if (1 == aVarG.d(i)) {
                            for (int i2 = 0; i2 < trackGroupArrayE.a; i2++) {
                                TrackGroup trackGroupA = trackGroupArrayE.a(i2);
                                Log.d("checkAudio", trackGroupA.a(0).toString());
                                if (i2 == 0 && VideoPlayDetailActivity.this.A0.equals("") && !ak.o.b(trackGroupA.a(0).A)) {
                                    VideoPlayDetailActivity.this.A0 = trackGroupA.a(0).A;
                                }
                            }
                        } else if (3 == aVarG.d(i)) {
                            for (int i3 = 0; i3 < trackGroupArrayE.a; i3++) {
                                TrackGroup trackGroupA2 = trackGroupArrayE.a(i3);
                                Log.d("checkSubTitle", trackGroupA2.a(0).toString());
                                if (i3 == 0 && VideoPlayDetailActivity.this.B0.equals("") && !ak.o.b(trackGroupA2.a(0).A)) {
                                    VideoPlayDetailActivity.this.B0 = trackGroupA2.a(0).A;
                                }
                            }
                        }
                    }
                }
                defaultTrackSelector.L(defaultTrackSelector.v().f().h(VideoPlayDetailActivity.this.B0).g(VideoPlayDetailActivity.this.A0));
            } catch (Exception unused) {
            }
            if (VideoPlayDetailActivity.this.F0 != null) {
                VideoPlayDetailActivity videoPlayDetailActivity = VideoPlayDetailActivity.this;
                if (videoPlayDetailActivity.sendDanmaku) {
                    videoPlayDetailActivity.sendDanmaku = false;
                    return;
                }
            }
            if (VideoPlayDetailActivity.this.F0 == null || j < 0) {
                return;
            }
            VideoPlayDetailActivity.this.F0.f(Long.valueOf(j));
        }

        public void c() {
            Log.i("wangyi", "onLoadingChanged");
        }

        public void d() {
            if (VideoPlayDetailActivity.this.h.size() <= 0 || VideoPlayDetailActivity.this.A != VideoPlayDetailActivity.this.h.size() - 1) {
                VideoPlayDetailActivity.this.loadVideoNext();
            }
        }

        public void e(boolean z) {
            if (VideoPlayDetailActivity.this.F0 != null) {
                if (z) {
                    VideoPlayDetailActivity.this.F0.toggle();
                    return;
                }
                VideoPlayDetailActivity videoPlayDetailActivity = VideoPlayDetailActivity.this;
                videoPlayDetailActivity.sendDanmaku = true;
                videoPlayDetailActivity.F0.pause();
            }
        }
    }

    public class c implements s.a.b {
        public c() {
        }

        public void b(long j, long j2, long j3) {
            if (VideoPlayDetailActivity.this.D == null || VideoPlayDetailActivity.this.D.getProgress_end() <= 5 || !VideoPlayDetailActivity.this.x0 || j3 <= 50) {
                return;
            }
            long j4 = (j3 - j) / 1000;
            if ((j4 == VideoPlayDetailActivity.this.D.getProgress_end() || j4 == VideoPlayDetailActivity.this.D.getProgress_end() - 1) && VideoPlayDetailActivity.this.f.H()) {
                VideoPlayDetailActivity.this.x0 = false;
                VideoPlayDetailActivity.this.loadVideoNext();
            }
        }
    }

    public class d implements com.mgs.carparking.widgets.dialog.b.c {
        public d() {
        }

        public void a(String str) {
            VideoPlayDetailActivity.this.B0 = str;
        }

        public void b(String str) {
            VideoPlayDetailActivity.this.A0 = str;
        }
    }

    public class e implements DialogInterface.OnDismissListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            VideoPlayDetailActivity videoPlayDetailActivity = VideoPlayDetailActivity.this;
            videoPlayDetailActivity.sendDanmaku = true;
            if (videoPlayDetailActivity.f == null || VideoPlayDetailActivity.this.f.D() == null) {
                return;
            }
            VideoPlayDetailActivity.this.f.D().setPlayWhenReady(true);
        }
    }

    public class f implements BarrageDialog.d {
        public f() {
        }

        public void a(String str) {
            if (VideoPlayDetailActivity.this.f != null) {
                VideoPlayDetailActivity.this.v.dismiss();
                ((VIDEOPLAYDETAILVIEWMODEL) VideoPlayDetailActivity.this.b).a0(VideoPlayDetailActivity.this.y, VideoPlayDetailActivity.this.z, str, VideoPlayDetailActivity.this.f.z());
            }
        }
    }

    public class g implements BarrageHorizonalDialog.d {
        public g() {
        }

        @Override // com.mgs.carparking.widgets.dialog.BarrageHorizonalDialog.d
        public void a(String str) {
            if (VideoPlayDetailActivity.this.f != null) {
                VideoPlayDetailActivity.this.f457x.dismiss();
                ((VIDEOPLAYDETAILVIEWMODEL) VideoPlayDetailActivity.this.b).a0(VideoPlayDetailActivity.this.y, VideoPlayDetailActivity.this.z, str, VideoPlayDetailActivity.this.f.z());
            }
        }
    }

    public class h implements nb.g {
        public void c(@NonNull lb.f fVar) {
        }

        public h() {
        }
    }

    public class i implements nb.e {
        public i() {
        }

        public void b(@NonNull lb.f fVar) {
            ((VIDEOPLAYDETAILVIEWMODEL) VideoPlayDetailActivity.this.b).M0(false, VideoPlayDetailActivity.this.y);
        }
    }

    public class j implements dj.c.d {
        @Override // dj.c.d
        public void a(ej.c cVar) {
        }

        @Override // dj.c.d
        public void b(ej.e eVar) {
        }

        @Override // dj.c.d
        public void c() {
        }

        public j() {
        }

        @Override // dj.c.d
        public void d() {
            VideoPlayDetailActivity.this.F0.start();
            if (VideoPlayDetailActivity.this.f == null || !VideoPlayDetailActivity.this.f.H()) {
                return;
            }
            VideoPlayDetailActivity.this.F0.f(Long.valueOf(VideoPlayDetailActivity.this.f.z()));
        }
    }

    public class k implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }

        public k() {
        }
    }

    public class l implements Runnable {
        public final /* synthetic */ List a;

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.a.size(); i++) {
                VideoPlayDetailActivity.this.g1(true, ((BarrageListEntry) this.a.get(i)).getContent(), ((BarrageListEntry) this.a.get(i)).getSend_time() * IronSourceError.AUCTION_ERROR_REQUEST, 1);
            }
        }

        public l(List list) {
            this.a = list;
        }
    }

    public class m extends hj.a {
        public ej.k e() {
            return new fj.e();
        }
    }

    public class n implements fa.a {
        public final /* synthetic */ AdInfoDetailEntry a;

        public n(AdInfoDetailEntry adInfoDetailEntry) {
            this.a = adInfoDetailEntry;
        }

        public void a() {
            da.c.c(3, this.a.getAd_type(), this.a.getAd_source_id(), 8, this.a.getAd_id(), 1, 0, 0);
            Log.i("wangyi", "信息流广告-被点击");
        }

        public void b() {
            Log.i("wangyi", "关闭onADClose");
            ((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).r.removeAllViews();
            ((VIDEOPLAYDETAILVIEWMODEL) VideoPlayDetailActivity.this.b).k.set(Boolean.FALSE);
        }

        public void onAdShow() {
            ((VIDEOPLAYDETAILVIEWMODEL) VideoPlayDetailActivity.this.b).k.set(Boolean.TRUE);
            da.c.c(2, this.a.getAd_type(), this.a.getAd_source_id(), 8, this.a.getAd_id(), 1, 0, 0);
        }

        public void onError(String str, String str2) {
            da.c.c(1, this.a.getAd_type(), this.a.getAd_source_id(), 8, this.a.getAd_id(), 0, 0, 0);
            da.c.b("adposition:8 Ad_source_id:" + this.a.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }

        public void onSuccess() {
            da.c.c(4, this.a.getAd_type(), this.a.getAd_source_id(), 8, this.a.getAd_id(), 1, 0, 0);
        }
    }

    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MainActivity.mClingPlayControl != null) {
                ((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).a.setLeLinkState(8);
                VideoPlayDetailActivity.this.f.U();
                nj.a.a().b(new j9.y());
                if (VideoPlayDetailActivity.this.Q0 != null) {
                    VideoPlayDetailActivity.this.Q0.c(null);
                }
                if (VideoPlayDetailActivity.this.N0 != null) {
                    VideoPlayDetailActivity.this.N0.i();
                    VideoPlayDetailActivity.this.N0 = null;
                }
                if (VideoPlayDetailActivity.this.O0 != null) {
                    VideoPlayDetailActivity.this.O0.f();
                    VideoPlayDetailActivity.this.O0 = null;
                }
            }
        }
    }

    public class p implements View.OnClickListener {
        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (s.e.k(VideoPlayDetailActivity.this)) {
                VideoPlayDetailActivity.this.LeLinkHorizalPop();
            } else {
                VideoPlayDetailActivity.this.LelinkPop();
            }
        }
    }

    public class q implements ClingDeviceDialog.b {

        public class a implements x.p<ih.s> {
            public final /* synthetic */ x.l a;

            public a(x.l lVar) {
                this.a = lVar;
            }

            @Override // x.p
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public void onSuccess(ih.s sVar) {
                Log.e("setasetaseta", "onSuccess");
                this.a.a("1", null);
            }

            @Override // x.p
            public void onFailure(@NonNull String str) {
                Log.e("setasetasetaerr", str);
            }
        }

        public q() {
        }

        public void a(x.l lVar, ql.a<?, ?, ?> aVar) {
            VideoPlayDetailActivity.this.Q0 = lVar;
            if (VideoPlayDetailActivity.this.h == null || VideoPlayDetailActivity.this.h.size() <= 0) {
                return;
            }
            if (((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).a != null) {
                ((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).a.setLeLinkState(0);
            }
            if (VideoPlayDetailActivity.this.f != null) {
                VideoPlayDetailActivity.this.f.O();
            }
            if (lVar != null) {
                VideoPlayDetailActivity.this.K0.setText(aVar.m().d());
                VideoPlayDetailActivity.this.J0.setText(ak.r.a().getResources().getString(R.string.str_cling_ing));
            }
            Log.e("setasetaseta", ((VideoBean) VideoPlayDetailActivity.this.h.get(VideoPlayDetailActivity.this.A)).getVod_url());
            String strReplace = ((VideoBean) VideoPlayDetailActivity.this.h.get(VideoPlayDetailActivity.this.A)).getVod_url().replace("127.0.0.1", VideoPlayDetailActivity.this.getip());
            Log.e("setasetasetb", strReplace);
            lVar.b(strReplace, VideoPlayDetailActivity.this.g.getVod_name(), new a(lVar));
        }
    }

    public class r implements ClingDeviceDialog.b {

        public class a implements x.p<ih.s> {
            public final /* synthetic */ x.l a;

            public a(x.l lVar) {
                this.a = lVar;
            }

            @Override // x.p
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public void onSuccess(ih.s sVar) {
                Log.e("setasetaseta", "onSuccess");
                this.a.a("1", null);
            }

            @Override // x.p
            public void onFailure(@NonNull String str) {
                Log.e("setasetasetaerr", str);
            }
        }

        public r() {
        }

        public void a(x.l lVar, ql.a<?, ?, ?> aVar) {
            if (VideoPlayDetailActivity.this.h == null || VideoPlayDetailActivity.this.h.size() <= 0) {
                return;
            }
            if (((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).a != null) {
                ((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).a.setLeLinkState(0);
            }
            if (VideoPlayDetailActivity.this.f != null) {
                VideoPlayDetailActivity.this.f.O();
            }
            if (lVar != null) {
                VideoPlayDetailActivity.this.K0.setText(aVar.m().d());
                VideoPlayDetailActivity.this.J0.setText(ak.r.a().getResources().getString(R.string.str_cling_ing));
            }
            String strReplace = ((VideoBean) VideoPlayDetailActivity.this.h.get(VideoPlayDetailActivity.this.A)).getVod_url().replace("127.0.0.1", VideoPlayDetailActivity.this.getip());
            Log.e("setasetaseta", strReplace);
            lVar.b(strReplace, "11", new a(lVar));
        }
    }

    public class s implements da.x.b {
        public final /* synthetic */ String a;

        public s(String str) {
            this.a = str;
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get onFail：" + iOException.toString());
        }

        public void b(Response response) {
            try {
                ((VIDEOPLAYDETAILVIEWMODEL) VideoPlayDetailActivity.this.b).S0(VideoPlayDetailActivity.this.y, this.a, response.body().string(), VideoPlayDetailActivity.this.B);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public class t implements q.h {
        public t() {
        }

        public void a(int i) {
            ((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).a.getGestureFastForwardLayout().setVisibility(0);
            Glide.with(VideoPlayDetailActivity.this).load(Integer.valueOf(R.drawable.ic_video_fast)).into(VideoPlayDetailActivity.this.V);
            VideoPlayDetailActivity.this.f.a0(2.0f, 1.0f);
        }
    }

    public class u implements q.j {
        public u() {
        }

        public void a(int i, int i2) {
            ((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).a.getGestureAudioLayout().setVisibility(0);
            VideoPlayDetailActivity.this.T.setMax(i);
            VideoPlayDetailActivity.this.T.setProgress(i2);
        }
    }

    public class v implements q.g {
        public v() {
        }

        public void b(int i, int i2) {
            ((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).a.getGestureBrightnessLayout().setVisibility(0);
            VideoPlayDetailActivity.this.U.setMax(i);
            VideoPlayDetailActivity.this.U.setProgress(i2);
        }
    }

    public class w implements PlayerControlView.d {
        public w() {
        }

        public void a(int i) {
            VideoPlayDetailActivity.this.j0.removeAllViews();
            if (i != 1) {
                VideoPlayDetailActivity.this.j0.setVisibility(8);
                fa.g gVar = da.b.a;
                if (gVar != null) {
                    gVar.c();
                    return;
                }
                return;
            }
            if (l0.x() || AppApplication.adInfoEntry.getAd_position_16() == null || AppApplication.adInfoEntry.getAd_position_16().size() <= 0) {
                return;
            }
            List ad_position_16 = AppApplication.adInfoEntry.getAd_position_16();
            VideoPlayDetailActivity videoPlayDetailActivity = VideoPlayDetailActivity.this;
            da.b.l(videoPlayDetailActivity, videoPlayDetailActivity.j0, ad_position_16);
        }
    }

    public class x implements Runnable {
        public x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).y.scrollTo(0, ((ActivityVideoPlayDetailBinding) VideoPlayDetailActivity.this.a).t.getTop());
        }
    }

    public class y implements com.mgs.carparking.widgets.dialog.m.e {
        public y() {
        }

        public void a(String str, String str2) {
            VideoPlayDetailActivity.this.p.dismiss();
            ((VIDEOPLAYDETAILVIEWMODEL) VideoPlayDetailActivity.this.b).P(1, str, str2, VideoPlayDetailActivity.this.g.getId(), VideoPlayDetailActivity.this.z, "");
        }
    }

    public class z implements Runnable {
        public z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoPlayDetailActivity videoPlayDetailActivity = VideoPlayDetailActivity.this;
            CustomActivityOnCrash.H(videoPlayDetailActivity, CustomActivityOnCrash.t(videoPlayDetailActivity.getIntent()));
        }
    }

    public static void safedk_ComponentActivity_startActivityForResult_400537aeb948a6492f65a13e4d0b0824(ComponentActivity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public void adPlayWx(boolean z2, boolean z3, AdInfoDetailEntry adInfoDetailEntry, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, t.a aVar, int i4) {
        d0 d0Var = this.s0;
        if (d0Var != null) {
            d0Var.b();
            this.s0 = null;
        }
        if (z3 && adInfoDetailEntry.getNew_user_has_ad() != 1) {
            j2();
            return;
        }
        this.F = new fa.h(this, adInfoDetailEntry);
        String vod_url = this.h.get(this.A).getVod_url();
        a0.g(z2, this.F, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, i4, vod_url.contains(".mp4") ? vod_url.substring(vod_url.substring(0, vod_url.indexOf("?src=")).length() + 5, vod_url.length()) : "");
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public int initContentView(Bundle bundle) {
        return R.layout.activity_video_play_detail;
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public int initVariableId() {
        return 7;
    }

    public void loadAdCenterPlay(boolean z2, boolean z3, boolean z4, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, t.a aVar) {
        if (AppApplication.adInfoEntry.getAd_position_13() == null || AppApplication.adInfoEntry.getAd_position_13().size() <= 0) {
            this.f.M();
            return;
        }
        List ad_position_13 = AppApplication.adInfoEntry.getAd_position_13();
        int num = AdNumShowDao.getInstance().getNum(50);
        if (num >= ad_position_13.size() - 1) {
            if (!z4) {
                showAdAwardCenterPlayerType(z2, z3, z4, ad_position_13, activity, videoPlayerView, i2, i3, view, handler, this.f, 0);
                return;
            }
            if (ad_position_13.get(0).getNew_user_has_ad() != 1) {
                clearAd();
            } else if (((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
                return;
            }
            showAdAwardCenterPlayerType(z2, z3, z4, ad_position_13, activity, videoPlayerView, i2, i3, view, handler, this.f, 0);
            return;
        }
        if (!z4) {
            showAdAwardCenterPlayerType(z2, z3, z4, ad_position_13, activity, videoPlayerView, i2, i3, view, handler, this.f, num + 1);
            return;
        }
        int i4 = num + 1;
        if (ad_position_13.get(i4).getNew_user_has_ad() != 1) {
            clearAd();
        } else if (((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
            return;
        }
        showAdAwardCenterPlayerType(z2, z3, z4, ad_position_13, activity, videoPlayerView, i2, i3, view, handler, this.f, i4);
    }

    public void loadAdPlay(boolean z2, boolean z3, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, t.a aVar) {
        if (AppApplication.adInfoEntry.getAd_position_4() == null || AppApplication.adInfoEntry.getAd_position_4().size() <= 0) {
            j2();
            return;
        }
        List ad_position_4 = AppApplication.adInfoEntry.getAd_position_4();
        int num = AdNumShowDao.getInstance().getNum(23);
        if (num >= ad_position_4.size() - 1) {
            if (!z3) {
                showAdAwardPlayerType(z2, z3, ad_position_4, activity, videoPlayerView, i2, i3, view, handler, this.f, 0);
                return;
            }
            if (ad_position_4.get(0).getNew_user_has_ad() != 1) {
                clearAd();
            } else if (((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
                return;
            }
            showAdAwardPlayerType(z2, z3, ad_position_4, activity, videoPlayerView, i2, i3, view, handler, this.f, 0);
            return;
        }
        if (!z3) {
            showAdAwardPlayerType(z2, z3, ad_position_4, activity, videoPlayerView, i2, i3, view, handler, this.f, num + 1);
            return;
        }
        int i4 = num + 1;
        if (ad_position_4.get(i4).getNew_user_has_ad() != 1) {
            clearAd();
        } else if (((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
            return;
        }
        showAdAwardPlayerType(z2, z3, ad_position_4, activity, videoPlayerView, i2, i3, view, handler, this.f, i4);
    }

    public void showOsetPlayAd(boolean z2, boolean z3, AdInfoDetailEntry adInfoDetailEntry, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, t.a aVar, int i4) {
        d0 d0Var = this.s0;
        if (d0Var != null) {
            d0Var.b();
            this.s0 = null;
        }
        if (z3 && adInfoDetailEntry.getNew_user_has_ad() != 1) {
            j2();
            return;
        }
        this.G = new ea.c(this, adInfoDetailEntry.getSdk_ad_id());
        String vod_url = this.h.get(this.A).getVod_url();
        a0.f(z2, this.G, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, i4, vod_url.contains(".mp4") ? vod_url.substring(vod_url.substring(0, vod_url.indexOf("?src=")).length() + 5, vod_url.length()) : "");
    }

    public void toggleErrorCodeDialog(boolean z2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A1(Void r3) {
        if (((Boolean) ((VIDEOPLAYDETAILVIEWMODEL) this.b).B.get()).booleanValue()) {
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).B.set(Boolean.FALSE);
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).A.set(ContextCompat.getDrawable(BaseApplication.getInstance(), R.drawable.ic_video_land_collection));
            VideoCollectionEntry videoCollectionEntry = new VideoCollectionEntry();
            videoCollectionEntry.setId(this.y);
            videoCollectionEntry.setType_pid(this.g.getType_pid());
            videoCollectionEntry.setVod_pic(this.g.getVod_pic());
            videoCollectionEntry.setVod_name(this.g.getVod_name());
            videoCollectionEntry.setVod_name(this.g.getVod_name());
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).a1(videoCollectionEntry, this.g.getType_id());
            return;
        }
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).B.set(Boolean.TRUE);
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).A.set(ContextCompat.getDrawable(BaseApplication.getInstance(), R.drawable.ic_video_land_collection_select));
        VideoCollectionEntry videoCollectionEntry2 = new VideoCollectionEntry();
        videoCollectionEntry2.setId(this.y);
        videoCollectionEntry2.setType_pid(this.g.getType_pid());
        videoCollectionEntry2.setVod_pic(this.g.getVod_pic());
        videoCollectionEntry2.setVod_name(this.g.getVod_name());
        videoCollectionEntry2.setVod_name(this.g.getVod_name());
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).b1(videoCollectionEntry2, this.g.getType_id());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1(Void r8) {
        VideoShareDataEntry videoShareDataEntry = this.p0;
        if (videoShareDataEntry == null) {
            return;
        }
        if (videoShareDataEntry.getApp_share_url().contains("inner=1")) {
            Bundle bundle = new Bundle();
            bundle.putString("web_title", ak.r.a().getResources().getString(R.string.text_share));
            bundle.putString("web_url", this.p0.getApp_share_url());
            startActivity(WebActivity.class, bundle);
            return;
        }
        if (this.w == null) {
            this.q0 = new sa.d(this);
            this.w = new ShareDialog(this, this.q0, this.g, this.p0, getWindowManager().getDefaultDisplay().getWidth(), getWindowManager().getDefaultDisplay().getHeight());
        }
        this.w.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C1(Void r3) {
        sa.g gVar = new sa.g(this, this, this.y, this.z);
        this.r0 = gVar;
        gVar.showAtLocation(((ActivityVideoPlayDetailBinding) this.a).a, 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (view == null) {
            return;
        }
        h2(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F1(Void r1) {
        PopupWindow popupWindow = this.k0;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G1(Void r1) {
        ((ActivityVideoPlayDetailBinding) this.a).s.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H1(Void r3) {
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).M0(true, this.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K1(List list) {
        dj.f fVar = this.F0;
        if (fVar == null) {
            initBarrage(list);
            return;
        }
        fVar.release();
        this.F0 = null;
        initBarrage(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L1(String str) {
        g1(true, str, this.f.z() + 50, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O1(Void r1) {
        i2(((ActivityVideoPlayDetailBinding) this.a).z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R1(Void r1) {
        ((ActivityVideoPlayDetailBinding) this.a).s.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S1(j9.e eVar) throws Exception {
        if (((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
            ((ActivityVideoPlayDetailBinding) this.a).a.e(8);
            if (this.f != null) {
                if (eVar.a()) {
                    this.f.M();
                    if (!eVar.b()) {
                        this.n0 = System.currentTimeMillis();
                        l0.c1(l0.j());
                    }
                } else {
                    j2();
                }
                lookAdArrivalTime();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T1(j9.f fVar) throws Exception {
        if (this.f != null) {
            j2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U1(j9.i iVar) throws Exception {
        if (((ActivityVideoPlayDetailBinding) this.a).a.getLeLinkVisibilty()) {
            ((ActivityVideoPlayDetailBinding) this.a).a.setLeLinkState(8);
            this.f.U();
            this.N0 = null;
            this.O0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X1(VideoShareDataEntry videoShareDataEntry) {
        this.p0 = videoShareDataEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a2(Void r2) {
        ((ActivityVideoPlayDetailBinding) this.a).y.post(new x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b2(j9.a0 a0Var) throws Exception {
        Bundle bundle = new Bundle();
        bundle.putInt("id", a0Var.a());
        startActivity(VideoPlayDetailActivity.class, bundle);
        finish();
    }

    public static hj.a getDefaultDanmakuParser() {
        return new m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(Void r3) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", ((VIDEOPLAYDETAILVIEWMODEL) this.b).h);
        bundle.putString("uploadNickName", (String) ((VIDEOPLAYDETAILVIEWMODEL) this.b).n.get());
        bundle.putString("uploadHeadUrl", (String) ((VIDEOPLAYDETAILVIEWMODEL) this.b).o.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m1(Boolean bool) {
        if (this.i == null) {
            this.i = new sa.j(this, this, this.g);
        }
        this.i.showAsDropDown(((ActivityVideoPlayDetailBinding) this.a).a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n1(Boolean bool) {
        if (this.h != null) {
            com.mgs.carparking.widgets.dialog.i iVar = new com.mgs.carparking.widgets.dialog.i(this, this.h, ((Integer) ((VIDEOPLAYDETAILVIEWMODEL) this.b).z.get()).intValue());
            this.k = iVar;
            iVar.showAsDropDown(((ActivityVideoPlayDetailBinding) this.a).a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o1(Boolean bool) {
        if (this.h != null) {
            com.mgs.carparking.widgets.dialog.k kVar = new com.mgs.carparking.widgets.dialog.k(this, this.h, this.g.getCoverUrl(), this.g.getVod_name(), ((Integer) ((VIDEOPLAYDETAILVIEWMODEL) this.b).z.get()).intValue());
            this.j = kVar;
            kVar.showAsDropDown(((ActivityVideoPlayDetailBinding) this.a).a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p1(RecommandVideosEntity recommandVideosEntity) {
        this.g = recommandVideosEntity;
        i1(recommandVideosEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q1(Integer num) {
        Log.i("wangyi", "打开某个视频：" + num);
        if (((ActivityVideoPlayDetailBinding) this.a).a.getLeLinkVisibilty()) {
            ((ActivityVideoPlayDetailBinding) this.a).a.setLeLinkState(8);
            nj.a.a().b(new j9.y());
        }
        com.mgs.carparking.widgets.dialog.b bVar = this.m;
        if (bVar != null) {
            bVar.dismiss();
            this.m = null;
        }
        int iIntValue = num.intValue();
        this.A = iIntValue;
        this.z = this.h.get(iIntValue).getCollection();
        this.f.S();
        this.f.Z(this.h.get(this.A).getVod_url());
        VideoSkipEntry videoSkipEntry = this.D;
        if (videoSkipEntry == null || videoSkipEntry.getProgress_head() <= 0) {
            this.f.c0(0L);
        } else {
            this.f.c0(this.D.getProgress_head() * IronSourceError.AUCTION_ERROR_REQUEST);
        }
        ((ActivityVideoPlayDetailBinding) this.a).a.f(8);
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).z.set(Integer.valueOf(this.A));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).Y0(this.g.getType_pid(), this.A);
        ((ActivityVideoPlayDetailBinding) this.a).a.setTitle(this.g.getVod_name() + " " + this.h.get(this.A).getTitle());
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).K0(this.y, this.h.get(this.A).getCollection());
        if (!((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
            d0 d0Var = this.s0;
            if (d0Var != null) {
                d0Var.b();
                this.s0 = null;
            }
            lookAdArrivalTime();
        }
        RecommandVideosEntity recommandVideosEntity = this.g;
        if (recommandVideosEntity != null && recommandVideosEntity.is_share() == 1 && l0.I() == 1) {
            this.f.h0();
            return;
        }
        da.e.a();
        if (l0.x() || l0.F() >= l0.A()) {
            clearAd();
            this.f.h0();
            return;
        }
        if (!VideoAdLookDao.getInstance().isExist(this.y + "" + this.z)) {
            if (this.h.get(this.A).is_ad() == 1) {
                noChangeAd();
                return;
            } else if (l0.h() == 1) {
                selectLoadAd();
                return;
            } else {
                selectLoadAdNew();
                return;
            }
        }
        if (l0.N() == 0) {
            clearAd();
            this.f.h0();
        } else if (l0.h() == 1) {
            selectLoadAd();
        } else {
            selectLoadAdNew();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r1(Integer num) {
        RecommandVideosEntity recommandVideosEntity = this.g;
        if (recommandVideosEntity != null) {
            if (recommandVideosEntity.getType_pid() == 3) {
                ((ActivityVideoPlayDetailBinding) this.a).x.scrollToPosition(num.intValue());
            } else if (this.g.getType_pid() == 1 || this.g.getType_pid() == 2 || this.g.getType_pid() == 4) {
                ((ActivityVideoPlayDetailBinding) this.a).w.scrollToPosition(num.intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1(e0 e0Var) throws Exception {
        RecommandVideosEntity recommandVideosEntity = this.g;
        if (recommandVideosEntity != null) {
            if (recommandVideosEntity.getType_pid() == 3) {
                ((VIDEOPLAYDETAILVIEWMODEL) this.b).W0(e0Var.a());
                ((ActivityVideoPlayDetailBinding) this.a).x.scrollToPosition(e0Var.a());
            } else if (this.g.getType_pid() == 1 || this.g.getType_pid() == 2 || this.g.getType_pid() == 4) {
                ((VIDEOPLAYDETAILVIEWMODEL) this.b).X0(e0Var.a());
                ((ActivityVideoPlayDetailBinding) this.a).w.scrollToPosition(e0Var.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u1(j9.o oVar) throws Exception {
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).P0(this.y, oVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(Void r4) {
        if (this.g == null || this.h.size() <= 0) {
            return;
        }
        com.mgs.carparking.widgets.dialog.m mVar = new com.mgs.carparking.widgets.dialog.m(this, this.g, this.h.get(this.A).getTitle());
        this.p = mVar;
        mVar.showAtLocation(((ActivityVideoPlayDetailBinding) this.a).k, 0, 0, 0);
        this.p.k(new y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x1(Void r3) {
        Bundle bundle = new Bundle();
        bundle.putString("web_url", l0.E() + "?vod_id=" + this.g.getId() + "&collection=" + this.z);
        bundle.putString("web_title", ak.r.a().getResources().getString(R.string.str_vipweb_title));
        startActivity(WebActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(Integer num) {
        this.q0.d.stop();
        this.q0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(Void r10) {
        List<VideoBean> list;
        if (this.g == null || (list = this.h) == null || list.size() <= 0) {
            return;
        }
        if (this.g.getType_pid() == 2 || this.g.getType_pid() == 4) {
            com.mgs.carparking.widgets.dialog.h hVar = new com.mgs.carparking.widgets.dialog.h(this, this, this.h, ((Integer) ((VIDEOPLAYDETAILVIEWMODEL) this.b).z.get()).intValue(), this.g, (VIDEOPLAYDETAILVIEWMODEL) this.b);
            this.s = hVar;
            hVar.showAsDropDown(((ActivityVideoPlayDetailBinding) this.a).a);
        } else if (this.g.getType_pid() == 3) {
            com.mgs.carparking.widgets.dialog.j jVar = new com.mgs.carparking.widgets.dialog.j(this, this, this.h, this.g.getCoverUrl(), ((Integer) ((VIDEOPLAYDETAILVIEWMODEL) this.b).z.get()).intValue(), this.g, (VIDEOPLAYDETAILVIEWMODEL) this.b);
            this.t = jVar;
            jVar.showAsDropDown(((ActivityVideoPlayDetailBinding) this.a).a);
        } else if (this.g.getType_pid() == 1 || this.g.getType_pid() == 31) {
            com.mgs.carparking.widgets.dialog.l lVar = new com.mgs.carparking.widgets.dialog.l(this, this, this.h, this.g, (VIDEOPLAYDETAILVIEWMODEL) this.b);
            this.u = lVar;
            lVar.showAsDropDown(((ActivityVideoPlayDetailBinding) this.a).a);
        }
    }

    public void LeLinkHorizalPop() {
        w.a.a.g(this);
        if (!this.P0) {
            initLeLinkView();
            this.P0 = true;
        }
        nj.a.a().b(new j9.z());
        if (this.O0 == null) {
            com.mgs.carparking.widgets.dialog.a aVar = new com.mgs.carparking.widgets.dialog.a(this, this, MainActivity.mBrowseRegistryListener);
            this.O0 = aVar;
            aVar.e(new r());
        }
        this.O0.showAtLocation(((ActivityVideoPlayDetailBinding) this.a).k, 5, 0, 0);
    }

    public void LelinkPop() {
        w.a.a.g(this);
        if (!this.P0) {
            initLeLinkView();
            this.P0 = true;
        }
        nj.a.a().b(new j9.z());
        if (s8.a.c().f() != null) {
            s8.a.c().d().k(MainActivity.mBrowseRegistryListener);
            s8.a.c().g();
        }
        if (this.N0 == null) {
            ClingDeviceDialog clingDeviceDialog = new ClingDeviceDialog(this, this, MainActivity.mBrowseRegistryListener);
            this.N0 = clingDeviceDialog;
            clingDeviceDialog.g(new q());
        }
        this.N0.show();
    }

    public void adPlayCenterGDT(boolean z2, boolean z3, boolean z4, AdInfoDetailEntry adInfoDetailEntry, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, t.a aVar, int i4) {
        if (!z4 || adInfoDetailEntry.getNew_user_has_ad() == 1) {
            if (z3) {
                this.f.L();
            }
            AdNumShowDao.getInstance().updatePlayCenterIndex(i4);
        }
    }

    public void adPlayCenterTd(boolean z2, boolean z3, boolean z4, AdInfoDetailEntry adInfoDetailEntry, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, t.a aVar, int i4) {
        if (!z4 || adInfoDetailEntry.getNew_user_has_ad() == 1) {
            if (z3) {
                this.f.L();
            }
            AdNumShowDao.getInstance().updatePlayCenterIndex(i4);
        }
    }

    public void clearAd() {
        if (((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
            ((ActivityVideoPlayDetailBinding) this.a).a.e(8);
        }
        fa.c cVar = this.E;
        if (cVar != null) {
            cVar.b();
            this.E = null;
        }
        fa.h hVar = this.F;
        if (hVar != null) {
            hVar.a();
            this.F = null;
        }
        fa.d dVar = this.R0;
        if (dVar != null) {
            dVar.d();
            this.R0 = null;
        }
    }

    public final void g1(boolean z2, String str, long j2, int i2) {
        ej.c cVarB;
        DanmakuContext danmakuContext = this.E0;
        if (danmakuContext == null || (cVarB = danmakuContext.y.b(1)) == null || this.F0 == null) {
            return;
        }
        cVarB.e = new HashMap(16);
        cVarB.c = str;
        cVarB.m = 5;
        cVarB.n = (byte) 0;
        cVarB.y = z2;
        cVarB.A(j2);
        cVarB.k = (this.G0.b().h() - 0.6f) * 15.0f;
        if (i2 == 2) {
            cVarB.f = Color.parseColor("#2d72ee");
        } else {
            cVarB.f = -1;
        }
        this.F0.a(cVarB);
    }

    public void getSignInfo() {
        if (AppApplication.port <= 0) {
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).C.set(Boolean.FALSE);
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).w.set(Boolean.TRUE);
            return;
        }
        String str = System.currentTimeMillis() + "";
        da.x.a("http://127.0.0.1:" + AppApplication.port + "/control?msg=verify&device_id=" + f9.a.a(ak.r.a()) + this.y + "&ts=" + str, new s(str));
    }

    public final void h1() {
        ((ActivityVideoPlayDetailBinding) this.a).s.H(true);
        ((ActivityVideoPlayDetailBinding) this.a).s.I(false);
        new ClassicsFooter(this).u(12.0f);
        ((ActivityVideoPlayDetailBinding) this.a).s.L(new h());
        ((ActivityVideoPlayDetailBinding) this.a).s.K(new i());
    }

    public final void h2(View view) {
        if (this.k0 == null) {
            this.k0 = new PopupWindow(this.l0.getRoot(), -2, -2, true);
        }
        this.k0.showAsDropDown(view, view.getWidth() / 2, (-view.getHeight()) - ak.j.a(30.0f, ak.r.a()), 17);
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).Q.setValue(null);
    }

    public void initBarrage(List<BarrageListEntry> list) {
        HashMap map = new HashMap();
        map.put(1, 2);
        HashMap map2 = new HashMap();
        Boolean bool = Boolean.TRUE;
        map2.put(1, bool);
        map2.put(5, bool);
        this.F0 = (dj.f) findViewById(R.id.sv_danmaku);
        DanmakuContext danmakuContextA = DanmakuContext.a();
        this.E0 = danmakuContextA;
        danmakuContextA.l(2, new float[]{3.0f}).m(false).q(1.2f).p(1.2f).o(map).i(map2).k(40);
        if (this.F0 != null) {
            this.G0 = getDefaultDanmakuParser();
            this.F0.setCallback(new j());
            this.F0.g(this.G0, this.E0);
            this.F0.h(true);
            if (list == null || list.size() <= 0) {
                return;
            }
            this.H0.postDelayed(new l(list), 10L);
        }
    }

    public void initPlayer() {
        t.a aVarB = new t.e.b(this, 1, R.id.exo_play_context_id).d(new u.a(BaseApplication.getInstance(), new ha.a(this))).h(true).i(false).k(false).e(new v()).g(new u()).f(new t()).b();
        this.f = aVarB;
        aVarB.N();
        this.f.d0(true);
        this.f.F().I();
        this.f.F().getPlaybackControlView().setFull(false);
        this.f.F().getPlaybackControlView().setCallBack(new w());
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public VIDEOPLAYDETAILVIEWMODEL initViewModel() {
        return new VIDEOPLAYDETAILVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    public void insertHistory() {
        t.a aVar = this.f;
        if (aVar == null || aVar.D() == null || this.f.D().getContentPosition() < 0 || this.g == null || this.h.size() <= 0) {
            return;
        }
        if (this.f.D().getContentPosition() > 0 || this.o0) {
            VideoLookHistoryEntry videoLookHistoryEntry = new VideoLookHistoryEntry();
            videoLookHistoryEntry.setId(this.g.getId());
            videoLookHistoryEntry.setName(this.g.getVod_name() + " " + this.h.get(this.A).getTitle());
            videoLookHistoryEntry.setCoverUrl(this.g.getVod_pic());
            videoLookHistoryEntry.setVideoDesc(this.h.get(this.A).getOrginal_url());
            videoLookHistoryEntry.setVideoType(this.B);
            videoLookHistoryEntry.setAudiotype(this.A0);
            videoLookHistoryEntry.setSubtitletype(this.B0);
            if (this.h.get(this.A).is_p2p() == 1) {
                videoLookHistoryEntry.setUrl(this.h.get(this.A).getVod_url());
            } else {
                videoLookHistoryEntry.setUrl(this.h.get(this.A).getOrginal_url());
            }
            videoLookHistoryEntry.setUpdateTime(System.currentTimeMillis());
            videoLookHistoryEntry.setCurrent(this.A);
            if (this.f.A() <= 0) {
                videoLookHistoryEntry.setContentPosition(0L);
                videoLookHistoryEntry.setDuration(0L);
            } else {
                videoLookHistoryEntry.setContentPosition(this.f.D().getContentPosition());
                videoLookHistoryEntry.setDuration(this.f.A());
            }
            VideoLookHistoryDao.getInstance().insertHistory(videoLookHistoryEntry);
        }
    }

    public void insertVideoShare() {
        RecommandVideosEntity recommandVideosEntity = this.g;
        if (recommandVideosEntity == null || ak.o.b(recommandVideosEntity.getVod_name())) {
            return;
        }
        VideoShareEntry videoShareEntry = new VideoShareEntry();
        videoShareEntry.setId(this.y);
        videoShareEntry.setName(this.g.getVod_name());
        VideoShareDao.getInstance().insertStayTime(videoShareEntry);
    }

    public void insertVideoStay() {
        RecommandVideosEntity recommandVideosEntity = this.g;
        if (recommandVideosEntity == null || ak.o.b(recommandVideosEntity.getVod_name())) {
            return;
        }
        VideoStayTimeEntry videoStayTimeEntry = new VideoStayTimeEntry();
        videoStayTimeEntry.setId(this.y);
        videoStayTimeEntry.setName(this.g.getVod_name());
        VideoStayTimeDao.getInstance().insertStayTime(videoStayTimeEntry);
    }

    public final void j2() {
        this.f.h0();
    }

    public void loadAdFloatViewAd() {
        if (AppApplication.adInfoEntry.getAd_position_18() == null || AppApplication.adInfoEntry.getAd_position_18().size() <= 0) {
            return;
        }
        List ad_position_18 = AppApplication.adInfoEntry.getAd_position_18();
        int num = AdNumShowDao.getInstance().getNum(102);
        if (num >= ad_position_18.size() - 1) {
            loadAdFloatAdOnce(ad_position_18, 0);
        } else {
            loadAdFloatAdOnce(ad_position_18, num + 1);
        }
    }

    public void loadAdInfo() {
        if (AppApplication.adInfoEntry.getAd_position_8() != null && AppApplication.adInfoEntry.getAd_position_8().size() > 0) {
            List ad_position_8 = AppApplication.adInfoEntry.getAd_position_8();
            int num = AdNumShowDao.getInstance().getNum(25);
            if (num >= ad_position_8.size() - 1) {
                loadAdPlayInfoOnce(ad_position_8, 0);
            } else {
                loadAdPlayInfoOnce(ad_position_8, num + 1);
            }
        }
        if (AppApplication.adInfoEntry.getAd_position_2() != null) {
            AppApplication.adInfoEntry.getAd_position_2().size();
        }
    }

    public void loadAdTd1(AdInfoDetailEntry adInfoDetailEntry) {
        new ea.b(this).b(((ActivityVideoPlayDetailBinding) this.a).r, adInfoDetailEntry, 8);
        AdNumShowDao.getInstance().updatePlayInfoTd1Num(AdNumShowDao.getInstance().getNum(13) + 1);
    }

    public void loadFloatAdWX(AdInfoDetailEntry adInfoDetailEntry) {
        fa.d dVar = new fa.d(this);
        this.R0 = dVar;
        dVar.c(adInfoDetailEntry);
        AdNumShowDao.getInstance().updateWxFloatAdNum(AdNumShowDao.getInstance().getNum(103) + 1);
    }

    public void loadVideoNext() {
        List<VideoBean> list = this.h;
        if (list == null || list.size() <= 0) {
            return;
        }
        if (this.A >= this.h.size() - 1) {
            ak.p.b(ak.r.a().getResources().getString(R.string.str_play_last_tip));
            return;
        }
        com.mgs.carparking.widgets.dialog.b bVar = this.m;
        if (bVar != null) {
            bVar.dismiss();
            this.m = null;
        }
        this.o0 = true;
        int i2 = this.A + 1;
        this.A = i2;
        this.z = this.h.get(i2).getCollection();
        this.f.S();
        this.f.Z(this.h.get(this.A).getVod_url());
        VideoSkipEntry videoSkipEntry = this.D;
        if (videoSkipEntry == null || videoSkipEntry.getProgress_head() <= 0) {
            this.f.c0(0L);
        } else {
            this.f.c0(this.D.getProgress_head() * IronSourceError.AUCTION_ERROR_REQUEST);
        }
        this.x0 = true;
        ((ActivityVideoPlayDetailBinding) this.a).a.f(8);
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).z.set(Integer.valueOf(this.A));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).Y0(this.g.getType_pid(), this.A);
        ((ActivityVideoPlayDetailBinding) this.a).a.setTitle(this.g.getVod_name() + " " + this.h.get(this.A).getTitle());
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).K0(this.y, this.h.get(this.A).getCollection());
        if (!((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
            d0 d0Var = this.s0;
            if (d0Var != null) {
                d0Var.b();
                this.s0 = null;
            }
            lookAdArrivalTime();
        }
        RecommandVideosEntity recommandVideosEntity = this.g;
        if (recommandVideosEntity != null && recommandVideosEntity.is_share() == 1 && l0.I() == 1) {
            this.f.h0();
            return;
        }
        da.e.a();
        if (l0.x() || l0.F() >= l0.A()) {
            clearAd();
            this.f.h0();
            return;
        }
        if (!VideoAdLookDao.getInstance().isExist(this.y + "" + this.z)) {
            if (this.h.get(this.A).is_ad() == 1) {
                noChangeAd();
                return;
            } else if (l0.h() == 1) {
                selectLoadAd();
                return;
            } else {
                selectLoadAdNew();
                return;
            }
        }
        if (l0.N() == 0) {
            clearAd();
            this.f.h0();
        } else if (l0.h() == 1) {
            selectLoadAd();
        } else {
            selectLoadAdNew();
        }
    }

    public void lookAdArrivalTime() {
        if (AppApplication.adInfoEntry.getAd_position_13() == null || AppApplication.adInfoEntry.getAd_position_13().size() <= 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = new d0();
        }
        this.s0.c(180000L, new q9.a(this));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        t.a aVar = this.f;
        if (aVar != null && aVar.I()) {
            finish();
        }
        dj.f fVar = this.F0;
        if (fVar != null) {
            fVar.release();
            this.F0 = null;
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        ImageView imageView;
        t.a aVar = this.f;
        if (aVar != null) {
            aVar.J(configuration);
        }
        super.onConfigurationChanged(configuration);
        if (s.e.k(this)) {
            Log.i("wangyi", "横屏");
            t.a aVar2 = this.f;
            if (aVar2 != null && aVar2.F() != null && this.f.F().getPlaybackControlView() != null) {
                this.f.F().getPlaybackControlView().setFull(true);
            }
            RelativeLayout relativeLayout = this.c0;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            RelativeLayout relativeLayout2 = this.d0;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            ImageView imageView2 = this.M;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            ImageView imageView3 = this.K;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            LinearLayout linearLayout = this.H;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.J;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            ImageView imageView4 = this.O;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            ImageView imageView5 = this.P;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
            ImageView imageView6 = this.R;
            if (imageView6 != null) {
                imageView6.setVisibility(8);
            }
            ClingDeviceDialog clingDeviceDialog = this.N0;
            if (clingDeviceDialog != null && clingDeviceDialog.isShowing()) {
                this.N0.dismiss();
            }
            BarrageHorizonalDialog barrageHorizonalDialog = this.f457x;
            if (barrageHorizonalDialog != null && barrageHorizonalDialog.isShowing()) {
                this.f457x.dismiss();
            }
            RecommandVideosEntity recommandVideosEntity = this.g;
            if (recommandVideosEntity == null || recommandVideosEntity.getType_pid() == 0 || (imageView = this.L) == null || this.X == null) {
                return;
            }
            imageView.setVisibility(0);
            this.X.setVisibility(0);
            return;
        }
        Log.i("wangyi", "竖屏");
        t.a aVar3 = this.f;
        if (aVar3 != null && aVar3.F() != null && this.f.F().getPlaybackControlView() != null) {
            this.f.F().getPlaybackControlView().setFull(false);
        }
        RelativeLayout relativeLayout3 = this.c0;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(0);
        }
        RelativeLayout relativeLayout4 = this.d0;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(8);
        }
        ImageView imageView7 = this.M;
        if (imageView7 != null) {
            imageView7.setVisibility(4);
        }
        ImageView imageView8 = this.K;
        if (imageView8 != null) {
            imageView8.setVisibility(0);
        }
        ImageView imageView9 = this.L;
        if (imageView9 != null) {
            imageView9.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.H;
        if (linearLayout3 != null && this.X != null && this.I != null && this.J != null && this.O != null) {
            linearLayout3.setVisibility(8);
            this.X.setVisibility(8);
            this.I.setVisibility(8);
            this.J.setVisibility(8);
            this.O.setVisibility(0);
        }
        ImageView imageView10 = this.O;
        if (imageView10 != null && imageView10.getTag().equals("select")) {
            this.P.setVisibility(0);
        }
        BarrageDialog barrageDialog = this.v;
        if (barrageDialog != null && barrageDialog.isShowing()) {
            this.v.dismiss();
        }
        com.mgs.carparking.widgets.dialog.g gVar = this.l;
        if (gVar != null && gVar.isShowing()) {
            this.l.dismiss();
        }
        com.mgs.carparking.widgets.dialog.f fVar = this.n;
        if (fVar != null) {
            if (fVar.isShowing()) {
                this.n.dismiss();
            }
            sa.k kVar = this.n.v;
            if (kVar != null && kVar.isShowing()) {
                this.n.v.dismiss();
            }
        }
        com.mgs.carparking.widgets.dialog.c cVar = this.o;
        if (cVar != null && cVar.isShowing()) {
            this.o.dismiss();
        }
        com.mgs.carparking.widgets.dialog.d dVar = this.q;
        if (dVar != null && dVar.isShowing()) {
            this.q.dismiss();
        }
        com.mgs.carparking.widgets.dialog.b bVar = this.m;
        if (bVar != null && bVar.isShowing()) {
            this.m.dismiss();
        }
        com.mgs.carparking.widgets.dialog.e eVar = this.r;
        if (eVar != null && eVar.isShowing()) {
            this.r.dismiss();
        }
        com.mgs.carparking.widgets.dialog.a aVar4 = this.O0;
        if (aVar4 != null && aVar4.isShowing()) {
            this.O0.dismiss();
        }
        ImageView imageView11 = this.R;
        if (imageView11 != null) {
            imageView11.setVisibility(0);
        }
    }

    public void showAdAwardCenterPlayerType(boolean z2, boolean z3, boolean z4, List<AdInfoDetailEntry> list, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, t.a aVar, int i4) {
        AdInfoDetailEntry adInfoDetailEntry = (AdInfoDetailEntry) AppApplication.adInfoEntry.getAd_position_13().get(i4);
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() <= 0) {
                adPlayCenterGDT(z2, z3, z4, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, aVar, i4);
                return;
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(52)) {
                adPlayCenterGDT(z2, z3, z4, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, aVar, i4);
                return;
            } else {
                int i5 = i4 + 1;
                showAdAwardCenterPlayerType(z2, z3, z4, list, activity, videoPlayerView, i2, i3, view, handler, aVar, i5 == list.size() ? 0 : i5);
                return;
            }
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() <= 0) {
                adPlayCenterTd(z2, z3, z4, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, aVar, i4);
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(52)) {
                adPlayCenterTd(z2, z3, z4, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, aVar, i4);
            } else {
                int i6 = i4 + 1;
                showAdAwardCenterPlayerType(z2, z3, z4, list, activity, videoPlayerView, i2, i3, view, handler, aVar, i6 == list.size() ? 0 : i6);
            }
        }
    }

    public void showAdAwardPlayerType(boolean z2, boolean z3, List<AdInfoDetailEntry> list, Activity activity, VideoPlayerView videoPlayerView, int i2, int i3, View view, Handler handler, t.a aVar, int i4) {
        AdInfoDetailEntry adInfoDetailEntry = (AdInfoDetailEntry) AppApplication.adInfoEntry.getAd_position_4().get(i4);
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() <= 0) {
                adPlayWx(z2, z3, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, aVar, i4);
                return;
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(8)) {
                adPlayWx(z2, z3, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, aVar, i4);
                return;
            } else {
                int i5 = i4 + 1;
                showAdAwardPlayerType(z2, z3, list, activity, videoPlayerView, i2, i3, view, handler, aVar, i5 == list.size() ? 0 : i5);
                return;
            }
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() <= 0) {
                showOsetPlayAd(z2, z3, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, aVar, i4);
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(29)) {
                showOsetPlayAd(z2, z3, adInfoDetailEntry, activity, videoPlayerView, i2, i3, view, handler, aVar, i4);
            } else {
                int i6 = i4 + 1;
                showAdAwardPlayerType(z2, z3, list, activity, videoPlayerView, i2, i3, view, handler, aVar, i6 == list.size() ? 0 : i6);
            }
        }
    }

    public void toggleClingOpenDialog(boolean z2) {
        if (z2) {
            if (this.u0 == null) {
                this.u0 = sa.h.a(this, this.v0.getRoot(), false);
            }
            this.u0.show();
        } else {
            Dialog dialog = this.u0;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D1(j9.v vVar) throws Exception {
        if (vVar.getType() == 1) {
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).L0(vVar.a(), 1);
        } else {
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).N0(vVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I1(Void r1) {
        if (l0.z() == 0) {
            startActivity(LoginActivity.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J1(c0 c0Var) throws Exception {
        if (!ak.o.b(l0.P())) {
            ua.c.c(this, l0.P(), R.drawable.ic_avatar_default, R.drawable.ic_avatar_default, ((ActivityVideoPlayDetailBinding) this.a).g, false);
        } else {
            ((ActivityVideoPlayDetailBinding) this.a).g.setImageResource(R.drawable.ic_avatar_login_default);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M1(Boolean bool) {
        if (bool.booleanValue()) {
            l0.g0(1);
            Dialog dialog = this.t0;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.H0.postDelayed(new z(), 300L);
            return;
        }
        nj.a.a().b(new j9.e(this.w0, false));
        Dialog dialog2 = this.t0;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N1(Boolean bool) {
        if (bool.booleanValue()) {
            Dialog dialog = this.u0;
            if (dialog != null) {
                dialog.dismiss();
            }
            safedk_ComponentActivity_startActivityForResult_400537aeb948a6492f65a13e4d0b0824(this, new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())), 1);
            return;
        }
        Dialog dialog2 = this.u0;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P1(g0 g0Var) throws Exception {
        ArrayList arrayListQueryItemHistory = VideoLookHistoryDao.getInstance().queryItemHistory(this.y);
        if (arrayListQueryItemHistory.size() > 0) {
            this.C = (VideoLookHistoryEntry) arrayListQueryItemHistory.get(0);
        }
        getSignInfo();
        this.Z.setVisibility(8);
        this.b0.setVisibility(8);
        if (((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
            ((ActivityVideoPlayDetailBinding) this.a).a.e(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q1(j9.d dVar) throws Exception {
        this.w0 = dVar.a();
        toggleErrorCodeDialog(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V1(f0 f0Var) throws Exception {
        if (f0Var.a() != null) {
            this.x0 = true;
            this.D = f0Var.a();
        } else {
            this.D = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W1(j9.b bVar) throws Exception {
        if (s.e.k(this)) {
            LeLinkHorizalPop();
        } else {
            LelinkPop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y1(String str) {
        da.a.a(this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z1(Integer num) {
        insertHistory();
        if (!da.e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", num.intValue());
            bundle.putInt("language_type", this.B);
            startActivity(VideoPlayDetailActivity.class, bundle);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c2(Integer num) {
        if (!da.e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", this.y);
            bundle.putInt("language_type", num.intValue());
            startActivity(VideoPlayDetailActivity.class, bundle);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d2(Integer num) {
        if (!da.e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", num.intValue());
            startActivity(VideoPlayDetailActivity.class, bundle);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e2(Integer num) {
        if (!da.e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", num.intValue());
            bundle.putInt("flag", 1);
            startActivity(SpecialDetailNewActivity.class, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f2(long j2) {
        long jD;
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.n0) + l0.U();
        if (l0.d() > 0) {
            jD = l0.d();
        } else {
            jD = 3600000;
        }
        if (jCurrentTimeMillis > jD && l0.F() < l0.A()) {
            this.s0.b();
            this.s0 = null;
            t.a aVar = this.f;
            if (aVar != null && aVar.D() != null && this.f.H() && !((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
                if (l0.h() == 1) {
                    loadAdCenterPlay(false, true, false, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
                } else {
                    loadAdCenterPlay(false, true, true, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1(Void r2) {
        if (ak.o.b(l0.G())) {
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).e0();
            return;
        }
        if (AppApplication.port < 7000) {
            AppApplication.loadP2pSdk();
        }
        getSignInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k1(Void r1) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1(j9.c cVar) throws Exception {
        this.n0 = System.currentTimeMillis();
        VideoAdLookDao.getInstance().insertVideoAd(this.y + "" + this.z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v1(Void r1) {
        AppApplication.loadP2pSdk();
        getSignInfo();
    }

    public void enterLoadAd() {
        if (l0.v() == 0) {
            loadAdPlay(false, false, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
        } else if (l0.U() >= l0.j()) {
            loadAdPlay(false, false, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
        } else {
            j2();
        }
    }

    public void enterLoadAdNew() {
        if (l0.v() == 0) {
            loadAdPlay(false, true, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
        } else if (l0.U() >= l0.j()) {
            loadAdPlay(false, true, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
        } else {
            j2();
        }
    }

    public final void g2(int i2) {
        int i3;
        if (!l0.x() && AppApplication.adInfoEntry.getAd_position_21() != null && AppApplication.adInfoEntry.getAd_position_21().size() > 0) {
            List ad_position_21 = AppApplication.adInfoEntry.getAd_position_21();
            int num = AdNumShowDao.getInstance().getNum(108);
            if (num >= ad_position_21.size() - 1) {
                i3 = 0;
            } else {
                i3 = num + 1;
            }
            if (l0.h() == 1) {
                loadClingAdType(ad_position_21, this, i3, false);
                return;
            } else {
                loadClingAdType(ad_position_21, this, i3, true);
                return;
            }
        }
        if (i2 == 1) {
            LeLinkHorizalPop();
        } else {
            LelinkPop();
        }
    }

    public String getip() {
        return Formatter.formatIpAddress(((WifiManager) getApplicationContext().getSystemService("wifi")).getConnectionInfo().getIpAddress());
    }

    public final void i1(RecommandVideosEntity recommandVideosEntity) {
        long jD;
        this.B = recommandVideosEntity.getAudio_type();
        if (l0.i() == 1 || recommandVideosEntity.getHide_ad() == 1) {
            findViewById(R.id.video_top_ad).setVisibility(0);
        }
        if (!l0.x() && !l0.E().equals("none")) {
            this.Z.setVisibility(0);
            this.b0.setVisibility(0);
        } else {
            this.Z.setVisibility(8);
            this.b0.setVisibility(8);
        }
        this.f.l0(recommandVideosEntity.getVod_duration_free());
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).Q0(recommandVideosEntity.getType_pid(), recommandVideosEntity.getVod_tag(), recommandVideosEntity.getVod_area());
        if (recommandVideosEntity.getVod_collection() != null && recommandVideosEntity.getVod_collection().size() > 0) {
            List<VideoBean> vod_collection = recommandVideosEntity.getVod_collection();
            this.h = vod_collection;
            if (vod_collection.size() > 0) {
                for (VideoBean videoBean : this.h) {
                    videoBean.setOrginal_url(videoBean.getVod_url());
                    if (videoBean.is_p2p() == 1) {
                        videoBean.setVod_url(da.e.B(videoBean.getVod_url()));
                    }
                }
                if (recommandVideosEntity.getType_pid() != 1 && recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
                    if (recommandVideosEntity.getType_pid() == 3) {
                        ((VIDEOPLAYDETAILVIEWMODEL) this.b).y.set(Boolean.TRUE);
                        ((VIDEOPLAYDETAILVIEWMODEL) this.b).x.set(Boolean.FALSE);
                        VideoLookHistoryEntry videoLookHistoryEntry = this.C;
                        if (videoLookHistoryEntry != null) {
                            int current = videoLookHistoryEntry.getCurrent();
                            this.A = current;
                            if (current >= this.h.size()) {
                                this.A = this.h.size() - 1;
                            }
                            this.z = this.h.get(this.A).getCollection();
                            ((VIDEOPLAYDETAILVIEWMODEL) this.b).R0(this.h, this.C.getCurrent(), recommandVideosEntity.getVod_pic());
                            this.f.c0(this.C.getContentPosition());
                        } else {
                            this.z = this.h.get(0).getCollection();
                            ((VIDEOPLAYDETAILVIEWMODEL) this.b).R0(this.h, 0, recommandVideosEntity.getVod_pic());
                        }
                        ((ActivityVideoPlayDetailBinding) this.a).a.setTitle(recommandVideosEntity.getVod_name() + " " + this.h.get(this.A).getTitle());
                    } else {
                        ObservableField observableField = ((VIDEOPLAYDETAILVIEWMODEL) this.b).y;
                        Boolean bool = Boolean.FALSE;
                        observableField.set(bool);
                        ((VIDEOPLAYDETAILVIEWMODEL) this.b).x.set(bool);
                    }
                } else {
                    ((VIDEOPLAYDETAILVIEWMODEL) this.b).x.set(Boolean.TRUE);
                    ((VIDEOPLAYDETAILVIEWMODEL) this.b).y.set(Boolean.FALSE);
                    VideoLookHistoryEntry videoLookHistoryEntry2 = this.C;
                    if (videoLookHistoryEntry2 != null) {
                        int current2 = videoLookHistoryEntry2.getCurrent();
                        this.A = current2;
                        if (current2 >= this.h.size()) {
                            this.A = this.h.size() - 1;
                        }
                        this.z = this.h.get(this.A).getCollection();
                        ((VIDEOPLAYDETAILVIEWMODEL) this.b).T0(this.h, this.C.getCurrent());
                        this.f.c0(this.C.getContentPosition());
                    } else {
                        this.z = this.h.get(0).getCollection();
                        ((VIDEOPLAYDETAILVIEWMODEL) this.b).T0(this.h, 0);
                    }
                    ((ActivityVideoPlayDetailBinding) this.a).a.setTitle(recommandVideosEntity.getVod_name() + " " + this.h.get(this.A).getTitle());
                }
            }
            if (!this.m0) {
                ((VIDEOPLAYDETAILVIEWMODEL) this.b).K0(this.y, this.z);
                this.m0 = true;
            }
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).M0(true, this.y);
            this.f.Z(this.h.get(this.A).getVod_url());
            if (VideoShareDao.getInstance().isExist(this.y)) {
                recommandVideosEntity.set_share(0);
            }
            if (recommandVideosEntity.is_share() == 1 && l0.I() == 1) {
                this.f.h0();
            } else {
                da.e.a();
                if (!l0.x() && l0.F() < l0.A()) {
                    if (VideoAdLookDao.getInstance().isExist(this.y + "" + this.z)) {
                        if (l0.N() == 0) {
                            if (AppApplication.adInfoEntry.getAd_position_13() != null && AppApplication.adInfoEntry.getAd_position_13().size() > 0) {
                                long jU = l0.U();
                                if (l0.d() > 0) {
                                    jD = l0.d();
                                } else {
                                    jD = 3600000;
                                }
                                if (jU > jD) {
                                    if (l0.h() == 1) {
                                        loadAdPlay(false, false, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
                                    } else {
                                        loadAdPlay(false, true, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
                                    }
                                } else {
                                    this.f.h0();
                                }
                            } else {
                                this.f.h0();
                            }
                        } else if (l0.h() == 1) {
                            enterLoadAd();
                        } else {
                            enterLoadAdNew();
                        }
                    } else if (this.h.get(this.A).is_ad() == 1) {
                        noChangeAd();
                    } else if (l0.h() == 1) {
                        enterLoadAd();
                    } else {
                        enterLoadAdNew();
                    }
                } else {
                    this.f.h0();
                }
            }
            this.f.w(new a());
            this.f.v(new b());
            ((ActivityVideoPlayDetailBinding) this.a).a.getPlaybackControlView().y(new c());
        }
    }

    public final void i2(View view) {
        PopLayoutVideoSeasonItemBinding popLayoutVideoSeasonItemBinding = (PopLayoutVideoSeasonItemBinding) DataBindingUtil.inflate(LayoutInflater.from(ak.r.a()), R.layout.pop_layout_video_season_item, null, false);
        popLayoutVideoSeasonItemBinding.a((VIDEOPLAYDETAILVIEWMODEL) this.b);
        if (this.z0 == null) {
            this.z0 = new PopupWindow(popLayoutVideoSeasonItemBinding.getRoot(), -2, -2, true);
        }
        this.z0.setFocusable(true);
        this.z0.showAsDropDown(view, 0, 0, 80);
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public void initData() {
        super.initData();
        if (ak.o.b(l0.O())) {
            da.c.f("");
        }
        this.y = getIntent().getIntExtra("id", 0);
        this.B = getIntent().getIntExtra("language_type", 0);
        this.U = (ProgressBar) findViewById(R.id.exo_video_audio_brightness_pro_my);
        this.T = (ProgressBar) findViewById(R.id.exo_video_audio_pro_my);
        this.V = (ImageView) findViewById(R.id.exo_video_fast_img_my);
        this.K = (ImageView) findViewById(R.id.iv_back);
        this.M = (ImageView) findViewById(R.id.iv_back_hint);
        this.L = (ImageView) findViewById(R.id.iv_exo_next);
        this.W = (TextView) findViewById(R.id.tv_speed);
        this.a0 = (TextView) findViewById(R.id.tv_set_audio);
        this.X = (TextView) findViewById(R.id.tv_set_num);
        this.y0 = (FrameLayout) findViewById(R.id.flContainer);
        this.H = (LinearLayout) findViewById(R.id.rl_speed);
        this.I = (LinearLayout) findViewById(R.id.ll_audio_subtitle);
        this.J = (LinearLayout) findViewById(R.id.ll_set_num);
        this.c0 = (RelativeLayout) findViewById(R.id.rl_bottom_horizontal);
        this.d0 = (RelativeLayout) findViewById(R.id.rl_bottom_land);
        this.N = (ImageView) findViewById(R.id.iv_barrage);
        this.Y = (TextView) findViewById(R.id.tv_barrage);
        this.O = (ImageView) findViewById(R.id.iv_barrage_horizontal);
        this.P = (ImageView) findViewById(R.id.iv_barrage_write_horizontal);
        this.Q = (ImageView) findViewById(R.id.iv_video_more);
        this.Z = (TextView) findViewById(R.id.tv_openvip_horizontal);
        this.b0 = (ConstraintLayout) findViewById(R.id.vpLayout);
        this.S = (ImageView) findViewById(R.id.iv_lelink_horizontal);
        this.R = (ImageView) findViewById(R.id.iv_lelink_varical);
        this.e0 = (AppCompatTextView) findViewById(R.id.exo_player_restart_id);
        this.C0 = (ImageView) findViewById(R.id.icFast);
        this.D0 = (ImageView) findViewById(R.id.icRetreat);
        this.S.setVisibility(0);
        this.R.setVisibility(0);
        this.K.setOnClickListener(this);
        this.L.setOnClickListener(this);
        this.H.setOnClickListener(this);
        this.I.setOnClickListener(this);
        this.J.setOnClickListener(this);
        this.N.setOnClickListener(this);
        this.Y.setOnClickListener(this);
        this.O.setOnClickListener(this);
        this.P.setOnClickListener(this);
        this.Q.setOnClickListener(this);
        this.Z.setOnClickListener(this);
        this.R.setOnClickListener(this);
        this.S.setOnClickListener(this);
        this.e0.setOnClickListener(this);
        this.D0.setOnClickListener(this);
        this.C0.setOnClickListener(this);
        Glide.with(this).load(Integer.valueOf(R.drawable.ic_is_loading)).into(((ActivityVideoPlayDetailBinding) this.a).d);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.flPauseAd);
        this.j0 = relativeLayout;
        relativeLayout.setOnClickListener(new k());
        this.j0.setVisibility(8);
        PopLayoutVideoCommentItemBinding popLayoutVideoCommentItemBinding = (PopLayoutVideoCommentItemBinding) DataBindingUtil.inflate(LayoutInflater.from(ak.r.a()), R.layout.pop_layout_video_comment_item, null, false);
        this.l0 = popLayoutVideoCommentItemBinding;
        popLayoutVideoCommentItemBinding.a((VIDEOPLAYDETAILVIEWMODEL) this.b);
        DialogClingOpenFloatBinding dialogClingOpenFloatBinding = (DialogClingOpenFloatBinding) DataBindingUtil.inflate(LayoutInflater.from(this), R.layout.dialog_cling_open_float, null, false);
        this.v0 = dialogClingOpenFloatBinding;
        dialogClingOpenFloatBinding.a((VIDEOPLAYDETAILVIEWMODEL) this.b);
        if (!ak.o.b(l0.P())) {
            ua.c.c(this, l0.P(), R.drawable.ic_avatar_default, R.drawable.ic_avatar_default, ((ActivityVideoPlayDetailBinding) this.a).g, false);
        } else {
            ((ActivityVideoPlayDetailBinding) this.a).g.setImageResource(R.drawable.ic_avatar_login_default);
        }
        TvAndComicAdapter tvAndComicAdapter = new TvAndComicAdapter(this);
        this.h0 = tvAndComicAdapter;
        ((ActivityVideoPlayDetailBinding) this.a).w.setAdapter(tvAndComicAdapter);
        VarietyAdapter varietyAdapter = new VarietyAdapter(this);
        this.i0 = varietyAdapter;
        ((ActivityVideoPlayDetailBinding) this.a).x.setAdapter(varietyAdapter);
        CommentListAdapter commentListAdapter = new CommentListAdapter(this);
        this.g0 = commentListAdapter;
        ((ActivityVideoPlayDetailBinding) this.a).v.setAdapter(commentListAdapter);
        initPlayer();
        ArrayList arrayListQueryItemHistory = VideoLookHistoryDao.getInstance().queryItemHistory(this.y);
        if (arrayListQueryItemHistory.size() > 0) {
            VideoLookHistoryEntry videoLookHistoryEntry = (VideoLookHistoryEntry) arrayListQueryItemHistory.get(0);
            this.C = videoLookHistoryEntry;
            this.A0 = videoLookHistoryEntry.getAudiotype();
            this.B0 = this.C.getSubtitletype();
        }
        ArrayList arrayListQueryItemSkipVideo = VideoSkipDao.getInstance().queryItemSkipVideo(this.y);
        if (arrayListQueryItemSkipVideo.size() > 0) {
            this.D = (VideoSkipEntry) arrayListQueryItemSkipVideo.get(0);
            this.x0 = true;
        }
        h1();
        if (ak.o.b(l0.G())) {
            ((VIDEOPLAYDETAILVIEWMODEL) this.b).e0();
        } else {
            if (AppApplication.port < 7000) {
                AppApplication.loadP2pSdk();
            }
            getSignInfo();
        }
        loadAdInfo();
        loadAdFloatViewAd();
    }

    public void initLeLinkView() {
        this.J0 = (TextView) findViewById(R.id.tv_lelink_status);
        this.K0 = (TextView) findViewById(R.id.tv_lelink_name);
        this.M0 = (LinearLayout) findViewById(R.id.ll_lelink_change);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_lelink_close);
        this.L0 = linearLayout;
        linearLayout.setOnClickListener(new o());
        this.M0.setOnClickListener(new p());
    }

    @Override // com.mgs.carparking.app.BaseActivity
    public void initViewObservable() {
        super.initViewObservable();
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).D.observe(this, new q9.l(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).F.observe(this, new q9.d(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).h0.observe(this, new q9.p(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).M.observe(this, new b0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).L.observe(this, new q9.l0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).N.observe(this, new m0(this));
        h(nj.a.a().d(j9.a0.class).subscribe(new n0(this)));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).C0.observe(this, new o0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).e0.observe(this, new p0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).f0.observe(this, new q0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).g0.observe(this, new q9.w(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).b0().observe(this, new h0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).c0().observe(this, new r0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).d0().observe(this, new s0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).Z.observe(this, new t0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).E.observe(this, new u0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).a0.observe(this, new v0(this));
        h(nj.a.a().d(e0.class).subscribe(new w0(this)));
        h(nj.a.a().d(j9.c.class).subscribe(new q9.b(this)));
        h(nj.a.a().d(j9.o.class).subscribe(new q9.c(this)));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).T.observe(this, new q9.e(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).Y.observe(this, new q9.f(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).m.observe(this, new q9.g(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).U.observe(this, new q9.h(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).V.observe(this, new q9.i(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).W.observe(this, new q9.j(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).X.observe(this, new q9.k(this));
        h(nj.a.a().d(j9.v.class).subscribe(new q9.m(this)));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).Q.observe(this, new q9.n(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).S.observe(this, new q9.o(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).O.observe(this, new q9.q(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).P.observe(this, new q9.r(this));
        h(nj.a.a().d(c0.class).subscribe(new q9.s(this)));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).c0.observe(this, new q9.t(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).d0.observe(this, new q9.u(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).U0.observe(this, new q9.v(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).X0.observe(this, new q9.x(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).Y0.observe(this, new q9.y(this));
        h(nj.a.a().d(g0.class).subscribe(new q9.z(this)));
        h(nj.a.a().d(j9.d.class).subscribe(new q9.a0(this)));
        h(nj.a.a().d(j9.e.class).subscribe(new q9.c0(this)));
        h(nj.a.a().d(j9.f.class).subscribe(new q9.d0(this)));
        h(nj.a.a().d(j9.i.class).subscribe(new q9.e0(this)));
        h(nj.a.a().d(f0.class).subscribe(new q9.f0(this)));
        h(nj.a.a().d(j9.b.class).subscribe(new q9.g0(this)));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).b0.observe(this, new i0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).j.observe(this, new j0(this));
        ((VIDEOPLAYDETAILVIEWMODEL) this.b).v0.observe(this, new k0(this));
    }

    public void loadAdFloatAdOnce(List<AdInfoDetailEntry> list, int i2) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i2);
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(103)) {
                    AdNumShowDao.getInstance().updateFloatAdIndexNum(i2);
                    loadFloatAdWX(adInfoDetailEntry);
                    return;
                } else {
                    int i3 = i2 + 1;
                    if (i3 == list.size()) {
                        i3 = 0;
                    }
                    loadAdFloatAdOnce(list, i3);
                    return;
                }
            }
            AdNumShowDao.getInstance().updateFloatAdIndexNum(i2);
            loadFloatAdWX(adInfoDetailEntry);
        }
    }

    public void loadAdPlayInfoOnce(List<AdInfoDetailEntry> list, int i2) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i2);
        this.I0 = adInfoDetailEntry;
        int i3 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (this.I0.getNum() > 0) {
                if (this.I0.getNum() > AdNumShowDao.getInstance().getNum(12)) {
                    AdNumShowDao.getInstance().updatePlayInfoIndex(i2);
                    loadAdWX(this.I0);
                    return;
                } else {
                    int i4 = i2 + 1;
                    if (i4 != list.size()) {
                        i3 = i4;
                    }
                    loadAdPlayInfoOnce(list, i3);
                    return;
                }
            }
            AdNumShowDao.getInstance().updatePlayInfoIndex(i2);
            loadAdWX(this.I0);
            return;
        }
        if (this.I0.getAd_source_id() == 4) {
            if (this.I0.getNum() > 0) {
                if (this.I0.getNum() > AdNumShowDao.getInstance().getNum(13)) {
                    AdNumShowDao.getInstance().updatePlayInfoIndex(i2);
                    loadAdTd1(this.I0);
                    return;
                } else {
                    int i5 = i2 + 1;
                    if (i5 != list.size()) {
                        i3 = i5;
                    }
                    loadAdPlayInfoOnce(list, i3);
                    return;
                }
            }
            AdNumShowDao.getInstance().updatePlayInfoIndex(i2);
            loadAdTd1(this.I0);
        }
    }

    public void loadAdWX(AdInfoDetailEntry adInfoDetailEntry) {
        AdNumShowDao.getInstance().updatePlayInfoTdNum(AdNumShowDao.getInstance().getNum(12) + 1);
        fa.c cVar = new fa.c(this);
        this.E = cVar;
        cVar.a(((ActivityVideoPlayDetailBinding) this.a).r, adInfoDetailEntry);
        da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), 8, adInfoDetailEntry.getAd_id(), 1, 0, 0);
        this.E.c(new n(adInfoDetailEntry));
    }

    public void loadClingAdLovin(Activity activity, AdInfoDetailEntry adInfoDetailEntry, int i2, boolean z2) {
        AdNumShowDao.getInstance().updateClingRewardIndex(i2);
        ea.c cVar = new ea.c(activity, adInfoDetailEntry.getSdk_ad_id());
        a0.c(cVar, this.R, adInfoDetailEntry, new ta.a(this, null, cVar), activity, this.g.getId(), this.z);
    }

    public void loadClingAdType(List<AdInfoDetailEntry> list, Activity activity, int i2, boolean z2) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i2);
        int i3 = 0;
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(109)) {
                    loadClingAdWx(activity, adInfoDetailEntry, i2, z2);
                    return;
                }
                int i4 = i2 + 1;
                if (i4 != list.size()) {
                    i3 = i4;
                }
                loadClingAdType(list, activity, i3, z2);
                return;
            }
            loadClingAdWx(activity, adInfoDetailEntry, i2, z2);
            return;
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() > 0) {
                if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(110)) {
                    loadClingAdLovin(activity, adInfoDetailEntry, i2, z2);
                    return;
                }
                int i5 = i2 + 1;
                if (i5 != list.size()) {
                    i3 = i5;
                }
                loadClingAdType(list, activity, i3, z2);
                return;
            }
            loadClingAdLovin(activity, adInfoDetailEntry, i2, z2);
        }
    }

    public void loadClingAdWx(Activity activity, AdInfoDetailEntry adInfoDetailEntry, int i2, boolean z2) {
        AdNumShowDao.getInstance().updateClingRewardIndex(i2);
        fa.h hVar = new fa.h(activity, adInfoDetailEntry);
        a0.d(hVar, this.R, adInfoDetailEntry, new ta.a(this, hVar, null), this, this.g.getId(), this.z);
    }

    public void noChangeAd() {
        if (l0.h() == 1) {
            if (((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
                return;
            }
            loadAdPlay(false, false, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
            return;
        }
        loadAdPlay(false, true, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.exo_player_restart_id /* 2131362248 */:
                da.e.z(this);
                break;
            case R.id.icFast /* 2131362384 */:
                if (this.f.z() + 10000 <= this.f.A() && s.e.k(this)) {
                    t.a aVar = this.f;
                    aVar.V(aVar.z() + 10000);
                    break;
                }
                break;
            case R.id.icRetreat /* 2131362385 */:
                if (this.f.z() - 10000 >= 0 && s.e.k(this)) {
                    t.a aVar2 = this.f;
                    aVar2.V(aVar2.z() - 10000);
                    break;
                }
                break;
            case R.id.iv_back /* 2131362637 */:
                finish();
                break;
            case R.id.iv_barrage /* 2131362639 */:
                if (this.N.getTag().equals("select")) {
                    this.N.setImageResource(R.drawable.ic_video_detail_danmu);
                    this.Y.setVisibility(8);
                    this.N.setTag("unSelect");
                    this.O.setImageResource(R.drawable.ic_video_detail_danmu);
                    this.O.setVisibility(8);
                    this.O.setTag("unSelect");
                    dj.f fVar = this.F0;
                    if (fVar != null) {
                        fVar.hide();
                    }
                } else {
                    this.N.setImageResource(R.drawable.ic_video_detail_danmu_open);
                    this.Y.setVisibility(0);
                    this.N.setTag("select");
                    this.O.setImageResource(R.drawable.ic_video_detail_danmu_open);
                    this.P.setVisibility(8);
                    this.O.setTag("select");
                    dj.f fVar2 = this.F0;
                    if (fVar2 != null) {
                        fVar2.show();
                    }
                }
                break;
            case R.id.iv_barrage_horizontal /* 2131362640 */:
                if (this.O.getTag().equals("select")) {
                    this.O.setImageResource(R.drawable.ic_video_detail_danmu);
                    this.P.setVisibility(8);
                    this.O.setTag("unSelect");
                    this.N.setImageResource(R.drawable.ic_video_detail_danmu);
                    this.Y.setVisibility(8);
                    this.N.setTag("unSelect");
                    dj.f fVar3 = this.F0;
                    if (fVar3 != null) {
                        fVar3.hide();
                    }
                } else {
                    if (!this.m0) {
                        ((VIDEOPLAYDETAILVIEWMODEL) this.b).K0(this.y, this.z);
                        this.m0 = true;
                    }
                    this.O.setImageResource(R.drawable.ic_video_detail_danmu_open);
                    this.P.setVisibility(0);
                    this.O.setTag("select");
                    this.N.setImageResource(R.drawable.ic_video_detail_danmu_open);
                    this.Y.setVisibility(0);
                    this.N.setTag("select");
                    dj.f fVar4 = this.F0;
                    if (fVar4 != null) {
                        fVar4.show();
                    }
                }
                break;
            case R.id.iv_barrage_write_horizontal /* 2131362641 */:
                BarrageHorizonalDialog barrageHorizonalDialog = new BarrageHorizonalDialog(this);
                this.f457x = barrageHorizonalDialog;
                barrageHorizonalDialog.show();
                this.f457x.i(new g());
                break;
            case R.id.iv_exo_next /* 2131362652 */:
                if (this.f != null) {
                    loadVideoNext();
                }
                break;
            case R.id.iv_lelink_horizontal /* 2131362666 */:
                if (!this.f.F().getAdRewardVisibilty()) {
                    g2(1);
                }
                break;
            case R.id.iv_lelink_varical /* 2131362667 */:
                if (!this.f.F().getAdRewardVisibilty()) {
                    g2(0);
                }
                break;
            case R.id.iv_video_more /* 2131362695 */:
                com.mgs.carparking.widgets.dialog.f fVar5 = new com.mgs.carparking.widgets.dialog.f(this, this, this.g, (VIDEOPLAYDETAILVIEWMODEL) this.b, ((ActivityVideoPlayDetailBinding) this.a).a, this.o, this.z, this.h.get(this.A).getTitle());
                this.n = fVar5;
                fVar5.showAtLocation(((ActivityVideoPlayDetailBinding) this.a).k, 5, 0, 0);
                break;
            case R.id.ll_audio_subtitle /* 2131362741 */:
                if (this.m == null) {
                    com.mgs.carparking.widgets.dialog.b bVar = new com.mgs.carparking.widgets.dialog.b(this, this.f, this.A0, this.B0);
                    this.m = bVar;
                    bVar.b(new d());
                }
                this.m.showAtLocation(((ActivityVideoPlayDetailBinding) this.a).k, 5, 0, 0);
                break;
            case R.id.ll_set_num /* 2131362758 */:
                if (this.h != null) {
                    if (this.g.getType_pid() != 1 && this.g.getType_pid() != 2 && this.g.getType_pid() != 4) {
                        if (this.g.getType_pid() == 3) {
                            com.mgs.carparking.widgets.dialog.e eVar = new com.mgs.carparking.widgets.dialog.e(this, this.h, this.g.getCoverUrl(), this.g.getVod_name(), ((Integer) ((VIDEOPLAYDETAILVIEWMODEL) this.b).z.get()).intValue());
                            this.r = eVar;
                            eVar.showAtLocation(((ActivityVideoPlayDetailBinding) this.a).n, 5, 0, 0);
                        }
                    } else {
                        com.mgs.carparking.widgets.dialog.d dVar = new com.mgs.carparking.widgets.dialog.d(this, this.h, ((Integer) ((VIDEOPLAYDETAILVIEWMODEL) this.b).z.get()).intValue());
                        this.q = dVar;
                        dVar.showAtLocation(((ActivityVideoPlayDetailBinding) this.a).n, 5, 0, 0);
                    }
                }
                break;
            case R.id.rl_speed /* 2131363314 */:
                if (this.l == null) {
                    this.l = new com.mgs.carparking.widgets.dialog.g(this, this.f, this.W);
                }
                this.l.showAtLocation(((ActivityVideoPlayDetailBinding) this.a).k, 5, 0, 0);
                break;
            case R.id.tv_barrage /* 2131363554 */:
                BarrageDialog barrageDialog = new BarrageDialog(this, this);
                this.v = barrageDialog;
                barrageDialog.show();
                t.a aVar3 = this.f;
                if (aVar3 != null && aVar3.D() != null) {
                    this.f.D().setPlayWhenReady(false);
                }
                this.v.setOnDismissListener(new e());
                this.v.i(new f());
                break;
            case R.id.tv_openvip_horizontal /* 2131363601 */:
                ((VIDEOPLAYDETAILVIEWMODEL) this.b).Y.call();
                break;
        }
    }

    @Override // com.mgs.carparking.app.BaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ak.l.d(this, false, R.color.black);
        this.f0 = (AudioManager) getSystemService("audio");
    }

    @Override // com.mgs.carparking.app.BaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        t.a aVar = this.f;
        if (aVar != null) {
            if (aVar.F() != null) {
                if (!((ActivityVideoPlayDetailBinding) this.a).a.getLeLinkVisibilty() && MainActivity.mClingPlayControl == null) {
                    nj.a.a().b(new j9.y());
                }
                this.f.F().K();
            }
            this.f.K();
        }
        d0 d0Var = this.s0;
        if (d0Var != null) {
            d0Var.b();
            this.s0 = null;
        }
        dj.f fVar = this.F0;
        if (fVar != null) {
            fVar.release();
            this.F0 = null;
        }
        if (this.i != null) {
            this.i = null;
        }
        if (this.r != null) {
            this.r = null;
        }
        if (this.q != null) {
            this.q = null;
        }
        if (this.m != null) {
            this.m = null;
        }
        com.mgs.carparking.widgets.dialog.f fVar2 = this.n;
        if (fVar2 != null) {
            if (fVar2.v != null) {
                fVar2.v = null;
            }
            this.n = null;
        }
        if (this.l != null) {
            this.l = null;
        }
        if (this.k != null) {
            this.k = null;
        }
        if (this.j != null) {
            this.i = null;
        }
        if (this.z0 != null) {
            this.z0 = null;
        }
        if (this.t != null) {
            this.t = null;
        }
        com.mgs.carparking.widgets.dialog.l lVar = this.u;
        if (lVar != null) {
            lVar.t.removeCallbacks(null);
            this.u = null;
        }
        if (this.s != null) {
            this.s = null;
        }
        if (this.f457x != null) {
            this.f457x = null;
        }
        if (this.v != null) {
            this.v = null;
        }
        if (this.w != null) {
            this.w = null;
        }
        Handler handler = this.H0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.H0 = null;
        }
        if (this.q0 != null) {
            this.q0 = null;
        }
        if (this.r0 != null) {
            this.r0 = null;
        }
        if (this.t0 != null) {
            this.t0 = null;
        }
        if (this.u0 != null) {
            this.u0 = null;
        }
        if (this.k0 != null) {
            this.k0 = null;
        }
        ClingDeviceDialog clingDeviceDialog = this.N0;
        if (clingDeviceDialog != null) {
            clingDeviceDialog.i();
            this.N0 = null;
        }
        com.mgs.carparking.widgets.dialog.a aVar2 = this.O0;
        if (aVar2 != null) {
            aVar2.f();
            this.O0 = null;
        }
        try {
            w.a.a.s(this);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        insertHistory();
        if (this.f != null) {
            if (!((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
                this.f.L();
            }
            d0 d0Var = this.s0;
            if (d0Var != null) {
                d0Var.b();
                this.s0 = null;
            }
        }
        dj.f fVar = this.F0;
        if (fVar != null && fVar.c()) {
            this.F0.pause();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f0.requestAudioFocus(null, 3, 1);
        if (this.f != null && ((l0.I() != 1 || !((ActivityVideoPlayDetailBinding) this.a).a.getShareStateVisibilty()) && !((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty())) {
            this.f.M();
            if (this.s0 == null) {
                lookAdArrivalTime();
            }
            RelativeLayout relativeLayout = this.j0;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
                this.j0.setVisibility(8);
            }
        }
        dj.f fVar = this.F0;
        if (fVar != null && fVar.c() && this.F0.isPaused()) {
            this.F0.resume();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.n0 = System.currentTimeMillis();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        if (System.currentTimeMillis() - this.n0 >= 10000) {
            l0.c1((System.currentTimeMillis() - this.n0) + l0.U());
            t.a aVar = this.f;
            if (aVar != null && aVar.D() != null && this.f.D().getContentPosition() > 0) {
                ((VIDEOPLAYDETAILVIEWMODEL) this.b).d1(this.y, this.z, (int) (this.f.D().getContentPosition() / 1000), (int) ((System.currentTimeMillis() - this.n0) / 1000), (int) (this.f.D().getDuration() / 1000));
            }
        }
    }

    public void selectLoadAd() {
        if (l0.v() != 0 && (System.currentTimeMillis() - this.n0) + l0.U() < l0.j()) {
            clearAd();
            j2();
        } else {
            if (((ActivityVideoPlayDetailBinding) this.a).a.getAdRewardVisibilty()) {
                return;
            }
            loadAdPlay(false, false, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
        }
    }

    public void selectLoadAdNew() {
        if (l0.v() != 0 && (System.currentTimeMillis() - this.n0) + l0.U() < l0.j()) {
            clearAd();
            j2();
        } else {
            loadAdPlay(false, true, this, ((ActivityVideoPlayDetailBinding) this.a).a, this.y, this.z, this.Y, this.H0, this.f);
        }
    }
}
