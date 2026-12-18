package io.bidmachine.rendering.internal.detector.brokencreative.algorithm;

import android.graphics.Bitmap;
import android.graphics.Color;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmParams;
import io.bidmachine.util.Utils;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class a {
    private final BrokenCreativeAlgorithmParams a;

    public a(BrokenCreativeAlgorithmParams brokenCreativeAlgorithmParams) {
        p.g(brokenCreativeAlgorithmParams, "algorithmParams");
        this.a = brokenCreativeAlgorithmParams;
    }

    public final BrokenCreativeAlgorithmParams a() {
        return this.a;
    }

    public abstract Boolean a(Bitmap bitmap);

    public final Boolean b(Bitmap bitmap) {
        p.g(bitmap, "image");
        try {
            return a(bitmap);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final float a(int i) {
        return (Utils.redToRatio(i) * 0.299f) + (Utils.greenToRatio(i) * 0.587f) + (Utils.blueToRatio(i) * 0.114f);
    }

    public final int b(int i) {
        return (int) ((Color.red(i) * 0.299f) + (Color.green(i) * 0.587f) + (Color.blue(i) * 0.114f));
    }

    public final int a(Bitmap bitmap, int i, int i2) {
        p.g(bitmap, "<this>");
        return b(bitmap.getPixel(i, i2));
    }

    public final void a(Float f, Boolean bool) {
        if (o.b()) {
            o.b("BrokenCreativeDetector", this.a.getType().name() + " result - " + f + " (isBroken - " + bool + ')', new Object[0]);
        }
    }
}
