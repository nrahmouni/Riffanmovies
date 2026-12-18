package org.eclipse.jetty.util;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class StringMap extends AbstractMap implements Externalizable {
    public static final boolean CASE_INSENSTIVE = true;
    public static final int __HASH_WIDTH = 17;
    public HashSet _entrySet;
    public boolean _ignoreCase;
    public c _nullEntry;
    public Object _nullValue;
    public b _root;
    public Set _umEntrySet;
    public int _width;

    public static class b implements Map.Entry {
        public char[] a;
        public char[] b;
        public b c;
        public b[] d;
        public String e;
        public Object f;

        public b() {
        }

        public b a(StringMap stringMap, int i) {
            b bVar = new b();
            char[] cArr = this.a;
            int length = cArr.length - i;
            this.a = new char[i];
            bVar.a = new char[length];
            System.arraycopy(cArr, 0, this.a, 0, i);
            System.arraycopy(cArr, i, bVar.a, 0, length);
            char[] cArr2 = this.b;
            if (cArr2 != null) {
                this.b = new char[i];
                bVar.b = new char[length];
                System.arraycopy(cArr2, 0, this.b, 0, i);
                System.arraycopy(cArr2, i, bVar.b, 0, length);
            }
            bVar.e = this.e;
            bVar.f = this.f;
            this.e = null;
            this.f = null;
            if (stringMap._entrySet.remove(this)) {
                stringMap._entrySet.add(bVar);
            }
            bVar.d = this.d;
            int i2 = stringMap._width;
            b[] bVarArr = new b[i2];
            this.d = bVarArr;
            bVarArr[bVar.a[0] % i2] = bVar;
            char[] cArr3 = bVar.b;
            if (cArr3 != null) {
                char c = cArr3[0];
                if (bVarArr[c % i2] != bVar) {
                    bVarArr[c % i2] = bVar;
                }
            }
            return bVar;
        }

        public final void b(StringBuilder sb) {
            sb.append("{[");
            if (this.a != null) {
                int i = 0;
                while (true) {
                    char[] cArr = this.a;
                    if (i >= cArr.length) {
                        break;
                    }
                    sb.append(cArr[i]);
                    i++;
                }
            } else {
                sb.append('-');
            }
            sb.append(':');
            sb.append(this.e);
            sb.append('=');
            sb.append(this.f);
            sb.append(']');
            if (this.d != null) {
                for (int i2 = 0; i2 < this.d.length; i2++) {
                    sb.append('|');
                    b bVar = this.d[i2];
                    if (bVar != null) {
                        bVar.b(sb);
                    } else {
                        sb.append("-");
                    }
                }
            }
            sb.append('}');
            if (this.c != null) {
                sb.append(",\n");
                this.c.b(sb);
            }
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.e;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f;
            this.f = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            b(sb);
            return sb.toString();
        }

        public b(boolean z, String str, int i) {
            int length = str.length() - i;
            this.a = new char[length];
            this.b = new char[length];
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i + i2);
                this.a[i2] = cCharAt;
                if (z) {
                    if (Character.isUpperCase(cCharAt)) {
                        cCharAt = Character.toLowerCase(cCharAt);
                    } else if (Character.isLowerCase(cCharAt)) {
                        cCharAt = Character.toUpperCase(cCharAt);
                    }
                    this.b[i2] = cCharAt;
                }
            }
        }
    }

    public class c implements Map.Entry {
        public c() {
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return null;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return StringMap.this._nullValue;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            StringMap stringMap = StringMap.this;
            Object obj2 = stringMap._nullValue;
            stringMap._nullValue = obj;
            return obj2;
        }

        public String toString() {
            return "[:null=" + StringMap.this._nullValue + "]";
        }
    }

    public StringMap() {
        this._width = 17;
        this._root = new b();
        this._ignoreCase = false;
        this._nullEntry = null;
        this._nullValue = null;
        HashSet hashSet = new HashSet(3);
        this._entrySet = hashSet;
        this._umEntrySet = Collections.unmodifiableSet(hashSet);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return this._nullEntry != null;
        }
        return getEntry(obj.toString(), 0, obj.toString().length()) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return this._nullValue;
        }
        return obj instanceof String ? get((String) obj) : get(obj.toString());
    }

    public Map.Entry getEntry(String str, int i, int i2) {
        if (str == null) {
            return this._nullEntry;
        }
        b bVar = this._root;
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            char cCharAt = str.charAt(i + i4);
            if (i3 == -1) {
                b[] bVarArr = bVar.d;
                bVar = bVarArr == null ? null : bVarArr[cCharAt % this._width];
                i3 = 0;
            }
            while (bVar != null) {
                char[] cArr = bVar.a;
                if (cArr[i3] == cCharAt || (this._ignoreCase && bVar.b[i3] == cCharAt)) {
                    i3++;
                    if (i3 == cArr.length) {
                        i3 = -1;
                    }
                } else {
                    if (i3 > 0) {
                        return null;
                    }
                    bVar = bVar.c;
                }
            }
            return null;
        }
        if (i3 > 0) {
            return null;
        }
        if (bVar == null || bVar.e != null) {
            return bVar;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return obj == null ? put((String) null, obj2) : put(obj.toString(), obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        return obj == null ? remove((String) null) : remove(obj.toString());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this._root = new b();
        this._nullEntry = null;
        this._nullValue = null;
        this._entrySet.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return this._umEntrySet;
    }

    public Map.Entry getBestEntry(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            return this._nullEntry;
        }
        b bVar = this._root;
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            char c2 = (char) bArr[i + i4];
            if (i3 == -1) {
                b[] bVarArr = bVar.d;
                b bVar2 = bVarArr == null ? null : bVarArr[c2 % this._width];
                if (bVar2 == null && i4 > 0) {
                    return bVar;
                }
                bVar = bVar2;
                i3 = 0;
            }
            while (bVar != null) {
                char[] cArr = bVar.a;
                if (cArr[i3] == c2 || (this._ignoreCase && bVar.b[i3] == c2)) {
                    i3++;
                    if (i3 == cArr.length) {
                        i3 = -1;
                    }
                } else {
                    if (i3 > 0) {
                        return null;
                    }
                    bVar = bVar.c;
                }
            }
            return null;
        }
        if (i3 > 0) {
            return null;
        }
        if (bVar == null || bVar.e != null) {
            return bVar;
        }
        return null;
    }

    public int getWidth() {
        return this._width;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this._entrySet.isEmpty();
    }

    public boolean isIgnoreCase() {
        return this._ignoreCase;
    }

    public void setIgnoreCase(boolean z) {
        if (this._root.d != null) {
            throw new IllegalStateException("Must be set before first put");
        }
        this._ignoreCase = z;
    }

    public void setWidth(int i) {
        this._width = i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this._entrySet.size();
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        HashMap map = new HashMap(this);
        objectOutput.writeBoolean(this._ignoreCase);
        objectOutput.writeObject(map);
    }

    public Object put(String str, Object obj) {
        if (str == null) {
            Object obj2 = this._nullValue;
            this._nullValue = obj;
            if (this._nullEntry == null) {
                c cVar = new c();
                this._nullEntry = cVar;
                this._entrySet.add(cVar);
            }
            return obj2;
        }
        b bVar = this._root;
        b bVar2 = null;
        b bVar3 = null;
        int i = 0;
        int i2 = -1;
        loop0: while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (i2 == -1) {
                b[] bVarArr = bVar.d;
                bVar2 = null;
                bVar3 = bVar;
                bVar = bVarArr == null ? null : bVarArr[cCharAt % this._width];
                i2 = 0;
            }
            while (true) {
                if (bVar != null) {
                    char[] cArr = bVar.a;
                    if (cArr[i2] == cCharAt || (this._ignoreCase && bVar.b[i2] == cCharAt)) {
                        i2++;
                        if (i2 == cArr.length) {
                            bVar2 = null;
                        } else {
                            bVar2 = null;
                        }
                        i++;
                    } else if (i2 == 0) {
                        bVar2 = bVar;
                        bVar = bVar.c;
                    } else {
                        bVar.a(this, i2);
                        i--;
                    }
                    i2 = -1;
                    i++;
                } else {
                    bVar = new b(this._ignoreCase, str, i);
                    if (bVar2 == null) {
                        if (bVar3 != null) {
                            if (bVar3.d == null) {
                                bVar3.d = new b[this._width];
                            }
                            b[] bVarArr2 = bVar3.d;
                            int i3 = this._width;
                            bVarArr2[cCharAt % i3] = bVar;
                            char[] cArr2 = bVar.b;
                            int i4 = cArr2[0] % i3;
                            if (cArr2 != null && bVar.a[0] % i3 != i4) {
                                b bVar4 = bVarArr2[i4];
                                if (bVar4 == null) {
                                    bVarArr2[i4] = bVar;
                                    break loop0;
                                }
                                while (true) {
                                    b bVar5 = bVar4.c;
                                    if (bVar5 == null) {
                                        break;
                                    }
                                    bVar4 = bVar5;
                                }
                                bVar4.c = bVar;
                                break loop0;
                            }
                            break loop0;
                            break loop0;
                        }
                        this._root = bVar;
                        break loop0;
                    }
                    bVar2.c = bVar;
                    break loop0;
                }
            }
        }
        if (bVar == null) {
            return null;
        }
        if (i2 > 0) {
            bVar.a(this, i2);
        }
        Object obj3 = bVar.f;
        bVar.e = str;
        bVar.f = obj;
        this._entrySet.add(bVar);
        return obj3;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        boolean z = objectInput.readBoolean();
        HashMap map = (HashMap) objectInput.readObject();
        setIgnoreCase(z);
        putAll(map);
    }

    public Object remove(String str) {
        if (str == null) {
            Object obj = this._nullValue;
            c cVar = this._nullEntry;
            if (cVar != null) {
                this._entrySet.remove(cVar);
                this._nullEntry = null;
                this._nullValue = null;
            }
            return obj;
        }
        b bVar = this._root;
        int i = -1;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (i == -1) {
                b[] bVarArr = bVar.d;
                bVar = bVarArr == null ? null : bVarArr[cCharAt % this._width];
                i = 0;
            }
            while (bVar != null) {
                char[] cArr = bVar.a;
                if (cArr[i] != cCharAt && (!this._ignoreCase || bVar.b[i] != cCharAt)) {
                    if (i > 0) {
                        return null;
                    }
                    bVar = bVar.c;
                } else {
                    i++;
                    if (i == cArr.length) {
                        i = -1;
                    }
                }
            }
            return null;
        }
        if (i > 0) {
            return null;
        }
        if (bVar != null && bVar.e == null) {
            return null;
        }
        Object obj2 = bVar.f;
        this._entrySet.remove(bVar);
        bVar.f = null;
        bVar.e = null;
        return obj2;
    }

    public Object get(String str) {
        if (str == null) {
            return this._nullValue;
        }
        Map.Entry entry = getEntry(str, 0, str.length());
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    public StringMap(boolean z) {
        this();
        this._ignoreCase = z;
    }

    public Map.Entry getEntry(char[] cArr, int i, int i2) {
        if (cArr == null) {
            return this._nullEntry;
        }
        b bVar = this._root;
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            char c2 = cArr[i + i4];
            if (i3 == -1) {
                b[] bVarArr = bVar.d;
                bVar = bVarArr == null ? null : bVarArr[c2 % this._width];
                i3 = 0;
            }
            while (bVar != null) {
                char[] cArr2 = bVar.a;
                if (cArr2[i3] != c2 && (!this._ignoreCase || bVar.b[i3] != c2)) {
                    if (i3 > 0) {
                        return null;
                    }
                    bVar = bVar.c;
                } else {
                    i3++;
                    if (i3 == cArr2.length) {
                        i3 = -1;
                    }
                }
            }
            return null;
        }
        if (i3 > 0) {
            return null;
        }
        if (bVar == null || bVar.e != null) {
            return bVar;
        }
        return null;
    }

    public StringMap(boolean z, int i) {
        this();
        this._ignoreCase = z;
        this._width = i;
    }
}
