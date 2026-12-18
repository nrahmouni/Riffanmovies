package com.bytedance.sdk.openadsdk.oeT;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface tV {
    Map<String, String> Bc();

    String Cc();

    String EO();

    HandlerThread IlO(String str, int i);

    ExecutorService IlO();

    JSONObject IlO(JSONObject jSONObject);

    Context MY();

    Handler tV();

    JSONObject vCE();
}
