package io.bidmachine.media3.exoplayer.image;

import android.graphics.Bitmap;
import io.bidmachine.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@UnstableApi
public interface ImageOutput {
    public static final ImageOutput NO_OP = new a();

    public class a implements ImageOutput {
        @Override // io.bidmachine.media3.exoplayer.image.ImageOutput
        public void onDisabled() {
        }

        @Override // io.bidmachine.media3.exoplayer.image.ImageOutput
        public void onImageAvailable(long j2, Bitmap bitmap) {
        }
    }

    void onDisabled();

    void onImageAvailable(long j2, Bitmap bitmap);
}
