package com.bytedance.adsdk.ugeno.IlO;

import android.text.TextUtils;
import android.util.Pair;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EO {
    public static float[] EO(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray jSONArrayIlO = com.bytedance.adsdk.ugeno.Bc.MY.IlO(str, null);
        if (jSONArrayIlO != null && jSONArrayIlO.length() == 2) {
            fArr[0] = (float) jSONArrayIlO.optDouble(0);
            fArr[1] = (float) jSONArrayIlO.optDouble(1);
        }
        return fArr;
    }

    public static int IlO(int i) {
        if (i < 0) {
            return -1;
        }
        if (i == 0) {
            return 1;
        }
        return i - 1;
    }

    public static MY IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        MY my = new MY();
        my.MY(jSONObject.optLong("delay"));
        my.IlO(jSONObject.optLong("duration"));
        my.IlO(jSONObject.optInt("playCount", 1));
        my.IlO(jSONObject.optString("playDirection"));
        my.IlO(tV(jSONObject.optString("transformOrigin")));
        my.MY(jSONObject.optString("timingFunction", "linear"));
        my.IlO(jSONObject.optJSONObject("effect"));
        my.IlO(IlO(jSONObject.optJSONArray("keyframes")));
        return my;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0032 */
    public static Interpolator MY(String str) {
        byte b;
        switch (str) {
            case "ease_in":
                b = 0;
                break;
            case "linear":
                b = 3;
                break;
            case "ease_out":
                b = 2;
                break;
            case "ease_in_out":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    return new LinearInterpolator();
                }
                return new DecelerateInterpolator();
            }
            return new AccelerateDecelerateInterpolator();
        }
        return new AccelerateInterpolator();
    }

    public static MY.IlO tV(String str) {
        JSONArray jSONArrayIlO;
        if (TextUtils.isEmpty(str) || (jSONArrayIlO = com.bytedance.adsdk.ugeno.Bc.MY.IlO(str, null)) == null || jSONArrayIlO.length() != 2) {
            return null;
        }
        MY.IlO ilO = new MY.IlO();
        ilO.IlO = jSONArrayIlO.optString(0);
        ilO.MY = jSONArrayIlO.optString(1);
        return ilO;
    }

    public static Map<String, TreeMap<Float, String>> IlO(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("offset");
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    TreeMap treeMap = (TreeMap) map.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (map.containsKey(next) && treeMap != null) {
                            treeMap.put(Float.valueOf(fOptDouble), jSONObjectOptJSONObject.optString(next));
                        } else {
                            TreeMap treeMap2 = new TreeMap();
                            new Pair(Float.valueOf(fOptDouble), jSONObjectOptJSONObject.optString(next));
                            treeMap2.put(Float.valueOf(fOptDouble), jSONObjectOptJSONObject.optString(next));
                            map.put(next, treeMap2);
                        }
                    }
                }
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024 */
    public static int IlO(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1408024454) {
            if (iHashCode == -1039745817 && str.equals("normal")) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str.equals("alternate")) {
            b = 0;
        } else {
            b = -1;
        }
        return b != 0 ? 1 : 2;
    }

    public static int IlO(String str, int i) {
        int i2 = i / 2;
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        str.hashCode();
        switch (str) {
            case "bottom":
            case "right":
                return i;
            case "center":
                return i2;
            case "top":
            case "left":
                return 0;
            default:
                if (str.endsWith("%")) {
                    try {
                        return (int) ((i * Float.parseFloat(str.substring(0, str.length() - 1))) / 100.0f);
                    } catch (NumberFormatException unused) {
                        return i2;
                    }
                }
                try {
                    return Integer.parseInt(str);
                } catch (NumberFormatException unused2) {
                    return i2;
                }
        }
    }
}
