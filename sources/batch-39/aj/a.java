package aj;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.yk.e.I1I;
import com.yk.e.util.Constant;
import com.yk.e.util.ScreenUtil;
import com.yk.e.util.UsLocalSaveHelper;
import org.json.JSONObject;

/* JADX INFO: compiled from: InitDataThread.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public Context a;
    public i.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f3c = new Handler(Looper.getMainLooper(), new C0001a());

    /* JADX INFO: renamed from: aj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InitDataThread.java */
    public class C0001a implements Handler.Callback {
        public C0001a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            a.this.b.IL1Iii(new Object[]{message.obj});
            return false;
        }
    }

    /* JADX INFO: compiled from: InitDataThread.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            a.b(aVar, aVar.a);
        }
    }

    public final void a() {
        new Thread(new b()).start();
    }

    public a(Context context, i.f fVar) {
        this.a = context;
        this.b = fVar;
    }

    public static void b(a aVar, Context context) {
        aVar.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phoneSDKVersion", Build.VERSION.SDK_INT);
            jSONObject.put("isSimulator", y.h(context));
            jSONObject.put("sdkVersion", Constant.sdkVersion);
            jSONObject.put("androidId", y.d(context));
            jSONObject.put("system", 1);
            jSONObject.put("phoneModel", Build.MODEL);
            jSONObject.put("brand", Build.BRAND);
            jSONObject.put("sw", ScreenUtil.getScreenWidth(context));
            jSONObject.put("sh", ScreenUtil.getScreenHeight(context));
            jSONObject.put("systemVersion", Build.VERSION.RELEASE);
            jSONObject.put("deviceType", ScreenUtil.getDeviceType(context));
            String strA = y.a();
            Constant.userAgent = strA;
            jSONObject.put("ua", strA);
            jSONObject.put("manufacturer", Build.MANUFACTURER);
            String strG = y.g(context);
            jSONObject.put("netType", strG);
            jSONObject.put("carrier", y.b(context));
            jSONObject.put("orientation", ScreenUtil.getOrientation(context));
            UsLocalSaveHelper.getInstance().setNetType(strG);
            JSONObject jSONObjectV = j.d().v();
            jSONObjectV.put("phoneInfo", jSONObject);
            Message messageObtainMessage = aVar.f3c.obtainMessage();
            messageObtainMessage.obj = jSONObjectV;
            messageObtainMessage.sendToTarget();
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("getPhoneInfo err, msg = "), e);
        }
    }
}
