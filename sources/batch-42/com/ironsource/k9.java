package com.ironsource;

import android.util.Log;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import kotlin.Result;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k9 implements nf {
    private final h9 a;
    private final vh.l<rh, Object> b;
    private final sf c;
    private final p9 d;
    private final String e;
    private rh f;
    private long g;
    private final ip h;
    private String i;

    public /* synthetic */ class a extends FunctionReferenceImpl implements vh.l<Result<? extends rh>, ih.s> {
        public a(Object obj) {
            super(1, obj, k9.class, "onHtmlDownloadFinished", "onHtmlDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        public final void a(Object obj) {
            ((k9) ((CallableReference) this).receiver).b(obj);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Result) obj).unbox-impl());
            return ih.s.a;
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements vh.l<Result<? extends JSONObject>, ih.s> {
        public b(Object obj) {
            super(1, obj, k9.class, "onAbTestDownloadFinished", "onAbTestDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        public final void a(Object obj) throws JSONException {
            ((k9) ((CallableReference) this).receiver).a(obj);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
            a(((Result) obj).unbox-impl());
            return ih.s.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k9(h9 h9Var, vh.l<? super rh, ? extends Object> lVar, sf sfVar, p9 p9Var) {
        wh.p.g(h9Var, "config");
        wh.p.g(lVar, "onFinish");
        wh.p.g(sfVar, "downloadManager");
        wh.p.g(p9Var, "currentTimeProvider");
        this.a = h9Var;
        this.b = lVar;
        this.c = sfVar;
        this.d = p9Var;
        this.e = k9.class.getSimpleName();
        this.f = new rh(h9Var.b(), "mobileController_0.html");
        this.g = p9Var.a();
        this.h = new ip(h9Var.c());
        this.i = VersionInfo.MAVEN_GROUP;
    }

    private final j9 a(String str) {
        return new j9(new uv(this.h, str), this.a.b() + "/mobileController_" + str + ".html", this.c, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Object obj) throws JSONException {
        j9 j9VarA;
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null || wh.p.b(jSONObject.optString("htmlBuildNumber"), VersionInfo.MAVEN_GROUP)) {
            j9VarA = a("0");
        } else {
            SDKUtils.updateControllerConfig("abTestMap", jSONObject);
            String string = jSONObject.getString("htmlBuildNumber");
            wh.p.f(string, "abTestMapAsJson.getString(\"htmlBuildNumber\")");
            this.i = string;
            j9VarA = a(string);
            if (j9VarA.h()) {
                rh rhVarJ = j9VarA.j();
                this.f = rhVarJ;
                this.b.invoke(rhVarJ);
                return;
            }
        }
        j9VarA.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Object obj) {
        if (Result.isSuccess-impl(obj)) {
            rh rhVar = (rh) (Result.isFailure-impl(obj) ? null : obj);
            if (!wh.p.b(rhVar != null ? rhVar.getAbsolutePath() : null, this.f.getAbsolutePath())) {
                try {
                    IronSourceStorageUtils.deleteFile(this.f);
                    wh.p.d(rhVar);
                    th.i.s(rhVar, this.f, true, 0, 4, null);
                } catch (Exception e) {
                    n9.d().a(e);
                    Log.e(this.e, "Unable to copy downloaded mobileController.html to cache folder: " + e.getMessage());
                }
                wh.p.d(rhVar);
                this.f = rhVar;
            }
            new i9.b(this.a.d(), this.g, this.d).a();
        } else {
            new i9.a(this.a.d()).a();
        }
        vh.l<rh, Object> lVar = this.b;
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        lVar.invoke(obj);
    }

    @Override // com.ironsource.nf
    public void a() {
        this.g = this.d.a();
        new c(new d(this.h), this.a.b() + "/temp", this.c, new b(this)).l();
    }

    @Override // com.ironsource.nf
    public boolean a(rh rhVar) {
        wh.p.g(rhVar, "file");
        String name = rhVar.getName();
        wh.p.f(name, "file.name");
        return new Regex("mobileController(_\\d+)?\\.html").matches(name);
    }

    @Override // com.ironsource.nf
    public rh b() {
        return this.f;
    }

    public final p9 c() {
        return this.d;
    }

    public final vh.l<rh, Object> d() {
        return this.b;
    }
}
