package com.bytedance.adsdk.ugeno.IlO.MY;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class MY extends IlO {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.IlO.MY.MY$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[com.bytedance.adsdk.ugeno.IlO.tV.values().length];
            IlO = iArr;
            try {
                iArr[com.bytedance.adsdk.ugeno.IlO.tV.MY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.EO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.lEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.DmF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.tV.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.Cc.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.vCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.NV.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.rp.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public void IlO(float f, String str) {
        ((IlO) this).Cc.add(Keyframe.ofFloat(f, (((IlO) this).MY.startsWith(com.bytedance.adsdk.ugeno.IlO.tV.IlO.IlO()) || ((IlO) this).tV == com.bytedance.adsdk.ugeno.IlO.tV.rp) ? lEW.IlO(((IlO) this).IlO, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str, 0.0f)) : com.bytedance.adsdk.ugeno.Bc.EO.IlO(str, 0.0f)));
    }

    public void MY() {
        float fBWL;
        switch (AnonymousClass1.IlO[((IlO) this).tV.ordinal()]) {
            case 1:
                fBWL = ((IlO) this).Bc.bWL();
                break;
            case 2:
                fBWL = ((IlO) this).Bc.ea();
                break;
            case 3:
                fBWL = ((IlO) this).Bc.zPa();
                break;
            case 4:
                fBWL = ((IlO) this).Bc.cl();
                break;
            case 5:
                fBWL = ((IlO) this).Bc.cL();
                break;
            case 6:
                fBWL = ((IlO) this).Bc.es();
                break;
            case 7:
                fBWL = ((IlO) this).Bc.xF();
                break;
            case 8:
                fBWL = ((IlO) this).Bc.AXM();
                break;
            case 9:
                fBWL = ((IlO) this).Bc.oeT();
                break;
            default:
                fBWL = 0.0f;
                break;
        }
        ((IlO) this).Cc.add(Keyframe.ofFloat(0.0f, fBWL));
    }

    public TypeEvaluator vCE() {
        return new FloatEvaluator();
    }

    public MY(Context context, com.bytedance.adsdk.ugeno.MY.EO eo, String str, TreeMap<Float, String> treeMap) {
        super(context, eo, str, treeMap);
    }
}
