package com.mgs.carparking.ui.homecontent;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.BannerView;
import com.mgs.carparking.widgets.viewpager.GalleryAdapter;
import com.mgs.carparking.widgets.viewpager.MyGallyPageTransformer;
import com.mgs.carparking.widgets.viewpager.MyOnPageChangeListener;
import da.q;
import java.util.ArrayList;
import java.util.List;
import me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter;
import mj.e;
import n9.c1;
import n9.k0;
import n9.m0;
import p9.q0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class HomeContentMultipleListAdapter<T extends e> extends BindingRecyclerViewAdapter<T> {
    public Context r;
    public Activity s;

    public class a implements BannerView.c {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ c1 b;

        public a(boolean z, c1 c1Var) {
            this.a = z;
            this.b = c1Var;
        }

        @Override // com.mgs.carparking.widgets.BannerView.c
        public void a(int i, BannerView.Banner banner) {
            if (i > 0 && this.a) {
                i--;
            }
            if (((BlockListEntry) this.b.c.get(i)).getJump_type() != 1) {
                q.a(HomeContentMultipleListAdapter.this.r, ((BlockListEntry) this.b.c.get(i)).getJump_type(), ((BlockListEntry) this.b.c.get(i)).getJump_url(), ((BlockListEntry) this.b.c.get(i)).getContent());
                return;
            }
            ((BlockListEntry) this.b.c.get(i)).getVod_info().setModule_id(this.b.e);
            c1 c1Var = this.b;
            c1Var.d.setValue(((BlockListEntry) c1Var.c.get(i)).getVod_info());
            this.b.g.b();
        }
    }

    public class b implements GalleryAdapter.b {
        public final /* synthetic */ k0 a;

        public b(k0 k0Var) {
            this.a = k0Var;
        }

        @Override // com.mgs.carparking.widgets.viewpager.GalleryAdapter.b
        public void a(int i) {
            k0 k0Var = this.a;
            k0Var.d.setValue((RecommandVideosEntity) k0Var.c.getVideoList().get(i));
            this.a.f.b();
        }
    }

    public HomeContentMultipleListAdapter(Context context, Activity activity) {
        this.r = context;
        this.s = activity;
    }

    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public void f(ViewDataBinding viewDataBinding, int i, int i2, int i3, T t) {
        super.f(viewDataBinding, i, i2, i3, t);
        Object objA = t.a();
        boolean z = false;
        if ("TYPE_HOME_VIDEO_SLIDE".equals(objA)) {
            if (t instanceof c1) {
                c1 c1Var = (c1) t;
                BannerView bannerView = (BannerView) viewDataBinding.getRoot().findViewById(R.id.home_banner);
                ArrayList<BannerView.Banner> arrayList = new ArrayList<>();
                List list = c1Var.c;
                if (list != null && list.size() > 0) {
                    arrayList.add(new BannerView.Banner(null, null, null, ((BlockListEntry) c1Var.c.get(0)).getBanner_pic(), "", ((BlockListEntry) c1Var.c.get(0)).getContent(), true, true));
                    if (!c1Var.f && AppApplication.adInfoEntry.getAd_position_2() != null && AppApplication.adInfoEntry.getAd_position_2().size() > 0) {
                        da.b.h(this.s, null, arrayList, AppApplication.adInfoEntry.getAd_position_2());
                        z = true;
                    }
                    if (c1Var.c.size() > 1) {
                        for (int i5 = 1; i5 < c1Var.c.size(); i5++) {
                            arrayList.add(new BannerView.Banner(null, null, null, ((BlockListEntry) c1Var.c.get(i5)).getBanner_pic(), "", ((BlockListEntry) c1Var.c.get(i5)).getContent(), true, true));
                        }
                    }
                    bannerView.h(arrayList, new a(z, c1Var));
                    return;
                }
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_GALLERY".equals(objA)) {
            if (t instanceof k0) {
                k0 k0Var = (k0) t;
                ViewPager viewPager = (ViewPager) viewDataBinding.getRoot().findViewById(R.id.viewPager);
                viewPager.setPageTransformer(true, new MyGallyPageTransformer());
                GalleryAdapter galleryAdapter = new GalleryAdapter(this.r, k0Var.c.getVideoList());
                viewPager.setAdapter(galleryAdapter);
                viewPager.setOffscreenPageLimit(5);
                viewPager.setPageMargin(2);
                viewPager.addOnPageChangeListener(new MyOnPageChangeListener(viewPager));
                if (k0Var.c.getVideoList().size() > 2) {
                    viewPager.setCurrentItem(1);
                } else {
                    viewPager.setCurrentItem(0);
                }
                galleryAdapter.a(new b(k0Var));
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_ADS".equals(objA)) {
            if (t instanceof m0) {
                FrameLayout frameLayout = (FrameLayout) viewDataBinding.getRoot().findViewById(R.id.layout_adView);
                if (AppApplication.adInfoEntry.getAd_position_15() != null && AppApplication.adInfoEntry.getAd_position_15().size() > 0 && AppApplication.adInfoEntry.getAd_position_15() != null && AppApplication.adInfoEntry.getAd_position_15().size() > 0) {
                    da.b.n(this.s, frameLayout, AppApplication.adInfoEntry.getAd_position_15());
                    return;
                }
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_SPECIAL_LIST".equals(objA) && (t instanceof q0)) {
            StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
            layoutParams.setFullSpan(true);
            viewDataBinding.getRoot().setLayoutParams(layoutParams);
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        super.onBindViewHolder(viewHolder, i, list);
    }
}
