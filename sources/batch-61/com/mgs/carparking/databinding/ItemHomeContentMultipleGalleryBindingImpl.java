package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.viewpager.widget.ViewPager;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.HomeMultipleVideoEntry;
import n9.k0;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemHomeContentMultipleGalleryBindingImpl extends ItemHomeContentMultipleGalleryBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts h = null;

    @Nullable
    public static final SparseIntArray i;

    @NonNull
    public final LinearLayout e;

    @NonNull
    public final RelativeLayout f;
    public long g;

    public ItemHomeContentMultipleGalleryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, h, i));
    }

    public void executeBindings() {
        long j;
        String moduleName;
        b bVar;
        HomeMultipleVideoEntry homeMultipleVideoEntry;
        synchronized (this) {
            j = this.g;
            this.g = 0L;
        }
        k0 k0Var = ((ItemHomeContentMultipleGalleryBinding) this).d;
        long j2 = j & 3;
        b bVar2 = null;
        if (j2 != 0) {
            if (k0Var != null) {
                bVar = k0Var.e;
                homeMultipleVideoEntry = k0Var.c;
            } else {
                bVar = null;
                homeMultipleVideoEntry = null;
            }
            b bVar3 = bVar;
            moduleName = homeMultipleVideoEntry != null ? homeMultipleVideoEntry.getModuleName() : null;
            bVar2 = bVar3;
        } else {
            moduleName = null;
        }
        if (j2 != 0) {
            a.b(this.f, bVar2, false);
            TextViewBindingAdapter.setText(((ItemHomeContentMultipleGalleryBinding) this).b, moduleName);
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.g != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.g = 2L;
        }
        requestRebind();
    }

    public boolean onFieldChange(int i2, Object obj, int i3) {
        return false;
    }

    public boolean setVariable(int i2, @Nullable Object obj) {
        if (7 != i2) {
            return false;
        }
        a((k0) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        i = sparseIntArray;
        sparseIntArray.put(R.id.iv_right, 3);
        sparseIntArray.put(R.id.viewPager, 4);
    }

    public ItemHomeContentMultipleGalleryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (TextView) objArr[2], (ViewPager) objArr[4]);
        this.g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.e = linearLayout;
        linearLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        this.f = relativeLayout;
        relativeLayout.setTag(null);
        ((ItemHomeContentMultipleGalleryBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void a(@Nullable k0 k0Var) {
        ((ItemHomeContentMultipleGalleryBinding) this).d = k0Var;
        synchronized (this) {
            this.g |= 1;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }
}
