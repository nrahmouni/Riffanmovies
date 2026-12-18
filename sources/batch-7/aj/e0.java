package aj;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.yk.e.I1I;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.LocalSaveUtil;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: HostUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e0 {
    public static e0 g;
    public CopyOnWriteArrayList<String> a = new CopyOnWriteArrayList<>();
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3c = 200;
    public String d = e0.class.getSimpleName();
    public String e;
    public String f;

    /* JADX INFO: compiled from: HostUtils.java */
    public class a implements Runnable {
        public final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e0.h(e0.this);
            String str = e0.this.d;
            StringBuilder sbIL1Iii = I1I.IL1Iii("interval_time ");
            sbIL1Iii.append(e0.this.f3c);
            AdLog.d(str, sbIL1Iii.toString());
            b bVar = this.a;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    /* JADX INFO: compiled from: HostUtils.java */
    public static abstract class b {
        public void a() {
        }

        public abstract void b();
    }

    public static e0 d(Context context) {
        synchronized (e0.class) {
            if (g == null) {
                g = new e0(context);
            }
        }
        return g;
    }

    public static /* synthetic */ void h(e0 e0Var) {
        e0Var.f3c += 200;
    }

    public final void b(Context context) {
        Set setStr = LocalSaveUtil.getSetStr(context, this.e);
        if (setStr.size() != 0) {
            this.a = new CopyOnWriteArrayList<>(setStr);
            StringBuilder sbIL1Iii = I1I.IL1Iii("local list_host");
            sbIL1Iii.append(this.a);
            AdLog.d(sbIL1Iii.toString());
            return;
        }
        AdLog.i(this.d, "初始化备用域名");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.a;
        byte[] bytesFromAssets = CoreUtils.getBytesFromAssets(context, "okt_sdk_config");
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        if (bytesFromAssets != null) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(new String(bytesFromAssets, "utf-8")).optJSONArray("host_list");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        copyOnWriteArrayList2.add(jSONArrayOptJSONArray.optString(i));
                    }
                }
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
            }
        }
        copyOnWriteArrayList.addAll(copyOnWriteArrayList2);
        AdLog.w("list_host " + this.a.toString());
    }

    public final void e(b bVar) {
        try {
            if (this.b >= this.a.size()) {
                AdLog.e("game over!!!");
                bVar.a();
                return;
            }
            Constant.commonApi = this.a.get(this.b);
            Constant.setAddress();
            AdLog.d(this.d, "findAndSetNextHost " + Constant.commonApi);
            this.b = this.b + 1;
            new Handler().postDelayed(new a(bVar), (long) this.f3c);
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("findAndSetNextHost error, msg = "), e);
        }
    }

    public final void f(Context context, String str) {
        AdLog.d(this.d, "setNewHost " + str);
        LocalSaveUtil.put(context, this.f, str);
    }

    public final void g(Context context, JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        AdLog.d(this.d, "添加新的域名：" + jSONArray);
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.a.add(strOptString);
                }
            } catch (Exception e) {
                b.d.a(e, I1I.IL1Iii("addHost4Api error, msg = "), e);
                return;
            }
        }
        HashSet hashSet = new HashSet(this.a);
        this.a.clear();
        this.a.addAll(hashSet);
        LocalSaveUtil.put(context, this.e, hashSet);
        AdLog.d("new list_host " + this.a.toString());
    }

    public final void i(Context context) {
        String string = LocalSaveUtil.getString(context, this.f, "");
        if (TextUtils.isEmpty(string) || string.equals(Constant.commonApi)) {
            return;
        }
        Constant.commonApi = string;
        Constant.setAddress();
    }

    public e0(Context context) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("host_list_");
        sbIL1Iii.append(Constant.sdkVersion);
        this.e = sbIL1Iii.toString();
        StringBuilder sbIL1Iii2 = I1I.IL1Iii("host_");
        sbIL1Iii2.append(Constant.sdkVersion);
        this.f = sbIL1Iii2.toString();
        b(context);
    }
}
