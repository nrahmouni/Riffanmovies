package com.mgs.carparking.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseFragment;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class PagerAdapter1 extends FragmentPagerAdapter {
    public List<BaseFragment> h;
    public List<String> i;
    public FragmentManager j;

    public void a(List<BaseFragment> list) {
        this.h = list;
    }

    public void b(List<String> list) {
        this.i = list;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        this.j.beginTransaction().hide(this.h.get(i)).commit();
    }

    public int getCount() {
        return this.i.size();
    }

    public Fragment getItem(int i) {
        return this.h.get(i);
    }

    public CharSequence getPageTitle(int i) {
        return this.i.get(i);
    }

    public PagerAdapter1(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.j = fragmentManager;
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i);
        this.j.beginTransaction().show(fragment).commit();
        return fragment;
    }
}
