package io.bidmachine.iab.bridge;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.mraid.MraidLog;
import io.bidmachine.iab.mraid.MraidUtils;
import io.bidmachine.iab.mraid.MraidWebView;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class JsBridgeHandler {
    private static final List a = new CopyOnWriteArrayList();

    private static JsBridge a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (JsBridge jsBridge : a) {
            if (jsBridge.isHandled(str)) {
                return jsBridge;
            }
        }
        return null;
    }

    public static boolean addBridge(@NonNull JsBridge jsBridge) {
        List list = a;
        return !list.contains(jsBridge) && list.add(jsBridge);
    }

    public static void handleJsCommand(@Nullable MraidWebView mraidWebView, @NonNull String str) {
        Map commandUrl;
        MraidLog.d("JsBridgeHandler", "handleJsCommand - %s", new Object[]{str});
        try {
            JsBridge jsBridgeA = a(str);
            if (jsBridgeA == null || (commandUrl = MraidUtils.parseCommandUrl(str, jsBridgeA.getJsValidator())) == null) {
                return;
            }
            String str2 = (String) commandUrl.get("command");
            if (str2 == null) {
                MraidLog.w("JsBridgeHandler", "handleJsCommand not found", new Object[0]);
            } else {
                jsBridgeA.runJsCommand(mraidWebView, str2, commandUrl);
            }
        } catch (Throwable th) {
            MraidLog.e("JsBridgeHandler", th);
        }
    }

    public static boolean isHandled(@Nullable String str) {
        return a(str) != null;
    }

    @NonNull
    public static String obtainJs() {
        StringBuilder sb = new StringBuilder();
        for (JsBridge jsBridge : a) {
            sb.append("<script type='application/javascript'>");
            sb.append(jsBridge.getJs());
            sb.append("</script>");
        }
        return sb.toString();
    }

    public static boolean removeBridge(@NonNull JsBridge jsBridge) {
        List list = a;
        return list.contains(jsBridge) && list.remove(jsBridge);
    }
}
