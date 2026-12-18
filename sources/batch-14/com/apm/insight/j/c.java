package com.apm.insight.j;

import android.os.Handler;
import android.text.TextUtils;
import com.apm.insight.e;

/* JADX INFO: compiled from: DeviceIdTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c extends a {
    public c(Handler handler) {
        super(handler, 15000L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (e.c().b()) {
            return;
        }
        String strD = e.a().d();
        if (!TextUtils.isEmpty(strD) && !"0".equals(strD)) {
            e.c().a(strD);
            com.apm.insight.a.a("[DeviceIdTask] did is ".concat(String.valueOf(strD)));
        } else {
            a(b());
            com.apm.insight.a.a("[DeviceIdTask] did is null, continue check.");
        }
    }
}
