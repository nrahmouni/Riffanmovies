package com.facebook.login;

import android.content.DialogInterface;
import java.util.Date;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g implements DialogInterface.OnClickListener {
    public final /* synthetic */ DeviceAuthDialog a;
    public final /* synthetic */ String b;
    public final /* synthetic */ DeviceAuthDialog.b c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Date e;
    public final /* synthetic */ Date f;

    public /* synthetic */ g(DeviceAuthDialog deviceAuthDialog, String str, DeviceAuthDialog.b bVar, String str2, Date date, Date date2) {
        this.a = deviceAuthDialog;
        this.b = str;
        this.c = bVar;
        this.d = str2;
        this.e = date;
        this.f = date2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        DeviceAuthDialog.f(this.a, this.b, this.c, this.d, this.e, this.f, dialogInterface, i);
    }
}
