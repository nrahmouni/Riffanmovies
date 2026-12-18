package com.mgs.carparking.ui.homecontent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.databinding.FragmentHomeContentListBinding;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import com.mgs.carparking.widgets.cardbanner.CardBanner;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lb.f;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import nb.e;
import nb.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class HomeContentListFragment extends BaseFragment<FragmentHomeContentListBinding, HomeContentListViewModel> {
    private n8.a bannerAdapter;
    public boolean mIsPrepare = false;
    public boolean mIsVisible = false;
    public boolean mIsFirstLoad = true;
    private List<RecommandVideosEntity> recommandVideosEntityList = new ArrayList();

    public class a implements g {
        public a() {
        }

        public void c(@NonNull f fVar) {
            ((HomeContentListViewModel) ((BaseFragment) HomeContentListFragment.this).viewModel).w(true);
        }
    }

    public class b implements e {
        public b() {
        }

        public void b(@NonNull f fVar) {
            ((HomeContentListViewModel) ((BaseFragment) HomeContentListFragment.this).viewModel).w(false);
        }
    }

    public class c implements CardBanner.e {
        public c() {
        }

        public void a(int i) {
            ((FragmentHomeContentListBinding) ((BaseFragment) HomeContentListFragment.this).binding).a.b(i % HomeContentListFragment.this.recommandVideosEntityList.size(), HomeContentListFragment.this.recommandVideosEntityList.size());
        }
    }

    public class d implements CardBanner.d {
        public d() {
        }

        public void a(int i) {
            Bundle bundle = new Bundle();
            bundle.putInt("id", ((RecommandVideosEntity) HomeContentListFragment.this.recommandVideosEntityList.get(i)).getId());
            HomeContentListFragment.this.startActivity(VideoPlayDetailActivity.class, bundle);
        }
    }

    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_home_content_list;
    }

    public int initVariableId() {
        return 7;
    }

    private void initRefresh() {
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).e.H(true);
        ClassicsHeader classicsHeader = new ClassicsHeader(getActivity());
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).e.I(true);
        classicsHeader.u(12.0f);
        new ClassicsFooter(getActivity()).u(12.0f);
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).e.L(new a());
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).e.K(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(List list) {
        this.recommandVideosEntityList.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.recommandVideosEntityList.add((RecommandVideosEntity) it.next());
        }
        n8.a aVar = new n8.a(getActivity(), this.recommandVideosEntityList);
        this.bannerAdapter = aVar;
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).c.m(aVar);
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).c.o();
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).a.b(0, this.recommandVideosEntityList.size());
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).c.setScrollToPosition(new c());
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).c.setOnItemClickListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(Void r1) {
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).e.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(Void r1) {
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).e.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$3(Void r1) {
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).e.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$4(RecommandVideosEntity recommandVideosEntity) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", recommandVideosEntity.getId());
        startActivity(VideoPlayDetailActivity.class, bundle);
    }

    private void lazyLoad() {
        if (this.mIsPrepare && this.mIsVisible && this.mIsFirstLoad) {
            loadData();
            this.mIsFirstLoad = false;
        }
    }

    private void loadData() {
        ((HomeContentListViewModel) ((BaseFragment) this).viewModel).x();
        ((HomeContentListViewModel) ((BaseFragment) this).viewModel).w(false);
    }

    public static HomeContentListFragment newInstance(int i) {
        HomeContentListFragment homeContentListFragment = new HomeContentListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("resourceType", i);
        homeContentListFragment.setArguments(bundle);
        return homeContentListFragment;
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public HomeContentListViewModel m1initViewModel() {
        return new HomeContentListViewModel(BaseApplication.getInstance(), u8.a.a());
    }

    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        ((HomeContentListViewModel) ((BaseFragment) this).viewModel).y(arguments.getInt("resourceType", 0));
        initRefresh();
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((HomeContentListViewModel) ((BaseFragment) this).viewModel).j.observe(this, new n9.a(this));
        ((HomeContentListViewModel) ((BaseFragment) this).viewModel).k.observe(this, new n9.b(this));
        ((HomeContentListViewModel) ((BaseFragment) this).viewModel).m.observe(this, new n9.c(this));
        ((HomeContentListViewModel) ((BaseFragment) this).viewModel).l.observe(this, new n9.d(this));
        ((HomeContentListViewModel) ((BaseFragment) this).viewModel).n.observe(this, new n9.e(this));
    }

    public void onDestroy() {
        super.onDestroy();
        ((FragmentHomeContentListBinding) ((BaseFragment) this).binding).c.p();
        if (this.bannerAdapter != null) {
            this.bannerAdapter = null;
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
