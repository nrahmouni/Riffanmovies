package com.mgs.carparking.server;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.mgs.carparking.app.AppApplication;
import da.c;
import da.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class NetBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            int iA = v.a(context);
            if (AppApplication.port > 0 && iA > 0) {
                c.g(iA);
            }
        }
    }
}
