package com.bytedance.sdk.component.Cc.tV.EO.MY;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.sdk.component.Cc.tV.EO.vCE;
import com.bytedance.sdk.component.utils.Bc;
import com.bytedance.sdk.component.utils.oeT;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class IlO {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Cc.tV.EO.MY.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0016IlO {
        void IlO();

        void IlO(Drawable drawable);

        void IlO(byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(byte[] bArr, vCE vce, InterfaceC0016IlO interfaceC0016IlO) {
        Throwable th;
        FileOutputStream fileOutputStream = null;
        try {
            boolean zBc = vce.Bc();
            File fileIlO = Bc.IlO(vce.IlO(), zBc, zBc ? "P_GIF_MUTIL_CACHE/" : "/P_GIF_CACHE/", "P_U_GIF_FILE");
            FileOutputStream fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(fileIlO);
            try {
                fileOutputStreamFileOutputStreamCtor.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT < 28) {
                    if (interfaceC0016IlO != null) {
                        interfaceC0016IlO.IlO(bArr);
                    }
                    try {
                        fileOutputStreamFileOutputStreamCtor.close();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileIlO));
                if (interfaceC0016IlO != null) {
                    interfaceC0016IlO.IlO(drawableDecodeDrawable);
                }
                try {
                    fileOutputStreamFileOutputStreamCtor.close();
                } catch (Throwable unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                try {
                    oeT.IlO("PAGGifDefaultDecoder", "Gif  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (interfaceC0016IlO != null) {
                        interfaceC0016IlO.IlO();
                    }
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public void IlO(byte[] bArr, vCE vce, InterfaceC0016IlO interfaceC0016IlO) {
        if (Build.VERSION.SDK_INT <= 30) {
            IlO(bArr, interfaceC0016IlO, vce);
        } else {
            IlO(bArr, interfaceC0016IlO);
        }
    }

    public void IlO(byte[] bArr, InterfaceC0016IlO interfaceC0016IlO) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            if (interfaceC0016IlO != null) {
                interfaceC0016IlO.IlO(bArr);
                return;
            }
            return;
        }
        try {
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
            if (interfaceC0016IlO != null) {
                interfaceC0016IlO.IlO(drawableDecodeDrawable);
            }
        } catch (Throwable th) {
            oeT.EO("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0016IlO != null) {
                interfaceC0016IlO.IlO();
            }
        }
    }

    private void IlO(final byte[] bArr, final InterfaceC0016IlO interfaceC0016IlO, final vCE vce) {
        try {
            vce.lEW().submit(new Runnable() { // from class: com.bytedance.sdk.component.Cc.tV.EO.MY.IlO.1
                @Override // java.lang.Runnable
                public void run() {
                    IlO.this.MY(bArr, vce, interfaceC0016IlO);
                }
            });
        } catch (Throwable th) {
            oeT.EO("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0016IlO != null) {
                interfaceC0016IlO.IlO();
            }
        }
    }
}
