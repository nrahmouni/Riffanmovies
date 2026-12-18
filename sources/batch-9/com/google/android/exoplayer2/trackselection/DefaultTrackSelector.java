package com.google.android.exoplayer2.trackselection;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.gms.common.api.Api;
import e5.h0;
import j3.p0;
import j3.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DefaultTrackSelector extends com.google.android.exoplayer2.trackselection.b {
    public static final int[] g = new int[0];
    public final com.google.android.exoplayer2.trackselection.c.b d;
    public final AtomicReference<Parameters> e;
    public boolean f;

    public static final class Parameters extends TrackSelectionParameters {
        public static final Parcelable.Creator<Parameters> CREATOR;
        public static final Parameters F;

        @Deprecated
        public static final Parameters G;

        @Deprecated
        public static final Parameters H;

        @Deprecated
        public final boolean A;
        public final boolean B;
        public final int C;
        public final SparseArray<Map<TrackGroupArray, SelectionOverride>> D;
        public final SparseBooleanArray E;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final boolean l;
        public final boolean m;
        public final boolean n;
        public final int o;
        public final int p;
        public final boolean q;
        public final int r;
        public final int s;
        public final boolean t;
        public final boolean u;
        public final boolean v;
        public final boolean w;
        public final boolean x;
        public final boolean y;

        @Deprecated
        public final boolean z;

        public class a implements Parcelable.Creator<Parameters> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public Parameters createFromParcel(Parcel parcel) {
                return new Parameters(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public Parameters[] newArray(int i) {
                return new Parameters[i];
            }
        }

        public Parameters(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, int i5, int i6, boolean z4, @Nullable String str, int i7, int i8, boolean z5, boolean z6, boolean z7, boolean z8, @Nullable String str2, int i9, boolean z9, int i10, boolean z10, boolean z11, boolean z12, int i11, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseBooleanArray sparseBooleanArray) {
            super(str, str2, i9, z9, i10);
            this.h = i;
            this.i = i2;
            this.j = i3;
            this.k = i4;
            this.l = z;
            this.m = z2;
            this.n = z3;
            this.o = i5;
            this.p = i6;
            this.q = z4;
            this.r = i7;
            this.s = i8;
            this.t = z5;
            this.u = z6;
            this.v = z7;
            this.w = z8;
            this.x = z10;
            this.y = z11;
            this.B = z12;
            this.C = i11;
            this.z = z2;
            this.A = z3;
            this.D = sparseArray;
            this.E = sparseBooleanArray;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return super.equals(obj) && this.h == parameters.h && this.i == parameters.i && this.j == parameters.j && this.k == parameters.k && this.l == parameters.l && this.m == parameters.m && this.n == parameters.n && this.q == parameters.q && this.o == parameters.o && this.p == parameters.p && this.r == parameters.r && this.s == parameters.s && this.t == parameters.t && this.u == parameters.u && this.v == parameters.v && this.w == parameters.w && this.x == parameters.x && this.y == parameters.y && this.B == parameters.B && this.C == parameters.C && c(this.E, parameters.E) && d(this.D, parameters.D);
        }

        static {
            Parameters parametersA = new d().a();
            F = parametersA;
            G = parametersA;
            H = parametersA;
            CREATOR = new a();
        }

        public d f() {
            return new d(this);
        }

        public final boolean g(int i) {
            return this.E.get(i);
        }

        @Nullable
        public final SelectionOverride h(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.D.get(i);
            if (map != null) {
                return map.get(trackGroupArray);
            }
            return null;
        }

        public final boolean i(int i, TrackGroupArray trackGroupArray) {
            Map<TrackGroupArray, SelectionOverride> map = this.D.get(i);
            return map != null && map.containsKey(trackGroupArray);
        }

        public static boolean c(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        public static boolean d(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (iIndexOfKey < 0 || !e(sparseArray.valueAt(i), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        public static boolean e(Map<TrackGroupArray, SelectionOverride> map, Map<TrackGroupArray, SelectionOverride> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<TrackGroupArray, SelectionOverride> entry : map.entrySet()) {
                TrackGroupArray key = entry.getKey();
                if (!map2.containsKey(key) || !h0.c(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        public static SparseArray<Map<TrackGroupArray, SelectionOverride>> j(Parcel parcel) {
            int i = parcel.readInt();
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray = new SparseArray<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                HashMap map = new HashMap(i4);
                for (int i5 = 0; i5 < i4; i5++) {
                    map.put((TrackGroupArray) e5.a.e((TrackGroupArray) parcel.readParcelable(TrackGroupArray.class.getClassLoader())), (SelectionOverride) parcel.readParcelable(SelectionOverride.class.getClassLoader()));
                }
                sparseArray.put(i3, map);
            }
            return sparseArray;
        }

        public static void k(Parcel parcel, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                Map<TrackGroupArray, SelectionOverride> mapValueAt = sparseArray.valueAt(i);
                int size2 = mapValueAt.size();
                parcel.writeInt(iKeyAt);
                parcel.writeInt(size2);
                for (Map.Entry<TrackGroupArray, SelectionOverride> entry : mapValueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + (this.l ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0)) * 31) + (this.q ? 1 : 0)) * 31) + this.o) * 31) + this.p) * 31) + this.r) * 31) + this.s) * 31) + (this.t ? 1 : 0)) * 31) + (this.u ? 1 : 0)) * 31) + (this.v ? 1 : 0)) * 31) + (this.w ? 1 : 0)) * 31) + (this.x ? 1 : 0)) * 31) + (this.y ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + this.C;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            h0.E0(parcel, this.l);
            h0.E0(parcel, this.m);
            h0.E0(parcel, this.n);
            parcel.writeInt(this.o);
            parcel.writeInt(this.p);
            h0.E0(parcel, this.q);
            parcel.writeInt(this.r);
            parcel.writeInt(this.s);
            h0.E0(parcel, this.t);
            h0.E0(parcel, this.u);
            h0.E0(parcel, this.v);
            h0.E0(parcel, this.w);
            h0.E0(parcel, this.x);
            h0.E0(parcel, this.y);
            h0.E0(parcel, this.B);
            parcel.writeInt(this.C);
            k(parcel, this.D);
            parcel.writeSparseBooleanArray(this.E);
        }

        public Parameters(Parcel parcel) {
            super(parcel);
            this.h = parcel.readInt();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
            this.l = h0.o0(parcel);
            boolean zO0 = h0.o0(parcel);
            this.m = zO0;
            boolean zO1 = h0.o0(parcel);
            this.n = zO1;
            this.o = parcel.readInt();
            this.p = parcel.readInt();
            this.q = h0.o0(parcel);
            this.r = parcel.readInt();
            this.s = parcel.readInt();
            this.t = h0.o0(parcel);
            this.u = h0.o0(parcel);
            this.v = h0.o0(parcel);
            this.w = h0.o0(parcel);
            this.x = h0.o0(parcel);
            this.y = h0.o0(parcel);
            this.B = h0.o0(parcel);
            this.C = parcel.readInt();
            this.D = j(parcel);
            this.E = (SparseBooleanArray) h0.i(parcel.readSparseBooleanArray());
            this.z = zO0;
            this.A = zO1;
        }
    }

    public static final class SelectionOverride implements Parcelable {
        public static final Parcelable.Creator<SelectionOverride> CREATOR = new a();
        public final int a;
        public final int[] b;
        public final int c;
        public final int d;
        public final int e;

        public class a implements Parcelable.Creator<SelectionOverride> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public SelectionOverride createFromParcel(Parcel parcel) {
                return new SelectionOverride(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public SelectionOverride[] newArray(int i) {
                return new SelectionOverride[i];
            }
        }

        public SelectionOverride(int i, int... iArr) {
            this(i, iArr, 2, 0);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SelectionOverride.class != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            return this.a == selectionOverride.a && Arrays.equals(this.b, selectionOverride.b) && this.d == selectionOverride.d && this.e == selectionOverride.e;
        }

        public SelectionOverride(int i, int[] iArr, int i2, int i3) {
            this.a = i;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.b = iArrCopyOf;
            this.c = iArr.length;
            this.d = i2;
            this.e = i3;
            Arrays.sort(iArrCopyOf);
        }

        public boolean a(int i) {
            for (int i2 : this.b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.d) * 31) + this.e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b.length);
            parcel.writeIntArray(this.b);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
        }

        public SelectionOverride(Parcel parcel) {
            this.a = parcel.readInt();
            int i = parcel.readByte();
            this.c = i;
            int[] iArr = new int[i];
            this.b = iArr;
            parcel.readIntArray(iArr);
            this.d = parcel.readInt();
            this.e = parcel.readInt();
        }
    }

    public static final class b {
        public final int a;
        public final int b;

        @Nullable
        public final String c;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b && TextUtils.equals(this.c, bVar.c);
        }

        public int hashCode() {
            int i = ((this.a * 31) + this.b) * 31;
            String str = this.c;
            return i + (str != null ? str.hashCode() : 0);
        }

        public b(int i, int i2, @Nullable String str) {
            this.a = i;
            this.b = i2;
            this.c = str;
        }
    }

    public static final class c implements Comparable<c> {
        public final boolean a;

        @Nullable
        public final String b;
        public final Parameters c;
        public final boolean d;
        public final int e;
        public final int f;
        public final int g;
        public final boolean h;
        public final int i;
        public final int j;
        public final int k;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compareTo(c cVar) {
            int iN;
            int iM;
            boolean z = this.d;
            if (z != cVar.d) {
                return z ? 1 : -1;
            }
            int i = this.e;
            int i2 = cVar.e;
            if (i != i2) {
                return DefaultTrackSelector.n(i, i2);
            }
            boolean z2 = this.a;
            if (z2 != cVar.a) {
                return z2 ? 1 : -1;
            }
            if (this.c.x && (iM = DefaultTrackSelector.m(this.k, cVar.k)) != 0) {
                return iM > 0 ? -1 : 1;
            }
            boolean z3 = this.h;
            if (z3 != cVar.h) {
                return z3 ? 1 : -1;
            }
            int i3 = this.f;
            int i4 = cVar.f;
            if (i3 != i4) {
                return -DefaultTrackSelector.n(i3, i4);
            }
            int i5 = this.g;
            int i6 = cVar.g;
            if (i5 != i6) {
                return DefaultTrackSelector.n(i5, i6);
            }
            int i7 = (this.a && this.d) ? 1 : -1;
            int i8 = this.i;
            int i9 = cVar.i;
            if (i8 != i9) {
                iN = DefaultTrackSelector.n(i8, i9);
            } else {
                int i10 = this.j;
                int i11 = cVar.j;
                if (i10 != i11) {
                    iN = DefaultTrackSelector.n(i10, i11);
                } else {
                    if (!h0.c(this.b, cVar.b)) {
                        return 0;
                    }
                    iN = DefaultTrackSelector.n(this.k, cVar.k);
                }
            }
            return i7 * iN;
        }

        public c(Format format, Parameters parameters, int i) {
            boolean z;
            this.c = parameters;
            this.b = DefaultTrackSelector.B(format.A);
            int i2 = 0;
            this.d = DefaultTrackSelector.x(i, false);
            this.e = DefaultTrackSelector.t(format, ((TrackSelectionParameters) parameters).a, false);
            boolean z2 = true;
            if ((format.c & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.h = z;
            int i3 = format.v;
            this.i = i3;
            this.j = format.w;
            int i4 = format.e;
            this.k = i4;
            if ((i4 != -1 && i4 > parameters.s) || (i3 != -1 && i3 > parameters.r)) {
                z2 = false;
            }
            this.a = z2;
            String[] strArrR = h0.R();
            int i5 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            for (int i6 = 0; i6 < strArrR.length; i6++) {
                int iT = DefaultTrackSelector.t(format, strArrR[i6], false);
                if (iT > 0) {
                    i5 = i6;
                    i2 = iT;
                    break;
                }
            }
            this.f = i5;
            this.g = i2;
        }
    }

    public static final class d extends TrackSelectionParameters.b {
        public final SparseBooleanArray A;
        public int f;
        public int g;
        public int h;
        public int i;
        public boolean j;
        public boolean k;
        public boolean l;
        public int m;
        public int n;
        public boolean o;
        public int p;
        public int q;
        public boolean r;
        public boolean s;
        public boolean t;
        public boolean u;
        public boolean v;
        public boolean w;
        public boolean x;
        public int y;
        public final SparseArray<Map<TrackGroupArray, SelectionOverride>> z;

        @Deprecated
        public d() {
            f();
            this.z = new SparseArray<>();
            this.A = new SparseBooleanArray();
        }

        public static SparseArray<Map<TrackGroupArray, SelectionOverride>> e(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }

        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public Parameters a() {
            return new Parameters(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, ((TrackSelectionParameters.b) this).a, this.p, this.q, this.r, this.s, this.t, this.u, ((TrackSelectionParameters.b) this).b, ((TrackSelectionParameters.b) this).c, ((TrackSelectionParameters.b) this).d, ((TrackSelectionParameters.b) this).e, this.v, this.w, this.x, this.y, this.z, this.A);
        }

        public final void f() {
            this.f = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.g = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.h = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.i = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.j = true;
            this.k = false;
            this.l = true;
            this.m = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.n = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.o = true;
            this.p = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.q = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.r = true;
            this.s = false;
            this.t = false;
            this.u = false;
            this.v = false;
            this.w = false;
            this.x = true;
            this.y = 0;
        }

        public d g(@Nullable String str) {
            super.b(str);
            return this;
        }

        public d h(@Nullable String str) {
            super.c(str);
            return this;
        }

        public d(Parameters parameters) {
            super(parameters);
            this.f = parameters.h;
            this.g = parameters.i;
            this.h = parameters.j;
            this.i = parameters.k;
            this.j = parameters.l;
            this.k = parameters.m;
            this.l = parameters.n;
            this.m = parameters.o;
            this.n = parameters.p;
            this.o = parameters.q;
            this.p = parameters.r;
            this.q = parameters.s;
            this.r = parameters.t;
            this.s = parameters.u;
            this.t = parameters.v;
            this.u = parameters.w;
            this.v = parameters.x;
            this.w = parameters.y;
            this.x = parameters.B;
            this.y = parameters.C;
            this.z = e(parameters.D);
            this.A = parameters.E.clone();
        }
    }

    public static final class e implements Comparable<e> {
        public final boolean a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final int e;
        public final int f;
        public final int g;
        public final boolean h;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compareTo(e eVar) {
            boolean z;
            boolean z2 = this.b;
            if (z2 != eVar.b) {
                return z2 ? 1 : -1;
            }
            int i = this.e;
            int i2 = eVar.e;
            if (i != i2) {
                return DefaultTrackSelector.n(i, i2);
            }
            int i3 = this.f;
            int i4 = eVar.f;
            if (i3 != i4) {
                return DefaultTrackSelector.n(i3, i4);
            }
            boolean z3 = this.c;
            if (z3 != eVar.c) {
                return z3 ? 1 : -1;
            }
            boolean z4 = this.d;
            if (z4 != eVar.d) {
                return z4 ? 1 : -1;
            }
            int i5 = this.g;
            int i6 = eVar.g;
            if (i5 != i6) {
                return DefaultTrackSelector.n(i5, i6);
            }
            if (i3 != 0 || (z = this.h) == eVar.h) {
                return 0;
            }
            return z ? -1 : 1;
        }

        public e(Format format, Parameters parameters, int i, @Nullable String str) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6 = false;
            this.b = DefaultTrackSelector.x(i, false);
            int i2 = format.c & (~((TrackSelectionParameters) parameters).e);
            if ((i2 & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.c = z;
            if ((i2 & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int iT = DefaultTrackSelector.t(format, ((TrackSelectionParameters) parameters).b, ((TrackSelectionParameters) parameters).d);
            this.e = iT;
            int iBitCount = Integer.bitCount(format.d & ((TrackSelectionParameters) parameters).c);
            this.f = iBitCount;
            if ((format.d & 1088) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.h = z3;
            if ((iT > 0 && !z2) || (iT == 0 && z2)) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.d = z4;
            if (DefaultTrackSelector.B(str) == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            int iT2 = DefaultTrackSelector.t(format, str, z5);
            this.g = iT2;
            if (iT > 0 || ((((TrackSelectionParameters) parameters).b == null && iBitCount > 0) || z || (z2 && iT2 > 0))) {
                z6 = true;
            }
            this.a = z6;
        }
    }

    @Deprecated
    public DefaultTrackSelector() {
        this(new com.google.android.exoplayer2.trackselection.a.d());
    }

    public static boolean C(int[][] iArr, TrackGroupArray trackGroupArray, com.google.android.exoplayer2.trackselection.c cVar) {
        if (cVar == null) {
            return false;
        }
        int iB = trackGroupArray.b(cVar.getTrackGroup());
        for (int i = 0; i < cVar.length(); i++) {
            if (p0.getTunnelingSupport(iArr[iB][cVar.getIndexInTrackGroup(i)]) != 32) {
                return false;
            }
        }
        return true;
    }

    public static int m(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    public static int n(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public static int p(TrackGroup trackGroup, int[] iArr, b bVar, int i, boolean z, boolean z2, boolean z3) {
        int i2 = 0;
        for (int i3 = 0; i3 < trackGroup.a; i3++) {
            if (y(trackGroup.a(i3), iArr[i3], bVar, i, z, z2, z3)) {
                i2++;
            }
        }
        return i2;
    }

    public static int r(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, int i5, List<Integer> list) {
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            int iIntValue = list.get(i7).intValue();
            if (z(trackGroup.a(iIntValue), str, iArr[iIntValue], i, i2, i3, i4, i5)) {
                i6++;
            }
        }
        return i6;
    }

    public static boolean y(Format format, int i, b bVar, int i2, boolean z, boolean z2, boolean z3) {
        int i3;
        String str;
        int i4;
        if (!x(i, false)) {
            return false;
        }
        int i5 = format.e;
        if (i5 != -1 && i5 > i2) {
            return false;
        }
        if (!z3 && ((i4 = format.v) == -1 || i4 != bVar.a)) {
            return false;
        }
        if (z || ((str = format.i) != null && TextUtils.equals(str, bVar.c))) {
            return z2 || ((i3 = format.w) != -1 && i3 == bVar.b);
        }
        return false;
    }

    @Nullable
    public com.google.android.exoplayer2.trackselection.c.a H(int i, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < trackGroupArray.a; i4++) {
            TrackGroup trackGroupA = trackGroupArray.a(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < trackGroupA.a; i5++) {
                if (x(iArr2[i5], parameters.B)) {
                    int i6 = (trackGroupA.a(i5).c & 1) != 0 ? 2 : 1;
                    if (x(iArr2[i5], false)) {
                        i6 += 1000;
                    }
                    if (i6 > i3) {
                        trackGroup = trackGroupA;
                        i2 = i5;
                        i3 = i6;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new com.google.android.exoplayer2.trackselection.c.a(trackGroup, new int[]{i2});
    }

    @Deprecated
    public DefaultTrackSelector(com.google.android.exoplayer2.trackselection.c.b bVar) {
        this(Parameters.F, bVar);
    }

    public static void A(com.google.android.exoplayer2.trackselection.b.a aVar, int[][][] iArr, q0[] q0VarArr, com.google.android.exoplayer2.trackselection.c[] cVarArr, int i) {
        boolean z;
        if (i == 0) {
            return;
        }
        boolean z2 = false;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (true) {
            if (i2 >= aVar.c()) {
                z = true;
                break;
            }
            int iD = aVar.d(i2);
            com.google.android.exoplayer2.trackselection.c cVar = cVarArr[i2];
            if ((iD == 1 || iD == 2) && cVar != null && C(iArr[i2], aVar.e(i2), cVar)) {
                if (iD == 1) {
                    if (i4 != -1) {
                        z = false;
                        break;
                    }
                    i4 = i2;
                } else {
                    if (i3 != -1) {
                        z = false;
                        break;
                    }
                    i3 = i2;
                }
            }
            i2++;
        }
        if (i4 != -1 && i3 != -1) {
            z2 = true;
        }
        if (z && z2) {
            q0 q0Var = new q0(i);
            q0VarArr[i4] = q0Var;
            q0VarArr[i3] = q0Var;
        }
    }

    @Nullable
    public static com.google.android.exoplayer2.trackselection.c.a D(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters) {
        int i2 = parameters.n ? 24 : 16;
        boolean z = parameters.m && (i & i2) != 0;
        for (int i3 = 0; i3 < trackGroupArray.a; i3++) {
            TrackGroup trackGroupA = trackGroupArray.a(i3);
            int[] iArrS = s(trackGroupA, iArr[i3], z, i2, parameters.h, parameters.i, parameters.j, parameters.k, parameters.o, parameters.p, parameters.q);
            if (iArrS.length > 0) {
                return new com.google.android.exoplayer2.trackselection.c.a(trackGroupA, iArrS);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006d */
    /* JADX WARN: Code duplicated, block: B:51:0x009d */
    /* JADX WARN: Code duplicated, block: B:52:0x009f */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc */
    @Nullable
    public static com.google.android.exoplayer2.trackselection.c.a G(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        TrackGroup trackGroup;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4 = -1;
        int i5 = -1;
        int iD = -1;
        int i6 = 0;
        TrackGroup trackGroup2 = null;
        int i7 = 0;
        int i8 = 0;
        while (i6 < trackGroupArray.a) {
            TrackGroup trackGroupA = trackGroupArray.a(i6);
            List<Integer> listW = w(trackGroupA, parameters.o, parameters.p, parameters.q);
            int[] iArr2 = iArr[i6];
            int i9 = 0;
            while (i9 < trackGroupA.a) {
                Format formatA = trackGroupA.a(i9);
                if ((formatA.d & 16384) == 0 && x(iArr2[i9], parameters.B)) {
                    if (!listW.contains(Integer.valueOf(i9)) || (((i = formatA.n) != i4 && i > parameters.h) || ((i2 = formatA.o) != i4 && i2 > parameters.i))) {
                        z = false;
                    } else {
                        float f = formatA.p;
                        if ((f == -1.0f || f <= parameters.j) && ((i3 = formatA.e) == i4 || i3 <= parameters.k)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z || parameters.l) {
                        int i10 = z ? 2 : 1;
                        boolean zX = x(iArr2[i9], false);
                        if (zX) {
                            i10 += 1000;
                        }
                        boolean z2 = i10 > i8;
                        if (i10 == i8) {
                            int iM = m(formatA.e, i5);
                            trackGroup = trackGroup2;
                            if (!parameters.x || iM == 0) {
                                int iD2 = formatA.D();
                                int iM2 = iD2 != iD ? m(iD2, iD) : m(formatA.e, i5);
                                if (!(zX && z) ? iM2 < 0 : iM2 > 0) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                            } else if (iM < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            trackGroup = trackGroup2;
                        }
                        if (z2) {
                            i5 = formatA.e;
                            iD = formatA.D();
                            trackGroup2 = trackGroupA;
                            i8 = i10;
                            i7 = i9;
                        }
                    } else {
                        trackGroup = trackGroup2;
                    }
                    trackGroup2 = trackGroup;
                } else {
                    trackGroup = trackGroup2;
                    trackGroup2 = trackGroup;
                }
                i9++;
                i4 = -1;
            }
            i6++;
            i4 = -1;
        }
        if (trackGroup2 == null) {
            return null;
        }
        return new com.google.android.exoplayer2.trackselection.c.a(trackGroup2, new int[]{i7});
    }

    public static void o(TrackGroup trackGroup, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, int i5, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = list.get(size).intValue();
            if (!z(trackGroup.a(iIntValue), str, iArr[iIntValue], i, i2, i3, i4, i5)) {
                list.remove(size);
            }
        }
    }

    public static int[] q(TrackGroup trackGroup, int[] iArr, int i, boolean z, boolean z2, boolean z3) {
        int iP;
        HashSet hashSet = new HashSet();
        b bVar = null;
        int i2 = 0;
        for (int i3 = 0; i3 < trackGroup.a; i3++) {
            Format formatA = trackGroup.a(i3);
            b bVar2 = new b(formatA.v, formatA.w, formatA.i);
            if (hashSet.add(bVar2) && (iP = p(trackGroup, iArr, bVar2, i, z, z2, z3)) > i2) {
                i2 = iP;
                bVar = bVar2;
            }
        }
        if (i2 <= 1) {
            return g;
        }
        e5.a.e(bVar);
        int[] iArr2 = new int[i2];
        int i4 = 0;
        for (int i5 = 0; i5 < trackGroup.a; i5++) {
            if (y(trackGroup.a(i5), iArr[i5], bVar, i, z, z2, z3)) {
                iArr2[i4] = i5;
                i4++;
            }
        }
        return iArr2;
    }

    public static int[] s(TrackGroup trackGroup, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2) {
        String str;
        int iR;
        if (trackGroup.a < 2) {
            return g;
        }
        List<Integer> listW = w(trackGroup, i6, i7, z2);
        if (listW.size() < 2) {
            return g;
        }
        if (z) {
            str = null;
        } else {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i8 = 0;
            for (int i9 = 0; i9 < listW.size(); i9++) {
                String str3 = trackGroup.a(listW.get(i9).intValue()).i;
                if (hashSet.add(str3) && (iR = r(trackGroup, iArr, i, str3, i2, i3, i4, i5, listW)) > i8) {
                    i8 = iR;
                    str2 = str3;
                }
            }
            str = str2;
        }
        o(trackGroup, iArr, i, str, i2, i3, i4, i5, listW);
        return listW.size() < 2 ? g : h0.z0(listW);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0010 */
    public static Point u(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            if ((i3 > i4) == (i > i2)) {
                i2 = i;
                i = i2;
            }
        } else {
            i2 = i;
            i = i2;
        }
        int i5 = i3 * i;
        int i6 = i4 * i2;
        return i5 >= i6 ? new Point(i2, h0.k(i6, i3)) : new Point(h0.k(i5, i4), i);
    }

    public static List<Integer> w(TrackGroup trackGroup, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(trackGroup.a);
        for (int i4 = 0; i4 < trackGroup.a; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < trackGroup.a; i6++) {
                Format formatA = trackGroup.a(i6);
                int i7 = formatA.n;
                if (i7 > 0 && (i3 = formatA.o) > 0) {
                    Point pointU = u(z, i, i2, i7, i3);
                    int i8 = formatA.n;
                    int i9 = formatA.o;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (pointU.x * 0.98f)) && i9 >= ((int) (pointU.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iD = trackGroup.a(((Integer) arrayList.get(size)).intValue()).D();
                    if (iD == -1 || iD > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean z(Format format, @Nullable String str, int i, int i2, int i3, int i4, int i5, int i6) {
        if ((format.d & 16384) != 0 || !x(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !h0.c(format.i, str)) {
            return false;
        }
        int i7 = format.n;
        if (i7 != -1 && i7 > i3) {
            return false;
        }
        int i8 = format.o;
        if (i8 != -1 && i8 > i4) {
            return false;
        }
        float f = format.p;
        if (f != -1.0f && f > i5) {
            return false;
        }
        int i9 = format.e;
        return i9 == -1 || i9 <= i6;
    }

    public com.google.android.exoplayer2.trackselection.c.a[] E(com.google.android.exoplayer2.trackselection.b.a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) throws ExoPlaybackException {
        boolean z;
        String str;
        int i;
        c cVar;
        String str2;
        int i2;
        int iC = aVar.c();
        com.google.android.exoplayer2.trackselection.c.a[] aVarArr = new com.google.android.exoplayer2.trackselection.c.a[iC];
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        boolean z3 = false;
        while (true) {
            z = true;
            if (i4 >= iC) {
                break;
            }
            if (2 == aVar.d(i4)) {
                if (!z2) {
                    com.google.android.exoplayer2.trackselection.c.a aVarJ = J(aVar.e(i4), iArr[i4], iArr2[i4], parameters, true);
                    aVarArr[i4] = aVarJ;
                    z2 = aVarJ != null;
                }
                z3 |= aVar.e(i4).a > 0;
            }
            i4++;
        }
        int i5 = 0;
        int i6 = -1;
        c cVar2 = null;
        String str3 = null;
        while (i5 < iC) {
            if ((z ? 1 : 0) == aVar.d(i5)) {
                boolean z4 = (this.f || !z3) ? z : false;
                i = i6;
                cVar = cVar2;
                str2 = str3;
                i2 = i5;
                Pair<com.google.android.exoplayer2.trackselection.c.a, c> pairF = F(aVar.e(i5), iArr[i5], iArr2[i5], parameters, z4);
                if (pairF != null && (cVar == null || ((c) pairF.second).compareTo(cVar) > 0)) {
                    if (i != -1) {
                        aVarArr[i] = null;
                    }
                    com.google.android.exoplayer2.trackselection.c.a aVar2 = (com.google.android.exoplayer2.trackselection.c.a) pairF.first;
                    aVarArr[i2] = aVar2;
                    str3 = aVar2.a.a(aVar2.b[0]).A;
                    cVar2 = (c) pairF.second;
                    i6 = i2;
                }
                i5 = i2 + 1;
                z = true;
            } else {
                i = i6;
                cVar = cVar2;
                str2 = str3;
                i2 = i5;
            }
            i6 = i;
            cVar2 = cVar;
            str3 = str2;
            i5 = i2 + 1;
            z = true;
        }
        String str4 = str3;
        int i7 = -1;
        e eVar = null;
        while (i3 < iC) {
            int iD = aVar.d(i3);
            if (iD == 1) {
                str = str4;
            } else if (iD == 2) {
                str = str4;
            } else if (iD != 3) {
                aVarArr[i3] = H(iD, aVar.e(i3), iArr[i3], parameters);
                str = str4;
            } else {
                str = str4;
                Pair<com.google.android.exoplayer2.trackselection.c.a, e> pairI = I(aVar.e(i3), iArr[i3], parameters, str);
                if (pairI != null && (eVar == null || ((e) pairI.second).compareTo(eVar) > 0)) {
                    if (i7 != -1) {
                        aVarArr[i7] = null;
                    }
                    aVarArr[i3] = (com.google.android.exoplayer2.trackselection.c.a) pairI.first;
                    eVar = (e) pairI.second;
                    i7 = i3;
                }
            }
            i3++;
            str4 = str;
        }
        return aVarArr;
    }

    @Nullable
    public Pair<com.google.android.exoplayer2.trackselection.c.a, c> F(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, boolean z) throws ExoPlaybackException {
        com.google.android.exoplayer2.trackselection.c.a aVar = null;
        c cVar = null;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < trackGroupArray.a; i4++) {
            TrackGroup trackGroupA = trackGroupArray.a(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < trackGroupA.a; i5++) {
                if (x(iArr2[i5], parameters.B)) {
                    c cVar2 = new c(trackGroupA.a(i5), parameters, iArr2[i5]);
                    if ((cVar2.a || parameters.t) && (cVar == null || cVar2.compareTo(cVar) > 0)) {
                        i2 = i4;
                        i3 = i5;
                        cVar = cVar2;
                    }
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        TrackGroup trackGroupA2 = trackGroupArray.a(i2);
        if (!parameters.y && !parameters.x && z) {
            int[] iArrQ = q(trackGroupA2, iArr[i2], parameters.s, parameters.u, parameters.v, parameters.w);
            if (iArrQ.length > 0) {
                aVar = new com.google.android.exoplayer2.trackselection.c.a(trackGroupA2, iArrQ);
            }
        }
        if (aVar == null) {
            aVar = new com.google.android.exoplayer2.trackselection.c.a(trackGroupA2, new int[]{i3});
        }
        return Pair.create(aVar, (c) e5.a.e(cVar));
    }

    @Nullable
    public Pair<com.google.android.exoplayer2.trackselection.c.a, e> I(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters, @Nullable String str) throws ExoPlaybackException {
        int i = -1;
        TrackGroup trackGroup = null;
        e eVar = null;
        for (int i2 = 0; i2 < trackGroupArray.a; i2++) {
            TrackGroup trackGroupA = trackGroupArray.a(i2);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < trackGroupA.a; i3++) {
                if (x(iArr2[i3], parameters.B)) {
                    e eVar2 = new e(trackGroupA.a(i3), parameters, iArr2[i3], str);
                    if (eVar2.a && (eVar == null || eVar2.compareTo(eVar) > 0)) {
                        trackGroup = trackGroupA;
                        i = i3;
                        eVar = eVar2;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return Pair.create(new com.google.android.exoplayer2.trackselection.c.a(trackGroup, new int[]{i}), (e) e5.a.e(eVar));
    }

    @Nullable
    public com.google.android.exoplayer2.trackselection.c.a J(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, boolean z) throws ExoPlaybackException {
        com.google.android.exoplayer2.trackselection.c.a aVarD = (parameters.y || parameters.x || !z) ? null : D(trackGroupArray, iArr, i, parameters);
        return aVarD == null ? G(trackGroupArray, iArr, parameters) : aVarD;
    }

    public final Pair<q0[], com.google.android.exoplayer2.trackselection.c[]> j(com.google.android.exoplayer2.trackselection.b.a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException {
        Parameters parameters = this.e.get();
        int iC = aVar.c();
        com.google.android.exoplayer2.trackselection.c.a[] aVarArrE = E(aVar, iArr, iArr2, parameters);
        int i = 0;
        while (true) {
            if (i >= iC) {
                break;
            }
            if (parameters.g(i)) {
                aVarArrE[i] = null;
            } else {
                TrackGroupArray trackGroupArrayE = aVar.e(i);
                if (parameters.i(i, trackGroupArrayE)) {
                    SelectionOverride selectionOverrideH = parameters.h(i, trackGroupArrayE);
                    aVarArrE[i] = selectionOverrideH != null ? new com.google.android.exoplayer2.trackselection.c.a(trackGroupArrayE.a(selectionOverrideH.a), selectionOverrideH.b, selectionOverrideH.d, Integer.valueOf(selectionOverrideH.e)) : null;
                }
            }
            i++;
        }
        com.google.android.exoplayer2.trackselection.c[] cVarArrA = this.d.a(aVarArrE, a());
        q0[] q0VarArr = new q0[iC];
        for (int i2 = 0; i2 < iC; i2++) {
            q0VarArr[i2] = !parameters.g(i2) && (aVar.d(i2) == 6 || cVarArrA[i2] != null) ? q0.b : null;
        }
        A(aVar, iArr, q0VarArr, cVarArrA, parameters.C);
        return Pair.create(q0VarArr, cVarArrA);
    }

    public Parameters v() {
        return this.e.get();
    }

    public DefaultTrackSelector(Parameters parameters, com.google.android.exoplayer2.trackselection.c.b bVar) {
        this.d = bVar;
        this.e = new AtomicReference<>(parameters);
    }

    @Nullable
    public static String B(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static int t(Format format, @Nullable String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(format.A)) {
            return 4;
        }
        String strB = B(str);
        String strB2 = B(format.A);
        if (strB2 != null && strB != null) {
            if (!strB2.startsWith(strB) && !strB.startsWith(strB2)) {
                if (!h0.v0(strB2, "-")[0].equals(h0.v0(strB, "-")[0])) {
                    return 0;
                }
                return 2;
            }
            return 3;
        }
        if (!z || strB2 != null) {
            return 0;
        }
        return 1;
    }

    public static boolean x(int i, boolean z) {
        int formatSupport = p0.getFormatSupport(i);
        if (formatSupport != 4 && (!z || formatSupport != 3)) {
            return false;
        }
        return true;
    }

    public void K(Parameters parameters) {
        e5.a.e(parameters);
        if (!this.e.getAndSet(parameters).equals(parameters)) {
            c();
        }
    }

    public void L(d dVar) {
        K(dVar.a());
    }
}
