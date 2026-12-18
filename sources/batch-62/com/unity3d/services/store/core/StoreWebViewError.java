package com.unity3d.services.store.core;

import com.unity3d.services.core.webview.WebViewEventCategory;
import java.util.Arrays;
import wb.l;
import wh.p;

/* JADX INFO: compiled from: StoreWebViewError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class StoreWebViewError extends l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreWebViewError(Enum<?> r2, String str, Object... objArr) {
        super(r2, str, Arrays.copyOf(objArr, objArr.length));
        p.g(objArr, "errorArguments");
    }

    public String getDomain() {
        return WebViewEventCategory.STORE.name();
    }
}
