package com.mgs.carparking.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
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
import com.mgs.carparking.netbean.VideoTypeCategoryEntry;
import i9.q0;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemChannnelFilterBindingImpl extends ItemChannnelFilterBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts e = null;

    @Nullable
    public static final SparseIntArray f = null;

    @NonNull
    public final RelativeLayout b;

    @NonNull
    public final TextView c;
    public long d;

    public ItemChannnelFilterBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, e, f));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.d != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.d = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        b((q0) obj);
        return true;
    }

    public ItemChannnelFilterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1);
        this.d = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.b = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.c = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.d |= 1;
        }
        return true;
    }

    public void b(@Nullable q0 q0Var) {
        ((ItemChannnelFilterBinding) this).a = q0Var;
        synchronized (this) {
            this.d |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        int colorFromResource;
        String typeName;
        b bVar;
        Context context;
        int i;
        long j2;
        long j3;
        VideoTypeCategoryEntry videoTypeCategoryEntry;
        synchronized (this) {
            j = this.d;
            this.d = 0L;
        }
        q0 q0Var = ((ItemChannnelFilterBinding) this).a;
        long j4 = j & 7;
        Drawable drawable = null;
        if (j4 != 0) {
            if ((j & 6) != 0) {
                if (q0Var != null) {
                    videoTypeCategoryEntry = q0Var.b;
                    bVar = q0Var.d;
                } else {
                    videoTypeCategoryEntry = null;
                    bVar = null;
                }
                typeName = videoTypeCategoryEntry != null ? videoTypeCategoryEntry.getTypeName() : null;
            } else {
                typeName = null;
                bVar = null;
            }
            ObservableField observableField = q0Var != null ? q0Var.c : null;
            updateRegistration(0, observableField);
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
            if (j4 != 0) {
                if (zSafeUnbox) {
                    j2 = j | 16;
                    j3 = 64;
                } else {
                    j2 = j | 8;
                    j3 = 32;
                }
                j = j2 | j3;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(this.c, zSafeUnbox ? R.color.white : R.color.color_999999);
            if (zSafeUnbox) {
                context = this.c.getContext();
                i = R.drawable.bg_channel_filter_type_selector;
            } else {
                context = this.c.getContext();
                i = R.drawable.bg_channel_filter_type_normal;
            }
            drawable = AppCompatResources.getDrawable(context, i);
        } else {
            colorFromResource = 0;
            typeName = null;
            bVar = null;
        }
        if ((7 & j) != 0) {
            this.c.setTextColor(colorFromResource);
            ViewBindingAdapter.setBackground(this.c, drawable);
        }
        if ((j & 6) != 0) {
            TextViewBindingAdapter.setText(this.c, typeName);
            a.b(this.c, bVar, false);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
