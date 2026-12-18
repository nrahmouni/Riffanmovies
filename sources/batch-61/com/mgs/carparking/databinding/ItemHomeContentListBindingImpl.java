package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import n9.e0;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemHomeContentListBindingImpl extends ItemHomeContentListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts g = null;

    @Nullable
    public static final SparseIntArray h = null;

    @NonNull
    public final LinearLayout c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView e;
    public long f;

    public ItemHomeContentListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, g, h));
    }

    public void executeBindings() {
        long j;
        String name;
        b bVar;
        String str;
        RecommandVideosEntity recommandVideosEntity;
        synchronized (this) {
            j = this.f;
            this.f = 0L;
        }
        e0 e0Var = ((ItemHomeContentListBinding) this).b;
        long j2 = j & 3;
        String str2 = null;
        if (j2 != 0) {
            if (e0Var != null) {
                recommandVideosEntity = e0Var.b;
                bVar = e0Var.c;
            } else {
                recommandVideosEntity = null;
                bVar = null;
            }
            if (recommandVideosEntity != null) {
                String videoDesc = recommandVideosEntity.getVideoDesc();
                String vod_pic = recommandVideosEntity.getVod_pic();
                name = recommandVideosEntity.getName();
                str = videoDesc;
                str2 = vod_pic;
            } else {
                name = null;
                str = null;
            }
        } else {
            name = null;
            bVar = null;
            str = null;
        }
        if (j2 != 0) {
            a.a(((ItemHomeContentListBinding) this).a, str2, R.drawable.ic_video_default);
            rj.a.b(this.c, bVar, false);
            TextViewBindingAdapter.setText(this.d, name);
            TextViewBindingAdapter.setText(this.e, str);
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.f = 2L;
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
        a((e0) obj);
        return true;
    }

    public ItemHomeContentListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundedImageView) objArr[1]);
        this.f = -1L;
        ((ItemHomeContentListBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.c = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.d = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[3];
        this.e = textView2;
        textView2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void a(@Nullable e0 e0Var) {
        ((ItemHomeContentListBinding) this).b = e0Var;
        synchronized (this) {
            this.f |= 1;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }
}
