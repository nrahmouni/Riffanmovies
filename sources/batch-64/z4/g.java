package z4;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e5.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WebvttDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g extends r4.c {
    public final f o;
    public final r p;
    public final e.b q;
    public final a r;
    public final List<d> s;

    public static int x(r rVar) {
        int iC = 0;
        int i = -1;
        while (i == -1) {
            iC = rVar.c();
            String strL = rVar.l();
            if (strL == null) {
                i = 0;
            } else if ("STYLE".equals(strL)) {
                i = 2;
            } else {
                i = strL.startsWith("NOTE") ? 1 : 3;
            }
        }
        rVar.L(iC);
        return i;
    }

    public g() {
        super("WebvttDecoder");
        this.o = new f();
        this.p = new r();
        this.q = new e.b();
        this.r = new a();
        this.s = new ArrayList();
    }

    public r4.e v(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.p.J(bArr, i);
        this.q.g();
        this.s.clear();
        try {
            h.e(this.p);
            while (!TextUtils.isEmpty(this.p.l())) {
            }
            ArrayList arrayList = new ArrayList();
            while (true) {
                int iX = x(this.p);
                if (iX == 0) {
                    return new i(arrayList);
                }
                if (iX == 1) {
                    y(this.p);
                } else if (iX == 2) {
                    if (!arrayList.isEmpty()) {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                    this.p.l();
                    this.s.addAll(this.r.d(this.p));
                } else if (iX == 3 && this.o.h(this.p, this.q, this.s)) {
                    arrayList.add(this.q.a());
                    this.q.g();
                }
            }
        } catch (ParserException e) {
            throw new SubtitleDecoderException(e);
        }
    }

    public static void y(r rVar) {
        while (!TextUtils.isEmpty(rVar.l())) {
        }
    }
}
