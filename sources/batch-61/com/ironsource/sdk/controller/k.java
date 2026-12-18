package com.ironsource.sdk.controller;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface k {

    public static final class a implements com.ironsource.g {
        public Intent a() {
            return new Intent("android.intent.action.VIEW");
        }
    }

    public static final class b implements com.ironsource.h {
        public Intent a(Context context) {
            wh.p.g(context, "context");
            return new Intent(context, (Class<?>) OpenUrlActivity.class);
        }
    }
}
