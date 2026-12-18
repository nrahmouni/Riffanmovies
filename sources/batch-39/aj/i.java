package aj;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ApiCacheUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i {
    public static volatile i b;
    public final Object a = new Object();

    public final i.c b(Activity activity, int i) {
        try {
            synchronized (this.a) {
                i.c cVar = new i.c();
                a().getClass();
                Map<String, ?> all = activity.getSharedPreferences(String.format(Constant.fileApiCache, Integer.valueOf(i)), 0).getAll();
                if (all.isEmpty()) {
                    return null;
                }
                for (String str : all.keySet()) {
                    String strC = c((String) all.get(str));
                    if (strC.length() > 0) {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strC).optJSONObject("data");
                        if (jSONObjectOptJSONObject == null) {
                            return null;
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("adList");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                            JSONArray jSONArrayI = l.i(jSONArrayOptJSONArray);
                            AdLog.i("ac head, key=" + i);
                            if (jSONArrayI.length() > 0) {
                                cVar.c(str);
                                cVar.d(jSONArrayI);
                                break;
                            }
                        }
                        return null;
                    }
                }
                return cVar;
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public static i a() {
        if (b == null) {
            synchronized (i.class) {
                if (b == null) {
                    b = new i();
                }
            }
        }
        return b;
    }

    public static String c(String str) {
        try {
            int i = 0;
            byte[] bArrDecode = Base64.decode(str, 0);
            byte[] bytes = l.v(new String("0123456789".getBytes("UTF8"))).toLowerCase().getBytes();
            int length = bArrDecode.length;
            byte[] bArr = new byte[length];
            int i2 = 0;
            byte b2 = 0;
            while (i2 < bArrDecode.length) {
                if (b2 > 31) {
                    b2 = 0;
                }
                bArr[i2] = (byte) (bytes[b2] ^ bArrDecode[i2]);
                i2++;
                b2 = (byte) (b2 + 1);
            }
            byte[] bArr2 = new byte[length / 2];
            int i3 = 0;
            while (i < length) {
                byte b3 = bArr[i];
                int i4 = i + 1;
                bArr2[i3] = (byte) (b3 ^ bArr[i4]);
                i = i4 + 1;
                i3++;
            }
            return new String(bArr2, "UTF8");
        } catch (UnsupportedEncodingException e) {
            AdLog.e(e.getMessage(), e);
            return "";
        }
    }

    public final JSONObject d(Context context, int i, String str) {
        boolean z = true;
        String str2 = String.format(Constant.fileApiCache, Integer.valueOf(i));
        try {
            synchronized (this.a) {
                String strC = c(context.getSharedPreferences(str2, 0).getString(str, ""));
                if (TextUtils.isEmpty(strC)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(strC);
                try {
                    if (Math.abs(System.currentTimeMillis() - jSONObject.optLong("acCacheNow", 0L)) / 60000 <= 60) {
                        z = false;
                    }
                } catch (Exception e) {
                    AdLog.e(e.getMessage(), e);
                }
                AdLog.i("ac, key=" + str + ", isExpired=" + z);
                if (z) {
                    jSONObject = null;
                }
                return jSONObject;
            }
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            return null;
        }
    }

    public final void e(int i, Context context, String str, String str2) {
        try {
            g(context, String.format(Constant.fileApiCache, Integer.valueOf(i)), str, new JSONObject(str2));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public final void f(Context context, int i, String str, JSONObject jSONObject) {
        g(context, String.format(Constant.fileApiCache, Integer.valueOf(i)), str, jSONObject);
    }

    public final void g(Context context, String str, String str2, JSONObject jSONObject) {
        try {
            synchronized (this.a) {
                AdLog.i("ac, put " + str2);
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
                jSONObject.put("acCacheNow", System.currentTimeMillis());
                String str3 = null;
                try {
                    str3 = new String(h(jSONObject.toString().getBytes("UTF8"), "0123456789".getBytes("UTF8")), "UTF8");
                } catch (UnsupportedEncodingException e) {
                    AdLog.e(e.getMessage(), e);
                }
                editorEdit.putString(str2, str3.trim());
                editorEdit.apply();
            }
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
    }

    public static byte[] h(byte[] bArr, byte[] bArr2) {
        byte[] bytes = l.v(Long.toString(Calendar.getInstance().getTimeInMillis())).getBytes();
        int length = bArr.length * 2;
        byte[] bArr3 = new byte[length];
        int i = 0;
        byte b2 = 0;
        int i2 = 0;
        while (i < bArr.length) {
            if (b2 > 31) {
                b2 = 0;
            }
            bArr3[i2] = bytes[b2];
            int i3 = i2 + 1;
            bArr3[i3] = (byte) (bytes[b2] ^ bArr[i]);
            i++;
            i2 = i3 + 1;
            b2 = (byte) (b2 + 1);
        }
        byte[] bytes2 = l.v(new String(bArr2)).toLowerCase().getBytes();
        byte[] bArr4 = new byte[length];
        int i4 = 0;
        byte b3 = 0;
        while (i4 < length) {
            if (b3 > 31) {
                b3 = 0;
            }
            bArr4[i4] = (byte) (bytes2[b3] ^ bArr3[i4]);
            i4++;
            b3 = (byte) (b3 + 1);
        }
        return Base64.encode(bArr4, 0);
    }
}
