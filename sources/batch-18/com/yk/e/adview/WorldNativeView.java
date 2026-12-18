package com.yk.e.adview;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.object.WorldNativeImgParams;
import com.yk.e.object.WorldNativeLyParams;
import com.yk.e.object.WorldNativeTagParams;
import com.yk.e.object.WorldNativeTvParams;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import com.yk.e.util.LogUtil;
import e.s;
import e.v;
import i.g;
import java.util.ArrayList;
import java.util.List;
import pl.droidsonroids.gif.GifImageView;
import pl.droidsonroids.gif.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class WorldNativeView extends LinearLayout {
    public ArrayList I11L;
    public WorldNativeLyParams I11li1;
    public GifImageView I1I;
    public Activity IL1Iii;
    public TextView ILL;
    public View ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public TextView f0ILl;
    public LinearLayout Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public RoundRectImageView f1IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public RelativeLayout f2IiL;
    public WorldNativeTvParams Lil;
    public WorldNativeTvParams LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public TextView f3Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public TextView f4L11I;
    public WorldNativeLyParams iIi1;
    public WorldNativeLyParams iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public LinearLayout f5iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public TextView f6lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public WorldNativeImgParams f7lIlii;
    public boolean llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public WorldNativeTvParams f8llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public LinearLayout f9lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public TextView f10il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public WorldNativeTagParams f11lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public ILil f12l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public IL1Iii f131;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ILil iLil = WorldNativeView.this.f12l;
            if (iLil != null) {
                v vVar = (v) iLil;
                s sVar = vVar.a;
                sVar.s(sVar.L, 29);
                MainWdNativeAdCallback mainWdNativeAdCallback = vVar.a.K;
                if (mainWdNativeAdCallback != null) {
                    mainWdNativeAdCallback.onAdClick();
                }
            }
        }
    }

    public interface ILil {
    }

    public final View IL1Iii(Activity activity) {
        this.ILil = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_world_native"), (ViewGroup) null, false);
        this.f2IiL = (RelativeLayout) IL1Iii("main_cp_native_icon_rl");
        this.I1I = (GifImageView) IL1Iii("main_cp_native_icon");
        this.f1IL = (RoundRectImageView) IL1Iii("main_cp_native_rr_icon");
        this.f5iILLL1 = (LinearLayout) IL1Iii("main_cp_native_content");
        this.f9lLi1LL = (LinearLayout) IL1Iii("main_cp_native_center_ly");
        this.Ilil = (LinearLayout) IL1Iii("main_cp_native_tag_ly");
        this.f4L11I = (TextView) IL1Iii("main_cp_native_title");
        this.f10il = (TextView) IL1Iii("main_cp_native_title2");
        this.ILL = (TextView) IL1Iii("main_cp_native_details");
        this.f3Ll1 = (TextView) IL1Iii("main_cp_native_tag1");
        this.f6lIiI = (TextView) IL1Iii("main_cp_native_tag2");
        this.f0ILl = (TextView) IL1Iii("main_cp_native_tag3");
        this.I11L.add(this.f3Ll1);
        this.I11L.add(this.f6lIiI);
        this.I11L.add(this.f0ILl);
        this.f5iILLL1.setOnClickListener(this.f131);
        return this.ILil;
    }

    public void setTags(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            TextView textView = (TextView) this.I11L.get(i);
            textView.setVisibility(0);
            textView.setText(list.get(i));
        }
    }

    public int getIconDefWidth() {
        return this.IL1Iii.getResources().getDimensionPixelSize(IDUtil.getDimen(this.IL1Iii, "dp_90"));
    }

    public int getItemDefHeight() {
        return this.IL1Iii.getResources().getDimensionPixelSize(IDUtil.getDimen(this.IL1Iii, "dp_135"));
    }

    public void setCenterLyParams(WorldNativeLyParams worldNativeLyParams) {
        this.iIlLiL = worldNativeLyParams;
    }

    public void setContent(String str) {
        TextView textView = this.ILL;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setContentLyParams(WorldNativeLyParams worldNativeLyParams) {
        this.iIi1 = worldNativeLyParams;
    }

    public void setDes(String str) {
        TextView textView = this.f10il;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setDetailsParams(WorldNativeTvParams worldNativeTvParams) {
        this.f8llL1ii = worldNativeTvParams;
    }

    public void setIconImageParams(WorldNativeImgParams worldNativeImgParams) {
        this.f7lIlii = worldNativeImgParams;
    }

    public void setTagLyParams(WorldNativeLyParams worldNativeLyParams) {
        this.I11li1 = worldNativeLyParams;
    }

    public void setTagTvParams(WorldNativeTagParams worldNativeTagParams) {
        this.f11lL = worldNativeTagParams;
    }

    public void setTitle(String str) {
        TextView textView = this.f4L11I;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTitle2Params(WorldNativeTvParams worldNativeTvParams) {
        this.LlLI1 = worldNativeTvParams;
    }

    public void setTitleParams(WorldNativeTvParams worldNativeTvParams) {
        this.Lil = worldNativeTvParams;
    }

    public void setViewCallback(ILil iLil) {
        this.f12l = iLil;
    }

    public WorldNativeView(Activity activity) {
        super(activity);
        this.I11L = new ArrayList();
        this.llliI = false;
        this.f131 = new IL1Iii();
        this.IL1Iii = activity;
        addView(IL1Iii(activity));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        ILil iLil;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            LogUtil.d("zhazha", "可见");
            if (!this.llliI && (iLil = this.f12l) != null) {
                this.llliI = true;
                ((v) iLil).c();
                return;
            }
            return;
        }
        if (i == 4 || i == 8) {
            LogUtil.d("zhazha", "不可见");
        }
    }

    public static void IL1Iii(View view, g gVar) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (gVar.getRightMargin() != -1) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = gVar.getRightMargin();
        }
        if (gVar.getLeftMargin() != -1) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = gVar.getLeftMargin();
        }
        if (gVar.getTopMargin() != -1) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = gVar.getTopMargin();
        }
        if (gVar.getBottomMargin() != -1) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = gVar.getBottomMargin();
        }
        view.setLayoutParams(layoutParams);
    }

    public final <T extends View> T IL1Iii(String str) {
        return (T) this.ILil.findViewById(IDUtil.getViewID(this.IL1Iii, str));
    }

    public static void IL1Iii(TextView textView, WorldNativeTagParams worldNativeTagParams) {
        if (textView == null) {
            AdLog.subAd("setTagViewParams: View is null");
            return;
        }
        if (worldNativeTagParams != null) {
            if (!TextUtils.isEmpty(worldNativeTagParams.getBgColor())) {
                textView.setBackgroundColor(Color.parseColor(worldNativeTagParams.getBgColor()));
            }
            if (!TextUtils.isEmpty(worldNativeTagParams.getTextColor())) {
                textView.setTextColor(Color.parseColor(worldNativeTagParams.getTextColor()));
            }
            if (worldNativeTagParams.getTextSize() != -1) {
                textView.setTextSize(2, worldNativeTagParams.getTextSize());
            }
        }
    }

    public static void IL1Iii(TextView textView, WorldNativeTvParams worldNativeTvParams) {
        if (textView == null) {
            AdLog.subAd("setTextViewParams: View is null");
            return;
        }
        if (worldNativeTvParams != null) {
            if (!TextUtils.isEmpty(worldNativeTvParams.getTextColor())) {
                textView.setTextColor(Color.parseColor(worldNativeTvParams.getTextColor()));
            }
            if (worldNativeTvParams.getTextSize() != -1) {
                textView.setTextSize(2, worldNativeTvParams.getTextSize());
            }
            IL1Iii((View) textView, (g) worldNativeTvParams);
        }
    }

    public final void IL1Iii() {
        LinearLayout linearLayout = this.f5iILLL1;
        WorldNativeLyParams worldNativeLyParams = this.iIi1;
        if (linearLayout == null) {
            AdLog.subAd("setContentLyParams: View is null");
        } else if (worldNativeLyParams != null) {
            IL1Iii(linearLayout, worldNativeLyParams);
            if (!TextUtils.isEmpty(worldNativeLyParams.getBgColor())) {
                linearLayout.setBackgroundColor(Color.parseColor(worldNativeLyParams.getBgColor()));
            }
        }
        LinearLayout linearLayout2 = this.f9lLi1LL;
        WorldNativeLyParams worldNativeLyParams2 = this.iIlLiL;
        if (linearLayout2 == null) {
            AdLog.subAd("setContentLyParams: View is null");
        } else if (worldNativeLyParams2 != null) {
            IL1Iii(linearLayout2, worldNativeLyParams2);
            if (!TextUtils.isEmpty(worldNativeLyParams2.getBgColor())) {
                linearLayout2.setBackgroundColor(Color.parseColor(worldNativeLyParams2.getBgColor()));
            }
        }
        LinearLayout linearLayout3 = this.Ilil;
        WorldNativeLyParams worldNativeLyParams3 = this.I11li1;
        if (linearLayout3 == null) {
            AdLog.subAd("setContentLyParams: View is null");
        } else if (worldNativeLyParams3 != null) {
            IL1Iii(linearLayout3, worldNativeLyParams3);
            if (!TextUtils.isEmpty(worldNativeLyParams3.getBgColor())) {
                linearLayout3.setBackgroundColor(Color.parseColor(worldNativeLyParams3.getBgColor()));
            }
        }
        IL1Iii(this.f4L11I, this.Lil);
        IL1Iii(this.f10il, this.LlLI1);
        IL1Iii(this.ILL, this.f8llL1ii);
        RelativeLayout relativeLayout = this.f2IiL;
        WorldNativeImgParams worldNativeImgParams = this.f7lIlii;
        if (relativeLayout == null) {
            AdLog.subAd("setIconViewParams: View is null");
        } else if (worldNativeImgParams != null) {
            IL1Iii(relativeLayout, worldNativeImgParams);
        }
        RelativeLayout relativeLayout2 = this.f2IiL;
        WorldNativeImgParams worldNativeImgParams2 = this.f7lIlii;
        if (relativeLayout2 == null) {
            AdLog.subAd("setIconViewParams: View is null");
        } else if (worldNativeImgParams2 != null) {
            IL1Iii(relativeLayout2, worldNativeImgParams2);
        }
        IL1Iii(this.f3Ll1, this.f11lL);
        IL1Iii(this.f6lIiI, this.f11lL);
        IL1Iii(this.f0ILl, this.f11lL);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f5iILLL1.getLayoutParams();
        layoutParams.height = getItemDefHeight();
        this.f5iILLL1.setLayoutParams(layoutParams);
    }

    public final void IL1Iii(Object obj, int i, int i2) {
        if (obj instanceof Bitmap) {
            this.f1IL.setVisibility(0);
            this.I1I.setVisibility(8);
            this.f1IL.setImageBitmap((Bitmap) obj);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f1IL.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
            this.f1IL.setLayoutParams(layoutParams);
        } else {
            this.f1IL.setVisibility(8);
            this.I1I.setVisibility(0);
            this.I1I.setImageDrawable((c) obj);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.I1I.getLayoutParams();
            layoutParams2.width = i;
            layoutParams2.height = i2;
            this.I1I.setLayoutParams(layoutParams2);
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f2IiL.getLayoutParams();
        layoutParams3.width = i;
        this.f2IiL.setLayoutParams(layoutParams3);
    }
}
