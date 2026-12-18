package io.bidmachine.iab.vast;

import android.os.Bundle;
import androidx.annotation.Nullable;
import io.bidmachine.iab.vast.processor.url.ErrorCodeUrlProcessor;
import io.bidmachine.iab.vast.processor.url.UrlProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class VastUrlProcessorRegistry {
    public static List a = new a();

    public interface OnUrlReadyCallback {
        void onUrlReady(@Nullable String str);
    }

    public class a extends ArrayList {
        public a() {
            add(new ErrorCodeUrlProcessor());
        }
    }

    @Nullable
    public static String processUrl(@Nullable String str, @Nullable Bundle bundle) {
        if (str == null) {
            return null;
        }
        Iterator it = a.iterator();
        while (it.hasNext()) {
            str = ((UrlProcessor) it.next()).prepare(str, bundle);
        }
        return str;
    }

    public static void processUrls(@Nullable List<String> list, @Nullable Bundle bundle, @Nullable OnUrlReadyCallback onUrlReadyCallback) {
        if (list == null || list.isEmpty() || onUrlReadyCallback == null) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            onUrlReadyCallback.onUrlReady(processUrl(it.next(), bundle));
        }
    }

    public static void register(UrlProcessor urlProcessor) {
        a.add(urlProcessor);
    }

    public static void unregister(UrlProcessor urlProcessor) {
        a.remove(urlProcessor);
    }
}
