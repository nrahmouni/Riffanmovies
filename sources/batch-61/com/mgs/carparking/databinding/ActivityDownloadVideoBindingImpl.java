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
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.CustomInfoManager;
import com.mgs.carparking.model.DOWNLOADVIDEOVIEWMODEL;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ActivityDownloadVideoBindingImpl extends ActivityDownloadVideoBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts l = null;

    @Nullable
    public static final SparseIntArray m = null;

    @NonNull
    public final RelativeLayout e;

    @NonNull
    public final LinearLayout f;

    @NonNull
    public final TextView g;

    @NonNull
    public final LinearLayout h;

    @NonNull
    public final TextView i;

    @NonNull
    public final TextView j;
    public long k;

    public ActivityDownloadVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, l, m));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.k != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.k = 256L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        h((DOWNLOADVIDEOVIEWMODEL) obj);
        return true;
    }

    public ActivityDownloadVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (RecyclerView) objArr[2], (TextView) objArr[4], (TextView) objArr[5]);
        this.k = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.e = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.g = textView;
        textView.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[6];
        this.h = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView2 = (TextView) objArr[7];
        this.i = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[8];
        this.j = textView3;
        textView3.setTag(null);
        this.a.setTag(null);
        this.b.setTag(null);
        this.c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 32;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 64;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 1;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 2;
        }
        return true;
    }

    public final boolean e(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 8;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038 */
    /* JADX WARN: Code duplicated, block: B:37:0x0077 */
    /* JADX WARN: Code duplicated, block: B:46:0x008f */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:73:0x00e5 */
    public void executeBindings() {
        long j;
        b bVar;
        String str;
        b bVar2;
        Boolean bool;
        Boolean bool2;
        boolean z;
        c cVar;
        ObservableList observableList;
        String str2;
        String str3;
        b bVar3;
        Boolean bool3;
        String str4;
        synchronized (this) {
            j = this.k;
            this.k = 0L;
        }
        DOWNLOADVIDEOVIEWMODEL downloadvideoviewmodel = this.d;
        if ((511 & j) != 0) {
            if ((j & 385) == 0) {
                str = null;
            } else {
                ObservableField observableField = downloadvideoviewmodel != null ? downloadvideoviewmodel.f : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.get();
                } else {
                    str = null;
                }
            }
            if ((j & 384) == 0 || downloadvideoviewmodel == null) {
                bVar2 = null;
                bVar3 = null;
            } else {
                bVar3 = downloadvideoviewmodel.z;
                bVar2 = downloadvideoviewmodel.y;
            }
            if ((j & 400) != 0) {
                if (downloadvideoviewmodel != null) {
                    cVar = downloadvideoviewmodel.v;
                    observableList = downloadvideoviewmodel.u;
                } else {
                    cVar = null;
                    observableList = null;
                }
                updateRegistration(4, observableList);
            } else {
                cVar = null;
                observableList = null;
            }
            if ((j & 386) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField2 = downloadvideoviewmodel != null ? downloadvideoviewmodel.k : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    bool2 = (Boolean) observableField2.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 388) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = downloadvideoviewmodel != null ? downloadvideoviewmodel.e : null;
                updateRegistration(2, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.get();
                } else {
                    z = false;
                }
            }
            if ((j & 392) == 0) {
                bool3 = null;
            } else {
                ObservableField observableField3 = downloadvideoviewmodel != null ? downloadvideoviewmodel.l : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    bool3 = (Boolean) observableField3.get();
                } else {
                    bool3 = null;
                }
            }
            if ((j & 416) == 0) {
                str4 = null;
            } else {
                ObservableField observableField4 = downloadvideoviewmodel != null ? downloadvideoviewmodel.h : null;
                updateRegistration(5, observableField4);
                if (observableField4 != null) {
                    str4 = (String) observableField4.get();
                } else {
                    str4 = null;
                }
            }
            if ((j & 448) == 0) {
                bVar = bVar3;
                bool = bool3;
                str3 = str4;
                str2 = null;
            } else {
                ObservableField observableField5 = downloadvideoviewmodel != null ? downloadvideoviewmodel.i : null;
                updateRegistration(6, observableField5);
                if (observableField5 != null) {
                    str3 = str4;
                    str2 = (String) observableField5.get();
                    bVar = bVar3;
                    bool = bool3;
                } else {
                    bVar = bVar3;
                    bool = bool3;
                    str3 = str4;
                    str2 = null;
                }
            }
        } else {
            bVar = null;
            str = null;
            bVar2 = null;
            bool = null;
            bool2 = null;
            z = false;
            cVar = null;
            observableList = null;
            str2 = null;
            str3 = null;
        }
        if ((j & 392) != 0) {
            a.a(this.f, bool);
        }
        if ((j & 386) != 0) {
            a.a(this.g, bool2);
        }
        if ((388 & j) != 0) {
            a.a(this.h, Boolean.valueOf(z));
        }
        if ((j & 385) != 0) {
            TextViewBindingAdapter.setText(this.i, str);
        }
        if ((384 & j) != 0) {
            a.b(this.i, bVar2, false);
            a.b(this.j, bVar, false);
        }
        if ((256 & j) != 0) {
            ViewAdapter.b(this.a, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
        }
        if ((400 & j) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.a, cVar, observableList, null, null, null, null);
        }
        if ((416 & j) != 0) {
            TextViewBindingAdapter.setText(this.b, str3);
        }
        if ((j & 448) != 0) {
            TextViewBindingAdapter.setText(this.c, str2);
        }
    }

    public final boolean f(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 4;
        }
        return true;
    }

    public final boolean g(ObservableArrayList<com.mgs.carparking.model.a> observableArrayList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 16;
        }
        return true;
    }

    public void h(@Nullable DOWNLOADVIDEOVIEWMODEL downloadvideoviewmodel) {
        this.d = downloadvideoviewmodel;
        synchronized (this) {
            this.k |= 128;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return c((ObservableField) obj, i2);
            case 1:
                return d((ObservableField) obj, i2);
            case BannerSize.MEDIUM_TYPE /* 2 */:
                return f((ObservableBoolean) obj, i2);
            case BannerSize.SMART_TYPE /* 3 */:
                return e((ObservableField) obj, i2);
            case BannerSize.STANDARD_TYPE /* 4 */:
                return g((ObservableArrayList) obj, i2);
            case 5:
                return a((ObservableField) obj, i2);
            case CustomInfoManager.TYPE_BID /* 6 */:
                return b((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
