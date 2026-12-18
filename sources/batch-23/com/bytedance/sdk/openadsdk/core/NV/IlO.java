package com.bytedance.sdk.openadsdk.core.NV;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.core.DmF;
import com.bytedance.sdk.component.Cc.EV;
import com.bytedance.sdk.component.Cc.NV;
import com.bytedance.sdk.component.Cc.zPa;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.component.utils.Bc;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class IlO implements com.bytedance.adsdk.ugeno.IlO {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NV.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0010IlO {
        void IlO(Drawable drawable);
    }

    public static class MY implements zPa {
        private final int EO;
        private final WeakReference<ImageView> IlO;
        private final IlO MY;
        private final int tV;

        public void IlO(int i, String str, Throwable th) {
        }

        public void IlO(EV ev) {
            try {
                final ImageView imageView = this.IlO.get();
                if (imageView == null) {
                    return;
                }
                final Object objMY = ev.MY();
                if (objMY instanceof Drawable) {
                    mmj.IlO(new lEW("load_draw_img") { // from class: com.bytedance.sdk.openadsdk.core.NV.IlO.MY.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Object obj = objMY;
                                if (obj instanceof AnimatedImageDrawable) {
                                    ((AnimatedImageDrawable) obj).start();
                                }
                            }
                            imageView.setImageDrawable((Drawable) objMY);
                        }
                    });
                    return;
                }
                if (!(objMY instanceof byte[])) {
                    if (objMY instanceof Bitmap) {
                        mmj.IlO(new lEW("ug_load_bitmap") { // from class: com.bytedance.sdk.openadsdk.core.NV.IlO.MY.3
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap((Bitmap) objMY);
                            }
                        });
                    }
                } else {
                    if (ev.Cc()) {
                        if (Build.VERSION.SDK_INT <= 30) {
                            this.MY.IlO((byte[]) objMY, imageView);
                            return;
                        } else {
                            this.MY.IlO(imageView, (byte[]) objMY, this.EO, this.tV);
                            return;
                        }
                    }
                    if (this.MY.IlO((byte[]) objMY)) {
                        this.MY.IlO(imageView, (byte[]) objMY, this.EO, this.tV);
                        return;
                    }
                    final Bitmap bitmapIlO = new com.bytedance.sdk.component.Cc.tV.EO.MY.MY(this.EO, this.tV, imageView.getScaleType(), Bitmap.Config.RGB_565, this.EO, this.tV).IlO((byte[]) objMY);
                    if (bitmapIlO != null) {
                        mmj.IlO(new lEW("load_static_img") { // from class: com.bytedance.sdk.openadsdk.core.NV.IlO.MY.2
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap(bitmapIlO);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                oeT.EO("ImageLoaderProvider", th.getMessage());
            }
        }

        public MY(ImageView imageView, IlO ilO, int i, int i2) {
            this.IlO = new WeakReference<>(imageView);
            this.MY = ilO;
            this.EO = i;
            this.tV = i2;
        }
    }

    private void MY(final ImageView imageView, byte[] bArr, int i, int i2) {
        final Bitmap bitmapIlO = new com.bytedance.sdk.component.Cc.tV.EO.MY.MY(i, i2, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i, i2).IlO(bArr);
        if (bitmapIlO != null) {
            mmj.IlO(new lEW("loadStaticImage") { // from class: com.bytedance.sdk.openadsdk.core.NV.IlO.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapIlO);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable MY(byte[] bArr) {
        Throwable th;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        try {
            boolean zEO = com.bytedance.sdk.openadsdk.multipro.MY.EO();
            File fileIlO = Bc.IlO(cl.IlO(), zEO, zEO ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(fileIlO);
            try {
                fileOutputStreamFileOutputStreamCtor.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileIlO));
                    try {
                        fileOutputStreamFileOutputStreamCtor.close();
                    } catch (Throwable unused) {
                    }
                    return drawableDecodeDrawable;
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(cl.IlO().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                try {
                    fileOutputStreamFileOutputStreamCtor.close();
                } catch (Throwable unused2) {
                }
                return bitmapDrawable;
            } catch (Throwable th2) {
                th = th2;
                try {
                    oeT.IlO("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                    return null;
                } finally {
                    if (fileOutputStreamFileOutputStreamCtor != null) {
                        try {
                            fileOutputStreamFileOutputStreamCtor.close();
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStreamFileOutputStreamCtor = null;
        }
    }

    public void IlO(DmF dmF, String str, ImageView imageView, int i, int i2) {
        String strIlO = EO.IlO(str);
        NV nvEO = com.bytedance.sdk.openadsdk.DmF.tV.IlO(strIlO).EO(1);
        IlO(dmF, nvEO, strIlO);
        nvEO.IlO(new MY(imageView, this, i, i2), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final ImageView imageView, byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                final Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
                if (drawableDecodeDrawable != null) {
                    mmj.IlO(new lEW("loadAnimatedDrawable") { // from class: com.bytedance.sdk.openadsdk.core.NV.IlO.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Drawable drawable = drawableDecodeDrawable;
                            if (drawable instanceof AnimatedImageDrawable) {
                                ((AnimatedImageDrawable) drawable).start();
                            }
                            imageView.setImageDrawable(drawableDecodeDrawable);
                        }
                    });
                    return;
                }
                return;
            } catch (IOException e) {
                oeT.EO("ImageLoaderProvider", e.getMessage());
                return;
            }
        }
        MY(imageView, bArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(byte[] bArr, final ImageView imageView) {
        try {
            IlO(bArr, new InterfaceC0010IlO() { // from class: com.bytedance.sdk.openadsdk.core.NV.IlO.3
                @Override // com.bytedance.sdk.openadsdk.core.NV.IlO.InterfaceC0010IlO
                public void IlO(final Drawable drawable) {
                    mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.NV.IlO.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Drawable drawable2 = drawable;
                                if (drawable2 instanceof AnimatedImageDrawable) {
                                    ((AnimatedImageDrawable) drawable2).start();
                                }
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e) {
            oeT.EO("ImageLoaderProvider", e.getMessage());
        }
    }

    private void IlO(final byte[] bArr, final InterfaceC0010IlO interfaceC0010IlO) {
        mmj.MY(new lEW("pag_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.NV.IlO.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawableMY = IlO.this.MY(bArr);
                InterfaceC0010IlO interfaceC0010IlO2 = interfaceC0010IlO;
                if (interfaceC0010IlO2 != null) {
                    interfaceC0010IlO2.IlO(drawableMY);
                }
            }
        });
    }

    public boolean IlO(byte[] bArr) {
        return com.bytedance.sdk.component.utils.EV.IlO(bArr, 0);
    }

    public void MY(DmF dmF, String str, final com.bytedance.adsdk.ugeno.IlO.IlO ilO) {
        NV nvEO = com.bytedance.sdk.openadsdk.DmF.tV.IlO(str).EO(2);
        IlO(dmF, nvEO, str);
        nvEO.IlO(new zPa() { // from class: com.bytedance.sdk.openadsdk.core.NV.IlO.5
            public void IlO(EV ev) {
                if (ev == null) {
                    ilO.IlO(null);
                    return;
                }
                if (ilO != null) {
                    Object objMY = ev.MY();
                    if (objMY instanceof Bitmap) {
                        ilO.IlO((Bitmap) objMY);
                        return;
                    }
                    if (ev.MY() instanceof byte[]) {
                        try {
                            ilO.IlO(BitmapFactory.decodeByteArray((byte[]) ev.MY(), 0, ((byte[]) ev.MY()).length));
                            return;
                        } catch (Throwable unused) {
                        }
                    }
                    ilO.IlO(null);
                }
            }

            public void IlO(int i, String str2, Throwable th) {
                com.bytedance.adsdk.ugeno.IlO.IlO ilO2 = ilO;
                if (ilO2 != null) {
                    ilO2.IlO(null);
                }
            }
        }, 4);
    }

    public void IlO(DmF dmF, String str, com.bytedance.adsdk.ugeno.IlO.IlO ilO) {
        MY(dmF, EO.IlO(str), ilO);
    }

    private void IlO(DmF dmF, @NonNull NV nv, String str) {
        Map mapMY;
        if (dmF == null || (mapMY = dmF.MY()) == null) {
            return;
        }
        Object obj = mapMY.get("image_info");
        if (obj instanceof Map) {
            nv.IlO((String) ((Map) obj).get(str));
        }
        String str2 = (String) mapMY.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        nv.MY(str2);
    }
}
