package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class cl {

    public interface IlO {
        void IlO();

        void IlO(com.bytedance.sdk.openadsdk.cL.IlO.EO eo);
    }

    public static void IlO(com.bytedance.sdk.openadsdk.cL.vCE vce, int i, int i2, IlO ilO, String str) {
        IlO(vce, i, i2, ilO, str, 0);
    }

    public static void IlO(com.bytedance.sdk.openadsdk.cL.vCE vce, int i, int i2, final IlO ilO, String str, int i3) {
        Objects.toString(vce);
        com.bytedance.sdk.openadsdk.cL.Bc.IlO().EO().IlO(vce, new com.bytedance.sdk.openadsdk.cL.IlO.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.utils.cl.1
            public void IlO(String str2, com.bytedance.sdk.openadsdk.cL.IlO.EO eo) {
                IlO ilO2;
                if (eo.Cc() && (ilO2 = ilO) != null) {
                    ilO2.IlO(eo);
                    return;
                }
                IlO ilO3 = ilO;
                if (ilO3 != null) {
                    ilO3.IlO();
                }
            }

            public void IlO(int i4, String str2, Throwable th) {
                IlO ilO2 = ilO;
                if (ilO2 != null) {
                    ilO2.IlO();
                }
            }
        }, i, i2, ImageView.ScaleType.CENTER_INSIDE, str, i3, null);
    }

    public static Drawable IlO(byte[] bArr, int i) {
        if (bArr != null && bArr.length > 0) {
            try {
                return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            } catch (Throwable unused) {
                return new ColorDrawable(0);
            }
        }
        return new ColorDrawable(0);
    }
}
