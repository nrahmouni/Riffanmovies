package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum BrokenCreativeAlgorithmType implements KeyHolder {
    ColorHistogram("color_histogram"),
    BrightnessVariance("brightness_variance"),
    EdgeDetection("edge_detection");

    public static final Companion Companion = new Companion(null);
    private final String a;

    BrokenCreativeAlgorithmType(String str) {
        this.a = str;
    }

    public static final BrokenCreativeAlgorithmType get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final BrokenCreativeAlgorithmType get(String str) {
            return (BrokenCreativeAlgorithmType) UtilsKt.find(BrokenCreativeAlgorithmType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
