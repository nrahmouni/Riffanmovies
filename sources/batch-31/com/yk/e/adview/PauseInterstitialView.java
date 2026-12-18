package com.yk.e.adview;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import b.d;
import bn.k;
import bn.t;
import com.yk.e.I1I;
import com.yk.e.object.MainParams;
import com.yk.e.pl.OktVideoView;
import com.yk.e.util.AdLog;
import com.yk.e.util.AdPlayer;
import com.yk.e.util.IDUtil;
import com.yk.e.util.LogUtil;
import com.yk.e.util.PixValue;
import d.g;
import pl.droidsonroids.gif.GifImageView;
import pl.droidsonroids.gif.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class PauseInterstitialView extends LinearLayout {
    public GifImageView I1I;
    public ILil IL1Iii;
    public boolean ILL;
    public boolean ILil;
    public RelativeLayout Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ImageView f0IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f1IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IL1Iii f2Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public OktVideoView f3L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public TextView f4iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public TextView f5lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public AdPlayer f6il;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PauseInterstitialView.this.f6il != null) {
                PauseInterstitialView.this.f6il.release();
            }
            ILil iLil = PauseInterstitialView.this.IL1Iii;
            if (iLil != null) {
                ((t) iLil).e();
            }
        }
    }

    public interface ILil {
    }

    public static void IL1Iii(PauseInterstitialView pauseInterstitialView, int i) {
        pauseInterstitialView.getClass();
        try {
            if (i < 0) {
                pauseInterstitialView.f5lLi1LL.setVisibility(8);
                pauseInterstitialView.f0IL.setVisibility(0);
            } else {
                new Handler().postDelayed(new g(pauseInterstitialView, i), 1000L);
            }
        } catch (Exception e) {
            d.a(e, I1I.IL1Iii("countdown error, msg = "), e);
        }
    }

    public void setContentClickListener(View.OnClickListener onClickListener) {
        if (onClickListener != null) {
            this.Ilil.setOnClickListener(onClickListener);
        }
    }

    public void setContentClickListener4VideoView(View.OnClickListener onClickListener) {
        AdPlayer adPlayer = this.f6il;
        if (adPlayer != null) {
            adPlayer.setViewOnClickListener(onClickListener);
        }
    }

    public void setMaterialAdCallBack(ILil iLil) {
        this.IL1Iii = iLil;
    }

    public PauseInterstitialView(Activity activity) {
        super(activity);
        this.ILil = false;
        this.f1IiL = false;
        this.ILL = false;
        this.f2Ll1 = new IL1Iii();
        View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_pause_interstitial"), (ViewGroup) null, false);
        addView(viewInflate);
        this.Ilil = (RelativeLayout) viewInflate.findViewById(IDUtil.getViewID(activity, "main_content_material"));
        this.I1I = (GifImageView) viewInflate.findViewById(IDUtil.getViewID(activity, "main_img_gif_material"));
        this.f3L11I = (OktVideoView) viewInflate.findViewById(IDUtil.getViewID(activity, "main_material_player_view"));
        this.f0IL = (ImageView) viewInflate.findViewById(IDUtil.getViewID(activity, "main_img_close"));
        this.f5lLi1LL = (TextView) viewInflate.findViewById(IDUtil.getViewID(activity, "main_txt_cd"));
        this.f4iILLL1 = (TextView) viewInflate.findViewById(IDUtil.getViewID(activity, "main_adtv_material"));
        this.f0IL.setOnClickListener(this.f2Ll1);
        setVisibility(8);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        AdPlayer adPlayer;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            LogUtil.d("zhazha", "可见");
            if (!this.ILil) {
                this.ILil = true;
                ((t) this.IL1Iii).d();
                if (this.f1IiL && (adPlayer = this.f6il) != null) {
                    adPlayer.play4PreLoad();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4 || i == 8) {
            LogUtil.d("zhazha", "不可见");
        }
    }

    public final void IL1Iii(Activity activity, MainParams mainParams, boolean z, k.a.a aVar) {
        AdPlayer adPlayer = new AdPlayer();
        this.f6il = adPlayer;
        adPlayer.init(activity, this.f3L11I, mainParams.videoUrl);
        this.ILL = z;
        this.f6il.addFragmentLife(activity);
        this.f6il.setIPlayerCallback(new com.yk.e.adview.IL1Iii(this, mainParams));
        this.f6il.setIPreparedCallback(aVar);
        this.f6il.play(activity.getApplicationContext(), mainParams.videoUrl, true);
        if (this.ILL) {
            this.f6il.hasVoice();
        } else {
            this.f6il.noVoice();
        }
    }

    public final void IL1Iii(Object obj, int i, int i2) {
        this.f3L11I.setVisibility(8);
        this.I1I.setVisibility(0);
        if (obj instanceof Bitmap) {
            this.I1I.setImageBitmap((Bitmap) obj);
        } else {
            this.I1I.setImageDrawable((c) obj);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.I1I.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        this.I1I.setLayoutParams(layoutParams);
        this.Ilil.setLayoutParams(new LinearLayout.LayoutParams(i, i2));
        ImageView imageView = this.f0IL;
        IL1Iii(imageView, i, (RelativeLayout.LayoutParams) imageView.getLayoutParams());
        setVisibility(0);
    }

    public final void IL1Iii(int i, int i2) {
        if (this.f6il == null) {
            AdLog.e("adPlayer is null");
            return;
        }
        this.f3L11I.setVisibility(0);
        this.I1I.setVisibility(8);
        this.f0IL.setVisibility(8);
        this.f5lLi1LL.setVisibility(8);
        this.f4iILLL1.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f3L11I.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        this.f3L11I.setLayoutParams(layoutParams);
        this.Ilil.setLayoutParams(new LinearLayout.LayoutParams(i, i2));
        ImageView imageView = this.f0IL;
        IL1Iii(imageView, i, (RelativeLayout.LayoutParams) imageView.getLayoutParams());
        TextView textView = this.f5lLi1LL;
        IL1Iii(textView, i, (RelativeLayout.LayoutParams) textView.getLayoutParams());
        this.f1IiL = true;
        setVisibility(0);
    }

    public static void IL1Iii(View view, int i, RelativeLayout.LayoutParams layoutParams) {
        int i2 = (int) (((double) i) / 18.18d);
        PixValue pixValue = PixValue.dip;
        float f = 18;
        int iValueOf = i2 < pixValue.valueOf(f) ? pixValue.valueOf(f) : i2;
        int iValueOf2 = i2 < pixValue.valueOf(f) ? pixValue.valueOf(f) : i2;
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(2, Math.max((int) (((double) PixValue.pix.valueOf(iValueOf)) / 1.69d), 8));
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).width = iValueOf;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = iValueOf2;
        int i3 = (int) (((double) i2) / 2.2d);
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i3;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i3;
        view.setLayoutParams(layoutParams);
    }

    public final void IL1Iii() {
        AdPlayer adPlayer = this.f6il;
        if (adPlayer != null) {
            adPlayer.release();
        }
    }
}
