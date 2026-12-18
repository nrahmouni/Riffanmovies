package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.mgs.carparking.model.DOWNLOADCOMPLETEVIEWMODEL;
import i9.c1;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class FragmentDownloadCompleteBindingImpl extends FragmentDownloadCompleteBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts k = null;

    @Nullable
    public static final SparseIntArray l = null;

    @NonNull
    public final RelativeLayout d;

    @NonNull
    public final RecyclerView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final LinearLayout g;

    @NonNull
    public final TextView h;

    @NonNull
    public final TextView i;
    public long j;

    public FragmentDownloadCompleteBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, k, l));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.j != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.j = 128L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        g((DOWNLOADCOMPLETEVIEWMODEL) obj);
        return true;
    }

    public FragmentDownloadCompleteBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (TextView) objArr[3], (TextView) objArr[4]);
        this.j = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.d = relativeLayout;
        relativeLayout.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[1];
        this.e = recyclerView;
        recyclerView.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f = textView;
        textView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[5];
        this.g = linearLayout;
        linearLayout.setTag(null);
        TextView textView2 = (TextView) objArr[6];
        this.h = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[7];
        this.i = textView3;
        textView3.setTag(null);
        ((FragmentDownloadCompleteBinding) this).a.setTag(null);
        ((FragmentDownloadCompleteBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 16;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 32;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 1;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 4;
        }
        return true;
    }

    public final boolean e(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 8;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 */
    /* JADX WARN: Code duplicated, block: B:37:0x0075 */
    /* JADX WARN: Code duplicated, block: B:46:0x008d */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:64:0x00ca */
    public void executeBindings() {
        long j;
        String str;
        String str2;
        Boolean bool;
        b bVar;
        b bVar2;
        boolean z;
        String str3;
        c cVar;
        ObservableList observableList;
        ObservableList observableList2;
        c cVar2;
        Boolean bool2;
        synchronized (this) {
            j = this.j;
            this.j = 0L;
        }
        DOWNLOADCOMPLETEVIEWMODEL downloadcompleteviewmodel = ((FragmentDownloadCompleteBinding) this).c;
        if ((255 & j) != 0) {
            if ((j & 193) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = downloadcompleteviewmodel != null ? downloadcompleteviewmodel.h : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 194) != 0) {
                if (downloadcompleteviewmodel != null) {
                    cVar2 = downloadcompleteviewmodel.l;
                    observableList2 = downloadcompleteviewmodel.k;
                } else {
                    observableList2 = null;
                    cVar2 = null;
                }
                updateRegistration(1, observableList2);
            } else {
                observableList2 = null;
                cVar2 = null;
            }
            if ((j & 192) == 0 || downloadcompleteviewmodel == null) {
                bVar = null;
                bVar2 = null;
            } else {
                bVar = downloadcompleteviewmodel.n;
                bVar2 = downloadcompleteviewmodel.m;
            }
            if ((j & 196) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField2 = downloadcompleteviewmodel != null ? downloadcompleteviewmodel.i : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    bool2 = (Boolean) observableField2.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 200) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = downloadcompleteviewmodel != null ? downloadcompleteviewmodel.g : null;
                updateRegistration(3, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.get();
                } else {
                    z = false;
                }
            }
            if ((j & 208) == 0) {
                str3 = null;
            } else {
                ObservableField observableField3 = downloadcompleteviewmodel != null ? downloadcompleteviewmodel.e : null;
                updateRegistration(4, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.get();
                } else {
                    str3 = null;
                }
            }
            if ((j & 224) == 0) {
                observableList = observableList2;
                cVar = cVar2;
                bool = bool2;
                str = null;
            } else {
                ObservableField observableField4 = downloadcompleteviewmodel != null ? downloadcompleteviewmodel.f : null;
                updateRegistration(5, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.get();
                    observableList = observableList2;
                    cVar = cVar2;
                    bool = bool2;
                } else {
                    observableList = observableList2;
                    cVar = cVar2;
                    bool = bool2;
                    str = null;
                }
            }
        } else {
            str = null;
            str2 = null;
            bool = null;
            bVar = null;
            bVar2 = null;
            z = false;
            str3 = null;
            cVar = null;
            observableList = null;
        }
        if ((128 & j) != 0) {
            ViewAdapter.b(this.e, a.b());
        }
        if ((j & 194) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.e, cVar, observableList, null, null, null, null);
        }
        if ((j & 196) != 0) {
            rj.a.a(this.f, bool);
        }
        if ((200 & j) != 0) {
            rj.a.a(this.g, Boolean.valueOf(z));
        }
        if ((j & 193) != 0) {
            TextViewBindingAdapter.setText(this.h, str2);
        }
        if ((192 & j) != 0) {
            rj.a.b(this.h, bVar2, false);
            rj.a.b(this.i, bVar, false);
        }
        if ((208 & j) != 0) {
            TextViewBindingAdapter.setText(((FragmentDownloadCompleteBinding) this).a, str3);
        }
        if ((j & 224) != 0) {
            TextViewBindingAdapter.setText(((FragmentDownloadCompleteBinding) this).b, str);
        }
    }

    public final boolean f(ObservableArrayList<c1> observableArrayList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 2;
        }
        return true;
    }

    public void g(@Nullable DOWNLOADCOMPLETEVIEWMODEL downloadcompleteviewmodel) {
        ((FragmentDownloadCompleteBinding) this).c = downloadcompleteviewmodel;
        synchronized (this) {
            this.j |= 64;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return c((ObservableField) obj, i2);
        }
        if (i == 1) {
            return f((ObservableArrayList) obj, i2);
        }
        if (i == 2) {
            return d((ObservableField) obj, i2);
        }
        if (i == 3) {
            return e((ObservableBoolean) obj, i2);
        }
        if (i == 4) {
            return a((ObservableField) obj, i2);
        }
        if (i != 5) {
            return false;
        }
        return b((ObservableField) obj, i2);
    }
}
