package io.bidmachine.iab.mraid;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface MraidJsValidator {
    boolean checkParamsForCommand(@NonNull String str, @NonNull Map<String, String> map);

    boolean isValidCommand(@Nullable String str);

    @NonNull
    String removePrefix(@NonNull String str);
}
