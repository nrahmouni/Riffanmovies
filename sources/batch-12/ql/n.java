package ql;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: StateVariableAllowedValueRange.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class n {
    public static final Logger d = Logger.getLogger(n.class.getName());
    public final long a;
    public final long b;
    public final long c;

    public long a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return this.c;
    }

    public List<il.k> e() {
        return new ArrayList();
    }

    public String toString() {
        return "Range Min: " + b() + " Max: " + a() + " Step: " + c();
    }

    public n(long j2, long j3, long j4) {
        if (j2 > j3) {
            d.warning("UPnP specification violation, allowed value range minimum '" + j2 + "' is greater than maximum '" + j3 + "', switching values.");
            this.a = j3;
            this.b = j2;
        } else {
            this.a = j2;
            this.b = j3;
        }
        this.c = j4;
    }

    public boolean d(long j2) {
        if (j2 >= b() && j2 <= a() && j2 % this.c == 0) {
            return true;
        }
        return false;
    }
}
