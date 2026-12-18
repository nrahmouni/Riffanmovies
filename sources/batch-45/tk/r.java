package tk;

import org.eclipse.jetty.util.Utf8Appendable;

/* JADX INFO: compiled from: Utf8StringBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class r extends Utf8Appendable {
    public final StringBuffer g;

    public r(int i) {
        super(new StringBuffer(i));
        this.g = (StringBuffer) ((Utf8Appendable) this).a;
    }

    public StringBuffer h() {
        d();
        return this.g;
    }

    public String toString() {
        d();
        return this.g.toString();
    }
}
