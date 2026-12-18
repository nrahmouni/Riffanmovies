package com.liulishuo.filedownloader.download;

import android.text.TextUtils;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t7.f;

/* JADX INFO: compiled from: ConnectTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a {
    public final int a;
    public final String b;
    public final FileDownloadHeader c;
    public com.liulishuo.filedownloader.download.b d;
    public String e;
    public Map<String, List<String>> f;
    public List<String> g;

    /* JADX INFO: compiled from: ConnectTask.java */
    public static class b {
        public Integer a;
        public String b;
        public String c;
        public FileDownloadHeader d;
        public com.liulishuo.filedownloader.download.b e;

        public a a() {
            com.liulishuo.filedownloader.download.b bVar;
            Integer num = this.a;
            if (num == null || (bVar = this.e) == null || this.b == null) {
                throw new IllegalArgumentException();
            }
            return new a(bVar, num.intValue(), this.b, this.c, this.d);
        }

        public b b(com.liulishuo.filedownloader.download.b bVar) {
            this.e = bVar;
            return this;
        }

        public b d(String str) {
            this.c = str;
            return this;
        }

        public b e(FileDownloadHeader fileDownloadHeader) {
            this.d = fileDownloadHeader;
            return this;
        }

        public b f(String str) {
            this.b = str;
            return this;
        }

        public b c(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }
    }

    public a(com.liulishuo.filedownloader.download.b bVar, int i, String str, String str2, FileDownloadHeader fileDownloadHeader) {
        this.a = i;
        this.b = str;
        this.e = str2;
        this.c = fileDownloadHeader;
        this.d = bVar;
    }

    public final void a(k7.b bVar) throws ProtocolException {
        if (bVar.f(this.e, this.d.a)) {
            return;
        }
        if (!TextUtils.isEmpty(this.e)) {
            bVar.c("If-Match", this.e);
        }
        this.d.a(bVar);
    }

    public final void b(k7.b bVar) {
        HashMap mapA;
        FileDownloadHeader fileDownloadHeader = this.c;
        if (fileDownloadHeader == null || (mapA = fileDownloadHeader.a()) == null) {
            return;
        }
        if (t7.d.a) {
            t7.d.h(this, "%d add outside header: %s", new Object[]{Integer.valueOf(this.a), mapA});
        }
        for (Map.Entry entry : mapA.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    bVar.c(str, (String) it.next());
                }
            }
        }
    }

    public final void d(k7.b bVar) {
        FileDownloadHeader fileDownloadHeader = this.c;
        if (fileDownloadHeader == null || fileDownloadHeader.a().get("User-Agent") == null) {
            bVar.c("User-Agent", f.d());
        }
    }

    public String e() {
        List<String> list = this.g;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<String> list2 = this.g;
        return list2.get(list2.size() - 1);
    }

    public com.liulishuo.filedownloader.download.b f() {
        return this.d;
    }

    public Map<String, List<String>> g() {
        return this.f;
    }

    public boolean h() {
        return this.d.b > 0;
    }

    public void i(long j) {
        com.liulishuo.filedownloader.download.b bVar = this.d;
        long j2 = bVar.b;
        if (j == j2) {
            t7.d.i(this, "no data download, no need to update", new Object[0]);
            return;
        }
        com.liulishuo.filedownloader.download.b bVarB = com.liulishuo.filedownloader.download.b.b.b(bVar.a, j, bVar.c, bVar.d - (j - j2));
        this.d = bVarB;
        if (t7.d.a) {
            t7.d.e(this, "after update profile:%s", new Object[]{bVarB});
        }
    }

    public k7.b c() throws IllegalAccessException, IOException {
        k7.b bVarA = m7.a.j().a(this.b);
        b(bVarA);
        a(bVarA);
        d(bVarA);
        this.f = bVarA.d();
        if (t7.d.a) {
            t7.d.a(this, "<---- %s request header %s", new Object[]{Integer.valueOf(this.a), this.f});
        }
        bVarA.execute();
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        k7.b bVarC = k7.d.c(this.f, bVarA, arrayList);
        if (t7.d.a) {
            t7.d.a(this, "----> %s response header %s", new Object[]{Integer.valueOf(this.a), bVarC.e()});
        }
        return bVarC;
    }
}
