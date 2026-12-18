package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.mgs.carparking.model.LOOKCHANNELVIEWMODEL;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import i9.a2;
import i9.c2;
import i9.y1;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class FragmentChannelLookBindingImpl extends FragmentChannelLookBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts A = null;

    @Nullable
    public static final SparseIntArray B;

    @NonNull
    public final RelativeLayout q;

    @NonNull
    public final RelativeLayout r;

    @NonNull
    public final Button s;

    @NonNull
    public final RelativeLayout t;

    @NonNull
    public final RecyclerView u;

    @NonNull
    public final RecyclerView v;

    @NonNull
    public final RelativeLayout w;

    @NonNull
    public final RelativeLayout x;

    @NonNull
    public final RecyclerView y;
    public long z;

    public FragmentChannelLookBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, A, B));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.z != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.z = 2048L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        k((LOOKCHANNELVIEWMODEL) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.appBarLayout, 13);
        sparseIntArray.put(R.id.collapsingToolbarLayout, 14);
        sparseIntArray.put(R.id.sortToolbar, 15);
        sparseIntArray.put(R.id.sortToolbar_title, 16);
        sparseIntArray.put(R.id.ll_top, 17);
        sparseIntArray.put(R.id.tv_name, 18);
        sparseIntArray.put(R.id.img_loading1, 19);
        sparseIntArray.put(R.id.refresh_layout, 20);
        sparseIntArray.put(R.id.header, 21);
        sparseIntArray.put(R.id.tv_empty, 22);
        sparseIntArray.put(R.id.img_loading, 23);
    }

    public FragmentChannelLookBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 10, (AppBarLayout) objArr[13], (RecyclerView) objArr[2], (RecyclerView) objArr[6], (CollapsingToolbarLayout) objArr[14], (WaterDropHeader) objArr[21], (ImageView) objArr[23], (ImageView) objArr[19], (LinearLayout) objArr[17], (SmartRefreshLayout) objArr[20], (RelativeLayout) objArr[1], (RecyclerView) objArr[3], (Toolbar) objArr[15], (TextView) objArr[16], (TextView) objArr[22], (TextView) objArr[18]);
        this.z = -1L;
        ((FragmentChannelLookBinding) this).b.setTag(null);
        ((FragmentChannelLookBinding) this).c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.q = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[10];
        this.r = relativeLayout2;
        relativeLayout2.setTag(null);
        Button button = (Button) objArr[11];
        this.s = button;
        button.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[12];
        this.t = relativeLayout3;
        relativeLayout3.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[4];
        this.u = recyclerView;
        recyclerView.setTag(null);
        RecyclerView recyclerView2 = (RecyclerView) objArr[5];
        this.v = recyclerView2;
        recyclerView2.setTag(null);
        RelativeLayout relativeLayout4 = (RelativeLayout) objArr[7];
        this.w = relativeLayout4;
        relativeLayout4.setTag(null);
        RelativeLayout relativeLayout5 = (RelativeLayout) objArr[8];
        this.x = relativeLayout5;
        relativeLayout5.setTag(null);
        RecyclerView recyclerView3 = (RecyclerView) objArr[9];
        this.y = recyclerView3;
        recyclerView3.setTag(null);
        ((FragmentChannelLookBinding) this).j.setTag(null);
        ((FragmentChannelLookBinding) this).k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 1;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 256;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 4;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 512;
        }
        return true;
    }

    public final boolean e(ObservableList<c2> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 16;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0085 */
    /* JADX WARN: Code duplicated, block: B:70:0x0101 */
    /* JADX WARN: Code duplicated, block: B:71:0x0103 */
    /* JADX WARN: Code duplicated, block: B:72:0x010c */
    /* JADX WARN: Code duplicated, block: B:74:0x0119 */
    /* JADX WARN: Code duplicated, block: B:77:0x0126 */
    /* JADX WARN: Code duplicated, block: B:79:0x012a */
    /* JADX WARN: Code duplicated, block: B:80:0x012f */
    /* JADX WARN: Code duplicated, block: B:83:0x013a */
    /* JADX WARN: Code duplicated, block: B:84:0x0141 */
    /* JADX WARN: Code duplicated, block: B:88:0x014f */
    /* JADX WARN: Code duplicated, block: B:89:0x0151 */
    /* JADX WARN: Code duplicated, block: B:90:0x0154 */
    /* JADX WARN: Code duplicated, block: B:93:0x015d */
    /* JADX WARN: Multi-variable type inference failed */
    public void executeBindings() {
        long j;
        Boolean bool;
        c cVar;
        ObservableList observableList;
        b bVar;
        b bVar2;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        c cVar2;
        ObservableList observableList2;
        c cVar3;
        ObservableList observableList3;
        ObservableList observableList4;
        c cVar4;
        c cVar5;
        ObservableList observableList5;
        ObservableList observableList6;
        c cVar6;
        ObservableList observableList7;
        Object obj;
        ObservableList observableList8;
        c cVar7;
        ObservableList observableList9;
        c cVar8;
        ObservableList observableList10;
        ObservableList observableList11;
        c cVar9;
        b bVar3;
        b bVar4;
        b bVar5;
        Boolean bool5;
        c cVar10;
        ObservableList observableList12;
        c cVar11;
        Boolean bool6;
        ObservableField observableField;
        ObservableField observableField2;
        c cVar12;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        LOOKCHANNELVIEWMODEL lookchannelviewmodel = ((FragmentChannelLookBinding) this).p;
        Object obj2 = null;
        if ((4095 & j) != 0) {
            if ((j & 3200) != 0) {
                if (lookchannelviewmodel != null) {
                    cVar6 = lookchannelviewmodel.z;
                    observableList7 = lookchannelviewmodel.y;
                } else {
                    cVar6 = null;
                    observableList7 = null;
                }
                updateRegistration(7, observableList7);
            } else {
                cVar6 = null;
                observableList7 = null;
            }
            if ((j & 3104) != 0) {
                if (lookchannelviewmodel != null) {
                    obj = lookchannelviewmodel.F;
                    observableList8 = lookchannelviewmodel.E;
                } else {
                    obj = null;
                    observableList8 = null;
                }
                updateRegistration(5, observableList8);
            } else {
                obj = null;
                observableList8 = null;
            }
            if ((j & 3074) != 0) {
                if (lookchannelviewmodel != null) {
                    cVar7 = lookchannelviewmodel.H;
                    observableList9 = lookchannelviewmodel.G;
                } else {
                    cVar7 = null;
                    observableList9 = null;
                }
                updateRegistration(1, observableList9);
            } else {
                cVar7 = null;
                observableList9 = null;
            }
            if ((j & 3073) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField3 = lookchannelviewmodel != null ? lookchannelviewmodel.m : null;
                updateRegistration(0, observableField3);
                if (observableField3 != null) {
                    bool2 = (Boolean) observableField3.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 3080) != 0) {
                if (lookchannelviewmodel != null) {
                    cVar8 = lookchannelviewmodel.B;
                    observableList10 = lookchannelviewmodel.A;
                } else {
                    cVar8 = null;
                    observableList10 = null;
                }
                updateRegistration(3, observableList10);
            } else {
                cVar8 = null;
                observableList10 = null;
            }
            if ((j & 3136) != 0) {
                if (lookchannelviewmodel != null) {
                    cVar9 = lookchannelviewmodel.x;
                    observableList11 = lookchannelviewmodel.w;
                } else {
                    observableList11 = null;
                    cVar9 = null;
                }
                updateRegistration(6, observableList11);
            } else {
                observableList11 = null;
                cVar9 = null;
            }
            if ((j & 3072) == 0 || lookchannelviewmodel == null) {
                bVar3 = null;
                bVar4 = null;
            } else {
                bVar4 = lookchannelviewmodel.L;
                bVar3 = lookchannelviewmodel.K;
            }
            if ((j & 3076) != 0) {
                bVar5 = bVar3;
                ObservableField observableField4 = lookchannelviewmodel != null ? lookchannelviewmodel.o : null;
                updateRegistration(2, observableField4);
                if (observableField4 != null) {
                    bool5 = (Boolean) observableField4.get();
                }
                if ((j & 3088) != 0) {
                    if (lookchannelviewmodel != null) {
                        observableList12 = lookchannelviewmodel.C;
                        cVar12 = lookchannelviewmodel.D;
                    } else {
                        observableList12 = null;
                        cVar12 = null;
                    }
                    updateRegistration(4, observableList12);
                    cVar10 = cVar12;
                } else {
                    bool5 = bool5;
                    cVar10 = null;
                    observableList12 = null;
                }
                if ((j & 3328) != 0) {
                    cVar11 = cVar10;
                    if (lookchannelviewmodel != null) {
                        observableField2 = lookchannelviewmodel.n;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(8, observableField2);
                    if (observableField2 != null) {
                        bool6 = (Boolean) observableField2.get();
                    }
                    if ((j & 3584) != 0) {
                        if (lookchannelviewmodel != null) {
                            observableField = lookchannelviewmodel.l;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(9, observableField);
                        if (observableField != null) {
                            obj2 = (Boolean) observableField.get();
                        }
                    }
                    cVar3 = cVar6;
                    observableList3 = observableList7;
                    cVar4 = cVar9;
                    cVar = cVar7;
                    observableList = observableList9;
                    observableList4 = observableList8;
                    cVar5 = cVar8;
                    observableList6 = observableList10;
                    bool = obj2;
                    observableList5 = observableList11;
                    bVar2 = bVar5;
                    bool3 = bool5;
                    cVar2 = cVar11;
                    bool4 = bool6;
                    obj2 = obj;
                    bVar = bVar4;
                    observableList2 = observableList12;
                } else {
                    cVar11 = cVar10;
                    observableList12 = observableList12;
                }
                bool6 = null;
                if ((j & 3584) != 0) {
                    if (lookchannelviewmodel != null) {
                        observableField = lookchannelviewmodel.l;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(9, observableField);
                    if (observableField != null) {
                        obj2 = (Boolean) observableField.get();
                    }
                }
                cVar3 = cVar6;
                observableList3 = observableList7;
                cVar4 = cVar9;
                cVar = cVar7;
                observableList = observableList9;
                observableList4 = observableList8;
                cVar5 = cVar8;
                observableList6 = observableList10;
                bool = obj2;
                observableList5 = observableList11;
                bVar2 = bVar5;
                bool3 = bool5;
                cVar2 = cVar11;
                bool4 = bool6;
                obj2 = obj;
                bVar = bVar4;
                observableList2 = observableList12;
            } else {
                bVar5 = bVar3;
                bVar4 = bVar4;
            }
            bool5 = null;
            if ((j & 3088) != 0) {
                if (lookchannelviewmodel != null) {
                    observableList12 = lookchannelviewmodel.C;
                    cVar12 = lookchannelviewmodel.D;
                } else {
                    observableList12 = null;
                    cVar12 = null;
                }
                updateRegistration(4, observableList12);
                cVar10 = cVar12;
            } else {
                bool5 = bool5;
                cVar10 = null;
                observableList12 = null;
            }
            if ((j & 3328) != 0) {
                cVar11 = cVar10;
                if (lookchannelviewmodel != null) {
                    observableField2 = lookchannelviewmodel.n;
                } else {
                    observableField2 = null;
                }
                updateRegistration(8, observableField2);
                if (observableField2 != null) {
                    bool6 = (Boolean) observableField2.get();
                }
                if ((j & 3584) != 0) {
                    if (lookchannelviewmodel != null) {
                        observableField = lookchannelviewmodel.l;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(9, observableField);
                    if (observableField != null) {
                        obj2 = (Boolean) observableField.get();
                    }
                }
                cVar3 = cVar6;
                observableList3 = observableList7;
                cVar4 = cVar9;
                cVar = cVar7;
                observableList = observableList9;
                observableList4 = observableList8;
                cVar5 = cVar8;
                observableList6 = observableList10;
                bool = obj2;
                observableList5 = observableList11;
                bVar2 = bVar5;
                bool3 = bool5;
                cVar2 = cVar11;
                bool4 = bool6;
                obj2 = obj;
                bVar = bVar4;
                observableList2 = observableList12;
            } else {
                cVar11 = cVar10;
                observableList12 = observableList12;
            }
            bool6 = null;
            if ((j & 3584) != 0) {
                if (lookchannelviewmodel != null) {
                    observableField = lookchannelviewmodel.l;
                } else {
                    observableField = null;
                }
                updateRegistration(9, observableField);
                if (observableField != null) {
                    obj2 = (Boolean) observableField.get();
                }
            }
            cVar3 = cVar6;
            observableList3 = observableList7;
            cVar4 = cVar9;
            cVar = cVar7;
            observableList = observableList9;
            observableList4 = observableList8;
            cVar5 = cVar8;
            observableList6 = observableList10;
            bool = obj2;
            observableList5 = observableList11;
            bVar2 = bVar5;
            bool3 = bool5;
            cVar2 = cVar11;
            bool4 = bool6;
            obj2 = obj;
            bVar = bVar4;
            observableList2 = observableList12;
        } else {
            bool = 0;
            cVar = null;
            observableList = null;
            bVar = null;
            bVar2 = null;
            bool2 = null;
            bool3 = null;
            bool4 = null;
            cVar2 = null;
            observableList2 = null;
            cVar3 = null;
            observableList3 = null;
            observableList4 = null;
            cVar4 = null;
            cVar5 = null;
            observableList5 = null;
            observableList6 = null;
        }
        if ((2048 & j) != 0) {
            ViewAdapter.b(((FragmentChannelLookBinding) this).b, a.c(0, false));
            ViewAdapter.b(((FragmentChannelLookBinding) this).c, a.c(0, false));
            ViewAdapter.b(this.u, a.c(0, false));
            ViewAdapter.b(this.v, a.c(0, false));
            ViewAdapter.b(this.y, a.a(4));
            ViewAdapter.b(((FragmentChannelLookBinding) this).k, a.c(0, false));
        }
        if ((j & 3200) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentChannelLookBinding) this).b, cVar3, observableList3, null, null, null, null);
        }
        if ((j & 3074) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentChannelLookBinding) this).c, cVar, observableList, null, null, null, null);
        }
        if ((j & 3584) != 0) {
            rj.a.a(this.r, bool);
        }
        if ((j & 3072) != 0) {
            rj.a.b(this.s, bVar, false);
            rj.a.b(((FragmentChannelLookBinding) this).j, bVar2, false);
        }
        if ((j & 3073) != 0) {
            rj.a.a(this.t, bool2);
        }
        if ((3088 & j) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.u, cVar2, observableList2, null, null, null, null);
        }
        if ((j & 3104) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.v, obj2, observableList4, null, null, null, null);
        }
        if ((3076 & j) != 0) {
            rj.a.a(this.w, bool3);
        }
        if ((3328 & j) != 0) {
            rj.a.a(this.x, bool4);
        }
        if ((3136 & j) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.y, cVar4, observableList5, null, null, null, null);
        }
        if ((j & 3080) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentChannelLookBinding) this).k, cVar5, observableList6, null, null, null, null);
        }
    }

    public final boolean f(ObservableList<a2> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 128;
        }
        return true;
    }

    public final boolean g(ObservableList<y1> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 64;
        }
        return true;
    }

    public final boolean h(ObservableList<c2> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    public final boolean i(ObservableList<c2> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 8;
        }
        return true;
    }

    public final boolean j(ObservableList<c2> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 32;
        }
        return true;
    }

    public void k(@Nullable LOOKCHANNELVIEWMODEL lookchannelviewmodel) {
        ((FragmentChannelLookBinding) this).p = lookchannelviewmodel;
        synchronized (this) {
            this.z |= 1024;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return a((ObservableField) obj, i2);
            case 1:
                return h((ObservableList) obj, i2);
            case 2:
                return c((ObservableField) obj, i2);
            case 3:
                return i((ObservableList) obj, i2);
            case 4:
                return e((ObservableList) obj, i2);
            case 5:
                return j((ObservableList) obj, i2);
            case 6:
                return g((ObservableList) obj, i2);
            case 7:
                return f((ObservableList) obj, i2);
            case 8:
                return b((ObservableField) obj, i2);
            case 9:
                return d((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
