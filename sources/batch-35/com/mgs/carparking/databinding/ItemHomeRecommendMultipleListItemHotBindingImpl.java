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
import oj.b;
import p9.j;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ItemHomeRecommendMultipleListItemHotBindingImpl extends ItemHomeRecommendMultipleListItemHotBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts k = null;

    @Nullable
    public static final SparseIntArray l = null;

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

    @NonNull
    public final TextView i;
    public long j;

    public ItemHomeRecommendMultipleListItemHotBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, k, l));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.j != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.j = 8L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        c((j) obj);
        return true;
    }

    public ItemHomeRecommendMultipleListItemHotBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (RoundedImageView) objArr[1]);
        this.j = -1L;
        ((ItemHomeRecommendMultipleListItemHotBinding) this).a.setTag(null);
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
        TextView textView4 = (TextView) objArr[7];
        this.i = textView4;
        textView4.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 1;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 2;
        }
        return true;
    }

    public void c(@Nullable j jVar) {
        ((ItemHomeRecommendMultipleListItemHotBinding) this).b = jVar;
        synchronized (this) {
            this.j |= 4;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0094 */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2 */
    public void executeBindings() {
        long j;
        long j2;
        int i;
        boolean z;
        boolean z2;
        String vod_name;
        String str;
        SpannableString spannableString;
        String str2;
        b bVar;
        Drawable drawable;
        String vod_pic;
        RecommandVideosEntity recommandVideosEntity;
        int i2;
        int icon_type;
        synchronized (this) {
            j = this.j;
            this.j = 0L;
        }
        j jVar = ((ItemHomeRecommendMultipleListItemHotBinding) this).b;
        if ((15 & j) != 0) {
            long j3 = j & 12;
            if (j3 != 0) {
                if (jVar != null) {
                    recommandVideosEntity = jVar.b;
                    bVar = jVar.g;
                    drawable = jVar.c;
                } else {
                    bVar = null;
                    drawable = null;
                    recommandVideosEntity = null;
                }
                if (recommandVideosEntity != null) {
                    int type_pid = recommandVideosEntity.getType_pid();
                    String remarks = recommandVideosEntity.getRemarks();
                    icon_type = recommandVideosEntity.getIcon_type();
                    vod_name = recommandVideosEntity.getVod_name();
                    vod_pic = recommandVideosEntity.getVod_pic();
                    i2 = type_pid;
                    str = remarks;
                } else {
                    i2 = 0;
                    icon_type = 0;
                    str = null;
                    vod_pic = null;
                    vod_name = null;
                }
                z2 = i2 != 1;
                z = i2 == 1;
                boolean z3 = icon_type == 0;
                if (j3 != 0) {
                    j |= z3 ? 32L : 16L;
                }
                i = z3 ? 8 : 0;
            } else {
                i = 0;
                z = false;
                z2 = false;
                str = null;
                bVar = null;
                drawable = null;
                vod_pic = null;
                vod_name = null;
            }
            if ((j & 13) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField = jVar != null ? jVar.d : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 14) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = jVar != null ? jVar.e : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.get();
                } else {
                    str2 = null;
                }
            }
            j2 = 12;
        } else {
            j2 = 12;
            i = 0;
            z = false;
            z2 = false;
            vod_name = null;
            str = null;
            spannableString = null;
            str2 = null;
            bVar = null;
            drawable = null;
            vod_pic = null;
        }
        if ((j2 & j) != 0) {
            a.a(((ItemHomeRecommendMultipleListItemHotBinding) this).a, vod_pic, R.drawable.ic_video_default_smart_horiz);
            rj.a.b(this.c, bVar, false);
            this.d.setVisibility(i);
            ImageViewBindingAdapter.setImageDrawable(this.d, drawable);
            rj.a.a(this.e, Boolean.valueOf(z2));
            rj.a.a(this.f, Boolean.valueOf(z));
            rj.a.a(this.g, Boolean.valueOf(z2));
            TextViewBindingAdapter.setText(this.h, vod_name);
            TextViewBindingAdapter.setText(this.i, str);
        }
        if ((13 & j) != 0) {
            TextViewBindingAdapter.setText(this.f, spannableString);
        }
        if ((j & 14) != 0) {
            TextViewBindingAdapter.setText(this.g, str2);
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
