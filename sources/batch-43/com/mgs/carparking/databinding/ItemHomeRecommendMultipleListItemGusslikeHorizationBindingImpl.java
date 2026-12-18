package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
import p9.y;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemHomeRecommendMultipleListItemGusslikeHorizationBindingImpl extends ItemHomeRecommendMultipleListItemGusslikeHorizationBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts m = null;

    @Nullable
    public static final SparseIntArray n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f58d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f59e;

    @NonNull
    public final RelativeLayout f;

    @NonNull
    public final ImageView g;

    @NonNull
    public final View h;

    @NonNull
    public final TextView i;

    @NonNull
    public final TextView j;

    @NonNull
    public final TextView k;
    public long l;

    public ItemHomeRecommendMultipleListItemGusslikeHorizationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, m, n));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.l != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.l = 16L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        d((y) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.put(R.id.rl_top, 9);
    }

    public ItemHomeRecommendMultipleListItemGusslikeHorizationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (RoundedImageView) objArr[3], (RelativeLayout) objArr[9]);
        this.l = -1L;
        this.a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f58d = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.f59e = imageView;
        imageView.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[2];
        this.f = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView2 = (ImageView) objArr[4];
        this.g = imageView2;
        imageView2.setTag(null);
        View view2 = (View) objArr[5];
        this.h = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[6];
        this.i = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[7];
        this.j = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[8];
        this.k = textView3;
        textView3.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 1;
        }
        return true;
    }

    public final boolean b(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 2;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 4;
        }
        return true;
    }

    public void d(@Nullable y yVar) {
        this.c = yVar;
        synchronized (this) {
            this.l |= 8;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf */
    public void executeBindings() {
        long j;
        long j2;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        String vod_name;
        b bVar;
        Drawable drawable;
        Boolean bool;
        SpannableString spannableString;
        String str;
        String vod_pic;
        RecommandVideosEntity recommandVideosEntity;
        int i2;
        int i3;
        synchronized (this) {
            j = this.l;
            this.l = 0L;
        }
        y yVar = this.c;
        if ((31 & j) != 0) {
            long j4 = j & 24;
            if (j4 != 0) {
                if (yVar != null) {
                    recommandVideosEntity = yVar.b;
                    bVar = yVar.h;
                    drawable = yVar.d;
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
                boolean z4 = i3 == 0;
                if (j4 != 0) {
                    j |= z4 ? 64L : 32L;
                }
                i = z4 ? 8 : 0;
            } else {
                i = 0;
                z = false;
                z2 = false;
                bVar = null;
                drawable = null;
                vod_pic = null;
                vod_name = null;
            }
            if ((j & 25) != 0) {
                ObservableField observableField = yVar != null ? yVar.g : null;
                updateRegistration(0, observableField);
                bool = observableField != null ? (Boolean) observableField.get() : null;
                z3 = !ViewDataBinding.safeUnbox(bool);
            } else {
                z3 = false;
                bool = null;
            }
            if ((j & 26) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField2 = yVar != null ? yVar.e : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    spannableString = (SpannableString) observableField2.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 28) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = yVar != null ? yVar.f : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.get();
                } else {
                    str = null;
                }
            }
            j2 = 24;
        } else {
            j2 = 24;
            i = 0;
            z = false;
            z2 = false;
            z3 = false;
            vod_name = null;
            bVar = null;
            drawable = null;
            bool = null;
            spannableString = null;
            str = null;
            vod_pic = null;
        }
        if ((j & j2) != 0) {
            a.a(this.a, vod_pic, R.drawable.ic_video_default);
            rj.a.b(this.f58d, bVar, false);
            this.g.setVisibility(i);
            ImageViewBindingAdapter.setImageDrawable(this.g, drawable);
            rj.a.a(this.h, Boolean.valueOf(z2));
            rj.a.a(this.i, Boolean.valueOf(z));
            rj.a.a(this.j, Boolean.valueOf(z2));
            TextViewBindingAdapter.setText(this.k, vod_name);
        }
        if ((25 & j) != 0) {
            rj.a.a(this.f59e, bool);
            rj.a.a(this.f, Boolean.valueOf(z3));
        }
        if ((26 & j) != 0) {
            TextViewBindingAdapter.setText(this.i, spannableString);
        }
        if ((j & 28) != 0) {
            TextViewBindingAdapter.setText(this.j, str);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return a((ObservableField) obj, i2);
        }
        if (i == 1) {
            return b((ObservableField) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return c((ObservableField) obj, i2);
    }
}
