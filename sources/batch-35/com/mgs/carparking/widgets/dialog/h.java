package com.mgs.carparking.widgets.dialog;

import ak.o;
import ak.p;
import ak.r;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.http.BaseResponse;
import okhttp3.Response;

/* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class h extends PopupWindow {
    public Context a;
    public VIDEOPLAYDETAILVIEWMODEL b;
    public RelativeLayout c;
    public RelativeLayout d;
    public TextView e;
    public RecyclerView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public List<VideoBean> j;
    public TvAndComicDownloadAdapter k;
    public List<VideoDownloadEntity> l;
    public List<DownloadInfoEntry> m;
    public Dialog n;
    public TextView o;
    public TextView p;
    public TextView q;
    public Handler r;
    public String s;
    public k t;
    public int u;
    public String v;
    public String w;
    public List<VideoBean> x;
    public List<VideoBean> y;
    public int z;

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class a implements da.j.c {
        public final /* synthetic */ int a;
        public final /* synthetic */ RecommandVideosEntity b;

        public a(int i, RecommandVideosEntity recommandVideosEntity) {
            this.a = i;
            this.b = recommandVideosEntity;
        }

        public void a() {
            h.this.b.O(((VideoBean) h.this.y.get(this.a)).is_p2p() == 1 ? ((VideoBean) h.this.y.get(this.a)).getVod_url() : ((VideoBean) h.this.y.get(this.a)).getOrginal_url(), (VideoBean) h.this.y.get(this.a), this.b, h.this.z);
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (h.this.e.isEnabled()) {
                h.this.e.setEnabled(false);
                h.this.e.setText(r.a().getResources().getString(R.string.str_order));
            } else {
                h.this.e.setEnabled(true);
                h.this.e.setText(r.a().getResources().getString(R.string.str_reverse_order));
            }
            Collections.reverse(h.this.y);
            h.this.k.notifyDataSetChanged();
            h.this.f.scrollToPosition(0);
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class c implements TvAndComicDownloadAdapter.c {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ RecommandVideosEntity c;

        public c(Context context, Activity activity, RecommandVideosEntity recommandVideosEntity) {
            this.a = context;
            this.b = activity;
            this.c = recommandVideosEntity;
        }

        public void a(int i, TextView textView) {
            String orginal_url;
            int i2;
            if (da.e.q()) {
                return;
            }
            if (sj.b.a(this.a)) {
                h.this.u = i;
                if (!((VideoBean) h.this.y.get(i)).isDownload()) {
                    if (!l0.x() && AppApplication.adInfoEntry.getAd_position_5() != null && AppApplication.adInfoEntry.getAd_position_5().size() > 0) {
                        if (l0.B() <= 0) {
                            List<AdInfoDetailEntry> ad_position_5 = AppApplication.adInfoEntry.getAd_position_5();
                            int num = AdNumShowDao.getInstance().getNum(24);
                            if (num >= ad_position_5.size() - 1) {
                                i2 = 0;
                            } else {
                                i2 = num + 1;
                            }
                            if (l0.h() == 1) {
                                h.this.u(ad_position_5, this.a, this.b, this.c, i, textView, i2, false);
                                return;
                            } else {
                                h.this.u(ad_position_5, this.a, this.b, this.c, i, textView, i2, true);
                                return;
                            }
                        }
                        h.this.r(this.c.getId(), ((VideoBean) h.this.y.get(i)).getCollection(), i, textView, this.c);
                        return;
                    }
                    h.this.r(this.c.getId(), ((VideoBean) h.this.y.get(i)).getCollection(), i, textView, this.c);
                    return;
                }
                if (((VideoBean) h.this.y.get(i)).isCompleteDownload()) {
                    p.b(r.a().getResources().getString(R.string.str_downloaded));
                    return;
                }
                if (((VideoBean) h.this.y.get(i)).is_p2p() == 1) {
                    orginal_url = ((VideoBean) h.this.y.get(i)).getVod_url();
                } else {
                    orginal_url = ((VideoBean) h.this.y.get(i)).getOrginal_url();
                }
                for (int i3 = 0; i3 < h.this.l.size(); i3++) {
                    if (orginal_url.equals(h.this.l.get(i3).getUrl())) {
                        h hVar = h.this;
                        hVar.v = hVar.l.get(i3).getStreamid();
                    }
                }
                h.this.q("http://127.0.0.1:" + AppApplication.port + "/control?msg=download_info", this.a, i);
                return;
            }
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class d implements View.OnClickListener {
        public final /* synthetic */ VIDEOPLAYDETAILVIEWMODEL a;

        public d(VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel) {
            this.a = videoplaydetailviewmodel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.dismiss();
            this.a.startActivity(DownloadActivity.class);
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class f implements x.b {
        public f() {
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            try {
                h.this.s = response.body().string();
                h hVar = h.this;
                Handler handler = hVar.r;
                if (handler != null) {
                    handler.removeCallbacks(hVar.t);
                    h hVar2 = h.this;
                    hVar2.r.postDelayed(hVar2.t, 500L);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.n.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.mgs.carparking.widgets.dialog.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class ViewOnClickListenerC0011h implements View.OnClickListener {
        public ViewOnClickListenerC0011h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h hVar = h.this;
            hVar.k.h(hVar.y, h.this.u);
            h.this.n.dismiss();
            if (o.b(h.this.v)) {
                return;
            }
            h hVar2 = h.this;
            hVar2.s(hVar2.v);
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class i implements x.b {
        public final /* synthetic */ String a;

        public i(String str) {
            this.a = str;
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            Log.i("wangyi", "成功");
            VideoDownloadDao.getInstance().deleteHistory(this.a);
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class j implements u<BaseResponse<String>> {
        public final /* synthetic */ int a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ RecommandVideosEntity c;

        public void onSubscribe(jg.b bVar) {
        }

        public j(int i, TextView textView, RecommandVideosEntity recommandVideosEntity) {
            this.a = i;
            this.b = textView;
            this.c = recommandVideosEntity;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk()) {
                h.this.p(this.a, this.b, this.c);
            } else {
                p.b(baseResponse.getMessage());
            }
        }

        public void onError(Throwable th) {
            p.b(r.a().getResources().getString(R.string.str_download_fail));
        }
    }

    /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
    public class k implements Runnable {

        /* JADX INFO: compiled from: VideoDetailTvAndComicDownloadPop.java */
        public class a extends v5.a<List<DownloadInfoEntry>> {
            public a() {
            }
        }

        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (da.k.d(h.this.s, DownloadInfoEntry.class)) {
                h hVar = h.this;
                hVar.m = (List) da.k.c(hVar.s, new a().getType());
                if (h.this.m.size() > 0) {
                    h hVar2 = h.this;
                    hVar2.t(hVar2.a, h.this.m);
                }
            }
        }
    }

    public void t(Context context, List<DownloadInfoEntry> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!o.b(list.get(i2).getResource()) && this.v.equals(list.get(i2).getResource())) {
                this.w = list.get(i2).getDownload_percent() + "";
            }
        }
        if (this.n == null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_download_info_movies, (ViewGroup) null);
            this.o = (TextView) viewInflate.findViewById(R.id.tv_message);
            this.p = (TextView) viewInflate.findViewById(R.id.tv_cancel);
            this.q = (TextView) viewInflate.findViewById(R.id.tv_sure);
            Dialog dialogA = sa.h.a(context, viewInflate, true);
            this.n = dialogA;
            dialogA.setCanceledOnTouchOutside(false);
        }
        if (o.b(this.w)) {
            this.o.setText(r.a().getResources().getString(R.string.str_downloading_tip));
        } else {
            this.o.setText(r.a().getResources().getString(R.string.str_downloading_tip));
        }
        this.p.setOnClickListener(new g());
        this.q.setOnClickListener(new ViewOnClickListenerC0011h());
        this.n.show();
    }

    public void q(String str, Context context, int i2) {
        Log.i("wangyi", "下载链接为：" + str);
        x.a(str, new f());
    }

    public void r(int i2, int i3, int i4, TextView textView, RecommandVideosEntity recommandVideosEntity) {
        HashMap map = new HashMap();
        map.put("vod_id", Integer.valueOf(i2));
        map.put("collection_id", Integer.valueOf(i3));
        u8.a.a().P(map).e(new i9.l()).e(new i9.c()).c(new j(i4, textView, recommandVideosEntity));
    }

    public void s(String str) {
        String str2 = "http://127.0.0.1:" + AppApplication.port + "/download_control?resource=" + str + "&type=5";
        Log.i("wangyi", "删除链接为：" + str2);
        x.a(str2, new i(str));
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        setHeight((view.getResources().getDisplayMetrics().heightPixels - rect.bottom) + da.e.n(this.a));
        super.showAsDropDown(view);
    }

    public void u(List<AdInfoDetailEntry> list, Context context, Activity activity, RecommandVideosEntity recommandVideosEntity, int i2, TextView textView, int i3, boolean z) {
        AdInfoDetailEntry adInfoDetailEntry = list.get(i3);
        if (adInfoDetailEntry.getAd_source_id() == 2) {
            if (adInfoDetailEntry.getNum() <= 0) {
                v(context, activity, adInfoDetailEntry, i3, recommandVideosEntity, i2, textView, z);
                return;
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(10)) {
                v(context, activity, adInfoDetailEntry, i3, recommandVideosEntity, i2, textView, z);
                return;
            } else {
                int i4 = i3 + 1;
                u(list, context, activity, recommandVideosEntity, i2, textView, i4 == list.size() ? 0 : i4, z);
                return;
            }
        }
        if (adInfoDetailEntry.getAd_source_id() == 4) {
            if (adInfoDetailEntry.getNum() <= 0) {
                w(context, activity, adInfoDetailEntry, i3, recommandVideosEntity, i2, textView, z);
            } else if (adInfoDetailEntry.getNum() > AdNumShowDao.getInstance().getNum(30)) {
                w(context, activity, adInfoDetailEntry, i3, recommandVideosEntity, i2, textView, z);
            } else {
                int i5 = i3 + 1;
                u(list, context, activity, recommandVideosEntity, i2, textView, i5 == list.size() ? 0 : i5, z);
            }
        }
    }

    public void v(Context context, Activity activity, AdInfoDetailEntry adInfoDetailEntry, int i2, RecommandVideosEntity recommandVideosEntity, int i3, TextView textView, boolean z) {
        if (z && adInfoDetailEntry.getNew_user_has_ad() == 0) {
            r(recommandVideosEntity.getId(), this.y.get(i3).getCollection(), i3, textView, recommandVideosEntity);
            return;
        }
        dismiss();
        AdNumShowDao.getInstance().updateDownloadIndex(i2);
        fa.h hVar = new fa.h(activity, adInfoDetailEntry);
        a0.b(hVar, this.c, adInfoDetailEntry, new sa.c(context, hVar, null), context, recommandVideosEntity.getId(), this.y.get(i3).getCollection());
    }

    public void w(Context context, Activity activity, AdInfoDetailEntry adInfoDetailEntry, int i2, RecommandVideosEntity recommandVideosEntity, int i3, TextView textView, boolean z) {
        if (z && adInfoDetailEntry.getNew_user_has_ad() == 0) {
            if (da.e.q()) {
                return;
            }
            r(recommandVideosEntity.getId(), this.y.get(i3).getCollection(), i3, textView, recommandVideosEntity);
        } else {
            dismiss();
            AdNumShowDao.getInstance().updateDownloadIndex(i2);
            ea.c cVar = new ea.c(activity, adInfoDetailEntry.getSdk_ad_id());
            a0.e(cVar, this.c, adInfoDetailEntry, new sa.c(context, null, cVar), activity, recommandVideosEntity.getId(), this.y.get(i3).getCollection());
        }
    }

    public h(Activity activity, Context context, List<VideoBean> list, int i2, RecommandVideosEntity recommandVideosEntity, VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel) {
        String orginal_url;
        super(context);
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.r = new Handler();
        this.v = "";
        this.w = "";
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = 0;
        this.a = context;
        this.b = videoplaydetailviewmodel;
        this.t = new k();
        this.j = list;
        ArrayList arrayListQueryHistory = VideoDownloadDao.getInstance().queryHistory();
        this.l = arrayListQueryHistory;
        if (arrayListQueryHistory.size() > 0) {
            for (int i3 = 0; i3 < this.l.size(); i3++) {
                if (this.l.get(i3).getId() == recommandVideosEntity.getId() && this.l.get(i3).getAudio_type() == recommandVideosEntity.getAudio_type()) {
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        if (list.get(i4).is_p2p() == 1) {
                            orginal_url = list.get(i4).getVod_url();
                        } else {
                            orginal_url = list.get(i4).getOrginal_url();
                        }
                        if (orginal_url.equals(this.l.get(i3).getUrl())) {
                            list.get(i4).setDownload(true);
                            if (this.l.get(i3).getComplete() == 1) {
                                list.get(i4).setCompleteDownload(true);
                            }
                        }
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < list.size(); i5++) {
                if (list.get(i5).isDownload()) {
                    list.get(i5).setDownload(false);
                }
            }
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_tv_download, (ViewGroup) null);
        this.c = (RelativeLayout) viewInflate.findViewById(R.id.rl_view);
        this.f = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.e = (TextView) viewInflate.findViewById(R.id.tv_sort);
        this.g = (TextView) viewInflate.findViewById(R.id.tv_already_used);
        this.h = (TextView) viewInflate.findViewById(R.id.tv_available);
        this.i = (TextView) viewInflate.findViewById(R.id.tv_open_download);
        this.d = (RelativeLayout) viewInflate.findViewById(R.id.rl_open_cache);
        this.f.setLayoutManager(new GridLayoutManager(context, 6));
        this.g.setText(r.a().getResources().getString(R.string.text_use_space) + g0.b(context) + "，");
        this.h.setText(r.a().getResources().getString(R.string.text_unuse_space, g0.c(context)));
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (i2 == i6) {
                list.get(i6).setCheck(true);
            } else {
                list.get(i6).setCheck(false);
            }
        }
        this.y.addAll(list);
        TvAndComicDownloadAdapter tvAndComicDownloadAdapter = new TvAndComicDownloadAdapter(context, this.x);
        this.k = tvAndComicDownloadAdapter;
        this.f.setAdapter(tvAndComicDownloadAdapter);
        viewInflate.findViewById(R.id.ll_sort).setOnClickListener(new b());
        this.k.f(new c(context, activity, recommandVideosEntity));
        this.d.setOnClickListener(new d(videoplaydetailviewmodel));
        viewInflate.findViewById(R.id.rl_top).setOnClickListener(new e());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setAnimationStyle(R.style.pop_shop_anim);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background));
        this.k.g(this.y, i2);
        this.f.scrollToPosition(i2);
    }

    public void p(int i2, TextView textView, RecommandVideosEntity recommandVideosEntity) {
        if (l0.B() > 0) {
            l0.H0(l0.B() - 1);
        }
        this.k.i(this.y, i2);
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            if (this.y.get(i2).getCollection() == this.j.get(i3).getCollection()) {
                this.z = i3;
            }
        }
        new da.j(this.a, this.c).f(textView).g(this.i).e(R.drawable.ic_video_download_icon).d(new a(i2, recommandVideosEntity));
    }
}
