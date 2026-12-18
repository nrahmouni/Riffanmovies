package com.mgs.carparking.model;

import ak.p;
import ak.r;
import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.db.VideoCollectionDao;
import com.mgs.carparking.db.VideoDownloadDao;
import com.mgs.carparking.dbtable.VideoCollectionEntry;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.netbean.AudioTypeEntry;
import com.mgs.carparking.netbean.BarrageListEntry;
import com.mgs.carparking.netbean.CollectionVideoEntry;
import com.mgs.carparking.netbean.CommentListVideoEntry;
import com.mgs.carparking.netbean.DownloadAddSuccessEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.SeriesInfoEntry;
import com.mgs.carparking.netbean.VideoBean;
import com.mgs.carparking.netbean.VideoComment1Entry;
import com.mgs.carparking.netbean.VideoShareDataEntry;
import com.opensource.svgaplayer.proto.ShapeEntity;
import da.c0;
import da.l0;
import da.x;
import fg.u;
import i9.a3;
import i9.a6;
import i9.b6;
import i9.c3;
import i9.c6;
import i9.d6;
import i9.e3;
import i9.e6;
import i9.f6;
import i9.g6;
import i9.h6;
import i9.i6;
import i9.j6;
import i9.k6;
import i9.l6;
import i9.m6;
import i9.n5;
import i9.n6;
import i9.o5;
import i9.o6;
import i9.p5;
import i9.p6;
import i9.q5;
import i9.r5;
import i9.s1;
import i9.s5;
import i9.t5;
import i9.u0;
import i9.u5;
import i9.v5;
import i9.w5;
import i9.x5;
import i9.y0;
import i9.y5;
import i9.z5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import okhttp3.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class VIDEOPLAYDETAILVIEWMODEL extends BaseViewModel<z8.a> {
    public ObservableField<Drawable> A;
    public ObservableField<Boolean> A0;
    public ObservableField<Boolean> B;
    public ObservableField<Boolean> B0;
    public ObservableField<Boolean> C;
    public SingleLiveEvent<Integer> C0;
    public SingleLiveEvent<Void> D;
    public oj.b D0;
    public SingleLiveEvent<Integer> E;
    public oj.b E0;
    public SingleLiveEvent<Void> F;
    public oj.b F0;
    public SingleLiveEvent<Boolean> G;
    public oj.b G0;
    public SingleLiveEvent<Boolean> H;
    public oj.b H0;
    public SingleLiveEvent<Boolean> I;
    public oj.b I0;
    public ObservableField<Boolean> J;
    public oj.b J0;
    public ObservableField<Boolean> K;
    public oj.b K0;
    public SingleLiveEvent<Void> L;
    public oj.b L0;
    public SingleLiveEvent<Void> M;
    public oj.b M0;
    public SingleLiveEvent<Void> N;
    public oj.b N0;
    public SingleLiveEvent<Void> O;
    public oj.b O0;
    public SingleLiveEvent<Void> P;
    public oj.b P0;
    public SingleLiveEvent<View> Q;
    public oj.b Q0;
    public ObservableField<u0> R;
    public oj.b R0;
    public SingleLiveEvent<Void> S;
    public oj.b S0;
    public SingleLiveEvent<Void> T;
    public oj.b T0;
    public SingleLiveEvent<Void> U;
    public SingleLiveEvent<Boolean> U0;
    public SingleLiveEvent<Void> V;
    public oj.b V0;
    public SingleLiveEvent<Void> W;
    public oj.b W0;
    public SingleLiveEvent<Void> X;
    public SingleLiveEvent<Boolean> X0;
    public SingleLiveEvent<Void> Y;
    public SingleLiveEvent<Void> Y0;
    public SingleLiveEvent<RecommandVideosEntity> Z;
    public oj.b Z0;
    public SingleLiveEvent<Integer> a0;
    public oj.b a1;
    public SingleLiveEvent<VideoShareDataEntry> b0;
    public oj.b b1;
    public SingleLiveEvent<List<BarrageListEntry>> c0;
    public jg.b c1;
    public SingleLiveEvent<String> d0;
    public int e;
    public SingleLiveEvent<Integer> e0;
    public int f;
    public SingleLiveEvent<Integer> f0;
    public int g;
    public SingleLiveEvent<Void> g0;
    public int h;
    public SingleLiveEvent<Void> h0;
    public Handler i;
    public ObservableList<s1> i0;
    public SingleLiveEvent<String> j;
    public bk.c<s1> j0;
    public ObservableField<Boolean> k;
    public ObservableList<y0> k0;
    public ObservableField<Boolean> l;
    public bk.c<y0> l0;
    public SingleLiveEvent<Integer> m;
    public ObservableList<c3> m0;
    public ObservableField<String> n;
    public bk.c<c3> n0;
    public ObservableField<String> o;
    public ObservableList<e3> o0;
    public ObservableField<String> p;
    public bk.c<e3> p0;
    public ObservableField<String> q;
    public bk.c<a3> q0;
    public ObservableField<String> r;
    public ObservableList<a3> r0;
    public ObservableField<String> s;
    public ObservableField<String> s0;
    public ObservableField<String> t;
    public ObservableField<Boolean> t0;
    public ObservableField<Boolean> u;
    public ObservableField<Boolean> u0;
    public ObservableField<Boolean> v;
    public SingleLiveEvent<Integer> v0;
    public ObservableField w;
    public ObservableField<Boolean> w0;
    public ObservableField<Boolean> x;
    public ObservableField<Boolean> x0;
    public ObservableField<Boolean> y;
    public ObservableField<String> y0;
    public ObservableField<Integer> z;
    public ObservableField<String> z0;

    public class a implements u<BaseResponse<String>> {
        public final /* synthetic */ String a;

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public a(String str) {
            this.a = str;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk()) {
                VIDEOPLAYDETAILVIEWMODEL.this.d0.setValue(this.a);
            }
        }
    }

    public class b implements u<BaseResponse<String>> {
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
        }

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public b() {
        }
    }

    public class c implements u<BaseResponse<CollectionVideoEntry>> {
        public final /* synthetic */ VideoCollectionEntry a;

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public c(VideoCollectionEntry videoCollectionEntry) {
            this.a = videoCollectionEntry;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<CollectionVideoEntry> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                VideoCollectionDao.getInstance().insert(this.a);
            }
        }
    }

    public class d implements u<BaseResponse<String>> {
        public final /* synthetic */ VideoCollectionEntry a;

        public void onError(Throwable th) {
        }

        public void onSubscribe(jg.b bVar) {
        }

        public d(VideoCollectionEntry videoCollectionEntry) {
            this.a = videoCollectionEntry;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                VideoCollectionDao.getInstance().delete(this.a.getId());
            }
        }
    }

    public class e implements u<BaseResponse<String>> {
        public final /* synthetic */ int a;

        public void onSubscribe(jg.b bVar) {
        }

        public e(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (this.a == 1) {
                p.b(r.a().getResources().getString(R.string.str_success));
            }
        }

        public void onError(Throwable th) {
            if (this.a == 1) {
                p.b(r.a().getResources().getString(R.string.str_fail));
            }
        }
    }

    public class f implements u<BaseResponse<String>> {
        public f() {
        }

        public void onError(Throwable th) {
            VIDEOPLAYDETAILVIEWMODEL.this.C.set(Boolean.FALSE);
            VIDEOPLAYDETAILVIEWMODEL.this.w.set(Boolean.TRUE);
        }

        public void onSubscribe(jg.b bVar) {
            VIDEOPLAYDETAILVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                l0.M0((String) baseResponse.getResult());
                VIDEOPLAYDETAILVIEWMODEL.this.h0.call();
            } else {
                VIDEOPLAYDETAILVIEWMODEL.this.C.set(Boolean.FALSE);
                VIDEOPLAYDETAILVIEWMODEL.this.w.set(Boolean.TRUE);
            }
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ VideoBean b;
        public final /* synthetic */ RecommandVideosEntity c;
        public final /* synthetic */ int d;

        public g(String str, VideoBean videoBean, RecommandVideosEntity recommandVideosEntity, int i) {
            this.a = str;
            this.b = videoBean;
            this.c = recommandVideosEntity;
            this.d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            VIDEOPLAYDETAILVIEWMODEL.this.U0(this.a, this.b, this.c, this.d);
        }
    }

    public class h implements x.b {
        public final /* synthetic */ VideoBean a;
        public final /* synthetic */ RecommandVideosEntity b;
        public final /* synthetic */ int c;

        public class a extends v5.a<DownloadAddSuccessEntry> {
            public a() {
            }
        }

        public h(VideoBean videoBean, RecommandVideosEntity recommandVideosEntity, int i) {
            this.a = videoBean;
            this.b = recommandVideosEntity;
            this.c = i;
        }

        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
            l0.H0(l0.B() + 1);
        }

        public void b(Response response) {
            try {
                String strString = response.body().string();
                Log.i("wangyi", "get成功：" + strString + "--");
                VIDEOPLAYDETAILVIEWMODEL.this.g0(this.a, this.b, (DownloadAddSuccessEntry) da.k.c(strString, new a().getType()), this.c);
                if (l0.h() == 1 && l0.B() > 0 && l0.f() == 0) {
                    l0.f0(1);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public class i implements u<BaseResponse<RecommandVideosEntity>> {
        public final /* synthetic */ int a;

        public i(int i) {
            this.a = i;
        }

        public void onError(Throwable th) {
            VIDEOPLAYDETAILVIEWMODEL.this.C.set(Boolean.FALSE);
            VIDEOPLAYDETAILVIEWMODEL.this.w.set(Boolean.TRUE);
        }

        public void onSubscribe(jg.b bVar) {
            VIDEOPLAYDETAILVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<RecommandVideosEntity> baseResponse) {
            if (baseResponse.getResult() != null) {
                ObservableField<Boolean> observableField = VIDEOPLAYDETAILVIEWMODEL.this.C;
                Boolean bool = Boolean.FALSE;
                observableField.set(bool);
                VIDEOPLAYDETAILVIEWMODEL.this.w.set(bool);
                VIDEOPLAYDETAILVIEWMODEL.this.Z.setValue((RecommandVideosEntity) baseResponse.getResult());
                VIDEOPLAYDETAILVIEWMODEL.this.c1(this.a, ((RecommandVideosEntity) baseResponse.getResult()).getVod_from_id());
                VIDEOPLAYDETAILVIEWMODEL.this.p.set(((RecommandVideosEntity) baseResponse.getResult()).getVod_name());
                VIDEOPLAYDETAILVIEWMODEL.this.r.set(((RecommandVideosEntity) baseResponse.getResult()).getVod_year());
                if (!ak.o.b(((RecommandVideosEntity) baseResponse.getResult()).getUpload_user_name())) {
                    VIDEOPLAYDETAILVIEWMODEL.this.n.set(((RecommandVideosEntity) baseResponse.getResult()).getUpload_user_name());
                }
                if (!ak.o.b(((RecommandVideosEntity) baseResponse.getResult()).getUpload_user_head_img())) {
                    VIDEOPLAYDETAILVIEWMODEL.this.o.set(((RecommandVideosEntity) baseResponse.getResult()).getUpload_user_head_img());
                }
                VIDEOPLAYDETAILVIEWMODEL.this.h = ((RecommandVideosEntity) baseResponse.getResult()).getUpload_user_id();
                if (!VideoCollectionDao.getInstance().isExist(((RecommandVideosEntity) baseResponse.getResult()).getId())) {
                    VIDEOPLAYDETAILVIEWMODEL.this.B.set(bool);
                    VIDEOPLAYDETAILVIEWMODEL.this.A.set(ContextCompat.getDrawable(BaseApplication.getInstance(), R.drawable.ic_video_land_collection));
                } else {
                    VIDEOPLAYDETAILVIEWMODEL.this.B.set(Boolean.TRUE);
                    VIDEOPLAYDETAILVIEWMODEL.this.A.set(ContextCompat.getDrawable(BaseApplication.getInstance(), R.drawable.ic_video_land_collection_select));
                }
                if (((RecommandVideosEntity) baseResponse.getResult()).getAudio_type() == 1) {
                    VIDEOPLAYDETAILVIEWMODEL.this.A0.set(Boolean.TRUE);
                    VIDEOPLAYDETAILVIEWMODEL.this.B0.set(bool);
                } else {
                    VIDEOPLAYDETAILVIEWMODEL.this.A0.set(bool);
                    VIDEOPLAYDETAILVIEWMODEL.this.B0.set(Boolean.TRUE);
                }
                if (((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option() != null && ((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option().size() > 1) {
                    ObservableField<Boolean> observableField2 = VIDEOPLAYDETAILVIEWMODEL.this.w0;
                    Boolean bool2 = Boolean.TRUE;
                    observableField2.set(bool2);
                    VIDEOPLAYDETAILVIEWMODEL.this.x0.set(bool2);
                    VIDEOPLAYDETAILVIEWMODEL.this.y0.set(((AudioTypeEntry) ((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option().get(0)).getType_name());
                    VIDEOPLAYDETAILVIEWMODEL.this.z0.set(((AudioTypeEntry) ((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option().get(1)).getType_name());
                } else if (((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option() != null && ((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option().size() == 1) {
                    if (((AudioTypeEntry) ((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option().get(0)).getType() == 1) {
                        VIDEOPLAYDETAILVIEWMODEL.this.y0.set(((AudioTypeEntry) ((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option().get(0)).getType_name());
                        VIDEOPLAYDETAILVIEWMODEL.this.w0.set(Boolean.TRUE);
                        VIDEOPLAYDETAILVIEWMODEL.this.x0.set(bool);
                    } else if (((AudioTypeEntry) ((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option().get(0)).getType() == 2) {
                        VIDEOPLAYDETAILVIEWMODEL.this.z0.set(((AudioTypeEntry) ((RecommandVideosEntity) baseResponse.getResult()).getAudio_type_option().get(0)).getType_name());
                        VIDEOPLAYDETAILVIEWMODEL.this.w0.set(bool);
                        VIDEOPLAYDETAILVIEWMODEL.this.x0.set(Boolean.TRUE);
                    }
                }
                if (!ak.o.b(((RecommandVideosEntity) baseResponse.getResult()).getVod_douban_score())) {
                    VIDEOPLAYDETAILVIEWMODEL.this.s.set(r.a().getResources().getString(R.string.str_score) + ((RecommandVideosEntity) baseResponse.getResult()).getVod_douban_score());
                }
                String vod_area = ((RecommandVideosEntity) baseResponse.getResult()).getVod_area();
                if (!ak.o.b(((RecommandVideosEntity) baseResponse.getResult()).getVod_area())) {
                    vod_area = vod_area + "  " + ((RecommandVideosEntity) baseResponse.getResult()).getVod_year();
                }
                if (!ak.o.b(((RecommandVideosEntity) baseResponse.getResult()).getVod_tag())) {
                    vod_area = vod_area + "  " + ((RecommandVideosEntity) baseResponse.getResult()).getVod_tag();
                }
                VIDEOPLAYDETAILVIEWMODEL.this.q.set(vod_area);
                if (((RecommandVideosEntity) baseResponse.getResult()).getType_pid() != 2 && ((RecommandVideosEntity) baseResponse.getResult()).getType_pid() != 4) {
                    VIDEOPLAYDETAILVIEWMODEL.this.u0.set(bool);
                    return;
                }
                if (((RecommandVideosEntity) baseResponse.getResult()).getSeries_info() != null && ((RecommandVideosEntity) baseResponse.getResult()).getSeries_info().size() > 0) {
                    VIDEOPLAYDETAILVIEWMODEL.this.t0.set(Boolean.TRUE);
                    VIDEOPLAYDETAILVIEWMODEL.this.r0.clear();
                    for (int i = 0; i < ((RecommandVideosEntity) baseResponse.getResult()).getSeries_info().size(); i++) {
                        if (((SeriesInfoEntry) ((RecommandVideosEntity) baseResponse.getResult()).getSeries_info().get(i)).getDefault().booleanValue()) {
                            VIDEOPLAYDETAILVIEWMODEL.this.s0.set(((SeriesInfoEntry) ((RecommandVideosEntity) baseResponse.getResult()).getSeries_info().get(i)).getSeries());
                        }
                        VIDEOPLAYDETAILVIEWMODEL.this.r0.add(new a3(VIDEOPLAYDETAILVIEWMODEL.this, (SeriesInfoEntry) ((RecommandVideosEntity) baseResponse.getResult()).getSeries_info().get(i)));
                    }
                } else {
                    VIDEOPLAYDETAILVIEWMODEL.this.u0.set(bool);
                    VIDEOPLAYDETAILVIEWMODEL.this.r0.clear();
                }
                if (((RecommandVideosEntity) baseResponse.getResult()).getVod_isend() == 1) {
                    VIDEOPLAYDETAILVIEWMODEL.this.t.set(((RecommandVideosEntity) baseResponse.getResult()).getVod_total() + r.a().getResources().getString(R.string.text_colections));
                } else {
                    VIDEOPLAYDETAILVIEWMODEL.this.t.set(r.a().getResources().getString(R.string.text_up_colections, ((RecommandVideosEntity) baseResponse.getResult()).getVod_serial()));
                }
                VIDEOPLAYDETAILVIEWMODEL.this.u0.set(Boolean.TRUE);
                return;
            }
            VIDEOPLAYDETAILVIEWMODEL.this.C.set(Boolean.FALSE);
            VIDEOPLAYDETAILVIEWMODEL.this.w.set(Boolean.TRUE);
        }
    }

    public class j implements u<BaseResponse<VideoShareDataEntry>> {
        public void onError(Throwable th) {
        }

        public j() {
        }

        public void onSubscribe(jg.b bVar) {
            VIDEOPLAYDETAILVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<VideoShareDataEntry> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                VIDEOPLAYDETAILVIEWMODEL.this.b0.setValue((VideoShareDataEntry) baseResponse.getResult());
            }
        }
    }

    public class k implements u<BaseResponse<String>> {
        public void onError(Throwable th) {
        }

        public k() {
        }

        public void onSubscribe(jg.b bVar) {
            VIDEOPLAYDETAILVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk()) {
                p.c(baseResponse.getMessage());
            }
        }
    }

    public class l implements u<BaseResponse<VideoComment1Entry>> {
        public final /* synthetic */ boolean a;

        public l(boolean z) {
            this.a = z;
        }

        public void onError(Throwable th) {
            VIDEOPLAYDETAILVIEWMODEL.this.k0.clear();
            VIDEOPLAYDETAILVIEWMODEL.this.J.set(Boolean.TRUE);
        }

        public void onSubscribe(jg.b bVar) {
            VIDEOPLAYDETAILVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<VideoComment1Entry> baseResponse) {
            if (baseResponse.isOk()) {
                if (this.a) {
                    VIDEOPLAYDETAILVIEWMODEL.this.k0.clear();
                }
                ObservableField<Boolean> observableField = VIDEOPLAYDETAILVIEWMODEL.this.J;
                Boolean bool = Boolean.FALSE;
                observableField.set(bool);
                VIDEOPLAYDETAILVIEWMODEL.this.g = ((VideoComment1Entry) baseResponse.getResult()).getTotal_discuss_num();
                if (((VideoComment1Entry) baseResponse.getResult()).getList() != null && ((VideoComment1Entry) baseResponse.getResult()).getList().size() > 0) {
                    VIDEOPLAYDETAILVIEWMODEL.this.K.set(Boolean.TRUE);
                    VIDEOPLAYDETAILVIEWMODEL.this.f0(((VideoComment1Entry) baseResponse.getResult()).getList());
                    VIDEOPLAYDETAILVIEWMODEL.this.e = ((VideoComment1Entry) baseResponse.getResult()).getList().get(((VideoComment1Entry) baseResponse.getResult()).getList().size() - 1).getId();
                } else {
                    if (VIDEOPLAYDETAILVIEWMODEL.this.e == 0) {
                        VIDEOPLAYDETAILVIEWMODEL.this.J.set(Boolean.TRUE);
                        VIDEOPLAYDETAILVIEWMODEL.this.K.set(bool);
                    }
                    VIDEOPLAYDETAILVIEWMODEL.this.L.call();
                }
                VIDEOPLAYDETAILVIEWMODEL.this.M.call();
            }
        }
    }

    public class m implements u<BaseResponse<String>> {
        public final /* synthetic */ y0 a;

        public void onSubscribe(jg.b bVar) {
        }

        public m(y0 y0Var) {
            this.a = y0Var;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() != null) {
                    if (VIDEOPLAYDETAILVIEWMODEL.this.k0.size() > 1) {
                        VIDEOPLAYDETAILVIEWMODEL.this.k0.remove(this.a);
                        VIDEOPLAYDETAILVIEWMODEL.this.g--;
                    } else {
                        VIDEOPLAYDETAILVIEWMODEL.this.O.call();
                    }
                    p.b(r.a().getResources().getString(R.string.str_success));
                    return;
                }
                return;
            }
            p.b(r.a().getResources().getString(R.string.str_fail));
        }

        public void onError(Throwable th) {
            p.b(r.a().getResources().getString(R.string.str_fail));
        }
    }

    public class n implements u<BaseResponse<String>> {
        public void onSubscribe(jg.b bVar) {
        }

        public n() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() != null) {
                    VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel = VIDEOPLAYDETAILVIEWMODEL.this;
                    ((y0) videoplaydetailviewmodel.k0.get(((u0) videoplaydetailviewmodel.R.get()).d)).f.remove(VIDEOPLAYDETAILVIEWMODEL.this.R.get());
                    VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel2 = VIDEOPLAYDETAILVIEWMODEL.this;
                    if (((y0) videoplaydetailviewmodel2.k0.get(((u0) videoplaydetailviewmodel2.R.get()).d)).f.size() == 0) {
                        VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel3 = VIDEOPLAYDETAILVIEWMODEL.this;
                        ObservableField observableField = ((y0) videoplaydetailviewmodel3.k0.get(((u0) videoplaydetailviewmodel3.R.get()).d)).o;
                        Boolean bool = Boolean.FALSE;
                        observableField.set(bool);
                        VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel4 = VIDEOPLAYDETAILVIEWMODEL.this;
                        ((y0) videoplaydetailviewmodel4.k0.get(((u0) videoplaydetailviewmodel4.R.get()).d)).p.set(bool);
                    }
                    p.b(r.a().getResources().getString(R.string.str_success));
                    return;
                }
                return;
            }
            p.b(r.a().getResources().getString(R.string.str_fail));
        }

        public void onError(Throwable th) {
            p.b(r.a().getResources().getString(R.string.str_fail));
        }
    }

    public class o implements u<BaseResponse<List<BarrageListEntry>>> {
        public o() {
        }

        public void onError(Throwable th) {
            VIDEOPLAYDETAILVIEWMODEL.this.c0.setValue(new ArrayList());
        }

        public void onSubscribe(jg.b bVar) {
            VIDEOPLAYDETAILVIEWMODEL.this.c1 = bVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<List<BarrageListEntry>> baseResponse) {
            if (baseResponse.isOk()) {
                if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() >= 0) {
                    VIDEOPLAYDETAILVIEWMODEL.this.c0.setValue((List) baseResponse.getResult());
                    return;
                }
                return;
            }
            VIDEOPLAYDETAILVIEWMODEL.this.c0.setValue(new ArrayList());
        }
    }

    public static /* synthetic */ void i0(Throwable th) throws Exception {
    }

    public void W0(int i2) {
        for (int i3 = 0; i3 < this.o0.size(); i3++) {
            if (i2 == i3 && !((Boolean) ((e3) this.o0.get(i3)).c.get()).booleanValue()) {
                this.z.set(Integer.valueOf(i2));
                ((e3) this.o0.get(i3)).c.set(Boolean.TRUE);
                this.E.setValue(Integer.valueOf(i2));
            } else if (i2 == i3) {
                return;
            } else {
                ((e3) this.o0.get(i3)).c.set(Boolean.FALSE);
            }
        }
    }

    public void X0(int i2) {
        for (int i3 = 0; i3 < this.m0.size(); i3++) {
            if (i2 == i3 && !((Boolean) ((c3) this.m0.get(i3)).e.get()).booleanValue()) {
                ((c3) this.m0.get(i3)).e.set(Boolean.TRUE);
                this.z.set(Integer.valueOf(i2));
                this.E.setValue(Integer.valueOf(i2));
            } else if (i2 == i3) {
                return;
            } else {
                ((c3) this.m0.get(i3)).e.set(Boolean.FALSE);
            }
        }
    }

    public void Y0(int i2, int i3) {
        int i4 = 0;
        if (i2 == 1 || i2 == 2 || i2 == 4) {
            if (this.m0.size() > 0) {
                while (i4 < this.m0.size()) {
                    if (i3 == i4) {
                        ((c3) this.m0.get(i4)).e.set(Boolean.TRUE);
                    } else {
                        ((c3) this.m0.get(i4)).e.set(Boolean.FALSE);
                    }
                    i4++;
                }
                this.a0.setValue(Integer.valueOf(i3));
                return;
            }
            return;
        }
        if (i2 != 3 || this.o0.size() <= 0) {
            return;
        }
        while (i4 < this.o0.size()) {
            if (i3 == i4) {
                ((e3) this.o0.get(i4)).c.set(Boolean.TRUE);
            } else {
                ((e3) this.o0.get(i4)).c.set(Boolean.FALSE);
            }
            i4++;
        }
        this.a0.setValue(Integer.valueOf(i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0() {
        this.X0.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0() {
        this.X0.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0() {
        this.Y0.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0() {
        this.F.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0() {
        this.g0.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0() {
        this.T.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0() {
        this.Y.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0() {
        this.U.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0() {
        this.V.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0() {
        this.W.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0() {
        if (((Boolean) this.x0.get()).booleanValue()) {
            this.C0.setValue(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0() {
        if (((Boolean) this.w0.get()).booleanValue()) {
            this.C0.setValue(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0() {
        this.N.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0() {
        this.X.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0() {
        this.P.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0() {
        this.S.call();
        O0(((u0) this.R.get()).b.getId(), ((u0) this.R.get()).c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0() {
        this.U0.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0() {
        this.U0.postValue(Boolean.TRUE);
    }

    public void K0(int i2, int i3) {
        jg.b bVar = this.c1;
        if (bVar != null && !bVar.isDisposed()) {
            this.c1.dispose();
        }
        HashMap map = new HashMap();
        map.put(VideoLookHistoryEntry.COLLECTION, Integer.valueOf(i3));
        map.put("vod_id", Integer.valueOf(i2));
        map.put("start_time", 0);
        map.put("end_time", 10000);
        ((z8.a) ((BaseViewModel) this).a).I(map).e(new i9.l()).e(new i9.c()).c(new o());
    }

    public void L0(y0 y0Var, int i2) {
        HashMap map = new HashMap();
        map.put("discuss_id", Integer.valueOf(y0Var.c.getId()));
        ((z8.a) ((BaseViewModel) this).a).u(map).e(new i9.l()).e(new i9.c()).c(new m(y0Var));
    }

    public void M0(boolean z, int i2) {
        if (z) {
            this.e = 0;
        }
        HashMap map = new HashMap();
        map.put("vod_id", Integer.valueOf(i2));
        map.put("last_discuss_id", Integer.valueOf(this.e));
        ((z8.a) ((BaseViewModel) this).a).A(map).e(new i9.l()).e(new i9.c()).c(new l(z));
    }

    public void O(String str, VideoBean videoBean, RecommandVideosEntity recommandVideosEntity, int i2) {
        this.i.postDelayed(new g(str, videoBean, recommandVideosEntity, i2), 0L);
    }

    public void O0(int i2, int i3) {
        HashMap map = new HashMap();
        map.put("discuss_id", Integer.valueOf(i2));
        ((z8.a) ((BaseViewModel) this).a).u(map).e(new i9.l()).e(new i9.c()).c(new n());
    }

    public void P(int i2, String str, String str2, int i3, int i4, String str3) {
        HashMap map = new HashMap();
        map.put(com.safedk.android.analytics.brandsafety.c.e, Integer.valueOf(i2));
        map.put("content", str2);
        map.put("tags", str);
        map.put("vod_id", Integer.valueOf(i3));
        map.put(VideoLookHistoryEntry.COLLECTION, Integer.valueOf(i4));
        map.put("score", str3);
        ((z8.a) ((BaseViewModel) this).a).s(map).e(new i9.l()).e(new i9.c()).c(new e(i2));
    }

    public void P0(int i2, String str) {
        HashMap map = new HashMap();
        map.put("videoId", Integer.valueOf(i2));
        map.put("suggestContent", str);
        ((z8.a) ((BaseViewModel) this).a).W(map).e(new i9.l()).e(new i9.c()).c(new k());
    }

    public void Q0(int i2, String str, String str2) {
        HashMap map = new HashMap();
        map.put("type_id", Integer.valueOf(i2));
        map.put(com.safedk.android.analytics.brandsafety.c.e, str);
        map.put("psize", 6);
        map.put("area", str2);
        map.put("is_random", 1);
        b(((z8.a) ((BaseViewModel) this).a).l(map).e(new i9.l()).e(new i9.c()).l(new g6(this), new h6()));
    }

    public void R0(List<VideoBean> list, int i2, String str) {
        this.z.set(Integer.valueOf(i2));
        this.o0.clear();
        for (int i3 = 0; i3 < list.size(); i3++) {
            list.get(i3).position = i3;
            e3 e3Var = new e3(this, list.get(i3), i2, str);
            if (i2 == i3) {
                e3Var.c.set(Boolean.TRUE);
            } else {
                e3Var.c.set(Boolean.FALSE);
            }
            this.o0.add(e3Var);
            this.a0.setValue(Integer.valueOf(i2));
        }
    }

    public void S0(int i2, String str, String str2, int i3) {
        HashMap map = new HashMap();
        map.put("vod_id", Integer.valueOf(i2));
        map.put("cur_time", str);
        map.put("sign", str2);
        map.put("audio_type", Integer.valueOf(i3));
        if (da.e.j() == 12) {
            map.put("vi", da.e.l());
        }
        ((z8.a) ((BaseViewModel) this).a).h(map).k(new c0()).e(new i9.l()).e(new i9.c()).c(new i(i2));
    }

    public void T0(List<VideoBean> list, int i2) {
        this.z.set(Integer.valueOf(i2));
        this.m0.clear();
        for (int i3 = 0; i3 < list.size(); i3++) {
            list.get(i3).position = i3;
            c3 c3Var = new c3(this, list.get(i3), i2);
            if (i2 == i3) {
                c3Var.e.set(Boolean.TRUE);
            } else {
                c3Var.e.set(Boolean.FALSE);
            }
            this.m0.add(c3Var);
            this.a0.setValue(Integer.valueOf(i2));
        }
    }

    public void U0(String str, VideoBean videoBean, RecommandVideosEntity recommandVideosEntity, int i2) {
        String str2 = str + "&type=2";
        Log.i("wangyi", "下载地址为：" + str2);
        x.a(str2, new h(videoBean, recommandVideosEntity, i2));
    }

    public void V0(int i2) {
        this.v0.setValue(Integer.valueOf(i2));
    }

    public void Z0(int i2) {
        this.e0.setValue(Integer.valueOf(i2));
    }

    public void a0(int i2, int i3, String str, long j2) {
        HashMap map = new HashMap();
        map.put("vod_id", Integer.valueOf(i2));
        map.put(VideoLookHistoryEntry.COLLECTION, Integer.valueOf(i3));
        map.put("content", str);
        map.put("send_time", Integer.valueOf((int) (j2 / 1000)));
        ((z8.a) ((BaseViewModel) this).a).v(map).e(new i9.l()).e(new i9.c()).c(new a(str));
    }

    public void a1(VideoCollectionEntry videoCollectionEntry, int i2) {
        HashMap map = new HashMap();
        map.put("vod_ids", Integer.valueOf(videoCollectionEntry.getId()));
        ((z8.a) ((BaseViewModel) this).a).T(map).e(new i9.l()).e(new i9.c()).c(new d(videoCollectionEntry));
    }

    public SingleLiveEvent<Boolean> b0() {
        if (this.G == null) {
            this.G = new SingleLiveEvent<>();
        }
        return this.G;
    }

    public void b1(VideoCollectionEntry videoCollectionEntry, int i2) {
        HashMap map = new HashMap();
        map.put("vod_id", Integer.valueOf(videoCollectionEntry.getId()));
        map.put("type_pid", Integer.valueOf(videoCollectionEntry.getType_pid()));
        map.put("type_id", Integer.valueOf(i2));
        ((z8.a) ((BaseViewModel) this).a).e(map).e(new i9.l()).e(new i9.c()).c(new c(videoCollectionEntry));
    }

    public SingleLiveEvent<Boolean> c0() {
        if (this.I == null) {
            this.I = new SingleLiveEvent<>();
        }
        return this.I;
    }

    public void c1(int i2, String str) {
        HashMap map = new HashMap();
        map.put("vod_id", Integer.valueOf(i2));
        map.put("vod_from_id", str);
        ((z8.a) ((BaseViewModel) this).a).L(map).e(new i9.l()).e(new i9.c()).c(new j());
    }

    public SingleLiveEvent<Boolean> d0() {
        if (this.H == null) {
            this.H = new SingleLiveEvent<>();
        }
        return this.H;
    }

    public void d1(int i2, int i3, int i4, int i5, int i6) {
        HashMap map = new HashMap();
        map.put("vod_id", Integer.valueOf(i2));
        map.put("collection_id", Integer.valueOf(i3));
        map.put("view_time", Integer.valueOf(i4));
        map.put("total_time", Integer.valueOf(i5));
        map.put("vod_time", Integer.valueOf(i6));
        ((z8.a) ((BaseViewModel) this).a).t(map).e(new i9.l()).e(new i9.c()).c(new b());
    }

    public void e0() {
        HashMap map = new HashMap();
        map.put("conf_key", "p2p_config");
        u8.a.a().g(map).k(new c0()).e(new i9.l()).e(new i9.c()).c(new f());
    }

    public void f0(List<CommentListVideoEntry> list) {
        int size = this.k0.size();
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.k0.add(new y0(this, list.get(i2), i2 + size));
        }
    }

    public void g0(VideoBean videoBean, RecommandVideosEntity recommandVideosEntity, DownloadAddSuccessEntry downloadAddSuccessEntry, int i2) {
        VideoDownloadEntity videoDownloadEntity = new VideoDownloadEntity();
        videoDownloadEntity.setComplete_name(recommandVideosEntity.getVod_name() + " " + videoBean.getTitle());
        videoDownloadEntity.setId(recommandVideosEntity.getId());
        videoDownloadEntity.setCoverUrl(recommandVideosEntity.getVod_pic());
        videoDownloadEntity.setName(recommandVideosEntity.getVod_name());
        videoDownloadEntity.setLastName(videoBean.getTitle());
        videoDownloadEntity.setVideoType(recommandVideosEntity.getType_pid());
        videoDownloadEntity.setCollection(videoBean.getCollection());
        videoDownloadEntity.setAudio_type(recommandVideosEntity.getAudio_type());
        if (videoBean.is_p2p() == 1) {
            videoDownloadEntity.setUrl(videoBean.getVod_url());
        } else {
            videoDownloadEntity.setUrl(videoBean.getOrginal_url());
        }
        if (i2 < 0) {
            i2 = 0;
        }
        videoDownloadEntity.setVideo_position(i2);
        videoDownloadEntity.setComplete(0);
        videoDownloadEntity.setSize(0L);
        videoDownloadEntity.setStreamid(downloadAddSuccessEntry.getResource());
        videoDownloadEntity.setStatus(downloadAddSuccessEntry.getStatus());
        videoDownloadEntity.setOrginal_url(videoBean.getOrginal_url());
        VideoDownloadDao.getInstance().insertHistory(videoDownloadEntity);
    }

    public VIDEOPLAYDETAILVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = 0;
        this.f = 2;
        this.g = 0;
        this.i = new Handler();
        this.j = new SingleLiveEvent<>();
        Boolean bool = Boolean.TRUE;
        this.k = new ObservableField<>(bool);
        this.l = new ObservableField<>(bool);
        this.m = new SingleLiveEvent<>();
        this.n = new ObservableField<>();
        this.o = new ObservableField<>();
        this.p = new ObservableField<>(ShapeEntity.ShapeArgs.DEFAULT_D);
        this.q = new ObservableField<>(ShapeEntity.ShapeArgs.DEFAULT_D);
        this.r = new ObservableField<>(ShapeEntity.ShapeArgs.DEFAULT_D);
        this.s = new ObservableField<>(ShapeEntity.ShapeArgs.DEFAULT_D);
        this.t = new ObservableField<>(ShapeEntity.ShapeArgs.DEFAULT_D);
        Boolean bool2 = Boolean.FALSE;
        this.u = new ObservableField<>(bool2);
        this.v = new ObservableField<>(bool2);
        this.w = new ObservableField(bool2);
        this.x = new ObservableField<>(bool2);
        this.y = new ObservableField<>(bool2);
        this.z = new ObservableField<>(0);
        this.A = new ObservableField<>();
        this.B = new ObservableField<>(bool2);
        this.C = new ObservableField<>(bool);
        this.D = new SingleLiveEvent<>();
        this.E = new SingleLiveEvent<>();
        this.F = new SingleLiveEvent<>();
        this.J = new ObservableField<>(bool2);
        this.K = new ObservableField<>(bool2);
        this.L = new SingleLiveEvent<>();
        this.M = new SingleLiveEvent<>();
        this.N = new SingleLiveEvent<>();
        this.O = new SingleLiveEvent<>();
        this.P = new SingleLiveEvent<>();
        this.Q = new SingleLiveEvent<>();
        this.R = new ObservableField<>();
        this.S = new SingleLiveEvent<>();
        this.T = new SingleLiveEvent<>();
        this.U = new SingleLiveEvent<>();
        this.V = new SingleLiveEvent<>();
        this.W = new SingleLiveEvent<>();
        this.X = new SingleLiveEvent<>();
        this.Y = new SingleLiveEvent<>();
        this.Z = new SingleLiveEvent<>();
        this.a0 = new SingleLiveEvent<>();
        this.b0 = new SingleLiveEvent<>();
        this.c0 = new SingleLiveEvent<>();
        this.d0 = new SingleLiveEvent<>();
        this.e0 = new SingleLiveEvent<>();
        this.f0 = new SingleLiveEvent<>();
        this.g0 = new SingleLiveEvent<>();
        this.h0 = new SingleLiveEvent<>();
        this.i0 = new ObservableArrayList();
        this.j0 = bk.c.d(new n5());
        this.k0 = new ObservableArrayList();
        this.l0 = bk.c.d(new p5());
        this.m0 = new ObservableArrayList();
        this.n0 = bk.c.d(new x5());
        this.o0 = new ObservableArrayList();
        this.p0 = bk.c.d(new z5());
        this.q0 = bk.c.d(new a6());
        this.r0 = new ObservableArrayList();
        this.s0 = new ObservableField<>(ShapeEntity.ShapeArgs.DEFAULT_D);
        this.t0 = new ObservableField<>(bool2);
        this.u0 = new ObservableField<>(bool2);
        this.v0 = new SingleLiveEvent<>();
        this.w0 = new ObservableField<>(bool2);
        this.x0 = new ObservableField<>(bool2);
        this.y0 = new ObservableField<>(ShapeEntity.ShapeArgs.DEFAULT_D);
        this.z0 = new ObservableField<>(ShapeEntity.ShapeArgs.DEFAULT_D);
        this.A0 = new ObservableField<>(bool);
        this.B0 = new ObservableField<>(bool2);
        this.C0 = new SingleLiveEvent<>();
        this.D0 = new oj.b(new b6(this));
        this.E0 = new oj.b(new c6(this));
        this.F0 = new oj.b(new d6(this));
        this.G0 = new oj.b(new e6(this));
        this.H0 = new oj.b(new f6(this));
        this.I0 = new oj.b(new y5(this));
        this.J0 = new oj.b(new i6(this));
        this.K0 = new oj.b(new j6(this));
        this.L0 = new oj.b(new k6(this));
        this.M0 = new oj.b(new l6(this));
        this.N0 = new oj.b(new m6(this));
        this.O0 = new oj.b(new n6(this));
        this.P0 = new oj.b(new o6(this));
        this.Q0 = new oj.b(new p6(this));
        this.R0 = new oj.b(new o5(this));
        this.S0 = new oj.b(new q5(this));
        this.T0 = new oj.b(new r5(this));
        this.U0 = new SingleLiveEvent<>();
        this.V0 = new oj.b(new s5(this));
        this.W0 = new oj.b(new t5(this));
        this.X0 = new SingleLiveEvent<>();
        this.Y0 = new SingleLiveEvent<>();
        this.Z0 = new oj.b(new u5(this));
        this.a1 = new oj.b(new v5(this));
        this.b1 = new oj.b(new w5(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0() {
        if (!sj.b.a(getApplication())) {
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
        } else if (!da.e.q()) {
            this.w.set(Boolean.FALSE);
            this.C.set(Boolean.TRUE);
            this.D.call();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0() {
        c0().setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0() {
        d0().setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0() {
        b0().setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(BaseResponse baseResponse) throws Exception {
        if (baseResponse.isOk()) {
            this.i0.clear();
            if (baseResponse.getResult() != null && ((List) baseResponse.getResult()).size() > 0) {
                this.u.set(Boolean.TRUE);
                Iterator it = ((List) baseResponse.getResult()).iterator();
                while (it.hasNext()) {
                    this.i0.add(new s1(this, (RecommandVideosEntity) it.next()));
                }
                return;
            }
            this.u.set(Boolean.FALSE);
        }
    }

    public void N0(y0 y0Var) {
        p.b(r.a().getResources().getString(R.string.str_success));
    }
}
