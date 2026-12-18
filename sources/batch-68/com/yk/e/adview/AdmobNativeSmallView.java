package com.yk.e.adview;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.yk.e.util.IDUtil;
import d.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class AdmobNativeSmallView extends FrameLayout {
    public NativeAdView I1I;
    public int IL1Iii;
    public ConstraintLayout ILL;
    public i ILil;
    public TextView Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public TextView f0IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ImageView f1IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public MediaView f2L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public TextView f3iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public RatingBar f4lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Button f5il;

    public AdmobNativeSmallView(Context context) {
        super(context);
    }

    public AdmobNativeSmallView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        IL1Iii(context);
    }

    public final void IL1Iii(Context context) {
        this.IL1Iii = IDUtil.getLayoutID(context, "main_layout_native_adm_small");
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(this.IL1Iii, this);
    }

    public NativeAdView getNativeAdView() {
        return this.I1I;
    }

    public void setStyles(i iVar) {
        this.ILil = iVar;
        ColorDrawable colorDrawableA = iVar.a();
        if (colorDrawableA != null) {
            this.ILL.setBackground(colorDrawableA);
            TextView textView = this.f0IL;
            if (textView != null) {
                textView.setBackground(colorDrawableA);
            }
            TextView textView2 = this.Ilil;
            if (textView2 != null) {
                textView2.setBackground(colorDrawableA);
            }
            TextView textView3 = this.f3iILLL1;
            if (textView3 != null) {
                textView3.setBackground(colorDrawableA);
            }
        }
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        this.ILil.getClass();
        invalidate();
        requestLayout();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.I1I = (NativeAdView) findViewById(IDUtil.getViewID(getContext(), "native_ad_view"));
        this.f0IL = (TextView) findViewById(IDUtil.getViewID(getContext(), "primary"));
        this.Ilil = (TextView) findViewById(IDUtil.getViewID(getContext(), "secondary"));
        this.f3iILLL1 = (TextView) findViewById(IDUtil.getViewID(getContext(), "body"));
        RatingBar ratingBar = (RatingBar) findViewById(IDUtil.getViewID(getContext(), "rating_bar"));
        this.f4lLi1LL = ratingBar;
        ratingBar.setEnabled(false);
        this.f5il = (Button) findViewById(IDUtil.getViewID(getContext(), "cta"));
        this.f1IiL = (ImageView) findViewById(IDUtil.getViewID(getContext(), RewardPlus.ICON));
        this.f2L11I = (MediaView) findViewById(IDUtil.getViewID(getContext(), "media_view"));
        this.ILL = (ConstraintLayout) findViewById(IDUtil.getViewID(getContext(), "background"));
    }

    public void setNativeAd(NativeAd nativeAd) {
        boolean z;
        String store = nativeAd.getStore();
        String advertiser = nativeAd.getAdvertiser();
        String headline = nativeAd.getHeadline();
        String body = nativeAd.getBody();
        String callToAction = nativeAd.getCallToAction();
        Double starRating = nativeAd.getStarRating();
        NativeAd.Image icon = nativeAd.getIcon();
        this.I1I.setCallToActionView(this.f5il);
        this.I1I.setHeadlineView(this.f0IL);
        this.I1I.setMediaView(this.f2L11I);
        this.Ilil.setVisibility(0);
        String store2 = nativeAd.getStore();
        String advertiser2 = nativeAd.getAdvertiser();
        if (!TextUtils.isEmpty(store2) && TextUtils.isEmpty(advertiser2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.I1I.setStoreView(this.Ilil);
        } else if (!TextUtils.isEmpty(advertiser)) {
            this.I1I.setAdvertiserView(this.Ilil);
            store = advertiser;
        } else {
            store = "";
        }
        this.f0IL.setText(headline);
        this.f5il.setText(callToAction);
        if (starRating != null && starRating.doubleValue() > 0.0d) {
            this.Ilil.setVisibility(8);
            this.f4lLi1LL.setVisibility(0);
            this.f4lLi1LL.setRating(starRating.floatValue());
            this.I1I.setStarRatingView(this.f4lLi1LL);
        } else {
            this.Ilil.setText(store);
            this.Ilil.setVisibility(0);
            this.f4lLi1LL.setVisibility(8);
        }
        if (icon != null) {
            this.f1IiL.setVisibility(0);
            this.f1IiL.setImageDrawable(icon.getDrawable());
        } else {
            this.f1IiL.setVisibility(8);
        }
        TextView textView = this.f3iILLL1;
        if (textView != null) {
            textView.setText(body);
            this.I1I.setBodyView(this.f3iILLL1);
        }
        this.I1I.setNativeAd(nativeAd);
    }

    public AdmobNativeSmallView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        IL1Iii(context);
    }
}
