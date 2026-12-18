package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface wf {

    public static class a {
        private final ArrayList<wb> a;
        private boolean b;
        private int c;
        private Exception d;

        public a(ArrayList<wb> arrayList) {
            this.b = false;
            this.c = -1;
            this.a = arrayList;
        }

        public a(ArrayList<wb> arrayList, int i, boolean z, Exception exc) {
            this.a = arrayList;
            this.b = z;
            this.d = exc;
            this.c = i;
        }

        public a a(int i) {
            return new a(this.a, i, this.b, this.d);
        }

        public a a(Exception exc) {
            return new a(this.a, this.c, this.b, exc);
        }

        public a a(boolean z) {
            return new a(this.a, this.c, z, this.d);
        }

        public String a() {
            if (this.b) {
                return VersionInfo.MAVEN_GROUP;
            }
            return "rc=" + this.c + ", ex=" + this.d;
        }

        public ArrayList<wb> b() {
            return this.a;
        }

        public boolean c() {
            return this.b;
        }

        public String toString() {
            return "EventSendResult{success=" + this.b + ", responseCode=" + this.c + ", exception=" + this.d + '}';
        }
    }

    void a(a aVar);
}
