package com.inmobi.media;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class H6 extends l9 {
    public final z6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H6(String str, z6 z6Var) {
        super("POST", str, null, true, null, "application/json", 64);
        wh.p.g(str, "url");
        wh.p.g(z6Var, "data");
        this.y = z6Var;
    }

    public static String a(String str) {
        File file = new File(str);
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append('\n');
            }
            bufferedReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        String string = sb.toString();
        wh.p.f(string, "toString(...)");
        return string;
    }

    public final void f() {
        super.f();
        ((l9) this).t = false;
        ((l9) this).u = false;
        ((l9) this).x = false;
        try {
            ((l9) this).l = new JSONObject(a(this.y.a));
        } catch (FileNotFoundException unused) {
            String str = "File - " + this.y.a + " not found";
            m9 m9Var = new m9();
            m9Var.c = new i9(c4.s, str);
            wh.p.g(m9Var, "response");
            ((l9) this).n = m9Var;
        } catch (IOException unused2) {
            String str2 = "IOException while reading file - " + this.y.a;
            m9 m9Var2 = new m9();
            m9Var2.c = new i9(c4.s, str2);
            wh.p.g(m9Var2, "response");
            ((l9) this).n = m9Var2;
        } catch (JSONException unused3) {
            String str3 = "JSON exception while parsing file - " + this.y.a;
            m9 m9Var3 = new m9();
            m9Var3.c = new i9(c4.s, str3);
            wh.p.g(m9Var3, "response");
            ((l9) this).n = m9Var3;
        }
    }
}
