package com.mgs.carparking.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentTransaction;
import java.util.Iterator;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseFragment;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PagerAdapter extends FragmentPagerAdapter {
    public Fragment h;
    public List<BaseFragment> i;
    public List<String> j;

    public void a() {
        FragmentTransaction fragmentTransactionBeginTransaction = this.h.getChildFragmentManager().beginTransaction();
        if (this.i.size() > 0) {
            Iterator<BaseFragment> it = this.i.iterator();
            while (it.hasNext()) {
                fragmentTransactionBeginTransaction.remove(it.next());
            }
            fragmentTransactionBeginTransaction.commitNow();
            this.i.clear();
            this.j.clear();
            notifyDataSetChanged();
        }
    }

    public void b(List<BaseFragment> list) {
        this.i = list;
    }

    public void c(List<String> list) {
        this.j = list;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (i < this.i.size()) {
            this.h.getChildFragmentManager().beginTransaction().hide(this.i.get(i)).commitAllowingStateLoss();
        }
    }

    public int getCount() {
        return this.j.size();
    }

    public Fragment getItem(int i) {
        return this.i.get(i);
    }

    public CharSequence getPageTitle(int i) {
        return this.j.get(i);
    }

    public PagerAdapter(FragmentManager fragmentManager, Fragment fragment) {
        super(fragmentManager);
        this.h = fragment;
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i);
        this.h.getChildFragmentManager().beginTransaction().show(fragment).commitAllowingStateLoss();
        return fragment;
    }
}
