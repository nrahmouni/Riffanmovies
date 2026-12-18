package com.facebook.video.heroplayer.exocustom;

import android.database.Cursor;
import android.util.Log;
import android.util.Pair;
import com.facebook.ads.redexgen.X.SZ;
import com.facebook.ads.redexgen.X.Tg;
import com.facebook.ads.redexgen.X.UP;
import com.facebook.ads.redexgen.X.WO;
import com.facebook.ads.redexgen.X.XG;
import com.facebook.ads.redexgen.X.cs;
import com.facebook.ads.redexgen.X.ct;
import com.facebook.ads.redexgen.X.cu;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6J, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C6J implements WO {
    public static byte[] A03;
    public static String[] A04 = {"u3ex4KQMIW041lf", "3AptpGjhH", "gmUldlaQs1iDW8SjyulR1SveXx4W0WHx", "1qDQcvNZxrP96rda7KCur1LyuVNWU8kp", "CAWPS90lsy", "t8qLCZBFlDEhGKoHyGYF6SljofbMSV", "olmaGtOYwcY5nta5it0d5AQEWYClhN", "QuuHkAQHaV7iF"};
    public boolean A00 = true;
    public final cu A01;
    public final SZ A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A03 = new byte[]{-37, -7, 6, -65, 12, -72, -4, -3, 4, -3, 12, -3, -72, -7, 12, 12, -3, 5, 8, 12, 11, -72, -3, 16, -5, -3, -3, -4, -3, -4, -72, -3, 14, -3, 6, 12, 11, -58, -87, -84, -66, -79, -84, -1, 18, 18, 3, 11, 14, 18, 8, 5, 24, 5, -75, -80, -33, -47, -33, -33, -43, -37, -38, -53, -43, -48, -51, -65, -51, -51, -61, -55, -56, -71, -50, -61, -57, -65, 18, 7, 11, 3, 3, -2, -6, -12, -3, -18, -8, -13, -18, -13, -22, -33};
    }

    static {
        A04();
    }

    public C6J(cu cuVar) {
        this.A01 = cuVar;
        this.A02 = new SZ(cuVar);
    }

    private JSONArray A01(Cursor cursor) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        cursor.moveToPosition(-1);
        while (cursor.moveToNext()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(54, 2, 12), cursor.getString(ct.A04.A00));
            jSONObject.put(A00(82, 8, 79), cursor.getString(ct.A09.A00));
            jSONObject.put(A00(90, 4, 58), cursor.getString(ct.A0A.A00));
            jSONObject.put(A00(78, 4, 94), XG.A03(cursor.getDouble(ct.A08.A00)));
            jSONObject.put(A00(66, 12, 26), XG.A03(cursor.getDouble(ct.A07.A00)));
            jSONObject.put(A00(56, 10, 44), cursor.getString(ct.A06.A00));
            String string = cursor.getString(ct.A03.A00);
            jSONObject.put(A00(50, 4, 100), string != null ? new JSONObject(string) : new JSONObject());
            jSONObject.put(A00(43, 7, 94), cursor.getString(ct.A02.A00));
            jSONObject.put(A00(38, 5, 8), this.A01.A04().A8F());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    private JSONArray A02(Cursor cursor) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        cursor.moveToPosition(-1);
        while (cursor.moveToNext()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(54, 2, 12), cursor.getString(2));
            jSONObject.put(A00(82, 8, 79), cursor.getString(0));
            jSONObject.put(A00(90, 4, 58), cursor.getString(4));
            jSONObject.put(A00(78, 4, 94), XG.A03(cursor.getDouble(5)));
            jSONObject.put(A00(66, 12, 26), XG.A03(cursor.getDouble(6)));
            jSONObject.put(A00(56, 10, 44), cursor.getString(7));
            String string = cursor.getString(8);
            jSONObject.put(A00(50, 4, 100), string != null ? new JSONObject(string) : new JSONObject());
            jSONObject.put(A00(43, 7, 94), cursor.getString(9));
            jSONObject.put(A00(38, 5, 8), this.A01.A04().A8F());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public static JSONObject A03(Cursor cursor) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        while (cursor.moveToNext()) {
            jSONObject.put(cursor.getString(cs.A03.A00), cursor.getString(cs.A02.A00));
        }
        return jSONObject;
    }

    public final int A4s(int i) {
        int iA08 = 0;
        if (i > -1) {
            try {
                iA08 = this.A02.A08(i);
            } catch (Exception e) {
                if (this.A01.A05().AAF()) {
                    Log.e(WO.A00, A00(0, 38, 88), e);
                }
            }
        }
        this.A02.A0I();
        if (this.A00) {
            this.A02.A0J();
        }
        return iA08;
    }

    public final void A4t() {
        this.A02.A0H();
    }

    public final boolean A5i(String str) {
        return this.A02.A0K(str);
    }

    public final JSONArray A6k() {
        Cursor cursorA0A = null;
        try {
            cursorA0A = this.A02.A0A();
            JSONArray jSONArrayA01 = null;
            if (cursorA0A.getCount() > 0) {
                jSONArrayA01 = A01(cursorA0A);
            }
            return jSONArrayA01;
        } catch (JSONException unused) {
        } finally {
            if (cursorA0A != null) {
                cursorA0A.close();
            }
        }
    }

    public final JSONObject A6l() {
        Cursor cursorA0B = null;
        try {
            cursorA0B = this.A02.A0B();
            JSONObject jSONObjectA03 = null;
            if (cursorA0B.getCount() > 0) {
                jSONObjectA03 = A03(cursorA0B);
            }
            return jSONObjectA03;
        } catch (JSONException unused) {
        } finally {
            if (cursorA0B != null) {
                cursorA0B.close();
            }
        }
    }

    public final int A7u() {
        Cursor cursorA09 = null;
        try {
            cursorA09 = this.A02.A09();
            return cursorA09.moveToFirst() ? cursorA09.getInt(0) : 0;
        } finally {
            if (cursorA09 != null) {
                cursorA09.close();
            }
        }
    }

    public final String A7x(String str) {
        String string = null;
        Cursor cursorA0D = this.A02.A0D(str);
        if (cursorA0D != null) {
            boolean zMoveToNext = cursorA0D.moveToNext();
            String[] strArr = A04;
            String str2 = strArr[4];
            String eventType = strArr[0];
            if (str2.length() == eventType.length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[4] = "rCLG4kGmKo";
            strArr2[0] = "2rihfjjJxsL3teC";
            if (zMoveToNext && cursorA0D.getCount() > 0) {
                String eventType2 = ct.A0A.A01;
                string = cursorA0D.getString(cursorA0D.getColumnIndex(eventType2));
            }
            cursorA0D.close();
        }
        return string;
    }

    public final Pair<JSONObject, JSONArray> A9A(int i) {
        Cursor cursorA0C = null;
        try {
            cursorA0C = this.A02.A0C(i);
            JSONArray events = null;
            JSONObject tokens = null;
            if (cursorA0C.getCount() > 0) {
                tokens = A03(cursorA0C);
                events = A02(cursorA0C);
            }
            return new Pair<>(tokens, events);
        } catch (JSONException unused) {
            return new Pair<>(null, null);
        } finally {
            if (cursorA0C != null) {
                cursorA0C.close();
            }
        }
    }

    public final boolean A9x(String str) {
        return this.A02.A0L(str);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Tg != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    public final void AKL(UP up, Tg<String> tg) {
        this.A02.A0G(up.A08(), up.A05().A00, up.A06().toString(), up.A04(), up.A03(), up.A07(), up.A09(), tg);
    }
}
