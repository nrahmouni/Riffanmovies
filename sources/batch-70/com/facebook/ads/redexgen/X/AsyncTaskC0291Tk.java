package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.facebook.ads.internal.util.common.Preconditions;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AsyncTaskC0291Tk extends AsyncTask<Void, Void, String> {
    public static byte[] A05;
    public U3 A00;
    public final SQ A01;
    public final AbstractC0288Tg<String> A02;
    public final InterfaceC0301Tu<UP> A03;
    public final UP A04;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 12);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{20, 89, 110, 110, 115, 110, 60, 113, 121, 111, 111, 125, 123, 121, 60, 127, 125, 114, 114, 115, 104, 60, 126, 121, 60, 114, 105, 112, 112, 99, 64, 72, 72, 70, 65, 72, 15, 74, 89, 74, 65, 91, 21, 15, 102, 113, 119, 123, 102, 112, 75, 112, 117, 96, 117, 118, 117, 103, 113};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Tg != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Tu != com.facebook.ads.internal.eventstorage.record.RecordDatabase<com.facebook.ads.internal.logging.AdEvent> */
    public AsyncTaskC0291Tk(UP up, AbstractC0288Tg<String> abstractC0288Tg, InterfaceC0301Tu<UP> interfaceC0301Tu, SQ sq) {
        this.A04 = up;
        this.A03 = interfaceC0301Tu;
        this.A02 = abstractC0288Tg;
        this.A01 = sq;
    }

    private final String A01(Void... voidArr) throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return null;
        }
        String string = null;
        try {
            try {
                string = UUID.randomUUID().toString();
                this.A01.A08().A9v(this.A04.A06().toString());
                if (TextUtils.isEmpty(this.A04.A08())) {
                    return null;
                }
                if (this.A01.A05().AAF()) {
                    String str = A00(29, 15, 35) + this.A04.A06().toString() + A00(0, 1, 56) + this.A04.A09().toString();
                }
                this.A03.AJW(C0347Vp.A07(this.A01, string, this.A04));
                return string;
            } catch (U3 e) {
                this.A00 = e;
                this.A01.A08().AAy(A00(44, 15, 24), AbstractC0277Sv.A2N, new C0278Sw(e));
            }
        } catch (Throwable th) {
            AbstractC0343Vl.A00(th, this);
            return null;
        }
    }

    private final void A03(String str) throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return;
        }
        try {
            if (this.A00 == null) {
                this.A02.A02(str);
            } else {
                this.A02.A01(0, (String) Preconditions.checkNotNull(this.A00.getMessage(), A00(1, 28, 16)));
            }
        } catch (Throwable th) {
            AbstractC0343Vl.A00(th, this);
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ String doInBackground(Void[] voidArr) throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return null;
        }
        try {
            return A01(voidArr);
        } catch (Throwable th) {
            AbstractC0343Vl.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(String str) throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return;
        }
        try {
            A03(str);
        } catch (Throwable th) {
            AbstractC0343Vl.A00(th, this);
        }
    }
}
