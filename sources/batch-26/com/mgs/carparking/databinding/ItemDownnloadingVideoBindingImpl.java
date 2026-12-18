package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.DOWNLOADVIDEOVIEWMODEL;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.squareup.picasso.Dispatcher;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ItemDownnloadingVideoBindingImpl extends ItemDownnloadingVideoBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts m = null;

    @Nullable
    public static final SparseIntArray n = null;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final CheckBox e;

    @NonNull
    public final RoundedImageView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final TextView i;

    @NonNull
    public final TextView j;
    public InverseBindingListener k;
    public long l;

    public class a implements InverseBindingListener {
        public a() {
        }

        public void onChange() {
            boolean zIsChecked = ItemDownnloadingVideoBindingImpl.this.e.isChecked();
            com.mgs.carparking.model.a aVar = ItemDownnloadingVideoBindingImpl.this.c;
            if (aVar != null) {
                ObservableField observableField = aVar.b;
                if (observableField != null) {
                    observableField.set(Boolean.valueOf(zIsChecked));
                }
            }
        }
    }

    public ItemDownnloadingVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, m, n));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.l != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.l = 1024L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        k((com.mgs.carparking.model.a) obj);
        return true;
    }

    public ItemDownnloadingVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 9, (ProgressBar) objArr[5], (RelativeLayout) objArr[1]);
        this.k = new a();
        this.l = -1L;
        this.a.setTag(null);
        this.b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        CheckBox checkBox = (CheckBox) objArr[2];
        this.e = checkBox;
        checkBox.setTag(null);
        RoundedImageView roundedImageView = (RoundedImageView) objArr[3];
        this.f = roundedImageView;
        roundedImageView.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.g = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[6];
        this.h = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[7];
        this.i = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[8];
        this.j = textView4;
        textView4.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 128;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 4;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 8;
        }
        return true;
    }

    public final boolean e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 256;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0151 */
    /* JADX WARN: Code duplicated, block: B:114:0x0153 */
    /* JADX WARN: Code duplicated, block: B:115:0x0158 */
    /* JADX WARN: Code duplicated, block: B:118:0x0161 */
    /* JADX WARN: Code duplicated, block: B:119:0x0168 */
    /* JADX WARN: Code duplicated, block: B:123:0x0175 */
    /* JADX WARN: Code duplicated, block: B:124:0x0177 */
    /* JADX WARN: Code duplicated, block: B:125:0x017a */
    /* JADX WARN: Code duplicated, block: B:128:0x0182 */
    /* JADX WARN: Code duplicated, block: B:129:0x018a */
    /* JADX WARN: Code duplicated, block: B:28:0x0050 */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc */
    public void executeBindings() {
        long j;
        String str;
        b bVar;
        String str2;
        b bVar2;
        boolean z;
        int i;
        boolean z2;
        Drawable drawable;
        boolean z3;
        String str3;
        String str4;
        b bVar3;
        int i2;
        String str5;
        int i3;
        String str6;
        boolean z4;
        Drawable drawable2;
        boolean z5;
        String str7;
        b bVar4;
        b bVar5;
        boolean zSafeUnbox;
        int iSafeUnbox;
        String str8;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j = this.l;
            this.l = 0L;
        }
        com.mgs.carparking.model.a aVar = this.c;
        if ((2047 & j) != 0) {
            long j2 = j & 1600;
            if (j2 == 0) {
                i3 = 0;
            } else {
                DOWNLOADVIDEOVIEWMODEL downloadvideoviewmodel = aVar != null ? aVar.h : null;
                ObservableBoolean observableBoolean = downloadvideoviewmodel != null ? downloadvideoviewmodel.e : null;
                updateRegistration(6, observableBoolean);
                boolean z6 = observableBoolean != null ? observableBoolean.get() : false;
                if (j2 != 0) {
                    j |= z6 ? 16384L : 8192L;
                }
                if (z6) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            if ((j & 1537) == 0) {
                str6 = null;
            } else {
                ObservableField observableField3 = aVar != null ? aVar.p : null;
                updateRegistration(0, observableField3);
                if (observableField3 != null) {
                    str6 = (String) observableField3.get();
                } else {
                    str6 = null;
                }
            }
            long j3 = j & 1538;
            if (j3 != 0) {
                ObservableField observableField4 = aVar != null ? aVar.r : null;
                updateRegistration(1, observableField4);
                int iSafeUnbox2 = ViewDataBinding.safeUnbox(observableField4 != null ? (Integer) observableField4.get() : null);
                z5 = iSafeUnbox2 != 2;
                z4 = iSafeUnbox2 == 2;
                if (j3 != 0) {
                    j |= z4 ? 4096L : 2048L;
                }
                drawable2 = AppCompatResources.getDrawable(this.a.getContext(), z4 ? R.drawable.shape_download_video_progress : R.drawable.shape_download_video_progress_grey);
            } else {
                z4 = false;
                drawable2 = null;
                z5 = false;
            }
            if ((j & 1540) == 0) {
                str7 = null;
            } else {
                ObservableField observableField5 = aVar != null ? aVar.n : null;
                updateRegistration(2, observableField5);
                if (observableField5 != null) {
                    str7 = (String) observableField5.get();
                } else {
                    str7 = null;
                }
            }
            if ((j & 1536) == 0 || aVar == null) {
                bVar4 = null;
                bVar3 = null;
                bVar5 = null;
            } else {
                bVar3 = aVar.t;
                bVar5 = aVar.w;
                bVar4 = aVar.u;
            }
            if ((j & 1544) != 0) {
                ObservableField observableField6 = aVar != null ? aVar.b : null;
                updateRegistration(3, observableField6);
                zSafeUnbox = ViewDataBinding.safeUnbox(observableField6 != null ? (Boolean) observableField6.get() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j & 1552) != 0) {
                ObservableField observableField7 = aVar != null ? aVar.o : null;
                updateRegistration(4, observableField7);
                iSafeUnbox = ViewDataBinding.safeUnbox(observableField7 != null ? (Integer) observableField7.get() : null);
            } else {
                iSafeUnbox = 0;
            }
            if ((j & 1568) != 0) {
                ObservableField observableField8 = aVar != null ? aVar.q : null;
                updateRegistration(5, observableField8);
                str8 = observableField8 != null ? (String) observableField8.get() : null;
                if ((j & 1664) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.k;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(7, observableField2);
                    String str9 = observableField2 != null ? (String) observableField2.get() : null;
                    if ((j & 1792) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.l;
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
                    str3 = str6;
                    drawable = drawable2;
                    i = i3;
                    bVar2 = bVar5;
                    i2 = iSafeUnbox;
                    str4 = str7;
                    z3 = z5;
                    z2 = z4;
                    z = zSafeUnbox;
                    str2 = str9;
                    bVar = bVar4;
                    str5 = str8;
                } else {
                    str8 = str8;
                }
                if ((j & 1792) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.l;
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
                str3 = str6;
                drawable = drawable2;
                i = i3;
                bVar2 = bVar5;
                i2 = iSafeUnbox;
                str4 = str7;
                z3 = z5;
                z2 = z4;
                z = zSafeUnbox;
                str2 = str9;
                bVar = bVar4;
                str5 = str8;
            } else {
                bVar4 = bVar4;
            }
            if ((j & 1664) != 0) {
                if (aVar != null) {
                    observableField2 = aVar.k;
                } else {
                    observableField2 = null;
                }
                updateRegistration(7, observableField2);
                if (observableField2 != null) {
                }
                if ((j & 1792) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.l;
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
                str3 = str6;
                drawable = drawable2;
                i = i3;
                bVar2 = bVar5;
                i2 = iSafeUnbox;
                str4 = str7;
                z3 = z5;
                z2 = z4;
                z = zSafeUnbox;
                str2 = str9;
                bVar = bVar4;
                str5 = str8;
            } else {
                str8 = str8;
            }
            if ((j & 1792) == 0) {
                str = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.l;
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
            str3 = str6;
            drawable = drawable2;
            i = i3;
            bVar2 = bVar5;
            i2 = iSafeUnbox;
            str4 = str7;
            z3 = z5;
            z2 = z4;
            z = zSafeUnbox;
            str2 = str9;
            bVar = bVar4;
            str5 = str8;
        } else {
            str = null;
            bVar = null;
            str2 = null;
            bVar2 = null;
            z = false;
            i = 0;
            z2 = false;
            drawable = null;
            z3 = false;
            str3 = null;
            str4 = null;
            bVar3 = null;
            i2 = 0;
            str5 = null;
        }
        if ((j & 1552) != 0) {
            this.a.setProgress(i2);
        }
        if ((j & 1538) != 0) {
            this.a.setProgressDrawable(drawable);
            rj.a.a(this.h, Boolean.valueOf(z3));
            rj.a.a(this.i, Boolean.valueOf(z2));
        }
        if ((j & 1600) != 0) {
            this.b.setVisibility(i);
        }
        if ((j & 1536) != 0) {
            rj.a.b(this.b, bVar3, false);
            rj.a.c(this.d, bVar);
            rj.a.b(this.d, bVar2, false);
        }
        if ((1544 & j) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.e, z);
        }
        if ((1024 & j) != 0) {
            CompoundButtonBindingAdapter.setListeners(this.e, null, this.k);
        }
        if ((1664 & j) != 0) {
            qj.a.a(this.f, str2, R.drawable.ic_video_default);
        }
        if ((1792 & j) != 0) {
            TextViewBindingAdapter.setText(this.g, str);
        }
        if ((1540 & j) != 0) {
            TextViewBindingAdapter.setText(this.h, str4);
        }
        if ((j & 1537) != 0) {
            TextViewBindingAdapter.setText(this.i, str3);
        }
        if ((j & 1568) != 0) {
            TextViewBindingAdapter.setText(this.j, str5);
        }
    }

    public final boolean f(ObservableField<Integer> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 16;
        }
        return true;
    }

    public final boolean g(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 1;
        }
        return true;
    }

    public final boolean h(ObservableField<Integer> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 2;
        }
        return true;
    }

    public final boolean i(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 32;
        }
        return true;
    }

    public final boolean j(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 64;
        }
        return true;
    }

    public void k(@Nullable com.mgs.carparking.model.a aVar) {
        this.c = aVar;
        synchronized (this) {
            this.l |= 512;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return g((ObservableField) obj, i2);
            case 1:
                return h((ObservableField) obj, i2);
            case 2:
                return c((ObservableField) obj, i2);
            case 3:
                return d((ObservableField) obj, i2);
            case 4:
                return f((ObservableField) obj, i2);
            case Dispatcher.HUNTER_RETRY /* 5 */:
                return i((ObservableField) obj, i2);
            case Dispatcher.HUNTER_DECODE_FAILED /* 6 */:
                return j((ObservableBoolean) obj, i2);
            case Dispatcher.HUNTER_DELAY_NEXT_BATCH /* 7 */:
                return b((ObservableField) obj, i2);
            case 8:
                return e((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
