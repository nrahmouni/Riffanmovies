package io.bidmachine.nativead.view;

import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class NativeAdContainerBridge {
    public static void configureContainer(@NonNull NativeAdContainer nativeAdContainer, @NonNull ViewGroup viewGroup) {
        nativeAdContainer.configureContainer(viewGroup);
    }

    public static void deConfigureContainer(@NonNull NativeAdContainer nativeAdContainer) {
        nativeAdContainer.deConfigureContainer();
    }
}
