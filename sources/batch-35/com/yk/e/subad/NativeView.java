package com.yk.e.subad;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.yk.e.util.IDUtil;
import com.yk.e.util.LogUtil;
import pl.droidsonroids.gif.GifImageView;
import pl.droidsonroids.gif.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class NativeView extends LinearLayout {
    public GifImageView I1I;
    public IL1Iii IL1Iii;
    public boolean ILil;

    public interface IL1Iii {
        void IL1Iii();
    }

    public final void IL1Iii(Object obj, int i, int i2) {
        this.I1I.setVisibility(0);
        if (obj instanceof Bitmap) {
            this.I1I.setBackground(new BitmapDrawable(getResources(), (Bitmap) obj));
        } else {
            this.I1I.setImageDrawable((c) obj);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.I1I.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        this.I1I.setLayoutParams(layoutParams);
        setVisibility(0);
    }

    public void setNativeCallBack(IL1Iii iL1Iii) {
        this.IL1Iii = iL1Iii;
    }

    public NativeView(Activity activity) {
        super(activity);
        this.ILil = false;
        View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_native"), (ViewGroup) null, false);
        addView(viewInflate);
        this.I1I = (GifImageView) viewInflate.findViewById(IDUtil.getViewID(activity, "main_img_gif_native"));
        setVisibility(8);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            LogUtil.d("zhazha", "可见");
            if (!this.ILil) {
                this.ILil = true;
                this.IL1Iii.IL1Iii();
                return;
            }
            return;
        }
        if (i == 4 || i == 8) {
            LogUtil.d("zhazha", "不可见");
        }
    }
}
