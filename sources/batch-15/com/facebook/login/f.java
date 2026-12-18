package com.facebook.login;

import com.facebook.GraphRequest;
import java.util.Date;
import o1.z;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class f implements GraphRequest.b {
    public final /* synthetic */ DeviceAuthDialog a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Date c;
    public final /* synthetic */ Date d;

    public /* synthetic */ f(DeviceAuthDialog deviceAuthDialog, String str, Date date, Date date2) {
        this.a = deviceAuthDialog;
        this.b = str;
        this.c = date;
        this.d = date2;
    }

    public final void a(z zVar) {
        DeviceAuthDialog.c(this.a, this.b, this.c, this.d, zVar);
    }
}
