package com.mgs.carparking.databinding;

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.FEEDBACKVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import i9.q1;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ActivityFeedbackBindingImpl extends ActivityFeedbackBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts q;

    @Nullable
    public static final SparseIntArray r;

    @NonNull
    public final RelativeLayout i;

    @NonNull
    public final View j;

    @NonNull
    public final RecyclerView k;

    @NonNull
    public final RelativeLayout l;

    @NonNull
    public final TextView m;

    @NonNull
    public final TextView n;

    @NonNull
    public final Button o;
    public long p;

    public ActivityFeedbackBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, q, r));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.p != 0) {
                return true;
            }
            return ((ActivityFeedbackBinding) this).a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.p = 128L;
        }
        ((ActivityFeedbackBinding) this).a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        g((FEEDBACKVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(14);
        q = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"actionbar_back"}, new int[]{10}, new int[]{R.layout.actionbar_back});
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(R.id.scrollview, 11);
        sparseIntArray.put(R.id.et_input, 12);
        sparseIntArray.put(R.id.iv_image_select, 13);
    }

    public ActivityFeedbackBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ActionbarBackBinding) objArr[10], (EditText) objArr[12], (ImageView) objArr[6], (ImageView) objArr[13], (ImageView) objArr[4], (RelativeLayout) objArr[1], (ScrollView) objArr[11]);
        this.p = -1L;
        setContainedBinding(((ActivityFeedbackBinding) this).a);
        ((ActivityFeedbackBinding) this).c.setTag(null);
        ((ActivityFeedbackBinding) this).e.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.i = relativeLayout;
        relativeLayout.setTag(null);
        View view2 = (View) objArr[2];
        this.j = view2;
        view2.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[3];
        this.k = recyclerView;
        recyclerView.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[5];
        this.l = relativeLayout2;
        relativeLayout2.setTag(null);
        TextView textView = (TextView) objArr[7];
        this.m = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[8];
        this.n = textView2;
        textView2.setTag(null);
        Button button = (Button) objArr[9];
        this.o = button;
        button.setTag(null);
        ((ActivityFeedbackBinding) this).f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ActionbarBackBinding actionbarBackBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 16;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 1;
        }
        return true;
    }

    public final boolean c(ObservableList<q1> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 2;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 32;
        }
        return true;
    }

    public final boolean e(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062 */
    /* JADX WARN: Code duplicated, block: B:37:0x007e */
    /* JADX WARN: Code duplicated, block: B:46:0x009a */
    /* JADX WARN: Code duplicated, block: B:55:0x00be */
    public void executeBindings() {
        long j;
        b bVar;
        Boolean bool;
        SpannableStringBuilder spannableStringBuilder;
        b bVar2;
        b bVar3;
        ToolbarViewModel toolbarViewModel;
        b bVar4;
        Boolean bool2;
        String str;
        c<q1> cVar;
        ObservableList observableList;
        b bVar5;
        ToolbarViewModel toolbarViewModel2;
        c<q1> cVar2;
        ObservableList observableList2;
        SpannableStringBuilder spannableStringBuilder2;
        synchronized (this) {
            j = this.p;
            this.p = 0L;
        }
        FEEDBACKVIEWMODEL feedbackviewmodel = ((ActivityFeedbackBinding) this).h;
        if ((239 & j) != 0) {
            if ((j & 192) == 0 || feedbackviewmodel == null) {
                bVar2 = null;
                bVar3 = null;
                bVar5 = null;
                toolbarViewModel2 = null;
                bVar4 = null;
            } else {
                bVar2 = feedbackviewmodel.z;
                bVar5 = feedbackviewmodel.A;
                toolbarViewModel2 = ((ToolbarViewModel) feedbackviewmodel).m;
                bVar4 = feedbackviewmodel.B;
                bVar3 = feedbackviewmodel.y;
            }
            if ((j & 194) != 0) {
                if (feedbackviewmodel != null) {
                    cVar2 = feedbackviewmodel.x;
                    observableList2 = feedbackviewmodel.w;
                } else {
                    cVar2 = null;
                    observableList2 = null;
                }
                updateRegistration(1, observableList2);
            } else {
                cVar2 = null;
                observableList2 = null;
            }
            if ((j & 193) == 0) {
                str = null;
            } else {
                ObservableField<String> observableField = feedbackviewmodel != null ? feedbackviewmodel.n : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.get();
                } else {
                    str = null;
                }
            }
            if ((j & 196) == 0) {
                bool2 = null;
            } else {
                ObservableField<Boolean> observableField2 = feedbackviewmodel != null ? feedbackviewmodel.r : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    bool2 = (Boolean) observableField2.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 200) == 0) {
                spannableStringBuilder2 = null;
            } else {
                ObservableField<SpannableStringBuilder> observableField3 = feedbackviewmodel != null ? feedbackviewmodel.s : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    spannableStringBuilder2 = (SpannableStringBuilder) observableField3.get();
                } else {
                    spannableStringBuilder2 = null;
                }
            }
            if ((j & 224) == 0) {
                spannableStringBuilder = spannableStringBuilder2;
                bVar = bVar5;
                toolbarViewModel = toolbarViewModel2;
                cVar = cVar2;
                observableList = observableList2;
                bool = null;
            } else {
                ObservableField<Boolean> observableField4 = feedbackviewmodel != null ? feedbackviewmodel.p : null;
                updateRegistration(5, observableField4);
                if (observableField4 != null) {
                    spannableStringBuilder = spannableStringBuilder2;
                    cVar = cVar2;
                    observableList = observableList2;
                    bool = (Boolean) observableField4.get();
                    bVar = bVar5;
                    toolbarViewModel = toolbarViewModel2;
                } else {
                    spannableStringBuilder = spannableStringBuilder2;
                    bVar = bVar5;
                    toolbarViewModel = toolbarViewModel2;
                    cVar = cVar2;
                    observableList = observableList2;
                    bool = null;
                }
            }
        } else {
            bVar = null;
            bool = null;
            spannableStringBuilder = null;
            bVar2 = null;
            bVar3 = null;
            toolbarViewModel = null;
            bVar4 = null;
            bool2 = null;
            str = null;
            cVar = null;
            observableList = null;
        }
        if ((j & 192) != 0) {
            ((ActivityFeedbackBinding) this).a.a(toolbarViewModel);
            a.b(((ActivityFeedbackBinding) this).c, bVar, false);
            a.b(((ActivityFeedbackBinding) this).e, bVar2, false);
            a.b(this.l, bVar4, false);
            a.b(this.o, bVar3, false);
        }
        if ((j & 224) != 0) {
            a.a(this.j, bool);
        }
        if ((128 & j) != 0) {
            ViewAdapter.b(this.k, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.a(1));
            a.d(this.n, Boolean.TRUE);
        }
        if ((194 & j) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.k, cVar, observableList, null, null, null, null);
        }
        if ((196 & j) != 0) {
            a.a(this.l, bool2);
        }
        if ((193 & j) != 0) {
            TextViewBindingAdapter.setText(this.m, str);
        }
        if ((j & 200) != 0) {
            TextViewBindingAdapter.setText(this.n, spannableStringBuilder);
        }
        ViewDataBinding.executeBindingsOn(((ActivityFeedbackBinding) this).a);
    }

    public final boolean f(ObservableField<SpannableStringBuilder> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 8;
        }
        return true;
    }

    public void g(@Nullable FEEDBACKVIEWMODEL feedbackviewmodel) {
        ((ActivityFeedbackBinding) this).h = feedbackviewmodel;
        synchronized (this) {
            this.p |= 64;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i == 1) {
            return c((ObservableList) obj, i2);
        }
        if (i == 2) {
            return e((ObservableField) obj, i2);
        }
        if (i == 3) {
            return f((ObservableField) obj, i2);
        }
        if (i == 4) {
            return a((ActionbarBackBinding) obj, i2);
        }
        if (i != 5) {
            return false;
        }
        return d((ObservableField) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        ((ActivityFeedbackBinding) this).a.setLifecycleOwner(lifecycleOwner);
    }
}
