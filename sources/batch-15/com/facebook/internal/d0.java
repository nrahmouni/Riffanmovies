package com.facebook.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginTargetApp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: NativeProtocol.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class d0 {
    public static final d0 a;
    public static final String b;
    public static final List<e> c;
    public static final List<e> d;
    public static final Map<String, List<e>> e;
    public static final AtomicBoolean f;
    public static final Integer[] g;

    /* JADX INFO: compiled from: NativeProtocol.kt */
    public static final class b extends e {
        @Override // com.facebook.internal.d0.e
        public String c() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // com.facebook.internal.d0.e
        public String d() {
            return "com.instagram.android";
        }

        @Override // com.facebook.internal.d0.e
        public String e() {
            return "token,signed_request,graph_domain,granted_scopes";
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.kt */
    public static abstract class e {
        public TreeSet<Integer> a;

        /* JADX WARN: Code duplicated, block: B:11:0x001b */
        public final synchronized void a(boolean z) {
            TreeSet<Integer> treeSet;
            if (z || (treeSet = this.a) == null) {
                this.a = d0.b(d0.a, this);
            } else {
                if (!wh.p.b(treeSet == null ? null : Boolean.valueOf(treeSet.isEmpty()), Boolean.FALSE)) {
                    this.a = d0.b(d0.a, this);
                }
            }
            TreeSet<Integer> treeSet2 = this.a;
            if (treeSet2 == null || treeSet2.isEmpty()) {
                f();
            }
        }

        public abstract String c();

        public abstract String d();

        public String e() {
            return "id_token,token,signed_request,graph_domain";
        }

        public void f() {
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0018 */
        public final TreeSet<Integer> b() {
            TreeSet<Integer> treeSet = this.a;
            if (treeSet == null) {
                a(false);
            } else {
                if (!wh.p.b(treeSet == null ? null : Boolean.valueOf(treeSet.isEmpty()), Boolean.FALSE)) {
                    a(false);
                }
            }
            return this.a;
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.kt */
    public static final class f {
        public static final a c = new a(null);
        public e a;
        public int b;

        /* JADX INFO: compiled from: NativeProtocol.kt */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(wh.i iVar) {
                this();
            }

            public final f a(e eVar, int i) {
                f fVar = new f(null);
                fVar.a = eVar;
                fVar.b = i;
                return fVar;
            }

            public final f b() {
                f fVar = new f(null);
                fVar.b = -1;
                return fVar;
            }
        }

        public f() {
        }

        public /* synthetic */ f(wh.i iVar) {
            this();
        }

        public final int c() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.kt */
    public static final class g extends e {
        @Override // com.facebook.internal.d0.e
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.d0.e
        public String d() {
            return "com.facebook.wakizashi";
        }
    }

    public static final Intent j(Context context, String str, Collection<String> collection, String str2, boolean z, boolean z2, DefaultAudience defaultAudience, String str3, String str4, String str5, boolean z3, boolean z4, boolean z5) {
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            wh.p.g(context, "context");
            wh.p.g(str, "applicationId");
            wh.p.g(collection, "permissions");
            wh.p.g(str2, "e2e");
            wh.p.g(defaultAudience, "defaultAudience");
            wh.p.g(str3, "clientState");
            wh.p.g(str4, "authType");
            b bVar = new b();
            return B(context, a.k(bVar, str, collection, str2, z2, defaultAudience, str3, str4, false, str5, z3, LoginTargetApp.INSTAGRAM, z4, z5, "", null, null), bVar);
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final List<Intent> n(Context context, String str, Collection<String> collection, String str2, boolean z, boolean z2, DefaultAudience defaultAudience, String str3, String str4, boolean z3, String str5, boolean z4, boolean z5, boolean z6, String str6, String str7, String str8) {
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            wh.p.g(str, "applicationId");
            wh.p.g(collection, "permissions");
            wh.p.g(str2, "e2e");
            wh.p.g(defaultAudience, "defaultAudience");
            wh.p.g(str3, "clientState");
            wh.p.g(str4, "authType");
            List<e> list = c;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                Intent intentK = a.k((e) it.next(), str, collection, str2, z2, defaultAudience, str3, str4, z3, str5, z4, LoginTargetApp.FACEBOOK, z5, z6, str6, str7, str8);
                if (intentK != null) {
                    arrayList2.add(intentK);
                }
                arrayList = arrayList2;
            }
            return arrayList;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public final Intent k(e eVar, String str, Collection<String> collection, String str2, boolean z, DefaultAudience defaultAudience, String str3, String str4, boolean z2, String str5, boolean z3, LoginTargetApp loginTargetApp, boolean z4, boolean z5, String str6, String str7, String str8) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            String strC = eVar.c();
            if (strC == null) {
                return null;
            }
            Intent intentPutExtra = new Intent().setClassName(eVar.d(), strC).putExtra("client_id", str);
            wh.p.f(intentPutExtra, "Intent()\n            .setClassName(appInfo.getPackage(), activityName)\n            .putExtra(FACEBOOK_PROXY_AUTH_APP_ID_KEY, applicationId)");
            intentPutExtra.putExtra("facebook_sdk_version", o1.t.B());
            if (!j0.Y(collection)) {
                intentPutExtra.putExtra("scope", TextUtils.join(",", collection));
            }
            if (!j0.X(str2)) {
                intentPutExtra.putExtra("e2e", str2);
            }
            intentPutExtra.putExtra("state", str3);
            intentPutExtra.putExtra("response_type", eVar.e());
            intentPutExtra.putExtra("nonce", str6);
            intentPutExtra.putExtra("return_scopes", "true");
            if (z) {
                intentPutExtra.putExtra("default_audience", defaultAudience.getNativeProtocolAudience());
            }
            intentPutExtra.putExtra("legacy_override", o1.t.w());
            intentPutExtra.putExtra("auth_type", str4);
            if (z2) {
                intentPutExtra.putExtra("fail_on_logged_out", true);
            }
            intentPutExtra.putExtra("messenger_page_id", str5);
            intentPutExtra.putExtra("reset_messenger_state", z3);
            if (z4) {
                intentPutExtra.putExtra("fx_app", loginTargetApp.toString());
            }
            if (z5) {
                intentPutExtra.putExtra("skip_dedupe", true);
            }
            return intentPutExtra;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.kt */
    public static final class a extends e {
        @Override // com.facebook.internal.d0.e
        public String d() {
            return "com.facebook.arstudio.player";
        }

        public Void g() {
            return null;
        }

        @Override // com.facebook.internal.d0.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.kt */
    public static final class c extends e {
        @Override // com.facebook.internal.d0.e
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.d0.e
        public String d() {
            return "com.facebook.katana";
        }

        @Override // com.facebook.internal.d0.e
        public void f() {
            if (g()) {
                Log.w(d0.c(), "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
            }
        }

        public final boolean g() {
            if (o1.t.l().getApplicationInfo().targetSdkVersion >= 30) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.kt */
    public static final class d extends e {
        @Override // com.facebook.internal.d0.e
        public String d() {
            return "com.facebook.orca";
        }

        public Void g() {
            return null;
        }

        @Override // com.facebook.internal.d0.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }
    }

    static {
        d0 d0Var = new d0();
        a = d0Var;
        b = d0.class.getName();
        c = d0Var.f();
        d = d0Var.e();
        e = d0Var.d();
        f = new AtomicBoolean(false);
        g = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    public static final void A() {
        if (g2.a.d(d0.class)) {
            return;
        }
        try {
            try {
                Iterator<e> it = c.iterator();
                while (it.hasNext()) {
                    it.next().a(true);
                }
                f.set(false);
            } catch (Throwable th) {
                f.set(false);
                throw th;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, d0.class);
        }
    }

    public static final Intent B(Context context, Intent intent, e eVar) {
        ResolveInfo resolveInfoResolveActivity;
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            wh.p.g(context, "context");
            if (intent == null || (resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null) {
                return null;
            }
            k kVar = k.a;
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            wh.p.f(str, "resolveInfo.activityInfo.packageName");
            if (k.a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final Intent C(Context context, Intent intent, e eVar) {
        ResolveInfo resolveInfoResolveService;
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            wh.p.g(context, "context");
            if (intent == null || (resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0)) == null) {
                return null;
            }
            k kVar = k.a;
            String str = resolveInfoResolveService.serviceInfo.packageName;
            wh.p.f(str, "resolveInfo.serviceInfo.packageName");
            if (k.a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final /* synthetic */ TreeSet b(d0 d0Var, e eVar) {
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            return d0Var.o(eVar);
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final /* synthetic */ String c() {
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            return b;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final int h(TreeSet<Integer> treeSet, int i, int[] iArr) {
        if (g2.a.d(d0.class)) {
            return 0;
        }
        try {
            wh.p.g(iArr, "versionSpec");
            if (treeSet == null) {
                return -1;
            }
            int length = iArr.length - 1;
            Iterator<Integer> itDescendingIterator = treeSet.descendingIterator();
            int iMax = -1;
            while (itDescendingIterator.hasNext()) {
                Integer next = itDescendingIterator.next();
                wh.p.f(next, "fbAppVersion");
                iMax = Math.max(iMax, next.intValue());
                while (length >= 0 && iArr[length] > next.intValue()) {
                    length--;
                }
                if (length < 0) {
                    return -1;
                }
                if (iArr[length] == next.intValue()) {
                    if (length % 2 == 0) {
                        return Math.min(iMax, i);
                    }
                    return -1;
                }
            }
            return -1;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return 0;
        }
    }

    public static final Bundle i(FacebookException facebookException) {
        if (g2.a.d(d0.class) || facebookException == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("error_description", facebookException.toString());
            if (facebookException instanceof FacebookOperationCanceledException) {
                bundle.putString("error_type", "UserCanceled");
            }
            return bundle;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final Intent l(Context context) {
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            wh.p.g(context, "context");
            for (e eVar : c) {
                Intent intentC = C(context, new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(eVar.d()).addCategory("android.intent.category.DEFAULT"), eVar);
                if (intentC != null) {
                    return intentC;
                }
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final Intent m(Intent intent, Bundle bundle, FacebookException facebookException) {
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            wh.p.g(intent, "requestIntent");
            UUID uuidQ = q(intent);
            if (uuidQ == null) {
                return null;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", w(intent));
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", uuidQ.toString());
            if (facebookException != null) {
                bundle2.putBundle("error", i(facebookException));
            }
            intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle != null) {
                intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
            }
            return intent2;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final Bundle p(Intent intent) {
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            wh.p.g(intent, "intent");
            if (y(w(intent))) {
                return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final UUID q(Intent intent) {
        String stringExtra;
        if (g2.a.d(d0.class) || intent == null) {
            return null;
        }
        try {
            if (y(w(intent))) {
                Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
            } else {
                stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
            }
            if (stringExtra == null) {
                return null;
            }
            try {
                return UUID.fromString(stringExtra);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final FacebookException r(Bundle bundle) {
        if (g2.a.d(d0.class) || bundle == null) {
            return null;
        }
        try {
            String string = bundle.getString("error_type");
            if (string == null) {
                string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
            }
            String string2 = bundle.getString("error_description");
            if (string2 == null) {
                string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
            }
            return (string == null || !fi.y.B(string, "UserCanceled", true)) ? new FacebookException(string2) : new FacebookOperationCanceledException(string2);
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final int t(int i) {
        if (g2.a.d(d0.class)) {
            return 0;
        }
        try {
            return a.s(c, new int[]{i}).c();
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return 0;
        }
    }

    public static final int u() {
        if (g2.a.d(d0.class)) {
            return 0;
        }
        try {
            return g[0].intValue();
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return 0;
        }
    }

    public static final Bundle v(Intent intent) {
        if (g2.a.d(d0.class)) {
            return null;
        }
        try {
            wh.p.g(intent, "intent");
            return !y(w(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return null;
        }
    }

    public static final int w(Intent intent) {
        if (g2.a.d(d0.class)) {
            return 0;
        }
        try {
            wh.p.g(intent, "intent");
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return 0;
        }
    }

    public static final boolean x(Intent intent) {
        if (g2.a.d(d0.class)) {
            return false;
        }
        try {
            wh.p.g(intent, "resultIntent");
            Bundle bundleP = p(intent);
            Boolean boolValueOf = bundleP == null ? null : Boolean.valueOf(bundleP.containsKey("error"));
            return boolValueOf == null ? intent.hasExtra("com.facebook.platform.status.ERROR_TYPE") : boolValueOf.booleanValue();
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return false;
        }
    }

    public static final boolean y(int i) {
        if (g2.a.d(d0.class)) {
            return false;
        }
        try {
            return jh.n.v(g, Integer.valueOf(i)) && i >= 20140701;
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
            return false;
        }
    }

    public static final void z() {
        if (g2.a.d(d0.class)) {
            return;
        }
        try {
            if (f.compareAndSet(false, true)) {
                o1.t.t().execute(new Runnable() { // from class: com.facebook.internal.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        d0.A();
                    }
                });
            }
        } catch (Throwable th) {
            g2.a.b(th, d0.class);
        }
    }

    public final TreeSet<Integer> o(e eVar) {
        Throwable th;
        Cursor cursor;
        ProviderInfo providerInfoResolveContentProvider;
        Cursor cursorQuery;
        if (g2.a.d(this)) {
            return null;
        }
        try {
            TreeSet<Integer> treeSet = new TreeSet<>();
            ContentResolver contentResolver = o1.t.l().getContentResolver();
            String[] strArr = {"version"};
            Uri uriG = g(eVar);
            try {
                try {
                    providerInfoResolveContentProvider = o1.t.l().getPackageManager().resolveContentProvider(wh.p.p(eVar.d(), ".provider.PlatformProvider"), 0);
                } catch (RuntimeException e2) {
                    Log.e(b, "Failed to query content resolver.", e2);
                    providerInfoResolveContentProvider = null;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        try {
                            try {
                                cursorQuery = contentResolver.query(uriG, strArr, null, null, null);
                            } catch (NullPointerException unused) {
                                Log.e(b, "Failed to query content resolver.");
                                cursorQuery = null;
                            }
                        } catch (IllegalArgumentException unused2) {
                            Log.e(b, "Failed to query content resolver.");
                            cursorQuery = null;
                        }
                    } catch (SecurityException unused3) {
                        Log.e(b, "Failed to query content resolver.");
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                            } catch (Throwable th2) {
                                cursor = cursorQuery;
                                th = th2;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeSet;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (Throwable th4) {
            g2.a.b(th4, this);
            return null;
        }
    }

    public final Map<String, List<e>> d() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new d());
            List<e> list = c;
            map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", list);
            map.put("com.facebook.platform.action.request.FEED_DIALOG", list);
            map.put("com.facebook.platform.action.request.LIKE_DIALOG", list);
            map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", list);
            map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.CAMERA_EFFECT", d);
            map.put("com.facebook.platform.action.request.SHARE_STORY", list);
            return map;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final List<e> e() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            ArrayList arrayListD = jh.s.d(new e[]{new a()});
            arrayListD.addAll(f());
            return arrayListD;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final List<e> f() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            return jh.s.d(new e[]{new c(), new g()});
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final Uri g(e eVar) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            Uri uri = Uri.parse("content://" + eVar.d() + ".provider.PlatformProvider/versions");
            wh.p.f(uri, "parse(CONTENT_SCHEME + appInfo.getPackage() + PLATFORM_PROVIDER_VERSIONS)");
            return uri;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final f s(List<? extends e> list, int[] iArr) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            z();
            if (list == null) {
                return f.c.b();
            }
            for (e eVar : list) {
                int iH = h(eVar.b(), u(), iArr);
                if (iH != -1) {
                    return f.c.a(eVar, iH);
                }
            }
            return f.c.b();
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }
}
