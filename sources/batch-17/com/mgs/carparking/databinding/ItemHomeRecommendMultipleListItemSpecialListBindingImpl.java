package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import oj.b;
import p9.o0;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ItemHomeRecommendMultipleListItemSpecialListBindingImpl extends ItemHomeRecommendMultipleListItemSpecialListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts d = null;

    @Nullable
    public static final SparseIntArray e = null;

    @NonNull
    public final RoundedImageView b;
    public long c;

    public ItemHomeRecommendMultipleListItemSpecialListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 1, d, e));
    }

    public void executeBindings() {
        long j;
        b bVar;
        BlockListEntry blockListEntry;
        synchronized (this) {
            j = this.c;
            this.c = 0L;
        }
        o0 o0Var = ((ItemHomeRecommendMultipleListItemSpecialListBinding) this).a;
        long j2 = j & 3;
        String banner_pic = null;
        if (j2 != 0) {
            if (o0Var != null) {
                bVar = o0Var.d;
                blockListEntry = o0Var.b;
            } else {
                bVar = null;
                blockListEntry = null;
            }
            if (blockListEntry != null) {
                banner_pic = blockListEntry.getBanner_pic();
            }
        } else {
            bVar = null;
        }
        if (j2 != 0) {
            a.a(this.b, banner_pic, R.drawable.ic_video_default_smart_horiz);
            rj.a.b(this.b, bVar, false);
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
        a((o0) obj);
        return true;
    }

    public ItemHomeRecommendMultipleListItemSpecialListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0);
        this.c = -1L;
        RoundedImageView roundedImageView = (RoundedImageView) objArr[0];
        this.b = roundedImageView;
        roundedImageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void a(@Nullable o0 o0Var) {
        ((ItemHomeRecommendMultipleListItemSpecialListBinding) this).a = o0Var;
        synchronized (this) {
            this.c |= 1;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }
}
