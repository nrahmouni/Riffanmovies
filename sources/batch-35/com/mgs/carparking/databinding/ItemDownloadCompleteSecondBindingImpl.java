package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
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
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.model.DOWNLOADCOMPLETESECONDVIEWMODEL;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.vungle.mediation.R;
import i9.f1;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ItemDownloadCompleteSecondBindingImpl extends ItemDownloadCompleteSecondBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts j = null;

    @Nullable
    public static final SparseIntArray k = null;

    @NonNull
    public final RelativeLayout d;

    @NonNull
    public final CheckBox e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;
    public InverseBindingListener h;
    public long i;

    public class a implements InverseBindingListener {
        public a() {
        }

        public void onChange() {
            boolean zIsChecked = ItemDownloadCompleteSecondBindingImpl.this.e.isChecked();
            f1 f1Var = ((ItemDownloadCompleteSecondBinding) ItemDownloadCompleteSecondBindingImpl.this).c;
            if (f1Var != null) {
                ObservableField observableField = f1Var.f;
                if (observableField != null) {
                    observableField.set(Boolean.valueOf(zIsChecked));
                }
            }
        }
    }

    public ItemDownloadCompleteSecondBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, j, k));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.i != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.i = 16L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((f1) obj);
        return true;
    }

    public ItemDownloadCompleteSecondBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (RelativeLayout) objArr[1], (RoundedImageView) objArr[3]);
        this.h = new a();
        this.i = -1L;
        ((ItemDownloadCompleteSecondBinding) this).a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.d = relativeLayout;
        relativeLayout.setTag(null);
        CheckBox checkBox = (CheckBox) objArr[2];
        this.e = checkBox;
        checkBox.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.f = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[5];
        this.g = textView2;
        textView2.setTag(null);
        ((ItemDownloadCompleteSecondBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 1;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 2;
        }
        return true;
    }

    public final boolean d(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 4;
        }
        return true;
    }

    public void e(@Nullable f1 f1Var) {
        ((ItemDownloadCompleteSecondBinding) this).c = f1Var;
        synchronized (this) {
            this.i |= 8;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0049 */
    /* JADX WARN: Code duplicated, block: B:41:0x0073 */
    /* JADX WARN: Code duplicated, block: B:42:0x0075 */
    /* JADX WARN: Code duplicated, block: B:43:0x0078 */
    /* JADX WARN: Code duplicated, block: B:46:0x007e */
    /* JADX WARN: Code duplicated, block: B:47:0x0085 */
    /* JADX WARN: Code duplicated, block: B:49:0x008b */
    /* JADX WARN: Code duplicated, block: B:52:0x0094 */
    /* JADX WARN: Code duplicated, block: B:53:0x0096 */
    /* JADX WARN: Code duplicated, block: B:54:0x0099 */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7 */
    public void executeBindings() {
        long j2;
        int i;
        boolean zSafeUnbox;
        String str;
        String coverUrl;
        b bVar;
        b bVar2;
        String complete_name;
        ObservableField observableField;
        ObservableField observableField2;
        Boolean bool;
        VideoDownloadEntity videoDownloadEntity;
        synchronized (this) {
            j2 = this.i;
            this.i = 0L;
        }
        f1 f1Var = ((ItemDownloadCompleteSecondBinding) this).c;
        if ((31 & j2) != 0) {
            long j3 = j2 & 28;
            if (j3 == 0) {
                i = 0;
            } else {
                DOWNLOADCOMPLETESECONDVIEWMODEL downloadcompletesecondviewmodel = f1Var != null ? f1Var.b : null;
                ObservableBoolean observableBoolean = downloadcompletesecondviewmodel != null ? downloadcompletesecondviewmodel.n : null;
                updateRegistration(2, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.get() : false;
                if (j3 != 0) {
                    j2 |= z ? 64L : 32L;
                }
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
            }
            if ((j2 & 24) != 0) {
                if (f1Var != null) {
                    videoDownloadEntity = f1Var.d;
                    bVar = f1Var.h;
                    bVar2 = f1Var.g;
                } else {
                    videoDownloadEntity = null;
                    bVar = null;
                    bVar2 = null;
                }
                if (videoDownloadEntity != null) {
                    complete_name = videoDownloadEntity.getComplete_name();
                    coverUrl = videoDownloadEntity.getCoverUrl();
                } else {
                    coverUrl = null;
                }
                if ((j2 & 25) != 0) {
                    if (f1Var != null) {
                        observableField2 = f1Var.f;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(0, observableField2);
                    if (observableField2 != null) {
                        bool = (Boolean) observableField2.get();
                    } else {
                        bool = null;
                    }
                    zSafeUnbox = ViewDataBinding.safeUnbox(bool);
                } else {
                    zSafeUnbox = false;
                }
                if ((j2 & 26) == 0) {
                    str = null;
                } else {
                    if (f1Var != null) {
                        observableField = f1Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(1, observableField);
                    if (observableField != null) {
                        str = (String) observableField.get();
                    } else {
                        str = null;
                    }
                }
            } else {
                coverUrl = null;
                bVar = null;
                bVar2 = null;
            }
            complete_name = null;
            if ((j2 & 25) != 0) {
                if (f1Var != null) {
                    observableField2 = f1Var.f;
                } else {
                    observableField2 = null;
                }
                updateRegistration(0, observableField2);
                if (observableField2 != null) {
                    bool = (Boolean) observableField2.get();
                } else {
                    bool = null;
                }
                zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            } else {
                zSafeUnbox = false;
            }
            if ((j2 & 26) == 0) {
                str = null;
            } else {
                if (f1Var != null) {
                    observableField = f1Var.e;
                } else {
                    observableField = null;
                }
                updateRegistration(1, observableField);
                if (observableField != null) {
                    str = (String) observableField.get();
                } else {
                    str = null;
                }
            }
        } else {
            i = 0;
            zSafeUnbox = false;
            str = null;
            coverUrl = null;
            bVar = null;
            bVar2 = null;
            complete_name = null;
        }
        if ((28 & j2) != 0) {
            ((ItemDownloadCompleteSecondBinding) this).a.setVisibility(i);
        }
        if ((24 & j2) != 0) {
            rj.a.b(((ItemDownloadCompleteSecondBinding) this).a, bVar, false);
            rj.a.b(this.d, bVar2, false);
            TextViewBindingAdapter.setText(this.f, complete_name);
            qj.a.a(((ItemDownloadCompleteSecondBinding) this).b, coverUrl, R.drawable.ic_video_default);
        }
        if ((25 & j2) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.e, zSafeUnbox);
        }
        if ((16 & j2) != 0) {
            CompoundButtonBindingAdapter.setListeners(this.e, null, this.h);
        }
        if ((j2 & 26) != 0) {
            TextViewBindingAdapter.setText(this.g, str);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i == 1) {
            return c((ObservableField) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return d((ObservableBoolean) obj, i2);
    }
}
