package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.EDITMINEVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import com.mgs.carparking.widgets.CircularImageView;
import com.mgs.carparking.widgets.ClearableEditText;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ActivityEditMineBindingImpl extends ActivityEditMineBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts p;

    @Nullable
    public static final SparseIntArray q;

    @NonNull
    public final LinearLayout k;

    @NonNull
    public final RelativeLayout l;

    @NonNull
    public final RelativeLayout m;

    @NonNull
    public final TextView n;
    public long o;

    public ActivityEditMineBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, p, q));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.o != 0) {
                return true;
            }
            return ((ActivityEditMineBinding) this).a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.o = 128L;
        }
        ((ActivityEditMineBinding) this).a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        g((EDITMINEVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(13);
        p = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"actionbar_back"}, new int[]{8}, new int[]{R.layout.actionbar_back});
        SparseIntArray sparseIntArray = new SparseIntArray();
        q = sparseIntArray;
        sparseIntArray.put(R.id.tv_1, 9);
        sparseIntArray.put(R.id.tv_2, 10);
        sparseIntArray.put(R.id.tv_3, 11);
        sparseIntArray.put(R.id.tv_4, 12);
    }

    public ActivityEditMineBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ActionbarBackBinding) objArr[8], (ClearableEditText) objArr[3], (ClearableEditText) objArr[7], (ClearableEditText) objArr[6], (CircularImageView) objArr[2], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[12]);
        this.o = -1L;
        setContainedBinding(((ActivityEditMineBinding) this).a);
        ((ActivityEditMineBinding) this).b.setTag(null);
        ((ActivityEditMineBinding) this).c.setTag(null);
        ((ActivityEditMineBinding) this).d.setTag(null);
        ((ActivityEditMineBinding) this).e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.k = linearLayout;
        linearLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        this.l = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[4];
        this.m = relativeLayout2;
        relativeLayout2.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.n = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ActionbarBackBinding actionbarBackBinding, int i) {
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
            this.o |= 1;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 32;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 16;
        }
        return true;
    }

    public final boolean e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 */
    /* JADX WARN: Code duplicated, block: B:30:0x0062 */
    /* JADX WARN: Code duplicated, block: B:39:0x007c */
    /* JADX WARN: Code duplicated, block: B:48:0x0096 */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6 */
    public void executeBindings() {
        long j;
        b bVar;
        String str;
        b bVar2;
        ToolbarViewModel toolbarViewModel;
        String str2;
        String str3;
        String str4;
        String str5;
        b bVar3;
        ToolbarViewModel toolbarViewModel2;
        String str6;
        synchronized (this) {
            j = this.o;
            this.o = 0L;
        }
        EDITMINEVIEWMODEL editmineviewmodel = ((ActivityEditMineBinding) this).j;
        if ((247 & j) != 0) {
            if ((j & 193) == 0) {
                str = null;
            } else {
                ObservableField observableField = editmineviewmodel != null ? editmineviewmodel.v : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.get();
                } else {
                    str = null;
                }
            }
            if ((j & 192) == 0 || editmineviewmodel == null) {
                bVar2 = null;
                bVar3 = null;
                toolbarViewModel2 = null;
            } else {
                bVar3 = editmineviewmodel.z;
                toolbarViewModel2 = ((ToolbarViewModel) editmineviewmodel).m;
                bVar2 = editmineviewmodel.y;
            }
            if ((j & 194) == 0) {
                str6 = null;
            } else {
                ObservableField observableField2 = editmineviewmodel != null ? editmineviewmodel.r : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str6 = (String) observableField2.get();
                } else {
                    str6 = null;
                }
            }
            if ((j & 196) == 0) {
                str2 = null;
            } else {
                ObservableField observableField3 = editmineviewmodel != null ? editmineviewmodel.t : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 208) == 0) {
                str3 = null;
            } else {
                ObservableField observableField4 = editmineviewmodel != null ? editmineviewmodel.s : null;
                updateRegistration(4, observableField4);
                if (observableField4 != null) {
                    str3 = (String) observableField4.get();
                } else {
                    str3 = null;
                }
            }
            if ((j & 224) == 0) {
                bVar = bVar3;
                str5 = str6;
                toolbarViewModel = toolbarViewModel2;
                str4 = null;
            } else {
                ObservableField observableField5 = editmineviewmodel != null ? editmineviewmodel.u : null;
                updateRegistration(5, observableField5);
                if (observableField5 != null) {
                    str5 = str6;
                    str4 = (String) observableField5.get();
                    bVar = bVar3;
                    toolbarViewModel = toolbarViewModel2;
                } else {
                    bVar = bVar3;
                    str5 = str6;
                    toolbarViewModel = toolbarViewModel2;
                    str4 = null;
                }
            }
        } else {
            bVar = null;
            str = null;
            bVar2 = null;
            toolbarViewModel = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        }
        if ((j & 192) != 0) {
            ((ActivityEditMineBinding) this).a.a(toolbarViewModel);
            a.b(this.l, bVar2, false);
            a.b(this.m, bVar, false);
        }
        if ((j & 208) != 0) {
            TextViewBindingAdapter.setText(((ActivityEditMineBinding) this).b, str3);
        }
        if ((193 & j) != 0) {
            TextViewBindingAdapter.setText(((ActivityEditMineBinding) this).c, str);
        }
        if ((196 & j) != 0) {
            TextViewBindingAdapter.setText(((ActivityEditMineBinding) this).d, str2);
        }
        if ((224 & j) != 0) {
            qj.a.a(((ActivityEditMineBinding) this).e, str4, R.drawable.ic_avatar_login_default);
        }
        if ((j & 194) != 0) {
            TextViewBindingAdapter.setText(this.n, str5);
        }
        ViewDataBinding.executeBindingsOn(((ActivityEditMineBinding) this).a);
    }

    public final boolean f(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 2;
        }
        return true;
    }

    public void g(@Nullable EDITMINEVIEWMODEL editmineviewmodel) {
        ((ActivityEditMineBinding) this).j = editmineviewmodel;
        synchronized (this) {
            this.o |= 64;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i == 1) {
            return f((ObservableField) obj, i2);
        }
        if (i == 2) {
            return e((ObservableField) obj, i2);
        }
        if (i == 3) {
            return a((ActionbarBackBinding) obj, i2);
        }
        if (i == 4) {
            return d((ObservableField) obj, i2);
        }
        if (i != 5) {
            return false;
        }
        return c((ObservableField) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        ((ActivityEditMineBinding) this).a.setLifecycleOwner(lifecycleOwner);
    }
}
