package r3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import e5.r;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import o3.f;

/* JADX INFO: compiled from: ScriptTagPayloadReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c extends TagPayloadReader {
    public long b;

    public boolean b(r rVar) {
        return true;
    }

    public c() {
        super(new f());
        this.b = -9223372036854775807L;
    }

    @Nullable
    public static Object f(r rVar, int i) {
        if (i == 0) {
            return h(rVar);
        }
        if (i == 1) {
            return e(rVar);
        }
        if (i == 2) {
            return l(rVar);
        }
        if (i == 3) {
            return j(rVar);
        }
        if (i == 8) {
            return i(rVar);
        }
        if (i == 10) {
            return k(rVar);
        }
        if (i != 11) {
            return null;
        }
        return g(rVar);
    }

    public static Date g(r rVar) {
        Date date = new Date((long) h(rVar).doubleValue());
        rVar.M(2);
        return date;
    }

    public static HashMap<String, Object> j(r rVar) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strL = l(rVar);
            int iM = m(rVar);
            if (iM == 9) {
                return map;
            }
            Object objF = f(rVar, iM);
            if (objF != null) {
                map.put(strL, objF);
            }
        }
    }

    public long d() {
        return this.b;
    }

    public static Boolean e(r rVar) {
        boolean z = true;
        if (rVar.y() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static Double h(r rVar) {
        return Double.valueOf(Double.longBitsToDouble(rVar.r()));
    }

    public static HashMap<String, Object> i(r rVar) {
        int iC = rVar.C();
        HashMap<String, Object> map = new HashMap<>(iC);
        for (int i = 0; i < iC; i++) {
            String strL = l(rVar);
            Object objF = f(rVar, m(rVar));
            if (objF != null) {
                map.put(strL, objF);
            }
        }
        return map;
    }

    public static ArrayList<Object> k(r rVar) {
        int iC = rVar.C();
        ArrayList<Object> arrayList = new ArrayList<>(iC);
        for (int i = 0; i < iC; i++) {
            Object objF = f(rVar, m(rVar));
            if (objF != null) {
                arrayList.add(objF);
            }
        }
        return arrayList;
    }

    public static String l(r rVar) {
        int iE = rVar.E();
        int iC = rVar.c();
        rVar.M(iE);
        return new String(rVar.a, iC, iE);
    }

    public static int m(r rVar) {
        return rVar.y();
    }

    public boolean c(r rVar, long j2) throws ParserException {
        if (m(rVar) == 2) {
            if (!"onMetaData".equals(l(rVar)) || m(rVar) != 8) {
                return false;
            }
            HashMap<String, Object> mapI = i(rVar);
            if (mapI.containsKey("duration")) {
                double dDoubleValue = ((Double) mapI.get("duration")).doubleValue();
                if (dDoubleValue > 0.0d) {
                    this.b = (long) (dDoubleValue * 1000000.0d);
                }
            }
            return false;
        }
        throw new ParserException();
    }
}
