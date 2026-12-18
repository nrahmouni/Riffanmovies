package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import e5.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new a();
    public final List<c> a;

    public class a implements Parcelable.Creator<SpliceScheduleCommand> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }
    }

    public static final class b {
        public final int a;
        public final long b;

        public /* synthetic */ b(int i, long j, a aVar) {
            this(i, j);
        }

        public b(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        public final void d(Parcel parcel) {
            parcel.writeInt(this.a);
            parcel.writeLong(this.b);
        }
    }

    public static final class c {
        public final long a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final long e;
        public final List<b> f;
        public final boolean g;
        public final long h;
        public final int i;
        public final int j;
        public final int k;

        public c(long j, boolean z, boolean z2, boolean z3, List<b> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.a = j;
            this.b = z;
            this.c = z2;
            this.d = z3;
            this.f = Collections.unmodifiableList(list);
            this.e = j2;
            this.g = z4;
            this.h = j3;
            this.i = i;
            this.j = i2;
            this.k = i3;
        }

        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        public final void f(Parcel parcel) {
            parcel.writeLong(this.a);
            parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
            int size = this.f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f.get(i).d(parcel);
            }
            parcel.writeLong(this.e);
            parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
        }

        public static c e(r rVar) {
            boolean z;
            ArrayList arrayList;
            boolean z2;
            long j;
            boolean z3;
            long j2;
            int i;
            int i2;
            int iY;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            long jA;
            boolean z8;
            long jA2;
            boolean z9;
            long jA3 = rVar.A();
            if ((rVar.y() & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (!z) {
                int iY2 = rVar.y();
                if ((iY2 & 128) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((iY2 & 64) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((iY2 & 32) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z6) {
                    jA = rVar.A();
                } else {
                    jA = -9223372036854775807L;
                }
                if (!z6) {
                    int iY3 = rVar.y();
                    ArrayList arrayList3 = new ArrayList(iY3);
                    for (int i3 = 0; i3 < iY3; i3++) {
                        arrayList3.add(new b(rVar.y(), rVar.A(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z7) {
                    long jY = rVar.y();
                    if ((128 & jY) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    jA2 = ((((jY & 1) << 32) | rVar.A()) * 1000) / 90;
                    z8 = z9;
                } else {
                    z8 = false;
                    jA2 = -9223372036854775807L;
                }
                int iE = rVar.E();
                int iY4 = rVar.y();
                z4 = z6;
                iY = rVar.y();
                j2 = jA2;
                arrayList = arrayList2;
                long j3 = jA;
                i = iE;
                i2 = iY4;
                j = j3;
                boolean z10 = z5;
                z3 = z8;
                z2 = z10;
            } else {
                arrayList = arrayList2;
                z2 = false;
                j = -9223372036854775807L;
                z3 = false;
                j2 = -9223372036854775807L;
                i = 0;
                i2 = 0;
                iY = 0;
                z4 = false;
            }
            return new c(jA3, z, z2, z4, arrayList, j, z3, j2, i, i2, iY);
        }

        public c(Parcel parcel) {
            this.a = parcel.readLong();
            this.b = parcel.readByte() == 1;
            this.c = parcel.readByte() == 1;
            this.d = parcel.readByte() == 1;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(b.c(parcel));
            }
            this.f = Collections.unmodifiableList(arrayList);
            this.e = parcel.readLong();
            this.g = parcel.readByte() == 1;
            this.h = parcel.readLong();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
        }
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    public SpliceScheduleCommand(List<c> list) {
        this.a = Collections.unmodifiableList(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.a.get(i2).f(parcel);
        }
    }

    public static SpliceScheduleCommand a(r rVar) {
        int iY = rVar.y();
        ArrayList arrayList = new ArrayList(iY);
        for (int i = 0; i < iY; i++) {
            arrayList.add(c.e(rVar));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    public SpliceScheduleCommand(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(c.d(parcel));
        }
        this.a = Collections.unmodifiableList(arrayList);
    }
}
