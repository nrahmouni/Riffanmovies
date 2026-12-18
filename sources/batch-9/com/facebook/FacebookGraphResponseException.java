package com.facebook;

import o1.z;
import wh.p;

/* JADX INFO: compiled from: FacebookGraphResponseException.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FacebookGraphResponseException extends FacebookException {
    private final z graphResponse;

    public final z getGraphResponse() {
        return this.graphResponse;
    }

    @Override // java.lang.Throwable
    public String toString() {
        z zVar = this.graphResponse;
        FacebookRequestError facebookRequestErrorB = zVar == null ? null : zVar.b();
        StringBuilder sb = new StringBuilder();
        sb.append("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(" ");
        }
        if (facebookRequestErrorB != null) {
            sb.append("httpResponseCode: ");
            sb.append(facebookRequestErrorB.f());
            sb.append(", facebookErrorCode: ");
            sb.append(facebookRequestErrorB.b());
            sb.append(", facebookErrorType: ");
            sb.append(facebookRequestErrorB.d());
            sb.append(", message: ");
            sb.append(facebookRequestErrorB.c());
            sb.append("}");
        }
        String string = sb.toString();
        p.f(string, "errorStringBuilder.toString()");
        return string;
    }

    public FacebookGraphResponseException(z zVar, String str) {
        super(str);
        this.graphResponse = zVar;
    }
}
