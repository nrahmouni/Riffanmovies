package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.ruffian.library.widget.RTextView;
import i9.y1;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemLookChannnelSearchResultBindingImpl extends ItemLookChannnelSearchResultBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts i = null;

    @Nullable
    public static final SparseIntArray j = null;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final RTextView e;

    @NonNull
    public final RTextView f;

    @NonNull
    public final TextView g;
    public long h;

    public ItemLookChannnelSearchResultBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, i, j));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.h != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.h = 32L;
        }
        requestRebind();
    }

    public boolean setVariable(int i2, @Nullable Object obj) {
        if (7 != i2) {
            return false;
        }
        e((y1) obj);
        return true;
    }

    public ItemLookChannnelSearchResultBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (RoundedImageView) objArr[1], (TextView) objArr[5]);
        this.h = -1L;
        ((ItemLookChannnelSearchResultBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        RTextView rTextView = (RTextView) objArr[2];
        this.e = rTextView;
        rTextView.setTag(null);
        RTextView rTextView2 = (RTextView) objArr[3];
        this.f = rTextView2;
        rTextView2.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.g = textView;
        textView.setTag(null);
        ((ItemLookChannnelSearchResultBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.h |= 2;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.h |= 8;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.h |= 4;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.h |= 1;
        }
        return true;
    }

    public void e(@Nullable y1 y1Var) {
        ((ItemLookChannnelSearchResultBinding) this).c = y1Var;
        synchronized (this) {
            this.h |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a */
    /* JADX WARN: Code duplicated, block: B:47:0x0092 */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd */
    public void executeBindings() {
        long j2;
        String str;
        int i2;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        b bVar;
        String vod_name;
        String vod_pic;
        String str6;
        RecommandVideosEntity recommandVideosEntity;
        synchronized (this) {
            j2 = this.h;
            this.h = 0L;
        }
        y1 y1Var = ((ItemLookChannnelSearchResultBinding) this).c;
        int i3 = 0;
        if ((63 & j2) != 0) {
            long j3 = j2 & 49;
            if (j3 == 0) {
                i2 = 0;
            } else {
                ObservableField observableField = y1Var != null ? y1Var.g : null;
                updateRegistration(0, observableField);
                boolean zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
                if (j3 != 0) {
                    j2 |= zSafeUnbox ? 128L : 64L;
                }
                if (zSafeUnbox) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
            }
            if ((j2 & 48) != 0) {
                if (y1Var != null) {
                    recommandVideosEntity = y1Var.b;
                    bVar = y1Var.h;
                } else {
                    recommandVideosEntity = null;
                    bVar = null;
                }
                if (recommandVideosEntity != null) {
                    vod_pic = recommandVideosEntity.getVod_pic();
                    int type_pid = recommandVideosEntity.getType_pid();
                    vod_name = recommandVideosEntity.getVod_name();
                    i3 = type_pid;
                } else {
                    vod_name = null;
                    vod_pic = null;
                }
                z = i3 != 1;
            } else {
                z = false;
                vod_name = null;
                bVar = null;
                vod_pic = null;
            }
            if ((j2 & 50) == 0) {
                str3 = null;
            } else {
                ObservableField observableField2 = y1Var != null ? y1Var.f : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.get();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 52) == 0) {
                str6 = null;
            } else {
                ObservableField observableField3 = y1Var != null ? y1Var.d : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    str6 = (String) observableField3.get();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 56) == 0) {
                str = vod_name;
                str5 = str6;
                str2 = vod_pic;
                str4 = null;
            } else {
                ObservableField observableField4 = y1Var != null ? y1Var.e : null;
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str5 = str6;
                    str4 = (String) observableField4.get();
                    str = vod_name;
                    str2 = vod_pic;
                } else {
                    str = vod_name;
                    str5 = str6;
                    str2 = vod_pic;
                    str4 = null;
                }
            }
        } else {
            str = null;
            i2 = 0;
            z = false;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            bVar = null;
        }
        if ((48 & j2) != 0) {
            a.a(((ItemLookChannnelSearchResultBinding) this).a, str2, R.drawable.ic_video_default);
            rj.a.b(this.d, bVar, false);
            rj.a.a(this.g, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(((ItemLookChannnelSearchResultBinding) this).b, str);
        }
        if ((50 & j2) != 0) {
            TextViewBindingAdapter.setText(this.e, str3);
        }
        if ((49 & j2) != 0) {
            this.e.setVisibility(i2);
        }
        if ((56 & j2) != 0) {
            TextViewBindingAdapter.setText(this.f, str4);
        }
        if ((j2 & 52) != 0) {
            TextViewBindingAdapter.setText(this.g, str5);
        }
    }

    public boolean onFieldChange(int i2, Object obj, int i3) {
        if (i2 == 0) {
            return d((ObservableField) obj, i3);
        }
        if (i2 == 1) {
            return a((ObservableField) obj, i3);
        }
        if (i2 == 2) {
            return c((ObservableField) obj, i3);
        }
        if (i2 != 3) {
            return false;
        }
        return b((ObservableField) obj, i3);
    }
}
