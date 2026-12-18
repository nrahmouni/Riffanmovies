package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.HotNewSearchEntry;
import com.mgs.carparking.widgets.cardbanner.view.StraightImageView;
import i9.h2;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ItemHomeSearchHotSearchBindingImpl extends ItemHomeSearchHotSearchBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts h = null;

    @Nullable
    public static final SparseIntArray i;

    @NonNull
    public final RelativeLayout f;
    public long g;

    public ItemHomeSearchHotSearchBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, h, i));
    }

    public void executeBindings() {
        long j;
        String str;
        Drawable drawable;
        b bVar;
        String str2;
        HotNewSearchEntry hotNewSearchEntry;
        synchronized (this) {
            j = this.g;
            this.g = 0L;
        }
        h2 h2Var = ((ItemHomeSearchHotSearchBinding) this).e;
        long j2 = j & 3;
        String str3 = null;
        if (j2 != 0) {
            if (h2Var != null) {
                hotNewSearchEntry = h2Var.b;
                drawable = h2Var.c;
                bVar = h2Var.d;
            } else {
                hotNewSearchEntry = null;
                drawable = null;
                bVar = null;
            }
            if (hotNewSearchEntry != null) {
                String name = hotNewSearchEntry.getName();
                String vod_pic = hotNewSearchEntry.getVod_pic();
                String vod_director = hotNewSearchEntry.getVod_director();
                str = name;
                str3 = vod_pic;
                str2 = vod_director;
            } else {
                str = null;
                str2 = null;
            }
        } else {
            str = null;
            drawable = null;
            bVar = null;
            str2 = null;
        }
        if (j2 != 0) {
            a.a(((ItemHomeSearchHotSearchBinding) this).a, str3, R.drawable.ic_video_default);
            rj.a.b(this.f, bVar, false);
            TextViewBindingAdapter.setDrawableRight(((ItemHomeSearchHotSearchBinding) this).c, drawable);
            TextViewBindingAdapter.setText(((ItemHomeSearchHotSearchBinding) this).c, str);
            TextViewBindingAdapter.setText(((ItemHomeSearchHotSearchBinding) this).d, str2);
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
        a((h2) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        i = sparseIntArray;
        sparseIntArray.put(R.id.ll_top, 4);
    }

    public ItemHomeSearchHotSearchBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (StraightImageView) objArr[1], (LinearLayout) objArr[4], (TextView) objArr[2], (TextView) objArr[3]);
        this.g = -1L;
        ((ItemHomeSearchHotSearchBinding) this).a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f = relativeLayout;
        relativeLayout.setTag(null);
        ((ItemHomeSearchHotSearchBinding) this).c.setTag(null);
        ((ItemHomeSearchHotSearchBinding) this).d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void a(@Nullable h2 h2Var) {
        ((ItemHomeSearchHotSearchBinding) this).e = h2Var;
        synchronized (this) {
            this.g |= 1;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }
}
