package com.ironsource;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ta {
    private final Map<String, sa> a = new LinkedHashMap();
    private final Map<String, sa> b = new LinkedHashMap();
    private final Map<String, sa> c = new LinkedHashMap();

    private void a(ih.e eVar, String str, sa saVar) {
        Map<String, sa> mapB;
        if (TextUtils.isEmpty(str) || saVar == null || (mapB = b(eVar)) == null) {
            return;
        }
        mapB.put(str, saVar);
    }

    private Map<String, sa> b(ih.e eVar) {
        if (eVar.name().equalsIgnoreCase(ih.e.RewardedVideo.name())) {
            return this.a;
        }
        if (eVar.name().equalsIgnoreCase(ih.e.Interstitial.name())) {
            return this.b;
        }
        if (eVar.name().equalsIgnoreCase(ih.e.Banner.name())) {
            return this.c;
        }
        return null;
    }

    public sa a(ih.e eVar, vj vjVar) {
        sa saVar = new sa(vjVar);
        a(eVar, vjVar.e(), saVar);
        return saVar;
    }

    public sa a(ih.e eVar, String str) {
        Map<String, sa> mapB;
        if (TextUtils.isEmpty(str) || (mapB = b(eVar)) == null) {
            return null;
        }
        return mapB.get(str);
    }

    public sa a(ih.e eVar, String str, Map<String, String> map, mo moVar) {
        sa saVar = new sa(str, str, map, moVar);
        a(eVar, str, saVar);
        return saVar;
    }

    public Collection<sa> a(ih.e eVar) {
        Map<String, sa> mapB = b(eVar);
        return mapB != null ? mapB.values() : new ArrayList();
    }

    public void b(ih.e eVar, String str) {
        Map<String, sa> mapB;
        sa saVarRemove;
        if (TextUtils.isEmpty(str) || (mapB = b(eVar)) == null || (saVarRemove = mapB.remove(str)) == null) {
            return;
        }
        saVarRemove.a();
    }
}
