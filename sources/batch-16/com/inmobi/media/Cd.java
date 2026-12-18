package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Cd {
    public L3 a;
    public final Bd b;

    public final InputStream a(String str, f5 f5Var) {
        wh.p.g(str, "url");
        L3 l3 = this.a;
        if (l3 == null) {
            if (f5Var != null) {
                ((g5) f5Var).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed readFromCache: ".concat(str));
            }
            return null;
        }
        try {
            K3 k3B = l3.b(String.valueOf(str.hashCode()));
            if (k3B != null && wh.p.b(str, Wc.a(new InputStreamReader(k3B.a[0], Wc.b)))) {
                return k3B.a[1];
            }
            if (f5Var != null) {
                ((g5) f5Var).a("WebAssetLRUCacheHelper", "did not find any valid cache entry for ".concat(str));
            }
            return null;
        } catch (Exception e) {
            if (f5Var != null) {
                ((g5) f5Var).a("WebAssetLRUCacheHelper", "Failed to read from cache with: " + e.getMessage() + " for " + str);
            }
        }
    }

    public Cd(Context context, AdConfig.WebAssetCacheConfig webAssetCacheConfig) {
        wh.p.g(context, "context");
        wh.p.g(webAssetCacheConfig, "webAssetCacheConfig");
        this.b = new Bd();
        Kb.a(new z6.l(webAssetCacheConfig, this, context));
    }

    public static final void a(AdConfig.WebAssetCacheConfig webAssetCacheConfig, Cd cd, Context context) {
        wh.p.g(webAssetCacheConfig, "$webAssetCacheConfig");
        wh.p.g(cd, "this$0");
        wh.p.g(context, "$context");
        try {
            long jE = E3.a.e();
            if (jE < webAssetCacheConfig.getMinAvailableDiskSpace()) {
                cd.getClass();
                a(context, jE);
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(context, "web_asset_file_key"), "cache_enabled", false, false, 4, null);
            } else {
                cd.a(context, webAssetCacheConfig, jE);
                ConcurrentHashMap concurrentHashMap2 = e6.b;
                e6.a(d6.a(context, "web_asset_file_key"), "cache_enabled", true, false, 4, null);
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void a(Context context, AdConfig.WebAssetCacheConfig webAssetCacheConfig, long j) throws IOException {
        File file = new File(context.getFilesDir(), "inmobiwebassetcache");
        wh.p.g(webAssetCacheConfig, "webAssetCacheConfig");
        long jMin = ((long) (j == -1 ? 0 : Math.min(webAssetCacheConfig.getCacheSize(), (int) ((j * ((long) webAssetCacheConfig.getCacheSizeToDiskSpaceMaxPercent())) / ((long) 100))))) * 1024 * ((long) 1024);
        Bd bd = this.b;
        Pattern pattern = L3.p;
        if (jMin > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else if (!file2.renameTo(file3)) {
                    throw new IOException();
                }
            }
            L3 l3 = new L3(file, jMin, bd);
            if (l3.b.exists()) {
                try {
                    l3.c();
                    l3.b();
                    l3.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(l3.b, true), Wc.a));
                } catch (IOException e) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    l3.close();
                    Wc.a(l3.a);
                    file.mkdirs();
                    l3 = new L3(file, jMin, bd);
                    l3.d();
                }
            } else {
                file.mkdirs();
                l3 = new L3(file, jMin, bd);
                l3.d();
            }
            wh.p.f(l3, "open(...)");
            this.a = l3;
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void a(Context context, long j) {
        Pair pairA = ih.i.a("size", Long.valueOf(j));
        ConcurrentHashMap concurrentHashMap = e6.b;
        e6 e6VarA = d6.a(context, "web_asset_file_key");
        wh.p.g("cache_enabled", "key");
        Map mapM = kotlin.collections.a.m(new Pair[]{pairA, ih.i.a("state", Boolean.valueOf(e6VarA.a.getBoolean("cache_enabled", false)))});
        ic icVar = ic.a;
        ic.b("LowAvailableSpaceForCache", mapM, mc.a);
    }
}
