package u1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.RestrictTo;
import fi.b0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import o1.t;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: InAppPurchaseEventManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class i {
    public static final i a = new i();
    public static final HashMap<String, Method> b = new HashMap<>();
    public static final HashMap<String, Class<?>> c = new HashMap<>();
    public static final String d = t.l().getPackageName();
    public static final SharedPreferences e = t.l().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
    public static final SharedPreferences f = t.l().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    public static final Object a(Context context, IBinder iBinder) {
        if (g2.a.d(i.class)) {
            return null;
        }
        try {
            p.g(context, "context");
            return a.n(context, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
        } catch (Throwable th2) {
            g2.a.b(th2, i.class);
            return null;
        }
    }

    public static final void b() {
        if (g2.a.d(i.class)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = e;
            long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j == 0) {
                sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            } else if (jCurrentTimeMillis - j > 604800) {
                sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            }
        } catch (Throwable th2) {
            g2.a.b(th2, i.class);
        }
    }

    public static final ArrayList<String> g(Context context, Object obj) {
        i iVar;
        Class<?> clsD;
        if (g2.a.d(i.class)) {
            return null;
        }
        try {
            p.g(context, "context");
            ArrayList<String> arrayList = new ArrayList<>();
            return (obj == null || (clsD = (iVar = a).d(context, "com.android.vending.billing.IInAppBillingService")) == null || iVar.e(clsD, "getPurchaseHistory") == null) ? arrayList : iVar.c(iVar.f(context, obj, "inapp"));
        } catch (Throwable th2) {
            g2.a.b(th2, i.class);
            return null;
        }
    }

    public static final ArrayList<String> i(Context context, Object obj) {
        if (g2.a.d(i.class)) {
            return null;
        }
        try {
            p.g(context, "context");
            i iVar = a;
            return iVar.c(iVar.h(context, obj, "inapp"));
        } catch (Throwable th2) {
            g2.a.b(th2, i.class);
            return null;
        }
    }

    public static final ArrayList<String> j(Context context, Object obj) {
        if (g2.a.d(i.class)) {
            return null;
        }
        try {
            p.g(context, "context");
            i iVar = a;
            return iVar.c(iVar.h(context, obj, "subs"));
        } catch (Throwable th2) {
            g2.a.b(th2, i.class);
            return null;
        }
    }

    public static final Map<String, String> k(Context context, ArrayList<String> arrayList, Object obj, boolean z) {
        if (g2.a.d(i.class)) {
            return null;
        }
        try {
            p.g(context, "context");
            p.g(arrayList, "skuList");
            Map<String, String> mapP = a.p(arrayList);
            ArrayList<String> arrayList2 = new ArrayList<>();
            for (String str : arrayList) {
                if (!mapP.containsKey(str)) {
                    arrayList2.add(str);
                }
            }
            mapP.putAll(a.l(context, arrayList2, obj, z));
            return mapP;
        } catch (Throwable th2) {
            g2.a.b(th2, i.class);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Method e(Class<?> cls, String str) {
        Class[] clsArr;
        Method methodC;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            HashMap<String, Method> map = b;
            Method method = map.get(str);
            if (method != null) {
                return method;
            }
            switch (str) {
                case "getPurchases":
                    Class cls2 = Integer.TYPE;
                    p.f(cls2, "TYPE");
                    clsArr = new Class[]{cls2, String.class, String.class, String.class};
                    break;
                case "isBillingSupported":
                    Class cls3 = Integer.TYPE;
                    p.f(cls3, "TYPE");
                    clsArr = new Class[]{cls3, String.class, String.class};
                    break;
                case "asInterface":
                    clsArr = new Class[]{IBinder.class};
                    break;
                case "getPurchaseHistory":
                    Class cls4 = Integer.TYPE;
                    p.f(cls4, "TYPE");
                    clsArr = new Class[]{cls4, String.class, String.class, String.class, Bundle.class};
                    break;
                case "getSkuDetails":
                    Class cls5 = Integer.TYPE;
                    p.f(cls5, "TYPE");
                    clsArr = new Class[]{cls5, String.class, String.class, Bundle.class};
                    break;
                default:
                    clsArr = null;
                    break;
            }
            if (clsArr == null) {
                methodC = m.c(cls, str, null);
            } else {
                m mVar = m.a;
                methodC = m.c(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            }
            if (methodC != null) {
                map.put(str, methodC);
            }
            return methodC;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public final ArrayList<String> c(ArrayList<String> arrayList) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            ArrayList<String> arrayList2 = new ArrayList<>();
            SharedPreferences.Editor editorEdit = f.edit();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            for (String str : arrayList) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString("productId");
                    long j = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (jCurrentTimeMillis - (j / 1000) <= 86400 && !p.b(f.getString(string, ""), string2)) {
                        editorEdit.putString(string, string2);
                        arrayList2.add(str);
                    }
                } catch (JSONException unused) {
                }
            }
            editorEdit.apply();
            return arrayList2;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public final Class<?> d(Context context, String str) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            HashMap<String, Class<?>> map = c;
            Class<?> cls = map.get(str);
            if (cls != null) {
                return cls;
            }
            Class<?> clsB = m.b(context, str);
            if (clsB != null) {
                map.put(str, clsB);
            }
            return clsB;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0091 */
    public final ArrayList<String> f(Context context, Object obj, String str) {
        ArrayList<String> stringArrayList;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            if (o(context, obj, str)) {
                String string = null;
                int i = 0;
                boolean z = false;
                do {
                    Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj, new Object[]{6, d, str, string, new Bundle()});
                    if (objN != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        Bundle bundle = (Bundle) objN;
                        if (bundle.getInt("RESPONSE_CODE") == 0 && (stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) != null) {
                            for (String str2 : stringArrayList) {
                                try {
                                    if (jCurrentTimeMillis - (new JSONObject(str2).getLong("purchaseTime") / 1000) > 1200) {
                                        z = true;
                                        break;
                                    }
                                    arrayList.add(str2);
                                    i++;
                                } catch (JSONException unused) {
                                }
                            }
                            string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                        } else {
                            string = null;
                        }
                    } else {
                        string = null;
                    }
                    if (i >= 30 || string == null) {
                        break;
                    }
                } while (!z);
            }
            return arrayList;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b */
    /* JADX WARN: Code duplicated, block: B:22:0x0060 */
    /* JADX WARN: Code duplicated, block: B:30:0x0062 */
    public final ArrayList<String> h(Context context, Object obj, String str) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            if (obj != null && o(context, obj, str)) {
                String string = null;
                int size = 0;
                do {
                    Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "getPurchases", obj, new Object[]{3, d, str, string});
                    if (objN != null) {
                        Bundle bundle = (Bundle) objN;
                        if (bundle.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            if (stringArrayList == null) {
                                break;
                            }
                            size += stringArrayList.size();
                            arrayList.addAll(stringArrayList);
                            string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                        } else {
                            string = null;
                        }
                        if (size < 30) {
                            break;
                        }
                    } else {
                        string = null;
                        if (size < 30) {
                            break;
                            break;
                        }
                    }
                } while (string != null);
            }
            return arrayList;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public final Map<String, String> l(Context context, ArrayList<String> arrayList, Object obj, boolean z) {
        Object obj2;
        int size;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            Map<String, String> linkedHashMap = new LinkedHashMap<>();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                Object[] objArr = new Object[4];
                int i = 0;
                objArr[0] = 3;
                objArr[1] = d;
                if (z) {
                    obj2 = "subs";
                } else {
                    obj2 = "inapp";
                }
                objArr[2] = obj2;
                objArr[3] = bundle;
                Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, objArr);
                if (objN != null) {
                    Bundle bundle2 = (Bundle) objN;
                    if (bundle2.getInt("RESPONSE_CODE") == 0) {
                        ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList != null && arrayList.size() == stringArrayList.size() && (size = arrayList.size() - 1) >= 0) {
                            while (true) {
                                int i2 = i + 1;
                                String str = arrayList.get(i);
                                p.f(str, "skuList[i]");
                                String str2 = stringArrayList.get(i);
                                p.f(str2, "skuDetailsList[i]");
                                linkedHashMap.put(str, str2);
                                if (i2 > size) {
                                    break;
                                }
                                i = i2;
                            }
                        }
                        q(linkedHashMap);
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public final boolean m(String str) {
        boolean z;
        if (g2.a.d(this)) {
            return false;
        }
        try {
            p.g(str, "skuDetail");
            try {
                String strOptString = new JSONObject(str).optString("freeTrialPeriod");
                if (strOptString == null) {
                    return false;
                }
                if (strOptString.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    return false;
                }
                return true;
            } catch (JSONException unused) {
                return false;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return false;
        }
    }

    public final Object n(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodE;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            Class<?> clsD = d(context, str);
            if (clsD == null || (methodE = e(clsD, str2)) == null) {
                return null;
            }
            m mVar = m.a;
            return m.e(clsD, methodE, obj, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public final boolean o(Context context, Object obj, String str) {
        if (g2.a.d(this) || obj == null) {
            return false;
        }
        try {
            Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, d, str});
            if (objN == null || ((Integer) objN).intValue() != 0) {
                return false;
            }
            return true;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return false;
        }
    }

    public final Map<String, String> p(ArrayList<String> arrayList) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            for (String str : arrayList) {
                String string = e.getString(str, null);
                if (string != null) {
                    List listK0 = b0.K0(string, new String[]{";"}, false, 2, 2, null);
                    if (jCurrentTimeMillis - Long.parseLong((String) listK0.get(0)) < 43200) {
                        p.f(str, "sku");
                        linkedHashMap.put(str, listK0.get(1));
                    } else {
                        continue;
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public final void q(Map<String, String> map) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorEdit = e.edit();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                editorEdit.putString(entry.getKey(), jCurrentTimeMillis + ';' + entry.getValue());
            }
            editorEdit.apply();
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }
}
