package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.vungle.mediation.R;
import i9.x2;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ItemSpecialDetailResultBindingImpl extends ItemSpecialDetailResultBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts h = null;

    @Nullable
    public static final SparseIntArray i = null;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final ImageView e;

    @NonNull
    public final TextView f;
    public long g;

    public ItemSpecialDetailResultBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, h, i));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.g != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.g = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i2, @Nullable Object obj) {
        if (7 != i2) {
            return false;
        }
        b((x2) obj);
        return true;
    }

    public ItemSpecialDetailResultBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (RoundedImageView) objArr[1], (TextView) objArr[4]);
        this.g = -1L;
        ((ItemSpecialDetailResultBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.e = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.f = textView;
        textView.setTag(null);
        ((ItemSpecialDetailResultBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<SpannableString> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.g |= 1;
        }
        return true;
    }

    public void b(@Nullable x2 x2Var) {
        ((ItemSpecialDetailResultBinding) this).c = x2Var;
        synchronized (this) {
            this.g |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        int i2;
        String str;
        SpannableString spannableString;
        Drawable drawable;
        b bVar;
        String name;
        String vod_pic;
        RecommandVideosEntity recommandVideosEntity;
        int topType;
        synchronized (this) {
            j = this.g;
            this.g = 0L;
        }
        x2 x2Var = ((ItemSpecialDetailResultBinding) this).c;
        String str2 = null;
        if ((j & 7) != 0) {
            long j2 = j & 6;
            if (j2 != 0) {
                if (x2Var != null) {
                    recommandVideosEntity = x2Var.b;
                    drawable = x2Var.c;
                    bVar = x2Var.e;
                } else {
                    recommandVideosEntity = null;
                    drawable = null;
                    bVar = null;
                }
                if (recommandVideosEntity != null) {
                    name = recommandVideosEntity.getName();
                    vod_pic = recommandVideosEntity.getVod_pic();
                    topType = recommandVideosEntity.getTopType();
                } else {
                    topType = 0;
                    name = null;
                    vod_pic = null;
                }
                boolean z = topType == 0;
                if (j2 != 0) {
                    j |= z ? 16L : 8L;
                }
                i2 = z ? 8 : 0;
            } else {
                i2 = 0;
                drawable = null;
                bVar = null;
                name = null;
                vod_pic = null;
            }
            ObservableField observableField = x2Var != null ? x2Var.d : null;
            updateRegistration(0, observableField);
            spannableString = observableField != null ? (SpannableString) observableField.get() : null;
            str = name;
            str2 = vod_pic;
        } else {
            i2 = 0;
            str = null;
            spannableString = null;
            drawable = null;
            bVar = null;
        }
        if ((6 & j) != 0) {
            a.a(((ItemSpecialDetailResultBinding) this).a, str2, R.drawable.ic_video_default);
            rj.a.b(this.d, bVar, false);
            this.e.setVisibility(i2);
            ImageViewBindingAdapter.setImageDrawable(this.e, drawable);
            TextViewBindingAdapter.setText(((ItemSpecialDetailResultBinding) this).b, str);
        }
        if ((j & 7) != 0) {
            TextViewBindingAdapter.setText(this.f, spannableString);
        }
    }

    public boolean onFieldChange(int i2, Object obj, int i3) {
        if (i2 != 0) {
            return false;
        }
        return a((ObservableField) obj, i3);
    }
}
