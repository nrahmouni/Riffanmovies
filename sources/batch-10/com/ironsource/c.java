package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import kotlin.Result;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements eb<JSONObject> {
    private final uc a;
    private final String b;
    private final sf c;
    private final vh.l<Result<? extends JSONObject>, ih.s> d;
    private rh e;

    /* JADX WARN: Multi-variable type inference failed */
    public c(uc ucVar, String str, sf sfVar, vh.l<? super Result<? extends JSONObject>, ih.s> lVar) {
        wh.p.g(ucVar, "fileUrl");
        wh.p.g(str, "destinationPath");
        wh.p.g(sfVar, "downloadManager");
        wh.p.g(lVar, "onFinish");
        this.a = ucVar;
        this.b = str;
        this.c = sfVar;
        this.d = lVar;
        this.e = new rh(b(), "abTestMap.json");
    }

    private final JSONObject c(rh rhVar) {
        return IronSourceVideoBridge.jsonObjectInit(IronSourceStorageUtils.readFile(rhVar));
    }

    public void a(rh rhVar) {
        wh.p.g(rhVar, "file");
        if (wh.p.b(rhVar.getName(), "abTestMap.json")) {
            try {
                i().invoke(Result.box-impl(Result.constructor-impl(c(rhVar))));
            } catch (Exception e) {
                n9.d().a(e);
                vh.l<Result<? extends JSONObject>, ih.s> lVarI = i();
                Result.a aVar = Result.Companion;
                lVarI.invoke(Result.box-impl(Result.constructor-impl(kotlin.c.a(e))));
            }
        }
    }

    public void a(rh rhVar, jh jhVar) {
        wh.p.g(jhVar, "error");
        vh.l<Result<? extends JSONObject>, ih.s> lVarI = i();
        Result.a aVar = Result.Companion;
        lVarI.invoke(Result.box-impl(Result.constructor-impl(kotlin.c.a(new Exception("Unable to download abTestMap.json: " + jhVar.b())))));
    }

    public String b() {
        return this.b;
    }

    public void b(rh rhVar) {
        wh.p.g(rhVar, "<set-?>");
        this.e = rhVar;
    }

    public uc c() {
        return this.a;
    }

    public vh.l<Result<? extends JSONObject>, ih.s> i() {
        return this.d;
    }

    public rh j() {
        return this.e;
    }

    public sf k() {
        return this.c;
    }
}
