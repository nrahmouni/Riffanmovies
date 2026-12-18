package com.liulishuo.filedownloader.message;

import android.os.Parcel;
import com.google.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class LargeMessageSnapshot extends MessageSnapshot {

    public static class CompletedSnapshot extends LargeMessageSnapshot {
        public final boolean c;
        public final long d;

        public CompletedSnapshot(int i, boolean z, long j) {
            super(i);
            this.c = z;
            this.d = j;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public byte getStatus() {
            return (byte) -3;
        }

        public long g() {
            return this.d;
        }

        public boolean n() {
            return this.c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.d);
        }

        public CompletedSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readByte() != 0;
            this.d = parcel.readLong();
        }
    }

    public static class ConnectedMessageSnapshot extends LargeMessageSnapshot {
        public final boolean c;
        public final long d;
        public final String e;
        public final String f;

        public ConnectedMessageSnapshot(int i, boolean z, long j, String str, String str2) {
            super(i);
            this.c = z;
            this.d = j;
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

        public long g() {
            return this.d;
        }

        public boolean m() {
            return this.c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.d);
            parcel.writeString(this.e);
            parcel.writeString(this.f);
        }

        public ConnectedMessageSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readByte() != 0;
            this.d = parcel.readLong();
            this.e = parcel.readString();
            this.f = parcel.readString();
        }
    }

    public static class ErrorMessageSnapshot extends LargeMessageSnapshot {
        public final long c;
        public final Throwable d;

        public ErrorMessageSnapshot(int i, long j, Throwable th) {
            super(i);
            this.c = j;
            this.d = th;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public byte getStatus() {
            return (byte) -1;
        }

        public long f() {
            return this.c;
        }

        public Throwable k() {
            return this.d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.c);
            parcel.writeSerializable(this.d);
        }

        public ErrorMessageSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readLong();
            this.d = (Throwable) parcel.readSerializable();
        }
    }

    public static class PausedSnapshot extends PendingMessageSnapshot {
        @Override // com.liulishuo.filedownloader.message.LargeMessageSnapshot.PendingMessageSnapshot
        public byte getStatus() {
            return (byte) -2;
        }
    }

    public static class PendingMessageSnapshot extends LargeMessageSnapshot {
        public final long c;
        public final long d;

        public PendingMessageSnapshot(PendingMessageSnapshot pendingMessageSnapshot) {
            this(pendingMessageSnapshot.e(), pendingMessageSnapshot.f(), pendingMessageSnapshot.g());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public byte getStatus() {
            return (byte) 1;
        }

        public PendingMessageSnapshot(int i, long j, long j2) {
            super(i);
            this.c = j;
            this.d = j2;
        }

        public long f() {
            return this.c;
        }

        public long g() {
            return this.d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.c);
            parcel.writeLong(this.d);
        }

        public PendingMessageSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readLong();
            this.d = parcel.readLong();
        }
    }

    public static class ProgressMessageSnapshot extends LargeMessageSnapshot {
        public final long c;

        public ProgressMessageSnapshot(int i, long j) {
            super(i);
            this.c = j;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public byte getStatus() {
            return (byte) 3;
        }

        public long f() {
            return this.c;
        }

        public ProgressMessageSnapshot(Parcel parcel) {
            super(parcel);
            this.c = parcel.readLong();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.c);
        }
    }

    public static class RetryMessageSnapshot extends ErrorMessageSnapshot {
        public final int e;

        public RetryMessageSnapshot(int i, long j, Throwable th, int i2) {
            super(i, j, th);
            this.e = i2;
        }

        @Override // com.liulishuo.filedownloader.message.LargeMessageSnapshot.ErrorMessageSnapshot, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.liulishuo.filedownloader.message.LargeMessageSnapshot.ErrorMessageSnapshot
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

        @Override // com.liulishuo.filedownloader.message.LargeMessageSnapshot.ErrorMessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.e);
        }
    }

    public static class WarnMessageSnapshot extends PendingMessageSnapshot implements MessageSnapshot.b {
        public WarnMessageSnapshot(int i, long j, long j2) {
            super(i, j, j2);
        }

        @Override // com.liulishuo.filedownloader.message.LargeMessageSnapshot.PendingMessageSnapshot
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

    public LargeMessageSnapshot(int i) {
        super(i);
        ((MessageSnapshot) this).b = true;
    }

    public static class CompletedFlowDirectlySnapshot extends CompletedSnapshot implements p7.a {
        public CompletedFlowDirectlySnapshot(int i, boolean z, long j) {
            super(i, z, j);
        }
    }

    public static class WarnFlowDirectlySnapshot extends WarnMessageSnapshot implements p7.a {
        public WarnFlowDirectlySnapshot(int i, long j, long j2) {
            super(i, j, j2);
        }
    }

    public LargeMessageSnapshot(Parcel parcel) {
        super(parcel);
    }

    public int i() {
        if (f() > 2147483647L) {
            return GeneratedMessageLite.UNINITIALIZED_SERIALIZED_SIZE;
        }
        return (int) f();
    }

    public int j() {
        if (g() > 2147483647L) {
            return GeneratedMessageLite.UNINITIALIZED_SERIALIZED_SIZE;
        }
        return (int) g();
    }
}
