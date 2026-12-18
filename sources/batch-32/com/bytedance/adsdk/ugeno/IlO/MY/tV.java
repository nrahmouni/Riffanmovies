package com.bytedance.adsdk.ugeno.IlO.MY;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class tV extends IlO {
    private List<Keyframe> lEW;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.IlO.MY.tV$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[com.bytedance.adsdk.ugeno.IlO.tV.values().length];
            IlO = iArr;
            try {
                iArr[com.bytedance.adsdk.ugeno.IlO.tV.IlO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.Bc.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public List<PropertyValuesHolder> Cc() {
        String strMY = ((IlO) this).tV.MY();
        tV();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strMY + "X", (Keyframe[]) ((IlO) this).Cc.toArray(new Keyframe[0]));
        ((IlO) this).vCE.add(propertyValuesHolderOfKeyframe);
        PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe(strMY + "Y", (Keyframe[]) this.lEW.toArray(new Keyframe[0]));
        ((IlO) this).vCE.add(propertyValuesHolderOfKeyframe2);
        TypeEvaluator typeEvaluatorVCE = vCE();
        if (typeEvaluatorVCE != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorVCE);
            propertyValuesHolderOfKeyframe2.setEvaluator(typeEvaluatorVCE);
        }
        return ((IlO) this).vCE;
    }

    public void MY() {
        Keyframe keyframeOfFloat;
        int i = AnonymousClass1.IlO[((IlO) this).tV.ordinal()];
        Keyframe keyframeOfFloat2 = null;
        if (i == 1) {
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, ((IlO) this).Bc.bWL());
            keyframeOfFloat = Keyframe.ofFloat(0.0f, ((IlO) this).Bc.ea());
        } else if (i != 2) {
            keyframeOfFloat = null;
        } else {
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, ((IlO) this).Bc.zPa());
            keyframeOfFloat = Keyframe.ofFloat(0.0f, ((IlO) this).Bc.cl());
        }
        if (keyframeOfFloat2 != null) {
            ((IlO) this).Cc.add(keyframeOfFloat2);
        }
        if (keyframeOfFloat != null) {
            this.lEW.add(keyframeOfFloat);
        }
    }

    public TypeEvaluator vCE() {
        return new FloatEvaluator();
    }

    public tV(Context context, com.bytedance.adsdk.ugeno.MY.EO eo, String str, Map<Float, String> map) {
        super(context, eo, str, map);
        this.lEW = new ArrayList();
    }

    public void IlO(float f, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 2) {
                return;
            }
            float fOptDouble = (float) jSONArray.optDouble(0);
            float fOptDouble2 = (float) jSONArray.optDouble(1);
            if (((IlO) this).tV == com.bytedance.adsdk.ugeno.IlO.tV.IlO) {
                fOptDouble = lEW.IlO(((IlO) this).IlO, fOptDouble);
                fOptDouble2 = lEW.IlO(((IlO) this).IlO, fOptDouble2);
            }
            ((IlO) this).Cc.add(Keyframe.ofFloat(f, fOptDouble));
            this.lEW.add(Keyframe.ofFloat(f, fOptDouble2));
        } catch (JSONException unused) {
        }
    }
}
