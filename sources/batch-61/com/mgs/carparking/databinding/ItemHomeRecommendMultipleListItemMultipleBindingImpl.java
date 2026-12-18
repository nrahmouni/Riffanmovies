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
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import oj.b;
import p9.a0;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemHomeRecommendMultipleListItemMultipleBindingImpl extends ItemHomeRecommendMultipleListItemMultipleBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts j = null;

    @Nullable
    public static final SparseIntArray k = null;

    @NonNull
    public final LinearLayout c;

    @NonNull
    public final ImageView d;

    @NonNull
    public final View e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;
    public long i;

    public ItemHomeRecommendMultipleListItemMultipleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, j, k));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.i != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.i = 8L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        c((a0) obj);
        return true;
    }

    public ItemHomeRecommendMultipleListItemMultipleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (RoundedImageView) objArr[1]);
        this.i = -1L;
        ((ItemHomeRecommendMultipleListItemMultipleBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.c = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.d = imageView;
        imageView.setTag(null);
        View view2 = (View) objArr[3];
        this.e = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.f = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[5];
        this.g = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[6];
        this.h = textView3;
        textView3.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 1;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 2;
        }
        return true;
    }

    public void c(@Nullable a0 a0Var) {
        ((ItemHomeRecommendMultipleListItemMultipleBinding) this).b = a0Var;
        synchronized (this) {
            this.i |= 4;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008b */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9 */
    public void executeBindings() {
        long j2;
        long j3;
        int i;
        boolean z;
        boolean z2;
        String vod_name;
        SpannableString spannableString;
        b bVar;
        Drawable drawable;
        String vod_pic;
        String str;
        RecommandVideosEntity recommandVideosEntity;
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.i;
            this.i = 0L;
        }
        a0 a0Var = ((ItemHomeRecommendMultipleListItemMultipleBinding) this).b;
        if ((15 & j2) != 0) {
            long j4 = j2 & 12;
            if (j4 != 0) {
                if (a0Var != null) {
                    recommandVideosEntity = a0Var.b;
                    bVar = a0Var.g;
                    drawable = a0Var.d;
                } else {
                    bVar = null;
                    drawable = null;
                    recommandVideosEntity = null;
                }
                if (recommandVideosEntity != null) {
                    int type_pid = recommandVideosEntity.getType_pid();
                    int icon_type = recommandVideosEntity.getIcon_type();
                    vod_name = recommandVideosEntity.getVod_name();
                    vod_pic = recommandVideosEntity.getVod_pic();
                    i2 = type_pid;
                    i3 = icon_type;
                } else {
                    i2 = 0;
                    i3 = 0;
                    vod_pic = null;
                    vod_name = null;
                }
                z2 = i2 != 1;
                z = i2 == 1;
                boolean z3 = i3 == 0;
                if (j4 != 0) {
                    j2 |= z3 ? 32L : 16L;
                }
                i = z3 ? 8 : 0;
            } else {
                i = 0;
                z = false;
                z2 = false;
                bVar = null;
                drawable = null;
                vod_pic = null;
                vod_name = null;
            }
            if ((j2 & 13) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField = a0Var != null ? a0Var.e : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j2 & 14) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = a0Var != null ? a0Var.f : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.get();
                } else {
                    str = null;
                }
            }
            j3 = 12;
        } else {
            j3 = 12;
            i = 0;
            z = false;
            z2 = false;
            vod_name = null;
            spannableString = null;
            bVar = null;
            drawable = null;
            vod_pic = null;
            str = null;
        }
        if ((j2 & j3) != 0) {
            a.a(((ItemHomeRecommendMultipleListItemMultipleBinding) this).a, vod_pic, R.drawable.ic_video_default);
            rj.a.b(this.c, bVar, false);
            this.d.setVisibility(i);
            ImageViewBindingAdapter.setImageDrawable(this.d, drawable);
            rj.a.a(this.e, Boolean.valueOf(z2));
            rj.a.a(this.f, Boolean.valueOf(z));
            rj.a.a(this.g, Boolean.valueOf(z2));
            TextViewBindingAdapter.setText(this.h, vod_name);
        }
        if ((j2 & 13) != 0) {
            TextViewBindingAdapter.setText(this.f, spannableString);
        }
        if ((j2 & 14) != 0) {
            TextViewBindingAdapter.setText(this.g, str);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return a((ObservableField) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return b((ObservableField) obj, i2);
    }
}
