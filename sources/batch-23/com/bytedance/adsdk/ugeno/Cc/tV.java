package com.bytedance.adsdk.ugeno.Cc;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
class tV {
    public static final /* synthetic */ boolean EO = true;
    private boolean[] Cc;
    public int[] IlO;
    public long[] MY;
    private final com.bytedance.adsdk.ugeno.Cc.IlO tV;
    private long[] vCE;

    public static class IlO {
        public List<EO> IlO;
        public int MY;

        public void IlO() {
            this.IlO = null;
            this.MY = 0;
        }
    }

    public static class MY implements Comparable<MY> {
        public int IlO;
        public int MY;

        private MY() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public int compareTo(MY my) {
            int i = this.MY;
            int i2 = my.MY;
            return i != i2 ? i - i2 : this.IlO - my.IlO;
        }

        public String toString() {
            return "Order{order=" + this.MY + ", index=" + this.IlO + '}';
        }
    }

    private int EO(boolean z) {
        return z ? this.tV.getPaddingTop() : this.tV.getPaddingStart();
    }

    private List<MY> MY(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) this.tV.IlO(i2).getLayoutParams();
            MY my2 = new MY();
            my2.MY = my.EO();
            my2.IlO = i2;
            arrayList.add(my2);
        }
        return arrayList;
    }

    private int tV(boolean z) {
        return z ? this.tV.getPaddingBottom() : this.tV.getPaddingEnd();
    }

    public int IlO(long j) {
        return (int) j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] IlO(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.tV.getFlexItemCount();
        List<MY> listMY = MY(flexItemCount);
        MY my = new MY();
        if (view == null || !(layoutParams instanceof com.bytedance.adsdk.ugeno.Cc.MY)) {
            my.MY = 1;
        } else {
            my.MY = ((com.bytedance.adsdk.ugeno.Cc.MY) layoutParams).EO();
        }
        if (i == -1 || i == flexItemCount || i >= this.tV.getFlexItemCount()) {
            my.IlO = flexItemCount;
        } else {
            my.IlO = i;
            while (i < flexItemCount) {
                listMY.get(i).IlO++;
                i++;
            }
        }
        listMY.add(my);
        return IlO(flexItemCount + 1, listMY, sparseIntArray);
    }

    public int MY(long j) {
        return (int) (j >> 32);
    }

    public long MY(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    private int Cc(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        return z ? my.bWL() : my.hp();
    }

    private int vCE(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        return z ? my.zPa() : my.ea();
    }

    public tV(com.bytedance.adsdk.ugeno.Cc.IlO ilO) {
        this.tV = ilO;
    }

    private int EO(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.hp();
        }
        return my.bWL();
    }

    private int tV(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.ea();
        }
        return my.zPa();
    }

    private void EO(int i) {
        boolean[] zArr = this.Cc;
        if (zArr == null) {
            this.Cc = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.Cc = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public boolean MY(SparseIntArray sparseIntArray) {
        int flexItemCount = this.tV.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View viewIlO = this.tV.IlO(i);
            if (viewIlO != null && ((com.bytedance.adsdk.ugeno.Cc.MY) viewIlO.getLayoutParams()).EO() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    public void MY(IlO ilO, int i, int i2) {
        IlO(ilO, i2, i, Integer.MAX_VALUE, 0, -1, (List<EO>) null);
    }

    private int MY(boolean z) {
        if (z) {
            return this.tV.getPaddingEnd();
        }
        return this.tV.getPaddingBottom();
    }

    public int[] IlO(SparseIntArray sparseIntArray) {
        int flexItemCount = this.tV.getFlexItemCount();
        return IlO(flexItemCount, MY(flexItemCount), sparseIntArray);
    }

    private int MY(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] IlO(int i, List<MY> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (MY my : list) {
            int i3 = my.IlO;
            iArr[i2] = i3;
            sparseIntArray.append(i3, my.MY);
            i2++;
        }
        return iArr;
    }

    private int MY(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.MY();
        }
        return my.IlO();
    }

    private void MY(int i, int i2, EO eo, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int iMax;
        int i7 = eo.Cc;
        float f = eo.EV;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 > i7) {
            return;
        }
        float f3 = (i7 - i3) / f;
        eo.Cc = i4 + eo.vCE;
        if (!z) {
            eo.Bc = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        float f4 = 0.0f;
        while (i8 < eo.lEW) {
            int i10 = eo.ea + i8;
            View viewMY = this.tV.MY(i10);
            if (viewMY == null || viewMY.getVisibility() == 8) {
                i5 = i7;
                i6 = i8;
            } else {
                com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) viewMY.getLayoutParams();
                int flexDirection = this.tV.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewMY.getMeasuredHeight();
                    long[] jArr = this.vCE;
                    if (jArr != null) {
                        measuredHeight = MY(jArr[i10]);
                    }
                    int measuredWidth = viewMY.getMeasuredWidth();
                    long[] jArr2 = this.vCE;
                    if (jArr2 != null) {
                        measuredWidth = IlO(jArr2[i10]);
                    }
                    if (this.Cc[i10] || my.Cc() <= f2) {
                        i5 = i7;
                        i6 = i8;
                    } else {
                        float fCc = measuredHeight - (my.Cc() * f3);
                        if (i8 == eo.lEW - 1) {
                            fCc += f4;
                            f4 = f2;
                        }
                        int iRound = Math.round(fCc);
                        if (iRound < my.lEW()) {
                            iRound = my.lEW();
                            this.Cc[i10] = true;
                            eo.EV -= my.Cc();
                            i5 = i7;
                            i6 = i8;
                            z2 = true;
                        } else {
                            f4 += fCc - iRound;
                            i5 = i7;
                            i6 = i8;
                            double d = f4;
                            if (d > 1.0d) {
                                iRound++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f4 += 1.0f;
                            }
                        }
                        int iIlO = IlO(i, my, eo.hp);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMY.measure(iIlO, iMakeMeasureSpec);
                        measuredWidth = viewMY.getMeasuredWidth();
                        int measuredHeight2 = viewMY.getMeasuredHeight();
                        IlO(i10, iIlO, iMakeMeasureSpec, viewMY);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i9, measuredWidth + my.hp() + my.ea() + this.tV.IlO(viewMY));
                    eo.Cc += measuredHeight + my.bWL() + my.zPa();
                } else {
                    i5 = i7;
                    int i11 = i8;
                    int measuredWidth2 = viewMY.getMeasuredWidth();
                    long[] jArr3 = this.vCE;
                    if (jArr3 != null) {
                        measuredWidth2 = IlO(jArr3[i10]);
                    }
                    int measuredHeight3 = viewMY.getMeasuredHeight();
                    long[] jArr4 = this.vCE;
                    if (jArr4 != null) {
                        measuredHeight3 = MY(jArr4[i10]);
                    }
                    if (this.Cc[i10] || my.Cc() <= 0.0f) {
                        i6 = i11;
                    } else {
                        float fCc2 = measuredWidth2 - (my.Cc() * f3);
                        i6 = i11;
                        if (i6 == eo.lEW - 1) {
                            fCc2 += f4;
                            f4 = 0.0f;
                        }
                        int iRound2 = Math.round(fCc2);
                        if (iRound2 < my.Bc()) {
                            iRound2 = my.Bc();
                            this.Cc[i10] = true;
                            eo.EV -= my.Cc();
                            z2 = true;
                        } else {
                            f4 += fCc2 - iRound2;
                            double d2 = f4;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f4 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f4 += 1.0f;
                            }
                        }
                        int iMY = MY(i2, my, eo.hp);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMY.measure(iMakeMeasureSpec2, iMY);
                        int measuredWidth3 = viewMY.getMeasuredWidth();
                        int measuredHeight4 = viewMY.getMeasuredHeight();
                        IlO(i10, iMakeMeasureSpec2, iMY, viewMY);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i9, measuredHeight3 + my.bWL() + my.zPa() + this.tV.IlO(viewMY));
                    eo.Cc += measuredWidth2 + my.hp() + my.ea();
                    iMax = iMax2;
                }
                eo.Bc = Math.max(eo.Bc, iMax);
                i9 = iMax;
            }
            i8 = i6 + 1;
            i7 = i5;
            f2 = 0.0f;
        }
        int i12 = i7;
        if (!z2 || i12 == eo.Cc) {
            return;
        }
        MY(i, i2, eo, i3, i4, true);
    }

    public void IlO(IlO ilO, int i, int i2) {
        IlO(ilO, i, i2, Integer.MAX_VALUE, 0, -1, (List<EO>) null);
    }

    public void IlO(IlO ilO, int i, int i2, int i3, int i4, int i5, List<EO> list) {
        int i6;
        int i7;
        List<EO> list2;
        int i8;
        View view;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = i2;
        int i15 = i5;
        boolean zIlO = this.tV.IlO();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        List<EO> arrayList = list == null ? new ArrayList() : list;
        ilO.IlO = arrayList;
        boolean z = i15 == -1;
        int iIlO = IlO(zIlO);
        int iMY = MY(zIlO);
        int iEO = EO(zIlO);
        int iTV = tV(zIlO);
        EO eo = new EO();
        int i16 = i4;
        eo.ea = i16;
        int i17 = iMY + iIlO;
        eo.Cc = i17;
        int flexItemCount = this.tV.getFlexItemCount();
        boolean z2 = z;
        int i18 = Integer.MIN_VALUE;
        int i19 = 0;
        int iCombineMeasuredStates = 0;
        int i20 = 0;
        while (i16 < flexItemCount) {
            View viewMY = this.tV.MY(i16);
            if (viewMY == null) {
                if (IlO(i16, flexItemCount, eo)) {
                    IlO(arrayList, eo, i16, i19);
                }
            } else {
                if (viewMY.getVisibility() == 8) {
                    eo.DmF++;
                    eo.lEW++;
                    if (IlO(i16, flexItemCount, eo)) {
                        IlO(arrayList, eo, i16, i19);
                    }
                } else {
                    if (viewMY instanceof CompoundButton) {
                        IlO((CompoundButton) viewMY);
                    }
                    com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) viewMY.getLayoutParams();
                    int i21 = flexItemCount;
                    if (my.vCE() == 4) {
                        eo.bWL.add(Integer.valueOf(i16));
                    }
                    int iIlO2 = IlO(my, zIlO);
                    if (my.rp() != -1.0f && mode == 1073741824) {
                        iIlO2 = Math.round(size * my.rp());
                    }
                    if (zIlO) {
                        int iIlO3 = this.tV.IlO(i, i17 + EO(my, true) + tV(my, true), iIlO2);
                        int iMY2 = this.tV.MY(i14, iEO + iTV + Cc(my, true) + vCE(my, true) + i19, MY(my, true));
                        viewMY.measure(iIlO3, iMY2);
                        IlO(i16, iIlO3, iMY2, viewMY);
                        i7 = iIlO3;
                    } else {
                        int iIlO4 = this.tV.IlO(i14, iEO + iTV + Cc(my, false) + vCE(my, false) + i19, MY(my, false));
                        int iMY3 = this.tV.MY(i, EO(my, false) + i17 + tV(my, false), iIlO2);
                        viewMY.measure(iIlO4, iMY3);
                        IlO(i16, iIlO4, iMY3, viewMY);
                        i7 = iMY3;
                    }
                    IlO(viewMY, i16);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewMY.getMeasuredState());
                    int i22 = eo.Cc;
                    int i23 = i19;
                    int i24 = i17;
                    EO eo2 = eo;
                    int i25 = size;
                    int i26 = i16;
                    list2 = arrayList;
                    int i27 = i7;
                    if (IlO(viewMY, mode, i25, i22, tV(my, zIlO) + IlO(viewMY, zIlO) + EO(my, zIlO), my, i26, i20, arrayList.size())) {
                        if (eo2.MY() > 0) {
                            IlO(list2, eo2, i26 > 0 ? i26 - 1 : 0, i23);
                            i19 = eo2.Bc + i23;
                        } else {
                            i19 = i23;
                        }
                        if (zIlO) {
                            if (my.MY() == -1) {
                                com.bytedance.adsdk.ugeno.Cc.IlO ilO2 = this.tV;
                                i8 = i2;
                                i16 = i26;
                                view = viewMY;
                                view.measure(i27, ilO2.MY(i8, ilO2.getPaddingTop() + this.tV.getPaddingBottom() + my.bWL() + my.zPa() + i19, my.MY()));
                                IlO(view, i16);
                            } else {
                                i8 = i2;
                                view = viewMY;
                                i16 = i26;
                            }
                        } else {
                            i8 = i2;
                            view = viewMY;
                            i16 = i26;
                            if (my.IlO() == -1) {
                                com.bytedance.adsdk.ugeno.Cc.IlO ilO3 = this.tV;
                                view.measure(ilO3.IlO(i8, ilO3.getPaddingLeft() + this.tV.getPaddingRight() + my.hp() + my.ea() + i19, my.IlO()), i27);
                                IlO(view, i16);
                            }
                        }
                        eo = new EO();
                        eo.lEW = 1;
                        i9 = i24;
                        eo.Cc = i9;
                        eo.ea = i16;
                        i11 = Integer.MIN_VALUE;
                        i10 = 0;
                    } else {
                        i8 = i2;
                        view = viewMY;
                        i16 = i26;
                        eo = eo2;
                        i9 = i24;
                        eo.lEW++;
                        i10 = i20 + 1;
                        i19 = i23;
                        i11 = i18;
                    }
                    eo.cl |= my.tV() != 0.0f;
                    eo.cL |= my.Cc() != 0.0f;
                    int[] iArr = this.IlO;
                    if (iArr != null) {
                        iArr[i16] = list2.size();
                    }
                    eo.Cc += IlO(view, zIlO) + EO(my, zIlO) + tV(my, zIlO);
                    eo.NV += my.tV();
                    eo.EV += my.Cc();
                    this.tV.IlO(view, i16, i10, eo);
                    int iMax = Math.max(i11, MY(view, zIlO) + Cc(my, zIlO) + vCE(my, zIlO) + this.tV.IlO(view));
                    eo.Bc = Math.max(eo.Bc, iMax);
                    if (zIlO) {
                        if (this.tV.getFlexWrap() != 2) {
                            eo.rp = Math.max(eo.rp, view.getBaseline() + my.bWL());
                        } else {
                            eo.rp = Math.max(eo.rp, (view.getMeasuredHeight() - view.getBaseline()) + my.zPa());
                        }
                    }
                    i12 = i21;
                    if (IlO(i16, i12, eo)) {
                        IlO(list2, eo, i16, i19);
                        i19 += eo.Bc;
                    }
                    i13 = i5;
                    if (i13 != -1 && list2.size() > 0) {
                        if (list2.get(list2.size() - 1).zPa >= i13 && i16 >= i13 && !z2) {
                            i19 = -eo.IlO();
                            z2 = true;
                        }
                        if (i19 <= i3 && z2) {
                            i6 = iCombineMeasuredStates;
                            ilO.MY = i6;
                        } else {
                            i20 = i10;
                            i18 = iMax;
                        }
                    }
                    if (i19 <= i3) {
                    }
                    i20 = i10;
                    i18 = iMax;
                }
                i16++;
                flexItemCount = i12;
                i14 = i8;
                i17 = i9;
                arrayList = list2;
                mode = mode;
                i15 = i13;
                size = size;
            }
            size = size;
            mode = mode;
            i8 = i14;
            i13 = i15;
            list2 = arrayList;
            i9 = i17;
            i12 = flexItemCount;
            i16++;
            flexItemCount = i12;
            i14 = i8;
            i17 = i9;
            arrayList = list2;
            mode = mode;
            i15 = i13;
            size = size;
        }
        i6 = iCombineMeasuredStates;
        ilO.MY = i6;
    }

    private int MY(int i, com.bytedance.adsdk.ugeno.Cc.MY my, int i2) {
        com.bytedance.adsdk.ugeno.Cc.IlO ilO = this.tV;
        int iMY = ilO.MY(i, ilO.getPaddingTop() + this.tV.getPaddingBottom() + my.bWL() + my.zPa() + i2, my.MY());
        int size = View.MeasureSpec.getSize(iMY);
        if (size > my.NV()) {
            return View.MeasureSpec.makeMeasureSpec(my.NV(), View.MeasureSpec.getMode(iMY));
        }
        return size < my.lEW() ? View.MeasureSpec.makeMeasureSpec(my.lEW(), View.MeasureSpec.getMode(iMY)) : iMY;
    }

    public void MY(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.tV.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        } else {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        }
        List flexLinesInternal = this.tV.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.tV.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).Bc = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.tV.getAlignContent();
                if (alignContent == 1) {
                    int i5 = size - sumOfCrossSize;
                    EO eo = new EO();
                    eo.Bc = i5;
                    flexLinesInternal.add(0, eo);
                    return;
                }
                if (alignContent == 2) {
                    this.tV.setFlexLines(IlO((List<EO>) flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i4 < size4) {
                            arrayList.add(flexLinesInternal.get(i4));
                            if (i4 != flexLinesInternal.size() - 1) {
                                EO eo2 = new EO();
                                if (i4 == flexLinesInternal.size() - 2) {
                                    eo2.Bc = Math.round(f + size3);
                                    f = 0.0f;
                                } else {
                                    eo2.Bc = Math.round(size3);
                                }
                                int i6 = eo2.Bc;
                                f += size3 - i6;
                                if (f > 1.0f) {
                                    eo2.Bc = i6 + 1;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    eo2.Bc = i6 - 1;
                                    f += 1.0f;
                                }
                                arrayList.add(eo2);
                            }
                            i4++;
                        }
                        this.tV.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.tV.setFlexLines(IlO((List<EO>) flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    EO eo3 = new EO();
                    eo3.Bc = size5;
                    for (EO eo4 : flexLinesInternal) {
                        arrayList2.add(eo3);
                        arrayList2.add(eo4);
                        arrayList2.add(eo3);
                    }
                    this.tV.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        EO eo5 = flexLinesInternal.get(i4);
                        float f3 = eo5.Bc + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int iRound = Math.round(f3);
                        f2 += f3 - iRound;
                        if (f2 > 1.0f) {
                            iRound++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            iRound--;
                            f2 += 1.0f;
                        }
                        eo5.Bc = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    private void IlO(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) compoundButton.getLayoutParams();
        int iBc = my.Bc();
        int iLEW = my.lEW();
        Drawable drawableIlO = com.bytedance.adsdk.ugeno.Bc.Cc.IlO(compoundButton);
        int minimumWidth = drawableIlO == null ? 0 : drawableIlO.getMinimumWidth();
        int minimumHeight = drawableIlO != null ? drawableIlO.getMinimumHeight() : 0;
        if (iBc == -1) {
            iBc = minimumWidth;
        }
        my.IlO(iBc);
        if (iLEW == -1) {
            iLEW = minimumHeight;
        }
        my.MY(iLEW);
    }

    private int IlO(boolean z) {
        if (z) {
            return this.tV.getPaddingStart();
        }
        return this.tV.getPaddingTop();
    }

    private int IlO(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private void MY(View view, int i, int i2) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - my.hp()) - my.ea()) - this.tV.IlO(view), my.Bc()), my.DmF());
        long[] jArr = this.vCE;
        if (jArr != null) {
            measuredHeight = MY(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        IlO(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    private int IlO(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.IlO();
        }
        return my.MY();
    }

    private boolean IlO(View view, int i, int i2, int i3, int i4, com.bytedance.adsdk.ugeno.Cc.MY my, int i5, int i6, int i7) {
        if (this.tV.getFlexWrap() == 0) {
            return false;
        }
        if (my.EV()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.tV.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int iIlO = this.tV.IlO(view, i5, i6);
        if (iIlO > 0) {
            i4 += iIlO;
        }
        return i2 < i3 + i4;
    }

    private boolean IlO(int i, int i2, EO eo) {
        return i == i2 - 1 && eo.MY() != 0;
    }

    private void IlO(List<EO> list, EO eo, int i, int i2) {
        eo.hp = i2;
        this.tV.IlO(eo);
        eo.zPa = i;
        list.add(eo);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d */
    /* JADX WARN: Code duplicated, block: B:13:0x0032 */
    /* JADX WARN: Code duplicated, block: B:15:0x0038 */
    /* JADX WARN: Code duplicated, block: B:16:0x003d */
    /* JADX WARN: Code duplicated, block: B:18:0x0040 */
    /* JADX WARN: Code duplicated, block: B:20:? */
    private void IlO(View view, int i) {
        boolean z;
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth < my.Bc()) {
            measuredWidth = my.Bc();
        } else {
            if (measuredWidth > my.DmF()) {
                measuredWidth = my.DmF();
            } else {
                z = false;
            }
            if (measuredHeight < my.lEW()) {
                measuredHeight = my.lEW();
            } else if (measuredHeight > my.NV()) {
                measuredHeight = my.NV();
            } else {
                z2 = z;
            }
            if (z2) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                IlO(i, iMakeMeasureSpec, iMakeMeasureSpec2, view);
            }
        }
        z = true;
        if (measuredHeight < my.lEW()) {
            measuredHeight = my.lEW();
        } else if (measuredHeight > my.NV()) {
            measuredHeight = my.NV();
        } else {
            z2 = z;
        }
        if (z2) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            IlO(i, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
        }
    }

    public void IlO(int i, int i2) {
        IlO(i, i2, 0);
    }

    public void IlO(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        EO(this.tV.getFlexItemCount());
        if (i3 >= this.tV.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.tV.getFlexDirection();
        int flexDirection2 = this.tV.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = this.tV.getLargestMainSize();
            }
            paddingLeft = this.tV.getPaddingTop();
            paddingRight = this.tV.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.tV.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.tV.getPaddingLeft();
            paddingRight = this.tV.getPaddingRight();
        }
        int i4 = paddingLeft + paddingRight;
        int[] iArr = this.IlO;
        int i5 = iArr != null ? iArr[i3] : 0;
        List flexLinesInternal = this.tV.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i6 = i5; i6 < size2; i6++) {
            EO eo = (EO) flexLinesInternal.get(i6);
            int i7 = eo.Cc;
            if (i7 < size && eo.cl) {
                IlO(i, i2, eo, size, i4, false);
            } else if (i7 > size && eo.cL) {
                MY(i, i2, eo, size, i4, false);
            }
        }
    }

    private void IlO(int i, int i2, EO eo, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int iMax;
        double d;
        int i7;
        double d2;
        float f = eo.NV;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 < (i5 = eo.Cc)) {
            return;
        }
        float f3 = (i3 - i5) / f;
        eo.Cc = i4 + eo.vCE;
        if (!z) {
            eo.Bc = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        float f4 = 0.0f;
        while (i8 < eo.lEW) {
            int i10 = eo.ea + i8;
            View viewMY = this.tV.MY(i10);
            if (viewMY == null || viewMY.getVisibility() == 8) {
                i6 = i5;
            } else {
                com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) viewMY.getLayoutParams();
                int flexDirection = this.tV.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewMY.getMeasuredHeight();
                    long[] jArr = this.vCE;
                    if (jArr != null) {
                        measuredHeight = MY(jArr[i10]);
                    }
                    int measuredWidth = viewMY.getMeasuredWidth();
                    long[] jArr2 = this.vCE;
                    if (jArr2 != null) {
                        measuredWidth = IlO(jArr2[i10]);
                    }
                    if (this.Cc[i10] || my.tV() <= f2) {
                        i7 = i5;
                    } else {
                        float fTV = measuredHeight + (my.tV() * f3);
                        if (i8 == eo.lEW - 1) {
                            fTV += f4;
                            f4 = f2;
                        }
                        int iRound = Math.round(fTV);
                        if (iRound > my.NV()) {
                            iRound = my.NV();
                            this.Cc[i10] = true;
                            eo.NV -= my.tV();
                            i7 = i5;
                            z2 = true;
                        } else {
                            f4 += fTV - iRound;
                            i7 = i5;
                            double d3 = f4;
                            if (d3 > 1.0d) {
                                iRound++;
                                d2 = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                d2 = d3 + 1.0d;
                            }
                            f4 = (float) d2;
                        }
                        int iIlO = IlO(i, my, eo.hp);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMY.measure(iIlO, iMakeMeasureSpec);
                        measuredWidth = viewMY.getMeasuredWidth();
                        int measuredHeight2 = viewMY.getMeasuredHeight();
                        IlO(i10, iIlO, iMakeMeasureSpec, viewMY);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i9, measuredWidth + my.hp() + my.ea() + this.tV.IlO(viewMY));
                    eo.Cc += measuredHeight + my.bWL() + my.zPa();
                    i6 = i7;
                } else {
                    int i11 = i5;
                    int measuredWidth2 = viewMY.getMeasuredWidth();
                    long[] jArr3 = this.vCE;
                    if (jArr3 != null) {
                        measuredWidth2 = IlO(jArr3[i10]);
                    }
                    int measuredHeight3 = viewMY.getMeasuredHeight();
                    long[] jArr4 = this.vCE;
                    i6 = i11;
                    if (jArr4 != null) {
                        measuredHeight3 = MY(jArr4[i10]);
                    }
                    if (!this.Cc[i10] && my.tV() > 0.0f) {
                        float fTV2 = measuredWidth2 + (my.tV() * f3);
                        if (i8 == eo.lEW - 1) {
                            fTV2 += f4;
                            f4 = 0.0f;
                        }
                        int iRound2 = Math.round(fTV2);
                        if (iRound2 > my.DmF()) {
                            iRound2 = my.DmF();
                            this.Cc[i10] = true;
                            eo.NV -= my.tV();
                            z2 = true;
                        } else {
                            f4 += fTV2 - iRound2;
                            double d4 = f4;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                iRound2--;
                                d = d4 + 1.0d;
                            }
                            f4 = (float) d;
                        }
                        int iMY = MY(i2, my, eo.hp);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMY.measure(iMakeMeasureSpec2, iMY);
                        int measuredWidth3 = viewMY.getMeasuredWidth();
                        int measuredHeight4 = viewMY.getMeasuredHeight();
                        IlO(i10, iMakeMeasureSpec2, iMY, viewMY);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i9, measuredHeight3 + my.bWL() + my.zPa() + this.tV.IlO(viewMY));
                    eo.Cc += measuredWidth2 + my.hp() + my.ea();
                    iMax = iMax2;
                }
                eo.Bc = Math.max(eo.Bc, iMax);
                i9 = iMax;
            }
            i8++;
            i5 = i6;
            f2 = 0.0f;
        }
        int i12 = i5;
        if (!z2 || i12 == eo.Cc) {
            return;
        }
        IlO(i, i2, eo, i3, i4, true);
    }

    private int IlO(int i, com.bytedance.adsdk.ugeno.Cc.MY my, int i2) {
        com.bytedance.adsdk.ugeno.Cc.IlO ilO = this.tV;
        int iIlO = ilO.IlO(i, ilO.getPaddingLeft() + this.tV.getPaddingRight() + my.hp() + my.ea() + i2, my.IlO());
        int size = View.MeasureSpec.getSize(iIlO);
        if (size > my.DmF()) {
            return View.MeasureSpec.makeMeasureSpec(my.DmF(), View.MeasureSpec.getMode(iIlO));
        }
        return size < my.Bc() ? View.MeasureSpec.makeMeasureSpec(my.Bc(), View.MeasureSpec.getMode(iIlO)) : iIlO;
    }

    private List<EO> IlO(List<EO> list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        EO eo = new EO();
        eo.Bc = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(eo);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(eo);
            }
        }
        return arrayList;
    }

    public void IlO() {
        IlO(0);
    }

    public void IlO(int i) {
        View viewMY;
        if (i >= this.tV.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.tV.getFlexDirection();
        if (this.tV.getAlignItems() == 4) {
            int[] iArr = this.IlO;
            List flexLinesInternal = this.tV.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                EO eo = (EO) flexLinesInternal.get(i2);
                int i3 = eo.lEW;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = eo.ea + i4;
                    if (i4 < this.tV.getFlexItemCount() && (viewMY = this.tV.MY(i5)) != null && viewMY.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) viewMY.getLayoutParams();
                        if (my.vCE() == -1 || my.vCE() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                }
                                MY(viewMY, eo.Bc, i5);
                            } else {
                                IlO(viewMY, eo.Bc, i5);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (EO eo2 : this.tV.getFlexLinesInternal()) {
            for (Integer num : eo2.bWL) {
                View viewMY2 = this.tV.MY(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                    }
                    MY(viewMY2, eo2.Bc, num.intValue());
                } else {
                    IlO(viewMY2, eo2.Bc, num.intValue());
                }
            }
        }
    }

    private void IlO(View view, int i, int i2) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - my.bWL()) - my.zPa()) - this.tV.IlO(view), my.lEW()), my.NV());
        long[] jArr = this.vCE;
        if (jArr != null) {
            measuredWidth = IlO(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        IlO(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    public void IlO(View view, EO eo, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int alignItems = this.tV.getAlignItems();
        if (my.vCE() != -1) {
            alignItems = my.vCE();
        }
        int i5 = eo.Bc;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.tV.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - my.zPa(), i3, i6 - my.zPa());
                    return;
                } else {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + my.bWL(), i3, (i4 - i5) + view.getMeasuredHeight() + my.bWL());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + my.bWL()) - my.zPa()) / 2;
                if (this.tV.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.tV.getFlexWrap() != 2) {
                    int iMax = Math.max(eo.rp - view.getBaseline(), my.bWL());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((eo.rp - view.getMeasuredHeight()) + view.getBaseline(), my.zPa());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.tV.getFlexWrap() != 2) {
            view.layout(i, i2 + my.bWL(), i3, i4 + my.bWL());
        } else {
            view.layout(i, i2 - my.zPa(), i3, i4 - my.zPa());
        }
    }

    public void IlO(View view, EO eo, boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int alignItems = this.tV.getAlignItems();
        if (my.vCE() != -1) {
            alignItems = my.vCE();
        }
        int i5 = eo.Bc;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - my.ea(), i2, ((i3 + i5) - view.getMeasuredWidth()) - my.ea(), i4);
                    return;
                } else {
                    view.layout((i - i5) + view.getMeasuredWidth() + my.hp(), i2, (i3 - i5) + view.getMeasuredWidth() + my.hp(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + com.bytedance.adsdk.ugeno.Bc.vCE.IlO(marginLayoutParams)) - com.bytedance.adsdk.ugeno.Bc.vCE.MY(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(i + my.hp(), i2, i3 + my.hp(), i4);
        } else {
            view.layout(i - my.ea(), i2, i3 - my.ea(), i4);
        }
    }

    private void IlO(int i, int i2, int i3, View view) {
        long[] jArr = this.MY;
        if (jArr != null) {
            jArr[i] = MY(i2, i3);
        }
        long[] jArr2 = this.vCE;
        if (jArr2 != null) {
            jArr2[i] = MY(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
