package z4;

import android.text.Layout;
import androidx.annotation.Nullable;
import e5.k;

/* JADX INFO: compiled from: WebvttCue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class e extends r4.b {
    public final long p;
    public final long q;

    /* JADX INFO: compiled from: WebvttCue.java */
    public static class b {
        public long a;
        public long b;

        @Nullable
        public CharSequence c;
        public int d;
        public float e;
        public int f;
        public int g;
        public float h;
        public int i;
        public float j;

        public static float b(float f, int i) {
            if (f != -3.4028235E38f && i == 0 && (f < 0.0f || f > 1.0f)) {
                return 1.0f;
            }
            if (f != -3.4028235E38f) {
                return f;
            }
            return i == 0 ? 1.0f : -3.4028235E38f;
        }

        @Nullable
        public static Layout.Alignment c(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            k.h("WebvttCueBuilder", "Unknown textAlignment: " + i);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        public static float e(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        public static int f(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 3) {
                return 2;
            }
            if (i != 4) {
                return i != 5 ? 1 : 2;
            }
            return 0;
        }

        public static float d(int i, float f) {
            if (i == 0) {
                return 1.0f - f;
            }
            if (i == 1) {
                return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
            }
            if (i == 2) {
                return f;
            }
            throw new IllegalStateException(String.valueOf(i));
        }

        public e a() {
            this.e = b(this.e, this.f);
            if (this.h == -3.4028235E38f) {
                this.h = e(this.d);
            }
            if (this.i == Integer.MIN_VALUE) {
                this.i = f(this.d);
            }
            this.j = Math.min(this.j, d(this.i, this.h));
            return new e(this.a, this.b, (CharSequence) e5.a.e(this.c), c(this.d), this.e, this.f, this.g, this.h, this.i, this.j);
        }

        public void g() {
            this.a = 0L;
            this.b = 0L;
            this.c = null;
            this.d = 2;
            this.e = -3.4028235E38f;
            this.f = 1;
            this.g = 0;
            this.h = -3.4028235E38f;
            this.i = Integer.MIN_VALUE;
            this.j = 1.0f;
        }

        public b h(long j) {
            this.b = j;
            return this;
        }

        public b i(float f) {
            this.e = f;
            return this;
        }

        public b j(int i) {
            this.g = i;
            return this;
        }

        public b k(int i) {
            this.f = i;
            return this;
        }

        public b l(float f) {
            this.h = f;
            return this;
        }

        public b m(int i) {
            this.i = i;
            return this;
        }

        public b n(long j) {
            this.a = j;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.c = charSequence;
            return this;
        }

        public b p(int i) {
            this.d = i;
            return this;
        }

        public b q(float f) {
            this.j = f;
            return this;
        }

        public b() {
            g();
        }
    }

    public e(long j, long j2, CharSequence charSequence, @Nullable Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3);
        this.p = j;
        this.q = j2;
    }

    public boolean a() {
        return ((r4.b) this).d == -3.4028235E38f && ((r4.b) this).g == 0.5f;
    }
}
