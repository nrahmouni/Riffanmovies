package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsServiceConnection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o3 extends CustomTabsServiceConnection {
    public final /* synthetic */ q3 a;

    public o3(q3 q3Var) {
        this.a = q3Var;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        wh.p.g(componentName, "name");
        this.a.a = null;
    }

    public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
        CustomTabsIntent.Builder builder;
        wh.p.g(componentName, "name");
        wh.p.g(customTabsClient, "client");
        q3 q3Var = this.a;
        q3Var.a = customTabsClient;
        h2 h2Var = q3Var.c;
        if (h2Var != null) {
            Uri uri = Uri.parse(h2Var.a);
            wh.p.f(uri, "parse(...)");
            g2 g2Var = h2Var.b;
            if (g2Var != null) {
                try {
                    builder = h2Var.a(g2Var);
                } catch (Error unused) {
                    q3 q3Var2 = h2Var.g;
                    CustomTabsClient customTabsClient2 = q3Var2.a;
                    builder = new CustomTabsIntent.Builder(customTabsClient2 != null ? customTabsClient2.newSession(new p3(q3Var2)) : null);
                    builder.setUrlBarHidingEnabled(true);
                }
            } else {
                q3 q3Var3 = h2Var.g;
                CustomTabsClient customTabsClient3 = q3Var3.a;
                builder = new CustomTabsIntent.Builder(customTabsClient3 != null ? customTabsClient3.newSession(new p3(q3Var3)) : null);
                builder.setUrlBarHidingEnabled(true);
            }
            Context context = h2Var.h;
            CustomTabsIntent customTabsIntentBuild = builder.build();
            wh.p.f(customTabsIntentBuild, "build(...)");
            n3.a(context, customTabsIntentBuild, uri, h2Var.c, h2Var.e, h2Var.d, h2Var.f);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        q3 q3Var = this.a;
        q3Var.a = null;
        h2 h2Var = q3Var.c;
        if (h2Var != null) {
            t6 t6Var = h2Var.e;
            if (t6Var != null) {
                t6Var.g = "IN_NATIVE";
            }
            c2 c2Var = h2Var.c;
            if (c2Var != null) {
                c2Var.a(h6.LPBrowserOpenFailed, t6Var, (Integer) 8009);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        wh.p.g(componentName, "name");
        this.a.a = null;
    }
}
