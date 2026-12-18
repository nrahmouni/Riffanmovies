package com.facebook.login;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import jh.b0;
import kotlin.random.Random;
import kotlin.text.Regex;
import o1.t;

/* JADX INFO: compiled from: PKCEUtil.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class s {
    public static final s a = new s();

    public static final boolean d(String str) {
        if ((str == null || str.length() == 0) || str.length() < 43 || str.length() > 128) {
            return false;
        }
        return new Regex("^[-._~A-Za-z0-9]+$").matches(str);
    }

    public static final GraphRequest a(String str, String str2, String str3) {
        wh.p.g(str, "authorizationCode");
        wh.p.g(str2, "redirectUri");
        wh.p.g(str3, "codeVerifier");
        Bundle bundle = new Bundle();
        bundle.putString("code", str);
        bundle.putString("client_id", t.m());
        bundle.putString("redirect_uri", str2);
        bundle.putString("code_verifier", str3);
        GraphRequest graphRequestX = GraphRequest.n.x(null, "oauth/access_token", null);
        graphRequestX.F(HttpMethod.GET);
        graphRequestX.G(bundle);
        return graphRequestX;
    }

    public static final String b(String str, CodeChallengeMethod codeChallengeMethod) throws FacebookException {
        wh.p.g(str, "codeVerifier");
        wh.p.g(codeChallengeMethod, "codeChallengeMethod");
        if (!d(str)) {
            throw new FacebookException("Invalid Code Verifier.");
        }
        if (codeChallengeMethod == CodeChallengeMethod.PLAIN) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(fi.c.f);
            wh.p.f(bytes, "(this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            wh.p.f(strEncodeToString, "{\n      // try to generate challenge with S256\n      val bytes: ByteArray = codeVerifier.toByteArray(Charsets.US_ASCII)\n      val messageDigest = MessageDigest.getInstance(\"SHA-256\")\n      messageDigest.update(bytes, 0, bytes.size)\n      val digest = messageDigest.digest()\n\n      Base64.encodeToString(digest, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)\n    }");
            return strEncodeToString;
        } catch (Exception e) {
            throw new FacebookException(e);
        }
    }

    public static final String c() {
        int i = ci.i.i(new ci.g(43, 128), Random.Default);
        List listO0 = b0.o0(b0.o0(b0.o0(b0.o0(b0.n0(b0.m0(new ci.c('a', 'z'), new ci.c('A', 'Z')), new ci.c('0', '9')), '-'), '.'), '_'), '~');
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(Character.valueOf(((Character) b0.p0(listO0, Random.Default)).charValue()));
        }
        return b0.f0(arrayList, "", null, null, 0, null, null, 62, null);
    }
}
