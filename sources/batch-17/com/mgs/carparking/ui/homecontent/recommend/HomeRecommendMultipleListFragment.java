package com.mgs.carparking.ui.homecontent.recommend;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.databinding.FragmentHomeRecommendMultipleListBinding;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.mgs.carparking.widgets.rv.StaggeredDividerItemDecoration;
import com.mgs.carparking.widgets.rv.TopSmoothScroller;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import da.c;
import da.l0;
import j9.q;
import j9.s;
import lb.f;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import nb.e;
import nb.g;
import p9.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class HomeRecommendMultipleListFragment extends BaseFragment<FragmentHomeRecommendMultipleListBinding, HomeRecommendMultipleListViewModel> {
    private HomeRecommendMultipleListAdapter adapter;
    private StaggeredGridLayoutManager layoutManager;
    private boolean mShouldScroll;
    private int mToPosition;
    public boolean mIsPrepare = false;
    public boolean mIsVisible = false;
    public boolean mIsFirstLoad = true;

    public class a implements g {
        public void c(@NonNull f fVar) {
            AppApplication.bannerIndex = 0;
            ((HomeRecommendMultipleListViewModel) ((BaseFragment) HomeRecommendMultipleListFragment.this).viewModel).w(true, false);
        }

        public a() {
        }
    }

    public class b implements e {
        public b() {
        }

        public void b(@NonNull f fVar) {
            ((HomeRecommendMultipleListViewModel) ((BaseFragment) HomeRecommendMultipleListFragment.this).viewModel).x(false);
        }
    }

    private void initRefresh() {
        AppApplication.bannerIndex = 0;
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).c.H(true);
        ClassicsHeader classicsHeader = new ClassicsHeader(getActivity());
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).c.I(true);
        classicsHeader.u(12.0f);
        classicsHeader.v(getResources().getColor(R.color.color_f7f7f7));
        ClassicsFooter classicsFooter = new ClassicsFooter(getActivity());
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).c.G(true);
        classicsFooter.u(12.0f);
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).c.L(new a());
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).c.K(new b());
    }

    private void smoothMoveToPosition(RecyclerView recyclerView, int i) {
        int childLayoutPosition = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(0));
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(recyclerView.getChildCount() - 1));
        if (i < childLayoutPosition) {
            recyclerView.smoothScrollToPosition(i);
            return;
        }
        if (i > childLayoutPosition2) {
            recyclerView.smoothScrollToPosition(i);
            this.mToPosition = i;
            this.mShouldScroll = true;
        } else {
            int i2 = i - childLayoutPosition;
            if (i2 < 0 || i2 >= recyclerView.getChildCount()) {
                return;
            }
            recyclerView.smoothScrollBy(0, recyclerView.getChildAt(i2).getTop());
        }
    }

    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_home_recommend_multiple_list;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(Void r1) {
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).c.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(Void r1) {
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).c.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(Void r1) {
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).c.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$4(Void r2) {
        TopSmoothScroller topSmoothScroller = new TopSmoothScroller(getActivity());
        topSmoothScroller.setTargetPosition(((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).h - 1);
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).d.getLayoutManager().startSmoothScroll(topSmoothScroller);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$5(s sVar) throws Exception {
        if (this.mIsVisible) {
            ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).d.smoothScrollToPosition(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$6(q qVar) throws Exception {
        ((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).w(true, true);
    }

    private void lazyLoad() {
        if (this.mIsPrepare && this.mIsVisible && this.mIsFirstLoad) {
            loadData();
            this.mIsFirstLoad = false;
        }
    }

    private void loadData() {
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).d.setPadding(0, 0, 0, 0);
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        this.layoutManager = staggeredGridLayoutManager;
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).d.setLayoutManager(staggeredGridLayoutManager);
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).d.addItemDecoration(new StaggeredDividerItemDecoration(getActivity(), (int) getResources().getDimension(R.dimen.dp_6)));
        HomeRecommendMultipleListAdapter homeRecommendMultipleListAdapter = new HomeRecommendMultipleListAdapter(getActivity(), getActivity());
        this.adapter = homeRecommendMultipleListAdapter;
        ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).d.setAdapter(homeRecommendMultipleListAdapter);
        this.adapter.notifyDataSetChanged();
        ((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).v();
    }

    public static HomeRecommendMultipleListFragment newInstance(int i) {
        HomeRecommendMultipleListFragment homeRecommendMultipleListFragment = new HomeRecommendMultipleListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("resourceType", i);
        homeRecommendMultipleListFragment.setArguments(bundle);
        return homeRecommendMultipleListFragment;
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public HomeRecommendMultipleListViewModel m883initViewModel() {
        return new HomeRecommendMultipleListViewModel(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$3(RecommandVideosEntity recommandVideosEntity) {
        if (!da.e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", recommandVideosEntity.getId());
            startActivity(VideoPlayDetailActivity.class, bundle);
            c.j("50000", 2, recommandVideosEntity.getModule_id(), ((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).e, recommandVideosEntity.getId(), l0.Q());
        }
    }

    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        ((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).y(arguments.getInt("resourceType", 0));
        initRefresh();
        ua.c.b(getActivity(), R.drawable.ic_is_loading, ((FragmentHomeRecommendMultipleListBinding) ((BaseFragment) this).binding).b, true);
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).l.observe(this, new p9.a(this));
        ((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).n.observe(this, new p9.b(this));
        ((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).m.observe(this, new p9.c(this));
        ((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).o.observe(this, new d(this));
        ((HomeRecommendMultipleListViewModel) ((BaseFragment) this).viewModel).p.observe(this, new p9.e(this));
        addSubscribe(nj.a.a().d(s.class).subscribe(new p9.f(this)));
        addSubscribe(nj.a.a().d(q.class).subscribe(new p9.g(this)));
    }

    public void onDestroy() {
        super.onDestroy();
        if (this.adapter != null) {
            this.adapter = null;
        }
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
