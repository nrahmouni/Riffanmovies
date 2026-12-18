package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.CustomInfoManager;
import com.mgs.carparking.model.SEARCHCONTENTVIDEOVIEWMODEL;
import com.mgs.carparking.widgets.ClearableEditText;
import com.mgs.carparking.widgets.FlowLayout2;
import com.mgs.carparking.widgets.MaxLayout;
import i9.f2;
import i9.h2;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ActivitySearchVideoBindingImpl extends ActivitySearchVideoBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts t = null;

    @Nullable
    public static final SparseIntArray u;

    @NonNull
    public final LinearLayout h;

    @NonNull
    public final ImageView i;

    @NonNull
    public final RecyclerView j;

    @NonNull
    public final TextView k;

    @NonNull
    public final LinearLayout l;

    @NonNull
    public final RelativeLayout m;

    @NonNull
    public final RelativeLayout n;

    @NonNull
    public final RecyclerView o;

    @NonNull
    public final LinearLayout p;

    @NonNull
    public final RelativeLayout q;
    public InverseBindingListener r;
    public long s;

    public class a implements InverseBindingListener {
        public a() {
        }

        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(((ActivitySearchVideoBinding) ActivitySearchVideoBindingImpl.this).a);
            SEARCHCONTENTVIDEOVIEWMODEL searchcontentvideoviewmodel = ((ActivitySearchVideoBinding) ActivitySearchVideoBindingImpl.this).g;
            if (searchcontentvideoviewmodel != null) {
                ObservableField observableField = searchcontentvideoviewmodel.g;
                if (observableField != null) {
                    observableField.set(textString);
                }
            }
        }
    }

    public ActivitySearchVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, t, u));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.s != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.s = 2048L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        k((SEARCHCONTENTVIDEOVIEWMODEL) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.tab_layout, 13);
        sparseIntArray.put(R.id.vp_content, 14);
        sparseIntArray.put(R.id.layout_adView, 15);
    }

    public ActivitySearchVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 10, (ClearableEditText) objArr[1], (FlowLayout2) objArr[11], (MaxLayout) objArr[15], (LinearLayout) objArr[3], (TabLayout) objArr[13], (ViewPager) objArr[14]);
        this.r = new a();
        this.s = -1L;
        ((ActivitySearchVideoBinding) this).a.setTag(null);
        ((ActivitySearchVideoBinding) this).b.setTag(null);
        ((ActivitySearchVideoBinding) this).d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.h = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[10];
        this.i = imageView;
        imageView.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[12];
        this.j = recyclerView;
        recyclerView.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.k = textView;
        textView.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[4];
        this.l = linearLayout2;
        linearLayout2.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[5];
        this.m = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[6];
        this.n = relativeLayout2;
        relativeLayout2.setTag(null);
        RecyclerView recyclerView2 = (RecyclerView) objArr[7];
        this.o = recyclerView2;
        recyclerView2.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArr[8];
        this.p = linearLayout3;
        linearLayout3.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[9];
        this.q = relativeLayout3;
        relativeLayout3.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 16;
        }
        return true;
    }

    public final boolean b(ObservableList<h2> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 4;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 2;
        }
        return true;
    }

    public final boolean d(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 128;
        }
        return true;
    }

    public final boolean e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 256;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0155 */
    /* JADX WARN: Code duplicated, block: B:106:0x0157 */
    /* JADX WARN: Code duplicated, block: B:107:0x015c */
    /* JADX WARN: Code duplicated, block: B:110:0x0165 */
    /* JADX WARN: Code duplicated, block: B:111:0x016a */
    /* JADX WARN: Code duplicated, block: B:115:0x0177 */
    /* JADX WARN: Code duplicated, block: B:116:0x0179 */
    /* JADX WARN: Code duplicated, block: B:117:0x017c */
    /* JADX WARN: Code duplicated, block: B:120:0x0184 */
    /* JADX WARN: Code duplicated, block: B:121:0x018f */
    /* JADX WARN: Code duplicated, block: B:25:0x004b */
    /* JADX WARN: Code duplicated, block: B:41:0x007a */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4 */
    public void executeBindings() {
        long j;
        String str;
        boolean z;
        Boolean bool;
        b bVar;
        Boolean bool2;
        int i;
        b bVar2;
        String str2;
        c cVar;
        int i2;
        b bVar3;
        b bVar4;
        ObservableList observableList;
        ObservableList observableList2;
        c cVar2;
        Boolean bool3;
        boolean z2;
        int i3;
        c cVar3;
        ObservableList observableList3;
        String str3;
        int i4;
        b bVar5;
        b bVar6;
        b bVar7;
        b bVar8;
        Boolean bool4;
        boolean z3;
        long j2;
        Boolean bool5;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j = this.s;
            this.s = 0L;
        }
        SEARCHCONTENTVIDEOVIEWMODEL searchcontentvideoviewmodel = ((ActivitySearchVideoBinding) this).g;
        if ((4095 & j) != 0) {
            long j3 = j & 3073;
            if (j3 == 0) {
                i3 = 0;
            } else {
                ObservableBoolean observableBoolean2 = searchcontentvideoviewmodel != null ? searchcontentvideoviewmodel.j : null;
                updateRegistration(0, observableBoolean2);
                boolean z4 = observableBoolean2 != null ? observableBoolean2.get() : false;
                if (j3 != 0) {
                    j |= z4 ? 8192L : 4096L;
                }
                if (z4) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            if ((j & 3076) != 0) {
                if (searchcontentvideoviewmodel != null) {
                    cVar3 = searchcontentvideoviewmodel.G;
                    observableList3 = searchcontentvideoviewmodel.F;
                } else {
                    cVar3 = null;
                    observableList3 = null;
                }
                updateRegistration(2, observableList3);
            } else {
                cVar3 = null;
                observableList3 = null;
            }
            if ((j & 3074) == 0) {
                str3 = null;
            } else {
                ObservableField observableField2 = searchcontentvideoviewmodel != null ? searchcontentvideoviewmodel.g : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.get();
                } else {
                    str3 = null;
                }
            }
            long j4 = j & 3080;
            if (j4 == 0) {
                i4 = 0;
            } else {
                ObservableBoolean observableBoolean3 = searchcontentvideoviewmodel != null ? searchcontentvideoviewmodel.k : null;
                updateRegistration(3, observableBoolean3);
                boolean z5 = observableBoolean3 != null ? observableBoolean3.get() : false;
                if (j4 != 0) {
                    j |= z5 ? 32768L : 16384L;
                }
                if (z5) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
            }
            if ((j & 3072) == 0 || searchcontentvideoviewmodel == null) {
                bVar5 = null;
                bVar6 = null;
                bVar7 = null;
                bVar8 = null;
            } else {
                bVar5 = searchcontentvideoviewmodel.D;
                bVar6 = searchcontentvideoviewmodel.E;
                bVar7 = searchcontentvideoviewmodel.w;
                bVar8 = searchcontentvideoviewmodel.B;
            }
            if ((j & 3088) == 0) {
                bool = null;
            } else {
                ObservableField observableField3 = searchcontentvideoviewmodel != null ? searchcontentvideoviewmodel.u : null;
                updateRegistration(4, observableField3);
                if (observableField3 != null) {
                    bool = (Boolean) observableField3.get();
                } else {
                    bool = null;
                }
            }
            if ((j & 3104) != 0) {
                ObservableField observableField4 = searchcontentvideoviewmodel != null ? searchcontentvideoviewmodel.l : null;
                updateRegistration(5, observableField4);
                bool4 = observableField4 != null ? (Boolean) observableField4.get() : null;
                z3 = !ViewDataBinding.safeUnbox(bool4);
            } else {
                bool4 = null;
                z3 = false;
            }
            if ((j & 3584) != 0) {
                if (searchcontentvideoviewmodel != null) {
                    cVar2 = searchcontentvideoviewmodel.I;
                    observableList2 = searchcontentvideoviewmodel.H;
                } else {
                    observableList2 = null;
                    cVar2 = null;
                }
                updateRegistration(9, observableList2);
                j2 = 3136;
            } else {
                bool4 = bool4;
                observableList2 = null;
                j2 = 3136;
                cVar2 = null;
            }
            if ((j & j2) != 0) {
                ObservableField observableField5 = searchcontentvideoviewmodel != null ? searchcontentvideoviewmodel.m : null;
                updateRegistration(6, observableField5);
                bool5 = observableField5 != null ? (Boolean) observableField5.get() : null;
                if ((j & 3200) != 0) {
                    if (searchcontentvideoviewmodel != null) {
                        observableBoolean = searchcontentvideoviewmodel.h;
                    } else {
                        observableBoolean = null;
                    }
                    updateRegistration(7, observableBoolean);
                    z = observableBoolean != null ? observableBoolean.get() : false;
                    if ((j & 3328) == 0) {
                        str = null;
                    } else {
                        if (searchcontentvideoviewmodel != null) {
                            observableField = searchcontentvideoviewmodel.f;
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
                    z2 = z3;
                    observableList = observableList3;
                    i2 = i4;
                    bVar2 = bVar7;
                    bVar3 = bVar5;
                    str2 = str3;
                    i = i3;
                    bVar = bVar8;
                    bVar4 = bVar6;
                    cVar = cVar3;
                    bool2 = bool4;
                    bool3 = bool5;
                } else {
                    bool5 = bool5;
                }
                if ((j & 3328) == 0) {
                    str = null;
                } else {
                    if (searchcontentvideoviewmodel != null) {
                        observableField = searchcontentvideoviewmodel.f;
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
                z2 = z3;
                observableList = observableList3;
                i2 = i4;
                bVar2 = bVar7;
                bVar3 = bVar5;
                str2 = str3;
                i = i3;
                bVar = bVar8;
                bVar4 = bVar6;
                cVar = cVar3;
                bool2 = bool4;
                bool3 = bool5;
            } else {
                observableList2 = observableList2;
            }
            if ((j & 3200) != 0) {
                if (searchcontentvideoviewmodel != null) {
                    observableBoolean = searchcontentvideoviewmodel.h;
                } else {
                    observableBoolean = null;
                }
                updateRegistration(7, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j & 3328) == 0) {
                    str = null;
                } else {
                    if (searchcontentvideoviewmodel != null) {
                        observableField = searchcontentvideoviewmodel.f;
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
                z2 = z3;
                observableList = observableList3;
                i2 = i4;
                bVar2 = bVar7;
                bVar3 = bVar5;
                str2 = str3;
                i = i3;
                bVar = bVar8;
                bVar4 = bVar6;
                cVar = cVar3;
                bool2 = bool4;
                bool3 = bool5;
            } else {
                bool5 = bool5;
            }
            if ((j & 3328) == 0) {
                str = null;
            } else {
                if (searchcontentvideoviewmodel != null) {
                    observableField = searchcontentvideoviewmodel.f;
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
            z2 = z3;
            observableList = observableList3;
            i2 = i4;
            bVar2 = bVar7;
            bVar3 = bVar5;
            str2 = str3;
            i = i3;
            bVar = bVar8;
            bVar4 = bVar6;
            cVar = cVar3;
            bool2 = bool4;
            bool3 = bool5;
        } else {
            str = null;
            z = false;
            bool = null;
            bVar = null;
            bool2 = null;
            i = 0;
            bVar2 = null;
            str2 = null;
            cVar = null;
            i2 = 0;
            bVar3 = null;
            bVar4 = null;
            observableList = null;
            observableList2 = null;
            cVar2 = null;
            bool3 = null;
            z2 = false;
        }
        Boolean bool6 = bool2;
        if ((j & 3074) != 0) {
            TextViewBindingAdapter.setText(((ActivitySearchVideoBinding) this).a, str2);
        }
        if ((j & 3200) != 0) {
            pj.a.b(((ActivitySearchVideoBinding) this).a, Boolean.valueOf(z));
        }
        if ((j & 3072) != 0) {
            pj.a.a(((ActivitySearchVideoBinding) this).a, bVar3);
            rj.a.b(this.i, bVar2, false);
            rj.a.b(this.k, bVar, false);
            rj.a.b(this.l, bVar4, false);
        }
        if ((2048 & j) != 0) {
            TextViewBindingAdapter.setTextWatcher(((ActivitySearchVideoBinding) this).a, null, null, null, this.r);
            ViewAdapter.b(this.j, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.a(1));
            ViewAdapter.b(this.o, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
        }
        if ((3088 & j) != 0) {
            rj.a.a(((ActivitySearchVideoBinding) this).b, bool);
            rj.a.a(this.q, bool);
        }
        if ((j & 3080) != 0) {
            ((ActivitySearchVideoBinding) this).d.setVisibility(i2);
        }
        if ((j & 3076) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.j, cVar, observableList, null, null, null, null);
        }
        if ((3328 & j) != 0) {
            TextViewBindingAdapter.setText(this.k, str);
        }
        if ((j & 3073) != 0) {
            this.l.setVisibility(i);
        }
        if ((3104 & j) != 0) {
            rj.a.a(this.m, bool6);
            rj.a.a(this.p, Boolean.valueOf(z2));
        }
        if ((3136 & j) != 0) {
            rj.a.a(this.n, bool3);
        }
        if ((j & 3584) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.o, cVar2, observableList2, null, null, null, null);
        }
    }

    public final boolean f(ObservableList<f2> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 512;
        }
        return true;
    }

    public final boolean g(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 8;
        }
        return true;
    }

    public final boolean h(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 32;
        }
        return true;
    }

    public final boolean i(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 64;
        }
        return true;
    }

    public final boolean j(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 1;
        }
        return true;
    }

    public void k(@Nullable SEARCHCONTENTVIDEOVIEWMODEL searchcontentvideoviewmodel) {
        ((ActivitySearchVideoBinding) this).g = searchcontentvideoviewmodel;
        synchronized (this) {
            this.s |= 1024;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return j((ObservableBoolean) obj, i2);
            case 1:
                return c((ObservableField) obj, i2);
            case BannerSize.MEDIUM_TYPE /* 2 */:
                return b((ObservableList) obj, i2);
            case BannerSize.SMART_TYPE /* 3 */:
                return g((ObservableBoolean) obj, i2);
            case BannerSize.STANDARD_TYPE /* 4 */:
                return a((ObservableField) obj, i2);
            case 5:
                return h((ObservableField) obj, i2);
            case CustomInfoManager.TYPE_BID /* 6 */:
                return i((ObservableField) obj, i2);
            case CustomInfoManager.TYPE_BIDLOAD /* 7 */:
                return d((ObservableBoolean) obj, i2);
            case CustomInfoManager.TYPE_LOAD /* 8 */:
                return e((ObservableField) obj, i2);
            case 9:
                return f((ObservableList) obj, i2);
            default:
                return false;
        }
    }
}
