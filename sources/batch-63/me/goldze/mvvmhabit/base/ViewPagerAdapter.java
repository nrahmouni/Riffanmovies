package me.goldze.mvvmhabit.base;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ViewPagerAdapter extends FragmentPagerAdapter {
    public ArrayList<Fragment> h;

    public int getCount() {
        return this.h.size();
    }

    public Fragment getItem(int i) {
        return this.h.get(i);
    }
}
