package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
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
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.green.hand.library.widget.EmojiTextview;
import com.mgs.carparking.widgets.CircularImageView;
import com.mgs.carparking.widgets.rv.ChildRecycleView;
import i9.u0;
import i9.y0;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemVideoCommitListBindingImpl extends ItemVideoCommitListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts r = null;

    @Nullable
    public static final SparseIntArray s;

    @NonNull
    public final LinearLayout h;

    @NonNull
    public final TextView i;

    @NonNull
    public final RelativeLayout j;

    @NonNull
    public final ChildRecycleView k;

    @NonNull
    public final TextView l;

    @NonNull
    public final ImageView m;

    @NonNull
    public final LinearLayout n;

    @NonNull
    public final TextView o;

    @NonNull
    public final EmojiTextview p;
    public long q;

    public ItemVideoCommitListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, r, s));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.q != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.q = 1024L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        j((y0) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(R.id.rl_filter, 13);
        sparseIntArray.put(R.id.iv_filter, 14);
    }

    public ItemVideoCommitListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 9, (ImageView) objArr[14], (CircularImageView) objArr[1], (LinearLayout) objArr[4], (RelativeLayout) objArr[13], (TextView) objArr[6], (TextView) objArr[2]);
        this.q = -1L;
        ((ItemVideoCommitListBinding) this).b.setTag(null);
        ((ItemVideoCommitListBinding) this).c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.h = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[10];
        this.i = textView;
        textView.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[11];
        this.j = relativeLayout;
        relativeLayout.setTag(null);
        ChildRecycleView childRecycleView = (ChildRecycleView) objArr[12];
        this.k = childRecycleView;
        childRecycleView.setTag(null);
        TextView textView2 = (TextView) objArr[3];
        this.l = textView2;
        textView2.setTag(null);
        ImageView imageView = (ImageView) objArr[5];
        this.m = imageView;
        imageView.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[7];
        this.n = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView3 = (TextView) objArr[8];
        this.o = textView3;
        textView3.setTag(null);
        EmojiTextview emojiTextview = (EmojiTextview) objArr[9];
        this.p = emojiTextview;
        emojiTextview.setTag(null);
        ((ItemVideoCommitListBinding) this).e.setTag(null);
        ((ItemVideoCommitListBinding) this).f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 128;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 256;
        }
        return true;
    }

    public final boolean c(ObservableList<u0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 4;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 8;
        }
        return true;
    }

    public final boolean e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 16;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a */
    /* JADX WARN: Code duplicated, block: B:37:0x007a */
    /* JADX WARN: Code duplicated, block: B:46:0x0094 */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:64:0x00cc */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea */
    /* JADX WARN: Code duplicated, block: B:86:0x0117 */
    /* JADX WARN: Code duplicated, block: B:87:0x0119 */
    /* JADX WARN: Code duplicated, block: B:88:0x011c */
    /* JADX WARN: Code duplicated, block: B:91:0x0124 */
    /* JADX WARN: Code duplicated, block: B:92:0x0131 */
    public void executeBindings() {
        long j;
        Drawable drawable;
        SpannableStringBuilder spannableStringBuilder;
        Boolean bool;
        b bVar;
        String str;
        String str2;
        String str3;
        Boolean bool2;
        String str4;
        String str5;
        b bVar2;
        c cVar;
        ObservableList observableList;
        SpannableStringBuilder spannableStringBuilder2;
        ObservableField observableField;
        synchronized (this) {
            j = this.q;
            this.q = 0L;
        }
        y0 y0Var = ((ItemVideoCommitListBinding) this).g;
        if ((2047 & j) != 0) {
            if ((j & 1536) == 0 || y0Var == null) {
                bVar = null;
                drawable = null;
                bVar2 = null;
            } else {
                bVar = y0Var.u;
                drawable = y0Var.s;
                bVar2 = y0Var.t;
            }
            if ((j & 1537) == 0) {
                str3 = null;
            } else {
                ObservableField observableField2 = y0Var != null ? y0Var.i : null;
                updateRegistration(0, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.get();
                } else {
                    str3 = null;
                }
            }
            if ((j & 1540) != 0) {
                if (y0Var != null) {
                    cVar = y0Var.g;
                    observableList = y0Var.f;
                } else {
                    observableList = null;
                    cVar = null;
                }
                updateRegistration(2, observableList);
            } else {
                observableList = null;
                cVar = null;
            }
            if ((j & 1538) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField3 = y0Var != null ? y0Var.o : null;
                updateRegistration(1, observableField3);
                if (observableField3 != null) {
                    bool2 = (Boolean) observableField3.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 1544) == 0) {
                str4 = null;
            } else {
                ObservableField observableField4 = y0Var != null ? y0Var.l : null;
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str4 = (String) observableField4.get();
                } else {
                    str4 = null;
                }
            }
            if ((j & 1552) == 0) {
                str5 = null;
            } else {
                ObservableField observableField5 = y0Var != null ? y0Var.k : null;
                updateRegistration(4, observableField5);
                if (observableField5 != null) {
                    str5 = (String) observableField5.get();
                } else {
                    str5 = null;
                }
            }
            if ((j & 1568) == 0) {
                spannableStringBuilder2 = null;
            } else {
                ObservableField observableField6 = y0Var != null ? y0Var.q : null;
                updateRegistration(5, observableField6);
                if (observableField6 != null) {
                    spannableStringBuilder2 = (SpannableStringBuilder) observableField6.get();
                } else {
                    spannableStringBuilder2 = null;
                }
            }
            if ((j & 1600) == 0) {
                bool = null;
            } else {
                ObservableField observableField7 = y0Var != null ? y0Var.p : null;
                updateRegistration(6, observableField7);
                if (observableField7 != null) {
                    bool = (Boolean) observableField7.get();
                } else {
                    bool = null;
                }
            }
            if ((j & 1664) != 0) {
                ObservableField observableField8 = y0Var != null ? y0Var.j : null;
                updateRegistration(7, observableField8);
                String str6 = observableField8 != null ? (String) observableField8.get() : null;
                if ((j & 1792) == 0) {
                    str = null;
                } else {
                    if (y0Var != null) {
                        observableField = y0Var.h;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(8, observableField);
                    if (observableField != null) {
                        str = (String) observableField.get();
                    } else {
                        str = null;
                    }
                }
                str2 = str6;
                spannableStringBuilder = spannableStringBuilder2;
            } else {
                spannableStringBuilder2 = spannableStringBuilder2;
            }
            if ((j & 1792) == 0) {
                str = null;
            } else {
                if (y0Var != null) {
                    observableField = y0Var.h;
                } else {
                    observableField = null;
                }
                updateRegistration(8, observableField);
                if (observableField != null) {
                    str = (String) observableField.get();
                } else {
                    str = null;
                }
            }
            str2 = str6;
            spannableStringBuilder = spannableStringBuilder2;
        } else {
            drawable = null;
            spannableStringBuilder = null;
            bool = null;
            bVar = null;
            str = null;
            str2 = null;
            str3 = null;
            bool2 = null;
            str4 = null;
            str5 = null;
            bVar2 = null;
            cVar = null;
            observableList = null;
        }
        if ((j & 1664) != 0) {
            a.a(((ItemVideoCommitListBinding) this).b, str2, R.mipmap.ic_launcher_round);
        }
        if ((j & 1536) != 0) {
            rj.a.b(((ItemVideoCommitListBinding) this).c, bVar, false);
            ImageViewBindingAdapter.setImageDrawable(this.m, drawable);
            rj.a.b(this.n, bVar2, false);
            rj.a.b(this.p, bVar2, false);
        }
        if ((j & 1538) != 0) {
            rj.a.a(this.i, bool2);
        }
        if ((1600 & j) != 0) {
            rj.a.a(this.j, bool);
        }
        if ((1024 & j) != 0) {
            ViewAdapter.b(this.k, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
            rj.a.d(this.p, Boolean.TRUE);
        }
        if ((j & 1540) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.k, cVar, observableList, null, null, null, null);
        }
        if ((j & 1537) != 0) {
            TextViewBindingAdapter.setText(this.l, str3);
        }
        if ((1552 & j) != 0) {
            TextViewBindingAdapter.setText(this.o, str5);
        }
        if ((1568 & j) != 0) {
            TextViewBindingAdapter.setText(this.p, spannableStringBuilder);
        }
        if ((1544 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemVideoCommitListBinding) this).e, str4);
        }
        if ((j & 1792) != 0) {
            TextViewBindingAdapter.setText(((ItemVideoCommitListBinding) this).f, str);
        }
    }

    public final boolean f(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 2;
        }
        return true;
    }

    public final boolean g(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 64;
        }
        return true;
    }

    public final boolean h(ObservableField<SpannableStringBuilder> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 32;
        }
        return true;
    }

    public final boolean i(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 1;
        }
        return true;
    }

    public void j(@Nullable y0 y0Var) {
        ((ItemVideoCommitListBinding) this).g = y0Var;
        synchronized (this) {
            this.q |= 512;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return i((ObservableField) obj, i2);
            case 1:
                return f((ObservableField) obj, i2);
            case 2:
                return c((ObservableList) obj, i2);
            case 3:
                return d((ObservableField) obj, i2);
            case 4:
                return e((ObservableField) obj, i2);
            case 5:
                return h((ObservableField) obj, i2);
            case 6:
                return g((ObservableField) obj, i2);
            case 7:
                return a((ObservableField) obj, i2);
            case 8:
                return b((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
