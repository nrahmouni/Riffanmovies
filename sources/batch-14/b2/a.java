package b2;

import a6.b;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import androidx.appcompat.view.menu.CascadingMenuPopup;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.j0;
import com.facebook.internal.q;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import fi.y;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import o1.t;
import org.json.JSONObject;
import w5.f;
import wh.p;

/* JADX INFO: compiled from: DeviceRequestsHelper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f16b = a.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, NsdManager.RegistrationListener> f17c = new HashMap<>();

    /* JADX INFO: renamed from: b2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceRequestsHelper.kt */
    public static final class C0002a implements NsdManager.RegistrationListener {
        public final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f18b;

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
            p.g(nsdServiceInfo, "serviceInfo");
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i) {
            p.g(nsdServiceInfo, "serviceInfo");
        }

        public C0002a(String str, String str2) {
            this.a = str;
            this.f18b = str2;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i) {
            p.g(nsdServiceInfo, "serviceInfo");
            a aVar = a.a;
            a.a(this.f18b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
            p.g(nsdServiceInfo, "NsdServiceInfo");
            if (p.b(this.a, nsdServiceInfo.getServiceName())) {
                return;
            }
            a aVar = a.a;
            a.a(this.f18b);
        }
    }

    public static final void a(String str) {
        if (g2.a.d(a.class)) {
            return;
        }
        try {
            a.b(str);
        } catch (Throwable th) {
            g2.a.b(th, a.class);
        }
    }

    public static final Bitmap c(String str) {
        Bitmap bitmap = null;
        if (g2.a.d(a.class)) {
            return null;
        }
        try {
            EnumMap enumMap = new EnumMap(EncodeHintType.class);
            enumMap.put(EncodeHintType.MARGIN, 2);
            try {
                b bVarA = new f().a(str, BarcodeFormat.QR_CODE, CascadingMenuPopup.SUBMENU_TIMEOUT_MS, CascadingMenuPopup.SUBMENU_TIMEOUT_MS, enumMap);
                int iG = bVarA.g();
                int iJ = bVarA.j();
                int[] iArr = new int[iG * iJ];
                if (iG > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        int i3 = i * iJ;
                        if (iJ > 0) {
                            int i4 = 0;
                            while (true) {
                                int i5 = i4 + 1;
                                iArr[i3 + i4] = bVarA.d(i4, i) ? -16777216 : -1;
                                if (i5 >= iJ) {
                                    break;
                                }
                                i4 = i5;
                            }
                        }
                        if (i2 >= iG) {
                            break;
                        }
                        i = i2;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iJ, iG, Bitmap.Config.ARGB_8888);
                try {
                    bitmapCreateBitmap.setPixels(iArr, 0, iJ, 0, 0, iJ, iG);
                    return bitmapCreateBitmap;
                } catch (WriterException unused) {
                    bitmap = bitmapCreateBitmap;
                    return bitmap;
                }
            } catch (WriterException unused2) {
            }
        } catch (Throwable th) {
            g2.a.b(th, a.class);
            return null;
        }
    }

    public static final String d(Map<String, String> map) {
        if (g2.a.d(a.class)) {
            return null;
        }
        try {
            if (map == null) {
                map = new HashMap<>();
            }
            String str = Build.DEVICE;
            p.f(str, "DEVICE");
            map.put("device", str);
            String str2 = Build.MODEL;
            p.f(str2, "MODEL");
            map.put("model", str2);
            String string = new JSONObject(map).toString();
            p.f(string, "JSONObject(deviceInfo as Map<*, *>).toString()");
            return string;
        } catch (Throwable th) {
            g2.a.b(th, a.class);
            return null;
        }
    }

    public static final boolean e() {
        if (g2.a.d(a.class)) {
            return false;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            q qVarF = FetchedAppSettingsManager.f(t.m());
            return qVarF != null && qVarF.j().contains(SmartLoginOption.Enabled);
        } catch (Throwable th) {
            g2.a.b(th, a.class);
            return false;
        }
    }

    public static final boolean f(String str) {
        if (g2.a.d(a.class)) {
            return false;
        }
        try {
            if (e()) {
                return a.g(str);
            }
            return false;
        } catch (Throwable th) {
            g2.a.b(th, a.class);
            return false;
        }
    }

    @TargetApi(16)
    public final void b(String str) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            NsdManager.RegistrationListener registrationListener = f17c.get(str);
            if (registrationListener != null) {
                Object systemService = t.l().getSystemService("servicediscovery");
                if (systemService != null) {
                    try {
                        ((NsdManager) systemService).unregisterService(registrationListener);
                    } catch (IllegalArgumentException e) {
                        j0 j0Var = j0.a;
                        j0.d0(f16b, e);
                    }
                    f17c.remove(str);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    @TargetApi(16)
    public final boolean g(String str) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            HashMap<String, NsdManager.RegistrationListener> map = f17c;
            if (map.containsKey(str)) {
                return true;
            }
            String str2 = "fbsdk_" + p.p("android-", y.J(t.B(), '.', '|', false, 4, null)) + '_' + ((Object) str);
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = t.l().getSystemService("servicediscovery");
            if (systemService != null) {
                C0002a c0002a = new C0002a(str2, str);
                map.put(str, c0002a);
                ((NsdManager) systemService).registerService(nsdServiceInfo, 1, c0002a);
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }
}
