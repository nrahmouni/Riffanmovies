package om;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: MimeType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class c {
    public String a;
    public String b;
    public Map<String, String> c;

    /* JADX INFO: compiled from: MimeType.java */
    public class a implements Comparator<String> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compare(String str, String str2) {
            return str.compareToIgnoreCase(str2);
        }
    }

    public c() {
        this("*", "*");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        Map<String, String> map = this.c;
        if (map == null ? cVar.c == null : map.equals(cVar.c)) {
            return this.b.equalsIgnoreCase(cVar.b) && this.a.equalsIgnoreCase(cVar.a);
        }
        return false;
    }

    public c(String str, String str2, Map<String, String> map) {
        this.a = str == null ? "*" : str;
        this.b = str2 == null ? "*" : str2;
        if (map == null) {
            this.c = Collections.EMPTY_MAP;
            return;
        }
        TreeMap treeMap = new TreeMap(new a());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            treeMap.put(entry.getKey(), entry.getValue());
        }
        this.c = Collections.unmodifiableMap(treeMap);
    }

    public static int a(String str, int i) {
        int iIndexOf = str.indexOf(61, i);
        int iIndexOf2 = str.indexOf(59, i);
        if (iIndexOf == -1 && iIndexOf2 == -1) {
            return str.length();
        }
        if (iIndexOf == -1) {
            return iIndexOf2;
        }
        return (iIndexOf2 != -1 && iIndexOf >= iIndexOf2) ? iIndexOf2 : iIndexOf;
    }

    public static c f(String str) throws IllegalArgumentException {
        String strTrim;
        String strTrim2;
        if (str == null) {
            throw new IllegalArgumentException("String value is null");
        }
        int iIndexOf = str.indexOf(";");
        String strTrim3 = null;
        if (iIndexOf > -1) {
            strTrim = str.substring(iIndexOf + 1).trim();
            str = str.substring(0, iIndexOf);
        } else {
            strTrim = null;
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length < 2 && str.equals("*")) {
            strTrim2 = "*";
            strTrim3 = strTrim2;
        } else if (strArrSplit.length == 2) {
            strTrim3 = strArrSplit[0].trim();
            strTrim2 = strArrSplit[1].trim();
        } else {
            if (strArrSplit.length != 2) {
                throw new IllegalArgumentException("Error parsing string: " + str);
            }
            strTrim2 = null;
        }
        if (strTrim == null || strTrim.length() <= 0) {
            return new c(strTrim3, strTrim2);
        }
        HashMap map = new HashMap();
        for (int iD = 0; iD < strTrim.length(); iD = d(map, strTrim, iD)) {
        }
        return new c(strTrim3, strTrim2, map);
    }

    public Map<String, String> b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public String e() {
        return getType() + "/" + c();
    }

    public String getType() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = ((this.a.toLowerCase().hashCode() * 31) + this.b.toLowerCase().hashCode()) * 31;
        Map<String, String> map = this.c;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(e());
        if (b() != null || b().size() > 0) {
            for (String str : b().keySet()) {
                sb.append(";");
                sb.append(str);
                sb.append("=\"");
                sb.append(b().get(str));
                sb.append("\"");
            }
        }
        return sb.toString();
    }

    public static int d(Map<String, String> map, String str, int i) {
        int iA = a(str, i);
        String strTrim = str.substring(i, iA).trim();
        if (iA < str.length() && str.charAt(iA) == '=') {
            iA++;
        }
        StringBuilder sb = new StringBuilder(str.length() - iA);
        boolean z = false;
        boolean z2 = false;
        while (iA < str.length()) {
            char cCharAt = str.charAt(iA);
            if (cCharAt != '\"') {
                if (cCharAt != ';') {
                    if (cCharAt != '\\') {
                        sb.append(cCharAt);
                    } else if (z) {
                        sb.append(cCharAt);
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    if (!z2) {
                        map.put(strTrim, sb.toString().trim());
                        return iA + 1;
                    }
                    sb.append(cCharAt);
                }
            } else if (z) {
                sb.append(cCharAt);
                z = false;
            } else {
                z2 = !z2;
            }
            iA++;
        }
        map.put(strTrim, sb.toString().trim());
        return iA;
    }

    public c(String str, String str2) {
        this(str, str2, Collections.EMPTY_MAP);
    }
}
