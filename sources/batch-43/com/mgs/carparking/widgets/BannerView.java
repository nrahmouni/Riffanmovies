package com.mgs.carparking.widgets;

import ak.o;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.mgs.carparking.util.DotView;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class BannerView extends RelativeLayout implements ViewPager.OnPageChangeListener {
    public ViewPager a;
    public DotView b;
    public ArrayList<Banner> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f74d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f75e;
    public c f;
    public View[] g;
    public Handler h;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            BannerView.this.a.setCurrentItem((BannerView.this.f75e + 1) % BannerView.this.c.size(), true);
        }
    }

    public class b extends PagerAdapter {

        public class a implements View.OnClickListener {
            public final /* synthetic */ int a;
            public final /* synthetic */ Banner b;

            public a(int i, Banner banner) {
                this.a = i;
                this.b = banner;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BannerView.this.f.a(this.a, this.b);
            }
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public b() {
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        public int getCount() {
            return BannerView.this.c.size();
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            int size = i % BannerView.this.c.size();
            View viewInflate = LayoutInflater.from(BannerView.this.getContext()).inflate(R.layout.viewpaper_item, (ViewGroup) null);
            Banner banner = (Banner) BannerView.this.c.get(size);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ivImage);
            TextView textView = (TextView) viewInflate.findViewById(R.id.tvTitle);
            FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.layout_adView);
            if (o.b(banner.url)) {
                frameLayout.setVisibility(0);
                textView.setVisibility(8);
                AdInfoDetailEntry adInfoDetailEntry = banner.entry;
                if (adInfoDetailEntry != null) {
                    fa.b bVar = banner.mMtgNativeAD;
                    if (bVar != null) {
                        BannerView.this.f(bVar, adInfoDetailEntry, frameLayout);
                    } else {
                        ea.b bVar2 = banner.infomationAD;
                        if (bVar2 != null) {
                            BannerView.this.g(bVar2, adInfoDetailEntry, frameLayout);
                        }
                    }
                }
            } else {
                frameLayout.setVisibility(8);
                textView.setVisibility(0);
                if (o.b(banner.url)) {
                    imageView.setImageResource(R.drawable.ic_video_default_horizontal);
                } else {
                    ua.c.c(BannerView.this.getContext(), banner.url, R.drawable.ic_video_default_horizontal, R.drawable.ic_video_default_horizontal, imageView, false);
                }
                if (o.b(banner.title)) {
                    textView.setVisibility(8);
                    textView.setText("");
                } else {
                    textView.setText(banner.title);
                    textView.setVisibility(0);
                }
                imageView.setOnClickListener(new a(size, banner));
            }
            viewGroup.addView(viewInflate);
            return viewInflate;
        }
    }

    public interface c {
        void a(int i, Banner banner);
    }

    public BannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new a();
        i();
    }

    public void f(fa.b bVar, AdInfoDetailEntry adInfoDetailEntry, FrameLayout frameLayout) {
        bVar.a(frameLayout, adInfoDetailEntry, 2);
    }

    public final void g(ea.b bVar, AdInfoDetailEntry adInfoDetailEntry, FrameLayout frameLayout) {
        bVar.b(frameLayout, adInfoDetailEntry, 2);
    }

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    public void h(ArrayList<Banner> arrayList, c cVar) {
        this.c = arrayList;
        this.f = cVar;
        this.g = new View[arrayList.size()];
        if (this.f74d == null) {
            this.f74d = new b();
        }
        this.a.setAdapter(this.f74d);
        this.a.setOffscreenPageLimit(arrayList.size());
        this.b.b(0, arrayList.size());
        if (arrayList.size() <= 1 || !arrayList.get(0).isAutoScroll) {
            return;
        }
        this.h.sendEmptyMessageDelayed(0, 8000L);
    }

    public void onPageSelected(int i) {
        this.h.removeMessages(0);
        this.f75e = i;
        if (this.c.size() > 1) {
            this.b.b(i % this.c.size(), this.c.size());
            if (this.c.get(0).isAutoScroll) {
                this.h.sendEmptyMessageDelayed(0, 8000L);
            }
        }
    }

    public final void i() {
        LayoutInflater.from(getContext()).inflate(R.layout.widget_banner_view, this);
        ViewPager viewPager = (ViewPager) findViewById(R.id.mBannerPager);
        this.a = viewPager;
        viewPager.addOnPageChangeListener(this);
        this.b = (DotView) findViewById(R.id.mBannerDotView);
    }

    public static class Banner implements Serializable {
        public AdInfoDetailEntry entry;
        public ea.b infomationAD;
        public boolean isAutoScroll;
        public boolean isPinch;
        public String linkUrl;
        public fa.b mMtgNativeAD;
        public int resId;
        public String title;
        public String url;

        public Banner(int i) {
            this.resId = i;
            this.isPinch = false;
            this.isAutoScroll = true;
        }

        public Banner(String str, String str2) {
            this.url = str;
            this.linkUrl = str2;
            this.isPinch = false;
            this.isAutoScroll = true;
        }

        public Banner(AdInfoDetailEntry adInfoDetailEntry, fa.b bVar, ea.b bVar2, String str, String str2, String str3, boolean z, boolean z2) {
            this.mMtgNativeAD = bVar;
            this.infomationAD = bVar2;
            this.entry = adInfoDetailEntry;
            this.url = str;
            this.linkUrl = str2;
            this.title = str3;
            this.isPinch = z;
            this.isAutoScroll = z2;
        }
    }

    public BannerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new a();
        i();
    }
}
