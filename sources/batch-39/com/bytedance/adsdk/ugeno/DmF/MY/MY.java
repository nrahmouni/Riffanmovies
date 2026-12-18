package com.bytedance.adsdk.ugeno.DmF.MY;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.MY.EO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MY extends com.bytedance.adsdk.ugeno.MY.IlO<com.bytedance.adsdk.ugeno.DmF.MY.IlO> {
    private com.bytedance.adsdk.ugeno.DmF.MY.IlO eeU;

    public static class IlO extends com.bytedance.adsdk.ugeno.MY.IlO.IlO {
        public int tl;

        private int MY(String str) {
            str.hashCode();
            switch (str) {
                case "bottom":
                    return 80;
                case "center":
                    return 17;
                case "center_vertical":
                    return 16;
                case "top":
                    return 48;
                case "left":
                    return 3;
                case "right":
                    return 5;
                case "center_horizontal":
                    return 1;
                default:
                    return -1;
            }
        }

        public void IlO(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.IlO(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.tl = IlO(str2);
            }
        }

        /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
        public FrameLayout.LayoutParams IlO() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).IlO, (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).MY);
            layoutParams.leftMargin = (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).vCE;
            layoutParams.rightMargin = (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).Bc;
            layoutParams.topMargin = (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).lEW;
            layoutParams.bottomMargin = (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).DmF;
            layoutParams.gravity = this.tl;
            return layoutParams;
        }

        public IlO(com.bytedance.adsdk.ugeno.MY.IlO ilO) {
            super(ilO);
            this.tl = -1;
        }

        private int IlO(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 0) {
                return -1;
            }
            int iMY = 0;
            for (String str2 : strArrSplit) {
                iMY |= MY(str2);
            }
            return iMY;
        }
    }

    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ugeno.DmF.MY.IlO IlO() {
        com.bytedance.adsdk.ugeno.DmF.MY.IlO ilO = new com.bytedance.adsdk.ugeno.DmF.MY.IlO(((EO) this).MY);
        this.eeU = ilO;
        ilO.IlO(this);
        return this.eeU;
    }

    public void MY() {
        this.eeU.setEventMap(((EO) this).OW);
        super.MY();
    }

    public com.bytedance.adsdk.ugeno.MY.IlO.IlO NV() {
        return new IlO(this);
    }

    public MY(Context context) {
        super(context);
    }
}
