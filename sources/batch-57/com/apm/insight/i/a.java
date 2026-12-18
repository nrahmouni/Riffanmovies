package com.apm.insight.i;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: compiled from: DeviceUuidFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile UUID f113a = null;
    private static String b = "";

    public static synchronized String a(Context context) {
        if (TextUtils.isEmpty(b)) {
            new a(context);
            UUID uuid = f113a;
            if (uuid != null) {
                b = uuid.toString();
            }
        }
        return b;
    }

    /*  JADX ERROR: hn6rpj in pass: RegionMakerVisitor
        ny4cht.hn6rpj: Can't find top splitter block for handler:B:25:0x003f
        	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
        	at eate3n.y3duut.w88duj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:24)
        	at r4kx2u.w888ba.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:68)
        	at r4kx2u.w888ba.vk34n7(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:10)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:41)
        */
    @android.annotation.SuppressLint({"MissingPermission", "HardwareIds"})
    private a(android.content.Context r4) {
        /*
            r3 = this;
            r3.<init>()
            java.util.UUID r0 = com.apm.insight.i.a.f113a
            if (r0 != 0) goto L51
            java.lang.Class<com.apm.insight.i.a> r0 = com.apm.insight.i.a.class
            monitor-enter(r0)
            java.util.UUID r1 = com.apm.insight.i.a.f113a     // Catch: java.lang.Throwable -> L4e
            if (r1 != 0) goto L4c
            com.apm.insight.runtime.o r1 = com.apm.insight.runtime.o.a()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r1 = r1.c()     // Catch: java.lang.Throwable -> L4e
            if (r1 == 0) goto L1f
            java.util.UUID r4 = java.util.UUID.fromString(r1)     // Catch: java.lang.Throwable -> L4e
            com.apm.insight.i.a.f113a = r4     // Catch: java.lang.Throwable -> L4e
            goto L4c
        L1f:
            r1 = 0
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = "android_id"
            java.lang.String r1 = android.provider.Settings.Secure.getString(r4, r2)     // Catch: java.lang.Throwable -> L2a
        L2a:
            if (r1 == 0) goto L39
            java.lang.String r4 = "utf8"
            byte[] r4 = r1.getBytes(r4)     // Catch: java.lang.Throwable -> L3f
            java.util.UUID r4 = java.util.UUID.nameUUIDFromBytes(r4)     // Catch: java.lang.Throwable -> L3f
            com.apm.insight.i.a.f113a = r4     // Catch: java.lang.Throwable -> L3f
            goto L3f
        L39:
            java.util.UUID r4 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L3f
            com.apm.insight.i.a.f113a = r4     // Catch: java.lang.Throwable -> L3f
        L3f:
            com.apm.insight.runtime.o r4 = com.apm.insight.runtime.o.a()     // Catch: java.lang.Throwable -> L4c
            java.util.UUID r1 = com.apm.insight.i.a.f113a     // Catch: java.lang.Throwable -> L4c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L4c
            r4.b(r1)     // Catch: java.lang.Throwable -> L4c
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4e
            return
        L4e:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4e
            throw r4
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.i.a.<init>(android.content.Context):void");
    }
}
