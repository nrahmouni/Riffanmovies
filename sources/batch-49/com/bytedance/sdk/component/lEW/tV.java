package com.bytedance.sdk.component.lEW;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.ea;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class tV {
    private static AtomicInteger EO = new AtomicInteger(0);
    public static final String[] IlO = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
    public static final String[] MY = {"tt_pangle", "bd_tracker"};
    private static int tV = 0;
    private static int Cc = 0;

    public static class IlO {
        public String EO;
        public int IlO;
        public String MY;
        public String tV;

        public void IlO(int i) {
            this.IlO = i;
        }

        public int IlO() {
            return this.IlO;
        }

        public String toString() {
            return "ThreadModel{times=" + this.IlO + ", name='" + this.MY + "', lastStackStack='" + this.EO + "'}";
        }

        public IlO(String str, int i, String str2, String str3) {
            this.EO = str;
            this.IlO = i;
            this.tV = str2;
            this.MY = str3;
        }
    }

    public static void IlO() {
        try {
            MY();
        } catch (Throwable unused) {
        }
    }

    private static boolean IlO(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void MY() {
        int i;
        EO eoDmF = vCE.DmF();
        if (eoDmF == null) {
            return;
        }
        int i2 = 1;
        int iAddAndGet = EO.addAndGet(1);
        int i3 = vCE.EO;
        if (i3 >= 0 && iAddAndGet % i3 == 0 && Looper.getMainLooper() != Looper.myLooper()) {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            HashMap map = new HashMap();
            if (allStackTraces == null) {
                return;
            }
            boolean zIlO = ea.IlO();
            int size = allStackTraces.size();
            if (size > Cc) {
                Cc = size;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
            int i4 = 0;
            int i5 = 0;
            while (it.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it.next();
                i5 += i2;
                Thread key = next.getKey();
                StackTraceElement[] value = next.getValue();
                StringBuilder sb = new StringBuilder("\n");
                if (zIlO) {
                    sb.append("Thread Name is : " + key.getName());
                    sb.append("\n");
                }
                String str = null;
                int length = value.length;
                int i6 = 0;
                while (i6 < length) {
                    String string = value[i6].toString();
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = it;
                    if (zIlO) {
                        sb.append(string + "\n");
                    }
                    if (TextUtils.isEmpty(str) && (IlO(string, IlO) || IlO(key.getName(), MY))) {
                        i4++;
                        str = string;
                    }
                    i6++;
                    it = it2;
                }
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it;
                if (zIlO) {
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = str + "&" + key.getName();
                        IlO ilO = (IlO) map.get(str2);
                        if (ilO != null) {
                            i = 1;
                            ilO.IlO(ilO.IlO() + 1);
                        } else {
                            i = 1;
                            ilO = new IlO(str2, 1, sb.toString(), key.getName());
                        }
                        map.put(str2, ilO);
                    } else {
                        i = 1;
                    }
                    if (!TextUtils.isEmpty(sb.toString())) {
                        Log.e("PoolTaskStatistics", "Thread index = " + i5 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                        Log.w("PoolTaskStatistics", sb.toString());
                    }
                } else {
                    i = 1;
                }
                i2 = i;
                it = it3;
            }
            if (i4 > tV) {
                tV = i4;
            }
            if (zIlO) {
                Log.e("PoolTaskStatistics", "SDK current threads=" + i4 + ", SDK Max threads=" + tV + ", Application threads = " + size + ", Application max threads = " + Cc);
                Iterator it4 = map.entrySet().iterator();
                while (it4.hasNext()) {
                    Log.i("PoolTaskStatistics", ((IlO) ((Map.Entry) it4.next()).getValue()).toString());
                }
            }
            eoDmF.IlO(new com.bytedance.sdk.component.lEW.MY.IlO(i4, tV, size, Cc));
        }
    }
}
