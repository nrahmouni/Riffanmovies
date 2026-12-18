package com.mgs.carparking.ui.mine;

import ak.o;
import ak.p;
import ak.r;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import chuangyuan.ycj.videolibrary.widget.VideoPlayerView;
import com.esmoviecine.movie_es.R;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityDownloadVideoPlayBinding;
import com.mgs.carparking.db.AdNumShowDao;
import com.mgs.carparking.db.VideoAdLookDao;
import com.mgs.carparking.db.VideoLookHistoryDao;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.model.DOWNLOADVIDEOPLAYVIEWMODEL;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.mgs.carparking.widgets.dialog.g;
import com.opensource.svgaplayer.proto.ShapeEntity;
import da.a0;
import da.l0;
import fa.h;
import j9.e0;
import java.util.ArrayList;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;
import q.j;
import q.k;
import sa.l;
import v9.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class DownloadVideoPlayActivity extends BaseActivity<ActivityDownloadVideoPlayBinding, DOWNLOADVIDEOPLAYVIEWMODEL> implements View.OnClickListener {
    public h D;
    public ea.c F;
    public t.a f;
    public ProgressBar g;
    public ProgressBar h;
    public ImageView i;
    public ImageView j;
    public com.mgs.carparking.widgets.dialog.b k;
    public VideoDownloadEntity l;
    public VideoLookHistoryEntry m;
    public boolean n;
    public LinearLayout o;
    public LinearLayout p;
    public LinearLayout q;
    public TextView r;
    public ImageView s;
    public TextView t;
    public g u;
    public ImageView v;
    public l w;
    public com.mgs.carparking.widgets.dialog.downloadcomplete.a x;
    public com.mgs.carparking.widgets.dialog.downloadcomplete.b y;
    public List<VideoDownloadEntity> list = new ArrayList();
    public int z = 0;
    public String A = ShapeEntity.ShapeArgs.DEFAULT_D;
    public String B = ShapeEntity.ShapeArgs.DEFAULT_D;
    public Handler C = new Handler();
    public long E = System.currentTimeMillis();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DownloadVideoPlayActivity.this.finish();
        }
    }

    public class b implements q.h {
        public b() {
        }

        public void a(int i) {
            ((ActivityDownloadVideoPlayBinding) ((BaseActivity) DownloadVideoPlayActivity.this).a).a.getGestureFastForwardLayout().setVisibility(0);
            DownloadVideoPlayActivity downloadVideoPlayActivity = DownloadVideoPlayActivity.this;
            ua.c.b(downloadVideoPlayActivity, R.drawable.ic_video_fast, downloadVideoPlayActivity.i, true);
            DownloadVideoPlayActivity.this.f.a0(2.0f, 1.0f);
        }
    }

    public class c implements j {
        public c() {
        }

        public void a(int i, int i2) {
            ((ActivityDownloadVideoPlayBinding) ((BaseActivity) DownloadVideoPlayActivity.this).a).a.getGestureAudioLayout().setVisibility(0);
            DownloadVideoPlayActivity.this.g.setMax(i);
            DownloadVideoPlayActivity.this.g.setProgress(i2);
        }
    }

    public class d implements q.g {
        public d() {
        }

        public void b(int i, int i2) {
            ((ActivityDownloadVideoPlayBinding) ((BaseActivity) DownloadVideoPlayActivity.this).a).a.getGestureBrightnessLayout().setVisibility(0);
            DownloadVideoPlayActivity.this.h.setMax(i);
            DownloadVideoPlayActivity.this.h.setProgress(i2);
        }
    }

    public class e implements k {
        public void a(@Nullable ExoPlaybackException exoPlaybackException) {
        }

        public void c() {
        }

        public void e(boolean z) {
        }

        public e() {
        }

        public void b(long j) {
            DefaultTrackSelector defaultTrackSelector = (DefaultTrackSelector) DownloadVideoPlayActivity.this.f.D().O();
            com.google.android.exoplayer2.trackselection.b.a aVarG = defaultTrackSelector.g();
            if (aVarG != null) {
                for (int i = 0; i < aVarG.c(); i++) {
                    TrackGroupArray trackGroupArrayE = aVarG.e(i);
                    if (1 == aVarG.d(i)) {
                        for (int i2 = 0; i2 < trackGroupArrayE.a; i2++) {
                            TrackGroup trackGroupA = trackGroupArrayE.a(i2);
                            Log.d("checkAudio", trackGroupA.a(0).toString());
                            if (i2 == 0 && DownloadVideoPlayActivity.this.A.equals(ShapeEntity.ShapeArgs.DEFAULT_D) && !o.b(trackGroupA.a(0).A)) {
                                DownloadVideoPlayActivity.this.A = trackGroupA.a(0).A;
                            }
                        }
                    } else if (3 == aVarG.d(i)) {
                        for (int i3 = 0; i3 < trackGroupArrayE.a; i3++) {
                            TrackGroup trackGroupA2 = trackGroupArrayE.a(i3);
                            Log.d("checkSubTitle", trackGroupA2.a(0).toString());
                            if (i3 == 0 && DownloadVideoPlayActivity.this.B.equals(ShapeEntity.ShapeArgs.DEFAULT_D) && !o.b(trackGroupA2.a(0).A)) {
                                DownloadVideoPlayActivity.this.B = trackGroupA2.a(0).A;
                            }
                        }
                    }
                }
            }
            defaultTrackSelector.L(defaultTrackSelector.v().f().h(DownloadVideoPlayActivity.this.B).g(DownloadVideoPlayActivity.this.A));
        }

        public void d() {
            List<VideoDownloadEntity> list = DownloadVideoPlayActivity.this.list;
            if (list == null || list.size() <= 0 || DownloadVideoPlayActivity.this.z == DownloadVideoPlayActivity.this.list.size() - 1) {
                return;
            }
            DownloadVideoPlayActivity.this.loadVideoNext();
        }
    }

    public class f implements com.mgs.carparking.widgets.dialog.b.c {
        public f() {
        }

        @Override // com.mgs.carparking.widgets.dialog.b.c
        public void a(String str) {
            DownloadVideoPlayActivity.this.B = str;
        }

        @Override // com.mgs.carparking.widgets.dialog.b.c
        public void b(String str) {
            DownloadVideoPlayActivity.this.A = str;
        }
    }

    public void adLovinTd(boolean z, boolean z2, AdInfoDetailEntry adInfoDetailEntry, Activity activity, VideoPlayerView videoPlayerView, int i, int i2, View view, Handler handler, t.a aVar, int i3) {
        if (z2 && adInfoDetailEntry.getNew_user_has_ad() != 1) {
            this.f.h0();
            return;
        }
        ea.c cVar = new ea.c(this, adInfoDetailEntry.getSdk_ad_id());
        this.F = cVar;
        a0.f(z, cVar, adInfoDetailEntry, activity, videoPlayerView, i, i2, view, handler, i3, ShapeEntity.ShapeArgs.DEFAULT_D);
    }

    public void adPlayWx(boolean z, boolean z2, AdInfoDetailEntry adInfoDetailEntry, Activity activity, VideoPlayerView videoPlayerView, int i, int i2, View view, Handler handler, t.a aVar, int i3) {
        if (z2 && adInfoDetailEntry.getNew_user_has_ad() != 1) {
            this.f.h0();
            return;
        }
        h hVar = new h(this, adInfoDetailEntry);
        this.D = hVar;
        a0.g(z, hVar, adInfoDetailEntry, activity, videoPlayerView, i, i2, view, handler, i3, ShapeEntity.ShapeArgs.DEFAULT_D);
    }

    public int initContentView(Bundle bundle) {
        return R.layout.activity_download_video_play;
    }

    public int initVariableId() {
        return 7;
    }

    public void loadAdPlay(boolean z, boolean z2, Activity activity, VideoPlayerView videoPlayerView, int i, int i2, View view, Handler handler, t.a aVar) {
        if (AppApplication.adInfoEntry.getAd_position_4() == null || AppApplication.adInfoEntry.getAd_position_4().size() <= 0) {
            this.f.h0();
            return;
        }
        List ad_position_4 = AppApplication.adInfoEntry.getAd_position_4();
        int num = AdNumShowDao.getInstance().getNum(23);
        if (num >= ad_position_4.size() - 1) {
            if (!z2) {
                showAdAwardPlayerType(z, z2, ad_position_4, activity, videoPlayerView, i, i2, view, handler, this.f, 0);
                return;
            }
            if (ad_position_4.get(0).getNew_user_has_ad() != 1) {
                clearAd();
            } else if (((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a.getAdRewardVisibilty()) {
                return;
            }
            showAdAwardPlayerType(z, z2, ad_position_4, activity, videoPlayerView, i, i2, view, handler, this.f, 0);
            return;
        }
        if (!z2) {
            showAdAwardPlayerType(z, z2, ad_position_4, activity, videoPlayerView, i, i2, view, handler, this.f, num + 1);
            return;
        }
        int i3 = num + 1;
        if (ad_position_4.get(i3).getNew_user_has_ad() != 1) {
            clearAd();
        } else if (((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a.getAdRewardVisibilty()) {
            return;
        }
        showAdAwardPlayerType(z, z2, ad_position_4, activity, videoPlayerView, i, i2, view, handler, this.f, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(j9.e eVar) throws Exception {
        if (((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a.getAdRewardVisibilty()) {
            ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a.e(8);
            if (this.f != null) {
                if (!eVar.a()) {
                    this.f.h0();
                    return;
                }
                this.f.M();
                if (eVar.b()) {
                    return;
                }
                this.E = System.currentTimeMillis();
                l0.c1(l0.j());
            }
        }
    }

    public void clearAd() {
        if (((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a.getAdRewardVisibilty()) {
            ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a.e(8);
        }
        h hVar = this.D;
        if (hVar != null) {
            hVar.a();
            this.D = null;
        }
        ea.c cVar = this.F;
        if (cVar != null) {
            cVar.a();
            this.F = null;
        }
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public DOWNLOADVIDEOPLAYVIEWMODEL m2initViewModel() {
        return new DOWNLOADVIDEOPLAYVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    public void insertHistory() {
        if (this.f.D() == null || this.f.D().getContentPosition() <= 0) {
            return;
        }
        VideoLookHistoryEntry videoLookHistoryEntry = new VideoLookHistoryEntry();
        videoLookHistoryEntry.setId(this.l.getId());
        if (this.l.getVideoType() == 2 || this.l.getVideoType() == 4 || this.l.getVideoType() == 3) {
            videoLookHistoryEntry.setName(this.l.getComplete_name());
        } else {
            videoLookHistoryEntry.setName(this.l.getName());
        }
        videoLookHistoryEntry.setCoverUrl(this.l.getCoverUrl());
        videoLookHistoryEntry.setVideoDesc(ShapeEntity.ShapeArgs.DEFAULT_D);
        videoLookHistoryEntry.setVideoType(this.l.getVideoType());
        videoLookHistoryEntry.setUrl(this.l.getUrl());
        videoLookHistoryEntry.setUpdateTime(System.currentTimeMillis());
        videoLookHistoryEntry.setCurrent(this.l.getVideo_position());
        videoLookHistoryEntry.setContentPosition(this.f.D().getContentPosition());
        videoLookHistoryEntry.setDuration(this.f.A());
        videoLookHistoryEntry.setAudiotype(this.A);
        videoLookHistoryEntry.setSubtitletype(this.B);
        VideoLookHistoryDao.getInstance().insertHistory(videoLookHistoryEntry);
    }

    public void loadVideoNext() {
        String url;
        if (this.list.size() > 0) {
            if (this.z >= this.list.size() - 1) {
                p.b(r.a().getResources().getString(R.string.str_play_last_tip));
                return;
            }
            int i = this.z + 1;
            this.z = i;
            VideoDownloadEntity videoDownloadEntity = this.list.get(i);
            this.l = videoDownloadEntity;
            if (o.b(videoDownloadEntity.getOrginal_url())) {
                url = this.l.getUrl();
            } else if (this.l.getOrginal_url().endsWith(".mp4")) {
                url = "http://127.0.0.1:" + AppApplication.port + "/resource.mp4?src=" + da.f.a(this.l.getOrginal_url());
            } else {
                url = "http://127.0.0.1:" + AppApplication.port + "/resource.m3u8?src=" + da.f.a(this.l.getOrginal_url());
            }
            this.f.S();
            this.f.Z(url);
            ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a.setTitle(this.l.getComplete_name());
            this.f.c0(0L);
            this.f.h0();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        t.a aVar = this.f;
        if (aVar == null || !aVar.I()) {
            finish();
        } else {
            finish();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        t.a aVar = this.f;
        if (aVar != null) {
            aVar.J(configuration);
        }
        super.onConfigurationChanged(configuration);
    }

    public void setNumPlay(int i) {
        String url;
        VideoDownloadEntity videoDownloadEntity = this.list.get(i);
        this.l = videoDownloadEntity;
        if (o.b(videoDownloadEntity.getOrginal_url())) {
            url = this.l.getUrl();
        } else if (this.l.getOrginal_url().endsWith(".mp4")) {
            url = "http://127.0.0.1:" + AppApplication.port + "/resource.mp4?src=" + da.f.a(this.l.getOrginal_url());
        } else {
            url = "http://127.0.0.1:" + AppApplication.port + "/resource.m3u8?src=" + da.f.a(this.l.getOrginal_url());
        }
        this.f.S();
        this.f.Z(url);
        ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a.setTitle(this.l.getComplete_name());
        this.f.c0(0L);
        this.f.h0();
    }

    public void showAdAwardPlayerType(boolean z, boolean z2, List<AdInfoDetailEntry> list, Activity activity, VideoPlayerView videoPlayerView, int i, int i2, View view, Handler handler, t.a aVar, int i3) {
        AdInfoDetailEntry adInfoDetailEntry = (AdInfoDetailEntry) AppApplication.adInfoEntry.getAd_position_4().get(i3);
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() <= 0) {
                adPlayWx(z, z2, adInfoDetailEntry, activity, videoPlayerView, i, i2, view, handler, aVar, i3);
                return;
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(8)) {
                adPlayWx(z, z2, adInfoDetailEntry, activity, videoPlayerView, i, i2, view, handler, aVar, i3);
                return;
            } else {
                int i4 = i3 + 1;
                showAdAwardPlayerType(z, z2, list, activity, videoPlayerView, i, i2, view, handler, aVar, i4 == list.size() ? 0 : i4);
                return;
            }
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() <= 0) {
                adLovinTd(z, z2, adInfoDetailEntry, activity, videoPlayerView, i, i2, view, handler, aVar, i3);
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(29)) {
                adLovinTd(z, z2, adInfoDetailEntry, activity, videoPlayerView, i, i2, view, handler, aVar, i3);
            } else {
                int i5 = i3 + 1;
                showAdAwardPlayerType(z, z2, list, activity, videoPlayerView, i, i2, view, handler, aVar, i5 == list.size() ? 0 : i5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(j9.c cVar) throws Exception {
        this.E = System.currentTimeMillis();
        VideoAdLookDao.getInstance().insertVideoAd(this.l.getId() + ShapeEntity.ShapeArgs.DEFAULT_D + this.l.getCollection());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(e0 e0Var) throws Exception {
        this.z = e0Var.a();
        if (this.l.getVideoType() == 3) {
            setNumPlay(e0Var.a());
        } else if (this.l.getVideoType() == 2 || this.l.getVideoType() == 4) {
            setNumPlay(e0Var.a());
        }
    }

    public void enterLoadAd() {
        if (l0.v() == 0) {
            loadAdPlay(false, false, this, ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a, this.l.getId(), this.l.getCollection(), this.r, this.C, this.f);
        } else if (l0.U() >= l0.j()) {
            loadAdPlay(false, false, this, ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a, this.l.getId(), this.l.getCollection(), this.r, this.C, this.f);
        } else {
            this.f.h0();
        }
    }

    public void enterLoadAdNew() {
        if (l0.v() == 0) {
            loadAdPlay(false, true, this, ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a, this.l.getId(), this.l.getCollection(), this.r, this.C, this.f);
        } else if (l0.U() >= l0.j()) {
            loadAdPlay(false, true, this, ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a, this.l.getId(), this.l.getCollection(), this.r, this.C, this.f);
        } else {
            this.f.h0();
        }
    }

    public void initData() {
        String url;
        super.initData();
        this.l = (VideoDownloadEntity) getIntent().getSerializableExtra("videoDownloadEntry");
        this.list = (List) getIntent().getSerializableExtra("videoDownloadList");
        this.n = getIntent().getBooleanExtra("flag", false);
        this.r = (TextView) findViewById(R.id.tv_speed);
        this.o = (LinearLayout) findViewById(R.id.rl_speed);
        this.q = (LinearLayout) findViewById(R.id.ll_set_num);
        this.p = (LinearLayout) findViewById(R.id.ll_audio_subtitle);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(R.id.iv_video_more);
        this.v = imageView;
        imageView.setOnClickListener(this);
        ArrayList arrayListQueryItemHistory = VideoLookHistoryDao.getInstance().queryItemHistory(this.l.getId());
        if (arrayListQueryItemHistory.size() > 0) {
            for (int i = 0; i < arrayListQueryItemHistory.size(); i++) {
                if (this.l.getComplete_name().equals(((VideoLookHistoryEntry) arrayListQueryItemHistory.get(i)).getName())) {
                    VideoLookHistoryEntry videoLookHistoryEntry = (VideoLookHistoryEntry) arrayListQueryItemHistory.get(i);
                    this.m = videoLookHistoryEntry;
                    this.A = videoLookHistoryEntry.getAudiotype();
                    this.B = this.m.getSubtitletype();
                }
            }
        }
        if (this.list != null) {
            for (int i2 = 0; i2 < this.list.size(); i2++) {
                if (this.l.getStreamid().equals(this.list.get(i2).getStreamid())) {
                    this.z = i2;
                    break;
                }
            }
        }
        this.j = (ImageView) findViewById(R.id.exo_controls_back);
        this.h = (ProgressBar) findViewById(R.id.exo_video_audio_brightness_pro_my);
        this.g = (ProgressBar) findViewById(R.id.exo_video_audio_pro_my);
        this.i = (ImageView) findViewById(R.id.exo_video_fast_img_my);
        this.s = (ImageView) findViewById(R.id.iv_exo_next);
        this.t = (TextView) findViewById(R.id.tv_set_num);
        this.s.setOnClickListener(this);
        this.q.setOnClickListener(this);
        if (this.n) {
            this.s.setVisibility(0);
            this.q.setVisibility(0);
        }
        this.j.setOnClickListener(new a());
        this.f = new t.e.b(this, 1, R.id.exo_play_context_id).d(new u.a(this)).h(true).i(false).k(false).j(this.l.getComplete_name()).e(new d()).g(new c()).f(new b()).b();
        if (!o.b(this.l.getOrginal_url())) {
            if (this.l.getOrginal_url().endsWith(".mp4")) {
                url = "http://127.0.0.1:" + AppApplication.port + "/resource.mp4?src=" + da.f.a(this.l.getOrginal_url());
            } else {
                url = "http://127.0.0.1:" + AppApplication.port + "/resource.m3u8?src=" + da.f.a(this.l.getOrginal_url());
            }
        } else {
            url = this.l.getUrl();
        }
        if (!o.b(url)) {
            this.f.Z(url);
            VideoLookHistoryEntry videoLookHistoryEntry2 = this.m;
            if (videoLookHistoryEntry2 != null) {
                this.f.c0(videoLookHistoryEntry2.getContentPosition());
            }
            Log.i("wangyi", "播放链接为：" + this.l.getUrl());
        }
        da.e.a();
        if (!l0.x() && l0.F() < l0.A()) {
            if (VideoAdLookDao.getInstance().isExist(this.l.getId() + ShapeEntity.ShapeArgs.DEFAULT_D + this.l.getCollection())) {
                if (l0.N() == 0) {
                    this.f.h0();
                } else if (l0.h() == 1) {
                    enterLoadAd();
                } else {
                    enterLoadAdNew();
                }
            } else if (l0.h() == 1) {
                enterLoadAd();
            } else {
                enterLoadAdNew();
            }
        } else {
            this.f.h0();
        }
        this.f.v(new e());
        ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a.O(true);
        setRequestedOrientation(0);
        getWindow().getDecorView().setSystemUiVisibility(0);
    }

    public void initViewObservable() {
        super.initViewObservable();
        h(nj.a.a().d(e0.class).subscribe(new v9.h(this)));
        h(nj.a.a().d(j9.e.class).subscribe(new i(this)));
        h(nj.a.a().d(j9.c.class).subscribe(new v9.j(this)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_exo_next /* 2131362652 */:
                if (this.f != null) {
                    loadVideoNext();
                }
                break;
            case R.id.iv_video_more /* 2131362695 */:
                l lVar = new l(this, this, ((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a);
                this.w = lVar;
                lVar.showAtLocation(((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a, 5, 0, 0);
                break;
            case R.id.ll_audio_subtitle /* 2131362741 */:
                if (this.k == null) {
                    com.mgs.carparking.widgets.dialog.b bVar = new com.mgs.carparking.widgets.dialog.b(this, this.f, this.A, this.B);
                    this.k = bVar;
                    bVar.b(new f());
                }
                this.k.showAtLocation(((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a, 5, 0, 0);
                break;
            case R.id.ll_set_num /* 2131362758 */:
                VideoDownloadEntity videoDownloadEntity = this.l;
                if (videoDownloadEntity != null) {
                    if (videoDownloadEntity.getVideoType() != 2 && this.l.getVideoType() != 4) {
                        if (this.l.getVideoType() == 3) {
                            com.mgs.carparking.widgets.dialog.downloadcomplete.b bVar2 = new com.mgs.carparking.widgets.dialog.downloadcomplete.b(this, this.list, this.z);
                            this.y = bVar2;
                            bVar2.showAtLocation(((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a, 5, 0, 0);
                        }
                    } else {
                        com.mgs.carparking.widgets.dialog.downloadcomplete.a aVar = new com.mgs.carparking.widgets.dialog.downloadcomplete.a(this, this.list, this.z);
                        this.x = aVar;
                        aVar.showAtLocation(((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a, 5, 0, 0);
                    }
                }
                break;
            case R.id.rl_speed /* 2131363314 */:
                if (this.u == null) {
                    this.u = new g(this, this.f, this.r);
                }
                this.u.showAtLocation(((ActivityDownloadVideoPlayBinding) ((BaseActivity) this).a).a, 5, 0, 0);
                break;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ak.l.d(this, false, R.color.black);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        t.a aVar = this.f;
        if (aVar != null) {
            aVar.K();
        }
        if (this.u != null) {
            this.u = null;
        }
        if (this.w != null) {
            this.w = null;
        }
        if (this.x != null) {
            this.x = null;
        }
        if (this.y != null) {
            this.y = null;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        insertHistory();
        t.a aVar = this.f;
        if (aVar != null) {
            aVar.L();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        t.a aVar = this.f;
        if (aVar != null) {
            aVar.M();
        }
    }
}
