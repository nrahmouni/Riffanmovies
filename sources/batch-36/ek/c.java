package ek;

import ik.k;
import java.io.IOException;
import org.eclipse.jetty.io.Buffers;

/* JADX INFO: compiled from: AsyncHttpConnection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c extends a implements kk.a {
    public static final vk.c s = vk.b.a(c.class);
    public boolean p;
    public ik.d q;
    public final ik.c r;

    public void q() throws IOException {
        this.p = false;
        super.q();
    }

    public void c() throws IOException {
        if (((a) this).e.p()) {
            ((ik.b) this).b.o();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x0226, code lost:
    
        r7.i("finally {} on {} progress={} {}", new java.lang.Object[]{r8, r16, java.lang.Boolean.valueOf(r13), ((ik.b) r16).b});
        ((ek.a) r16).e.r(false);
        q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0243, code lost:
    
        monitor-enter(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0244, code lost:
    
        r0 = ((ek.a) r16).k;
        ((ek.a) r16).k = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0248, code lost:
    
        if (r0 == null) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x024a, code lost:
    
        r0.f(((ek.a) r16).d.h());
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0255, code lost:
    
        if (((ek.a) r16).h != 101) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0257, code lost:
    
        r0 = r0.J(((ik.b) r16).b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x025d, code lost:
    
        if (r0 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x025f, code lost:
    
        r4 = ((ek.a) r16).l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0261, code lost:
    
        if (r4 == null) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0263, code lost:
    
        ((ek.a) r16).d.v(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0268, code lost:
    
        ((ek.a) r16).l = null;
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x026b, code lost:
    
        r0 = ((ek.a) r16).l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x026d, code lost:
    
        if (r0 == null) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x026f, code lost:
    
        ((ek.a) r16).d.v(r0);
        ((ek.a) r16).l = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0278, code lost:
    
        if (((ek.a) r16).k != null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x027e, code lost:
    
        if (o() != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0280, code lost:
    
        ((ek.a) r16).d.s(r16, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0285, code lost:
    
        monitor-exit(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0286, code lost:
    
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ik.j e() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 923
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ek.c.e():ik.j");
    }

    public c(Buffers buffers, Buffers buffers2, k kVar) {
        super(buffers, buffers2, kVar);
        this.r = (ik.c) kVar;
    }

    public boolean r(i iVar) throws IOException {
        boolean zR = super.r(iVar);
        if (zR) {
            this.r.y();
        }
        return zR;
    }
}
