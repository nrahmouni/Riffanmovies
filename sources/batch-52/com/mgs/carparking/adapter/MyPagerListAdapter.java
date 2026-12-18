package com.mgs.carparking.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentTransaction;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseFragment;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MyPagerListAdapter extends FragmentPagerAdapter {
    public List<BaseFragment> h;
    public List<String> i;
    public FragmentManager j;
    public FragmentTransaction k;

    public static String makeFragmentName(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }

    public void a(ViewGroup viewGroup) {
        if (this.k == null) {
            this.k = this.j.beginTransaction();
        }
        for (int i = 0; i < this.h.size(); i++) {
            Fragment fragmentFindFragmentByTag = this.j.findFragmentByTag(makeFragmentName(viewGroup.getId(), getItemId(i)));
            if (fragmentFindFragmentByTag != null) {
                this.k.remove(fragmentFindFragmentByTag);
            }
        }
        this.k.commitNowAllowingStateLoss();
    }

    public void b(List<BaseFragment> list) {
        this.h = list;
    }

    public void c(List<String> list) {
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

    public MyPagerListAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.j = fragmentManager;
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i);
        this.j.beginTransaction().show(fragment).commit();
        return fragment;
    }
}
