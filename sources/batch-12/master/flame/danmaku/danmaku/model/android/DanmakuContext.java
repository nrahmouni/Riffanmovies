package master.flame.danmaku.danmaku.model.android;

import android.graphics.Typeface;
import ej.b;
import ej.i;
import fj.c;
import fj.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DanmakuContext implements Cloneable {
    public List<WeakReference<a>> p;
    public boolean t;
    public boolean u;
    public Typeface a = null;
    public int b = b.a;
    public float c = 1.0f;
    public int d = 0;
    public boolean e = true;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;
    public boolean i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List<Integer> f13j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14k = -1;
    public float l = 1.0f;
    public List<Integer> m = new ArrayList();
    public List<Integer> n = new ArrayList();
    public List<String> o = new ArrayList();
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public ej.a v = new fj.a();
    public i w = new i();
    public dj.b x = new dj.b();
    public d y = d.a();
    public c z = c.j;
    public byte A = (byte) 0;

    public enum DanmakuConfigTag {
        FT_DANMAKU_VISIBILITY,
        FB_DANMAKU_VISIBILITY,
        L2R_DANMAKU_VISIBILITY,
        R2L_DANMAKU_VISIBILIY,
        SPECIAL_DANMAKU_VISIBILITY,
        TYPEFACE,
        TRANSPARENCY,
        SCALE_TEXTSIZE,
        MAXIMUM_NUMS_IN_SCREEN,
        DANMAKU_STYLE,
        DANMAKU_BOLD,
        COLOR_VALUE_WHITE_LIST,
        USER_ID_BLACK_LIST,
        USER_HASH_BLACK_LIST,
        SCROLL_SPEED_FACTOR,
        BLOCK_GUEST_DANMAKU,
        DUPLICATE_MERGING_ENABLED,
        MAXIMUN_LINES,
        OVERLAPPING_ENABLE,
        ALIGN_BOTTOM,
        DANMAKU_MARGIN,
        DANMAKU_SYNC;

        public boolean isVisibilityRelatedTag() {
            return equals(FT_DANMAKU_VISIBILITY) || equals(FB_DANMAKU_VISIBILITY) || equals(L2R_DANMAKU_VISIBILITY) || equals(R2L_DANMAKU_VISIBILIY) || equals(SPECIAL_DANMAKU_VISIBILITY) || equals(COLOR_VALUE_WHITE_LIST) || equals(USER_ID_BLACK_LIST);
        }
    }

    public interface a {
        boolean a(DanmakuContext danmakuContext, DanmakuConfigTag danmakuConfigTag, Object... objArr);
    }

    public DanmakuContext i(Map<Integer, Boolean> map) {
        this.u = map != null;
        if (map == null) {
            this.x.i("1019_Filter", false);
        } else {
            n("1019_Filter", map, false);
        }
        this.w.b();
        h(DanmakuConfigTag.OVERLAPPING_ENABLE, map);
        return this;
    }

    public DanmakuContext o(Map<Integer, Integer> map) {
        this.t = map != null;
        if (map == null) {
            this.x.i("1018_Filter", false);
        } else {
            n("1018_Filter", map, false);
        }
        this.w.b();
        h(DanmakuConfigTag.MAXIMUN_LINES, map);
        return this;
    }

    public static DanmakuContext a() {
        return new DanmakuContext();
    }

    public ej.a b() {
        return this.v;
    }

    public boolean c() {
        return this.s;
    }

    public boolean e() {
        return this.r;
    }

    public boolean f() {
        return this.t;
    }

    public boolean g() {
        return this.u;
    }

    public final void h(DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        List<WeakReference<a>> list = this.p;
        if (list != null) {
            Iterator<WeakReference<a>> it = list.iterator();
            while (it.hasNext()) {
                a aVar = it.next().get();
                if (aVar != null) {
                    aVar.a(this, danmakuConfigTag, objArr);
                }
            }
        }
    }

    public void j(a aVar) {
        if (aVar == null || this.p == null) {
            this.p = Collections.synchronizedList(new ArrayList());
        }
        Iterator<WeakReference<a>> it = this.p.iterator();
        while (it.hasNext()) {
            if (aVar.equals(it.next().get())) {
                return;
            }
        }
        this.p.add(new WeakReference<>(aVar));
    }

    public DanmakuContext k(int i) {
        if (this.d != i) {
            this.d = i;
            this.v.j(i);
            this.w.b();
            this.w.g();
            h(DanmakuConfigTag.DANMAKU_MARGIN, Integer.valueOf(i));
        }
        return this;
    }

    public DanmakuContext l(int i, float... fArr) {
        this.v.c(i, fArr);
        h(DanmakuConfigTag.DANMAKU_STYLE, Integer.valueOf(i), fArr);
        return this;
    }

    public DanmakuContext m(boolean z) {
        if (this.r != z) {
            this.r = z;
            this.w.b();
            h(DanmakuConfigTag.DUPLICATE_MERGING_ENABLED, Boolean.valueOf(z));
        }
        return this;
    }

    public final <T> void n(String str, T t, boolean z) {
        this.x.d(str, z).a(t);
    }

    public DanmakuContext p(float f) {
        if (this.c != f) {
            this.c = f;
            this.v.r();
            this.v.w(f);
            this.w.d();
            this.w.g();
            h(DanmakuConfigTag.SCALE_TEXTSIZE, Float.valueOf(f));
        }
        return this;
    }

    public DanmakuContext q(float f) {
        if (this.l != f) {
            this.l = f;
            this.y.h(f);
            this.w.d();
            this.w.g();
            h(DanmakuConfigTag.SCROLL_SPEED_FACTOR, Float.valueOf(f));
        }
        return this;
    }

    public void r() {
        List<WeakReference<a>> list = this.p;
        if (list != null) {
            list.clear();
            this.p = null;
        }
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
