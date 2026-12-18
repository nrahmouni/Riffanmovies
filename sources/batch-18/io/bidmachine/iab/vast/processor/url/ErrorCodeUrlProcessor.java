package io.bidmachine.iab.vast.processor.url;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.bidmachine.iab.vast.VastLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ErrorCodeUrlProcessor implements UrlProcessor {
    @Nullable
    public String prepare(@Nullable String str, @Nullable Bundle bundle) {
        int i;
        if (!TextUtils.isEmpty(str) && bundle != null && bundle.containsKey("params_error_code") && (i = bundle.getInt("params_error_code", -1)) > -1) {
            VastLog.d("VastAdUrlProcessor", "Before prepare url: %s", new Object[]{str});
            if (str.contains("[ERRORCODE]")) {
                str = str.replace("[ERRORCODE]", String.valueOf(i));
            }
            if (str.contains("%5BERRORCODE%5D")) {
                str = str.replace("%5BERRORCODE%5D", String.valueOf(i));
            }
            VastLog.d("VastAdUrlProcessor", "After prepare url: %s", new Object[]{str});
        }
        return str;
    }
}
