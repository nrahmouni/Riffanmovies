package com.facebook.appevents.codeless.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: EventBinding.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class EventBinding {
    public static final a j = new a(null);
    public final String a;
    public final MappingMethod b;
    public final ActionType c;
    public final String d;
    public final List<PathComponent> e;
    public final List<s1.a> f;
    public final String g;
    public final String h;
    public final String i;

    /* JADX INFO: compiled from: EventBinding.kt */
    public enum ActionType {
        CLICK,
        SELECTED,
        TEXT_CHANGED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static ActionType[] valuesCustom() {
            ActionType[] actionTypeArrValuesCustom = values();
            return (ActionType[]) Arrays.copyOf(actionTypeArrValuesCustom, actionTypeArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: EventBinding.kt */
    public enum MappingMethod {
        MANUAL,
        INFERENCE;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MappingMethod[] valuesCustom() {
            MappingMethod[] mappingMethodArrValuesCustom = values();
            return (MappingMethod[]) Arrays.copyOf(mappingMethodArrValuesCustom, mappingMethodArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: EventBinding.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final EventBinding a(JSONObject jSONObject) throws JSONException, IllegalArgumentException {
            int length;
            p.g(jSONObject, "mapping");
            String string = jSONObject.getString("event_name");
            String string2 = jSONObject.getString("method");
            p.f(string2, "mapping.getString(\"method\")");
            Locale locale = Locale.ENGLISH;
            p.f(locale, "ENGLISH");
            String upperCase = string2.toUpperCase(locale);
            p.f(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            MappingMethod mappingMethodValueOf = MappingMethod.valueOf(upperCase);
            String string3 = jSONObject.getString("event_type");
            p.f(string3, "mapping.getString(\"event_type\")");
            p.f(locale, "ENGLISH");
            String upperCase2 = string3.toUpperCase(locale);
            p.f(upperCase2, "(this as java.lang.String).toUpperCase(locale)");
            ActionType actionTypeValueOf = ActionType.valueOf(upperCase2);
            String string4 = jSONObject.getString("app_version");
            JSONArray jSONArray = jSONObject.getJSONArray("path");
            ArrayList arrayList = new ArrayList();
            int length2 = jSONArray.length();
            int i = 0;
            if (length2 > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    p.f(jSONObject2, "jsonPath");
                    arrayList.add(new PathComponent(jSONObject2));
                    if (i3 >= length2) {
                        break;
                    }
                    i2 = i3;
                }
            }
            String strOptString = jSONObject.optString("path_type", "absolute");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                while (true) {
                    int i4 = i + 1;
                    JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                    p.f(jSONObject3, "jsonParameter");
                    arrayList2.add(new s1.a(jSONObject3));
                    if (i4 >= length) {
                        break;
                    }
                    i = i4;
                }
            }
            String strOptString2 = jSONObject.optString("component_id");
            String strOptString3 = jSONObject.optString("activity_name");
            p.f(string, "eventName");
            p.f(string4, "appVersion");
            p.f(strOptString2, "componentId");
            p.f(strOptString, "pathType");
            p.f(strOptString3, "activityName");
            return new EventBinding(string, mappingMethodValueOf, actionTypeValueOf, string4, arrayList, arrayList2, strOptString2, strOptString, strOptString3);
        }

        public final List<EventBinding> b(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                int i = 0;
                try {
                    int length = jSONArray.length();
                    if (length > 0) {
                        while (true) {
                            int i2 = i + 1;
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            p.f(jSONObject, "array.getJSONObject(i)");
                            arrayList.add(a(jSONObject));
                            if (i2 >= length) {
                                break;
                            }
                            i = i2;
                        }
                    }
                } catch (IllegalArgumentException | JSONException unused) {
                }
            }
            return arrayList;
        }
    }

    public EventBinding(String str, MappingMethod mappingMethod, ActionType actionType, String str2, List<PathComponent> list, List<s1.a> list2, String str3, String str4, String str5) {
        p.g(str, "eventName");
        p.g(mappingMethod, "method");
        p.g(actionType, "type");
        p.g(str2, "appVersion");
        p.g(list, "path");
        p.g(list2, "parameters");
        p.g(str3, "componentId");
        p.g(str4, "pathType");
        p.g(str5, "activityName");
        this.a = str;
        this.b = mappingMethod;
        this.c = actionType;
        this.d = str2;
        this.e = list;
        this.f = list2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
    }

    public final String a() {
        return this.i;
    }

    public final String b() {
        return this.a;
    }

    public final List<s1.a> c() {
        List<s1.a> listUnmodifiableList = Collections.unmodifiableList(this.f);
        p.f(listUnmodifiableList, "unmodifiableList(parameters)");
        return listUnmodifiableList;
    }

    public final List<PathComponent> d() {
        List<PathComponent> listUnmodifiableList = Collections.unmodifiableList(this.e);
        p.f(listUnmodifiableList, "unmodifiableList(path)");
        return listUnmodifiableList;
    }

    public final ActionType getType() {
        return this.c;
    }
}
