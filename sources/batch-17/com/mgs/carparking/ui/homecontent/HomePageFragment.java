package com.mgs.carparking.ui.homecontent;

import ak.n;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.esmoviecine.movie_es.R;
import com.google.android.material.tabs.TabLayout;
import com.mgs.carparking.adapter.PagerAdapter;
import com.mgs.carparking.databinding.FragmentHomeBinding;
import com.mgs.carparking.netbean.HomeTitleEntry;
import com.mgs.carparking.netbean.HotNewSearchEntry;
import com.mgs.carparking.ui.channelcontent.ChannelFragment;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListFragment;
import da.g;
import da.l0;
import j9.r;
import j9.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import n9.p;
import n9.q;
import n9.s;
import n9.t;
import ua.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class HomePageFragment extends BaseFragment<FragmentHomeBinding, HomePageViewModel> implements va.a {
    private PagerAdapter pagerAdapter;
    private RelativeLayout.LayoutParams params;
    private List<HotNewSearchEntry> searchEntryList;
    private ArrayList<BaseFragment> fragmentList = new ArrayList<>();
    private ArrayList<String> titleList = new ArrayList<>();
    private int showOnce = 0;
    private int position = 0;
    private List<HomeTitleEntry> titleOperateList = new ArrayList();

    public class a implements TabLayout.OnTabSelectedListener {
        public void onTabReselected(TabLayout.Tab tab) {
        }

        public a() {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            ((FragmentHomeBinding) ((BaseFragment) HomePageFragment.this).binding).l.setCurrentItem(tab.getPosition());
            View customView = tab.getCustomView();
            if (customView == null || !(customView instanceof TextView)) {
                return;
            }
            TextView textView = (TextView) customView;
            textView.setTextSize(17.0f);
            textView.setTypeface(Typeface.defaultFromStyle(1));
            textView.setTextColor(ContextCompat.getColor(HomePageFragment.this.getActivity(), R.color.color_home_top_tab_selector));
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            View customView = tab.getCustomView();
            if (customView != null && (customView instanceof TextView)) {
                TextView textView = (TextView) customView;
                textView.setTextSize(17.0f);
                textView.setTypeface(Typeface.defaultFromStyle(0));
                textView.setTextColor(ContextCompat.getColor(HomePageFragment.this.getActivity(), R.color.color_home_top_tab_unselector));
            }
        }
    }

    public class b implements ViewPager.OnPageChangeListener {
        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public b() {
        }

        public void onPageSelected(int i) {
            HomePageFragment.this.position = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$3(r rVar) throws Exception {
        for (int i = 0; i < this.titleOperateList.size(); i++) {
            if (this.titleOperateList.get(i).getId() == rVar.getType()) {
                ((FragmentHomeBinding) ((BaseFragment) this).binding).l.setCurrentItem(i);
            }
        }
    }

    public BaseFragment getFragment() {
        return this;
    }

    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_home;
    }

    public int initVariableId() {
        return 7;
    }

    public void onMenuItemClick() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(List list) {
        if (this.searchEntryList.size() != 0 || list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((HotNewSearchEntry) it.next()).getName());
        }
        ((FragmentHomeBinding) ((BaseFragment) this).binding).f.setList(arrayList);
        ((FragmentHomeBinding) ((BaseFragment) this).binding).f.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(List list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.titleOperateList = list;
        initTitle(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$2(Void r3) {
        if (this.titleOperateList.size() > 0) {
            Bundle bundle = new Bundle();
            bundle.putInt("video_type", this.titleOperateList.get(this.position).getVod_type_id());
            startActivity(ChannelFragment.class, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$4(w wVar) throws Exception {
        PagerAdapter pagerAdapter = this.pagerAdapter;
        if (pagerAdapter != null) {
            pagerAdapter.a();
        }
        ((FragmentHomeBinding) ((BaseFragment) this).binding).i.removeAllTabs();
        ((FragmentHomeBinding) ((BaseFragment) this).binding).l.removeAllViews();
        ((HomePageViewModel) ((BaseFragment) this).viewModel).E();
    }

    public void initTitle(List<HomeTitleEntry> list) {
        this.fragmentList.clear();
        this.titleList.clear();
        for (int i = 0; i < list.size(); i++) {
            if (i == 0 && list.get(i).getVod_type_id() == 0) {
                this.titleList.add(list.get(i).getChannel_name());
                this.fragmentList.add(HomeRecommendMultipleListFragment.newInstance(list.get(i).getId()));
            } else {
                this.titleList.add(list.get(i).getChannel_name());
                this.fragmentList.add(HomeContentMultipleListFragment.newInstance(list.get(i).getId()));
            }
        }
        ((FragmentHomeBinding) ((BaseFragment) this).binding).i.setTabMode(0);
        this.pagerAdapter = new PagerAdapter(getChildFragmentManager(), this);
        ViewDataBinding viewDataBinding = ((BaseFragment) this).binding;
        ((FragmentHomeBinding) viewDataBinding).i.setupWithViewPager(((FragmentHomeBinding) viewDataBinding).l);
        this.pagerAdapter.b(this.fragmentList);
        this.pagerAdapter.c(this.titleList);
        ((FragmentHomeBinding) ((BaseFragment) this).binding).l.setAdapter(this.pagerAdapter);
        for (int i2 = 0; i2 < this.titleList.size(); i2++) {
            TabLayout.Tab tabAt = ((FragmentHomeBinding) ((BaseFragment) this).binding).i.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setCustomView(getTabView(i2));
            }
        }
        this.params = (RelativeLayout.LayoutParams) ((FragmentHomeBinding) ((BaseFragment) this).binding).g.getLayoutParams();
        getActivity().getWindowManager().getDefaultDisplay();
        ((FragmentHomeBinding) ((BaseFragment) this).binding).i.addOnTabSelectedListener(new a());
        ((FragmentHomeBinding) ((BaseFragment) this).binding).l.addOnPageChangeListener(new b());
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public HomePageViewModel m882initViewModel() {
        return new HomePageViewModel(BaseApplication.getInstance(), u8.a.a());
    }

    private View getTabView(int i) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.layout_tab, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tab_item_textview);
        if (i == 0) {
            textView.setText(this.titleList.get(i));
            textView.setTextSize(21.0f);
            textView.setTypeface(Typeface.defaultFromStyle(1));
            textView.setTextColor(getResources().getColor(R.color.color_home_top_tab_selector));
        } else {
            textView.setText(this.titleList.get(i));
            textView.setTextSize(17.0f);
            ((TextView) viewInflate).setTypeface(Typeface.defaultFromStyle(0));
            textView.setTextColor(getResources().getColor(R.color.color_home_top_tab_unselector));
        }
        return viewInflate;
    }

    public void initData() {
        super.initData();
        c.b(getActivity(), R.drawable.ic_is_loading, ((FragmentHomeBinding) ((BaseFragment) this).binding).a, true);
        List<HotNewSearchEntry> listD = g.d("CACHE_HOT_SEARCH", HotNewSearchEntry.class);
        this.searchEntryList = listD;
        if (listD != null && listD.size() > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator<HotNewSearchEntry> it = this.searchEntryList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getName());
            }
            ((FragmentHomeBinding) ((BaseFragment) this).binding).f.setList(arrayList);
            ((FragmentHomeBinding) ((BaseFragment) this).binding).f.t();
        }
        ((HomePageViewModel) ((BaseFragment) this).viewModel).E();
        ((HomePageViewModel) ((BaseFragment) this).viewModel).G();
        ((HomePageViewModel) ((BaseFragment) this).viewModel).H();
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((HomePageViewModel) ((BaseFragment) this).viewModel).i.observe(this, new p(this));
        ((HomePageViewModel) ((BaseFragment) this).viewModel).h.observe(this, new q(this));
        ((HomePageViewModel) ((BaseFragment) this).viewModel).j.observe(this, new n9.r(this));
        addSubscribe(nj.a.a().d(r.class).subscribe(new s(this)));
        addSubscribe(nj.a.a().d(w.class).subscribe(new t(this)));
    }

    public void onDestroy() {
        super.onDestroy();
        ((FragmentHomeBinding) ((BaseFragment) this).binding).f.u();
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (l0.K() == 0 && !z) {
            this.showOnce++;
        }
        if (!z) {
            n.a(getActivity());
        }
    }

    public void onResume() {
        super.onResume();
    }
}
