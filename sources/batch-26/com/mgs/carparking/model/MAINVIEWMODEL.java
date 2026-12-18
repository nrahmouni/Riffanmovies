package com.mgs.carparking.model;

import ak.r;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.db.VideoLookHistoryDao;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.VideoFreeEntry;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.opensource.svgaplayer.proto.ShapeEntity;
import da.i;
import da.i0;
import da.l0;
import fg.u;
import i9.c;
import i9.l;
import i9.v3;
import i9.w3;
import java.util.ArrayList;
import java.util.HashMap;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MAINVIEWMODEL extends BaseViewModel<z8.a> {
    public ArrayList<VideoLookHistoryEntry> e;
    public ObservableField<String> f;
    public ObservableField<Boolean> g;
    public ObservableField<Boolean> h;
    public VideoLookHistoryEntry i;
    public SingleLiveEvent<RecommandVideosEntity> j;
    public SingleLiveEvent<VideoFreeEntry> k;
    public SingleLiveEvent<Void> l;
    public b m;
    public b n;

    public class a implements u<BaseResponse<RecommandVideosEntity>> {
        public void onError(Throwable th) {
            l0.t0(1);
        }

        public a() {
        }

        public void onSubscribe(jg.b bVar) {
            MAINVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<RecommandVideosEntity> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                i.a();
                MAINVIEWMODEL.this.j.setValue((RecommandVideosEntity) baseResponse.getResult());
            } else {
                l0.t0(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        this.g.set(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        Bundle bundle = new Bundle();
        bundle.putInt("id", this.i.getId());
        bundle.putInt("language_type", this.i.getVideoType());
        startActivity(VideoPlayDetailActivity.class, bundle);
    }

    public void o(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("vod_id", str);
        map.put("cur_time", str2);
        map.put("sign", str3);
        ((z8.a) ((BaseViewModel) this).a).h(map).e(new l()).e(new c()).c(new a());
    }

    public MAINVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.f = new ObservableField<>(ShapeEntity.ShapeArgs.DEFAULT_D);
        Boolean bool = Boolean.FALSE;
        this.g = new ObservableField<>(bool);
        this.h = new ObservableField<>(bool);
        this.j = new SingleLiveEvent<>();
        this.k = new SingleLiveEvent<>();
        this.l = new SingleLiveEvent<>();
        this.m = new b(new v3(this));
        this.n = new b(new w3(this));
        ArrayList<VideoLookHistoryEntry> arrayListQueryHistory = VideoLookHistoryDao.getInstance().queryHistory();
        this.e = arrayListQueryHistory;
        if (arrayListQueryHistory.size() > 0) {
            this.g.set(Boolean.TRUE);
            VideoLookHistoryEntry videoLookHistoryEntry = this.e.get(0);
            this.i = videoLookHistoryEntry;
            if (videoLookHistoryEntry.getDuration() - this.i.getContentPosition() > 1000) {
                this.f.set(r.a().getResources().getString(R.string.str_last_look) + " " + this.i.getName() + "  " + i0.b(this.i.getContentPosition()));
                return;
            }
            this.g.set(bool);
            return;
        }
        this.g.set(bool);
    }
}
