package aj;

import android.content.Context;
import android.text.TextUtils;
import com.yk.e.I1I;
import com.yk.e.callBack.MainInitSdkCallback;
import com.yk.e.net.NetRequest;
import com.yk.e.net.TaskThreadPool;
import com.yk.e.object.AdSdkStateCode;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.StringUtil;
import org.json.JSONObject;

/* JADX INFO: compiled from: SDKUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h0 implements i.f {
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4c;
    public final /* synthetic */ MainInitSdkCallback d;
    public final /* synthetic */ j e;

    /* JADX INFO: compiled from: SDKUtil.java */
    public class a implements NetRequest.NetCallBack {

        /* JADX INFO: renamed from: aj.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SDKUtil.java */
        public class C0000a extends e0.b {
            public C0000a() {
            }

            @Override // aj.e0.b
            public final void a() {
                h0 h0Var = h0.this;
                MainInitSdkCallback mainInitSdkCallback = h0Var.d;
                if (mainInitSdkCallback == null || h0Var.f4c) {
                    return;
                }
                mainInitSdkCallback.onInitFailed(AdSdkStateCode.INIT_FAILED, "请求初始化接口失败, msg = 网络错误");
            }

            @Override // aj.e0.b
            public final void b() {
                h0 h0Var = h0.this;
                j.h(h0Var.e, h0Var.b, h0Var.a, h0Var.d);
            }
        }

        public a() {
        }

        public final void execute(String str) {
            if (!TextUtils.isEmpty(str) && !"HostException".equals(str)) {
                e0.d(h0.this.b).f(h0.this.b, Constant.commonApi);
                h0 h0Var = h0.this;
                if (!h0Var.f4c) {
                    j.j(h0Var.e, str, h0Var.b, h0Var.d);
                }
                i iVarA = i.a();
                h0 h0Var2 = h0.this;
                iVarA.e(j.a(h0Var2.e), h0Var2.b, j.C(h0.this.e), str);
                return;
            }
            if ("HostException".equals(str)) {
                e0.d(h0.this.b).e(new C0000a());
                return;
            }
            h0 h0Var3 = h0.this;
            MainInitSdkCallback mainInitSdkCallback = h0Var3.d;
            if (mainInitSdkCallback != null && !h0Var3.f4c) {
                mainInitSdkCallback.onInitFailed(AdSdkStateCode.INIT_FAILED, "请求初始化接口失败, msg = 网络错误");
            }
        }
    }

    public final void IL1Iii(Object... objArr) {
        JSONObject jSONObject = (JSONObject) objArr[0];
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(j.e(this.e));
            this.e.getClass();
            sb.append(j.f(jSONObject));
            sb.append(j.m);
            jSONObject.put("sign", StringUtil.encryptToMD5(sb.toString()));
            TaskThreadPool.connect(this.a, jSONObject, new a());
        } catch (Exception e) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("reqInit error, msg = ");
            sbIL1Iii.append(e.getMessage());
            String string = sbIL1Iii.toString();
            AdLog.ad(string);
            AdLog.e(string, e);
            MainInitSdkCallback mainInitSdkCallback = this.d;
            if (mainInitSdkCallback == null || this.f4c) {
                return;
            }
            int i = AdSdkStateCode.INIT_FAILED;
            StringBuilder sbIL1Iii2 = I1I.IL1Iii("init error, msg = ");
            sbIL1Iii2.append(e.getMessage());
            mainInitSdkCallback.onInitFailed(i, sbIL1Iii2.toString());
        }
    }

    public h0(j jVar, String str, Context context, boolean z, MainInitSdkCallback mainInitSdkCallback) {
        this.e = jVar;
        this.a = str;
        this.b = context;
        this.f4c = z;
        this.d = mainInitSdkCallback;
    }
}
