package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import n9.f0;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemHomeContentMultipleListItemCategoryListBindingImpl extends ItemHomeContentMultipleListItemCategoryListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts d = null;

    @Nullable
    public static final SparseIntArray e = null;

    @NonNull
    public final TextView b;
    public long c;

    public ItemHomeContentMultipleListItemCategoryListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 1, d, e));
    }

    public void executeBindings() {
        long j;
        b bVar;
        synchronized (this) {
            j = this.c;
            this.c = 0L;
        }
        f0 f0Var = ((ItemHomeContentMultipleListItemCategoryListBinding) this).a;
        long j2 = j & 3;
        String str = null;
        if (j2 == 0 || f0Var == null) {
            bVar = null;
        } else {
            bVar = f0Var.c;
            str = f0Var.b;
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.b, str);
            a.b(this.b, bVar, false);
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.c != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.c = 2L;
        }
        requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        a((f0) obj);
        return true;
    }

    public ItemHomeContentMultipleListItemCategoryListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0);
        this.c = -1L;
        TextView textView = (TextView) objArr[0];
        this.b = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void a(@Nullable f0 f0Var) {
        ((ItemHomeContentMultipleListItemCategoryListBinding) this).a = f0Var;
        synchronized (this) {
            this.c |= 1;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }
}
