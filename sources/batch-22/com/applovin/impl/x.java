package com.applovin.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import androidx.constraintlayout.core.widgets.Optimizer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class x {
    private static x e;
    private static final Object f = new Object();
    private final Bundle a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f103b;
    private final boolean c;
    private final String d;

    public static x a(Context context) {
        x xVar;
        synchronized (f) {
            if (e == null) {
                e = new x(context);
            }
            xVar = e;
        }
        return xVar;
    }

    private x(Context context) throws Throwable {
        Throwable th;
        Bundle bundle;
        PackageManager.NameNotFoundException e2;
        Throwable th2;
        int iIntValue;
        String str = null;
        str = null;
        try {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), Optimizer.OPTIMIZATION_GRAPH_WRAP);
                bundle = applicationInfo.metaData;
                try {
                    String str2 = applicationInfo.processName;
                    this.a = bundle;
                    this.d = str2;
                } catch (PackageManager.NameNotFoundException e3) {
                    e2 = e3;
                    com.applovin.impl.sdk.o.c("AndroidManifest", "Failed to get meta data.", e2);
                    this.a = bundle;
                    this.d = null;
                }
            } catch (Throwable th3) {
                th = th3;
                this.a = bundle;
                this.d = str;
                throw th;
            }
        } catch (PackageManager.NameNotFoundException e4) {
            e2 = e4;
            bundle = null;
        } catch (Throwable th4) {
            th = th4;
            bundle = null;
            this.a = bundle;
            this.d = str;
            throw th;
        }
        str = null;
        boolean z = false;
        try {
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser("AndroidManifest.xml");
            int eventType = xmlResourceParserOpenXmlResourceParser.getEventType();
            iIntValue = 0;
            boolean zBooleanValue = false;
            do {
                try {
                    if (2 == eventType && xmlResourceParserOpenXmlResourceParser.getName().equals("application")) {
                        for (int i = 0; i < xmlResourceParserOpenXmlResourceParser.getAttributeCount(); i++) {
                            String attributeName = xmlResourceParserOpenXmlResourceParser.getAttributeName(i);
                            String attributeValue = xmlResourceParserOpenXmlResourceParser.getAttributeValue(i);
                            if (attributeName.equals("networkSecurityConfig")) {
                                iIntValue = Integer.valueOf(attributeValue.substring(1)).intValue();
                            } else if (attributeName.equals("usesCleartextTraffic")) {
                                zBooleanValue = Boolean.valueOf(attributeValue).booleanValue();
                            }
                        }
                    }
                    eventType = xmlResourceParserOpenXmlResourceParser.next();
                } catch (Throwable th5) {
                    th2 = th5;
                    z = zBooleanValue;
                    try {
                        com.applovin.impl.sdk.o.c("AndroidManifest", "Failed to parse AndroidManifest.xml.", th2);
                        return;
                    } finally {
                        this.f103b = iIntValue;
                        this.c = z;
                    }
                }
            } while (eventType != 1);
            this.f103b = iIntValue;
            this.c = zBooleanValue;
        } catch (Throwable th6) {
            th2 = th6;
            iIntValue = 0;
        }
    }

    public boolean a(String str) {
        Bundle bundle = this.a;
        if (bundle != null) {
            return bundle.containsKey(str);
        }
        return false;
    }

    public boolean a(String str, boolean z) {
        Bundle bundle = this.a;
        return bundle != null ? bundle.getBoolean(str, z) : z;
    }

    public String a() {
        return this.d;
    }
}
