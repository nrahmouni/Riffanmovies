package com.bytedance.adsdk.ugeno.IlO.MY;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EO extends IlO {
    public void IlO(float f, String str) {
        ((IlO) this).Cc.add(((IlO) this).tV == com.bytedance.adsdk.ugeno.IlO.tV.EV ? Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str)) : Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str, 0)));
    }

    public void MY() {
        if (((IlO) this).tV == com.bytedance.adsdk.ugeno.IlO.tV.EV) {
            ((IlO) this).Cc.add(Keyframe.ofInt(0.0f, ((IlO) this).Bc.DM()));
        }
    }

    public TypeEvaluator vCE() {
        return ((IlO) this).tV == com.bytedance.adsdk.ugeno.IlO.tV.EV ? new ArgbEvaluator() : new IntEvaluator();
    }

    public EO(Context context, com.bytedance.adsdk.ugeno.MY.EO eo, String str, TreeMap<Float, String> treeMap) {
        super(context, eo, str, treeMap);
    }
}
