package com.mgs.carparking.ui.homecontent.videosearch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.databinding.FragmentHomeContentSearchListBinding;
import com.mgs.carparking.model.HOMECONTENTSEARCHLISTVIEWMODEL;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.netbean.VideoBean;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.mgs.carparking.ui.mine.feedback.FeedbackActivity;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import da.l0;
import lb.f;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import nb.e;
import nb.g;
import r9.d;
import r9.h;
import r9.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class HomeContentSearchListFragment extends BaseFragment<FragmentHomeContentSearchListBinding, HOMECONTENTSEARCHLISTVIEWMODEL> {
    private SearchMultipleListAdapter adapter;
    private String keyword;
    private LinearLayoutManager layoutManager;
    private int videoType;
    public boolean mIsPrepare = false;
    public boolean mIsVisible = false;
    public boolean mIsFirstLoad = true;
    public int visibleItemCount = 0;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            HomeContentSearchListFragment.this.visibleItemCount = ((LinearLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition();
            HomeContentSearchListFragment homeContentSearchListFragment = HomeContentSearchListFragment.this;
            if (homeContentSearchListFragment.visibleItemCount == 6) {
                ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) homeContentSearchListFragment).viewModel).i.set(true);
            }
        }
    }

    public class b implements g {
        public b() {
        }

        public void c(@NonNull f fVar) {
            ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) HomeContentSearchListFragment.this).viewModel).x(true, HomeContentSearchListFragment.this.videoType, HomeContentSearchListFragment.this.keyword);
        }
    }

    public class c implements e {
        public c() {
        }

        public void b(@NonNull f fVar) {
            ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) HomeContentSearchListFragment.this).viewModel).x(false, HomeContentSearchListFragment.this.videoType, HomeContentSearchListFragment.this.keyword);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initViewObservable$6(VideoBean videoBean) {
    }

    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_home_content_search_list;
    }

    public int initVariableId() {
        return 7;
    }

    private void initRefresh() {
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).c.H(true);
        ClassicsHeader classicsHeader = new ClassicsHeader(getActivity());
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).c.I(true);
        classicsHeader.u(12.0f);
        new ClassicsFooter(getActivity()).u(12.0f);
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).c.L(new b());
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).c.K(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(Void r1) {
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).c.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(Void r1) {
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).c.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(Void r1) {
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).c.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$4(RecommandVideosEntity recommandVideosEntity) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", recommandVideosEntity.getId());
        bundle.putInt("position", recommandVideosEntity.getComicPosition() - 1);
        startActivity(VideoPlayDetailActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$5(RecommandVideosEntity recommandVideosEntity) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", recommandVideosEntity.getId());
        bundle.putInt("position", recommandVideosEntity.getComicPosition() - 2);
        startActivity(VideoPlayDetailActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$7(Void r4) {
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).x(true, this.videoType, this.keyword);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$8(Void r3) {
        Bundle bundle = new Bundle();
        bundle.putString("content", this.keyword);
        bundle.putInt("flag", 1);
        startActivity(FeedbackActivity.class, bundle);
    }

    private void lazyLoad() {
        if (this.mIsPrepare && this.mIsVisible && this.mIsFirstLoad) {
            loadData();
            this.mIsFirstLoad = false;
        }
    }

    private void loadData() {
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).d.setPadding(0, 0, 0, 0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.layoutManager = linearLayoutManager;
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).d.setLayoutManager(linearLayoutManager);
        SearchMultipleListAdapter searchMultipleListAdapter = new SearchMultipleListAdapter(getActivity(), getActivity());
        this.adapter = searchMultipleListAdapter;
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).d.setAdapter(searchMultipleListAdapter);
        this.adapter.notifyDataSetChanged();
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).x(false, this.videoType, this.keyword);
    }

    public static HomeContentSearchListFragment newInstance(int i, String str) {
        HomeContentSearchListFragment homeContentSearchListFragment = new HomeContentSearchListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("resourceType", i);
        bundle.putString("keyword", str);
        homeContentSearchListFragment.setArguments(bundle);
        return homeContentSearchListFragment;
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public HOMECONTENTSEARCHLISTVIEWMODEL m884initViewModel() {
        return new HOMECONTENTSEARCHLISTVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$3(RecommandVideosEntity recommandVideosEntity) {
        if (!da.e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", recommandVideosEntity.getId());
            startActivity(VideoPlayDetailActivity.class, bundle);
            da.c.j("50008", 2, 0, 0, recommandVideosEntity.getId(), l0.Q());
        }
    }

    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        this.videoType = arguments.getInt("resourceType", 0);
        this.keyword = arguments.getString("keyword");
        initRefresh();
        Glide.with(this).load(Integer.valueOf(R.drawable.ic_is_loading)).into(((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).b);
        ((FragmentHomeContentSearchListBinding) ((BaseFragment) this).binding).d.addOnScrollListener(new a());
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).k.observe(this, new r9.a(this));
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).m.observe(this, new r9.b(this));
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).l.observe(this, new r9.c(this));
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).o.observe(this, new d(this));
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).q.observe(this, new r9.e(this));
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).r.observe(this, new r9.f(this));
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).p.observe(this, new r9.g());
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).n.observe(this, new h(this));
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((BaseFragment) this).viewModel).j.observe(this, new i(this));
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mIsPrepare = true;
        lazyLoad();
    }

    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            this.mIsVisible = true;
            lazyLoad();
        } else {
            this.mIsVisible = false;
        }
    }
}
