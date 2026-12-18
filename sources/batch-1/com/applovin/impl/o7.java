package com.applovin.impl;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class o7 implements d4 {
    private List a;
    private List b;
    private int c;
    private Uri d;
    private final Set e;
    private h7 f;
    private final Map g;

    private o7() {
        this.a = Collections.emptyList();
        this.b = Collections.emptyList();
        this.e = new HashSet();
        this.g = new HashMap();
    }

    public static o7 a(c8 c8Var, o7 o7Var, f7 f7Var, com.applovin.impl.sdk.k kVar) {
        c8 c8VarC;
        h7 h7VarA;
        List listA;
        c8 c8VarC2;
        List listA2;
        c8 c8VarC3;
        int iA;
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (f7Var == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            if (o7Var == null) {
                o7Var = new o7(f7Var);
            }
            if (o7Var.c == 0 && (c8VarC3 = c8Var.c("Duration")) != null && (iA = a(c8VarC3.d(), kVar)) > 0) {
                o7Var.c = iA;
            }
            c8 c8VarC4 = c8Var.c("MediaFiles");
            if (c8VarC4 != null && (listA2 = a(c8VarC4, kVar)) != null && listA2.size() > 0) {
                List list = o7Var.a;
                if (list != null) {
                    listA2.addAll(list);
                }
                o7Var.a = listA2;
            }
            c8 c8VarC5 = c8Var.c("VideoClicks");
            if (c8VarC5 != null) {
                if (o7Var.d == null && (c8VarC2 = c8VarC5.c("ClickThrough")) != null) {
                    String strD = c8VarC2.d();
                    if (StringUtils.isValidString(strD)) {
                        o7Var.d = Uri.parse(strD);
                    }
                }
                n7.a(c8VarC5.a("ClickTracking"), o7Var.e, f7Var, kVar);
            }
            c8 c8VarC6 = c8Var.c("Icons");
            if (c8VarC6 != null && (h7VarA = h7.a((c8VarC = c8VarC6.c("Icon")), kVar)) != null) {
                c8 c8VarC7 = c8VarC.c("IconClicks");
                if (c8VarC7 != null && (listA = c8VarC7.a("IconClickTracking")) != null) {
                    n7.a(listA, h7VarA.a, f7Var, kVar);
                }
                List listA3 = c8VarC.a("IconViewTracking");
                if (listA3 != null) {
                    n7.a(listA3, h7VarA.b, f7Var, kVar);
                }
                o7Var.f = h7VarA;
            }
            n7.a(c8Var, o7Var.g, f7Var, kVar);
            return o7Var;
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastVideoCreative", "Error occurred while initializing", th);
            }
            kVar.E().a("VastVideoCreative", th);
            return null;
        }
    }

    public Set b() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7)) {
            return false;
        }
        o7 o7Var = (o7) obj;
        if (this.c != o7Var.c) {
            return false;
        }
        List list = this.a;
        if (list == null ? o7Var.a != null : !list.equals(o7Var.a)) {
            return false;
        }
        Uri uri = this.d;
        if (uri == null ? o7Var.d != null : !uri.equals(o7Var.d)) {
            return false;
        }
        Set set = this.e;
        if (set == null ? o7Var.e != null : !set.equals(o7Var.e)) {
            return false;
        }
        Map map = this.g;
        Map map2 = o7Var.g;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    public Uri c() {
        return this.d;
    }

    public int d() {
        return this.c;
    }

    public Map e() {
        return this.g;
    }

    public h7 f() {
        return this.f;
    }

    public List g() {
        return this.a;
    }

    public int hashCode() {
        List list = this.a;
        int iHashCode = (((list != null ? list.hashCode() : 0) * 31) + this.c) * 31;
        Uri uri = this.d;
        int iHashCode2 = (iHashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        Set set = this.e;
        int iHashCode3 = (iHashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map map = this.g;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "VastVideoCreative{videoFiles=" + this.a + ", durationSeconds=" + this.c + ", destinationUri=" + this.d + ", clickTrackers=" + this.e + ", eventTrackers=" + this.g + ", industryIcon=" + this.f + '}';
    }

    private o7(f7 f7Var) {
        this.a = Collections.emptyList();
        this.b = Collections.emptyList();
        this.e = new HashSet();
        this.g = new HashMap();
        this.b = f7Var.f();
    }

    private static int a(String str, com.applovin.impl.sdk.k kVar) {
        try {
            List listExplode = CollectionUtils.explode(str, ":");
            if (listExplode.size() == 3) {
                return (int) (TimeUnit.HOURS.toSeconds(StringUtils.parseInt((String) listExplode.get(0))) + TimeUnit.MINUTES.toSeconds(StringUtils.parseInt((String) listExplode.get(1))) + ((long) StringUtils.parseInt((String) listExplode.get(2))));
            }
        } catch (Throwable unused) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().b("VastVideoCreative", "Unable to parse duration from \"" + str + "\"");
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0087 */
    /* JADX WARN: Code duplicated, block: B:44:0x002d */
    private static List a(c8 c8Var, com.applovin.impl.sdk.k kVar) {
        List listA = c8Var.a("MediaFile");
        ArrayList arrayList = new ArrayList(listA.size());
        List listExplode = CollectionUtils.explode((String) kVar.a(l4.t4));
        List listExplode2 = CollectionUtils.explode((String) kVar.a(l4.s4));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            p7 p7VarA = p7.a((c8) it.next(), kVar);
            if (p7VarA != null) {
                try {
                    String strC = p7VarA.c();
                    if (StringUtils.isValidString(strC) && !listExplode.contains(strC)) {
                        arrayList.add(p7VarA);
                    } else if (((Boolean) kVar.a(l4.u4)).booleanValue()) {
                        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(p7VarA.e().toString());
                        if (StringUtils.isValidString(fileExtensionFromUrl) && !listExplode2.contains(fileExtensionFromUrl)) {
                            arrayList.add(p7VarA);
                        } else {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                kVar.O().k("VastVideoCreative", "Video file not supported: " + p7VarA);
                            }
                        }
                    } else {
                        kVar.O();
                        if (com.applovin.impl.sdk.o.a()) {
                            kVar.O().k("VastVideoCreative", "Video file not supported: " + p7VarA);
                        }
                    }
                } catch (Throwable th) {
                    kVar.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        kVar.O().a("VastVideoCreative", "Failed to validate video file: " + p7VarA, th);
                    }
                }
            }
        }
        return arrayList;
    }

    public p7 a(long j) {
        List list = this.a;
        p7 p7Var = null;
        if (list == null || list.size() == 0) {
            return null;
        }
        List<p7> arrayList = new ArrayList(3);
        for (String str : this.b) {
            for (p7 p7Var2 : this.a) {
                String strC = p7Var2.c();
                if (StringUtils.isValidString(strC) && str.equalsIgnoreCase(strC)) {
                    arrayList.add(p7Var2);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = this.a;
        }
        Collections.sort(arrayList, new wb());
        for (p7 p7Var3 : arrayList) {
            if (p7Var3.b() > j) {
                break;
            }
            p7Var = p7Var3;
        }
        return p7Var != null ? p7Var : (p7) arrayList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(p7 p7Var, p7 p7Var2) {
        return Long.compare(p7Var.b(), p7Var2.b());
    }

    public static o7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        o7 o7Var = new o7();
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "video_files", new JSONArray());
        o7Var.a = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            p7 p7VarA = p7.a(JsonUtils.getJSONObject(jSONArray, i, null), kVar);
            if (p7VarA != null) {
                o7Var.a.add(p7VarA);
            }
        }
        o7Var.b = JsonUtils.getStringList(jSONObject, "preferred_video_file_types", Collections.emptyList());
        o7Var.c = JsonUtils.getInt(jSONObject, "duration_seconds", 0);
        String string = JsonUtils.getString(jSONObject, "destination_uri", null);
        o7Var.d = StringUtils.isValidString(string) ? Uri.parse(string) : null;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "click_trackers", new JSONArray());
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            l7 l7VarA = l7.a(JsonUtils.getJSONObject(jSONArray2, i2, null), kVar);
            if (l7VarA != null) {
                o7Var.e.add(l7VarA);
            }
        }
        o7Var.f = h7.a(JsonUtils.getJSONObject(jSONObject, "industry_icon", null), kVar);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "event_trackers", new JSONObject());
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            HashSet hashSet = new HashSet();
            String next = itKeys.next();
            JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject2, next, new JSONArray());
            for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                l7 l7VarA2 = l7.a(JsonUtils.getJSONObject(jSONArray3, i3, null), kVar);
                if (l7VarA2 != null) {
                    hashSet.add(l7VarA2);
                }
            }
            o7Var.g.put(next, hashSet);
        }
        return o7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        List list = this.a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((p7) it.next()).a());
            }
        }
        JsonUtils.putJsonArray(jSONObject, "video_files", jSONArray);
        JsonUtils.putJsonArray(jSONObject, "preferred_video_file_types", new JSONArray((Collection) this.b));
        JsonUtils.putInt(jSONObject, "duration_seconds", this.c);
        Uri uri = this.d;
        JsonUtils.putString(jSONObject, "destination_uri", uri == null ? null : uri.toString());
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            jSONArray2.put(((l7) it2.next()).a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray2);
        h7 h7Var = this.f;
        if (h7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "industry_icon", h7Var.a());
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str : this.g.keySet()) {
            Set set = (Set) this.g.get(str);
            if (set != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(((l7) it3.next()).a());
                }
                JsonUtils.putJsonArray(jSONObject2, str, jSONArray3);
            }
        }
        JsonUtils.putJSONObject(jSONObject, "event_trackers", jSONObject2);
        return jSONObject;
    }
}
