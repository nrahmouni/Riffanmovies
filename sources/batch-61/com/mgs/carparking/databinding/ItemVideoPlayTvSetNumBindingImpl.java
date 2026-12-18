package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import i9.c3;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemVideoPlayTvSetNumBindingImpl extends ItemVideoPlayTvSetNumBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts f = null;

    @Nullable
    public static final SparseIntArray g = null;

    @NonNull
    public final RelativeLayout c;

    @NonNull
    public final TextView d;
    public long e;

    public ItemVideoPlayTvSetNumBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f, g));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.e != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.e = 16L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        d((c3) obj);
        return true;
    }

    public ItemVideoPlayTvSetNumBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (ImageView) objArr[2]);
        this.e = -1L;
        ((ItemVideoPlayTvSetNumBinding) this).a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.c = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.d = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.e |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.e |= 1;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.e |= 2;
        }
        return true;
    }

    public void d(@Nullable c3 c3Var) {
        ((ItemVideoPlayTvSetNumBinding) this).b = c3Var;
        synchronized (this) {
            this.e |= 8;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0094 */
    /* JADX WARN: Code duplicated, block: B:49:0x0096 */
    /* JADX WARN: Code duplicated, block: B:50:0x0099 */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc */
    /* JADX WARN: Code duplicated, block: B:64:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:67:0x00ca */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf */
    /* JADX WARN: Code duplicated, block: B:72:0x00dc */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:77:0x00ef */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:83:0x0108 */
    /* JADX WARN: Code duplicated, block: B:86:0x0114 */
    /* JADX WARN: Code duplicated, block: B:88:0x011b */
    /* JADX WARN: Code duplicated, block: B:95:? */
    public void executeBindings() {
        long j;
        boolean zSafeUnbox;
        b bVar;
        Drawable drawable;
        String str;
        long j2;
        int colorFromResource;
        long j3;
        ObservableField observableField;
        Boolean bool;
        boolean zSafeUnbox2;
        long j4;
        ObservableField observableField2;
        long j5;
        long j6;
        synchronized (this) {
            j = this.e;
            this.e = 0L;
        }
        c3 c3Var = ((ItemVideoPlayTvSetNumBinding) this).b;
        int i = 0;
        if ((31 & j) != 0) {
            bVar = ((j & 24) == 0 || c3Var == null) ? null : c3Var.g;
            if ((j & 27) != 0) {
                ObservableField observableField3 = c3Var != null ? c3Var.e : null;
                updateRegistration(1, observableField3);
                zSafeUnbox = ViewDataBinding.safeUnbox(observableField3 != null ? (Boolean) observableField3.get() : null);
                if ((j & 26) != 0) {
                    if (zSafeUnbox) {
                        j5 = j | 64;
                        j6 = 256;
                    } else {
                        j5 = j | 32;
                        j6 = 128;
                    }
                    j = j5 | j6;
                }
                if ((j & 27) != 0) {
                    j = zSafeUnbox ? j | 1024 : j | 512;
                }
                if ((j & 26) != 0) {
                    i = zSafeUnbox ? 0 : 8;
                    drawable = AppCompatResources.getDrawable(this.d.getContext(), zSafeUnbox ? R.drawable.bg_home_search_tv_set_num_selector : R.drawable.bg_home_search_tv_set_num);
                }
                if ((j & 28) == 0) {
                    if (c3Var != null) {
                        observableField2 = c3Var.c;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(2, observableField2);
                    str = observableField2 != null ? (String) observableField2.get() : null;
                }
                j2 = 512 & j;
                if (j2 != 0) {
                    if (c3Var != null) {
                        observableField = c3Var.d;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(0, observableField);
                    if (observableField != null) {
                        bool = (Boolean) observableField.get();
                    } else {
                        bool = null;
                    }
                    zSafeUnbox2 = ViewDataBinding.safeUnbox(bool);
                    if (j2 != 0) {
                        if (zSafeUnbox2) {
                            j4 = 4096;
                        } else {
                            j4 = 2048;
                        }
                        j |= j4;
                    }
                    colorFromResource = ViewDataBinding.getColorFromResource(this.d, R.color.color_999999);
                } else {
                    colorFromResource = 0;
                }
                j3 = j & 27;
                if (j3 == 0) {
                    colorFromResource = 0;
                } else if (zSafeUnbox) {
                    colorFromResource = ViewDataBinding.getColorFromResource(this.d, R.color.color_commen);
                }
                if ((26 & j) != 0) {
                    ((ItemVideoPlayTvSetNumBinding) this).a.setVisibility(i);
                    ViewBindingAdapter.setBackground(this.d, drawable);
                }
                if ((24 & j) != 0) {
                    a.b(this.c, bVar, false);
                }
                if ((j & 28) != 0) {
                    TextViewBindingAdapter.setText(this.d, str);
                }
                if (j3 != 0) {
                    this.d.setTextColor(colorFromResource);
                }
            }
            zSafeUnbox = false;
            drawable = null;
            if ((j & 28) == 0) {
                if (c3Var != null) {
                    observableField2 = c3Var.c;
                } else {
                    observableField2 = null;
                }
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                }
            }
            j2 = 512 & j;
            if (j2 != 0) {
                if (c3Var != null) {
                    observableField = c3Var.d;
                } else {
                    observableField = null;
                }
                updateRegistration(0, observableField);
                if (observableField != null) {
                    bool = (Boolean) observableField.get();
                } else {
                    bool = null;
                }
                zSafeUnbox2 = ViewDataBinding.safeUnbox(bool);
                if (j2 != 0) {
                    if (zSafeUnbox2) {
                        j4 = 4096;
                    } else {
                        j4 = 2048;
                    }
                    j |= j4;
                }
                colorFromResource = ViewDataBinding.getColorFromResource(this.d, R.color.color_999999);
            } else {
                colorFromResource = 0;
            }
            j3 = j & 27;
            if (j3 == 0) {
                colorFromResource = 0;
            } else if (zSafeUnbox) {
                colorFromResource = ViewDataBinding.getColorFromResource(this.d, R.color.color_commen);
            }
            if ((26 & j) != 0) {
                ((ItemVideoPlayTvSetNumBinding) this).a.setVisibility(i);
                ViewBindingAdapter.setBackground(this.d, drawable);
            }
            if ((24 & j) != 0) {
                a.b(this.c, bVar, false);
            }
            if ((j & 28) != 0) {
                TextViewBindingAdapter.setText(this.d, str);
            }
            if (j3 != 0) {
                this.d.setTextColor(colorFromResource);
            }
        }
        zSafeUnbox = false;
        i = 0;
        bVar = null;
        drawable = null;
        j2 = 512 & j;
        if (j2 != 0) {
            if (c3Var != null) {
                observableField = c3Var.d;
            } else {
                observableField = null;
            }
            updateRegistration(0, observableField);
            if (observableField != null) {
                bool = (Boolean) observableField.get();
            } else {
                bool = null;
            }
            zSafeUnbox2 = ViewDataBinding.safeUnbox(bool);
            if (j2 != 0) {
                if (zSafeUnbox2) {
                    j4 = 4096;
                } else {
                    j4 = 2048;
                }
                j |= j4;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(this.d, R.color.color_999999);
        } else {
            colorFromResource = 0;
        }
        j3 = j & 27;
        if (j3 == 0) {
            colorFromResource = 0;
        } else if (zSafeUnbox) {
            colorFromResource = ViewDataBinding.getColorFromResource(this.d, R.color.color_commen);
        }
        if ((26 & j) != 0) {
            ((ItemVideoPlayTvSetNumBinding) this).a.setVisibility(i);
            ViewBindingAdapter.setBackground(this.d, drawable);
        }
        if ((24 & j) != 0) {
            a.b(this.c, bVar, false);
        }
        if ((j & 28) != 0) {
            TextViewBindingAdapter.setText(this.d, str);
        }
        if (j3 != 0) {
            this.d.setTextColor(colorFromResource);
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
        return a((ObservableField) obj, i2);
    }
}
