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
import com.ruffian.library.widget.RTextView;
import oj.b;
import p9.c0;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ItemHomeRecommendMultipleListItemNewBindingImpl extends ItemHomeRecommendMultipleListItemNewBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts n = null;

    @Nullable
    public static final SparseIntArray o = null;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final TextView e;

    @NonNull
    public final RTextView f;

    @NonNull
    public final ImageView g;

    @NonNull
    public final View h;

    @NonNull
    public final ImageView i;

    @NonNull
    public final View j;

    @NonNull
    public final TextView k;

    @NonNull
    public final TextView l;
    public long m;

    public ItemHomeRecommendMultipleListItemNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, n, o));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.m != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.m = 32L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((c0) obj);
        return true;
    }

    public ItemHomeRecommendMultipleListItemNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ImageView) objArr[2], (RoundedImageView) objArr[1]);
        this.m = -1L;
        ((ItemHomeRecommendMultipleListItemNewBinding) this).a.setTag(null);
        ((ItemHomeRecommendMultipleListItemNewBinding) this).b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[10];
        this.e = textView;
        textView.setTag(null);
        RTextView rTextView = (RTextView) objArr[3];
        this.f = rTextView;
        rTextView.setTag(null);
        ImageView imageView = (ImageView) objArr[4];
        this.g = imageView;
        imageView.setTag(null);
        View view2 = (View) objArr[5];
        this.h = view2;
        view2.setTag(null);
        ImageView imageView2 = (ImageView) objArr[6];
        this.i = imageView2;
        imageView2.setTag(null);
        View view3 = (View) objArr[7];
        this.j = view3;
        view3.setTag(null);
        TextView textView2 = (TextView) objArr[8];
        this.k = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[9];
        this.l = textView3;
        textView3.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.m |= 2;
        }
        return true;
    }

    public final boolean b(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.m |= 4;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.m |= 8;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.m |= 1;
        }
        return true;
    }

    public void e(@Nullable c0 c0Var) {
        ((ItemHomeRecommendMultipleListItemNewBinding) this).c = c0Var;
        synchronized (this) {
            this.m |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c */
    /* JADX WARN: Code duplicated, block: B:35:0x0067 */
    /* JADX WARN: Code duplicated, block: B:95:0x0129 */
    public void executeBindings() {
        long j;
        long j2;
        String str;
        Drawable drawable;
        String str2;
        String vod_pic;
        b bVar;
        SpannableString spannableString;
        String str3;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        boolean z2;
        String vod_name;
        int i5;
        long j3;
        RecommandVideosEntity recommandVideosEntity;
        int i6;
        int i7;
        int vod_is_update;
        int vod_is_cam;
        synchronized (this) {
            j = this.m;
            this.m = 0L;
        }
        c0 c0Var = ((ItemHomeRecommendMultipleListItemNewBinding) this).c;
        String str4 = null;
        if ((63 & j) != 0) {
            long j4 = j & 49;
            if (j4 == 0) {
                i = 0;
            } else {
                ObservableField observableField = c0Var != null ? c0Var.g : null;
                updateRegistration(0, observableField);
                boolean zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
                if (j4 != 0) {
                    j |= zSafeUnbox ? 2048L : 1024L;
                }
                if (zSafeUnbox) {
                    i = 0;
                } else {
                    i = 8;
                }
            }
            if ((j & 50) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = c0Var != null ? c0Var.f : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.get();
                } else {
                    str2 = null;
                }
            }
            long j5 = j & 48;
            if (j5 != 0) {
                if (c0Var != null) {
                    recommandVideosEntity = c0Var.b;
                    bVar = c0Var.i;
                    drawable = c0Var.d;
                } else {
                    drawable = null;
                    recommandVideosEntity = null;
                    bVar = null;
                }
                if (recommandVideosEntity != null) {
                    vod_is_update = recommandVideosEntity.getVod_is_update();
                    int type_pid = recommandVideosEntity.getType_pid();
                    int icon_type = recommandVideosEntity.getIcon_type();
                    vod_name = recommandVideosEntity.getVod_name();
                    vod_is_cam = recommandVideosEntity.getVod_is_cam();
                    vod_pic = recommandVideosEntity.getVod_pic();
                    i6 = type_pid;
                    i7 = icon_type;
                } else {
                    vod_pic = null;
                    vod_name = null;
                    i6 = 0;
                    i7 = 0;
                    vod_is_update = 0;
                    vod_is_cam = 0;
                }
                boolean z3 = vod_is_update == 0;
                z2 = i6 != 1;
                z = i6 == 1;
                boolean z4 = i7 == 0;
                boolean z5 = vod_is_cam == 0;
                if (j5 != 0) {
                    j |= z3 ? 8192L : 4096L;
                }
                if ((j & 48) != 0) {
                    j |= z4 ? 128L : 64L;
                }
                if ((j & 48) != 0) {
                    j |= z5 ? 512L : 256L;
                }
                i3 = z3 ? 8 : 0;
                i2 = z4 ? 8 : 0;
                i5 = z5 ? 8 : 0;
                j3 = 52;
            } else {
                drawable = null;
                vod_pic = null;
                bVar = null;
                vod_name = null;
                z = false;
                i2 = 0;
                i3 = 0;
                i5 = 0;
                j3 = 52;
                z2 = false;
            }
            if ((j & j3) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField3 = c0Var != null ? c0Var.e : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    spannableString = (SpannableString) observableField3.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 56) != 0) {
                ObservableField observableField4 = c0Var != null ? c0Var.h : null;
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str4 = (String) observableField4.get();
                }
            }
            str3 = str4;
            i4 = i5;
            str = vod_name;
            j2 = 48;
        } else {
            j2 = 48;
            str = null;
            drawable = null;
            str2 = null;
            vod_pic = null;
            bVar = null;
            spannableString = null;
            str3 = null;
            i = 0;
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z2 = false;
        }
        if ((j & j2) != 0) {
            ((ItemHomeRecommendMultipleListItemNewBinding) this).a.setVisibility(i3);
            a.a(((ItemHomeRecommendMultipleListItemNewBinding) this).b, vod_pic, R.drawable.ic_video_default);
            rj.a.b(this.d, bVar, false);
            TextViewBindingAdapter.setText(this.e, str);
            this.g.setVisibility(i4);
            rj.a.a(this.h, Boolean.valueOf(z2));
            this.i.setVisibility(i2);
            ImageViewBindingAdapter.setImageDrawable(this.i, drawable);
            rj.a.a(this.j, Boolean.valueOf(z2));
            rj.a.a(this.k, Boolean.valueOf(z));
            rj.a.a(this.l, Boolean.valueOf(z2));
        }
        if ((50 & j) != 0) {
            TextViewBindingAdapter.setText(this.f, str2);
        }
        if ((49 & j) != 0) {
            this.f.setVisibility(i);
        }
        if ((52 & j) != 0) {
            TextViewBindingAdapter.setText(this.k, spannableString);
        }
        if ((j & 56) != 0) {
            TextViewBindingAdapter.setText(this.l, str3);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return d((ObservableField) obj, i2);
        }
        if (i == 1) {
            return a((ObservableField) obj, i2);
        }
        if (i == 2) {
            return b((ObservableField) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return c((ObservableField) obj, i2);
    }
}
