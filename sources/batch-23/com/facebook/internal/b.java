package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import com.facebook.FacebookException;
import java.lang.reflect.Method;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AttributionIdentifiers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public static final a f = new a(null);
    public static final String g = b.class.getCanonicalName();
    public static b h;
    public String a;
    public long b;
    public String c;
    public String d;
    public boolean e;

    /* JADX INFO: compiled from: AttributionIdentifiers.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final b c(Context context) {
            Object objO;
            try {
                if (!g(context)) {
                    return null;
                }
                j0 j0Var = j0.a;
                boolean zBooleanValue = false;
                Method methodH = j0.H("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", new Class[]{Context.class});
                if (methodH == null || (objO = j0.O(null, methodH, new Object[]{context})) == null) {
                    return null;
                }
                Method methodG = j0.G(objO.getClass(), "getId", new Class[0]);
                Method methodG2 = j0.G(objO.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                if (methodG != null && methodG2 != null) {
                    b bVar = new b();
                    bVar.a = (String) j0.O(objO, methodG, new Object[0]);
                    Boolean bool = (Boolean) j0.O(objO, methodG2, new Object[0]);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    bVar.e = zBooleanValue;
                    return bVar;
                }
                return null;
            } catch (Exception e) {
                j0.d0("android_id", e);
                return null;
            }
        }

        public final b d(Context context) {
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                try {
                    if (context.bindService(intent, cVar, 1)) {
                        C0020b c0020b = new C0020b(cVar.m());
                        b bVar = new b();
                        bVar.a = c0020b.f();
                        bVar.e = c0020b.g();
                        return bVar;
                    }
                } catch (Exception e) {
                    j0.d0("android_id", e);
                    return null;
                } finally {
                    context.unbindService(cVar);
                }
            } catch (SecurityException unused) {
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0065 */
        /* JADX WARN: Code duplicated, block: B:17:0x0067 */
        /* JADX WARN: Code duplicated, block: B:19:0x0076 */
        /* JADX WARN: Code duplicated, block: B:20:0x007d */
        /* JADX WARN: Code duplicated, block: B:64:0x0114 */
        public final b e(Context context) throws Throwable {
            Throwable th;
            Exception e;
            Cursor cursor;
            Uri uri;
            String str;
            Uri uri2;
            wh.p.g(context, "context");
            b bVarB = b(context);
            Cursor cursor2 = null;
            try {
                if (wh.p.b(Looper.myLooper(), Looper.getMainLooper())) {
                    throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");
                }
                b bVar = b.h;
                if (bVar != null && System.currentTimeMillis() - bVar.b < 3600000) {
                    return bVar;
                }
                String[] strArr = {"aid", "androidid", "limit_tracking"};
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                ProviderInfo providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                if (providerInfoResolveContentProvider != null) {
                    k kVar = k.a;
                    String str2 = providerInfoResolveContentProvider.packageName;
                    wh.p.f(str2, "contentProviderInfo.packageName");
                    if (k.a(context, str2)) {
                        uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                        uri = uri2;
                    } else if (providerInfoResolveContentProvider2 != null) {
                        k kVar2 = k.a;
                        str = providerInfoResolveContentProvider2.packageName;
                        wh.p.f(str, "wakizashiProviderInfo.packageName");
                        if (k.a(context, str)) {
                            uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            uri = uri2;
                        } else {
                            uri = null;
                        }
                    } else {
                        uri = null;
                    }
                } else if (providerInfoResolveContentProvider2 != null) {
                    k kVar3 = k.a;
                    str = providerInfoResolveContentProvider2.packageName;
                    wh.p.f(str, "wakizashiProviderInfo.packageName");
                    if (k.a(context, str)) {
                        uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                        uri = uri2;
                    } else {
                        uri = null;
                    }
                } else {
                    uri = null;
                }
                String strF = f(context);
                if (strF != null) {
                    bVarB.d = strF;
                }
                if (uri == null) {
                    return a(bVarB);
                }
                Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                try {
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        int columnIndex = cursorQuery.getColumnIndex("aid");
                        int columnIndex2 = cursorQuery.getColumnIndex("androidid");
                        int columnIndex3 = cursorQuery.getColumnIndex("limit_tracking");
                        bVarB.c = cursorQuery.getString(columnIndex);
                        if (columnIndex2 > 0 && columnIndex3 > 0 && bVarB.h() == null) {
                            bVarB.a = cursorQuery.getString(columnIndex2);
                            bVarB.e = Boolean.parseBoolean(cursorQuery.getString(columnIndex3));
                        }
                        cursorQuery.close();
                        return a(bVarB);
                    }
                    b bVarA = a(bVarB);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return bVarA;
                } catch (Exception e2) {
                    cursor = cursorQuery;
                    e = e2;
                    try {
                        j0 j0Var = j0.a;
                        j0.e0(b.g, wh.p.p("Caught unexpected exception in getAttributionId(): ", e));
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    cursor2 = cursorQuery;
                    th = th3;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                cursor = null;
            } catch (Throwable th4) {
                th = th4;
            }
        }

        public final boolean g(Context context) {
            j0 j0Var = j0.a;
            Method methodH = j0.H("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", new Class[]{Context.class});
            if (methodH == null) {
                return false;
            }
            Object objO = j0.O(null, methodH, new Object[]{context});
            return (objO instanceof Integer) && wh.p.b(objO, 0);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final boolean h(Context context) throws Throwable {
            wh.p.g(context, "context");
            b bVarE = e(context);
            return bVarE != null && bVarE.k();
        }

        public final b a(b bVar) {
            bVar.b = System.currentTimeMillis();
            b.h = bVar;
            return bVar;
        }

        public final b b(Context context) {
            b bVarC = c(context);
            if (bVarC == null) {
                b bVarD = d(context);
                if (bVarD == null) {
                    return new b();
                }
                return bVarD;
            }
            return bVarC;
        }

        public final String f(Context context) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return packageManager.getInstallerPackageName(context.getPackageName());
        }
    }

    /* JADX INFO: renamed from: com.facebook.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AttributionIdentifiers.kt */
    public static final class C0020b implements IInterface {
        public static final a b = new a(null);
        public final IBinder a;

        /* JADX INFO: renamed from: com.facebook.internal.b$b$a */
        /* JADX INFO: compiled from: AttributionIdentifiers.kt */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(wh.i iVar) {
                this();
            }
        }

        public C0020b(IBinder iBinder) {
            wh.p.g(iBinder, "binder");
            this.a = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.a;
        }

        public final String f() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            wh.p.f(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            wh.p.f(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public final boolean g() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            wh.p.f(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            wh.p.f(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z = true;
                parcelObtain.writeInt(1);
                this.a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                if (parcelObtain2.readInt() == 0) {
                    z = false;
                }
                return z;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    /* JADX INFO: compiled from: AttributionIdentifiers.kt */
    public static final class c implements ServiceConnection {
        public final AtomicBoolean a = new AtomicBoolean(false);
        public final BlockingQueue<IBinder> b = new LinkedBlockingDeque();

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        public final IBinder m() throws InterruptedException {
            if (!(!this.a.compareAndSet(true, true))) {
                throw new IllegalStateException("Binder already consumed".toString());
            }
            IBinder iBinderTake = this.b.take();
            wh.p.f(iBinderTake, "queue.take()");
            return iBinderTake;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                try {
                    this.b.put(iBinder);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public final String i() {
        return this.d;
    }

    public final String j() {
        return this.c;
    }

    public final boolean k() {
        return this.e;
    }

    public final String h() {
        if (o1.t.F() && o1.t.k()) {
            return this.a;
        }
        return null;
    }
}
