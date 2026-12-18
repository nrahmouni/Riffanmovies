package com.fyber.inneractive.sdk.mraid;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.I;
import com.fyber.inneractive.sdk.web.k0;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h extends AbstractC0007e {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.inneractive");
        p0.startActivity(p1);
    }

    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0007e
    public final String c() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0008f
    public final void a() {
        I i = this.c;
        Map map = this.b;
        Context contextA = com.fyber.inneractive.sdk.util.o.a(((com.fyber.inneractive.sdk.web.i) i).b);
        try {
            HashMap mapA = I.a(map);
            Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.item/event");
            for (String str : mapA.keySet()) {
                Object obj = mapA.get(str);
                if (obj instanceof Long) {
                    type.putExtra(str, ((Long) obj).longValue());
                } else if (obj instanceof Integer) {
                    type.putExtra(str, ((Integer) obj).intValue());
                } else {
                    type.putExtra(str, (String) obj);
                }
            }
            if (!(contextA instanceof Activity)) {
                type.setFlags(268435456);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(contextA, type);
            k0 k0Var = ((com.fyber.inneractive.sdk.web.i) i).g;
            if (k0Var != null) {
                ((com.fyber.inneractive.sdk.web.B) k0Var).d();
            }
        } catch (ActivityNotFoundException unused) {
            IAlog.a("There is no calendar app installed!", new Object[0]);
            i.a(k.CREATE_CALENDAR_EVENT, "Action is unsupported on this device - no calendar app installed");
        } catch (IllegalArgumentException e) {
            IAlog.a("invalid parameters for create calendar ", e.getMessage());
            i.a(k.CREATE_CALENDAR_EVENT, e.getMessage());
        } catch (Exception unused2) {
            IAlog.a("Failed to create calendar event.", new Object[0]);
            i.a(k.CREATE_CALENDAR_EVENT, "could not create calendar event");
        }
    }

    public h(LinkedHashMap linkedHashMap, I i, g0 g0Var) {
        super(linkedHashMap, i, g0Var);
    }
}
