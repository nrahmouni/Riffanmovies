package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.opensource.svgaplayer.proto.ShapeEntity;
import java.io.File;
import java.io.FileInputStream;
import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: LocalDNSManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class i {
    private static final String f = "i";
    private static volatile i g;
    private final ConcurrentHashMap<String, InetAddress> a = new ConcurrentHashMap<>();
    private final AtomicBoolean b = new AtomicBoolean(false);
    private String d = ShapeEntity.ShapeArgs.DEFAULT_D;
    private String e = ShapeEntity.ShapeArgs.DEFAULT_D;
    private final com.mbridge.msdk.foundation.buffer.sharedperference.a c = com.mbridge.msdk.foundation.buffer.sharedperference.a.b();

    public static i b() {
        if (g == null) {
            synchronized (i.class) {
                if (g == null) {
                    g = new i();
                }
            }
        }
        return g;
    }

    private void d(String str) {
        try {
            this.e = e(com.mbridge.msdk.foundation.same.net.utils.d.h().y);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(i0.a(str));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next) && next.contains(this.e)) {
                    String string = jSONObject.getString(next);
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            this.a.put(next, InetAddress.getByAddress(next, com.mbridge.msdk.foundation.same.c.b(string)));
                        } catch (UnknownHostException e) {
                            this.d = String.format("create InetAddress failed for %s with ip %s", next, string);
                            o0.b(f, "init: local dns cache error", e);
                        }
                    }
                }
            }
            this.b.set(true);
        } catch (Exception e2) {
            o0.b(f, "init: local dns cache json parse error", e2);
            this.d = "parse local dns config error";
            this.a.clear();
            this.b.set(false);
        }
    }

    private static String e(String str) {
        return str.replace("https://{}", ShapeEntity.ShapeArgs.DEFAULT_D).replace("http://{}", ShapeEntity.ShapeArgs.DEFAULT_D);
    }

    public boolean c(String str) {
        return TextUtils.equals(str, com.mbridge.msdk.foundation.same.net.utils.d.h().e.replace("https://", ShapeEntity.ShapeArgs.DEFAULT_D));
    }

    /* JADX INFO: compiled from: LocalDNSManager.java */
    public static class a implements OnDownloadStateListener<Object> {
        private final String a;
        private final String b;
        private final String c;

        public void onDownloadStart(DownloadMessage<Object> downloadMessage) {
        }

        public a(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        public void onCancelDownload(DownloadMessage<Object> downloadMessage) {
            i.b().c();
        }

        public void onDownloadComplete(DownloadMessage<Object> downloadMessage) {
            i.b().b(this.a, this.b, this.c);
        }

        public void onDownloadError(DownloadMessage<Object> downloadMessage, DownloadError downloadError) {
            i.b().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.b.set(false);
        this.d = "download local dns config error";
    }

    public boolean e() {
        return q0.a().b("local_dns", false, false);
    }

    private i() {
    }

    private void a() {
        String strA = this.c.a("cache");
        String strA2 = this.c.a(VideoLookHistoryEntry.URL);
        String strB = q0.a().b("local_dns_config_url", ShapeEntity.ShapeArgs.DEFAULT_D, false);
        if (TextUtils.isEmpty(strB)) {
            this.c.a("cache", ShapeEntity.ShapeArgs.DEFAULT_D);
        } else if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strA2) && TextUtils.equals(strB, strA2)) {
            d(strA);
        } else {
            a(strB);
        }
    }

    public void f(String str) {
        if (!TextUtils.isEmpty(str) && e()) {
            this.b.set(false);
            this.a.clear();
            a();
        }
    }

    public boolean c(String str, String str2, String str3) {
        return e() && d() && TextUtils.equals(str, "campaign") && !c(str3) && (TextUtils.equals(str2, String.valueOf(94)) || TextUtils.equals(str2, String.valueOf(287)));
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return ShapeEntity.ShapeArgs.DEFAULT_D;
        }
        try {
            String path = new URL(str).getPath();
            return path.substring(path.lastIndexOf(47) + 1);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, String str2, String str3) {
        try {
            String strA = com.mbridge.msdk.foundation.same.c.a(new FileInputStream(new File(str2, str3)));
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            this.c.a("cache", strA);
            this.c.a(VideoLookHistoryEntry.URL, str);
            d(strA);
        } catch (Exception e) {
            o0.b(f, "downloadLocalDNSConfig: onDownloadComplete: file not found", e);
            this.d = "find local dns config file error";
        }
    }

    private void a(String str) {
        a(str, com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.i) + File.separator, b(str));
    }

    private void a(String str, String str2, String str3) {
        MBDownloadManager.getInstance().download(new DownloadMessage(new Object(), str, str3, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_OTHER)).withConnectTimeout(30000L).withReadTimeout(30000L).withWriteTimeout(30000L).withTimeout(30000L).withHttpRetryCounter(5).withDirectoryPathInternal(str2).withDownloadPriority(DownloadPriority.HIGH).withDownloadStateListener(new a(str, str2, str3)).build().start();
    }

    public boolean d() {
        return this.b.get() && !this.a.isEmpty();
    }

    public List<InetAddress> a(@NonNull String str, UnknownHostException unknownHostException) throws UnknownHostException {
        InetAddress inetAddress;
        try {
            inetAddress = this.a.get(str);
        } catch (Exception e) {
            o0.b(f, "lookup: local dns cache error", e);
            inetAddress = null;
        }
        if (inetAddress != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(inetAddress);
            return arrayList;
        }
        throw unknownHostException;
    }
}
