package com.applovin.mediation.nativeAds.adPlacer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.o2;
import com.applovin.impl.p2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.u2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MaxAdPlacer implements p2.a {
    private AppLovinSdkUtils.Size a;
    private MaxNativeAdViewBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o2 f132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p2 f133d;
    private Listener e;
    public final o logger;
    public final k sdk;

    public interface Listener {
        void onAdClicked(MaxAd maxAd);

        void onAdLoaded(int i);

        void onAdRemoved(int i);

        void onAdRevenuePaid(MaxAd maxAd);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings) {
        this(maxAdPlacerSettings, k.o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, Collection collection) {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Clearing trailing ads after position " + i);
        }
        this.f132c.a(collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Clearing all cached ads");
        }
        this.f132c.a();
        this.f133d.a();
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, Context context) {
        this(maxAdPlacerSettings, AppLovinSdk.getInstance(context), context);
    }

    public void clearAds() {
        a(this.f132c.b(), new Runnable() { // from class: com.applovin.mediation.nativeAds.adPlacer.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        });
    }

    public Collection<Integer> clearTrailingAds(final int i) {
        final Collection<Integer> collectionE = this.f132c.e(i);
        if (!collectionE.isEmpty()) {
            a(collectionE, new Runnable() { // from class: com.applovin.mediation.nativeAds.adPlacer.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(i, collectionE);
                }
            });
        }
        return collectionE;
    }

    public int getAdjustedCount(int i) {
        return this.f132c.b(i);
    }

    public int getAdjustedPosition(int i) {
        return this.f132c.c(i);
    }

    public int getOriginalPosition(int i) {
        return this.f132c.d(i);
    }

    public boolean isAdPosition(int i) {
        return this.f132c.g(i);
    }

    public boolean isFilledPosition(int i) {
        return this.f132c.h(i);
    }

    public void moveItem(int i, int i2) {
        this.f132c.b(i, i2);
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        Listener listener = this.e;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    public void onNativeAdClicked(MaxAd maxAd) {
        Listener listener = this.e;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    public void renderAd(int i, ViewGroup viewGroup) {
        MaxAd maxAdA = this.f132c.a(i);
        if (maxAdA == null) {
            if (o.a()) {
                this.logger.a("MaxAdPlacer", "An ad is not available for position: " + i);
                return;
            }
            return;
        }
        MaxNativeAdView maxNativeAdViewL0 = ((u2) maxAdA).l0();
        if (maxNativeAdViewL0 == null) {
            if (this.b == null) {
                if (o.a()) {
                    this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + i + ". If you're using a custom ad template, check that nativeAdViewBinder is set.");
                    return;
                }
                return;
            }
            maxNativeAdViewL0 = new MaxNativeAdView(this.b, viewGroup.getContext());
            if (this.f133d.a(maxNativeAdViewL0, maxAdA)) {
                if (o.a()) {
                    this.logger.a("MaxAdPlacer", "Rendered ad at position: " + i);
                }
            } else if (o.a()) {
                this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + i);
            }
        } else if (o.a()) {
            this.logger.a("MaxAdPlacer", "Using pre-rendered ad at position: " + i);
        }
        for (int childCount = viewGroup.getChildCount(); childCount >= 0; childCount--) {
            if (viewGroup.getChildAt(childCount) instanceof MaxNativeAdView) {
                viewGroup.removeViewAt(childCount);
            }
        }
        if (maxNativeAdViewL0.getParent() != null) {
            ((ViewGroup) maxNativeAdViewL0.getParent()).removeView(maxNativeAdViewL0);
        }
        viewGroup.addView(maxNativeAdViewL0, -1, -1);
    }

    public void setAdSize(int i, int i2) {
        this.a = new AppLovinSdkUtils.Size(i, i2);
    }

    public void setListener(Listener listener) {
        this.e = listener;
    }

    public void setNativeAdViewBinder(MaxNativeAdViewBinder maxNativeAdViewBinder) {
        this.b = maxNativeAdViewBinder;
    }

    public void updateFillablePositions(int i, int i2) {
        this.f132c.c(i, i2);
        if (i == -1 || i2 == -1) {
            return;
        }
        a();
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, AppLovinSdk appLovinSdk, Context context) {
        this.a = AppLovinSdkUtils.Size.ZERO;
        k kVarA = appLovinSdk.a();
        this.sdk = kVarA;
        o oVarO = kVarA.O();
        this.logger = oVarO;
        this.f132c = new o2(maxAdPlacerSettings);
        this.f133d = new p2(maxAdPlacerSettings, context, this);
        if (o.a()) {
            oVarO.a("MaxAdPlacer", "Initializing ad placer with settings: " + maxAdPlacerSettings);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i) {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Removing item at position: " + i);
        }
        this.f132c.i(i);
    }

    public void destroy() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Destroying ad placer");
        }
        clearAds();
        this.f133d.c();
    }

    public long getAdItemId(int i) {
        if (isFilledPosition(i)) {
            return -System.identityHashCode(this.f132c.a(i));
        }
        return 0L;
    }

    public AppLovinSdkUtils.Size getAdSize(int i, int i2) {
        boolean z;
        int width;
        double width2;
        int height;
        if (isFilledPosition(i)) {
            AppLovinSdkUtils.Size size = this.a;
            if (size != AppLovinSdkUtils.Size.ZERO) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                width = size.getWidth();
            } else {
                width = 360;
            }
            int iMin = Math.min(width, i2);
            u2 u2Var = (u2) this.f132c.a(i);
            if ("small_template_1".equalsIgnoreCase(u2Var.o0())) {
                if (z) {
                    height = this.a.getHeight();
                } else {
                    height = 120;
                }
                return new AppLovinSdkUtils.Size(iMin, height);
            }
            if (MaxNativeAdView.MEDIUM_TEMPLATE_1.equalsIgnoreCase(u2Var.o0())) {
                if (z) {
                    width2 = ((double) this.a.getWidth()) / ((double) this.a.getHeight());
                } else {
                    width2 = 1.2d;
                }
                return new AppLovinSdkUtils.Size(iMin, (int) (((double) iMin) / width2));
            }
            if (z) {
                return this.a;
            }
            if (u2Var.l0() != null) {
                View mainView = u2Var.l0().getMainView();
                return new AppLovinSdkUtils.Size(mainView.getMeasuredWidth(), mainView.getMeasuredHeight());
            }
        }
        return AppLovinSdkUtils.Size.ZERO;
    }

    public void insertItem(int i) {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Inserting item at position: " + i);
        }
        this.f132c.f(i);
    }

    public void loadAds() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Loading ads");
        }
        this.f133d.e();
    }

    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        if (o.a()) {
            this.logger.b("MaxAdPlacer", "Native ad failed to load: " + maxError);
        }
    }

    public void onNativeAdLoaded() {
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Native ad enqueued");
        }
        a();
    }

    public void removeItem(final int i) {
        List listEmptyList;
        if (isFilledPosition(i)) {
            listEmptyList = Collections.singletonList(Integer.valueOf(i));
        } else {
            listEmptyList = Collections.emptyList();
        }
        a(listEmptyList, new Runnable() { // from class: com.applovin.mediation.nativeAds.adPlacer.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(i);
            }
        });
    }

    private void a() {
        int iC;
        while (this.f133d.d() && (iC = this.f132c.c()) != -1) {
            if (o.a()) {
                this.logger.a("MaxAdPlacer", "Placing ad at position: " + iC);
            }
            this.f132c.a(this.f133d.b(), iC);
            Listener listener = this.e;
            if (listener != null) {
                listener.onAdLoaded(iC);
            }
        }
    }

    private void a(Collection collection, Runnable runnable) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.f133d.a(this.f132c.a(((Integer) it.next()).intValue()));
        }
        runnable.run();
        if (collection.isEmpty()) {
            return;
        }
        if (o.a()) {
            this.logger.a("MaxAdPlacer", "Removed " + collection.size() + " ads from stream: " + collection);
        }
        if (this.e != null) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                this.e.onAdRemoved(((Integer) it2.next()).intValue());
            }
        }
    }
}
