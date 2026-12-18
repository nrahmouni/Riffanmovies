package com.mgs.carparking.ui.mine;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.databinding.ActivityDownloadVideoBinding;
import com.mgs.carparking.db.VideoDownloadDao;
import com.mgs.carparking.model.DOWNLOADVIDEOVIEWMODEL;
import com.mgs.carparking.netbean.DownloadInfoEntry;
import da.d0;
import da.k;
import da.x;
import j9.j;
import j9.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import okhttp3.Response;
import v9.e;
import v9.f;
import v9.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class DownloadVideoActivity extends BaseFragment<ActivityDownloadVideoBinding, DOWNLOADVIDEOVIEWMODEL> {
    private DownloadingAdapter adapter;
    private String json;
    private b resultTask;
    private List<DownloadInfoEntry> downloadInfos = new ArrayList();
    private d0 rxTimer = new d0();
    private Handler mHandler = new Handler();

    public class a implements x.b {
        public a() {
        }

        @Override // da.x.b
        public void a(IOException iOException) {
            Log.i("wangyi", "get失败：" + iOException.toString());
        }

        @Override // da.x.b
        public void b(Response response) {
            try {
                DownloadVideoActivity.this.json = response.body().string();
                Log.i("wangyi", "json：" + DownloadVideoActivity.this.json);
                if (DownloadVideoActivity.this.mHandler != null) {
                    DownloadVideoActivity.this.mHandler.removeCallbacks(DownloadVideoActivity.this.resultTask);
                    DownloadVideoActivity.this.mHandler.postDelayed(DownloadVideoActivity.this.resultTask, 500L);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public class b implements Runnable {

        public class a extends v5.a<List<DownloadInfoEntry>> {
            public a() {
            }
        }

        /* JADX INFO: renamed from: com.mgs.carparking.ui.mine.DownloadVideoActivity$b$b, reason: collision with other inner class name */
        public class C0014b implements Comparator<DownloadInfoEntry> {
            public C0014b() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public int compare(DownloadInfoEntry downloadInfoEntry, DownloadInfoEntry downloadInfoEntry2) {
                return downloadInfoEntry2.getDownload_time().compareTo(downloadInfoEntry.getDownload_time());
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.d(DownloadVideoActivity.this.json, DownloadInfoEntry.class)) {
                DownloadVideoActivity downloadVideoActivity = DownloadVideoActivity.this;
                downloadVideoActivity.downloadInfos = (List) k.c(downloadVideoActivity.json, new a().getType());
                Collections.sort(DownloadVideoActivity.this.downloadInfos, new C0014b());
                ((DOWNLOADVIDEOVIEWMODEL) DownloadVideoActivity.this.viewModel).p(DownloadVideoActivity.this.downloadInfos, DownloadVideoActivity.this.adapter);
            }
        }
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.activity_download_video;
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(l lVar) throws Exception {
        ((DOWNLOADVIDEOVIEWMODEL) this.viewModel).j = true;
        getDownloadInfo("http://127.0.0.1:" + AppApplication.port + "/control?msg=download_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(j9.k kVar) throws Exception {
        ((DOWNLOADVIDEOVIEWMODEL) this.viewModel).g = VideoDownloadDao.getInstance().queryHistory();
        nj.a.a().b(new j(((DOWNLOADVIDEOVIEWMODEL) this.viewModel).g));
    }

    public static DownloadVideoActivity newInstance(int i) {
        DownloadVideoActivity downloadVideoActivity = new DownloadVideoActivity();
        Bundle bundle = new Bundle();
        bundle.putInt("resourceType", i);
        downloadVideoActivity.setArguments(bundle);
        return downloadVideoActivity;
    }

    public void getDownloadInfo(String str) {
        Log.i("wangyi", "下载链接为：" + str);
        x.a(str, new a());
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public DOWNLOADVIDEOVIEWMODEL initViewModel() {
        return new DOWNLOADVIDEOVIEWMODEL(BaseApplication.getInstance(), u8.a.a(), this.rxTimer, this);
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public void onDestroy() {
        this.rxTimer.b();
        if (((DOWNLOADVIDEOVIEWMODEL) this.viewModel).u.size() > 0) {
            for (int i = 0; i < ((DOWNLOADVIDEOVIEWMODEL) this.viewModel).u.size(); i++) {
                ((com.mgs.carparking.model.a) ((DOWNLOADVIDEOVIEWMODEL) this.viewModel).u.get(i)).c.b();
                ((com.mgs.carparking.model.a) ((DOWNLOADVIDEOVIEWMODEL) this.viewModel).u.get(i)).f65d.removeCallbacks(((com.mgs.carparking.model.a) ((DOWNLOADVIDEOVIEWMODEL) this.viewModel).u.get(i)).g);
            }
        }
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.resultTask);
            this.mHandler = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(j9.x xVar) throws Exception {
        if (xVar.a() == 0) {
            if (((DOWNLOADVIDEOVIEWMODEL) this.viewModel).u.size() > 0 && xVar.b().get()) {
                ((DOWNLOADVIDEOVIEWMODEL) this.viewModel).e.set(true);
            } else {
                ((DOWNLOADVIDEOVIEWMODEL) this.viewModel).e.set(false);
            }
        }
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public void initData() {
        super.initData();
        RecyclerView.RecycledViewPool recycledViewPool = new RecyclerView.RecycledViewPool();
        recycledViewPool.setMaxRecycledViews(0, 10);
        ((ActivityDownloadVideoBinding) this.binding).a.setRecycledViewPool(recycledViewPool);
        ((ActivityDownloadVideoBinding) this.binding).a.getItemAnimator().setChangeDuration(0L);
        ((SimpleItemAnimator) ((ActivityDownloadVideoBinding) this.binding).a.getItemAnimator()).setSupportsChangeAnimations(false);
        DownloadingAdapter downloadingAdapter = new DownloadingAdapter();
        this.adapter = downloadingAdapter;
        ((ActivityDownloadVideoBinding) this.binding).a.setAdapter(downloadingAdapter);
        this.resultTask = new b();
        if (AppApplication.port > 0) {
            getDownloadInfo("http://127.0.0.1:" + AppApplication.port + "/control?msg=download_info");
        }
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    @RequiresApi(api = 24)
    public void initViewObservable() {
        super.initViewObservable();
        addSubscribe(nj.a.a().d(l.class).subscribe(new e(this)));
        addSubscribe(nj.a.a().d(j9.k.class).subscribe(new f(this)));
        addSubscribe(nj.a.a().d(j9.x.class).subscribe(new g(this)));
    }
}
