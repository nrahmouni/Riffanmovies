package v4;

import android.graphics.PointF;
import android.text.Layout;
import androidx.annotation.Nullable;
import e5.h0;
import e5.k;
import e5.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import r4.e;

/* JADX INFO: compiled from: SsaDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends r4.c {
    public static final Pattern t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean o;

    @Nullable
    public final b p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<String, c> f92q;
    public float r;
    public float s;

    @Nullable
    public static Layout.Alignment I(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                k.h("SsaDecoder", "Unknown alignment: " + i);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    public static float y(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    public a(@Nullable List<byte[]> list) {
        super("SsaDecoder");
        this.r = -3.4028235E38f;
        this.s = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.o = false;
            this.p = null;
            return;
        }
        this.o = true;
        String strZ = h0.z(list.get(0));
        e5.a.a(strZ.startsWith("Format:"));
        this.p = (b) e5.a.e(b.a(strZ));
        C(new r(list.get(1)));
    }

    public static Map<String, c> E(r rVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strL = rVar.l();
            if (strL == null || (rVar.a() != 0 && rVar.f() == 91)) {
                break;
            }
            if (strL.startsWith("Format:")) {
                aVarA = c.a.a(strL);
            } else if (strL.startsWith("Style:")) {
                if (aVarA == null) {
                    k.h("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + strL);
                } else {
                    c cVarB = c.b(strL, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static long F(String str) {
        Matcher matcher = t.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) h0.i(matcher.group(1))) * 60 * 60 * 1000000) + (Long.parseLong((String) h0.i(matcher.group(2))) * 60 * 1000000) + (Long.parseLong((String) h0.i(matcher.group(3))) * 1000000) + (Long.parseLong((String) h0.i(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    public static int G(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                k.h("SsaDecoder", "Unknown alignment: " + i);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    public static int H(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                k.h("SsaDecoder", "Unknown alignment: " + i);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    public static r4.b z(String str, @Nullable c cVar, c.b bVar, float f, float f2) {
        float fY;
        float fY2;
        int i = bVar.a;
        if (i == -1) {
            i = cVar != null ? cVar.b : -1;
        }
        int iH = H(i);
        int iG = G(i);
        PointF pointF = bVar.b;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            fY = y(iH);
            fY2 = y(iG);
        } else {
            float f3 = pointF.x / f;
            fY2 = pointF.y / f2;
            fY = f3;
        }
        return new r4.b(str, I(i), fY2, 0, iG, fY, iH, -3.4028235E38f);
    }

    public final void A(String str, b bVar, List<List<r4.b>> list, List<Long> list2) {
        int i;
        e5.a.a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", bVar.e);
        if (strArrSplit.length != bVar.e) {
            k.h("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jF = F(strArrSplit[bVar.a]);
        if (jF == -9223372036854775807L) {
            k.h("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        long jF2 = F(strArrSplit[bVar.b]);
        if (jF2 == -9223372036854775807L) {
            k.h("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        Map<String, c> map = this.f92q;
        c cVar = (map == null || (i = bVar.c) == -1) ? null : map.get(strArrSplit[i].trim());
        String str2 = strArrSplit[bVar.d];
        r4.b bVarZ = z(c.b.d(str2).replaceAll("\\\\N", "\n").replaceAll("\\\\n", "\n"), cVar, c.b.b(str2), this.r, this.s);
        int iX = x(jF2, list2, list);
        for (int iX2 = x(jF, list2, list); iX2 < iX; iX2++) {
            list.get(iX2).add(bVarZ);
        }
    }

    public final void B(r rVar, List<List<r4.b>> list, List<Long> list2) {
        b bVarA = this.o ? this.p : null;
        while (true) {
            String strL = rVar.l();
            if (strL == null) {
                return;
            }
            if (strL.startsWith("Format:")) {
                bVarA = b.a(strL);
            } else if (strL.startsWith("Dialogue:")) {
                if (bVarA == null) {
                    k.h("SsaDecoder", "Skipping dialogue line before complete format: " + strL);
                } else {
                    A(strL, bVarA, list, list2);
                }
            }
        }
    }

    public e v(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        r rVar = new r(bArr, i);
        if (!this.o) {
            C(rVar);
        }
        B(rVar, arrayList, arrayList2);
        return new d(arrayList, arrayList2);
    }

    public static int x(long j4, List<Long> list, List<List<r4.b>> list2) {
        int i;
        ArrayList arrayList;
        int size = list.size() - 1;
        while (true) {
            if (size >= 0) {
                if (list.get(size).longValue() == j4) {
                    return size;
                }
                if (list.get(size).longValue() < j4) {
                    i = size + 1;
                    break;
                }
                size--;
            } else {
                i = 0;
                break;
            }
        }
        list.add(i, Long.valueOf(j4));
        if (i == 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(list2.get(i - 1));
        }
        list2.add(i, arrayList);
        return i;
    }

    public final void C(r rVar) {
        while (true) {
            String strL = rVar.l();
            if (strL != null) {
                if ("[Script Info]".equalsIgnoreCase(strL)) {
                    D(rVar);
                } else if ("[V4+ Styles]".equalsIgnoreCase(strL)) {
                    this.f92q = E(rVar);
                } else if ("[V4 Styles]".equalsIgnoreCase(strL)) {
                    k.f("SsaDecoder", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(strL)) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void D(r rVar) {
        while (true) {
            String strL = rVar.l();
            if (strL != null) {
                if (rVar.a() == 0 || rVar.f() != 91) {
                    String[] strArrSplit = strL.split(":");
                    if (strArrSplit.length == 2) {
                        String strB0 = h0.B0(strArrSplit[0].trim());
                        strB0.hashCode();
                        try {
                            if (!strB0.equals("playresx")) {
                                if (strB0.equals("playresy")) {
                                    this.s = Float.parseFloat(strArrSplit[1].trim());
                                }
                            } else {
                                this.r = Float.parseFloat(strArrSplit[1].trim());
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
