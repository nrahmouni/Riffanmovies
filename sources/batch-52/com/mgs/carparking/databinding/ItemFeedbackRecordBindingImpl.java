package com.mgs.carparking.databinding;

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
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.FeedbackRecordEntry;
import com.mgs.carparking.widgets.CircularImageView;
import i9.o1;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ItemFeedbackRecordBindingImpl extends ItemFeedbackRecordBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts l = null;

    @Nullable
    public static final SparseIntArray m;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final View e;

    @NonNull
    public final TextView f;

    @NonNull
    public final CircularImageView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final RelativeLayout i;

    @NonNull
    public final TextView j;
    public long k;

    public ItemFeedbackRecordBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, l, m));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.k != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.k = 32L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((o1) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        m = sparseIntArray;
        sparseIntArray.put(R.id.iv_right, 7);
        sparseIntArray.put(R.id.iv_left, 8);
    }

    public ItemFeedbackRecordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ImageView) objArr[8], (ImageView) objArr[7]);
        this.k = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        View view2 = (View) objArr[1];
        this.e = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f = textView;
        textView.setTag(null);
        CircularImageView circularImageView = (CircularImageView) objArr[3];
        this.g = circularImageView;
        circularImageView.setTag(null);
        TextView textView2 = (TextView) objArr[4];
        this.h = textView2;
        textView2.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[5];
        this.i = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView3 = (TextView) objArr[6];
        this.j = textView3;
        textView3.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 8;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 4;
        }
        return true;
    }

    public final boolean c(ObservableField<SpannableStringBuilder> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 2;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 1;
        }
        return true;
    }

    public void e(@Nullable o1 o1Var) {
        ((ItemFeedbackRecordBinding) this).c = o1Var;
        synchronized (this) {
            this.k |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039 */
    /* JADX WARN: Code duplicated, block: B:24:0x0053 */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 */
    /* JADX WARN: Code duplicated, block: B:42:0x008d */
    public void executeBindings() {
        long j;
        String str;
        Boolean bool;
        String str2;
        Boolean bool2;
        SpannableStringBuilder spannableStringBuilder;
        long j2;
        String content;
        String create_at;
        Boolean bool3;
        synchronized (this) {
            j = this.k;
            this.k = 0L;
        }
        o1 o1Var = ((ItemFeedbackRecordBinding) this).c;
        String str3 = null;
        if ((63 & j) != 0) {
            if ((j & 49) == 0) {
                bool = null;
            } else {
                ObservableField observableField = o1Var != null ? o1Var.d : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    bool = (Boolean) observableField.get();
                } else {
                    bool = null;
                }
            }
            if ((j & 48) == 0) {
                content = null;
                create_at = null;
            } else {
                FeedbackRecordEntry feedbackRecordEntry = o1Var != null ? o1Var.c : null;
                if (feedbackRecordEntry != null) {
                    create_at = feedbackRecordEntry.getCreate_at();
                    content = feedbackRecordEntry.getContent();
                } else {
                    content = null;
                    create_at = null;
                }
            }
            if ((j & 50) == 0) {
                spannableStringBuilder = null;
            } else {
                ObservableField observableField2 = o1Var != null ? o1Var.g : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    spannableStringBuilder = (SpannableStringBuilder) observableField2.get();
                } else {
                    spannableStringBuilder = null;
                }
            }
            if ((j & 52) == 0) {
                bool3 = null;
            } else {
                ObservableField observableField3 = o1Var != null ? o1Var.e : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    bool3 = (Boolean) observableField3.get();
                } else {
                    bool3 = null;
                }
            }
            if ((j & 56) != 0) {
                ObservableField observableField4 = o1Var != null ? o1Var.f : null;
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str3 = (String) observableField4.get();
                }
            }
            bool2 = bool3;
            str = create_at;
            str2 = str3;
            j2 = 49;
        } else {
            str = null;
            bool = null;
            str2 = null;
            bool2 = null;
            spannableStringBuilder = null;
            j2 = 49;
            content = null;
        }
        if ((j & j2) != 0) {
            a.a(this.e, bool);
        }
        if ((48 & j) != 0) {
            TextViewBindingAdapter.setText(this.f, str);
            TextViewBindingAdapter.setText(this.h, content);
        }
        if ((j & 56) != 0) {
            qj.a.a(this.g, str2, R.drawable.ic_avatar_login_default);
        }
        if ((52 & j) != 0) {
            a.a(this.i, bool2);
        }
        if ((50 & j) != 0) {
            TextViewBindingAdapter.setText(this.j, spannableStringBuilder);
        }
        if ((j & 32) != 0) {
            a.d(this.j, Boolean.TRUE);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return d((ObservableField) obj, i2);
        }
        if (i == 1) {
            return c((ObservableField) obj, i2);
        }
        if (i == 2) {
            return b((ObservableField) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
