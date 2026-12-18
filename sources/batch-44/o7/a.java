package o7;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;

/* JADX INFO: compiled from: IFileDownloadIPCCallback.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: o7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IFileDownloadIPCCallback.java */
    public static abstract class AbstractBinderC0013a extends Binder implements a {

        /* JADX INFO: renamed from: o7.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IFileDownloadIPCCallback.java */
        public static class C0014a implements a {
            public static a b;
            public IBinder a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public C0014a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // o7.a
            public void e(MessageSnapshot messageSnapshot) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
                    if (messageSnapshot != null) {
                        parcelObtain.writeInt(1);
                        messageSnapshot.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(1, parcelObtain, null, 1) && AbstractBinderC0013a.g() != null) {
                        AbstractBinderC0013a.g().e(messageSnapshot);
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
                e(parcel.readInt() != 0 ? (MessageSnapshot) MessageSnapshot.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
            return true;
        }

        public static a f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0014a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        public static a g() {
            return C0014a.b;
        }

        public AbstractBinderC0013a() {
            attachInterface(this, "com.liulishuo.filedownloader.i.IFileDownloadIPCCallback");
        }
    }

    void e(MessageSnapshot messageSnapshot) throws RemoteException;
}
