package x4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: TtmlNode.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b {

    @Nullable
    public final String a;

    @Nullable
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;

    @Nullable
    public final e f;

    @Nullable
    public final String[] g;
    public final String h;

    @Nullable
    public final String i;
    public final HashMap<String, Integer> j;
    public final HashMap<String, Integer> k;
    public List<b> l;

    public static b c(@Nullable String str, long j, long j2, @Nullable e eVar, @Nullable String[] strArr, String str2, @Nullable String str3) {
        return new b(str, null, j, j2, eVar, strArr, str2, str3);
    }

    public static b d(String str) {
        return new b(null, d.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null);
    }

    public void a(b bVar) {
        if (this.l == null) {
            this.l = new ArrayList();
        }
        this.l.add(bVar);
    }

    public final void b(Map<String, e> map, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        e eVarD = d.d(this.f, this.g, map);
        if (eVarD != null) {
            d.a(spannableStringBuilder, i, i2, eVarD);
        }
    }

    public b f(int i) {
        List<b> list = this.l;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List<b> list = this.l;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<r4.b> h(long j, Map<String, e> map, Map<String, c> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m(j, this.h, arrayList);
        TreeMap treeMap = new TreeMap();
        o(j, false, this.h, treeMap);
        n(j, map, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                c cVar = map2.get(pair.first);
                arrayList2.add(new r4.b(bitmapDecodeByteArray, cVar.b, 0, cVar.c, cVar.e, cVar.f, cVar.g));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            c cVar2 = map2.get(entry.getKey());
            arrayList2.add(new r4.b(e((SpannableStringBuilder) entry.getValue()), null, cVar2.c, cVar2.d, cVar2.e, cVar2.b, Integer.MIN_VALUE, cVar2.f, cVar2.h, cVar2.i));
        }
        return arrayList2;
    }

    public final void i(TreeSet<Long> treeSet, boolean z2) {
        boolean zEquals = "p".equals(this.a);
        boolean zEquals2 = "div".equals(this.a);
        if (z2 || zEquals || (zEquals2 && this.i != null)) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.l == null) {
            return;
        }
        for (int i = 0; i < this.l.size(); i++) {
            this.l.get(i).i(treeSet, z2 || zEquals);
        }
    }

    public long[] j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    public boolean l(long j) {
        long j2 = this.d;
        return (j2 == -9223372036854775807L && this.e == -9223372036854775807L) || (j2 <= j && this.e == -9223372036854775807L) || ((j2 == -9223372036854775807L && j < this.e) || (j2 <= j && j < this.e));
    }

    public final void m(long j, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.h)) {
            str = this.h;
        }
        if (l(j) && "div".equals(this.a) && this.i != null) {
            list.add(new Pair<>(str, this.i));
            return;
        }
        for (int i = 0; i < g(); i++) {
            f(i).m(j, str, list);
        }
    }

    public final void o(long j, boolean z2, String str, Map<String, SpannableStringBuilder> map) {
        this.j.clear();
        this.k.clear();
        if ("metadata".equals(this.a)) {
            return;
        }
        if (!"".equals(this.h)) {
            str = this.h;
        }
        if (this.c && z2) {
            k(str, map).append((CharSequence) this.b);
            return;
        }
        if ("br".equals(this.a) && z2) {
            k(str, map).append('\n');
            return;
        }
        if (l(j)) {
            for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
                this.j.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
            }
            boolean zEquals = "p".equals(this.a);
            for (int i = 0; i < g(); i++) {
                f(i).o(j, z2 || zEquals, str, map);
            }
            if (zEquals) {
                d.c(k(str, map));
            }
            for (Map.Entry<String, SpannableStringBuilder> entry2 : map.entrySet()) {
                this.k.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
            }
        }
    }

    public b(@Nullable String str, @Nullable String str2, long j, long j2, @Nullable e eVar, @Nullable String[] strArr, String str3, @Nullable String str4) {
        boolean z2;
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = eVar;
        this.g = strArr;
        if (str2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = j;
        this.e = j2;
        this.h = (String) e5.a.e(str3);
        this.j = new HashMap<>();
        this.k = new HashMap<>();
    }

    public static SpannableStringBuilder k(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return map.get(str);
    }

    public final SpannableStringBuilder e(SpannableStringBuilder spannableStringBuilder) {
        int i;
        int i2;
        int length = spannableStringBuilder.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (spannableStringBuilder.charAt(i4) == ' ') {
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i6) == ' ') {
                    i6++;
                }
                int i7 = i6 - i5;
                if (i7 > 0) {
                    spannableStringBuilder.delete(i4, i4 + i7);
                    length -= i7;
                }
            }
        }
        if (length > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
            length--;
        }
        int i8 = 0;
        while (true) {
            i = length - 1;
            if (i8 >= i) {
                break;
            }
            if (spannableStringBuilder.charAt(i8) == '\n') {
                int i9 = i8 + 1;
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    spannableStringBuilder.delete(i9, i8 + 2);
                    length--;
                }
            }
            i8++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i) == ' ') {
            spannableStringBuilder.delete(i, length);
            length--;
        }
        while (true) {
            i2 = length - 1;
            if (i3 >= i2) {
                break;
            }
            if (spannableStringBuilder.charAt(i3) == ' ') {
                int i10 = i3 + 1;
                if (spannableStringBuilder.charAt(i10) == '\n') {
                    spannableStringBuilder.delete(i3, i10);
                    length--;
                }
            }
            i3++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i2) == '\n') {
            spannableStringBuilder.delete(i2, length);
        }
        return spannableStringBuilder;
    }

    public final void n(long j, Map<String, e> map, Map<String, SpannableStringBuilder> map2) {
        int iIntValue;
        if (!l(j)) {
            return;
        }
        Iterator<Map.Entry<String, Integer>> it = this.k.entrySet().iterator();
        while (true) {
            iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Integer> next = it.next();
            String key = next.getKey();
            if (this.j.containsKey(key)) {
                iIntValue = this.j.get(key).intValue();
            }
            int iIntValue2 = next.getValue().intValue();
            if (iIntValue != iIntValue2) {
                b(map, map2.get(key), iIntValue, iIntValue2);
            }
        }
        while (iIntValue < g()) {
            f(iIntValue).n(j, map, map2);
            iIntValue++;
        }
    }
}
