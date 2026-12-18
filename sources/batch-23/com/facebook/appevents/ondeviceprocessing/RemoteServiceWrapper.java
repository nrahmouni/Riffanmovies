package com.facebook.appevents.ondeviceprocessing;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.j0;
import com.facebook.internal.k;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import jh.s;
import o1.t;
import w1.g;
import wh.p;
import y1.d;

/* JADX INFO: compiled from: RemoteServiceWrapper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class RemoteServiceWrapper {
    public static final RemoteServiceWrapper a = new RemoteServiceWrapper();
    public static final String b = RemoteServiceWrapper.class.getSimpleName();
    public static Boolean c;

    /* JADX INFO: compiled from: RemoteServiceWrapper.kt */
    public enum EventType {
        MOBILE_APP_INSTALL("MOBILE_APP_INSTALL"),
        CUSTOM_APP_EVENTS("CUSTOM_APP_EVENTS");

        private final String eventType;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EventType[] valuesCustom() {
            EventType[] eventTypeArrValuesCustom = values();
            return (EventType[]) Arrays.copyOf(eventTypeArrValuesCustom, eventTypeArrValuesCustom.length);
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.eventType;
        }

        EventType(String str) {
            this.eventType = str;
        }
    }

    /* JADX INFO: compiled from: RemoteServiceWrapper.kt */
    public enum ServiceResult {
        OPERATION_SUCCESS,
        SERVICE_NOT_AVAILABLE,
        SERVICE_ERROR;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static ServiceResult[] valuesCustom() {
            ServiceResult[] serviceResultArrValuesCustom = values();
            return (ServiceResult[]) Arrays.copyOf(serviceResultArrValuesCustom, serviceResultArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: RemoteServiceWrapper.kt */
    public static final class a implements ServiceConnection {
        public final CountDownLatch a = new CountDownLatch(1);
        public IBinder b;

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            p.g(componentName, "name");
        }

        public final IBinder m() throws InterruptedException {
            this.a.await(5L, TimeUnit.SECONDS);
            return this.b;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            p.g(componentName, "name");
            this.a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            p.g(componentName, "name");
            p.g(iBinder, "serviceBinder");
            this.b = iBinder;
            this.a.countDown();
        }
    }

    public static final boolean b() {
        if (g2.a.d(RemoteServiceWrapper.class)) {
            return false;
        }
        try {
            if (c == null) {
                c = Boolean.valueOf(a.a(t.l()) != null);
            }
            Boolean bool = c;
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (Throwable th) {
            g2.a.b(th, RemoteServiceWrapper.class);
            return false;
        }
    }

    public static final ServiceResult c(String str, List<AppEvent> list) {
        if (g2.a.d(RemoteServiceWrapper.class)) {
            return null;
        }
        try {
            p.g(str, "applicationId");
            p.g(list, "appEvents");
            return a.d(EventType.CUSTOM_APP_EVENTS, str, list);
        } catch (Throwable th) {
            g2.a.b(th, RemoteServiceWrapper.class);
            return null;
        }
    }

    public static final ServiceResult e(String str) {
        if (g2.a.d(RemoteServiceWrapper.class)) {
            return null;
        }
        try {
            p.g(str, "applicationId");
            return a.d(EventType.MOBILE_APP_INSTALL, str, s.h());
        } catch (Throwable th) {
            g2.a.b(th, RemoteServiceWrapper.class);
            return null;
        }
    }

    public final Intent a(Context context) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                Intent intent = new Intent("ReceiverService");
                intent.setPackage("com.facebook.katana");
                if (packageManager.resolveService(intent, 0) != null && k.a(context, "com.facebook.katana")) {
                    return intent;
                }
                Intent intent2 = new Intent("ReceiverService");
                intent2.setPackage("com.facebook.wakizashi");
                if (packageManager.resolveService(intent2, 0) != null && k.a(context, "com.facebook.wakizashi")) {
                    return intent2;
                }
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final ServiceResult d(EventType eventType, String str, List<AppEvent> list) {
        ServiceResult serviceResult;
        String str2;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            ServiceResult serviceResult2 = ServiceResult.SERVICE_NOT_AVAILABLE;
            g.b();
            Context contextL = t.l();
            Intent intentA = a(contextL);
            if (intentA == null) {
                return serviceResult2;
            }
            a aVar = new a();
            try {
                if (!contextL.bindService(intentA, aVar, 1)) {
                    return ServiceResult.SERVICE_ERROR;
                }
                try {
                    IBinder iBinderM = aVar.m();
                    if (iBinderM != null) {
                        l2.a aVarF = l2.a.a.f(iBinderM);
                        Bundle bundleA = d.a(eventType, str, list);
                        if (bundleA != null) {
                            aVarF.h(bundleA);
                            j0 j0Var = j0.a;
                            j0.e0(b, p.p("Successfully sent events to the remote service: ", bundleA));
                        }
                        serviceResult2 = ServiceResult.OPERATION_SUCCESS;
                    }
                    return serviceResult2;
                } catch (RemoteException e) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    j0 j0Var2 = j0.a;
                    str2 = b;
                    j0.d0(str2, e);
                    contextL.unbindService(aVar);
                    j0.e0(str2, "Unbound from the remote service");
                    return serviceResult;
                } catch (InterruptedException e2) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    j0 j0Var3 = j0.a;
                    str2 = b;
                    j0.d0(str2, e2);
                    contextL.unbindService(aVar);
                    j0.e0(str2, "Unbound from the remote service");
                    return serviceResult;
                }
            } finally {
                contextL.unbindService(aVar);
                j0 j0Var4 = j0.a;
                j0.e0(b, "Unbound from the remote service");
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }
}
