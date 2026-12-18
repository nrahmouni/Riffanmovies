package nm;

import java.io.ByteArrayInputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Headers.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a implements Map<String, List<String>> {
    public final Map<String, List<String>> a;
    public boolean b;

    public a() {
        this.a = new HashMap(32);
        this.b = true;
    }

    public String[] l(String str) {
        char cCharAt;
        int iD = d(str, 0);
        int i = iD;
        while (i < str.length() && (cCharAt = str.charAt(i)) != ':' && !Character.isWhitespace(cCharAt)) {
            i++;
        }
        int i2 = i;
        while (i2 < str.length()) {
            if (str.charAt(i2) == ':') {
                i2++;
                break;
            }
            i2++;
        }
        int iD2 = d(str, i2);
        int iB = b(str);
        String[] strArr = new String[2];
        strArr[0] = str.substring(iD, i);
        strArr[1] = (str.length() < iD2 || str.length() < iB || iD2 >= iB) ? null : str.substring(iD2, iB);
        return strArr;
    }

    public static String i(ByteArrayInputStream byteArrayInputStream) {
        return j(new StringBuilder(256), byteArrayInputStream);
    }

    @Override // java.util.Map
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return obj != null && (obj instanceof String) && this.a.containsKey(g((String) obj));
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.a.containsValue(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public List<String> get(Object obj) {
        return this.a.get(g((String) obj));
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, List<String>>> entrySet() {
        return this.a.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.a.equals(obj);
    }

    public String f(String str) {
        List<String> list = this.a.get(g(str));
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public final String g(String str) {
        if (!this.b) {
            return str;
        }
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        char c = charArray[0];
        if (c >= 'a' && c <= 'z') {
            charArray[0] = (char) (c - ' ');
        }
        int length = str.length();
        for (int i = 1; i < length; i++) {
            char c2 = charArray[i];
            if (c2 >= 'A' && c2 <= 'Z') {
                charArray[i] = (char) (c2 + ' ');
            }
        }
        return new String(charArray);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
    public List<String> put(String str, List<String> list) {
        return this.a.put(g(str), list);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public List<String> remove(Object obj) {
        return this.a.remove(g((String) obj));
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.a.keySet();
    }

    @Override // java.util.Map
    public int size() {
        return this.a.size();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(512);
        for (Map.Entry<String, List<String>> entry : entrySet()) {
            sb.append(entry.getKey());
            sb.append(": ");
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(",");
            }
            sb.delete(sb.length() - 1, sb.length());
            sb.append("\r\n");
        }
        return sb.toString();
    }

    @Override // java.util.Map
    public Collection<List<String>> values() {
        return this.a.values();
    }

    public static String j(StringBuilder sb, ByteArrayInputStream byteArrayInputStream) {
        while (true) {
            int i = byteArrayInputStream.read();
            if (i == -1) {
                break;
            }
            char c = (char) i;
            if (c == '\r') {
                if (((char) byteArrayInputStream.read()) == '\n') {
                    break;
                }
                sb.append(c);
            } else {
                if (c == '\n') {
                    break;
                }
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public void a(String str, String str2) {
        String strG = g(str);
        List<String> linkedList = this.a.get(strG);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.a.put(strG, linkedList);
        }
        linkedList.add(str2);
    }

    public int b(String str) {
        int length = str.length();
        while (length > 0 && Character.isWhitespace(str.charAt(length - 1))) {
            length--;
        }
        return length;
    }

    public int d(String str, int i) {
        while (i < str.length() && Character.isWhitespace(str.charAt(i))) {
            i++;
        }
        return i;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends List<String>> map) {
        for (Map.Entry<? extends String, ? extends List<String>> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public a(Map<String, List<String>> map) {
        this.a = new HashMap(32);
        this.b = true;
        putAll(map);
    }

    public a(ByteArrayInputStream byteArrayInputStream) {
        this.a = new HashMap(32);
        this.b = true;
        StringBuilder sb = new StringBuilder(256);
        a aVar = new a();
        String strJ = j(sb, byteArrayInputStream);
        if (strJ.length() != 0) {
            String str = null;
            do {
                char cCharAt = strJ.charAt(0);
                if (str != null && (cCharAt == ' ' || cCharAt == '\t')) {
                    List<String> list = aVar.get(str);
                    int size = list.size() - 1;
                    list.set(size, list.get(size) + strJ.trim());
                } else {
                    String[] strArrL = l(strJ);
                    aVar.a(strArrL[0], strArrL[1]);
                    str = strArrL[0];
                }
                sb.delete(0, sb.length());
                strJ = j(sb, byteArrayInputStream);
            } while (strJ.length() != 0);
        }
        putAll(aVar);
    }

    public a(boolean z) {
        this.a = new HashMap(32);
        this.b = z;
    }
}
