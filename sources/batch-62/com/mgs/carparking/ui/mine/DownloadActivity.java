package com.mgs.carparking.ui.mine;

import ak.n;
import ak.r;
import android.os.Bundle;
import android.util.Log;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.mgs.carparking.adapter.PagerAdapter1;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityDownloadBinding;
import com.mgs.carparking.model.DOWNLOADVIEWMODEL;
import com.unity3d.ads.R;
import j9.x;
import java.util.ArrayList;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import v9.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class DownloadActivity extends BaseActivity<ActivityDownloadBinding, DOWNLOADVIEWMODEL> {
    public PagerAdapter1 f;
    public ArrayList<BaseFragment> g = new ArrayList<>();
    public ArrayList<String> h = new ArrayList<>();

    public class a implements ViewPager.OnPageChangeListener {
        public void onPageScrollStateChanged(int i2) {
        }

        public void onPageScrolled(int i2, float f, int i4) {
        }

        public a() {
        }

        public void onPageSelected(int i2) {
            Log.i("wangyi", "现在位置为：" + i2);
            if (i2 == 0) {
                ((DOWNLOADVIEWMODEL) ((BaseActivity) DownloadActivity.this).b).p.set(Boolean.TRUE);
                ((DOWNLOADVIEWMODEL) ((BaseActivity) DownloadActivity.this).b).q.set(Boolean.FALSE);
            } else {
                ((DOWNLOADVIEWMODEL) ((BaseActivity) DownloadActivity.this).b).p.set(Boolean.FALSE);
                ((DOWNLOADVIEWMODEL) ((BaseActivity) DownloadActivity.this).b).q.set(Boolean.TRUE);
            }
        }
    }

    public int initContentView(Bundle bundle) {
        return R.layout.activity_download;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public DOWNLOADVIEWMODEL m3initViewModel() {
        return new DOWNLOADVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(Void r4) {
        nj.a.a().b(new x(((ActivityDownloadBinding) ((BaseActivity) this).a).e.getCurrentItem(), ((DOWNLOADVIEWMODEL) ((BaseActivity) this).b).r));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(Void r4) {
        nj.a.a().b(new x(((ActivityDownloadBinding) ((BaseActivity) this).a).e.getCurrentItem(), ((DOWNLOADVIEWMODEL) ((BaseActivity) this).b).s));
    }

    public void initData() {
        super.initData();
        ViewDataBinding viewDataBinding = ((BaseActivity) this).a;
        ((ActivityDownloadBinding) viewDataBinding).d.addTab(((ActivityDownloadBinding) viewDataBinding).d.newTab().setText(r.a().getResources().getString(R.string.text_mine_download_is_download)));
        this.h.add(r.a().getResources().getString(R.string.text_mine_download_is_download));
        this.g.add(DownloadVideoActivity.newInstance(1));
        ViewDataBinding viewDataBinding2 = ((BaseActivity) this).a;
        ((ActivityDownloadBinding) viewDataBinding2).d.addTab(((ActivityDownloadBinding) viewDataBinding2).d.newTab().setText(r.a().getResources().getString(R.string.text_mine_download_complete_download)));
        this.h.add(r.a().getResources().getString(R.string.text_mine_download_complete_download));
        this.g.add(DownloadCompleteFragment.newInstance(2));
        ((ActivityDownloadBinding) ((BaseActivity) this).a).d.setTabMode(0);
        this.f = new PagerAdapter1(getSupportFragmentManager());
        ViewDataBinding viewDataBinding3 = ((BaseActivity) this).a;
        ((ActivityDownloadBinding) viewDataBinding3).d.setupWithViewPager(((ActivityDownloadBinding) viewDataBinding3).e);
        this.f.a(this.g);
        this.f.b(this.h);
        ((ActivityDownloadBinding) ((BaseActivity) this).a).e.setAdapter(this.f);
        ((ActivityDownloadBinding) ((BaseActivity) this).a).e.addOnPageChangeListener(new a());
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((DOWNLOADVIEWMODEL) ((BaseActivity) this).b).t.observe(this, new v9.a(this));
        ((DOWNLOADVIEWMODEL) ((BaseActivity) this).b).u.observe(this, new b(this));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }
}
