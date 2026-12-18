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
import com.mgs.carparking.widgets.OvalImageView;
import oj.b;
import p9.l;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemHomeRecommendMultipleGusslikeBindingImpl extends ItemHomeRecommendMultipleGusslikeBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts o = null;

    @Nullable
    public static final SparseIntArray p = null;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final LinearLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f56d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f57e;

    @NonNull
    public final OvalImageView f;

    @NonNull
    public final ImageView g;

    @NonNull
    public final ImageView h;

    @NonNull
    public final ImageView i;

    @NonNull
    public final View j;

    @NonNull
    public final TextView k;

    @NonNull
    public final TextView l;

    @NonNull
    public final TextView m;
    public long n;

    public ItemHomeRecommendMultipleGusslikeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, o, p));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.n != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.n = 32L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((l) obj);
        return true;
    }

    public ItemHomeRecommendMultipleGusslikeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4);
        this.n = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.b = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[1];
        this.c = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView = (TextView) objArr[10];
        this.f56d = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[11];
        this.f57e = textView2;
        textView2.setTag(null);
        OvalImageView ovalImageView = (OvalImageView) objArr[2];
        this.f = ovalImageView;
        ovalImageView.setTag(null);
        ImageView imageView = (ImageView) objArr[3];
        this.g = imageView;
        imageView.setTag(null);
        ImageView imageView2 = (ImageView) objArr[4];
        this.h = imageView2;
        imageView2.setTag(null);
        ImageView imageView3 = (ImageView) objArr[5];
        this.i = imageView3;
        imageView3.setTag(null);
        View view2 = (View) objArr[6];
        this.j = view2;
        view2.setTag(null);
        TextView textView3 = (TextView) objArr[7];
        this.k = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[8];
        this.l = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArr[9];
        this.m = textView5;
        textView5.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 2;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 8;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 1;
        }
        return true;
    }

    public void e(@Nullable l lVar) {
        ((ItemHomeRecommendMultipleGusslikeBinding) this).a = lVar;
        synchronized (this) {
            this.n |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00de */
    /* JADX WARN: Code duplicated, block: B:76:0x00fb */
    /* JADX WARN: Code duplicated, block: B:85:0x0119 */
    public void executeBindings() {
        long j;
        long j2;
        String str;
        String str2;
        b bVar;
        Boolean bool;
        SpannableString spannableString;
        String vod_pic;
        Drawable drawable;
        SpannableString spannableString2;
        String str3;
        int i;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        String remarks;
        String vod_name;
        int i5;
        SpannableString spannableString3;
        RecommandVideosEntity recommandVideosEntity;
        int i6;
        int vod_is_update;
        int icon_type;
        int vod_is_cam;
        synchronized (this) {
            j = this.n;
            this.n = 0L;
        }
        l lVar = ((ItemHomeRecommendMultipleGusslikeBinding) this).a;
        String str4 = null;
        if ((63 & j) != 0) {
            long j4 = j & 48;
            if (j4 != 0) {
                if (lVar != null) {
                    recommandVideosEntity = lVar.c;
                    drawable = lVar.h;
                    bVar = lVar.i;
                } else {
                    bVar = null;
                    recommandVideosEntity = null;
                    drawable = null;
                }
                if (recommandVideosEntity != null) {
                    vod_is_update = recommandVideosEntity.getVod_is_update();
                    int type_pid = recommandVideosEntity.getType_pid();
                    remarks = recommandVideosEntity.getRemarks();
                    icon_type = recommandVideosEntity.getIcon_type();
                    vod_name = recommandVideosEntity.getVod_name();
                    vod_is_cam = recommandVideosEntity.getVod_is_cam();
                    vod_pic = recommandVideosEntity.getVod_pic();
                    i6 = type_pid;
                } else {
                    vod_pic = null;
                    remarks = null;
                    vod_name = null;
                    i6 = 0;
                    vod_is_update = 0;
                    icon_type = 0;
                    vod_is_cam = 0;
                }
                boolean z3 = vod_is_update == 0;
                z2 = i6 != 1;
                z = i6 == 1;
                boolean z4 = icon_type == 0;
                boolean z5 = vod_is_cam == 0;
                if (j4 != 0) {
                    j |= z3 ? 2048L : 1024L;
                }
                if ((j & 48) != 0) {
                    j |= z4 ? 128L : 64L;
                }
                if ((j & 48) != 0) {
                    j |= z5 ? 512L : 256L;
                }
                i = 8;
                i2 = z3 ? 8 : 0;
                i5 = z4 ? 8 : 0;
                if (!z5) {
                    i = 0;
                }
            } else {
                bVar = null;
                vod_pic = null;
                drawable = null;
                remarks = null;
                vod_name = null;
                i = 0;
                z = false;
                i2 = 0;
                i5 = 0;
                z2 = false;
            }
            if ((j & 49) == 0) {
                bool = null;
            } else {
                ObservableField observableField = lVar != null ? lVar.g : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    bool = (Boolean) observableField.get();
                } else {
                    bool = null;
                }
            }
            if ((j & 50) == 0) {
                spannableString3 = null;
            } else {
                ObservableField observableField2 = lVar != null ? lVar.e : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    spannableString3 = (SpannableString) observableField2.get();
                } else {
                    spannableString3 = null;
                }
            }
            if ((j & 52) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField3 = lVar != null ? lVar.d : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    spannableString = (SpannableString) observableField3.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 56) != 0) {
                ObservableField observableField4 = lVar != null ? lVar.f : null;
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str4 = (String) observableField4.get();
                }
            }
            spannableString2 = spannableString3;
            str3 = str4;
            str = remarks;
            i3 = i5;
            str2 = vod_name;
            j2 = 48;
        } else {
            j2 = 48;
            str = null;
            str2 = null;
            bVar = null;
            bool = null;
            spannableString = null;
            vod_pic = null;
            drawable = null;
            spannableString2 = null;
            str3 = null;
            i = 0;
            z = false;
            i2 = 0;
            i3 = 0;
            z2 = false;
        }
        if ((j & j2) != 0) {
            a.b(this.c, bVar, false);
            TextViewBindingAdapter.setText(this.f57e, str);
            qj.a.a(this.f, vod_pic, R.drawable.ic_default_varical);
            this.g.setVisibility(i3);
            ImageViewBindingAdapter.setImageDrawable(this.g, drawable);
            this.h.setVisibility(i2);
            this.i.setVisibility(i);
            a.a(this.j, Boolean.valueOf(z2));
            a.a(this.k, Boolean.valueOf(z));
            a.a(this.l, Boolean.valueOf(z2));
            TextViewBindingAdapter.setText(this.m, str2);
        }
        if ((52 & j) != 0) {
            TextViewBindingAdapter.setText(this.f56d, spannableString);
        }
        if ((49 & j) != 0) {
            a.a(this.f57e, bool);
        }
        if ((50 & j) != 0) {
            TextViewBindingAdapter.setText(this.k, spannableString2);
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
            return b((ObservableField) obj, i2);
        }
        if (i == 2) {
            return a((ObservableField) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return c((ObservableField) obj, i2);
    }
}
