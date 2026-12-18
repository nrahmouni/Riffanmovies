package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import java.util.Collection;
import java.util.Date;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: compiled from: DeviceAuthMethodHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class DeviceAuthMethodHandler extends LoginMethodHandler {
    public static ScheduledThreadPoolExecutor f;
    public final String d;
    public static final b e = new b(null);
    public static final Parcelable.Creator<DeviceAuthMethodHandler> CREATOR = new a();

    /* JADX INFO: compiled from: DeviceAuthMethodHandler.kt */
    public static final class a implements Parcelable.Creator<DeviceAuthMethodHandler> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public DeviceAuthMethodHandler createFromParcel(Parcel parcel) {
            wh.p.g(parcel, "source");
            return new DeviceAuthMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public DeviceAuthMethodHandler[] newArray(int i) {
            return new DeviceAuthMethodHandler[i];
        }
    }

    /* JADX INFO: compiled from: DeviceAuthMethodHandler.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }

        public final synchronized ScheduledThreadPoolExecutor a() {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
            if (DeviceAuthMethodHandler.f == null) {
                DeviceAuthMethodHandler.f = new ScheduledThreadPoolExecutor(1);
            }
            scheduledThreadPoolExecutor = DeviceAuthMethodHandler.f;
            if (scheduledThreadPoolExecutor == null) {
                wh.p.y("backgroundExecutor");
                throw null;
            }
            return scheduledThreadPoolExecutor;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceAuthMethodHandler(LoginClient loginClient) {
        super(loginClient);
        wh.p.g(loginClient, "loginClient");
        this.d = "device_auth";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String f() {
        return this.d;
    }

    public int o(LoginClient.Request request) {
        wh.p.g(request, "request");
        v(request);
        return 1;
    }

    public DeviceAuthDialog r() {
        return new DeviceAuthDialog();
    }

    public void s() {
        d().g(LoginClient.Result.i.a(d().n(), "User canceled log in."));
    }

    public void t(Exception exc) {
        wh.p.g(exc, "ex");
        d().g(LoginClient.Result.b.d(LoginClient.Result.i, d().n(), null, exc.getMessage(), null, 8, null));
    }

    public void u(String str, String str2, String str3, Collection<String> collection, Collection<String> collection2, Collection<String> collection3, AccessTokenSource accessTokenSource, Date date, Date date2, Date date3) {
        wh.p.g(str, "accessToken");
        wh.p.g(str2, "applicationId");
        wh.p.g(str3, "userId");
        d().g(LoginClient.Result.i.e(d().n(), new AccessToken(str, str2, str3, collection, collection2, collection3, accessTokenSource, date, date2, date3, null, 1024, null)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceAuthMethodHandler(Parcel parcel) {
        super(parcel);
        wh.p.g(parcel, "parcel");
        this.d = "device_auth";
    }

    public final void v(LoginClient.Request request) {
        FragmentActivity activity = d().getActivity();
        if (activity != null && !activity.isFinishing()) {
            DeviceAuthDialog deviceAuthDialogR = r();
            deviceAuthDialogR.show(activity.getSupportFragmentManager(), "login_with_facebook");
            deviceAuthDialogR.D(request);
        }
    }
}
