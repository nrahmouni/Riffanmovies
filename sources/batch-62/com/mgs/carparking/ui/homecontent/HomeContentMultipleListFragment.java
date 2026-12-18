package com.mgs.carparking.ui.homecontent;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.databinding.FragmentHomeContentMultipleListBinding;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.unity3d.ads.R;
import da.c;
import da.l0;
import lb.f;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import n9.k;
import n9.l;
import n9.m;
import n9.n;
import nb.e;
import nb.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class HomeContentMultipleListFragment extends BaseFragment<FragmentHomeContentMultipleListBinding, HomeContentMultipleListViewModel> {
    private HomeContentMultipleListAdapter adapter;
    public boolean mIsPrepare = false;
    public boolean mIsVisible = false;
    public boolean mIsFirstLoad = true;
    private Handler handler = new Handler();

    public class a implements g {
        public a() {
        }

        public void c(@NonNull f fVar) {
            if (((FragmentHomeContentMultipleListBinding) ((BaseFragment) HomeContentMultipleListFragment.this).binding).c.A()) {
                return;
            }
            AppApplication.bannerIndex = 0;
            ((HomeContentMultipleListViewModel) ((BaseFragment) HomeContentMultipleListFragment.this).viewModel).w(true, false);
        }
    }

    public class b implements e {
        public b() {
        }

        public void b(@NonNull f fVar) {
            if (((FragmentHomeContentMultipleListBinding) ((BaseFragment) HomeContentMultipleListFragment.this).binding).c.B()) {
                return;
            }
            ((HomeContentMultipleListViewModel) ((BaseFragment) HomeContentMultipleListFragment.this).viewModel).w(false, false);
        }
    }

    private void initRefresh() {
        AppApplication.bannerIndex = 0;
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).c.H(true);
        ClassicsHeader classicsHeader = new ClassicsHeader(getActivity());
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).c.I(true);
        classicsHeader.u(12.0f);
        classicsHeader.v(getResources().getColor(R.color.color_f7f7f7));
        ClassicsFooter classicsFooter = new ClassicsFooter(getActivity());
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).c.G(true);
        classicsFooter.u(12.0f);
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).c.L(new a());
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).c.K(new b());
    }

    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_home_content_multiple_list;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(Void r1) {
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).c.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(Void r1) {
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).c.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(Void r1) {
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).c.r();
    }

    private void lazyLoad() {
        if (this.mIsPrepare && this.mIsVisible && this.mIsFirstLoad) {
            loadData();
            this.mIsFirstLoad = false;
        }
    }

    private void loadData() {
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).c.m();
        HomeContentMultipleListAdapter homeContentMultipleListAdapter = new HomeContentMultipleListAdapter(getActivity(), getActivity());
        this.adapter = homeContentMultipleListAdapter;
        ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).d.setAdapter(homeContentMultipleListAdapter);
        ((HomeContentMultipleListViewModel) ((BaseFragment) this).viewModel).v(this.handler);
    }

    public static HomeContentMultipleListFragment newInstance(int i2) {
        HomeContentMultipleListFragment homeContentMultipleListFragment = new HomeContentMultipleListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("resourceType", i2);
        homeContentMultipleListFragment.setArguments(bundle);
        return homeContentMultipleListFragment;
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public HomeContentMultipleListViewModel m1initViewModel() {
        return new HomeContentMultipleListViewModel(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$3(RecommandVideosEntity recommandVideosEntity) {
        if (!da.e.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", recommandVideosEntity.getId());
            startActivity(VideoPlayDetailActivity.class, bundle);
            c.j("50000", 2, recommandVideosEntity.getModule_id(), ((HomeContentMultipleListViewModel) ((BaseFragment) this).viewModel).e, recommandVideosEntity.getId(), l0.Q());
        }
    }

    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        ((HomeContentMultipleListViewModel) ((BaseFragment) this).viewModel).x(arguments.getInt("resourceType", 0));
        initRefresh();
        ua.c.b(getActivity(), R.drawable.ic_is_loading, ((FragmentHomeContentMultipleListBinding) ((BaseFragment) this).binding).b, true);
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((HomeContentMultipleListViewModel) ((BaseFragment) this).viewModel).i.observe(this, new k(this));
        ((HomeContentMultipleListViewModel) ((BaseFragment) this).viewModel).k.observe(this, new l(this));
        ((HomeContentMultipleListViewModel) ((BaseFragment) this).viewModel).j.observe(this, new m(this));
        ((HomeContentMultipleListViewModel) ((BaseFragment) this).viewModel).l.observe(this, new n(this));
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        if (this.adapter != null) {
            this.adapter = null;
        }
        if (this.handler != null) {
            this.handler = null;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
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
