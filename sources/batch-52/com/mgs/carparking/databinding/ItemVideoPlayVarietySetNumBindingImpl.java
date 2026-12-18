package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.VideoBean;
import i9.e3;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ItemVideoPlayVarietySetNumBindingImpl extends ItemVideoPlayVarietySetNumBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts f = null;

    @Nullable
    public static final SparseIntArray g = null;

    @NonNull
    public final RelativeLayout c;

    @NonNull
    public final TextView d;
    public long e;

    public ItemVideoPlayVarietySetNumBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f, g));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.e != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.e = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        b((e3) obj);
        return true;
    }

    public ItemVideoPlayVarietySetNumBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[2]);
        this.e = -1L;
        this.a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.c = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.d = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.e |= 1;
        }
        return true;
    }

    public void b(@Nullable e3 e3Var) {
        this.b = e3Var;
        synchronized (this) {
            this.e |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        int i;
        int colorFromResource;
        String title;
        b bVar;
        long j2;
        long j3;
        VideoBean videoBean;
        synchronized (this) {
            j = this.e;
            this.e = 0L;
        }
        e3 e3Var = this.b;
        long j4 = j & 7;
        Drawable drawable = null;
        if (j4 != 0) {
            if ((j & 6) != 0) {
                if (e3Var != null) {
                    videoBean = e3Var.b;
                    bVar = e3Var.d;
                } else {
                    videoBean = null;
                    bVar = null;
                }
                title = videoBean != null ? videoBean.getTitle() : null;
            } else {
                title = null;
                bVar = null;
            }
            ObservableField observableField = e3Var != null ? e3Var.c : null;
            updateRegistration(0, observableField);
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
            if (j4 != 0) {
                if (zSafeUnbox) {
                    j2 = j | 16 | 64;
                    j3 = 256;
                } else {
                    j2 = j | 8 | 32;
                    j3 = 128;
                }
                j = j2 | j3;
            }
            drawable = AppCompatResources.getDrawable(this.d.getContext(), zSafeUnbox ? R.drawable.bg_home_search_tv_set_num_selector : R.drawable.bg_home_search_tv_set_num);
            colorFromResource = ViewDataBinding.getColorFromResource(this.d, zSafeUnbox ? R.color.color_42BD56 : R.color.black);
            i = zSafeUnbox ? 0 : 8;
        } else {
            i = 0;
            colorFromResource = 0;
            title = null;
            bVar = null;
        }
        if ((7 & j) != 0) {
            this.a.setVisibility(i);
            ViewBindingAdapter.setBackground(this.d, drawable);
            this.d.setTextColor(colorFromResource);
        }
        if ((j & 6) != 0) {
            a.b(this.c, bVar, false);
            TextViewBindingAdapter.setText(this.d, title);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
