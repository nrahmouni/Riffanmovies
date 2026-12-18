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
import com.mgs.carparking.netbean.ChannnelFilterEntry;
import i9.a2;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemLookChannnelFilterBindingImpl extends ItemLookChannnelFilterBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts e = null;

    @Nullable
    public static final SparseIntArray f = null;

    @NonNull
    public final RelativeLayout b;

    @NonNull
    public final TextView c;
    public long d;

    public ItemLookChannnelFilterBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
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
        b((a2) obj);
        return true;
    }

    public ItemLookChannnelFilterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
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

    public void b(@Nullable a2 a2Var) {
        this.a = a2Var;
        synchronized (this) {
            this.d |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        int colorFromResource;
        String name;
        b bVar;
        Context context;
        int i;
        long j2;
        long j3;
        ChannnelFilterEntry channnelFilterEntry;
        synchronized (this) {
            j = this.d;
            this.d = 0L;
        }
        a2 a2Var = this.a;
        long j4 = j & 7;
        Drawable drawable = null;
        if (j4 != 0) {
            if ((j & 6) != 0) {
                if (a2Var != null) {
                    channnelFilterEntry = a2Var.b;
                    bVar = a2Var.e;
                } else {
                    channnelFilterEntry = null;
                    bVar = null;
                }
                name = channnelFilterEntry != null ? channnelFilterEntry.getName() : null;
            } else {
                name = null;
                bVar = null;
            }
            ObservableField observableField = a2Var != null ? a2Var.d : null;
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
            colorFromResource = ViewDataBinding.getColorFromResource(this.c, zSafeUnbox ? R.color.color_text_light_5 : R.color.color_999999);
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
            name = null;
            bVar = null;
        }
        if ((7 & j) != 0) {
            this.c.setTextColor(colorFromResource);
            ViewBindingAdapter.setBackground(this.c, drawable);
        }
        if ((j & 6) != 0) {
            TextViewBindingAdapter.setText(this.c, name);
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
