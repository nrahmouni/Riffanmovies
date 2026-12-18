package com.fyber.inneractive.sdk.config;

import android.text.TextUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.TapAction;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.enums.Vendor;
import com.fyber.inneractive.sdk.external.InvalidAppIdException;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0008f implements com.fyber.inneractive.sdk.cache.a {
    public boolean a = false;

    public final String a() {
        String str = IAConfigManager.O.c;
        StringBuilder sb = new StringBuilder("https://");
        int i = AbstractC0013k.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.baseConfigUrl");
        if (TextUtils.isEmpty(property)) {
            sb.append("cdn2.inner-active.mobi/ia-sdk-config/apps/");
        } else {
            sb.append(property);
        }
        sb.append(str);
        sb.append('/');
        sb.append(str);
        sb.append(".json");
        String string = sb.toString();
        IAlog.d("%s: %s", new Object[]{"APP_CONFIG_REQUEST", string});
        return string;
    }

    public final String b() {
        return "IALastModifiedFromHeader";
    }

    public final String c() {
        return "inneractive.config";
    }

    public final boolean d() {
        String string = com.fyber.inneractive.sdk.util.o.a.getSharedPreferences("IAConfigurationPreferences", 0).getString("cached.config.appid", null);
        return string != null && string.equalsIgnoreCase(IAConfigManager.O.c);
    }

    public final void a(Object obj) {
        H h = (H) obj;
        if (h == null || h.a == null) {
            return;
        }
        com.fyber.inneractive.sdk.util.o.a.getSharedPreferences("IAConfigurationPreferences", 0).edit().putString("cached.config.appid", h.a).apply();
    }

    public final void a(String str, Throwable th) {
        String strSubstring;
        String name;
        String localizedMessage;
        if (this.a) {
            return;
        }
        this.a = true;
        if (TextUtils.isEmpty(str)) {
            strSubstring = "Empty Json Data";
        } else {
            strSubstring = str.substring(0, str.length() > 501 ? 500 : str.length() - 1);
        }
        if (th != null) {
            name = th.getClass().getName();
            localizedMessage = th.getLocalizedMessage();
        } else {
            name = "Bad remote configuration";
            localizedMessage = "Internal error";
        }
        String str2 = IAConfigManager.O.c;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(com.fyber.inneractive.sdk.network.t.FATAL_CONFIGURATION_ERROR);
        if (localizedMessage == null) {
            localizedMessage = "No message";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "EMPTY_APP_ID";
        }
        wVar.a(new Object[]{"exception", name, PglCryptUtils.KEY_MESSAGE, localizedMessage, "data", strSubstring, "appId", str2}).a(null);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01e2 */
    /* JADX WARN: Code duplicated, block: B:111:0x01e8 */
    /* JADX WARN: Code duplicated, block: B:112:0x01eb */
    /* JADX WARN: Code duplicated, block: B:114:0x01ee */
    /* JADX WARN: Code duplicated, block: B:115:0x01f1 */
    /* JADX WARN: Code duplicated, block: B:120:0x0213 */
    /* JADX WARN: Code duplicated, block: B:121:0x0216 */
    /* JADX WARN: Code duplicated, block: B:123:0x0219 */
    /* JADX WARN: Code duplicated, block: B:124:0x021c */
    /* JADX WARN: Code duplicated, block: B:127:0x0239 */
    /* JADX WARN: Code duplicated, block: B:128:0x023c */
    /* JADX WARN: Code duplicated, block: B:130:0x023f */
    /* JADX WARN: Code duplicated, block: B:131:0x0244 */
    /* JADX WARN: Code duplicated, block: B:134:0x025e */
    /* JADX WARN: Code duplicated, block: B:135:0x0260 */
    /* JADX WARN: Code duplicated, block: B:138:0x0270 */
    /* JADX WARN: Code duplicated, block: B:139:0x0273 */
    /* JADX WARN: Code duplicated, block: B:141:0x0276 */
    /* JADX WARN: Code duplicated, block: B:142:0x0279 */
    /* JADX WARN: Code duplicated, block: B:145:0x0294 */
    /* JADX WARN: Code duplicated, block: B:146:0x0297 */
    /* JADX WARN: Code duplicated, block: B:148:0x029a */
    /* JADX WARN: Code duplicated, block: B:149:0x029d */
    /* JADX WARN: Code duplicated, block: B:152:0x02ba */
    /* JADX WARN: Code duplicated, block: B:153:0x02bd */
    /* JADX WARN: Code duplicated, block: B:155:0x02c0 */
    /* JADX WARN: Code duplicated, block: B:156:0x02c3 */
    /* JADX WARN: Code duplicated, block: B:159:0x02db */
    /* JADX WARN: Code duplicated, block: B:160:0x02dd */
    /* JADX WARN: Code duplicated, block: B:163:0x02f1 */
    /* JADX WARN: Code duplicated, block: B:164:0x02f4 */
    /* JADX WARN: Code duplicated, block: B:166:0x02f7 */
    /* JADX WARN: Code duplicated, block: B:167:0x02fa */
    /* JADX WARN: Code duplicated, block: B:170:0x0319 */
    /* JADX WARN: Code duplicated, block: B:173:0x0323 */
    /* JADX WARN: Code duplicated, block: B:174:0x0326 */
    /* JADX WARN: Code duplicated, block: B:176:0x0329 */
    /* JADX WARN: Code duplicated, block: B:177:0x032c */
    /* JADX WARN: Code duplicated, block: B:180:0x0347 */
    /* JADX WARN: Code duplicated, block: B:181:0x034a */
    /* JADX WARN: Code duplicated, block: B:183:0x034d */
    /* JADX WARN: Code duplicated, block: B:184:0x0350 */
    /* JADX WARN: Code duplicated, block: B:187:0x0370 */
    /* JADX WARN: Code duplicated, block: B:197:0x03a1 */
    /* JADX WARN: Code duplicated, block: B:198:0x03a4 */
    /* JADX WARN: Code duplicated, block: B:201:0x03a9 */
    /* JADX WARN: Code duplicated, block: B:202:0x03ac */
    /* JADX WARN: Code duplicated, block: B:205:0x03b1 */
    /* JADX WARN: Code duplicated, block: B:206:0x03b4 */
    /* JADX WARN: Code duplicated, block: B:209:0x03dc */
    /* JADX WARN: Code duplicated, block: B:210:0x03df */
    /* JADX WARN: Code duplicated, block: B:212:0x03e2 */
    /* JADX WARN: Code duplicated, block: B:213:0x03e5 */
    /* JADX WARN: Code duplicated, block: B:215:0x03e8 */
    /* JADX WARN: Code duplicated, block: B:216:0x03eb */
    /* JADX WARN: Code duplicated, block: B:223:0x0414 */
    /* JADX WARN: Code duplicated, block: B:226:0x041d */
    /* JADX WARN: Code duplicated, block: B:227:0x0420 */
    /* JADX WARN: Code duplicated, block: B:229:0x0423 */
    /* JADX WARN: Code duplicated, block: B:230:0x0426 */
    /* JADX WARN: Code duplicated, block: B:232:0x0429 */
    /* JADX WARN: Code duplicated, block: B:233:0x042c */
    /* JADX WARN: Code duplicated, block: B:240:0x0453 */
    /* JADX WARN: Code duplicated, block: B:243:0x045c */
    /* JADX WARN: Code duplicated, block: B:244:0x045f */
    /* JADX WARN: Code duplicated, block: B:246:0x0462 */
    /* JADX WARN: Code duplicated, block: B:247:0x0465 */
    /* JADX WARN: Code duplicated, block: B:249:0x0468 */
    /* JADX WARN: Code duplicated, block: B:250:0x046c */
    /* JADX WARN: Code duplicated, block: B:257:0x0491 */
    /* JADX WARN: Code duplicated, block: B:277:0x0391 */
    /* JADX WARN: Code duplicated, block: B:278:0x0205 */
    /* JADX WARN: Code duplicated, block: B:284:0x0181 */
    /* JADX WARN: Code duplicated, block: B:286:0x0381 */
    /* JADX WARN: Code duplicated, block: B:32:0x009c */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:46:0x00da */
    /* JADX WARN: Code duplicated, block: B:56:0x010d */
    /* JADX WARN: Code duplicated, block: B:57:0x0110 */
    /* JADX WARN: Code duplicated, block: B:59:0x0113 */
    /* JADX WARN: Code duplicated, block: B:60:0x0118 */
    /* JADX WARN: Code duplicated, block: B:63:0x0136 */
    /* JADX WARN: Code duplicated, block: B:64:0x0139 */
    /* JADX WARN: Code duplicated, block: B:66:0x013c */
    /* JADX WARN: Code duplicated, block: B:67:0x013f */
    /* JADX WARN: Code duplicated, block: B:88:0x0191 */
    public static H a(com.fyber.inneractive.sdk.config.remote.e eVar) {
        boolean z;
        com.fyber.inneractive.sdk.config.remote.b bVar;
        Iterator it;
        Iterator it2;
        com.fyber.inneractive.sdk.config.remote.j jVar;
        com.fyber.inneractive.sdk.config.remote.f fVar;
        Set set;
        com.fyber.inneractive.sdk.config.remote.f fVar2;
        Set set2;
        com.fyber.inneractive.sdk.config.remote.f fVar3;
        Set set3;
        V v;
        com.fyber.inneractive.sdk.config.remote.k kVar;
        com.fyber.inneractive.sdk.config.remote.k kVar2;
        com.fyber.inneractive.sdk.config.remote.k kVar3;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Set set4;
        Set set5;
        int i;
        Set set6;
        Set<Vendor> set7;
        UnitDisplayType unitDisplayType;
        UnitDisplayType unitDisplayType2;
        U u;
        com.fyber.inneractive.sdk.config.remote.j jVar2;
        com.fyber.inneractive.sdk.config.remote.j jVar3;
        com.fyber.inneractive.sdk.config.remote.j jVar4;
        UnitDisplayType unitDisplayType3;
        Boolean bool;
        Boolean bool2;
        Object objA;
        Integer num9;
        Integer num10;
        Integer num11;
        Integer num12;
        Integer num13;
        int iIntValue;
        Boolean bool3;
        Boolean bool4;
        Orientation orientation;
        Orientation orientation2;
        Integer num14;
        Integer num15;
        Integer num16;
        int iIntValue2;
        Integer num17;
        Integer num18;
        Integer num19;
        Skip skip;
        Skip skip2;
        TapAction tapAction;
        TapAction tapAction2;
        ArrayList arrayList;
        com.fyber.inneractive.sdk.config.remote.j jVarA;
        ArrayList arrayList2;
        UnitDisplayType unitDisplayType4;
        com.fyber.inneractive.sdk.config.remote.b bVar2;
        com.fyber.inneractive.sdk.config.remote.b bVar3;
        L l;
        UnitDisplayType unitDisplayType5;
        Integer num20;
        Integer num21;
        Integer num22;
        Boolean bool5;
        Boolean bool6;
        Boolean bool7;
        Integer num23;
        Integer num24;
        Integer num25;
        UnitDisplayType unitDisplayType6;
        String strB;
        com.fyber.inneractive.sdk.config.remote.e eVar2 = eVar;
        H h = new H();
        h.c = eVar2.c;
        com.fyber.inneractive.sdk.config.remote.a aVar = eVar2.a;
        h.b = aVar.b;
        h.a = aVar.a;
        Iterator it3 = eVar2.b.iterator();
        while (it3.hasNext()) {
            com.fyber.inneractive.sdk.config.remote.h hVar = (com.fyber.inneractive.sdk.config.remote.h) it3.next();
            HashMap map = h.d;
            String str = hVar.a;
            com.fyber.inneractive.sdk.config.remote.a aVar2 = eVar2.a;
            HashMap map2 = h.e;
            J j = h.f;
            Q q = new Q();
            int i2 = 2;
            com.fyber.inneractive.sdk.config.remote.c[] cVarArr = {aVar2, hVar};
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    z = true;
                    break;
                }
                com.fyber.inneractive.sdk.config.remote.c cVar = cVarArr[i3];
                if (cVar != null && (strB = cVar.b()) != null && strB.equals("false")) {
                    z = false;
                    break;
                }
                i3++;
                i2 = 2;
            }
            q.b = z;
            Iterator it4 = hVar.g.iterator();
            while (it4.hasNext()) {
                com.fyber.inneractive.sdk.config.remote.i iVar = (com.fyber.inneractive.sdk.config.remote.i) it4.next();
                S s = new S();
                String str2 = iVar.a;
                if (str2 != null) {
                    String str3 = iVar.b;
                    if (str3 != null) {
                        s.a = str2;
                        s.b = str3;
                        com.fyber.inneractive.sdk.config.remote.g gVar = iVar.e;
                        if (gVar != null) {
                            P p = new P();
                            UnitDisplayType unitDisplayType7 = gVar.a;
                            if (unitDisplayType7 == UnitDisplayType.DEFAULT) {
                                p.a = unitDisplayType7;
                                s.e = p;
                                bVar = iVar.c;
                                if (bVar != null) {
                                    bVar2 = hVar.c;
                                    bVar3 = aVar2.e;
                                    l = new L();
                                    it = it3;
                                    unitDisplayType5 = bVar.a;
                                    it2 = it4;
                                    if (unitDisplayType5 != UnitDisplayType.BANNER || unitDisplayType5 == UnitDisplayType.MRECT || unitDisplayType5.isFullscreenUnit()) {
                                        l.b = bVar.a;
                                        Integer num26 = bVar.c;
                                        if (bVar2 != null) {
                                            num20 = bVar2.c;
                                        } else {
                                            num20 = null;
                                        }
                                        if (bVar3 != null) {
                                            num21 = bVar3.c;
                                        } else {
                                            num21 = null;
                                        }
                                        num22 = (Integer) a((Object) null, num26, num20, num21);
                                        if (num22 != null && num22.intValue() >= 5 && num22.intValue() <= 60) {
                                            l.a = num22;
                                        }
                                        bool5 = Boolean.TRUE;
                                        Boolean bool8 = bVar.b;
                                        if (bVar2 != null) {
                                            bool6 = bVar2.b;
                                        } else {
                                            bool6 = null;
                                        }
                                        if (bVar3 != null) {
                                            bool7 = bVar3.b;
                                        } else {
                                            bool7 = null;
                                        }
                                        Boolean bool9 = (Boolean) a(bool5, bool8, bool6, bool7);
                                        bool9.getClass();
                                        l.c = bool9;
                                        Integer num27 = bVar.d;
                                        if (bVar2 != null) {
                                            num23 = bVar2.d;
                                        } else {
                                            num23 = null;
                                        }
                                        if (bVar3 != null) {
                                            num24 = bVar3.d;
                                        } else {
                                            num24 = null;
                                        }
                                        num25 = (Integer) a((Object) null, num27, num23, num24);
                                        if (num25 != null && num25.intValue() >= 5 && num25.intValue() <= 60) {
                                            l.d = num25;
                                        }
                                        if (l.d == null && !l.c.booleanValue() && ((unitDisplayType6 = bVar.a) == UnitDisplayType.INTERSTITIAL || unitDisplayType6 == UnitDisplayType.REWARDED)) {
                                            l.c = bool5;
                                        }
                                        s.c = l;
                                    } else {
                                        it3 = it;
                                        it4 = it2;
                                    }
                                } else {
                                    h = h;
                                    it = it3;
                                    map = map;
                                    str = str;
                                    map2 = map2;
                                    it2 = it4;
                                }
                                jVar = iVar.f;
                                if (jVar != null) {
                                    unitDisplayType = jVar.j;
                                    unitDisplayType2 = UnitDisplayType.REWARDED;
                                    if (unitDisplayType == unitDisplayType2 && iVar.c == null) {
                                        L l2 = new L();
                                        s.c = l2;
                                        l2.c = Boolean.FALSE;
                                        l2.d = -1;
                                        L l3 = s.c;
                                        l3.b = unitDisplayType2;
                                        l3.a = -1;
                                    }
                                    u = new U();
                                    jVar2 = iVar.f;
                                    jVar3 = hVar.e;
                                    jVar4 = aVar2.d;
                                    unitDisplayType3 = jVar2.j;
                                    if (unitDisplayType3 == UnitDisplayType.LANDSCAPE && unitDisplayType3 != UnitDisplayType.SQUARE && unitDisplayType3 != (unitDisplayType4 = UnitDisplayType.INTERSTITIAL) && unitDisplayType3 != UnitDisplayType.VERTICAL && unitDisplayType3 != unitDisplayType2 && unitDisplayType3 != UnitDisplayType.MRECT) {
                                        if (s.e != null) {
                                            u.j = unitDisplayType4;
                                        }
                                        it3 = it;
                                        it4 = it2;
                                        h = h;
                                        map = map;
                                        str = str;
                                        map2 = map2;
                                    } else {
                                        u.j = unitDisplayType3;
                                    }
                                    Boolean bool10 = jVar2.a;
                                    if (jVar3 != null) {
                                        bool = jVar3.a;
                                    } else {
                                        bool = null;
                                    }
                                    if (jVar4 != null) {
                                        bool2 = jVar4.a;
                                    } else {
                                        bool2 = null;
                                    }
                                    objA = a((Object) null, bool10, bool, bool2);
                                    if (objA != null) {
                                        u.a = (Boolean) objA;
                                        Integer num28 = jVar2.b;
                                        if (jVar3 != null) {
                                            num9 = jVar3.b;
                                        } else {
                                            num9 = null;
                                        }
                                        if (jVar4 != null) {
                                            num10 = jVar4.b;
                                        } else {
                                            num10 = null;
                                        }
                                        u.b = (Integer) a((Object) 5000, num28, num9, num10);
                                        Integer num29 = jVar2.c;
                                        if (jVar3 != null) {
                                            num11 = jVar3.c;
                                        } else {
                                            num11 = null;
                                        }
                                        if (jVar4 != null) {
                                            num12 = jVar4.c;
                                        } else {
                                            num12 = null;
                                        }
                                        num13 = (Integer) a((Object) 0, num29, num11, num12);
                                        if (num13.intValue() < 0) {
                                            iIntValue = 0;
                                        } else {
                                            iIntValue = num13.intValue();
                                        }
                                        u.c = Integer.valueOf(iIntValue);
                                        Boolean bool11 = Boolean.TRUE;
                                        Boolean bool12 = jVar2.e;
                                        if (jVar3 != null) {
                                            bool3 = jVar3.e;
                                        } else {
                                            bool3 = null;
                                        }
                                        if (jVar4 != null) {
                                            bool4 = jVar4.e;
                                        } else {
                                            bool4 = null;
                                        }
                                        u.d = (Boolean) a(bool11, bool12, bool3, bool4);
                                        Orientation orientation3 = Orientation.USER;
                                        Orientation orientation4 = jVar2.g;
                                        if (jVar3 != null) {
                                            orientation = jVar3.g;
                                        } else {
                                            orientation = null;
                                        }
                                        if (jVar4 != null) {
                                            orientation2 = jVar4.g;
                                        } else {
                                            orientation2 = null;
                                        }
                                        u.e = (Orientation) a(orientation3, orientation4, orientation, orientation2);
                                        Integer num30 = jVar2.i;
                                        if (jVar3 != null) {
                                            num14 = jVar3.i;
                                        } else {
                                            num14 = null;
                                        }
                                        if (jVar4 != null) {
                                            num15 = jVar4.i;
                                        } else {
                                            num15 = null;
                                        }
                                        num16 = (Integer) a((Object) 0, num30, num14, num15);
                                        if (num16.intValue() < 0) {
                                            iIntValue2 = 0;
                                        } else {
                                            iIntValue2 = num16.intValue();
                                        }
                                        u.f = Integer.valueOf(iIntValue2);
                                        Integer num31 = jVar2.h;
                                        if (jVar3 != null) {
                                            num17 = jVar3.h;
                                        } else {
                                            num17 = null;
                                        }
                                        if (jVar4 != null) {
                                            num18 = jVar4.h;
                                        } else {
                                            num18 = null;
                                        }
                                        num19 = (Integer) a((Object) 2048, num31, num17, num18);
                                        if (num19.intValue() > u.b.intValue()) {
                                            num19 = u.b;
                                        }
                                        u.g = num19;
                                        Skip skip3 = Skip._0;
                                        Skip skip4 = jVar2.d;
                                        if (jVar3 != null) {
                                            skip = jVar3.d;
                                        } else {
                                            skip = null;
                                        }
                                        if (jVar4 != null) {
                                            skip2 = jVar4.d;
                                        } else {
                                            skip2 = null;
                                        }
                                        u.h = (Skip) a(skip3, skip4, skip, skip2);
                                        TapAction tapAction3 = TapAction.DO_NOTHING;
                                        TapAction tapAction4 = jVar2.f;
                                        if (jVar3 != null) {
                                            tapAction = jVar3.f;
                                        } else {
                                            tapAction = null;
                                        }
                                        if (jVar4 != null) {
                                            tapAction2 = jVar4.f;
                                        } else {
                                            tapAction2 = null;
                                        }
                                        u.i = (TapAction) a(tapAction3, tapAction4, tapAction, tapAction2);
                                        arrayList = new ArrayList();
                                        jVarA = iVar.a();
                                        if (jVarA != null && (arrayList2 = jVarA.k) != null && arrayList2.size() > 0) {
                                            arrayList = jVarA.k;
                                        }
                                        u.k = arrayList;
                                        s.f = u;
                                    } else {
                                        it3 = it;
                                        it4 = it2;
                                        h = h;
                                        map = map;
                                        str = str;
                                        map2 = map2;
                                    }
                                } else {
                                    q = q;
                                }
                                O o = new O();
                                HashSet hashSet = new HashSet();
                                fVar = iVar.d;
                                if (fVar != null) {
                                    set = fVar.a;
                                } else {
                                    set = null;
                                }
                                fVar2 = hVar.d;
                                if (fVar2 != null) {
                                    set2 = fVar2.a;
                                } else {
                                    set2 = null;
                                }
                                fVar3 = aVar2.c;
                                if (fVar3 != null) {
                                    set3 = fVar3.a;
                                } else {
                                    set3 = null;
                                }
                                o.a = (Set) a(hashSet, set, set2, set3);
                                s.d = o;
                                v = new V();
                                kVar = iVar.g;
                                kVar2 = hVar.f;
                                kVar3 = aVar2.f;
                                if (kVar != null) {
                                    num = kVar.a;
                                } else {
                                    num = null;
                                }
                                if (kVar2 != null) {
                                    num2 = kVar2.a;
                                } else {
                                    num2 = null;
                                }
                                if (kVar3 != null) {
                                    num3 = kVar3.a;
                                } else {
                                    num3 = null;
                                }
                                num4 = (Integer) a((Object) 1, num, num2, num3);
                                if (num4.intValue() > 0 && num4.intValue() > 100) {
                                    v.a = 1;
                                } else {
                                    v.a = num4;
                                }
                                if (kVar != null) {
                                    num5 = kVar.b;
                                } else {
                                    num5 = null;
                                }
                                if (kVar2 != null) {
                                    num6 = kVar2.b;
                                } else {
                                    num6 = null;
                                }
                                if (kVar3 != null) {
                                    num7 = kVar3.b;
                                } else {
                                    num7 = null;
                                }
                                num8 = (Integer) a((Object) 0, num5, num6, num7);
                                if (num8.intValue() >= 0 && num8.intValue() > 100) {
                                    v.b = 0;
                                } else {
                                    v.b = num8;
                                }
                                HashSet hashSet2 = new HashSet();
                                if (kVar != null) {
                                    set4 = kVar.c;
                                } else {
                                    set4 = null;
                                }
                                if (kVar2 != null) {
                                    set5 = kVar2.c;
                                } else {
                                    set5 = null;
                                }
                                if (kVar3 != null) {
                                    set6 = kVar3.c;
                                    i = 3;
                                } else {
                                    i = 3;
                                    set6 = null;
                                }
                                Object[] objArr = new Object[i];
                                objArr[0] = set4;
                                objArr[1] = set5;
                                objArr[2] = set6;
                                set7 = (Set) a(hashSet2, objArr);
                                v.c = set7;
                                s.g = v;
                                if (j != null && set7 != null) {
                                    for (Vendor vendor : set7) {
                                        if (vendor == null && !j.a.contains(vendor)) {
                                            j.a.add(vendor);
                                        }
                                    }
                                }
                                Q q2 = q;
                                q2.a.add(s);
                                HashMap map3 = map2;
                                map3.put(s.a, s);
                                q = q2;
                                it3 = it;
                                it4 = it2;
                                h = h;
                                map = map;
                                map2 = map3;
                            }
                        } else {
                            bVar = iVar.c;
                            if (bVar != null) {
                                bVar2 = hVar.c;
                                bVar3 = aVar2.e;
                                l = new L();
                                it = it3;
                                unitDisplayType5 = bVar.a;
                                it2 = it4;
                                if (unitDisplayType5 != UnitDisplayType.BANNER) {
                                }
                                l.b = bVar.a;
                                Integer num210 = bVar.c;
                                if (bVar2 != null) {
                                    num20 = bVar2.c;
                                } else {
                                    num20 = null;
                                }
                                if (bVar3 != null) {
                                    num21 = bVar3.c;
                                } else {
                                    num21 = null;
                                }
                                num22 = (Integer) a((Object) null, num210, num20, num21);
                                if (num22 != null) {
                                    l.a = num22;
                                }
                                bool5 = Boolean.TRUE;
                                Boolean bool13 = bVar.b;
                                if (bVar2 != null) {
                                    bool6 = bVar2.b;
                                } else {
                                    bool6 = null;
                                }
                                if (bVar3 != null) {
                                    bool7 = bVar3.b;
                                } else {
                                    bool7 = null;
                                }
                                Boolean bool14 = (Boolean) a(bool5, bool13, bool6, bool7);
                                bool14.getClass();
                                l.c = bool14;
                                Integer num211 = bVar.d;
                                if (bVar2 != null) {
                                    num23 = bVar2.d;
                                } else {
                                    num23 = null;
                                }
                                if (bVar3 != null) {
                                    num24 = bVar3.d;
                                } else {
                                    num24 = null;
                                }
                                num25 = (Integer) a((Object) null, num211, num23, num24);
                                if (num25 != null) {
                                    l.d = num25;
                                }
                                if (l.d == null) {
                                    l.c = bool5;
                                }
                                s.c = l;
                            } else {
                                h = h;
                                it = it3;
                                map = map;
                                str = str;
                                map2 = map2;
                                it2 = it4;
                            }
                            jVar = iVar.f;
                            if (jVar != null) {
                                unitDisplayType = jVar.j;
                                unitDisplayType2 = UnitDisplayType.REWARDED;
                                if (unitDisplayType == unitDisplayType2) {
                                    L l4 = new L();
                                    s.c = l4;
                                    l4.c = Boolean.FALSE;
                                    l4.d = -1;
                                    L l5 = s.c;
                                    l5.b = unitDisplayType2;
                                    l5.a = -1;
                                }
                                u = new U();
                                jVar2 = iVar.f;
                                jVar3 = hVar.e;
                                jVar4 = aVar2.d;
                                unitDisplayType3 = jVar2.j;
                                if (unitDisplayType3 == UnitDisplayType.LANDSCAPE) {
                                    u.j = unitDisplayType3;
                                    Boolean bool15 = jVar2.a;
                                    if (jVar3 != null) {
                                        bool = jVar3.a;
                                    } else {
                                        bool = null;
                                    }
                                    if (jVar4 != null) {
                                        bool2 = jVar4.a;
                                    } else {
                                        bool2 = null;
                                    }
                                    objA = a((Object) null, bool15, bool, bool2);
                                    if (objA != null) {
                                        u.a = (Boolean) objA;
                                        Integer num212 = jVar2.b;
                                        if (jVar3 != null) {
                                            num9 = jVar3.b;
                                        } else {
                                            num9 = null;
                                        }
                                        if (jVar4 != null) {
                                            num10 = jVar4.b;
                                        } else {
                                            num10 = null;
                                        }
                                        u.b = (Integer) a((Object) 5000, num212, num9, num10);
                                        Integer num213 = jVar2.c;
                                        if (jVar3 != null) {
                                            num11 = jVar3.c;
                                        } else {
                                            num11 = null;
                                        }
                                        if (jVar4 != null) {
                                            num12 = jVar4.c;
                                        } else {
                                            num12 = null;
                                        }
                                        num13 = (Integer) a((Object) 0, num213, num11, num12);
                                        if (num13.intValue() < 0) {
                                            iIntValue = 0;
                                        } else {
                                            iIntValue = num13.intValue();
                                        }
                                        u.c = Integer.valueOf(iIntValue);
                                        Boolean bool16 = Boolean.TRUE;
                                        Boolean bool17 = jVar2.e;
                                        if (jVar3 != null) {
                                            bool3 = jVar3.e;
                                        } else {
                                            bool3 = null;
                                        }
                                        if (jVar4 != null) {
                                            bool4 = jVar4.e;
                                        } else {
                                            bool4 = null;
                                        }
                                        u.d = (Boolean) a(bool16, bool17, bool3, bool4);
                                        Orientation orientation5 = Orientation.USER;
                                        Orientation orientation6 = jVar2.g;
                                        if (jVar3 != null) {
                                            orientation = jVar3.g;
                                        } else {
                                            orientation = null;
                                        }
                                        if (jVar4 != null) {
                                            orientation2 = jVar4.g;
                                        } else {
                                            orientation2 = null;
                                        }
                                        u.e = (Orientation) a(orientation5, orientation6, orientation, orientation2);
                                        Integer num32 = jVar2.i;
                                        if (jVar3 != null) {
                                            num14 = jVar3.i;
                                        } else {
                                            num14 = null;
                                        }
                                        if (jVar4 != null) {
                                            num15 = jVar4.i;
                                        } else {
                                            num15 = null;
                                        }
                                        num16 = (Integer) a((Object) 0, num32, num14, num15);
                                        if (num16.intValue() < 0) {
                                            iIntValue2 = 0;
                                        } else {
                                            iIntValue2 = num16.intValue();
                                        }
                                        u.f = Integer.valueOf(iIntValue2);
                                        Integer num33 = jVar2.h;
                                        if (jVar3 != null) {
                                            num17 = jVar3.h;
                                        } else {
                                            num17 = null;
                                        }
                                        if (jVar4 != null) {
                                            num18 = jVar4.h;
                                        } else {
                                            num18 = null;
                                        }
                                        num19 = (Integer) a((Object) 2048, num33, num17, num18);
                                        if (num19.intValue() > u.b.intValue()) {
                                            num19 = u.b;
                                        }
                                        u.g = num19;
                                        Skip skip5 = Skip._0;
                                        Skip skip6 = jVar2.d;
                                        if (jVar3 != null) {
                                            skip = jVar3.d;
                                        } else {
                                            skip = null;
                                        }
                                        if (jVar4 != null) {
                                            skip2 = jVar4.d;
                                        } else {
                                            skip2 = null;
                                        }
                                        u.h = (Skip) a(skip5, skip6, skip, skip2);
                                        TapAction tapAction5 = TapAction.DO_NOTHING;
                                        TapAction tapAction6 = jVar2.f;
                                        if (jVar3 != null) {
                                            tapAction = jVar3.f;
                                        } else {
                                            tapAction = null;
                                        }
                                        if (jVar4 != null) {
                                            tapAction2 = jVar4.f;
                                        } else {
                                            tapAction2 = null;
                                        }
                                        u.i = (TapAction) a(tapAction5, tapAction6, tapAction, tapAction2);
                                        arrayList = new ArrayList();
                                        jVarA = iVar.a();
                                        if (jVarA != null) {
                                            arrayList = jVarA.k;
                                        }
                                        u.k = arrayList;
                                        s.f = u;
                                    }
                                } else {
                                    u.j = unitDisplayType3;
                                    Boolean bool18 = jVar2.a;
                                    if (jVar3 != null) {
                                        bool = jVar3.a;
                                    } else {
                                        bool = null;
                                    }
                                    if (jVar4 != null) {
                                        bool2 = jVar4.a;
                                    } else {
                                        bool2 = null;
                                    }
                                    objA = a((Object) null, bool18, bool, bool2);
                                    if (objA != null) {
                                        u.a = (Boolean) objA;
                                        Integer num214 = jVar2.b;
                                        if (jVar3 != null) {
                                            num9 = jVar3.b;
                                        } else {
                                            num9 = null;
                                        }
                                        if (jVar4 != null) {
                                            num10 = jVar4.b;
                                        } else {
                                            num10 = null;
                                        }
                                        u.b = (Integer) a((Object) 5000, num214, num9, num10);
                                        Integer num215 = jVar2.c;
                                        if (jVar3 != null) {
                                            num11 = jVar3.c;
                                        } else {
                                            num11 = null;
                                        }
                                        if (jVar4 != null) {
                                            num12 = jVar4.c;
                                        } else {
                                            num12 = null;
                                        }
                                        num13 = (Integer) a((Object) 0, num215, num11, num12);
                                        if (num13.intValue() < 0) {
                                            iIntValue = 0;
                                        } else {
                                            iIntValue = num13.intValue();
                                        }
                                        u.c = Integer.valueOf(iIntValue);
                                        Boolean bool19 = Boolean.TRUE;
                                        Boolean bool110 = jVar2.e;
                                        if (jVar3 != null) {
                                            bool3 = jVar3.e;
                                        } else {
                                            bool3 = null;
                                        }
                                        if (jVar4 != null) {
                                            bool4 = jVar4.e;
                                        } else {
                                            bool4 = null;
                                        }
                                        u.d = (Boolean) a(bool19, bool110, bool3, bool4);
                                        Orientation orientation7 = Orientation.USER;
                                        Orientation orientation8 = jVar2.g;
                                        if (jVar3 != null) {
                                            orientation = jVar3.g;
                                        } else {
                                            orientation = null;
                                        }
                                        if (jVar4 != null) {
                                            orientation2 = jVar4.g;
                                        } else {
                                            orientation2 = null;
                                        }
                                        u.e = (Orientation) a(orientation7, orientation8, orientation, orientation2);
                                        Integer num34 = jVar2.i;
                                        if (jVar3 != null) {
                                            num14 = jVar3.i;
                                        } else {
                                            num14 = null;
                                        }
                                        if (jVar4 != null) {
                                            num15 = jVar4.i;
                                        } else {
                                            num15 = null;
                                        }
                                        num16 = (Integer) a((Object) 0, num34, num14, num15);
                                        if (num16.intValue() < 0) {
                                            iIntValue2 = 0;
                                        } else {
                                            iIntValue2 = num16.intValue();
                                        }
                                        u.f = Integer.valueOf(iIntValue2);
                                        Integer num35 = jVar2.h;
                                        if (jVar3 != null) {
                                            num17 = jVar3.h;
                                        } else {
                                            num17 = null;
                                        }
                                        if (jVar4 != null) {
                                            num18 = jVar4.h;
                                        } else {
                                            num18 = null;
                                        }
                                        num19 = (Integer) a((Object) 2048, num35, num17, num18);
                                        if (num19.intValue() > u.b.intValue()) {
                                            num19 = u.b;
                                        }
                                        u.g = num19;
                                        Skip skip7 = Skip._0;
                                        Skip skip8 = jVar2.d;
                                        if (jVar3 != null) {
                                            skip = jVar3.d;
                                        } else {
                                            skip = null;
                                        }
                                        if (jVar4 != null) {
                                            skip2 = jVar4.d;
                                        } else {
                                            skip2 = null;
                                        }
                                        u.h = (Skip) a(skip7, skip8, skip, skip2);
                                        TapAction tapAction7 = TapAction.DO_NOTHING;
                                        TapAction tapAction8 = jVar2.f;
                                        if (jVar3 != null) {
                                            tapAction = jVar3.f;
                                        } else {
                                            tapAction = null;
                                        }
                                        if (jVar4 != null) {
                                            tapAction2 = jVar4.f;
                                        } else {
                                            tapAction2 = null;
                                        }
                                        u.i = (TapAction) a(tapAction7, tapAction8, tapAction, tapAction2);
                                        arrayList = new ArrayList();
                                        jVarA = iVar.a();
                                        if (jVarA != null) {
                                            arrayList = jVarA.k;
                                        }
                                        u.k = arrayList;
                                        s.f = u;
                                    }
                                }
                                it3 = it;
                                it4 = it2;
                                h = h;
                                map = map;
                                str = str;
                                map2 = map2;
                            } else {
                                q = q;
                            }
                            O o2 = new O();
                            HashSet hashSet3 = new HashSet();
                            fVar = iVar.d;
                            if (fVar != null) {
                                set = fVar.a;
                            } else {
                                set = null;
                            }
                            fVar2 = hVar.d;
                            if (fVar2 != null) {
                                set2 = fVar2.a;
                            } else {
                                set2 = null;
                            }
                            fVar3 = aVar2.c;
                            if (fVar3 != null) {
                                set3 = fVar3.a;
                            } else {
                                set3 = null;
                            }
                            o2.a = (Set) a(hashSet3, set, set2, set3);
                            s.d = o2;
                            v = new V();
                            kVar = iVar.g;
                            kVar2 = hVar.f;
                            kVar3 = aVar2.f;
                            if (kVar != null) {
                                num = kVar.a;
                            } else {
                                num = null;
                            }
                            if (kVar2 != null) {
                                num2 = kVar2.a;
                            } else {
                                num2 = null;
                            }
                            if (kVar3 != null) {
                                num3 = kVar3.a;
                            } else {
                                num3 = null;
                            }
                            num4 = (Integer) a((Object) 1, num, num2, num3);
                            if (num4.intValue() > 0) {
                                v.a = num4;
                            } else {
                                v.a = num4;
                            }
                            if (kVar != null) {
                                num5 = kVar.b;
                            } else {
                                num5 = null;
                            }
                            if (kVar2 != null) {
                                num6 = kVar2.b;
                            } else {
                                num6 = null;
                            }
                            if (kVar3 != null) {
                                num7 = kVar3.b;
                            } else {
                                num7 = null;
                            }
                            num8 = (Integer) a((Object) 0, num5, num6, num7);
                            if (num8.intValue() >= 0) {
                                v.b = num8;
                            } else {
                                v.b = num8;
                            }
                            HashSet hashSet4 = new HashSet();
                            if (kVar != null) {
                                set4 = kVar.c;
                            } else {
                                set4 = null;
                            }
                            if (kVar2 != null) {
                                set5 = kVar2.c;
                            } else {
                                set5 = null;
                            }
                            if (kVar3 != null) {
                                set6 = kVar3.c;
                                i = 3;
                            } else {
                                i = 3;
                                set6 = null;
                            }
                            Object[] objArr2 = new Object[i];
                            objArr2[0] = set4;
                            objArr2[1] = set5;
                            objArr2[2] = set6;
                            set7 = (Set) a(hashSet4, objArr2);
                            v.c = set7;
                            s.g = v;
                            if (j != null) {
                                while (r0.hasNext()) {
                                    if (vendor == null) {
                                    }
                                }
                            }
                            Q q3 = q;
                            q3.a.add(s);
                            HashMap map4 = map2;
                            map4.put(s.a, s);
                            q = q3;
                            it3 = it;
                            it4 = it2;
                            h = h;
                            map = map;
                            map2 = map4;
                        }
                    }
                } else {
                    str = str;
                }
                str = str;
            }
            map.put(str, q);
            eVar2 = eVar;
            it3 = it3;
        }
        return h;
    }

    public static Object a(Object obj, Object... objArr) {
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                return obj2;
            }
        }
        return obj;
    }

    public final Object a(String str) {
        try {
            IAConfigManager iAConfigManager = IAConfigManager.O;
            iAConfigManager.D.f();
            com.fyber.inneractive.sdk.config.remote.e eVarA = com.fyber.inneractive.sdk.config.remote.e.a(new JSONObject(str));
            String str2 = iAConfigManager.c;
            if (eVarA != null && str2.equals(eVarA.a.a)) {
                return a(eVarA);
            }
            IAlog.b("internal error while parsing local configuration", new Object[0]);
            if (eVarA != null && !str2.equals(eVarA.a.a)) {
                throw new InvalidAppIdException();
            }
            a(str, (Throwable) null);
            return null;
        } catch (Throwable th) {
            a(str, th);
            IAlog.b("Exception Error while parsing local configuration", new Object[0]);
            throw th;
        }
    }
}
