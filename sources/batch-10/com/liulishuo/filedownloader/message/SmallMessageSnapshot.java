package com.liulishuo.filedownloader.message;

import android.os.Parcel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class SmallMessageSnapshot extends MessageSnapshot {

    public static class CompletedSnapshot extends SmallMessageSnapshot {
        public final boolean c;
        public final int d;

        public CompletedSnapshot(int i, boolean z, int i2) {
            super(i);
            this.c = z;
            this.d = i2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public byte getStatus() {
            return (byte) -3;
        }

        public int j() {
            return this.d;
        }

        public boolean n() {
            return this.c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.d);
        }

        public CompletedSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readByte() != 0;
            this.d = parcel.readInt();
        }
    }

    public static class ConnectedMessageSnapshot extends SmallMessageSnapshot {
        public final boolean c;
        public final int d;
        public final String e;
        public final String f;

        public ConnectedMessageSnapshot(int i, boolean z, int i2, String str, String str2) {
            super(i);
            this.c = z;
            this.d = i2;
            this.e = str;
            this.f = str2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public byte getStatus() {
            return (byte) 2;
        }

        public String c() {
            return this.e;
        }

        public String d() {
            return this.f;
        }

        public int j() {
            return this.d;
        }

        public boolean m() {
            return this.c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.d);
            parcel.writeString(this.e);
            parcel.writeString(this.f);
        }

        public ConnectedMessageSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readByte() != 0;
            this.d = parcel.readInt();
            this.e = parcel.readString();
            this.f = parcel.readString();
        }
    }

    public static class ErrorMessageSnapshot extends SmallMessageSnapshot {
        public final int c;
        public final Throwable d;

        public ErrorMessageSnapshot(int i, int i2, Throwable th) {
            super(i);
            this.c = i2;
            this.d = th;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public byte getStatus() {
            return (byte) -1;
        }

        public int i() {
            return this.c;
        }

        public Throwable k() {
            return this.d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
            parcel.writeSerializable(this.d);
        }

        public ErrorMessageSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readInt();
            this.d = (Throwable) parcel.readSerializable();
        }
    }

    public static class PausedSnapshot extends PendingMessageSnapshot {
        @Override // com.liulishuo.filedownloader.message.SmallMessageSnapshot.PendingMessageSnapshot
        public byte getStatus() {
            return (byte) -2;
        }
    }

    public static class PendingMessageSnapshot extends SmallMessageSnapshot {
        public final int c;
        public final int d;

        public PendingMessageSnapshot(PendingMessageSnapshot pendingMessageSnapshot) {
            this(pendingMessageSnapshot.e(), pendingMessageSnapshot.i(), pendingMessageSnapshot.j());
        }

        public byte getStatus() {
            return (byte) 1;
        }

        public PendingMessageSnapshot(int i, int i2, int i3) {
            super(i);
            this.c = i2;
            this.d = i3;
        }

        public int i() {
            return this.c;
        }

        public int j() {
            return this.d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
        }

        public PendingMessageSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readInt();
            this.d = parcel.readInt();
        }
    }

    public static class ProgressMessageSnapshot extends SmallMessageSnapshot {
        public final int c;

        public ProgressMessageSnapshot(int i, int i2) {
            super(i);
            this.c = i2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public byte getStatus() {
            return (byte) 3;
        }

        public int i() {
            return this.c;
        }

        public ProgressMessageSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
        }
    }

    public static class RetryMessageSnapshot extends ErrorMessageSnapshot {
        public final int e;

        public RetryMessageSnapshot(int i, int i2, Throwable th, int i3) {
            super(i, i2, th);
            this.e = i3;
        }

        @Override // com.liulishuo.filedownloader.message.SmallMessageSnapshot.ErrorMessageSnapshot, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.liulishuo.filedownloader.message.SmallMessageSnapshot.ErrorMessageSnapshot
        public byte getStatus() {
            return (byte) 5;
        }

        public int h() {
            return this.e;
        }

        public RetryMessageSnapshot(Parcel parcel) {
            super(parcel);
            this.e = parcel.readInt();
        }

        @Override // com.liulishuo.filedownloader.message.SmallMessageSnapshot.ErrorMessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.e);
        }
    }

    public static class WarnMessageSnapshot extends PendingMessageSnapshot implements MessageSnapshot.b {
        public WarnMessageSnapshot(int i, int i2, int i3) {
            super(i, i2, i3);
        }

        @Override // com.liulishuo.filedownloader.message.SmallMessageSnapshot.PendingMessageSnapshot
        public byte getStatus() {
            return (byte) -4;
        }

        public WarnMessageSnapshot(Parcel parcel) {
            super(parcel);
        }

        public MessageSnapshot a() {
            return new PendingMessageSnapshot(this);
        }
    }

    public SmallMessageSnapshot(int i) {
        super(i);
        ((MessageSnapshot) this).b = false;
    }

    public static class CompletedFlowDirectlySnapshot extends CompletedSnapshot implements p7.a {
        public CompletedFlowDirectlySnapshot(int i, boolean z, int i2) {
            super(i, z, i2);
        }
    }

    public static class WarnFlowDirectlySnapshot extends WarnMessageSnapshot implements p7.a {
        public WarnFlowDirectlySnapshot(int i, int i2, int i3) {
            super(i, i2, i3);
        }
    }

    public SmallMessageSnapshot(Parcel parcel) {
        super(parcel);
    }

    public long f() {
        return i();
    }

    public long g() {
        return j();
    }
}
