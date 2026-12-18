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
import i9.s0;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemChannnelFilterCommonBindingImpl extends ItemChannnelFilterCommonBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static final ViewDataBinding.IncludedLayouts f48e = null;

    @Nullable
    public static final SparseIntArray f = null;

    @NonNull
    public final RelativeLayout b;

    @NonNull
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f49d;

    public ItemChannnelFilterCommonBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f48e, f));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f49d != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.f49d = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        b((s0) obj);
        return true;
    }

    public ItemChannnelFilterCommonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1);
        this.f49d = -1L;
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
            this.f49d |= 1;
        }
        return true;
    }

    public void b(@Nullable s0 s0Var) {
        this.a = s0Var;
        synchronized (this) {
            this.f49d |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        int colorFromResource;
        String str;
        b bVar;
        Context context;
        int i;
        long j2;
        long j4;
        synchronized (this) {
            j = this.f49d;
            this.f49d = 0L;
        }
        s0 s0Var = this.a;
        long j5 = j & 7;
        Drawable drawable = null;
        if (j5 != 0) {
            if ((j & 6) == 0 || s0Var == null) {
                str = null;
                bVar = null;
            } else {
                str = s0Var.b;
                bVar = s0Var.f;
            }
            ObservableField<Boolean> observableField = s0Var != null ? s0Var.c : null;
            updateRegistration(0, observableField);
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
            if (j5 != 0) {
                if (zSafeUnbox) {
                    j2 = j | 16;
                    j4 = 64;
                } else {
                    j2 = j | 8;
                    j4 = 32;
                }
                j = j2 | j4;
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
            str = null;
            bVar = null;
        }
        if ((7 & j) != 0) {
            this.c.setTextColor(colorFromResource);
            ViewBindingAdapter.setBackground(this.c, drawable);
        }
        if ((j & 6) != 0) {
            TextViewBindingAdapter.setText(this.c, str);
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
