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
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.vungle.mediation.R;
import i9.p0;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ItemChannnelSearchResultBindingImpl extends ItemChannnelSearchResultBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts j = null;

    @Nullable
    public static final SparseIntArray k = null;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final ImageView e;

    @NonNull
    public final View f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;
    public long i;

    public ItemChannnelSearchResultBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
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
        c((p0) obj);
        return true;
    }

    public ItemChannnelSearchResultBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (RoundedImageView) objArr[1], (TextView) objArr[6]);
        this.i = -1L;
        ((ItemChannnelSearchResultBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.e = imageView;
        imageView.setTag(null);
        View view2 = (View) objArr[3];
        this.f = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.g = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[5];
        this.h = textView2;
        textView2.setTag(null);
        ((ItemChannnelSearchResultBinding) this).b.setTag(null);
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

    public void c(@Nullable p0 p0Var) {
        ((ItemChannnelSearchResultBinding) this).c = p0Var;
        synchronized (this) {
            this.i |= 4;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008b */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa */
    public void executeBindings() {
        long j2;
        long j3;
        int i;
        boolean z;
        boolean z2;
        SpannableString spannableString;
        String str;
        Drawable drawable;
        b bVar;
        String vod_pic;
        String str2;
        RecommandVideosEntity recommandVideosEntity;
        int i2;
        int topType;
        synchronized (this) {
            j2 = this.i;
            this.i = 0L;
        }
        p0 p0Var = ((ItemChannnelSearchResultBinding) this).c;
        if ((15 & j2) != 0) {
            long j4 = j2 & 12;
            if (j4 != 0) {
                if (p0Var != null) {
                    recommandVideosEntity = p0Var.b;
                    drawable = p0Var.c;
                    bVar = p0Var.f;
                } else {
                    drawable = null;
                    bVar = null;
                    recommandVideosEntity = null;
                }
                if (recommandVideosEntity != null) {
                    vod_pic = recommandVideosEntity.getVod_pic();
                    int type_pid = recommandVideosEntity.getType_pid();
                    String vod_name = recommandVideosEntity.getVod_name();
                    topType = recommandVideosEntity.getTopType();
                    i2 = type_pid;
                    str = vod_name;
                } else {
                    i2 = 0;
                    topType = 0;
                    str = null;
                    vod_pic = null;
                }
                z2 = i2 != 1;
                z = i2 == 1;
                boolean z3 = topType == 0;
                if (j4 != 0) {
                    j2 |= z3 ? 32L : 16L;
                }
                i = z3 ? 8 : 0;
            } else {
                i = 0;
                z = false;
                z2 = false;
                str = null;
                drawable = null;
                bVar = null;
                vod_pic = null;
            }
            if ((j2 & 13) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField = p0Var != null ? p0Var.d : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j2 & 14) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = p0Var != null ? p0Var.e : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.get();
                } else {
                    str2 = null;
                }
            }
            j3 = 12;
        } else {
            j3 = 12;
            i = 0;
            z = false;
            z2 = false;
            spannableString = null;
            str = null;
            drawable = null;
            bVar = null;
            vod_pic = null;
            str2 = null;
        }
        if ((j2 & j3) != 0) {
            a.a(((ItemChannnelSearchResultBinding) this).a, vod_pic, R.drawable.ic_video_default);
            rj.a.b(this.d, bVar, false);
            this.e.setVisibility(i);
            ImageViewBindingAdapter.setImageDrawable(this.e, drawable);
            rj.a.a(this.f, Boolean.valueOf(z2));
            rj.a.a(this.g, Boolean.valueOf(z));
            rj.a.a(this.h, Boolean.valueOf(z2));
            TextViewBindingAdapter.setText(((ItemChannnelSearchResultBinding) this).b, str);
        }
        if ((j2 & 13) != 0) {
            TextViewBindingAdapter.setText(this.g, spannableString);
        }
        if ((j2 & 14) != 0) {
            TextViewBindingAdapter.setText(this.h, str2);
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
