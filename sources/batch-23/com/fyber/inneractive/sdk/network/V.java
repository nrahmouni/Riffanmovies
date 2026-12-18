package com.fyber.inneractive.sdk.network;

import android.content.Context;
import com.fyber.inneractive.sdk.external.InvalidAppIdException;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.FileOutputStream;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class V extends U {
    public final Context p;
    public final com.fyber.inneractive.sdk.cache.a q;
    public D r;

    @Override // com.fyber.inneractive.sdk.network.U
    public O a(l lVar, Map map, int i) throws Exception {
        O o = new O();
        try {
            String string = com.fyber.inneractive.sdk.util.t.a(lVar.c).toString();
            o.a = this.q.a(string);
            o.b = string;
            return o;
        } catch (Exception e) {
            IAlog.a("failed parse cacheable network request", e, new Object[0]);
            if (e instanceof InvalidAppIdException) {
                throw e;
            }
            throw new N(e);
        }
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final int e() {
        return 0;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final boolean s() {
        return false;
    }

    public V(E e, Context context, com.fyber.inneractive.sdk.cache.a aVar) {
        super(e, G.c.a(), null);
        this.p = context;
        this.q = aVar;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final String f() {
        return this.q.c();
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final a g() {
        D d = new D(this.p, this.q);
        this.r = d;
        com.fyber.inneractive.sdk.cache.l lVarA = d.a();
        String str = lVarA.b;
        Object obj = lVarA.a;
        this.q.c();
        return new a(obj, str);
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final M k() {
        return M.GET;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final g0 m() {
        return g0.LOW;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final String p() {
        return this.q.a();
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final void a(O o, String str, String str2) {
        Exception e;
        boolean z;
        D d = this.r;
        if (d != null) {
            if (d.c == null) {
                d.c = d.a.getSharedPreferences("IAConfigurationPreferences", 0);
            }
            d.c.edit().putString(d.b.b(), str2).apply();
            if (o == null || o.b.isEmpty() || str.isEmpty()) {
                return;
            }
            D d2 = this.r;
            String str3 = o.b;
            d2.getClass();
            boolean z2 = true;
            IAlog.a("caching file %s", new Object[]{str});
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    fileOutputStreamOpenFileOutput = d2.a.openFileOutput(str, 0);
                    fileOutputStreamOpenFileOutput.write(str3.getBytes());
                    try {
                        IAlog.a("File cached successfully", new Object[0]);
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (Exception e2) {
                            IAlog.f("Failed closing cache file: %s", new Object[]{e2.getMessage()});
                        }
                    } catch (Exception e3) {
                        e = e3;
                        z = true;
                        IAlog.f("Failed caching file: %s", new Object[]{e.getMessage()});
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (Exception e4) {
                                IAlog.f("Failed closing cache file: %s", new Object[]{e4.getMessage()});
                            }
                        }
                        z2 = z;
                    }
                } catch (Throwable th) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (Exception e5) {
                            IAlog.f("Failed closing cache file: %s", new Object[]{e5.getMessage()});
                        }
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                z = false;
            }
            if (!z2) {
                IAlog.b("Failed to cache file", new Object[0]);
            } else {
                this.q.a(o.a);
            }
        }
    }
}
