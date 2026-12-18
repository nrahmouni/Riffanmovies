package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class os {
    private final bs a(Context context, gs gsVar, wr wrVar) throws Throwable {
        try {
            String strA = gsVar.a(context);
            if (TextUtils.isEmpty(strA)) {
                strA = gsVar.b(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str = strA;
            IronSourceSegment ironSourceSegmentD = gsVar.d();
            ArrayList segmentData = ironSourceSegmentD != null ? ironSourceSegmentD.getSegmentData() : null;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String strSendPostRequest = HttpFunctions.sendPostRequest(ServerURL.buildInitURL(context, wrVar.d(), wrVar.f(), str, null, true, segmentData, false), ui.a().toString(), new w00(objectRef));
            if (strSendPostRequest == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return new bs(a((String) objectRef.element));
            }
            if (gsVar.e()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(strSendPostRequest);
                String strOptString = jSONObjectJsonObjectInit.optString(r4.a);
                if (TextUtils.isEmpty(strOptString)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return new bs(new qr(qr.g, tr.h));
                }
                boolean zOptBoolean = jSONObjectJsonObjectInit.optBoolean("compression", false);
                wh.p.f(strOptString, "encryptedResponse");
                strSendPostRequest = a(strOptString, zOptBoolean);
                if (TextUtils.isEmpty(strSendPostRequest)) {
                    ironLog.warning("encoded response invalid - return null");
                    gsVar.f();
                    return new bs(new qr(qr.f, tr.g));
                }
            }
            qs qsVar = new qs(context, wrVar.d(), wrVar.f(), strSendPostRequest);
            qsVar.a(qs.a.d);
            if (qsVar.p()) {
                return new bs(new xr(qsVar));
            }
            IronLog.INTERNAL.warning("response invalid - return null");
            return new bs(new qr(qr.e, tr.e));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.warning("exception = " + e);
            return new bs(e instanceof JSONException ? new qr(qr.e, tr.e) : new qr(510, "internal error"));
        }
    }

    private final qr a(String str) {
        return str != null ? new qr(qr.h, str) : new qr(qr.d, tr.f);
    }

    private final String a(String str, boolean z) {
        String strDecryptAndDecompress = z ? IronSourceAES.decryptAndDecompress(jb.b().c(), str) : IronSourceAES.decode(jb.b().c(), str);
        wh.p.f(strDecryptAndDecompress, "{\n      IronSourceAES.de… encryptedResponse)\n    }");
        return strDecryptAndDecompress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Ref.ObjectRef objectRef, String str) {
        wh.p.g(objectRef, "$reason");
        wh.p.g(str, "errorMessage");
        objectRef.element = str;
    }

    private final bs b(Context context, gs gsVar, wr wrVar) throws Throwable {
        bs bsVarA = a(context, gsVar, wrVar);
        if (bsVarA.c()) {
            return bsVarA;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
        qs qsVarA = gsVar.a(context, wrVar.d());
        if (qsVarA == null) {
            return bsVarA;
        }
        bs bsVar = new bs(new xr(qsVarA));
        IronSourceError ironSourceErrorBuildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(wrVar.d(), wrVar.f());
        IronSourceLoggerManager.getLogger().log(ironSourceTag, ironSourceErrorBuildUsingCachedConfigurationError + ": " + bsVar.b(), 1);
        gsVar.g();
        return bsVar;
    }

    public final void a(Context context, wr wrVar, gs gsVar, ur urVar) throws Throwable {
        qr qrVarA;
        wh.p.g(context, "context");
        wh.p.g(wrVar, "request");
        wh.p.g(gsVar, "tools");
        wh.p.g(urVar, "listener");
        String strF = wrVar.f();
        if (strF == null) {
            strF = VersionInfo.MAVEN_GROUP;
        }
        gsVar.a("userId", strF);
        gsVar.a("appKey", wrVar.d());
        gsVar.c().i(wrVar.f());
        gsVar.a();
        bs bsVarB = b(context, gsVar, wrVar);
        if (bsVarB.b() != null) {
            or orVar = new or(bsVarB.b());
            if (bsVarB.c()) {
                urVar.a(orVar);
                return;
            }
            qrVarA = new qr(qr.e, tr.e);
        } else {
            qrVarA = bsVarB.a();
            if (qrVarA == null) {
                qrVarA = new qr(510, "unknown error");
            }
        }
        urVar.a(qrVarA);
    }
}
