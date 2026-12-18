package io.bidmachine.rendering.model;

import android.view.View;
import fi.b0;
import java.util.List;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class Padding {
    public static final Companion Companion = new Companion(null);
    private final float a;
    private final float b;
    private final float c;
    private final float d;

    public Padding(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static final Padding parse(String str) {
        return Companion.parse(str);
    }

    public static final void setPadding(View view, Padding padding) {
        Companion.setPadding(view, padding);
    }

    public final float getBottomDp() {
        return this.d;
    }

    public final float getLeftDp() {
        return this.a;
    }

    public final float getRightDp() {
        return this.c;
    }

    public final float getTopDp() {
        return this.b;
    }

    public final boolean isZero() {
        return this.a == 0.0f && this.b == 0.0f && this.c == 0.0f && this.d == 0.0f;
    }

    public static final class Companion {
        private Companion() {
        }

        public final Padding parse(String str) {
            List listK0 = str != null ? b0.K0(str, new String[]{","}, false, 0, 6, null) : null;
            if (listK0 == null || listK0.size() < 4) {
                return null;
            }
            try {
                return new Padding(Float.parseFloat(b0.e1((String) listK0.get(0)).toString()), Float.parseFloat(b0.e1((String) listK0.get(1)).toString()), Float.parseFloat(b0.e1((String) listK0.get(2)).toString()), Float.parseFloat(b0.e1((String) listK0.get(3)).toString()));
            } catch (Exception unused) {
                return null;
            }
        }

        public final void setPadding(View view, Padding padding) {
            p.g(view, "view");
            PaddingKt.setPadding(view, padding);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
