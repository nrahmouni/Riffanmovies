package w1;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.x;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.q;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;
import o1.t;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: AutomaticAnalyticsLogger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class h {
    public static final h a = new h();
    public static final String b = h.class.getCanonicalName();
    public static final x c = new x(t.l());

    /* JADX INFO: compiled from: AutomaticAnalyticsLogger.kt */
    public static final class a {
        public BigDecimal a;
        public Currency b;
        public Bundle c;

        public a(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
            p.g(bigDecimal, "purchaseAmount");
            p.g(currency, "currency");
            p.g(bundle, "param");
            this.a = bigDecimal;
            this.b = currency;
            this.c = bundle;
        }

        public final Currency a() {
            return this.b;
        }

        public final Bundle b() {
            return this.c;
        }

        public final BigDecimal c() {
            return this.a;
        }
    }

    public static final void f(String str, String str2, boolean z) {
        a aVarA;
        p.g(str, "purchase");
        p.g(str2, "skuDetails");
        if (c() && (aVarA = a.a(str, str2)) != null) {
            boolean z2 = false;
            if (z) {
                com.facebook.internal.p pVar = com.facebook.internal.p.a;
                if (com.facebook.internal.p.d("app_events_if_auto_log_subs", t.m(), false)) {
                    z2 = true;
                }
            }
            if (z2) {
                c.i(u1.i.a.m(str2) ? "StartTrial" : "Subscribe", aVarA.c(), aVarA.a(), aVarA.b());
            } else {
                c.j(aVarA.c(), aVarA.a(), aVarA.b());
            }
        }
    }

    public final a a(String str, String str2) {
        return b(str, str2, new HashMap());
    }

    public final a b(String str, String str2, Map<String, String> map) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            boolean z = true;
            Bundle bundle = new Bundle(1);
            bundle.putCharSequence("fb_iap_product_id", jSONObject.getString("productId"));
            bundle.putCharSequence("fb_iap_purchase_time", jSONObject.getString("purchaseTime"));
            bundle.putCharSequence("fb_iap_purchase_token", jSONObject.getString("purchaseToken"));
            bundle.putCharSequence("fb_iap_package_name", jSONObject.optString("packageName"));
            bundle.putCharSequence("fb_iap_product_title", jSONObject2.optString("title"));
            bundle.putCharSequence("fb_iap_product_description", jSONObject2.optString("description"));
            String strOptString = jSONObject2.optString("type");
            bundle.putCharSequence("fb_iap_product_type", strOptString);
            if (p.b(strOptString, "subs")) {
                bundle.putCharSequence("fb_iap_subs_auto_renewing", Boolean.toString(jSONObject.optBoolean("autoRenewing", false)));
                bundle.putCharSequence("fb_iap_subs_period", jSONObject2.optString("subscriptionPeriod"));
                bundle.putCharSequence("fb_free_trial_period", jSONObject2.optString("freeTrialPeriod"));
                String strOptString2 = jSONObject2.optString("introductoryPriceCycles");
                p.f(strOptString2, "introductoryPriceCycles");
                if (strOptString2.length() != 0) {
                    z = false;
                }
                if (!z) {
                    bundle.putCharSequence("fb_intro_price_amount_micros", jSONObject2.optString("introductoryPriceAmountMicros"));
                    bundle.putCharSequence("fb_intro_price_cycles", strOptString2);
                }
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putCharSequence(entry.getKey(), entry.getValue());
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
            p.f(currency, "getInstance(skuDetailsJSON.getString(\"price_currency_code\"))");
            return new a(bigDecimal, currency, bundle);
        } catch (JSONException e) {
            Log.e(b, "Error parsing in-app subscription data.", e);
            return null;
        }
    }

    public static final boolean c() {
        q qVarF = FetchedAppSettingsManager.f(t.m());
        if (qVarF != null && t.p() && qVarF.e()) {
            return true;
        }
        return false;
    }

    public static final void d() {
        Context contextL = t.l();
        String strM = t.m();
        if (t.p()) {
            if (contextL instanceof Application) {
                AppEventsLogger.b.b((Application) contextL, strM);
            } else {
                Log.w(b, "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
            }
        }
    }

    public static final void e(String str, long j) {
        Context contextL = t.l();
        q qVarN = FetchedAppSettingsManager.n(t.m(), false);
        if (qVarN != null && qVarN.a() && j > 0) {
            x xVar = new x(contextL);
            Bundle bundle = new Bundle(1);
            bundle.putCharSequence("fb_aa_time_spent_view_name", str);
            xVar.c("fb_aa_time_spent_on_view", j, bundle);
        }
    }
}
