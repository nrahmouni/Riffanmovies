package tk;

import org.eclipse.jetty.util.Utf8Appendable;

/* JADX INFO: compiled from: Utf8StringBuilder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class s extends Utf8Appendable {
    public final StringBuilder g;

    public s() {
        super(new StringBuilder());
        this.g = (StringBuilder) ((Utf8Appendable) this).a;
    }

    public int i() {
        return this.g.length();
    }

    public s(int i) {
        super(new StringBuilder(i));
        this.g = (StringBuilder) ((Utf8Appendable) this).a;
    }

    public void f() {
        super.f();
        this.g.setLength(0);
    }

    public StringBuilder h() {
        d();
        return this.g;
    }

    public String toString() {
        d();
        return this.g.toString();
    }
}
