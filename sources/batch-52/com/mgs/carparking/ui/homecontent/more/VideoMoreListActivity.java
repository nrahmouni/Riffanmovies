package com.mgs.carparking.ui.homecontent.more;

import ak.n;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.basecommon.ui.BarActivity;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.safedk.android.utils.Logger;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.List;
import lb.f;
import nb.e;
import nb.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class VideoMoreListActivity extends BarActivity implements o9.b {
    public o9.c h;
    public VideoMoreListAdapter i;
    public SmartRefreshLayout j;
    public TextView k;
    public RelativeLayout l;
    public RelativeLayout m;
    public String n;
    public int o;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoMoreListActivity.this.finish();
        }
    }

    public class b implements g {
        public b() {
        }

        @Override // nb.g
        public void c(@NonNull f fVar) {
            VideoMoreListActivity.this.h.g(true, VideoMoreListActivity.this.o);
        }
    }

    public class c implements e {
        public c() {
        }

        @Override // nb.e
        public void b(@NonNull f fVar) {
            VideoMoreListActivity.this.h.g(false, VideoMoreListActivity.this.o);
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final void k() {
    }

    public void isLoading(boolean z) {
        this.j.s();
        this.j.n();
        this.m.setVisibility(z ? 0 : 8);
    }

    public final void l() {
        this.j.H(true);
        ClassicsHeader classicsHeader = new ClassicsHeader(this);
        this.j.I(true);
        classicsHeader.u(12.0f);
        new ClassicsFooter(this).u(12.0f);
        this.j.L(new b());
        this.j.K(new c());
    }

    public void loadEmpty(boolean z) {
        this.k.setVisibility(z ? 0 : 8);
    }

    public void loadNoNet(boolean z) {
        this.l.setVisibility(z ? 0 : 8);
    }

    public void onClick(RecommandVideosEntity recommandVideosEntity) {
        if (recommandVideosEntity != null) {
            Intent intent = new Intent(this, (Class<?>) VideoPlayDetailActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("id", recommandVideosEntity.getId());
            intent.putExtras(bundle);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, intent);
        }
    }

    public void resetNoMoreData() {
        this.j.s();
        this.j.n();
        this.j.F();
    }

    public final void m() {
        ((LinearLayout) findViewById(R.id.layout_actionbar_back)).setOnClickListener(new a());
        this.j = (SmartRefreshLayout) findViewById(R.id.refresh_layout);
        this.k = (TextView) findViewById(R.id.tv_loadEmpty);
        this.l = (RelativeLayout) findViewById(R.id.rl_loadNoNet);
        this.m = (RelativeLayout) findViewById(R.id.rl_isLoading);
        l();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rv_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        if (this.i == null) {
            VideoMoreListAdapter videoMoreListAdapter = new VideoMoreListAdapter();
            this.i = videoMoreListAdapter;
            videoMoreListAdapter.d(this.h);
        }
        recyclerView.setAdapter(this.i);
        this.n = getIntent().getStringExtra("videoTitle");
        this.o = getIntent().getIntExtra("videoModuleId", 0);
        ((TextView) findViewById(R.id.tv_actionbar_title_middle)).setText(this.n);
        Glide.with(this).load(Integer.valueOf(R.drawable.ic_is_loading)).into((ImageView) findViewById(R.id.img_loading));
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_video_more_list, false);
        n.a(this);
        this.h = new o9.c(this);
        m();
        this.h.g(true, this.o);
        k();
    }

    public void showData(List<RecommandVideosEntity> list) {
        loadEmpty(f9.e.a(list));
        VideoMoreListAdapter videoMoreListAdapter = this.i;
        if (videoMoreListAdapter != null) {
            videoMoreListAdapter.d(this.h);
            this.i.c(list);
            this.i.notifyDataSetChanged();
        }
    }
}
