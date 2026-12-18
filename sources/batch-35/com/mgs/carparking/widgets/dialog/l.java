package com.mgs.carparking.widgets.dialog;

import ak.o;
import ak.p;
import ak.r;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.db.AdNumShowDao;
import com.mgs.carparking.db.VideoDownloadDao;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.mgs.carparking.netbean.DownloadInfoEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.VideoBean;
import com.mgs.carparking.ui.mine.DownloadActivity;
import com.vungle.mediation.R;
import da.a0;
import da.g0;
import da.l0;
import da.x;
import fg.u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.http.BaseResponse;
import okhttp3.Response;

/* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class l extends PopupWindow {
    public Context a;
    public VIDEOPLAYDETAILVIEWMODEL b;
    public List<VideoBean> c;
    public RecyclerView d;
    public VideoDownloadAdapter e;
    public RelativeLayout f;
    public RelativeLayout g;
    public TextView h;
    public TextView i;
    public TextView j;
    public List<VideoDownloadEntity> k;
    public Dialog l;
    public TextView m;
    public TextView n;
    public TextView o;
    public List<DownloadInfoEntry> p;
    public int q;
    public String r;
    public String s;
    public Handler t;
    public String u;
    public j v;
    public int w;
    public boolean x;

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class a implements VideoDownloadAdapter.c {
        public final /* synthetic */ Context a;
        public final /* synthetic */ List b;
        public final /* synthetic */ Activity c;
        public final /* synthetic */ RecommandVideosEntity d;

        public a(Context context, List list, Activity activity, RecommandVideosEntity recommandVideosEntity) {
            this.a = context;
            this.b = list;
            this.c = activity;
            this.d = recommandVideosEntity;
        }

        public void a(int i, TextView textView) {
            int i2;
            if (da.e.q()) {
                return;
            }
            if (sj.b.a(this.a)) {
                l.this.w = i;
                if (!((VideoBean) this.b.get(i)).isDownload()) {
                    if (!l0.x() && AppApplication.adInfoEntry.getAd_position_5() != null && AppApplication.adInfoEntry.getAd_position_5().size() > 0) {
                        if (l0.B() <= 0) {
                            List<AdInfoDetailEntry> ad_position_5 = AppApplication.adInfoEntry.getAd_position_5();
                            int num = AdNumShowDao.getInstance().getNum(24);
                            if (num >= ad_position_5.size() - 1) {
                                i2 = 0;
                            } else {
                                i2 = num + 1;
                            }
                            int i3 = i2;
                            if (l0.h() == 1) {
                                l.this.s(ad_position_5, this.a, this.c, this.d, i, textView, i3, false);
                                return;
                            } else {
                                l.this.s(ad_position_5, this.a, this.c, this.d, i, textView, i3, true);
                                return;
                            }
                        }
                        l.this.p(this.d.getId(), ((VideoBean) this.b.get(i)).getCollection(), i, textView, this.d);
                        return;
                    }
                    l.this.p(this.d.getId(), ((VideoBean) this.b.get(i)).getCollection(), i, textView, this.d);
                    return;
                }
                if (l.this.x) {
                    p.b(r.a().getResources().getString(R.string.str_download_success));
                    return;
                }
                l.this.o("http://127.0.0.1:" + AppApplication.port + "/control?msg=download_info", this.a, i);
                return;
            }
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        }
    }

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class b implements View.OnClickListener {
        public final /* synthetic */ VIDEOPLAYDETAILVIEWMODEL a;

        public b(VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel) {
            this.a = videoplaydetailviewmodel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l.this.dismiss();
            this.a.startActivity(DownloadActivity.class);
        }
    }

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l.this.l.dismiss();
        }
    }

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l lVar = l.this;
            lVar.e.g(lVar.c, l.this.w);
            l.this.l.dismiss();
            if (o.b(l.this.r)) {
                return;
            }
            l lVar2 = l.this;
            lVar2.q(lVar2.r);
        }
    }

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class f implements x.b {
        public f() {
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            try {
                l.this.u = response.body().string();
                l lVar = l.this;
                Handler handler = lVar.t;
                if (handler != null) {
                    handler.removeCallbacks(lVar.v);
                    l lVar2 = l.this;
                    lVar2.t.postDelayed(lVar2.v, 500L);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class g implements x.b {
        public final /* synthetic */ String a;

        public g(String str) {
            this.a = str;
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            VideoDownloadDao.getInstance().deleteHistory(this.a);
        }
    }

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class h implements u<BaseResponse<String>> {
        public final /* synthetic */ int a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ RecommandVideosEntity c;

        public void onSubscribe(jg.b bVar) {
        }

        public h(int i, TextView textView, RecommandVideosEntity recommandVideosEntity) {
            this.a = i;
            this.b = textView;
            this.c = recommandVideosEntity;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk()) {
                l.this.n(this.a, this.b, this.c);
            } else {
                p.b(baseResponse.getMessage());
            }
        }

        public void onError(Throwable th) {
            p.b(r.a().getResources().getString(R.string.str_download_fail));
        }
    }

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class i implements da.j.c {
        public final /* synthetic */ int a;
        public final /* synthetic */ RecommandVideosEntity b;

        public i(int i, RecommandVideosEntity recommandVideosEntity) {
            this.a = i;
            this.b = recommandVideosEntity;
        }

        public void a() {
            l.this.b.O(((VideoBean) l.this.c.get(this.a)).is_p2p() == 1 ? ((VideoBean) l.this.c.get(this.a)).getVod_url() : ((VideoBean) l.this.c.get(this.a)).getOrginal_url(), (VideoBean) l.this.c.get(this.a), this.b, this.a);
        }
    }

    /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
    public class j implements Runnable {

        /* JADX INFO: compiled from: VideoDetailVideoDownloadPop.java */
        public class a extends v5.a<List<DownloadInfoEntry>> {
            public a() {
            }
        }

        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (da.k.d(l.this.u, DownloadInfoEntry.class)) {
                l lVar = l.this;
                lVar.p = (List) da.k.c(lVar.u, new a().getType());
                if (l.this.p.size() > 0) {
                    l lVar2 = l.this;
                    lVar2.r(lVar2.a, l.this.p);
                }
            }
        }
    }

    public void o(String str, Context context, int i2) {
        Log.i("wangyi", "下载链接为：" + str);
        x.a(str, new f());
    }

    public void p(int i2, int i3, int i4, TextView textView, RecommandVideosEntity recommandVideosEntity) {
        HashMap map = new HashMap();
        map.put("vod_id", Integer.valueOf(i2));
        map.put("collection_id", Integer.valueOf(i3));
        u8.a.a().P(map).e(new i9.l()).e(new i9.c()).c(new h(i4, textView, recommandVideosEntity));
    }

    public void q(String str) {
        x.a("http://127.0.0.1:" + AppApplication.port + "/download_control?resource=" + str + "&type=5", new g(str));
    }

    public void r(Context context, List<DownloadInfoEntry> list) {
        if (o.b(this.r)) {
            ArrayList arrayListQueryHistory = VideoDownloadDao.getInstance().queryHistory();
            this.k = arrayListQueryHistory;
            if (arrayListQueryHistory.size() > 0) {
                for (int i2 = 0; i2 < this.k.size(); i2++) {
                    if (this.q == this.k.get(i2).getId()) {
                        this.r = this.k.get(i2).getStreamid();
                    }
                }
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (this.r.equals(list.get(i3).getResource())) {
                this.s = list.get(i3).getDownload_percent() + "";
            }
        }
        if (this.l == null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_download_info_movies, (ViewGroup) null);
            this.m = (TextView) viewInflate.findViewById(R.id.tv_message);
            this.n = (TextView) viewInflate.findViewById(R.id.tv_cancel);
            this.o = (TextView) viewInflate.findViewById(R.id.tv_sure);
            Dialog dialogA = sa.h.a(context, viewInflate, true);
            this.l = dialogA;
            dialogA.setCanceledOnTouchOutside(false);
        }
        if (o.b(this.s)) {
            this.m.setText(r.a().getResources().getString(R.string.str_downloading_tip));
        } else {
            this.m.setText(r.a().getResources().getString(R.string.str_downloading_tip));
        }
        this.n.setOnClickListener(new d());
        this.o.setOnClickListener(new e());
        this.l.show();
    }

    public void s(List<AdInfoDetailEntry> list, Context context, Activity activity, RecommandVideosEntity recommandVideosEntity, int i2, TextView textView, int i3, boolean z) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i3);
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() <= 0) {
                t(context, activity, adInfoDetailEntry, i3, recommandVideosEntity, i2, textView, z);
                return;
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(10)) {
                t(context, activity, adInfoDetailEntry, i3, recommandVideosEntity, i2, textView, z);
                return;
            } else {
                int i4 = i3 + 1;
                s(list, context, activity, recommandVideosEntity, i2, textView, i4 == list.size() ? 0 : i4, z);
                return;
            }
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() <= 0) {
                u(context, activity, adInfoDetailEntry, i3, recommandVideosEntity, i2, textView, z);
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(30)) {
                u(context, activity, adInfoDetailEntry, i3, recommandVideosEntity, i2, textView, z);
            } else {
                int i5 = i3 + 1;
                s(list, context, activity, recommandVideosEntity, i2, textView, i5 == list.size() ? 0 : i5, z);
            }
        }
    }

    public void t(Context context, Activity activity, AdInfoDetailEntry adInfoDetailEntry, int i2, RecommandVideosEntity recommandVideosEntity, int i3, TextView textView, boolean z) {
        if (z && adInfoDetailEntry.getNew_user_has_ad() == 0) {
            p(recommandVideosEntity.getId(), this.c.get(i3).getCollection(), i3, textView, recommandVideosEntity);
            return;
        }
        dismiss();
        AdNumShowDao.getInstance().updateDownloadIndex(i2);
        fa.h hVar = new fa.h(activity, adInfoDetailEntry);
        a0.b(hVar, this.f, adInfoDetailEntry, new sa.c(context, hVar, null), context, recommandVideosEntity.getId(), this.c.get(i3).getCollection());
    }

    public void u(Context context, Activity activity, AdInfoDetailEntry adInfoDetailEntry, int i2, RecommandVideosEntity recommandVideosEntity, int i3, TextView textView, boolean z) {
        if (z && adInfoDetailEntry.getNew_user_has_ad() == 0) {
            if (da.e.q()) {
                return;
            }
            p(recommandVideosEntity.getId(), this.c.get(i3).getCollection(), i3, textView, recommandVideosEntity);
        } else {
            dismiss();
            AdNumShowDao.getInstance().updateDownloadIndex(i2);
            ea.c cVar = new ea.c(activity, adInfoDetailEntry.getSdk_ad_id());
            a0.e(cVar, this.f, adInfoDetailEntry, new sa.c(context, null, cVar), activity, recommandVideosEntity.getId(), this.c.get(i3).getCollection());
        }
    }

    public l(Activity activity, Context context, List<VideoBean> list, RecommandVideosEntity recommandVideosEntity, VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel) {
        String orginal_url;
        super(context);
        this.k = new ArrayList();
        this.p = new ArrayList();
        this.r = "";
        this.s = "";
        this.t = new Handler();
        this.x = false;
        this.a = context;
        this.b = videoplaydetailviewmodel;
        this.c = list;
        this.q = recommandVideosEntity.getId();
        this.v = new j();
        ArrayList arrayListQueryHistory = VideoDownloadDao.getInstance().queryHistory();
        this.k = arrayListQueryHistory;
        if (arrayListQueryHistory.size() > 0) {
            for (int i2 = 0; i2 < this.k.size(); i2++) {
                if (this.k.get(i2).getId() == recommandVideosEntity.getId() && this.k.get(i2).getAudio_type() == recommandVideosEntity.getAudio_type()) {
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        if (list.get(i3).is_p2p() == 1) {
                            orginal_url = list.get(i3).getVod_url();
                        } else {
                            orginal_url = list.get(i3).getOrginal_url();
                        }
                        if (orginal_url.equals(this.k.get(i2).getUrl())) {
                            list.get(i3).setDownload(true);
                            if (this.k.get(i2).getComplete() == 1) {
                                this.x = true;
                                list.get(i3).setCompleteDownload(true);
                            }
                        } else {
                            list.get(i3).setDownload(false);
                        }
                    }
                }
            }
        } else {
            for (int i4 = 0; i4 < list.size(); i4++) {
                if (list.get(i4).isDownload()) {
                    list.get(i4).setDownload(false);
                }
            }
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_video_download, (ViewGroup) null);
        this.f = (RelativeLayout) viewInflate.findViewById(R.id.rl_view);
        this.d = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.h = (TextView) viewInflate.findViewById(R.id.tv_already_used);
        this.i = (TextView) viewInflate.findViewById(R.id.tv_available);
        this.j = (TextView) viewInflate.findViewById(R.id.tv_open_download);
        this.g = (RelativeLayout) viewInflate.findViewById(R.id.rl_open_cache);
        this.d.setLayoutManager(new LinearLayoutManager(context));
        this.h.setText(r.a().getResources().getString(R.string.text_use_space) + g0.b(context) + "，");
        this.i.setText(r.a().getResources().getString(R.string.text_unuse_space, g0.c(context)));
        VideoDownloadAdapter videoDownloadAdapter = new VideoDownloadAdapter(context, list, recommandVideosEntity.getVod_name());
        this.e = videoDownloadAdapter;
        this.d.setAdapter(videoDownloadAdapter);
        this.e.f(new a(context, list, activity, recommandVideosEntity));
        this.g.setOnClickListener(new b(videoplaydetailviewmodel));
        viewInflate.findViewById(R.id.rl_top).setOnClickListener(new c());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setAnimationStyle(R.style.pop_shop_anim);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background));
    }

    public void n(int i2, TextView textView, RecommandVideosEntity recommandVideosEntity) {
        if (l0.B() > 0) {
            l0.H0(l0.B() - 1);
        }
        if (!sj.b.b(this.a) && sj.b.a(this.a)) {
            p.b(r.a().getResources().getString(R.string.str_download_with_traffi));
        }
        this.e.h(this.c, i2);
        new da.j(this.a, this.f).f(textView).g(this.j).e(R.drawable.ic_video_download_icon).d(new i(i2, recommandVideosEntity));
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        int iG = da.e.g((Activity) getContentView().getContext());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        setHeight((iG - iArr[1]) - view.getHeight());
        super.showAsDropDown(view);
    }
}
