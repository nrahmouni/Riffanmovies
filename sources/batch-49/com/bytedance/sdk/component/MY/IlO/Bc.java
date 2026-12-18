package com.bytedance.sdk.component.MY.IlO;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class Bc {
    private static final char[] tV = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final List<String> Bc;
    private final String Cc;
    private final String DmF;
    public final int EO;
    public final String IlO;
    public final String MY;
    private final String NV;
    private final List<String> lEW;
    private final String vCE;

    public static final class IlO {
        public List<String> Bc;
        public String IlO;
        public String lEW;
        public String tV;
        public final List<String> vCE;
        public String MY = "";
        public String EO = "";
        public int Cc = -1;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.MY.IlO.Bc$IlO$IlO, reason: collision with other inner class name */
        public enum EnumC0013IlO {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        private boolean Cc(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean vCE(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        public IlO EO(String str) {
            if (str != null) {
                return IlO(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public IlO IlO(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.IlO = "http";
            } else {
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: ".concat(str));
                }
                this.IlO = "https";
            }
            return this;
        }

        public IlO MY(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strCc = Cc(str, 0, str.length());
            if (strCc == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.tV = strCc;
            return this;
        }

        public IlO tV(String str) {
            this.Bc = str != null ? Bc.MY(Bc.IlO(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        private static String Cc(String str, int i, int i2) {
            return com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(Bc.IlO(str, i, i2, false));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.IlO);
            sb.append("://");
            if (!this.MY.isEmpty() || !this.EO.isEmpty()) {
                sb.append(this.MY);
                if (!this.EO.isEmpty()) {
                    sb.append(':');
                    sb.append(this.EO);
                }
                sb.append('@');
            }
            if (this.tV.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.tV);
                sb.append(']');
            } else {
                sb.append(this.tV);
            }
            int iIlO = IlO();
            if (iIlO != Bc.IlO(this.IlO)) {
                sb.append(':');
                sb.append(iIlO);
            }
            Bc.IlO(sb, this.vCE);
            if (this.Bc != null) {
                sb.append('?');
                Bc.MY(sb, this.Bc);
            }
            if (this.lEW != null) {
                sb.append('#');
                sb.append(this.lEW);
            }
            return sb.toString();
        }

        public IlO() {
            ArrayList arrayList = new ArrayList();
            this.vCE = arrayList;
            arrayList.add("");
        }

        private void EO() {
            List<String> list = this.vCE;
            if (list.remove(list.size() - 1).isEmpty() && !this.vCE.isEmpty()) {
                List<String> list2 = this.vCE;
                list2.set(list2.size() - 1, "");
            } else {
                this.vCE.add("");
            }
        }

        private static int tV(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i >= i2) {
                            break;
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private static int vCE(String str, int i, int i2) {
            try {
                int i3 = Integer.parseInt(Bc.IlO(str, i, i2, "", false, false, false, true, null));
                if (i3 <= 0 || i3 > 65535) {
                    return -1;
                }
                return i3;
            } catch (NumberFormatException unused) {
            }
        }

        public Bc MY() {
            if (this.IlO != null) {
                if (this.tV != null) {
                    return new Bc(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private static int EO(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public int IlO() {
            int i = this.Cc;
            return i != -1 ? i : Bc.IlO(this.IlO);
        }

        private IlO IlO(String str, boolean z) {
            int i = 0;
            do {
                int iIlO = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, i, str.length(), "/\\");
                IlO(str, i, iIlO, iIlO < str.length(), z);
                i = iIlO + 1;
            } while (i <= str.length());
            return this;
        }

        private static int MY(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public IlO IlO(String str, String str2) {
            if (str != null) {
                if (this.Bc == null) {
                    this.Bc = new ArrayList();
                }
                this.Bc.add(Bc.IlO(str, " \"'<>#&=", true, false, true, true));
                this.Bc.add(str2 != null ? Bc.IlO(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public EnumC0013IlO IlO(Bc bc, String str) {
            int iIlO;
            int i;
            int iIlO2 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, 0, str.length());
            int iMY = com.bytedance.sdk.component.MY.IlO.MY.DmF.MY(str, iIlO2, str.length());
            if (MY(str, iIlO2, iMY) != -1) {
                if (str.regionMatches(true, iIlO2, "https:", 0, 6)) {
                    this.IlO = "https";
                    iIlO2 += 6;
                } else if (str.regionMatches(true, iIlO2, "http:", 0, 5)) {
                    this.IlO = "http";
                    iIlO2 += 5;
                } else {
                    return EnumC0013IlO.UNSUPPORTED_SCHEME;
                }
            } else if (bc != null) {
                this.IlO = bc.IlO;
            } else {
                return EnumC0013IlO.MISSING_SCHEME;
            }
            int iEO = EO(str, iIlO2, iMY);
            char c = '?';
            char c2 = '#';
            if (iEO < 2 && bc != null && bc.IlO.equals(this.IlO)) {
                this.MY = bc.MY();
                this.EO = bc.EO();
                this.tV = bc.MY;
                this.Cc = bc.EO;
                this.vCE.clear();
                this.vCE.addAll(bc.tV());
                if (iIlO2 == iMY || str.charAt(iIlO2) == '#') {
                    tV(bc.Cc());
                }
            } else {
                boolean z = false;
                boolean z2 = false;
                int i2 = iIlO2 + iEO;
                while (true) {
                    iIlO = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, i2, iMY, "@/\\?#");
                    byte bCharAt = iIlO != iMY ? str.charAt(iIlO) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c2 || bCharAt == 47 || bCharAt == 92 || bCharAt == c) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z) {
                            int iIlO3 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, i2, iIlO, ':');
                            i = iIlO;
                            String strIlO = Bc.IlO(str, i2, iIlO3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strIlO = this.MY + "%40" + strIlO;
                            }
                            this.MY = strIlO;
                            if (iIlO3 != i) {
                                this.EO = Bc.IlO(str, iIlO3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = iIlO;
                            this.EO += "%40" + Bc.IlO(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                        c = '?';
                        c2 = '#';
                    }
                }
                int iTV = tV(str, i2, iIlO);
                int i3 = iTV + 1;
                if (i3 < iIlO) {
                    this.tV = Cc(str, i2, iTV);
                    int iVCE = vCE(str, i3, iIlO);
                    this.Cc = iVCE;
                    if (iVCE == -1) {
                        return EnumC0013IlO.INVALID_PORT;
                    }
                } else {
                    this.tV = Cc(str, i2, iTV);
                    this.Cc = Bc.IlO(this.IlO);
                }
                if (this.tV == null) {
                    return EnumC0013IlO.INVALID_HOST;
                }
                iIlO2 = iIlO;
            }
            int iIlO4 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, iIlO2, iMY, "?#");
            IlO(str, iIlO2, iIlO4);
            if (iIlO4 < iMY && str.charAt(iIlO4) == '?') {
                int iIlO5 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, iIlO4, iMY, '#');
                this.Bc = Bc.MY(Bc.IlO(str, iIlO4 + 1, iIlO5, " \"'<>#", true, false, true, true, null));
                iIlO4 = iIlO5;
            }
            if (iIlO4 < iMY && str.charAt(iIlO4) == '#') {
                this.lEW = Bc.IlO(str, 1 + iIlO4, iMY, "", true, false, false, false, null);
            }
            return EnumC0013IlO.SUCCESS;
        }

        private void IlO(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != '/' && cCharAt != '\\') {
                List<String> list = this.vCE;
                list.set(list.size() - 1, "");
            } else {
                this.vCE.clear();
                this.vCE.add("");
                i++;
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, i3, i2, "/\\");
                boolean z = i < i2;
                IlO(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        private void IlO(String str, int i, int i2, boolean z, boolean z2) {
            String strIlO = Bc.IlO(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (Cc(strIlO)) {
                return;
            }
            if (vCE(strIlO)) {
                EO();
                return;
            }
            List<String> list = this.vCE;
            if (list.get(list.size() - 1).isEmpty()) {
                List<String> list2 = this.vCE;
                list2.set(list2.size() - 1, strIlO);
            } else {
                this.vCE.add(strIlO);
            }
            if (z) {
                this.vCE.add("");
            }
        }
    }

    public String EO() {
        if (this.vCE.isEmpty()) {
            return "";
        }
        return this.NV.substring(this.NV.indexOf(58, this.IlO.length() + 3) + 1, this.NV.indexOf(64));
    }

    public URL IlO() {
        try {
            return new URL(this.NV);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String MY() {
        if (this.Cc.isEmpty()) {
            return "";
        }
        int length = this.IlO.length() + 3;
        String str = this.NV;
        return this.NV.substring(length, com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, length, str.length(), ":@"));
    }

    public String Cc() {
        if (this.lEW == null) {
            return null;
        }
        int iIndexOf = this.NV.indexOf(63) + 1;
        String str = this.NV;
        return this.NV.substring(iIndexOf, com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, iIndexOf, str.length(), '#'));
    }

    public boolean equals(Object obj) {
        return (obj instanceof Bc) && ((Bc) obj).NV.equals(this.NV);
    }

    public int hashCode() {
        return this.NV.hashCode();
    }

    public List<String> tV() {
        int iIndexOf = this.NV.indexOf(47, this.IlO.length() + 3);
        String str = this.NV;
        int iIlO = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iIlO) {
            int i = iIndexOf + 1;
            int iIlO2 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(this.NV, i, iIlO, '/');
            arrayList.add(this.NV.substring(i, iIlO2));
            iIndexOf = iIlO2;
        }
        return arrayList;
    }

    public String toString() {
        return this.NV;
    }

    public Bc(IlO ilO) {
        List<String> listIlO;
        this.IlO = ilO.IlO;
        this.Cc = IlO(ilO.MY, false);
        this.vCE = IlO(ilO.EO, false);
        this.MY = ilO.tV;
        this.EO = ilO.IlO();
        this.Bc = IlO(ilO.vCE, false);
        List<String> list = ilO.Bc;
        if (list != null) {
            listIlO = IlO(list, true);
        } else {
            listIlO = null;
        }
        this.lEW = listIlO;
        String str = ilO.lEW;
        this.DmF = str != null ? IlO(str, false) : null;
        this.NV = ilO.toString();
    }

    public static int IlO(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static Bc EO(String str) {
        IlO ilO = new IlO();
        if (ilO.IlO((Bc) null, str) == IlO.EnumC0013IlO.SUCCESS) {
            return ilO.MY();
        }
        return null;
    }

    public static void IlO(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public static void MY(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static String IlO(String str, boolean z) {
        return IlO(str, 0, str.length(), z);
    }

    private List<String> IlO(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? IlO(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<String> MY(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 != -1 && iIndexOf2 <= iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            } else {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static String IlO(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                com.bytedance.sdk.component.MY.IlO.MY.IlO ilO = new com.bytedance.sdk.component.MY.IlO.MY.IlO();
                ilO.IlO(str, i, i3);
                IlO(ilO, str, i3, i2, z);
                return ilO.EO();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039 */
    public static void IlO(com.bytedance.sdk.component.MY.IlO.MY.IlO ilO, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iIlO = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str.charAt(i + 1));
                int iIlO2 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str.charAt(i3));
                if (iIlO != -1 && iIlO2 != -1) {
                    ilO.MY((iIlO << 4) + iIlO2);
                    i = i3;
                } else {
                    ilO.IlO(iCodePointAt);
                }
            } else if (iCodePointAt == 43 && z) {
                ilO.MY(32);
            } else {
                ilO.IlO(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static boolean IlO(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str.charAt(i + 1)) != -1 && com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str.charAt(i3)) != -1;
    }

    public static String IlO(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z4)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || IlO(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3))) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            com.bytedance.sdk.component.MY.IlO.MY.IlO ilO = new com.bytedance.sdk.component.MY.IlO.MY.IlO();
            ilO.IlO(str, i, iCharCount);
            IlO(ilO, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
            return ilO.EO();
        }
        return str.substring(i, i2);
    }

    public static void IlO(com.bytedance.sdk.component.MY.IlO.MY.IlO ilO, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.MY.IlO.MY.IlO ilO2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    ilO.IlO(z ? "+" : "%2B");
                } else if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && (iCodePointAt != 37 || (z && (!z2 || IlO(str, i, i2)))))) {
                    ilO.IlO(iCodePointAt);
                } else {
                    if (ilO2 == null) {
                        ilO2 = new com.bytedance.sdk.component.MY.IlO.MY.IlO();
                    }
                    if (charset != null && !charset.equals(com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO)) {
                        ilO2.IlO(str, i, Character.charCount(iCodePointAt) + i, charset);
                    } else {
                        ilO2.IlO(iCodePointAt);
                    }
                    while (!ilO2.IlO()) {
                        int iMY = ilO2.MY() & 255;
                        ilO.MY(37);
                        char[] cArr = tV;
                        ilO.MY(cArr[(iMY >> 4) & 15]);
                        ilO.MY(cArr[iMY & 15]);
                    }
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static String IlO(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return IlO(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
