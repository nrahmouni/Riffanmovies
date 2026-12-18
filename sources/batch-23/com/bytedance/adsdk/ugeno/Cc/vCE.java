package com.bytedance.adsdk.ugeno.Cc;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class vCE extends com.bytedance.adsdk.ugeno.MY.IlO<Cc> {
    private int Aw;
    private int BES;
    private int La;
    private int eeU;
    private int uF;

    public static class IlO extends com.bytedance.adsdk.ugeno.MY.IlO.IlO {
        public float OOq;
        public int YA;
        public int dY;
        public int lMM;
        public int nvX;
        public int oc;
        public int tl;
        public float vSq;
        public float wPn;

        private float MY(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        public void IlO(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.IlO(context, str, str2);
            str.hashCode();
            switch (str) {
                case "flexBasisPercent":
                    this.vSq = tV(str2);
                    break;
                case "order":
                    this.tl = IlO(str2);
                    break;
                case "flexShrink":
                    this.wPn = EO(str2);
                    break;
                case "flexGrow":
                    this.OOq = MY(str2);
                    break;
                case "alignSelf":
                    this.oc = Cc(str2);
                    break;
            }
        }

        /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
        public Cc.IlO IlO() {
            Cc.IlO ilO = new Cc.IlO((int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).IlO, (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).MY);
            ((ViewGroup.MarginLayoutParams) ilO).leftMargin = (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).vCE;
            ((ViewGroup.MarginLayoutParams) ilO).rightMargin = (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).Bc;
            ((ViewGroup.MarginLayoutParams) ilO).topMargin = (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).lEW;
            ((ViewGroup.MarginLayoutParams) ilO).bottomMargin = (int) ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).DmF;
            ilO.EO(this.tl);
            ilO.tV(this.oc);
            ilO.IlO(this.OOq);
            ilO.MY(this.wPn);
            ilO.EO(this.vSq);
            return ilO;
        }

        public String toString() {
            return "LayoutParams{mWidth=" + ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).IlO + ", mHeight=" + ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).MY + ", mMargin=" + ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).Cc + ", mMarginLeft=" + ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).vCE + ", mMarginRight=" + ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).Bc + ", mMarginTop=" + ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).lEW + ", mMarginBottom=" + ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).DmF + ", mParams=" + ((com.bytedance.adsdk.ugeno.MY.IlO.IlO) this).kBB + ", mOrder=" + this.tl + ", mFlexGrow=" + this.OOq + ", mFlexShrink=" + this.wPn + ", mAlignSelf=" + this.oc + ", mFlexBasisPercent=" + this.vSq + ", mMinWidth=" + this.dY + ", mMinHeight=" + this.lMM + ", mMaxWidth=" + this.nvX + ", mMaxHeight=" + this.YA + "} " + super.toString();
        }

        public IlO(com.bytedance.adsdk.ugeno.MY.IlO ilO) {
            super(ilO);
            this.tl = 1;
            this.OOq = 0.0f;
            this.wPn = 0.0f;
            this.oc = -1;
            this.vSq = -1.0f;
            this.dY = -1;
            this.lMM = -1;
            this.nvX = 16777215;
            this.YA = 16777215;
        }

        private int Cc(String str) {
            str.hashCode();
            switch (str) {
                case "stretch":
                    return 4;
                case "baseline":
                    return 3;
                case "center":
                    return 2;
                case "flex_start":
                    return 0;
                case "flex_end":
                    return 1;
                default:
                    return -1;
            }
        }

        private float EO(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        private float tV(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return -1.0f;
            }
        }

        private int IlO(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
    }

    public com.bytedance.adsdk.ugeno.MY.IlO.IlO NV() {
        return new IlO(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003f */
    private int NV(String str) {
        byte b;
        switch (str) {
            case "stretch":
                b = 4;
                break;
            case "baseline":
                b = 3;
                break;
            case "center":
                b = 2;
                break;
            case "flex_start":
                b = 0;
                break;
            case "flex_end":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            return 0;
        }
        if (b == 1) {
            return 1;
        }
        if (b != 2) {
            return b != 3 ? 4 : 3;
        }
        return 2;
    }

    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public Cc IlO() {
        Cc cc = new Cc(((com.bytedance.adsdk.ugeno.MY.EO) this).MY);
        cc.IlO(this);
        return cc;
    }

    public void IlO(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.IlO(str, str2);
        str.hashCode();
        switch (str) {
            case "alignItems":
                this.Aw = NV(str2);
                break;
            case "flexDirection":
                this.eeU = Bc(str2);
                break;
            case "alignContent":
                this.uF = EV(str2);
                break;
            case "flexWrap":
                this.BES = lEW(str2);
                break;
            case "justifyContent":
                this.La = DmF(str2);
                break;
        }
    }

    public vCE(Context context) {
        super(context);
    }

    private int DmF(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 2;
            case "space_around":
                return 4;
            case "space_between":
                return 3;
            case "flex_end":
                return 1;
            default:
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x004a */
    private int EV(String str) {
        byte b;
        switch (str) {
            case "stretch":
                b = 5;
                break;
            case "center":
                b = 2;
                break;
            case "space_around":
                b = 3;
                break;
            case "flex_start":
                b = 0;
                break;
            case "space_between":
                b = 4;
                break;
            case "flex_end":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            return 0;
        }
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b == 3) {
            return 4;
        }
        if (b != 4) {
            return 5;
        }
        return 3;
    }

    private int lEW(String str) {
        str.hashCode();
        if (!str.equals("wrap")) {
            return 0;
        }
        return 1;
    }

    public int Bc(String str) {
        str.hashCode();
        switch (str) {
            case "column_reverse":
                return 3;
            case "column":
                return 2;
            case "row_reverse":
                return 1;
            default:
                return 0;
        }
    }

    public void MY() {
        super.MY();
        ((Cc) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setFlexDirection(this.eeU);
        ((Cc) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setFlexWrap(this.BES);
        ((Cc) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setJustifyContent(this.La);
        ((Cc) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setAlignItems(this.Aw);
        ((Cc) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setAlignContent(this.uF);
    }
}
