package hi;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class s1 extends d0 implements w0, h1 {
    public t1 d;

    public y1 b() {
        return null;
    }

    public boolean isActive() {
        return true;
    }

    public final t1 r() {
        t1 t1Var = this.d;
        if (t1Var != null) {
            return t1Var;
        }
        wh.p.y("job");
        return null;
    }

    public final void s(t1 t1Var) {
        this.d = t1Var;
    }

    public String toString() {
        return k0.a(this) + '@' + k0.b(this) + "[job@" + k0.b(r()) + ']';
    }

    @Override // hi.w0
    public void dispose() {
        r().G0(this);
    }
}
