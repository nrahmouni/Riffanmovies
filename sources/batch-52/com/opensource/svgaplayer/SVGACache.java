package com.opensource.svgaplayer;

import android.content.Context;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.File;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: SVGACache.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class SVGACache {
    public static final SVGACache c = new SVGACache();
    public static Type a = Type.DEFAULT;
    public static String b = "/";

    /* JADX INFO: compiled from: SVGACache.kt */
    public enum Type {
        DEFAULT,
        FILE
    }

    public final File a(String str) {
        p.h(str, MimeTypes.BASE_TYPE_AUDIO);
        return new File(b + str + ".mp3");
    }

    public final File b(String str) {
        p.h(str, "cacheKey");
        return new File(b + str + '/');
    }

    public final String c(String str) throws NoSuchAlgorithmException {
        p.h(str, "str");
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        Charset charsetForName = Charset.forName("UTF-8");
        p.c(charsetForName, "Charset.forName(charsetName)");
        byte[] bytes = str.getBytes(charsetForName);
        p.c(bytes, "(this as java.lang.String).getBytes(charset)");
        messageDigest.update(bytes);
        String string = "";
        for (byte b2 : messageDigest.digest()) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            v vVar = v.a;
            String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1));
            p.c(str2, "java.lang.String.format(format, *args)");
            sb.append(str2);
            string = sb.toString();
        }
        return string;
    }

    public final String d(URL url) {
        p.h(url, "url");
        String string = url.toString();
        p.c(string, "url.toString()");
        return c(string);
    }

    public final File e(String str) {
        p.h(str, "cacheKey");
        return new File(b + str + ".svga");
    }

    public final boolean f(String str) {
        p.h(str, "cacheKey");
        return (g() ? b(str) : e(str)).exists();
    }

    public final boolean g() {
        return a == Type.DEFAULT;
    }

    public final boolean h() {
        return !p.b("/", b);
    }

    public final void i(Context context) {
        j(context, Type.DEFAULT);
    }

    public final void j(Context context, Type type) {
        p.h(type, "type");
        if (h() || context == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        File cacheDir = context.getCacheDir();
        p.c(cacheDir, "context.cacheDir");
        sb.append(cacheDir.getAbsolutePath());
        sb.append("/svga/");
        b = sb.toString();
        File file = new File(b);
        if (!(!file.exists())) {
            file = null;
        }
        if (file != null) {
            file.mkdir();
        }
        a = type;
    }
}
