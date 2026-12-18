package com.facebook.appevents.codeless.internal;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: PathComponent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class PathComponent {
    public static final a i = new a(null);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;

    /* JADX INFO: compiled from: PathComponent.kt */
    public enum MatchBitmaskType {
        ID(1),
        TEXT(2),
        TAG(4),
        DESCRIPTION(8),
        HINT(16);

        private final int value;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MatchBitmaskType[] valuesCustom() {
            MatchBitmaskType[] matchBitmaskTypeArrValuesCustom = values();
            return (MatchBitmaskType[]) Arrays.copyOf(matchBitmaskTypeArrValuesCustom, matchBitmaskTypeArrValuesCustom.length);
        }

        public final int getValue() {
            return this.value;
        }

        MatchBitmaskType(int i) {
            this.value = i;
        }
    }

    /* JADX INFO: compiled from: PathComponent.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    public PathComponent(JSONObject jSONObject) throws JSONException {
        p.g(jSONObject, "component");
        String string = jSONObject.getString("class_name");
        p.f(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.a = string;
        this.b = jSONObject.optInt("index", -1);
        this.c = jSONObject.optInt("id");
        String strOptString = jSONObject.optString("text");
        p.f(strOptString, "component.optString(PATH_TEXT_KEY)");
        this.d = strOptString;
        String strOptString2 = jSONObject.optString("tag");
        p.f(strOptString2, "component.optString(PATH_TAG_KEY)");
        this.e = strOptString2;
        String strOptString3 = jSONObject.optString("description");
        p.f(strOptString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f = strOptString3;
        String strOptString4 = jSONObject.optString("hint");
        p.f(strOptString4, "component.optString(PATH_HINT_KEY)");
        this.g = strOptString4;
        this.h = jSONObject.optInt("match_bitmask");
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.f;
    }

    public final String c() {
        return this.g;
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public final int f() {
        return this.h;
    }

    public final String g() {
        return this.e;
    }

    public final String h() {
        return this.d;
    }
}
