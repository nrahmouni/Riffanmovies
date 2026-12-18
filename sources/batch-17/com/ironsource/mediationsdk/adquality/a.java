package com.ironsource.mediationsdk.adquality;

import com.ironsource.ti;
import com.ironsource.vr;
import java.util.LinkedHashSet;
import org.json.JSONArray;
import org.json.JSONException;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a {
    public static final b a = new b(null);
    private static EnumC0001a b = EnumC0001a.DONT_INITIALIZE;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.adquality.a$a, reason: collision with other inner class name */
    public enum EnumC0001a {
        DONT_INITIALIZE(0),
        LEVELPLAY_ONLY(1),
        ALL_MEDIATIONS(2),
        OTHER_ONLY(3);

        public static final C0002a b = new C0002a(null);
        private final int a;

        /* JADX INFO: renamed from: com.ironsource.mediationsdk.adquality.a$a$a, reason: collision with other inner class name */
        public static final class C0002a {
            private C0002a() {
            }

            public /* synthetic */ C0002a(i iVar) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:13:0x001d */
            /* JADX WARN: Code duplicated, block: B:17:? */
            public final EnumC0001a a(int i) {
                for (EnumC0001a enumC0001a : EnumC0001a.values()) {
                    if (enumC0001a.b() == i) {
                        if (enumC0001a == null) {
                            return EnumC0001a.DONT_INITIALIZE;
                        }
                        return enumC0001a;
                    }
                }
                enumC0001a = null;
                if (enumC0001a == null) {
                    return EnumC0001a.DONT_INITIALIZE;
                }
                return enumC0001a;
            }
        }

        EnumC0001a(int i) {
            this.a = i;
        }

        public final int b() {
            return this.a;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }

        public final EnumC0001a a() {
            return a.b;
        }

        public final void a(EnumC0001a enumC0001a) {
            p.g(enumC0001a, "<set-?>");
            a.b = enumC0001a;
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC0001a.values().length];
            try {
                iArr[EnumC0001a.LEVELPLAY_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0001a.ALL_MEDIATIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0001a.OTHER_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public final void a(int i) {
        b = EnumC0001a.b.a(i);
    }

    public final boolean b() throws JSONException {
        vr vrVar;
        vr vrVar2;
        JSONArray jSONArrayOptJSONArray = new ti().a().optJSONArray("inm");
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            int i2 = jSONArrayOptJSONArray.getInt(i);
            vr[] vrVarArrValues = vr.values();
            int length2 = vrVarArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    vrVar2 = null;
                    break;
                }
                vrVar2 = vrVarArrValues[i3];
                if (vrVar2.b() == i2) {
                    break;
                }
                i3++;
            }
            if (vrVar2 != null) {
                linkedHashSet.add(vrVar2);
            }
        }
        int i4 = c.a[b.ordinal()];
        if (i4 == 1) {
            vrVar = vr.b;
        } else {
            if (i4 == 2) {
                return linkedHashSet.contains(vr.b) || linkedHashSet.contains(vr.c);
            }
            if (i4 != 3) {
                return false;
            }
            vrVar = vr.c;
        }
        return linkedHashSet.contains(vrVar);
    }
}
