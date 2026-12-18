package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.BlockListEntry;
import n9.e1;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemHomeContentMultipleListItemSpecialListBindingImpl extends ItemHomeContentMultipleListItemSpecialListBinding {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static final ViewDataBinding.IncludedLayouts f52d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static final SparseIntArray f53e = null;

    @NonNull
    public final ImageView b;
    public long c;

    public ItemHomeContentMultipleListItemSpecialListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 1, f52d, f53e));
    }

    public void executeBindings() {
        long j;
        b bVar;
        BlockListEntry blockListEntry;
        synchronized (this) {
            j = this.c;
            this.c = 0L;
        }
        e1 e1Var = this.a;
        long j2 = j & 3;
        String banner_pic = null;
        if (j2 != 0) {
            if (e1Var != null) {
                bVar = e1Var.e;
                blockListEntry = e1Var.b;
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
        a((e1) obj);
        return true;
    }

    public ItemHomeContentMultipleListItemSpecialListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0);
        this.c = -1L;
        ImageView imageView = (ImageView) objArr[0];
        this.b = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void a(@Nullable e1 e1Var) {
        this.a = e1Var;
        synchronized (this) {
            this.c |= 1;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }
}
