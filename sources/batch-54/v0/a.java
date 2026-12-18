package v0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.digitalturbine.ignite.authenticator.events.d;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import l0.b;
import org.json.JSONArray;
import org.json.JSONException;
import t0.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {
    public final SharedPreferences a;
    public final c b = new c();

    public final String a() {
        Throwable e;
        String string = this.a.getString("odt", null);
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            String string2 = jSONArray.getString(0);
            return this.b.b(jSONArray.getString(1), Base64.decode(string2, 0));
        } catch (IOException e2) {
            e = e2;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_EXTRACT_ENCRYPTED_DATA));
            return "";
        } catch (InvalidAlgorithmParameterException e3) {
            e = e3;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_EXTRACT_ENCRYPTED_DATA));
            return "";
        } catch (InvalidKeyException e4) {
            e = e4;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_EXTRACT_ENCRYPTED_DATA));
            return "";
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_EXTRACT_ENCRYPTED_DATA));
            return "";
        } catch (NoSuchPaddingException e6) {
            e = e6;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_EXTRACT_ENCRYPTED_DATA));
            return "";
        } catch (JSONException e7) {
            e = e7;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_EXTRACT_ENCRYPTED_DATA));
            return "";
        } catch (Exception e8) {
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e8, com.digitalturbine.ignite.authenticator.events.c.FAILED_EXTRACT_ENCRYPTED_DATA));
            return "";
        }
    }

    public final void b(String str) {
        Throwable e;
        try {
            Pair pairA = this.b.a(str);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(pairA.first).put(pairA.second);
            this.a.edit().putString("odt", jSONArray.toString()).apply();
        } catch (IOException e2) {
            e = e2;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (InvalidAlgorithmParameterException e3) {
            e = e3;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (InvalidKeyException e4) {
            e = e4;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (NoSuchPaddingException e6) {
            e = e6;
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (Exception e7) {
            b.b(d.ENCRYPTION_EXCEPTION, s0.a.a(e7, com.digitalturbine.ignite.authenticator.events.c.FAILED_STORE_ENCRYPTED_DATA));
        }
    }

    public a(Context context) {
        this.a = context.getSharedPreferences("odt_storage", 0);
    }
}
