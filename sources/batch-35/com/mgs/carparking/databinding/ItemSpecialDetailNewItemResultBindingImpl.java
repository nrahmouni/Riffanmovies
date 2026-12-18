package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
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
import i9.w2;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ItemSpecialDetailNewItemResultBindingImpl extends ItemSpecialDetailNewItemResultBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts p = null;

    @Nullable
    public static final SparseIntArray q;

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

    @NonNull
    public final TextView l;

    @NonNull
    public final TextView m;

    @NonNull
    public final TextView n;
    public long o;

    public ItemSpecialDetailNewItemResultBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, p, q));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.o != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.o = 256L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        h((w2) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        q = sparseIntArray;
        sparseIntArray.put(R.id.rl_left, 12);
    }

    public ItemSpecialDetailNewItemResultBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (RoundedImageView) objArr[1], (RelativeLayout) objArr[12], (TextView) objArr[10], (TextView) objArr[11]);
        this.o = -1L;
        ((ItemSpecialDetailNewItemResultBinding) this).a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.g = imageView;
        imageView.setTag(null);
        View view2 = (View) objArr[3];
        this.h = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.i = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[5];
        this.j = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[6];
        this.k = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[7];
        this.l = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArr[8];
        this.m = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArr[9];
        this.n = textView6;
        textView6.setTag(null);
        ((ItemSpecialDetailNewItemResultBinding) this).c.setTag(null);
        ((ItemSpecialDetailNewItemResultBinding) this).d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 8;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 64;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 16;
        }
        return true;
    }

    public final boolean d(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 4;
        }
        return true;
    }

    public final boolean e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 32;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:69:0x00df */
    /* JADX WARN: Code duplicated, block: B:78:0x00fb */
    /* JADX WARN: Code duplicated, block: B:87:0x0117 */
    /* JADX WARN: Code duplicated, block: B:96:0x013a */
    public void executeBindings() {
        long j;
        String vod_name;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Drawable drawable;
        boolean z;
        SpannableString spannableString;
        int i;
        b bVar;
        boolean z2;
        String vod_pic;
        String str8;
        RecommandVideosEntity recommandVideosEntity;
        int type_pid;
        int icon_type;
        synchronized (this) {
            j = this.o;
            this.o = 0L;
        }
        w2 w2Var = ((ItemSpecialDetailNewItemResultBinding) this).e;
        if ((511 & j) != 0) {
            if ((j & 385) == 0) {
                str3 = null;
            } else {
                ObservableField observableField = w2Var != null ? w2Var.i : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.get();
                } else {
                    str3 = null;
                }
            }
            long j2 = j & 384;
            if (j2 != 0) {
                if (w2Var != null) {
                    recommandVideosEntity = w2Var.b;
                    bVar = w2Var.k;
                    drawable = w2Var.c;
                } else {
                    recommandVideosEntity = null;
                    drawable = null;
                    bVar = null;
                }
                if (recommandVideosEntity != null) {
                    type_pid = recommandVideosEntity.getType_pid();
                    icon_type = recommandVideosEntity.getIcon_type();
                    vod_name = recommandVideosEntity.getVod_name();
                    vod_pic = recommandVideosEntity.getVod_pic();
                } else {
                    vod_pic = null;
                    type_pid = 0;
                    icon_type = 0;
                    vod_name = null;
                }
                z2 = type_pid != 1;
                z = type_pid == 1;
                boolean z3 = icon_type == 0;
                if (j2 != 0) {
                    j |= z3 ? 1024L : 512L;
                }
                i = z3 ? 8 : 0;
            } else {
                vod_pic = null;
                drawable = null;
                z = false;
                bVar = null;
                i = 0;
                vod_name = null;
                z2 = false;
            }
            if ((j & 386) == 0) {
                str8 = null;
            } else {
                ObservableField observableField2 = w2Var != null ? w2Var.h : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str8 = (String) observableField2.get();
                } else {
                    str8 = null;
                }
            }
            if ((j & 388) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField3 = w2Var != null ? w2Var.d : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    spannableString = (SpannableString) observableField3.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 392) == 0) {
                str6 = null;
            } else {
                ObservableField observableField4 = w2Var != null ? w2Var.f : null;
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.get();
                } else {
                    str6 = null;
                }
            }
            if ((j & 400) == 0) {
                str7 = null;
            } else {
                ObservableField observableField5 = w2Var != null ? w2Var.e : null;
                updateRegistration(4, observableField5);
                if (observableField5 != null) {
                    str7 = (String) observableField5.get();
                } else {
                    str7 = null;
                }
            }
            if ((j & 416) == 0) {
                str = null;
            } else {
                ObservableField observableField6 = w2Var != null ? w2Var.j : null;
                updateRegistration(5, observableField6);
                if (observableField6 != null) {
                    str = (String) observableField6.get();
                } else {
                    str = null;
                }
            }
            if ((j & 448) == 0) {
                str2 = null;
            } else {
                ObservableField observableField7 = w2Var != null ? w2Var.g : null;
                updateRegistration(6, observableField7);
                if (observableField7 != null) {
                    str2 = (String) observableField7.get();
                } else {
                    str2 = null;
                }
            }
            String str9 = str8;
            str5 = vod_pic;
            str4 = str9;
        } else {
            vod_name = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            drawable = null;
            z = false;
            spannableString = null;
            i = 0;
            bVar = null;
            z2 = false;
        }
        if ((j & 384) != 0) {
            a.a(((ItemSpecialDetailNewItemResultBinding) this).a, str5, R.drawable.ic_video_default);
            rj.a.b(this.f, bVar, false);
            this.g.setVisibility(i);
            ImageViewBindingAdapter.setImageDrawable(this.g, drawable);
            rj.a.a(this.h, Boolean.valueOf(z2));
            rj.a.a(this.i, Boolean.valueOf(z));
            rj.a.a(this.j, Boolean.valueOf(z2));
            TextViewBindingAdapter.setText(this.k, vod_name);
        }
        if ((j & 388) != 0) {
            TextViewBindingAdapter.setText(this.i, spannableString);
        }
        if ((416 & j) != 0) {
            TextViewBindingAdapter.setText(this.j, str);
        }
        if ((400 & j) != 0) {
            TextViewBindingAdapter.setText(this.l, str7);
        }
        if ((392 & j) != 0) {
            TextViewBindingAdapter.setText(this.m, str6);
        }
        if ((j & 385) != 0) {
            TextViewBindingAdapter.setText(this.n, str3);
        }
        if ((448 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemSpecialDetailNewItemResultBinding) this).c, str2);
        }
        if ((j & 386) != 0) {
            TextViewBindingAdapter.setText(((ItemSpecialDetailNewItemResultBinding) this).d, str4);
        }
    }

    public final boolean f(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 1;
        }
        return true;
    }

    public final boolean g(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 2;
        }
        return true;
    }

    public void h(@Nullable w2 w2Var) {
        ((ItemSpecialDetailNewItemResultBinding) this).e = w2Var;
        synchronized (this) {
            this.o |= 128;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return f((ObservableField) obj, i2);
            case 1:
                return g((ObservableField) obj, i2);
            case 2:
                return d((ObservableField) obj, i2);
            case 3:
                return a((ObservableField) obj, i2);
            case 4:
                return c((ObservableField) obj, i2);
            case 5:
                return e((ObservableField) obj, i2);
            case 6:
                return b((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
