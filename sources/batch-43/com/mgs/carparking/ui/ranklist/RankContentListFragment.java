package com.mgs.carparking.ui.ranklist;

import aa.h;
import aa.i;
import aa.j;
import aa.k;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.bumptech.glide.Glide;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.databinding.FragmentRankContentListBinding;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import lb.f;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import nb.e;
import nb.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class RankContentListFragment extends BaseFragment<FragmentRankContentListBinding, RankContentListViewModel> {
    private RankMultipleListAdapter adapter;
    private int videoType;
    public boolean mIsPrepare = false;
    public boolean mIsVisible = false;
    public boolean mIsFirstLoad = true;

    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        public int getSpanSize(int i) {
            return (i != 8 || AppApplication.adInfoEntry.getAd_position_24() == null || AppApplication.adInfoEntry.getAd_position_24().size() <= 0) ? 1 : 4;
        }
    }

    public class b implements g {
        public b() {
        }

        public void c(@NonNull f fVar) {
            ((RankContentListViewModel) RankContentListFragment.this.viewModel).u(true, false);
            RankContentListFragment.this.adapter.o();
        }
    }

    public class c implements e {
        public c() {
        }

        public void b(@NonNull f fVar) {
            ((RankContentListViewModel) RankContentListFragment.this.viewModel).u(false, false);
        }
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_rank_content_list;
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public int initVariableId() {
        return 7;
    }

    private void initRefresh() {
        ((FragmentRankContentListBinding) this.binding).c.H(true);
        ClassicsHeader classicsHeader = new ClassicsHeader(getActivity());
        ((FragmentRankContentListBinding) this.binding).c.I(true);
        classicsHeader.u(12.0f);
        new ClassicsFooter(getActivity()).u(12.0f);
        ((FragmentRankContentListBinding) this.binding).c.L(new b());
        ((FragmentRankContentListBinding) this.binding).c.K(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(Void r1) {
        ((FragmentRankContentListBinding) this.binding).c.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(Void r1) {
        ((FragmentRankContentListBinding) this.binding).c.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(Void r1) {
        ((FragmentRankContentListBinding) this.binding).c.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$3(Void r2) {
        ((FragmentRankContentListBinding) this.binding).c.J(false);
    }

    private void lazyLoad() {
        if (this.mIsPrepare && this.mIsVisible && this.mIsFirstLoad) {
            loadData();
            this.mIsFirstLoad = false;
        }
    }

    private void loadData() {
        ((FragmentRankContentListBinding) this.binding).d.setPadding(0, 0, 0, 0);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 4, 1, false);
        gridLayoutManager.setSpanSizeLookup(new a());
        ((FragmentRankContentListBinding) this.binding).d.setLayoutManager(gridLayoutManager);
        RankMultipleListAdapter rankMultipleListAdapter = new RankMultipleListAdapter(getActivity(), getActivity());
        this.adapter = rankMultipleListAdapter;
        ((FragmentRankContentListBinding) this.binding).d.setAdapter(rankMultipleListAdapter);
        this.adapter.notifyDataSetChanged();
        ((RankContentListViewModel) this.viewModel).t();
    }

    public static RankContentListFragment newInstance(int i, int i2) {
        RankContentListFragment rankContentListFragment = new RankContentListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("resourceTypePid", i);
        bundle.putInt("resourceType", i2);
        rankContentListFragment.setArguments(bundle);
        return rankContentListFragment;
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public RankContentListViewModel initViewModel() {
        return new RankContentListViewModel(BaseApplication.getInstance(), u8.a.a());
    }

    public void refreshPid(int i) {
        ((RankContentListViewModel) this.viewModel).v(i, this.videoType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$4(RecommandVideosEntity recommandVideosEntity) {
        if (!da.e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", recommandVideosEntity.getId());
            startActivity(VideoPlayDetailActivity.class, bundle);
        }
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        int i = arguments.getInt("resourceTypePid", 0);
        int i2 = arguments.getInt("resourceType", 0);
        this.videoType = i2;
        ((RankContentListViewModel) this.viewModel).v(i, i2);
        initRefresh();
        Glide.with(getActivity()).clear(((FragmentRankContentListBinding) this.binding).b);
        Glide.with(getActivity()).load(Integer.valueOf(R.drawable.ic_is_loading)).into(((FragmentRankContentListBinding) this.binding).b);
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public void initViewObservable() {
        super.initViewObservable();
        ((RankContentListViewModel) this.viewModel).n.observe(this, new aa.g(this));
        ((RankContentListViewModel) this.viewModel).p.observe(this, new h(this));
        ((RankContentListViewModel) this.viewModel).o.observe(this, new i(this));
        ((RankContentListViewModel) this.viewModel).m.observe(this, new j(this));
        ((RankContentListViewModel) this.viewModel).q.observe(this, new k(this));
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // me.goldze.mvvmhabit.base.BaseFragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mIsPrepare = true;
        lazyLoad();
    }

    public void setPid(int i) {
        refreshPid(i);
        ((RankContentListViewModel) this.viewModel).u(true, false);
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
