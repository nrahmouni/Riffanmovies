package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.model.DOWNLOADCOMPLETEVIEWMODEL;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import i9.c1;
import java.util.List;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemDownnloadCompleteVideoBindingImpl extends ItemDownnloadCompleteVideoBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts k = null;

    @Nullable
    public static final SparseIntArray l = null;

    @NonNull
    public final LinearLayout c;

    @NonNull
    public final CheckBox d;

    @NonNull
    public final RoundedImageView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;
    public InverseBindingListener i;
    public long j;

    public class a implements InverseBindingListener {
        public a() {
        }

        public void onChange() {
            boolean zIsChecked = ItemDownnloadCompleteVideoBindingImpl.this.d.isChecked();
            c1 c1Var = ((ItemDownnloadCompleteVideoBinding) ItemDownnloadCompleteVideoBindingImpl.this).b;
            if (c1Var != null) {
                ObservableField observableField = c1Var.b;
                if (observableField != null) {
                    observableField.set(Boolean.valueOf(zIsChecked));
                }
            }
        }
    }

    public ItemDownnloadCompleteVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, k, l));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.j != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.j = 64L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        g((c1) obj);
        return true;
    }

    public ItemDownnloadCompleteVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (RelativeLayout) objArr[1]);
        this.i = new a();
        this.j = -1L;
        ((ItemDownnloadCompleteVideoBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.c = linearLayout;
        linearLayout.setTag(null);
        CheckBox checkBox = (CheckBox) objArr[2];
        this.d = checkBox;
        checkBox.setTag(null);
        RoundedImageView roundedImageView = (RoundedImageView) objArr[3];
        this.e = roundedImageView;
        roundedImageView.setTag(null);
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

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 1;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 16;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 2;
        }
        return true;
    }

    public final boolean e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004a */
    /* JADX WARN: Code duplicated, block: B:60:0x00af */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7 */
    public void executeBindings() {
        long j;
        int i;
        boolean zSafeUnbox;
        String str;
        b bVar;
        String coverUrl;
        b bVar2;
        String str2;
        String str3;
        b bVar3;
        List list;
        synchronized (this) {
            j = this.j;
            this.j = 0L;
        }
        c1 c1Var = ((ItemDownnloadCompleteVideoBinding) this).b;
        if ((127 & j) != 0) {
            long j2 = j & 104;
            if (j2 == 0) {
                i = 0;
            } else {
                DOWNLOADCOMPLETEVIEWMODEL downloadcompleteviewmodel = c1Var != null ? c1Var.c : null;
                ObservableBoolean observableBoolean = downloadcompleteviewmodel != null ? downloadcompleteviewmodel.g : null;
                updateRegistration(3, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.get() : false;
                if (j2 != 0) {
                    j |= z ? 256L : 128L;
                }
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
            }
            if ((j & 96) != 0) {
                if (c1Var != null) {
                    bVar = c1Var.i;
                    list = c1Var.d;
                    bVar2 = c1Var.j;
                    bVar3 = c1Var.h;
                } else {
                    bVar = null;
                    list = null;
                    bVar2 = null;
                    bVar3 = null;
                }
                VideoDownloadEntity videoDownloadEntity = list != null ? (VideoDownloadEntity) list.get(0) : null;
                coverUrl = videoDownloadEntity != null ? videoDownloadEntity.getCoverUrl() : null;
            } else {
                bVar = null;
                coverUrl = null;
                bVar2 = null;
                bVar3 = null;
            }
            if ((j & 97) != 0) {
                ObservableField observableField = c1Var != null ? c1Var.b : null;
                updateRegistration(0, observableField);
                zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j & 98) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = c1Var != null ? c1Var.g : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 100) == 0) {
                str3 = null;
            } else {
                ObservableField observableField3 = c1Var != null ? c1Var.e : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.get();
                } else {
                    str3 = null;
                }
            }
            if ((j & 112) == 0) {
                str = null;
            } else {
                ObservableField observableField4 = c1Var != null ? c1Var.f : null;
                updateRegistration(4, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.get();
                } else {
                    str = null;
                }
            }
        } else {
            i = 0;
            zSafeUnbox = false;
            str = null;
            bVar = null;
            coverUrl = null;
            bVar2 = null;
            str2 = null;
            str3 = null;
            bVar3 = null;
        }
        if ((j & 104) != 0) {
            ((ItemDownnloadCompleteVideoBinding) this).a.setVisibility(i);
        }
        if ((j & 96) != 0) {
            rj.a.b(((ItemDownnloadCompleteVideoBinding) this).a, bVar, false);
            rj.a.c(this.c, bVar3);
            rj.a.b(this.c, bVar2, false);
            qj.a.a(this.e, coverUrl, R.drawable.ic_video_default);
        }
        if ((97 & j) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.d, zSafeUnbox);
        }
        if ((64 & j) != 0) {
            CompoundButtonBindingAdapter.setListeners(this.d, null, this.i);
        }
        if ((98 & j) != 0) {
            TextViewBindingAdapter.setText(this.f, str2);
        }
        if ((112 & j) != 0) {
            TextViewBindingAdapter.setText(this.g, str);
        }
        if ((j & 100) != 0) {
            TextViewBindingAdapter.setText(this.h, str3);
        }
    }

    public final boolean f(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 8;
        }
        return true;
    }

    public void g(@Nullable c1 c1Var) {
        ((ItemDownnloadCompleteVideoBinding) this).b = c1Var;
        synchronized (this) {
            this.j |= 32;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i == 1) {
            return d((ObservableField) obj, i2);
        }
        if (i == 2) {
            return e((ObservableField) obj, i2);
        }
        if (i == 3) {
            return f((ObservableBoolean) obj, i2);
        }
        if (i != 4) {
            return false;
        }
        return c((ObservableField) obj, i2);
    }
}
