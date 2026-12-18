package com.yk.e.adview;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.yk.e.util.IDUtil;
import d.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class AdmobNativeMediaView extends FrameLayout {
    public NativeAdView I1I;
    public int IL1Iii;
    public LinearLayout ILL;
    public i ILil;
    public TextView Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public TextView f42IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ImageView f43IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public ImageView f44Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public MediaView f45L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public TextView f46iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public RelativeLayout f47lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public RatingBar f48lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Button f49il;

    public AdmobNativeMediaView(Context context) {
        super(context);
    }

    public AdmobNativeMediaView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        IL1Iii(context);
    }

    public final void IL1Iii(Context context) {
        this.IL1Iii = IDUtil.getLayoutID(context, "main_layout_native_adm_media_view");
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(this.IL1Iii, this);
    }

    public NativeAdView getNativeAdView() {
        return this.I1I;
    }

    public void setCloseImageViewClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f44Ll1;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setStyles(i iVar) {
        this.ILil = iVar;
        ColorDrawable colorDrawable = iVar.a;
        if (colorDrawable != null) {
            this.ILL.setBackground(colorDrawable);
            TextView textView = this.f42IL;
            if (textView != null) {
                textView.setBackground(colorDrawable);
            }
            TextView textView2 = this.Ilil;
            if (textView2 != null) {
                textView2.setBackground(colorDrawable);
            }
            TextView textView3 = this.f46iILLL1;
            if (textView3 != null) {
                textView3.setBackground(colorDrawable);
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
        this.f42IL = (TextView) findViewById(IDUtil.getViewID(getContext(), "primary"));
        this.Ilil = (TextView) findViewById(IDUtil.getViewID(getContext(), "secondary"));
        this.f46iILLL1 = (TextView) findViewById(IDUtil.getViewID(getContext(), "body"));
        RatingBar ratingBar = (RatingBar) findViewById(IDUtil.getViewID(getContext(), "rating_bar"));
        this.f48lLi1LL = ratingBar;
        ratingBar.setEnabled(false);
        this.f49il = (Button) findViewById(IDUtil.getViewID(getContext(), "cta"));
        this.f43IiL = (ImageView) findViewById(IDUtil.getViewID(getContext(), "icon"));
        this.f45L11I = (MediaView) findViewById(IDUtil.getViewID(getContext(), "media_view"));
        this.ILL = (LinearLayout) findViewById(IDUtil.getViewID(getContext(), "background"));
        this.f44Ll1 = (ImageView) findViewById(IDUtil.getViewID(getContext(), "main_plg_native_im_dislike"));
        this.f47lIiI = (RelativeLayout) findViewById(IDUtil.getViewID(getContext(), "main_adm_media_rl"));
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
        this.I1I.setCallToActionView(this.f49il);
        this.I1I.setHeadlineView(this.f42IL);
        this.I1I.setMediaView(this.f45L11I);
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
        this.f42IL.setText(headline);
        this.f49il.setText(callToAction);
        if (starRating != null && starRating.doubleValue() > 0.0d) {
            this.Ilil.setVisibility(8);
            this.f48lLi1LL.setVisibility(0);
            this.f48lLi1LL.setRating(starRating.floatValue());
            this.I1I.setStarRatingView(this.f48lLi1LL);
        } else {
            this.Ilil.setText(store);
            this.Ilil.setVisibility(0);
            this.f48lLi1LL.setVisibility(8);
        }
        if (icon != null) {
            this.f43IiL.setVisibility(0);
            this.f43IiL.setImageDrawable(icon.getDrawable());
        } else {
            this.f43IiL.setVisibility(8);
        }
        TextView textView = this.f46iILLL1;
        if (textView != null) {
            textView.setText(body);
            this.I1I.setBodyView(this.f46iILLL1);
        }
        this.I1I.setNativeAd(nativeAd);
    }

    public AdmobNativeMediaView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        IL1Iii(context);
    }
}
