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
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.CustomInfoManager;
import com.mgs.carparking.model.CHANNELVIEWMODEL;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import i9.p0;
import i9.q0;
import i9.s0;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class FragmentChannelBindingImpl extends FragmentChannelBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts G = null;

    @Nullable
    public static final SparseIntArray H;

    @NonNull
    public final ImageView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final RelativeLayout C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final RecyclerView E;
    public long F;

    @NonNull
    public final RelativeLayout q;

    @NonNull
    public final ImageView r;

    @NonNull
    public final TextView s;

    @NonNull
    public final RelativeLayout t;

    @NonNull
    public final RelativeLayout u;

    @NonNull
    public final RecyclerView v;

    @NonNull
    public final RelativeLayout w;

    @NonNull
    public final Button x;

    @NonNull
    public final RelativeLayout y;

    @NonNull
    public final RelativeLayout z;

    public FragmentChannelBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 30, G, H));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.F != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.F = 8192L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        m((CHANNELVIEWMODEL) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.appBarLayout, 18);
        sparseIntArray.put(R.id.collapsingToolbarLayout, 19);
        sparseIntArray.put(R.id.sortToolbar, 20);
        sparseIntArray.put(R.id.rl_title, 21);
        sparseIntArray.put(R.id.sortToolbar_title, 22);
        sparseIntArray.put(R.id.ll_top, 23);
        sparseIntArray.put(R.id.tv_name, 24);
        sparseIntArray.put(R.id.img_loading1, 25);
        sparseIntArray.put(R.id.refresh_layout, 26);
        sparseIntArray.put(R.id.header, 27);
        sparseIntArray.put(R.id.tv_empty, 28);
        sparseIntArray.put(R.id.img_loading, 29);
    }

    public FragmentChannelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 12, (AppBarLayout) objArr[18], (RecyclerView) objArr[6], (RecyclerView) objArr[10], (CollapsingToolbarLayout) objArr[19], (WaterDropHeader) objArr[27], (ImageView) objArr[29], (ImageView) objArr[25], (LinearLayout) objArr[23], (SmartRefreshLayout) objArr[26], (RelativeLayout) objArr[21], (RecyclerView) objArr[7], (Toolbar) objArr[20], (TextView) objArr[22], (TextView) objArr[28], (TextView) objArr[24]);
        this.F = -1L;
        ((FragmentChannelBinding) this).b.setTag(null);
        ((FragmentChannelBinding) this).c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.q = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.r = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[11];
        this.s = textView;
        textView.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[12];
        this.t = relativeLayout2;
        relativeLayout2.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[13];
        this.u = relativeLayout3;
        relativeLayout3.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[14];
        this.v = recyclerView;
        recyclerView.setTag(null);
        RelativeLayout relativeLayout4 = (RelativeLayout) objArr[15];
        this.w = relativeLayout4;
        relativeLayout4.setTag(null);
        Button button = (Button) objArr[16];
        this.x = button;
        button.setTag(null);
        RelativeLayout relativeLayout5 = (RelativeLayout) objArr[17];
        this.y = relativeLayout5;
        relativeLayout5.setTag(null);
        RelativeLayout relativeLayout6 = (RelativeLayout) objArr[2];
        this.z = relativeLayout6;
        relativeLayout6.setTag(null);
        ImageView imageView2 = (ImageView) objArr[3];
        this.A = imageView2;
        imageView2.setTag(null);
        TextView textView2 = (TextView) objArr[4];
        this.B = textView2;
        textView2.setTag(null);
        RelativeLayout relativeLayout7 = (RelativeLayout) objArr[5];
        this.C = relativeLayout7;
        relativeLayout7.setTag(null);
        RecyclerView recyclerView2 = (RecyclerView) objArr[8];
        this.D = recyclerView2;
        recyclerView2.setTag(null);
        RecyclerView recyclerView3 = (RecyclerView) objArr[9];
        this.E = recyclerView3;
        recyclerView3.setTag(null);
        ((FragmentChannelBinding) this).k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 1;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 1024;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 4;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 2048;
        }
        return true;
    }

    public final boolean e(ObservableList<s0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 32;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018a */
    /* JADX WARN: Code duplicated, block: B:103:0x0195 */
    /* JADX WARN: Code duplicated, block: B:104:0x019c */
    /* JADX WARN: Code duplicated, block: B:108:0x01aa */
    /* JADX WARN: Code duplicated, block: B:109:0x01ac */
    /* JADX WARN: Code duplicated, block: B:110:0x01af */
    /* JADX WARN: Code duplicated, block: B:113:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 */
    /* JADX WARN: Code duplicated, block: B:70:0x010b */
    /* JADX WARN: Code duplicated, block: B:71:0x010d */
    /* JADX WARN: Code duplicated, block: B:72:0x0112 */
    /* JADX WARN: Code duplicated, block: B:75:0x011c */
    /* JADX WARN: Code duplicated, block: B:76:0x0123 */
    /* JADX WARN: Code duplicated, block: B:80:0x0131 */
    /* JADX WARN: Code duplicated, block: B:81:0x0133 */
    /* JADX WARN: Code duplicated, block: B:82:0x013c */
    /* JADX WARN: Code duplicated, block: B:84:0x0149 */
    /* JADX WARN: Code duplicated, block: B:87:0x0158 */
    /* JADX WARN: Code duplicated, block: B:89:0x015c */
    /* JADX WARN: Code duplicated, block: B:90:0x0161 */
    /* JADX WARN: Code duplicated, block: B:93:0x016c */
    /* JADX WARN: Code duplicated, block: B:94:0x0173 */
    /* JADX WARN: Code duplicated, block: B:98:0x0183 */
    /* JADX WARN: Code duplicated, block: B:99:0x0185 */
    /* JADX WARN: Multi-variable type inference failed */
    public void executeBindings() {
        long j;
        b bVar;
        c cVar;
        ObservableList observableList;
        String str;
        Boolean bool;
        Object obj;
        b bVar2;
        String str2;
        Boolean bool2;
        b bVar3;
        Boolean bool3;
        c cVar2;
        ObservableList observableList2;
        ObservableList observableList3;
        c cVar3;
        ObservableList observableList4;
        c cVar4;
        c cVar5;
        ObservableList observableList5;
        ObservableList observableList6;
        c cVar6;
        ObservableList observableList7;
        c cVar7;
        ObservableList observableList8;
        c cVar8;
        ObservableList observableList9;
        Boolean bool4;
        c cVar9;
        ObservableList observableList10;
        b bVar4;
        b bVar5;
        ObservableList observableList11;
        Boolean bool5;
        String str3;
        Object obj2;
        Object obj3;
        String str4;
        Boolean bool6;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        Object obj4;
        ObservableField observableField4;
        synchronized (this) {
            j = this.F;
            this.F = 0L;
        }
        CHANNELVIEWMODEL channelviewmodel = ((FragmentChannelBinding) this).p;
        Object obj5 = null;
        if ((16383 & j) != 0) {
            if ((j & 12800) != 0) {
                if (channelviewmodel != null) {
                    cVar6 = channelviewmodel.A;
                    observableList7 = channelviewmodel.z;
                } else {
                    cVar6 = null;
                    observableList7 = null;
                }
                updateRegistration(9, observableList7);
            } else {
                cVar6 = null;
                observableList7 = null;
            }
            if ((j & 12352) != 0) {
                if (channelviewmodel != null) {
                    cVar7 = channelviewmodel.G;
                    observableList8 = channelviewmodel.F;
                } else {
                    cVar7 = null;
                    observableList8 = null;
                }
                updateRegistration(6, observableList8);
            } else {
                cVar7 = null;
                observableList8 = null;
            }
            if ((j & 12290) != 0) {
                if (channelviewmodel != null) {
                    cVar8 = channelviewmodel.I;
                    observableList9 = channelviewmodel.H;
                } else {
                    cVar8 = null;
                    observableList9 = null;
                }
                updateRegistration(1, observableList9);
            } else {
                cVar8 = null;
                observableList9 = null;
            }
            if ((j & 12289) == 0) {
                bool4 = null;
            } else {
                ObservableField observableField5 = channelviewmodel != null ? channelviewmodel.n : null;
                updateRegistration(0, observableField5);
                if (observableField5 != null) {
                    bool4 = (Boolean) observableField5.get();
                } else {
                    bool4 = null;
                }
            }
            if ((j & 12304) != 0) {
                if (channelviewmodel != null) {
                    cVar9 = channelviewmodel.C;
                    observableList10 = channelviewmodel.B;
                } else {
                    cVar9 = null;
                    observableList10 = null;
                }
                updateRegistration(4, observableList10);
            } else {
                cVar9 = null;
                observableList10 = null;
            }
            if ((j & 12288) == 0 || channelviewmodel == null) {
                bVar4 = null;
                bVar5 = null;
                bVar3 = null;
            } else {
                bVar3 = channelviewmodel.J;
                bVar4 = channelviewmodel.L;
                bVar5 = channelviewmodel.K;
            }
            if ((j & 12416) != 0) {
                if (channelviewmodel != null) {
                    cVar2 = channelviewmodel.y;
                    observableList11 = channelviewmodel.x;
                } else {
                    observableList11 = null;
                    cVar2 = null;
                }
                updateRegistration(7, observableList11);
            } else {
                bVar5 = bVar5;
                observableList11 = null;
                cVar2 = null;
            }
            if ((j & 12292) != 0) {
                ObservableField observableField6 = channelviewmodel != null ? channelviewmodel.p : null;
                updateRegistration(2, observableField6);
                if (observableField6 != null) {
                    bool5 = (Boolean) observableField6.get();
                }
                if ((j & 12296) != 0) {
                    if (channelviewmodel != null) {
                        observableField4 = channelviewmodel.q;
                    } else {
                        observableField4 = null;
                    }
                    updateRegistration(3, observableField4);
                    if (observableField4 != null) {
                        str3 = (String) observableField4.get();
                    }
                    if ((j & 12320) != 0) {
                        if (channelviewmodel != null) {
                            observableList3 = channelviewmodel.D;
                            obj4 = channelviewmodel.E;
                        } else {
                            observableList3 = null;
                            obj4 = null;
                        }
                        updateRegistration(5, observableList3);
                        obj2 = obj4;
                    } else {
                        str3 = str3;
                        obj2 = null;
                        observableList3 = null;
                    }
                    if ((j & 12544) != 0) {
                        obj3 = obj2;
                        if (channelviewmodel != null) {
                            observableField3 = channelviewmodel.g;
                        } else {
                            observableField3 = null;
                        }
                        updateRegistration(8, observableField3);
                        if (observableField3 != null) {
                            str4 = (String) observableField3.get();
                        }
                        if ((j & 13312) != 0) {
                            if (channelviewmodel != null) {
                                observableField2 = channelviewmodel.o;
                            } else {
                                observableField2 = null;
                            }
                            updateRegistration(10, observableField2);
                            if (observableField2 != null) {
                                bool6 = (Boolean) observableField2.get();
                            }
                            if ((j & 14336) != 0) {
                                if (channelviewmodel != null) {
                                    observableField = channelviewmodel.m;
                                } else {
                                    observableField = null;
                                }
                                updateRegistration(11, observableField);
                                if (observableField != null) {
                                    obj5 = (Boolean) observableField.get();
                                }
                            }
                            cVar3 = cVar6;
                            cVar4 = cVar7;
                            observableList5 = observableList8;
                            cVar = cVar8;
                            observableList = observableList9;
                            bool = bool4;
                            cVar5 = cVar9;
                            observableList6 = observableList10;
                            observableList4 = observableList7;
                            obj = obj5;
                            bVar = bVar4;
                            bVar2 = bVar5;
                            observableList2 = observableList11;
                            bool2 = bool5;
                            str2 = str3;
                            obj5 = obj3;
                            str = str4;
                            bool3 = bool6;
                        } else {
                            str4 = str4;
                        }
                        bool6 = null;
                        if ((j & 14336) != 0) {
                            if (channelviewmodel != null) {
                                observableField = channelviewmodel.m;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                obj5 = (Boolean) observableField.get();
                            }
                        }
                        cVar3 = cVar6;
                        cVar4 = cVar7;
                        observableList5 = observableList8;
                        cVar = cVar8;
                        observableList = observableList9;
                        bool = bool4;
                        cVar5 = cVar9;
                        observableList6 = observableList10;
                        observableList4 = observableList7;
                        obj = obj5;
                        bVar = bVar4;
                        bVar2 = bVar5;
                        observableList2 = observableList11;
                        bool2 = bool5;
                        str2 = str3;
                        obj5 = obj3;
                        str = str4;
                        bool3 = bool6;
                    } else {
                        obj3 = obj2;
                        observableList3 = observableList3;
                    }
                    str4 = null;
                    if ((j & 13312) != 0) {
                        if (channelviewmodel != null) {
                            observableField2 = channelviewmodel.o;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(10, observableField2);
                        if (observableField2 != null) {
                            bool6 = (Boolean) observableField2.get();
                        }
                        if ((j & 14336) != 0) {
                            if (channelviewmodel != null) {
                                observableField = channelviewmodel.m;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                obj5 = (Boolean) observableField.get();
                            }
                        }
                        cVar3 = cVar6;
                        cVar4 = cVar7;
                        observableList5 = observableList8;
                        cVar = cVar8;
                        observableList = observableList9;
                        bool = bool4;
                        cVar5 = cVar9;
                        observableList6 = observableList10;
                        observableList4 = observableList7;
                        obj = obj5;
                        bVar = bVar4;
                        bVar2 = bVar5;
                        observableList2 = observableList11;
                        bool2 = bool5;
                        str2 = str3;
                        obj5 = obj3;
                        str = str4;
                        bool3 = bool6;
                    } else {
                        str4 = str4;
                    }
                    bool6 = null;
                    if ((j & 14336) != 0) {
                        if (channelviewmodel != null) {
                            observableField = channelviewmodel.m;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            obj5 = (Boolean) observableField.get();
                        }
                    }
                    cVar3 = cVar6;
                    cVar4 = cVar7;
                    observableList5 = observableList8;
                    cVar = cVar8;
                    observableList = observableList9;
                    bool = bool4;
                    cVar5 = cVar9;
                    observableList6 = observableList10;
                    observableList4 = observableList7;
                    obj = obj5;
                    bVar = bVar4;
                    bVar2 = bVar5;
                    observableList2 = observableList11;
                    bool2 = bool5;
                    str2 = str3;
                    obj5 = obj3;
                    str = str4;
                    bool3 = bool6;
                } else {
                    bool5 = bool5;
                }
                str3 = null;
                if ((j & 12320) != 0) {
                    if (channelviewmodel != null) {
                        observableList3 = channelviewmodel.D;
                        obj4 = channelviewmodel.E;
                    } else {
                        observableList3 = null;
                        obj4 = null;
                    }
                    updateRegistration(5, observableList3);
                    obj2 = obj4;
                } else {
                    str3 = str3;
                    obj2 = null;
                    observableList3 = null;
                }
                if ((j & 12544) != 0) {
                    obj3 = obj2;
                    if (channelviewmodel != null) {
                        observableField3 = channelviewmodel.g;
                    } else {
                        observableField3 = null;
                    }
                    updateRegistration(8, observableField3);
                    if (observableField3 != null) {
                        str4 = (String) observableField3.get();
                    }
                    if ((j & 13312) != 0) {
                        if (channelviewmodel != null) {
                            observableField2 = channelviewmodel.o;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(10, observableField2);
                        if (observableField2 != null) {
                            bool6 = (Boolean) observableField2.get();
                        }
                        if ((j & 14336) != 0) {
                            if (channelviewmodel != null) {
                                observableField = channelviewmodel.m;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                obj5 = (Boolean) observableField.get();
                            }
                        }
                        cVar3 = cVar6;
                        cVar4 = cVar7;
                        observableList5 = observableList8;
                        cVar = cVar8;
                        observableList = observableList9;
                        bool = bool4;
                        cVar5 = cVar9;
                        observableList6 = observableList10;
                        observableList4 = observableList7;
                        obj = obj5;
                        bVar = bVar4;
                        bVar2 = bVar5;
                        observableList2 = observableList11;
                        bool2 = bool5;
                        str2 = str3;
                        obj5 = obj3;
                        str = str4;
                        bool3 = bool6;
                    } else {
                        str4 = str4;
                    }
                    bool6 = null;
                    if ((j & 14336) != 0) {
                        if (channelviewmodel != null) {
                            observableField = channelviewmodel.m;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            obj5 = (Boolean) observableField.get();
                        }
                    }
                    cVar3 = cVar6;
                    cVar4 = cVar7;
                    observableList5 = observableList8;
                    cVar = cVar8;
                    observableList = observableList9;
                    bool = bool4;
                    cVar5 = cVar9;
                    observableList6 = observableList10;
                    observableList4 = observableList7;
                    obj = obj5;
                    bVar = bVar4;
                    bVar2 = bVar5;
                    observableList2 = observableList11;
                    bool2 = bool5;
                    str2 = str3;
                    obj5 = obj3;
                    str = str4;
                    bool3 = bool6;
                } else {
                    obj3 = obj2;
                    observableList3 = observableList3;
                }
                str4 = null;
                if ((j & 13312) != 0) {
                    if (channelviewmodel != null) {
                        observableField2 = channelviewmodel.o;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(10, observableField2);
                    if (observableField2 != null) {
                        bool6 = (Boolean) observableField2.get();
                    }
                    if ((j & 14336) != 0) {
                        if (channelviewmodel != null) {
                            observableField = channelviewmodel.m;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            obj5 = (Boolean) observableField.get();
                        }
                    }
                    cVar3 = cVar6;
                    cVar4 = cVar7;
                    observableList5 = observableList8;
                    cVar = cVar8;
                    observableList = observableList9;
                    bool = bool4;
                    cVar5 = cVar9;
                    observableList6 = observableList10;
                    observableList4 = observableList7;
                    obj = obj5;
                    bVar = bVar4;
                    bVar2 = bVar5;
                    observableList2 = observableList11;
                    bool2 = bool5;
                    str2 = str3;
                    obj5 = obj3;
                    str = str4;
                    bool3 = bool6;
                } else {
                    str4 = str4;
                }
                bool6 = null;
                if ((j & 14336) != 0) {
                    if (channelviewmodel != null) {
                        observableField = channelviewmodel.m;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(11, observableField);
                    if (observableField != null) {
                        obj5 = (Boolean) observableField.get();
                    }
                }
                cVar3 = cVar6;
                cVar4 = cVar7;
                observableList5 = observableList8;
                cVar = cVar8;
                observableList = observableList9;
                bool = bool4;
                cVar5 = cVar9;
                observableList6 = observableList10;
                observableList4 = observableList7;
                obj = obj5;
                bVar = bVar4;
                bVar2 = bVar5;
                observableList2 = observableList11;
                bool2 = bool5;
                str2 = str3;
                obj5 = obj3;
                str = str4;
                bool3 = bool6;
            } else {
                observableList11 = observableList11;
            }
            bool5 = null;
            if ((j & 12296) != 0) {
                if (channelviewmodel != null) {
                    observableField4 = channelviewmodel.q;
                } else {
                    observableField4 = null;
                }
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str3 = (String) observableField4.get();
                }
                if ((j & 12320) != 0) {
                    if (channelviewmodel != null) {
                        observableList3 = channelviewmodel.D;
                        obj4 = channelviewmodel.E;
                    } else {
                        observableList3 = null;
                        obj4 = null;
                    }
                    updateRegistration(5, observableList3);
                    obj2 = obj4;
                } else {
                    str3 = str3;
                    obj2 = null;
                    observableList3 = null;
                }
                if ((j & 12544) != 0) {
                    obj3 = obj2;
                    if (channelviewmodel != null) {
                        observableField3 = channelviewmodel.g;
                    } else {
                        observableField3 = null;
                    }
                    updateRegistration(8, observableField3);
                    if (observableField3 != null) {
                        str4 = (String) observableField3.get();
                    }
                    if ((j & 13312) != 0) {
                        if (channelviewmodel != null) {
                            observableField2 = channelviewmodel.o;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(10, observableField2);
                        if (observableField2 != null) {
                            bool6 = (Boolean) observableField2.get();
                        }
                        if ((j & 14336) != 0) {
                            if (channelviewmodel != null) {
                                observableField = channelviewmodel.m;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                obj5 = (Boolean) observableField.get();
                            }
                        }
                        cVar3 = cVar6;
                        cVar4 = cVar7;
                        observableList5 = observableList8;
                        cVar = cVar8;
                        observableList = observableList9;
                        bool = bool4;
                        cVar5 = cVar9;
                        observableList6 = observableList10;
                        observableList4 = observableList7;
                        obj = obj5;
                        bVar = bVar4;
                        bVar2 = bVar5;
                        observableList2 = observableList11;
                        bool2 = bool5;
                        str2 = str3;
                        obj5 = obj3;
                        str = str4;
                        bool3 = bool6;
                    } else {
                        str4 = str4;
                    }
                    bool6 = null;
                    if ((j & 14336) != 0) {
                        if (channelviewmodel != null) {
                            observableField = channelviewmodel.m;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            obj5 = (Boolean) observableField.get();
                        }
                    }
                    cVar3 = cVar6;
                    cVar4 = cVar7;
                    observableList5 = observableList8;
                    cVar = cVar8;
                    observableList = observableList9;
                    bool = bool4;
                    cVar5 = cVar9;
                    observableList6 = observableList10;
                    observableList4 = observableList7;
                    obj = obj5;
                    bVar = bVar4;
                    bVar2 = bVar5;
                    observableList2 = observableList11;
                    bool2 = bool5;
                    str2 = str3;
                    obj5 = obj3;
                    str = str4;
                    bool3 = bool6;
                } else {
                    obj3 = obj2;
                    observableList3 = observableList3;
                }
                str4 = null;
                if ((j & 13312) != 0) {
                    if (channelviewmodel != null) {
                        observableField2 = channelviewmodel.o;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(10, observableField2);
                    if (observableField2 != null) {
                        bool6 = (Boolean) observableField2.get();
                    }
                    if ((j & 14336) != 0) {
                        if (channelviewmodel != null) {
                            observableField = channelviewmodel.m;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            obj5 = (Boolean) observableField.get();
                        }
                    }
                    cVar3 = cVar6;
                    cVar4 = cVar7;
                    observableList5 = observableList8;
                    cVar = cVar8;
                    observableList = observableList9;
                    bool = bool4;
                    cVar5 = cVar9;
                    observableList6 = observableList10;
                    observableList4 = observableList7;
                    obj = obj5;
                    bVar = bVar4;
                    bVar2 = bVar5;
                    observableList2 = observableList11;
                    bool2 = bool5;
                    str2 = str3;
                    obj5 = obj3;
                    str = str4;
                    bool3 = bool6;
                } else {
                    str4 = str4;
                }
                bool6 = null;
                if ((j & 14336) != 0) {
                    if (channelviewmodel != null) {
                        observableField = channelviewmodel.m;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(11, observableField);
                    if (observableField != null) {
                        obj5 = (Boolean) observableField.get();
                    }
                }
                cVar3 = cVar6;
                cVar4 = cVar7;
                observableList5 = observableList8;
                cVar = cVar8;
                observableList = observableList9;
                bool = bool4;
                cVar5 = cVar9;
                observableList6 = observableList10;
                observableList4 = observableList7;
                obj = obj5;
                bVar = bVar4;
                bVar2 = bVar5;
                observableList2 = observableList11;
                bool2 = bool5;
                str2 = str3;
                obj5 = obj3;
                str = str4;
                bool3 = bool6;
            } else {
                bool5 = bool5;
            }
            str3 = null;
            if ((j & 12320) != 0) {
                if (channelviewmodel != null) {
                    observableList3 = channelviewmodel.D;
                    obj4 = channelviewmodel.E;
                } else {
                    observableList3 = null;
                    obj4 = null;
                }
                updateRegistration(5, observableList3);
                obj2 = obj4;
            } else {
                str3 = str3;
                obj2 = null;
                observableList3 = null;
            }
            if ((j & 12544) != 0) {
                obj3 = obj2;
                if (channelviewmodel != null) {
                    observableField3 = channelviewmodel.g;
                } else {
                    observableField3 = null;
                }
                updateRegistration(8, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.get();
                }
                if ((j & 13312) != 0) {
                    if (channelviewmodel != null) {
                        observableField2 = channelviewmodel.o;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(10, observableField2);
                    if (observableField2 != null) {
                        bool6 = (Boolean) observableField2.get();
                    }
                    if ((j & 14336) != 0) {
                        if (channelviewmodel != null) {
                            observableField = channelviewmodel.m;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            obj5 = (Boolean) observableField.get();
                        }
                    }
                    cVar3 = cVar6;
                    cVar4 = cVar7;
                    observableList5 = observableList8;
                    cVar = cVar8;
                    observableList = observableList9;
                    bool = bool4;
                    cVar5 = cVar9;
                    observableList6 = observableList10;
                    observableList4 = observableList7;
                    obj = obj5;
                    bVar = bVar4;
                    bVar2 = bVar5;
                    observableList2 = observableList11;
                    bool2 = bool5;
                    str2 = str3;
                    obj5 = obj3;
                    str = str4;
                    bool3 = bool6;
                } else {
                    str4 = str4;
                }
                bool6 = null;
                if ((j & 14336) != 0) {
                    if (channelviewmodel != null) {
                        observableField = channelviewmodel.m;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(11, observableField);
                    if (observableField != null) {
                        obj5 = (Boolean) observableField.get();
                    }
                }
                cVar3 = cVar6;
                cVar4 = cVar7;
                observableList5 = observableList8;
                cVar = cVar8;
                observableList = observableList9;
                bool = bool4;
                cVar5 = cVar9;
                observableList6 = observableList10;
                observableList4 = observableList7;
                obj = obj5;
                bVar = bVar4;
                bVar2 = bVar5;
                observableList2 = observableList11;
                bool2 = bool5;
                str2 = str3;
                obj5 = obj3;
                str = str4;
                bool3 = bool6;
            } else {
                obj3 = obj2;
                observableList3 = observableList3;
            }
            str4 = null;
            if ((j & 13312) != 0) {
                if (channelviewmodel != null) {
                    observableField2 = channelviewmodel.o;
                } else {
                    observableField2 = null;
                }
                updateRegistration(10, observableField2);
                if (observableField2 != null) {
                    bool6 = (Boolean) observableField2.get();
                }
                if ((j & 14336) != 0) {
                    if (channelviewmodel != null) {
                        observableField = channelviewmodel.m;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(11, observableField);
                    if (observableField != null) {
                        obj5 = (Boolean) observableField.get();
                    }
                }
                cVar3 = cVar6;
                cVar4 = cVar7;
                observableList5 = observableList8;
                cVar = cVar8;
                observableList = observableList9;
                bool = bool4;
                cVar5 = cVar9;
                observableList6 = observableList10;
                observableList4 = observableList7;
                obj = obj5;
                bVar = bVar4;
                bVar2 = bVar5;
                observableList2 = observableList11;
                bool2 = bool5;
                str2 = str3;
                obj5 = obj3;
                str = str4;
                bool3 = bool6;
            } else {
                str4 = str4;
            }
            bool6 = null;
            if ((j & 14336) != 0) {
                if (channelviewmodel != null) {
                    observableField = channelviewmodel.m;
                } else {
                    observableField = null;
                }
                updateRegistration(11, observableField);
                if (observableField != null) {
                    obj5 = (Boolean) observableField.get();
                }
            }
            cVar3 = cVar6;
            cVar4 = cVar7;
            observableList5 = observableList8;
            cVar = cVar8;
            observableList = observableList9;
            bool = bool4;
            cVar5 = cVar9;
            observableList6 = observableList10;
            observableList4 = observableList7;
            obj = obj5;
            bVar = bVar4;
            bVar2 = bVar5;
            observableList2 = observableList11;
            bool2 = bool5;
            str2 = str3;
            obj5 = obj3;
            str = str4;
            bool3 = bool6;
        } else {
            bVar = null;
            cVar = null;
            observableList = null;
            str = null;
            bool = null;
            obj = null;
            bVar2 = null;
            str2 = null;
            bool2 = null;
            bVar3 = null;
            bool3 = null;
            cVar2 = null;
            observableList2 = null;
            observableList3 = null;
            cVar3 = null;
            observableList4 = null;
            cVar4 = null;
            cVar5 = null;
            observableList5 = null;
            observableList6 = null;
        }
        if ((j & 8192) != 0) {
            ViewAdapter.b(((FragmentChannelBinding) this).b, a.c(0, false));
            ViewAdapter.b(((FragmentChannelBinding) this).c, a.c(0, false));
            ViewAdapter.b(this.v, a.a(3));
            ViewAdapter.b(this.D, a.c(0, false));
            ViewAdapter.b(this.E, a.c(0, false));
            ViewAdapter.b(((FragmentChannelBinding) this).k, a.c(0, false));
        }
        if ((j & 12800) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentChannelBinding) this).b, cVar3, observableList4, null, null, null, null);
        }
        if ((j & 12290) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentChannelBinding) this).c, cVar, observableList, null, null, null, null);
        }
        if ((j & 12288) != 0) {
            rj.a.b(this.r, bVar3, false);
            rj.a.b(this.x, bVar, false);
            rj.a.b(this.z, bVar2, false);
            rj.a.b(this.A, bVar3, false);
            rj.a.b(this.C, bVar2, false);
        }
        if ((j & 12296) != 0) {
            TextViewBindingAdapter.setText(this.s, str2);
        }
        if ((j & 12292) != 0) {
            rj.a.a(this.t, bool2);
        }
        if ((13312 & j) != 0) {
            rj.a.a(this.u, bool3);
        }
        if ((12416 & j) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.v, cVar2, observableList2, null, null, null, null);
        }
        if ((14336 & j) != 0) {
            rj.a.a(this.w, obj);
        }
        if ((j & 12289) != 0) {
            rj.a.a(this.y, bool);
        }
        if ((12544 & j) != 0) {
            TextViewBindingAdapter.setText(this.B, str);
        }
        if ((12320 & j) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.D, obj5, observableList3, null, null, null, null);
        }
        if ((j & 12352) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.E, cVar4, observableList5, null, null, null, null);
        }
        if ((j & 12304) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentChannelBinding) this).k, cVar5, observableList6, null, null, null, null);
        }
    }

    public final boolean f(ObservableList<q0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 512;
        }
        return true;
    }

    public final boolean g(ObservableList<p0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 128;
        }
        return true;
    }

    public final boolean h(ObservableList<s0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 2;
        }
        return true;
    }

    public final boolean i(ObservableList<s0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 16;
        }
        return true;
    }

    public final boolean j(ObservableList<s0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 64;
        }
        return true;
    }

    public final boolean k(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 256;
        }
        return true;
    }

    public final boolean l(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 8;
        }
        return true;
    }

    public void m(@Nullable CHANNELVIEWMODEL channelviewmodel) {
        ((FragmentChannelBinding) this).p = channelviewmodel;
        synchronized (this) {
            this.F |= 4096;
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
            case BannerSize.MEDIUM_TYPE /* 2 */:
                return c((ObservableField) obj, i2);
            case BannerSize.SMART_TYPE /* 3 */:
                return l((ObservableField) obj, i2);
            case BannerSize.STANDARD_TYPE /* 4 */:
                return i((ObservableList) obj, i2);
            case 5:
                return e((ObservableList) obj, i2);
            case CustomInfoManager.TYPE_BID /* 6 */:
                return j((ObservableList) obj, i2);
            case CustomInfoManager.TYPE_BIDLOAD /* 7 */:
                return g((ObservableList) obj, i2);
            case CustomInfoManager.TYPE_LOAD /* 8 */:
                return k((ObservableField) obj, i2);
            case 9:
                return f((ObservableList) obj, i2);
            case 10:
                return b((ObservableField) obj, i2);
            case 11:
                return d((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
