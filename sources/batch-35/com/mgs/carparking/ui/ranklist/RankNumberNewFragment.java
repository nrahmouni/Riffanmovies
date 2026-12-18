package com.mgs.carparking.ui.ranklist;

import aa.m;
import aa.n;
import aa.o;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bumptech.glide.Glide;
import com.google.android.material.tabs.TabLayout;
import com.mgs.carparking.adapter.PagerAdapter;
import com.mgs.carparking.databinding.FragmentRankNewBinding;
import com.mgs.carparking.netbean.SpecialList;
import com.mgs.carparking.netbean.TopicPidList;
import com.vungle.mediation.R;
import j9.w;
import java.util.ArrayList;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class RankNumberNewFragment extends BaseFragment<FragmentRankNewBinding, RankNumberNewViewModel> implements va.a {
    private RankTopicListAdapter adapter;
    private PagerAdapter pagerAdapter;
    private ArrayList<BaseFragment> fragmentList = new ArrayList<>();
    private ArrayList<String> titleList = new ArrayList<>();
    private int mPid = 0;

    public class a implements TabLayout.OnTabSelectedListener {
        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }

        public a() {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            RankContentListFragment rankContentListFragment = (RankContentListFragment) RankNumberNewFragment.this.getChildFragmentManager().findFragmentByTag("android:switcher:" + ((FragmentRankNewBinding) ((BaseFragment) RankNumberNewFragment.this).binding).g.getId() + ":" + tab.getPosition());
            if (rankContentListFragment != null) {
                rankContentListFragment.refreshPid(RankNumberNewFragment.this.mPid);
            }
        }
    }

    public class b implements RankTopicListAdapter.c {
        public b() {
        }

        @Override // com.mgs.carparking.ui.ranklist.RankTopicListAdapter.c
        public void a(List<TopicPidList> list, int i) {
            if (!list.get(i).isSelector()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    list.get(i2).setSelector(false);
                }
                list.get(i).setSelector(true);
                RankNumberNewFragment.this.adapter.notifyDataSetChanged();
                RankContentListFragment rankContentListFragment = (RankContentListFragment) RankNumberNewFragment.this.getChildFragmentManager().findFragmentByTag("android:switcher:" + ((FragmentRankNewBinding) ((BaseFragment) RankNumberNewFragment.this).binding).g.getId() + ":" + ((FragmentRankNewBinding) ((BaseFragment) RankNumberNewFragment.this).binding).g.getCurrentItem());
                if (rankContentListFragment != null) {
                    rankContentListFragment.setPid(list.get(i).getPid());
                }
                RankNumberNewFragment.this.mPid = list.get(i).getPid();
            }
        }
    }

    public BaseFragment getFragment() {
        return this;
    }

    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_rank_new;
    }

    public int initVariableId() {
        return 7;
    }

    public void onMenuItemClick() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(w wVar) throws Exception {
        PagerAdapter pagerAdapter = this.pagerAdapter;
        if (pagerAdapter != null) {
            pagerAdapter.a();
        }
        ((FragmentRankNewBinding) ((BaseFragment) this).binding).c.removeAllTabs();
        ((FragmentRankNewBinding) ((BaseFragment) this).binding).g.removeAllViews();
        ((RankNumberNewViewModel) ((BaseFragment) this).viewModel).o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(List list) {
        this.fragmentList.clear();
        this.titleList.clear();
        for (int i = 0; i < list.size(); i++) {
            ViewDataBinding viewDataBinding = ((BaseFragment) this).binding;
            ((FragmentRankNewBinding) viewDataBinding).c.addTab(((FragmentRankNewBinding) viewDataBinding).c.newTab().setText(((SpecialList) list.get(i)).getName()));
            this.titleList.add(((SpecialList) list.get(i)).getName());
            this.fragmentList.add(RankContentListFragment.newInstance(0, ((SpecialList) list.get(i)).getId()));
        }
        ((FragmentRankNewBinding) ((BaseFragment) this).binding).c.setTabMode(0);
        ((FragmentRankNewBinding) ((BaseFragment) this).binding).d.setVisibility(0);
        this.pagerAdapter = new PagerAdapter(getChildFragmentManager(), this);
        ViewDataBinding viewDataBinding2 = ((BaseFragment) this).binding;
        ((FragmentRankNewBinding) viewDataBinding2).c.setupWithViewPager(((FragmentRankNewBinding) viewDataBinding2).g);
        this.pagerAdapter.b(this.fragmentList);
        this.pagerAdapter.c(this.titleList);
        ((FragmentRankNewBinding) ((BaseFragment) this).binding).g.setAdapter(this.pagerAdapter);
        ((FragmentRankNewBinding) ((BaseFragment) this).binding).c.addOnTabSelectedListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(List list) {
        if (list == null) {
            ((FragmentRankNewBinding) ((BaseFragment) this).binding).b.setVisibility(8);
            return;
        }
        ((TopicPidList) list.get(0)).setSelector(true);
        ((FragmentRankNewBinding) ((BaseFragment) this).binding).b.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        RankTopicListAdapter rankTopicListAdapter = new RankTopicListAdapter(getActivity());
        this.adapter = rankTopicListAdapter;
        ((FragmentRankNewBinding) ((BaseFragment) this).binding).b.setAdapter(rankTopicListAdapter);
        this.adapter.g(new b());
        this.adapter.h(list);
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public RankNumberNewViewModel m4initViewModel() {
        return new RankNumberNewViewModel(BaseApplication.getInstance(), u8.a.a());
    }

    public void initData() {
        super.initData();
        Glide.with(this).load(Integer.valueOf(R.drawable.ic_is_loading)).into(((FragmentRankNewBinding) ((BaseFragment) this).binding).a);
        ((RankNumberNewViewModel) ((BaseFragment) this).viewModel).o();
    }

    public void initViewObservable() {
        super.initViewObservable();
        super.initViewObservable();
        addSubscribe(nj.a.a().d(w.class).subscribe(new m(this)));
        ((RankNumberNewViewModel) ((BaseFragment) this).viewModel).e.observe(this, new n(this));
        ((RankNumberNewViewModel) ((BaseFragment) this).viewModel).f.observe(this, new o(this));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ak.n.a(getActivity());
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            ak.n.a(getActivity());
        }
    }
}
