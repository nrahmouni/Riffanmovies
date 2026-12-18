package com.liulishuo.filedownloader.message;

import android.os.Parcel;
import android.os.Parcelable;
import t7.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class MessageSnapshot implements p7.b, Parcelable {
    public static final Parcelable.Creator<MessageSnapshot> CREATOR = new a();
    public final int a;
    public boolean b;

    public static class NoFieldException extends IllegalStateException {
        public NoFieldException(String str, MessageSnapshot messageSnapshot) {
            super(f.o("There isn't a field for '%s' in this message %d %d %s", new Object[]{str, Integer.valueOf(messageSnapshot.e()), Byte.valueOf(messageSnapshot.getStatus()), messageSnapshot.getClass().getName()}));
        }
    }

    public static class StartedMessageSnapshot extends MessageSnapshot {
        public StartedMessageSnapshot(int i) {
            super(i);
        }

        public byte getStatus() {
            return (byte) 6;
        }

        public StartedMessageSnapshot(Parcel parcel) {
            super(parcel);
        }
    }

    public class a implements Parcelable.Creator<MessageSnapshot> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public MessageSnapshot[] newArray(int i) {
            return new MessageSnapshot[i];
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0094 */
        /* JADX WARN: Code duplicated, block: B:48:0x0097 */
        /* JADX WARN: Instruction removed from duplicated block: B:48:0x0097, please report this as an issue */
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public MessageSnapshot createFromParcel(Parcel parcel) {
            boolean z;
            MessageSnapshot warnMessageSnapshot;
            MessageSnapshot messageSnapshot;
            if (parcel.readByte() == 1) {
                z = true;
            } else {
                z = false;
            }
            byte b = parcel.readByte();
            if (b != -4) {
                if (b != -3) {
                    if (b != -1) {
                        if (b != 1) {
                            if (b != 2) {
                                if (b != 3) {
                                    if (b != 5) {
                                        if (b != 6) {
                                            messageSnapshot = null;
                                        } else {
                                            warnMessageSnapshot = new StartedMessageSnapshot(parcel);
                                        }
                                        if (messageSnapshot != null) {
                                            messageSnapshot.b = z;
                                            return messageSnapshot;
                                        }
                                        throw new IllegalStateException("Can't restore the snapshot because unknown status: " + ((int) b));
                                    }
                                    if (z) {
                                        warnMessageSnapshot = new LargeMessageSnapshot.RetryMessageSnapshot(parcel);
                                    } else {
                                        warnMessageSnapshot = new SmallMessageSnapshot.RetryMessageSnapshot(parcel);
                                    }
                                } else if (z) {
                                    warnMessageSnapshot = new LargeMessageSnapshot.ProgressMessageSnapshot(parcel);
                                } else {
                                    warnMessageSnapshot = new SmallMessageSnapshot.ProgressMessageSnapshot(parcel);
                                }
                            } else if (z) {
                                warnMessageSnapshot = new LargeMessageSnapshot.ConnectedMessageSnapshot(parcel);
                            } else {
                                warnMessageSnapshot = new SmallMessageSnapshot.ConnectedMessageSnapshot(parcel);
                            }
                        } else if (z) {
                            warnMessageSnapshot = new LargeMessageSnapshot.PendingMessageSnapshot(parcel);
                        } else {
                            warnMessageSnapshot = new SmallMessageSnapshot.PendingMessageSnapshot(parcel);
                        }
                    } else if (z) {
                        warnMessageSnapshot = new LargeMessageSnapshot.ErrorMessageSnapshot(parcel);
                    } else {
                        warnMessageSnapshot = new SmallMessageSnapshot.ErrorMessageSnapshot(parcel);
                    }
                } else if (z) {
                    warnMessageSnapshot = new LargeMessageSnapshot.CompletedSnapshot(parcel);
                } else {
                    warnMessageSnapshot = new SmallMessageSnapshot.CompletedSnapshot(parcel);
                }
            } else if (z) {
                warnMessageSnapshot = new LargeMessageSnapshot.WarnMessageSnapshot(parcel);
            } else {
                warnMessageSnapshot = new SmallMessageSnapshot.WarnMessageSnapshot(parcel);
            }
            messageSnapshot = warnMessageSnapshot;
            if (messageSnapshot != null) {
                messageSnapshot.b = z;
                return messageSnapshot;
            }
            throw new IllegalStateException("Can't restore the snapshot because unknown status: " + ((int) b));
        }
    }

    public interface b {
        MessageSnapshot a();
    }

    public MessageSnapshot(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String c() {
        throw new NoFieldException("getEtag", this);
    }

    public String d() {
        throw new NoFieldException("getFileName", this);
    }

    public int e() {
        return this.a;
    }

    public long f() {
        throw new NoFieldException("getLargeSofarBytes", this);
    }

    public long g() {
        throw new NoFieldException("getLargeTotalBytes", this);
    }

    public int h() {
        throw new NoFieldException("getRetryingTimes", this);
    }

    public int i() {
        throw new NoFieldException("getSmallSofarBytes", this);
    }

    public int j() {
        throw new NoFieldException("getSmallTotalBytes", this);
    }

    public Throwable k() {
        throw new NoFieldException("getThrowable", this);
    }

    public boolean l() {
        return this.b;
    }

    public boolean m() {
        throw new NoFieldException("isResuming", this);
    }

    public boolean n() {
        throw new NoFieldException("isReusedDownloadedFile", this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(getStatus());
        parcel.writeInt(this.a);
    }

    public MessageSnapshot(Parcel parcel) {
        this.a = parcel.readInt();
    }
}
