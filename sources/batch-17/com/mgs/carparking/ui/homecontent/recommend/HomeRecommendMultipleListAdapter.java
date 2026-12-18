package com.mgs.carparking.ui.homecontent.recommend;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.AppApplication;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.BannerView;
import da.b;
import da.q;
import java.util.ArrayList;
import java.util.List;
import me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter;
import mj.e;
import p9.g0;
import p9.k0;
import p9.l;
import p9.m;
import p9.m0;
import p9.p;
import p9.q0;
import p9.s;
import p9.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class HomeRecommendMultipleListAdapter<T extends e> extends BindingRecyclerViewAdapter<T> {
    public Context r;
    public Activity s;

    public class a implements BannerView.c {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ m0 b;

        public a(boolean z, m0 m0Var) {
            this.a = z;
            this.b = m0Var;
        }

        public void a(int i, BannerView.Banner banner) {
            if (i > 0 && this.a) {
                i--;
            }
            if (((BlockListEntry) this.b.c.get(i)).getJump_type() != 1) {
                q.a(HomeRecommendMultipleListAdapter.this.r, ((BlockListEntry) this.b.c.get(i)).getJump_type(), ((BlockListEntry) this.b.c.get(i)).getJump_url(), ((BlockListEntry) this.b.c.get(i)).getContent());
                return;
            }
            RecommandVideosEntity vod_info = ((BlockListEntry) this.b.c.get(i)).getVod_info();
            vod_info.setModule_id(this.b.e);
            this.b.d.setValue(vod_info);
            this.b.g.b();
        }
    }

    public HomeRecommendMultipleListAdapter(Context context, Activity activity) {
        this.r = context;
        this.s = activity;
    }

    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public void f(ViewDataBinding viewDataBinding, int i, int i2, int i3, T t) {
        super.f(viewDataBinding, i, i2, i3, t);
        Object objA = t.a();
        if ("TYPE_HOME_VIDEO_SLIDE".equals(objA)) {
            if (t instanceof m0) {
                StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
                layoutParams.setFullSpan(true);
                viewDataBinding.getRoot().setLayoutParams(layoutParams);
                m0 m0Var = (m0) t;
                BannerView bannerView = (BannerView) viewDataBinding.getRoot().findViewById(R.id.home_banner);
                ArrayList arrayList = new ArrayList();
                List list = m0Var.c;
                if (list != null && list.size() > 0) {
                    boolean z = false;
                    arrayList.add(new BannerView.Banner(null, null, null, ((BlockListEntry) m0Var.c.get(0)).getBanner_pic(), "", ((BlockListEntry) m0Var.c.get(0)).getContent(), true, true));
                    if (!m0Var.f && AppApplication.adInfoEntry.getAd_position_2() != null && AppApplication.adInfoEntry.getAd_position_2().size() > 0) {
                        b.h(this.s, null, arrayList, AppApplication.adInfoEntry.getAd_position_2());
                        z = true;
                    }
                    if (m0Var.c.size() > 1) {
                        for (int i4 = 1; i4 < m0Var.c.size(); i4++) {
                            arrayList.add(new BannerView.Banner(null, null, null, ((BlockListEntry) m0Var.c.get(i4)).getBanner_pic(), "", ((BlockListEntry) m0Var.c.get(i4)).getContent(), true, true));
                        }
                    }
                    bannerView.h(arrayList, new a(z, m0Var));
                    return;
                }
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_HOT".equals(objA)) {
            if (t instanceof u) {
                StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
                layoutParams2.setFullSpan(true);
                viewDataBinding.getRoot().setLayoutParams(layoutParams2);
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_NEW".equals(objA)) {
            if (t instanceof k0) {
                StaggeredGridLayoutManager.LayoutParams layoutParams3 = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
                layoutParams3.setFullSpan(true);
                viewDataBinding.getRoot().setLayoutParams(layoutParams3);
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_ADS".equals(objA)) {
            if (t instanceof k0) {
                StaggeredGridLayoutManager.LayoutParams layoutParams4 = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
                layoutParams4.setFullSpan(true);
                viewDataBinding.getRoot().setLayoutParams(layoutParams4);
                FrameLayout frameLayout = (FrameLayout) viewDataBinding.getRoot().findViewById(R.id.layout_adView);
                if (AppApplication.adInfoEntry.getAd_position_15() != null && AppApplication.adInfoEntry.getAd_position_15().size() > 0 && AppApplication.adInfoEntry.getAd_position_15() != null && AppApplication.adInfoEntry.getAd_position_15().size() > 0) {
                    b.n(this.s, frameLayout, AppApplication.adInfoEntry.getAd_position_15());
                    return;
                }
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_HISTORY".equals(objA)) {
            if (t instanceof p) {
                StaggeredGridLayoutManager.LayoutParams layoutParams5 = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
                layoutParams5.setFullSpan(true);
                viewDataBinding.getRoot().setLayoutParams(layoutParams5);
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_MULTIPLE".equals(objA)) {
            if (t instanceof g0) {
                StaggeredGridLayoutManager.LayoutParams layoutParams6 = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
                layoutParams6.setFullSpan(true);
                viewDataBinding.getRoot().setLayoutParams(layoutParams6);
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_GUSSLIKE_TITLE".equals(objA)) {
            if (t instanceof m) {
                StaggeredGridLayoutManager.LayoutParams layoutParams7 = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
                layoutParams7.setFullSpan(true);
                viewDataBinding.getRoot().setLayoutParams(layoutParams7);
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_GUSSLIKE_HORIZATION".equals(objA)) {
            if (t instanceof s) {
                StaggeredGridLayoutManager.LayoutParams layoutParams8 = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
                layoutParams8.setFullSpan(true);
                viewDataBinding.getRoot().setLayoutParams(layoutParams8);
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_GUSSLIKE".equals(objA)) {
            if (t instanceof l) {
                viewDataBinding.getRoot().setLayoutParams((StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams());
                return;
            }
            return;
        }
        if ("TYPE_HOME_VIDEO_SPECIAL_LIST".equals(objA) && (t instanceof q0)) {
            StaggeredGridLayoutManager.LayoutParams layoutParams9 = (StaggeredGridLayoutManager.LayoutParams) viewDataBinding.getRoot().getLayoutParams();
            layoutParams9.setFullSpan(true);
            viewDataBinding.getRoot().setLayoutParams(layoutParams9);
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        super.onBindViewHolder(viewHolder, i, list);
    }
}
