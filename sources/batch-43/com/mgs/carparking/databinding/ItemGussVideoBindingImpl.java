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
import i9.s1;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemGussVideoBindingImpl extends ItemGussVideoBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts j = null;

    @Nullable
    public static final SparseIntArray k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f50d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f51e;

    @NonNull
    public final View f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;
    public long i;

    public ItemGussVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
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
        c((s1) obj);
        return true;
    }

    public ItemGussVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (RoundedImageView) objArr[1], (TextView) objArr[6]);
        this.i = -1L;
        ((ItemGussVideoBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f50d = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.f51e = imageView;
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
        ((ItemGussVideoBinding) this).b.setTag(null);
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

    public void c(@Nullable s1 s1Var) {
        ((ItemGussVideoBinding) this).c = s1Var;
        synchronized (this) {
            this.i |= 4;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0082 */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0 */
    public void executeBindings() {
        long j2;
        long j4;
        int i;
        boolean z;
        String vod_name;
        SpannableString spannableString;
        Drawable drawable;
        b bVar;
        String vod_pic;
        String str;
        RecommandVideosEntity recommandVideosEntity;
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.i;
            this.i = 0L;
        }
        s1 s1Var = ((ItemGussVideoBinding) this).c;
        if ((15 & j2) != 0) {
            long j5 = j2 & 12;
            if (j5 != 0) {
                if (s1Var != null) {
                    recommandVideosEntity = s1Var.b;
                    drawable = s1Var.c;
                    bVar = s1Var.f;
                } else {
                    drawable = null;
                    bVar = null;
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
                z = i2 != 1;
                boolean z2 = i3 == 0;
                if (j5 != 0) {
                    j2 |= z2 ? 32L : 16L;
                }
                i = z2 ? 8 : 0;
            } else {
                i = 0;
                z = false;
                drawable = null;
                bVar = null;
                vod_pic = null;
                vod_name = null;
            }
            if ((j2 & 13) == 0) {
                spannableString = null;
            } else {
                ObservableField<SpannableString> observableField = s1Var != null ? s1Var.f170d : null;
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
                ObservableField<String> observableField2 = s1Var != null ? s1Var.f171e : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.get();
                } else {
                    str = null;
                }
            }
            j4 = 12;
        } else {
            j4 = 12;
            i = 0;
            z = false;
            vod_name = null;
            spannableString = null;
            drawable = null;
            bVar = null;
            vod_pic = null;
            str = null;
        }
        if ((j2 & j4) != 0) {
            a.a(((ItemGussVideoBinding) this).a, vod_pic, R.drawable.ic_video_default);
            rj.a.b(this.f50d, bVar, false);
            this.f51e.setVisibility(i);
            ImageViewBindingAdapter.setImageDrawable(this.f51e, drawable);
            rj.a.a(this.f, Boolean.valueOf(z));
            rj.a.a(this.h, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(((ItemGussVideoBinding) this).b, vod_name);
        }
        if ((j2 & 13) != 0) {
            TextViewBindingAdapter.setText(this.g, spannableString);
        }
        if ((j2 & 14) != 0) {
            TextViewBindingAdapter.setText(this.h, str);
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
