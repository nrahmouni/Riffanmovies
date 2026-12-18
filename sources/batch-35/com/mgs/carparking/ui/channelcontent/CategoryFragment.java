package com.mgs.carparking.ui.channelcontent;

import ak.n;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import com.mgs.carparking.adapter.PagerAdapter;
import com.mgs.carparking.databinding.FragmentCategoryBinding;
import com.mgs.carparking.model.CATEGORYVIEWMODEL;
import com.mgs.carparking.ui.channelcontent.lookcategory.LookChannelFragment;
import com.vungle.mediation.R;
import java.util.ArrayList;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class CategoryFragment extends BaseFragment<FragmentCategoryBinding, CATEGORYVIEWMODEL> implements va.a {
    private PagerAdapter pagerAdapter;
    private ArrayList<BaseFragment> fragmentList = new ArrayList<>();
    private ArrayList<String> titleList = new ArrayList<>();

    public class a implements TabLayout.OnTabSelectedListener {
        public void onTabReselected(TabLayout.Tab tab) {
        }

        public a() {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            ((FragmentCategoryBinding) ((BaseFragment) CategoryFragment.this).binding).c.setCurrentItem(tab.getPosition());
            View customView = tab.getCustomView();
            if (customView == null || !(customView instanceof TextView)) {
                return;
            }
            TextView textView = (TextView) customView;
            textView.setTextSize(19.0f);
            textView.setTextColor(ContextCompat.getColor(CategoryFragment.this.getActivity(), R.color.color_home_top_tab_selector));
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            View customView = tab.getCustomView();
            if (customView != null && (customView instanceof TextView)) {
                TextView textView = (TextView) customView;
                textView.setTextSize(19.0f);
                textView.setTextColor(ContextCompat.getColor(CategoryFragment.this.getActivity(), R.color.color_home_top_tab_unselector));
            }
        }
    }

    public BaseFragment getFragment() {
        return this;
    }

    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_category;
    }

    public int initVariableId() {
        return 7;
    }

    public void onMenuItemClick() {
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public CATEGORYVIEWMODEL m3initViewModel() {
        return new CATEGORYVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    private View getTabView(int i) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.layout_tab, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tab_item_textview);
        if (i == 0) {
            textView.setText(this.titleList.get(i));
            textView.setTextSize(19.0f);
            textView.setTypeface(Typeface.defaultFromStyle(1));
            textView.setTextColor(getResources().getColor(R.color.color_home_top_tab_selector));
        } else {
            textView.setText(this.titleList.get(i));
            textView.setTextSize(19.0f);
            textView.setTypeface(Typeface.defaultFromStyle(1));
            textView.setTextColor(getResources().getColor(R.color.color_home_top_tab_unselector));
        }
        return viewInflate;
    }

    public void initData() {
        super.initData();
        this.titleList.add(getString(R.string.text_tab_classi));
        this.fragmentList.add(LookChannelFragment.newInstance(0));
        ((FragmentCategoryBinding) ((BaseFragment) this).binding).a.setTabMode(1);
        this.pagerAdapter = new PagerAdapter(getChildFragmentManager(), this);
        ViewDataBinding viewDataBinding = ((BaseFragment) this).binding;
        ((FragmentCategoryBinding) viewDataBinding).a.setupWithViewPager(((FragmentCategoryBinding) viewDataBinding).c);
        this.pagerAdapter.b(this.fragmentList);
        this.pagerAdapter.c(this.titleList);
        ((FragmentCategoryBinding) ((BaseFragment) this).binding).c.setAdapter(this.pagerAdapter);
        for (int i = 0; i < this.titleList.size(); i++) {
            TabLayout.Tab tabAt = ((FragmentCategoryBinding) ((BaseFragment) this).binding).a.getTabAt(i);
            if (tabAt != null) {
                tabAt.setCustomView(getTabView(i));
            }
        }
        ((FragmentCategoryBinding) ((BaseFragment) this).binding).a.addOnTabSelectedListener(new a());
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(getActivity());
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            n.a(getActivity());
        }
    }
}
