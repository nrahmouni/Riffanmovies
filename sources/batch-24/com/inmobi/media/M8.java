package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class M8 extends RelativeLayout {
    public final String a;
    public L8 b;
    public ImageView c;
    public ProgressBar d;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void setPosterImage(ImageView imageView) {
        wh.p.g(imageView, "<set-?>");
        this.c = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M8(Context context) {
        super(context);
        wh.p.g(context, "context");
        this.a = M8.class.getSimpleName();
        Context context2 = getContext();
        wh.p.f(context2, "getContext(...)");
        setVideoView(new L8(context2));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(getVideoView(), layoutParams);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setVisibility(8);
        setPosterImage(imageView);
        addView(getPosterImage(), layoutParams);
        ProgressBar progressBar = new ProgressBar(getContext());
        progressBar.setVisibility(8);
        setProgressBar(progressBar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        addView(getProgressBar(), layoutParams2);
        Context context3 = getContext();
        wh.p.f(context3, "getContext(...)");
        E8 e8 = new E8(context3, null, 0);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(13);
        getVideoView().setMediaController(e8);
        addView(e8, layoutParams3);
    }

    public final ImageView getPosterImage() {
        ImageView imageView = this.c;
        if (imageView != null) {
            return imageView;
        }
        wh.p.y("posterImage");
        return null;
    }

    public final ProgressBar getProgressBar() {
        ProgressBar progressBar = this.d;
        if (progressBar != null) {
            return progressBar;
        }
        wh.p.y("progressBar");
        return null;
    }

    public final L8 getVideoView() {
        L8 l8 = this.b;
        if (l8 != null) {
            return l8;
        }
        wh.p.y("videoView");
        return null;
    }

    public final void setPosterImage(Bitmap bitmap) {
        getPosterImage().setImageBitmap(bitmap);
    }

    public final void setProgressBar(ProgressBar progressBar) {
        wh.p.g(progressBar, "<set-?>");
        this.d = progressBar;
    }

    public final void setVideoView(L8 l8) {
        wh.p.g(l8, "<set-?>");
        this.b = l8;
    }
}
