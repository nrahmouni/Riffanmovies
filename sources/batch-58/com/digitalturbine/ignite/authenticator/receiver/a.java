package com.digitalturbine.ignite.authenticator.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import h0.d;
import j0.h;
import o0.b;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a extends BroadcastReceiver {
    public b a;
    public boolean b = false;

    public a(b bVar) {
        this.a = bVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        b bVar;
        if ("com.dt.ignite.service.action.PROPERTY_CHANGED".equals(intent.getAction())) {
            p0.b.a("%s : broadcast received", new Object[]{"PropertyChangeReceiver"});
            String stringExtra = intent.getStringExtra("PROPERTIES_CHANGED");
            if (stringExtra != null && (bVar = this.a) != null) {
                d dVar = (d) bVar;
                try {
                    JSONArray jSONArray = new JSONArray(stringExtra);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        if ("DTID".equalsIgnoreCase(jSONArray.getString(i))) {
                            p0.b.a("%s : onPropertiesChanged", new Object[]{"OneDTPropertyWatchdog"});
                            if (dVar.c.c()) {
                                p0.b.a("%s : onPropertiesChanged: will reconnect", new Object[]{"OneDTPropertyWatchdog"});
                                h hVar = dVar.d;
                                if (hVar != null) {
                                    p0.b.a("%s : one dt refresh required", new Object[]{"OneDTAuthenticator"});
                                    hVar.k.set(true);
                                }
                                dVar.c.l();
                                return;
                            }
                            h hVar2 = dVar.d;
                            if (hVar2 != null) {
                                hVar2.m();
                                return;
                            }
                            return;
                        }
                    }
                } catch (JSONException e) {
                    l0.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_BROADCAST_ERROR, e);
                }
            }
        }
    }
}
