package com.bytedance.adsdk.ugeno.IlO.MY;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class IlO {
    public com.bytedance.adsdk.ugeno.MY.EO Bc;
    public Map<Float, String> EO;
    public Context IlO;
    public String MY;
    public com.bytedance.adsdk.ugeno.IlO.tV tV;
    public List<PropertyValuesHolder> vCE = new ArrayList();
    public List<Keyframe> Cc = new ArrayList();

    public abstract void IlO(float f, String str);

    public abstract void MY();

    public abstract TypeEvaluator vCE();

    public List<PropertyValuesHolder> Cc() {
        String strMY = this.tV.MY();
        tV();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strMY, (Keyframe[]) this.Cc.toArray(new Keyframe[0]));
        TypeEvaluator typeEvaluatorVCE = vCE();
        if (typeEvaluatorVCE != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorVCE);
        }
        this.vCE.add(propertyValuesHolderOfKeyframe);
        return this.vCE;
    }

    public void EO() {
        Map<Float, String> map = this.EO;
        if (map == null || map.size() <= 0) {
            return;
        }
        Map<Float, String> map2 = this.EO;
        if (map2 instanceof TreeMap) {
            float fFloatValue = ((Float) ((TreeMap) map2).lastKey()).floatValue();
            if (fFloatValue != 100.0f) {
                IlO(100.0f, this.EO.get(Float.valueOf(fFloatValue)));
            }
        }
    }

    public boolean IlO() {
        Map<Float, String> map = this.EO;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.EO.containsKey(Float.valueOf(0.0f));
    }

    public void tV() {
        Map<Float, String> map = this.EO;
        if (map == null || map.size() <= 0) {
            return;
        }
        if (!IlO()) {
            MY();
        }
        for (Map.Entry<Float, String> entry : this.EO.entrySet()) {
            if (entry != null) {
                IlO(entry.getKey().floatValue() / 100.0f, entry.getValue());
            }
        }
        EO();
    }

    public IlO(Context context, com.bytedance.adsdk.ugeno.MY.EO eo, String str, Map<Float, String> map) {
        this.IlO = context;
        this.MY = str;
        this.EO = map;
        this.tV = com.bytedance.adsdk.ugeno.IlO.tV.IlO(this.MY);
        this.Bc = eo;
    }
}
