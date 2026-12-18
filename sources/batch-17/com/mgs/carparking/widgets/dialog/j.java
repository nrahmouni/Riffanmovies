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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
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

/* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class j extends PopupWindow {
    public Context a;
    public VIDEOPLAYDETAILVIEWMODEL b;
    public RecyclerView c;
    public TextView d;
    public VarietyDownnloadAdapter e;
    public RelativeLayout f;
    public RelativeLayout g;
    public TextView h;
    public TextView i;
    public TextView j;
    public List<VideoDownloadEntity> k;
    public List<DownloadInfoEntry> l;
    public List<VideoBean> m;
    public Dialog n;
    public TextView o;
    public TextView p;
    public TextView q;
    public Handler r;
    public String s;
    public k t;
    public int u;
    public int v;
    public String w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f458x;
    public List<VideoBean> y;
    public int z;

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class a implements da.j.c {
        public final /* synthetic */ int a;
        public final /* synthetic */ RecommandVideosEntity b;

        public a(int i, RecommandVideosEntity recommandVideosEntity) {
            this.a = i;
            this.b = recommandVideosEntity;
        }

        public void a() {
            j.this.b.O(((VideoBean) j.this.y.get(this.a)).is_p2p() == 1 ? ((VideoBean) j.this.y.get(this.a)).getVod_url() : ((VideoBean) j.this.y.get(this.a)).getOrginal_url(), (VideoBean) j.this.y.get(this.a), this.b, j.this.z);
        }
    }

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (j.this.d.isEnabled()) {
                j.this.d.setEnabled(false);
                j.this.d.setText(r.a().getResources().getString(R.string.str_order));
            } else {
                j.this.d.setEnabled(true);
                j.this.d.setText(r.a().getResources().getString(R.string.str_reverse_order));
            }
            Collections.reverse(j.this.y);
            j.this.e.notifyDataSetChanged();
            j.this.c.scrollToPosition(0);
        }
    }

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class c implements VarietyDownnloadAdapter.c {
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
                j.this.u = i;
                if (!((VideoBean) j.this.y.get(i)).isDownload()) {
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
                                j.this.u(ad_position_5, this.a, this.b, this.c, i, textView, i2, false);
                                return;
                            } else {
                                j.this.u(ad_position_5, this.a, this.b, this.c, i, textView, i2, true);
                                return;
                            }
                        }
                        j.this.r(this.c.getId(), ((VideoBean) j.this.y.get(i)).getCollection(), i, textView, this.c);
                        return;
                    }
                    j.this.r(this.c.getId(), ((VideoBean) j.this.y.get(i)).getCollection(), i, textView, this.c);
                    return;
                }
                if (((VideoBean) j.this.y.get(i)).isCompleteDownload()) {
                    p.b(r.a().getResources().getString(R.string.str_downloaded));
                    return;
                }
                if (((VideoBean) j.this.y.get(i)).is_p2p() == 1) {
                    orginal_url = ((VideoBean) j.this.y.get(i)).getVod_url();
                } else {
                    orginal_url = ((VideoBean) j.this.y.get(i)).getOrginal_url();
                }
                for (int i3 = 0; i3 < j.this.k.size(); i3++) {
                    if (orginal_url.equals(j.this.k.get(i3).getUrl())) {
                        j jVar = j.this;
                        jVar.w = jVar.k.get(i3).getStreamid();
                    }
                }
                j.this.q("http://127.0.0.1:" + AppApplication.port + "/control?msg=download_info", this.a, i);
                return;
            }
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        }
    }

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class d implements View.OnClickListener {
        public final /* synthetic */ VIDEOPLAYDETAILVIEWMODEL a;

        public d(VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel) {
            this.a = videoplaydetailviewmodel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j.this.dismiss();
            this.a.startActivity(DownloadActivity.class);
        }
    }

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class f implements x.b {
        public f() {
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            try {
                j.this.s = response.body().string();
                j jVar = j.this;
                Handler handler = jVar.r;
                if (handler != null) {
                    handler.removeCallbacks(jVar.t);
                    j jVar2 = j.this;
                    jVar2.r.postDelayed(jVar2.t, 500L);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j.this.n.dismiss();
        }
    }

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j jVar = j.this;
            jVar.e.g(jVar.y, j.this.u);
            j.this.n.dismiss();
            if (o.b(j.this.w)) {
                return;
            }
            j jVar2 = j.this;
            jVar2.s(jVar2.w);
        }
    }

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class i implements x.b {
        public final /* synthetic */ String a;

        public i(String str) {
            this.a = str;
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        public void b(Response response) {
            Log.i("wangyi", "Success");
            VideoDownloadDao.getInstance().deleteHistory(this.a);
        }
    }

    /* JADX INFO: renamed from: com.mgs.carparking.widgets.dialog.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class C0033j implements u<BaseResponse<String>> {
        public final /* synthetic */ int a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ RecommandVideosEntity c;

        public void onSubscribe(jg.b bVar) {
        }

        public C0033j(int i, TextView textView, RecommandVideosEntity recommandVideosEntity) {
            this.a = i;
            this.b = textView;
            this.c = recommandVideosEntity;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk()) {
                j.this.p(this.a, this.b, this.c);
            } else {
                p.b(baseResponse.getMessage());
            }
        }

        public void onError(Throwable th) {
            p.b(r.a().getResources().getString(R.string.str_download_fail));
        }
    }

    /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
    public class k implements Runnable {

        /* JADX INFO: compiled from: VideoDetailVarietyDownloadPop.java */
        public class a extends v5.a<List<DownloadInfoEntry>> {
            public a() {
            }
        }

        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (da.k.d(j.this.s, DownloadInfoEntry.class)) {
                j jVar = j.this;
                jVar.l = (List) da.k.c(jVar.s, new a().getType());
                if (j.this.l.size() > 0) {
                    j jVar2 = j.this;
                    jVar2.t(jVar2.a, j.this.l);
                }
            }
        }
    }

    public void t(Context context, List<DownloadInfoEntry> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (this.w.equals(list.get(i2).getResource())) {
                this.f458x = list.get(i2).getDownload_percent() + "";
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
        if (o.b(this.f458x)) {
            this.o.setText(r.a().getResources().getString(R.string.str_downloading_tip));
        } else {
            this.o.setText(r.a().getResources().getString(R.string.str_downloading_tip));
        }
        this.p.setOnClickListener(new g());
        this.q.setOnClickListener(new h());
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
        u8.a.a().P(map).e(new i9.l()).e(new i9.c()).c(new C0033j(i4, textView, recommandVideosEntity));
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
        a0.b(hVar, this.f, adInfoDetailEntry, new sa.c(context, hVar, null), context, recommandVideosEntity.getId(), this.y.get(i3).getCollection());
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
            a0.e(cVar, this.f, adInfoDetailEntry, new sa.c(context, null, cVar), activity, recommandVideosEntity.getId(), this.y.get(i3).getCollection());
        }
    }

    public j(Activity activity, Context context, List<VideoBean> list, String str, int i2, RecommandVideosEntity recommandVideosEntity, VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel) {
        String orginal_url;
        super(context);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.r = new Handler();
        this.w = "";
        this.f458x = "";
        this.y = new ArrayList();
        this.z = 0;
        this.a = context;
        this.b = videoplaydetailviewmodel;
        this.v = recommandVideosEntity.getId();
        this.t = new k();
        this.m = list;
        ArrayList arrayListQueryHistory = VideoDownloadDao.getInstance().queryHistory();
        this.k = arrayListQueryHistory;
        if (arrayListQueryHistory.size() > 0) {
            for (int i3 = 0; i3 < this.k.size(); i3++) {
                if (this.k.get(i3).getId() == recommandVideosEntity.getId() && this.k.get(i3).getAudio_type() == recommandVideosEntity.getAudio_type()) {
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        if (list.get(i4).is_p2p() == 1) {
                            orginal_url = list.get(i4).getVod_url();
                        } else {
                            orginal_url = list.get(i4).getOrginal_url();
                        }
                        if (orginal_url.equals(this.k.get(i3).getUrl())) {
                            list.get(i4).setDownload(true);
                            if (this.k.get(i3).getComplete() == 1) {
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
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_layout_video_detail_variety_download, (ViewGroup) null);
        this.f = (RelativeLayout) viewInflate.findViewById(R.id.rl_view);
        this.c = (RecyclerView) viewInflate.findViewById(R.id.rv_list);
        this.d = (TextView) viewInflate.findViewById(R.id.tv_sort);
        this.h = (TextView) viewInflate.findViewById(R.id.tv_already_used);
        this.i = (TextView) viewInflate.findViewById(R.id.tv_available);
        this.j = (TextView) viewInflate.findViewById(R.id.tv_open_download);
        this.g = (RelativeLayout) viewInflate.findViewById(R.id.rl_open_cache);
        this.c.setLayoutManager(new LinearLayoutManager(context));
        this.h.setText(r.a().getResources().getString(R.string.text_use_space) + g0.b(context) + "，");
        this.i.setText(r.a().getResources().getString(R.string.text_unuse_space, g0.c(context)));
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (i2 == i6) {
                list.get(i6).setCheck(true);
            } else {
                list.get(i6).setCheck(false);
            }
        }
        this.y.addAll(list);
        VarietyDownnloadAdapter varietyDownnloadAdapter = new VarietyDownnloadAdapter(context, this.y, str);
        this.e = varietyDownnloadAdapter;
        this.c.setAdapter(varietyDownnloadAdapter);
        this.c.scrollToPosition(i2);
        viewInflate.findViewById(R.id.ll_sort).setOnClickListener(new b());
        this.e.f(new c(context, activity, recommandVideosEntity));
        this.g.setOnClickListener(new d(videoplaydetailviewmodel));
        viewInflate.findViewById(R.id.rl_top).setOnClickListener(new e());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setTouchable(true);
        setOutsideTouchable(true);
        setFocusable(true);
        setAnimationStyle(R.style.pop_shop_anim);
        setBackgroundDrawable(context.getResources().getDrawable(R.color.popupwindow_background));
    }

    public void p(int i2, TextView textView, RecommandVideosEntity recommandVideosEntity) {
        if (l0.B() > 0) {
            l0.H0(l0.B() - 1);
        }
        this.e.h(this.y, i2);
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            if (this.y.get(i2).getCollection() == this.m.get(i3).getCollection()) {
                this.z = i3;
            }
        }
        new da.j(this.a, this.f).f(textView).g(this.j).e(R.drawable.ic_video_download_icon).d(new a(i2, recommandVideosEntity));
    }
}
