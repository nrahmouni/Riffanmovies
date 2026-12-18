package bb;

import android.graphics.Path;
import fi.b0;
import fi.y;
import java.util.StringTokenizer;
import wh.p;

/* JADX INFO: compiled from: SVGAPathEntity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    public final String a;
    public Path b;

    public b(String str) {
        p.h(str, "originValue");
        this.a = b0.U(str, ",", false, 2, null) ? y.K(str, ",", " ", false, 4, null) : str;
    }

    public final void a(Path path) {
        p.h(path, "toPath");
        Path path2 = this.b;
        if (path2 != null) {
            path.set(path2);
            return;
        }
        Path path3 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer(this.a, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            p.c(strNextToken, "segment");
            if (!(strNextToken.length() == 0)) {
                if (c.a.contains(strNextToken)) {
                    if (p.b(strNextToken, "Z") || p.b(strNextToken, "z")) {
                        b(path3, strNextToken, new StringTokenizer("", ""));
                    }
                    str = strNextToken;
                } else {
                    b(path3, str, new StringTokenizer(strNextToken, " "));
                }
            }
        }
        this.b = path3;
        path.set(path3);
    }

    public final void b(Path path, String str, StringTokenizer stringTokenizer) {
        cb.a aVar;
        int i = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (stringTokenizer.hasMoreTokens()) {
            try {
                String strNextToken = stringTokenizer.nextToken();
                p.c(strNextToken, "s");
                if (!(strNextToken.length() == 0)) {
                    if (i == 0) {
                        f = Float.parseFloat(strNextToken);
                    }
                    if (i == 1) {
                        f2 = Float.parseFloat(strNextToken);
                    }
                    if (i == 2) {
                        f3 = Float.parseFloat(strNextToken);
                    }
                    if (i == 3) {
                        f4 = Float.parseFloat(strNextToken);
                    }
                    if (i == 4) {
                        f5 = Float.parseFloat(strNextToken);
                    }
                    if (i == 5) {
                        f6 = Float.parseFloat(strNextToken);
                    }
                    i++;
                }
            } catch (Exception unused) {
            }
        }
        float f7 = f;
        float f8 = f2;
        float f9 = f3;
        float f10 = f4;
        cb.a aVar2 = new cb.a(0.0f, 0.0f, 0.0f);
        if (p.b(str, "M")) {
            path.moveTo(f7, f8);
            aVar2 = new cb.a(f7, f8, 0.0f);
            aVar = aVar2;
        } else if (p.b(str, "m")) {
            path.rMoveTo(f7, f8);
            aVar = new cb.a(aVar2.a() + f7, aVar2.b() + f8, 0.0f);
        } else {
            aVar = aVar2;
        }
        if (p.b(str, "L")) {
            path.lineTo(f7, f8);
        } else if (p.b(str, "l")) {
            path.rLineTo(f7, f8);
        }
        if (p.b(str, "C")) {
            path.cubicTo(f7, f8, f9, f10, f5, f6);
        } else if (p.b(str, "c")) {
            path.rCubicTo(f7, f8, f9, f10, f5, f6);
        }
        if (p.b(str, "Q")) {
            path.quadTo(f7, f8, f9, f10);
        } else if (p.b(str, "q")) {
            path.rQuadTo(f7, f8, f9, f10);
        }
        if (p.b(str, "H")) {
            path.lineTo(f7, aVar.b());
        } else if (p.b(str, "h")) {
            path.rLineTo(f7, 0.0f);
        }
        if (p.b(str, "V")) {
            path.lineTo(aVar.a(), f7);
        } else if (p.b(str, "v")) {
            path.rLineTo(0.0f, f7);
        }
        if (p.b(str, "Z")) {
            path.close();
        } else if (p.b(str, "z")) {
            path.close();
        }
    }
}
