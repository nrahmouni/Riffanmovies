package io.bidmachine.iab.bridge;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.mraid.MraidJsValidator;
import io.bidmachine.iab.mraid.MraidWebView;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface JsBridge {
    @NonNull
    String getJs();

    @NonNull
    MraidJsValidator getJsValidator();

    boolean isHandled(@NonNull String str);

    void runJsCommand(@Nullable MraidWebView mraidWebView, @NonNull String str, @NonNull Map<String, String> map);
}
