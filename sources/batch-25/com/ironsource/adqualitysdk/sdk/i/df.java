package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class df extends cz {
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static cm.a m660(List<Object> list) {
        return new cm.a((List) cz.m633(list, 0, List.class), ((Integer) cz.m633(list, 1, Integer.class)).intValue());
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Object m661(List<Object> list) {
        Object objM633;
        Class<?> cls;
        hp hpVar;
        Object objM634;
        Class<?> cls2;
        int size = list.size();
        Object objM635 = null;
        Class<?> cls3 = null;
        if (size == 2) {
            if (list.get(0) instanceof Class) {
                cls = (Class) cz.m633(list, 0, Class.class);
                objM633 = null;
            } else {
                Object objM636 = cz.m633(list, 0, Object.class);
                if (objM636 != null) {
                    objM633 = objM636;
                    cls = objM636.getClass();
                } else {
                    objM633 = objM636;
                    cls = null;
                }
            }
            hpVar = (hp) cz.m633(list, 1, hp.class);
            objM634 = null;
            cls3 = cls;
        } else if (size == 3) {
            if (list.get(0) instanceof Class) {
                cls2 = (Class) cz.m633(list, 0, Class.class);
                if (list.get(1) instanceof hp) {
                    hpVar = (hp) cz.m633(list, 1, hp.class);
                    objM634 = cz.m633(list, 2, Object.class);
                } else {
                    Object objM637 = cz.m633(list, 1, Object.class);
                    hpVar = (hp) cz.m633(list, 2, hp.class);
                    objM634 = null;
                    cls3 = cls2;
                    objM633 = objM637;
                }
            } else {
                objM635 = cz.m633(list, 0, Object.class);
                cls2 = objM635.getClass();
                hpVar = (hp) cz.m633(list, 1, hp.class);
                objM634 = cz.m633(list, 2, Object.class);
            }
            Object obj = objM635;
            cls3 = cls2;
            objM633 = obj;
        } else if (size != 4) {
            objM634 = null;
            hpVar = null;
            objM633 = null;
        } else {
            cls3 = (Class) cz.m633(list, 0, Class.class);
            objM633 = cz.m633(list, 1, Object.class);
            hpVar = (hp) cz.m633(list, 2, hp.class);
            objM634 = cz.m633(list, 3, Object.class);
        }
        hr.ﻛ().ﾒ();
        return hw.ﾒ(cls3, objM633, hpVar, objM634);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List<Object> m662(List<Object> list) {
        Object objM633;
        hp hpVar;
        int size = list.size();
        Class<?> cls = null;
        cls = null;
        Object objM634 = null;
        if (size == 2) {
            if (list.get(0) instanceof Class) {
                cls = (Class) cz.m633(list, 0, Class.class);
                objM633 = null;
            } else {
                objM633 = cz.m633(list, 0, Object.class);
                if (objM633 != null) {
                    cls = objM633.getClass();
                }
            }
            hpVar = (hp) cz.m633(list, 1, hp.class);
        } else if (size != 3) {
            hpVar = null;
            objM633 = null;
        } else if (list.get(0) instanceof Class) {
            Class<?> cls2 = (Class) cz.m633(list, 0, Class.class);
            if (list.get(1) instanceof hp) {
                hpVar = (hp) cz.m633(list, 1, hp.class);
            } else {
                objM634 = cz.m633(list, 1, Object.class);
                hpVar = (hp) cz.m633(list, 2, hp.class);
            }
            objM633 = objM634;
            cls = cls2;
        } else {
            Object objM635 = cz.m633(list, 0, Object.class);
            Class<?> cls3 = objM635.getClass();
            hpVar = (hp) cz.m633(list, 1, hp.class);
            cls = cls3;
            objM633 = objM635;
        }
        hr.ﻛ().ﾒ();
        return hw.ﻛ(cls, objM633, hpVar);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final <T> ht<T> m667(final dr drVar, final cp cpVar, List<Object> list) {
        Object objM633 = cz.m633(list, 0, Object.class);
        final cm cmVar = (cm) cz.m633(list, 1, cm.class);
        final List<Object> listM634 = cz.m634(list, 2);
        if (cmVar == null) {
            return null;
        }
        return hr.ﻛ().ﾒ().ﾇ(objM633, cmVar.m531(new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.df.2
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final boolean m668(ht htVar) {
                return cmVar.m530().m561(htVar, drVar, cpVar, listM634);
            }
        }));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List<Object> m664(dr drVar, cp cpVar, List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (ht htVar : m665(drVar, cpVar, list)) {
            if (htVar != null) {
                arrayList.add(htVar.ｋ());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m663(List<Object> list) {
        if (list.get(0) instanceof Class) {
            return hr.ﻛ().ﾒ().ｋ((Class) cz.m633(list, 0, Class.class), (String) cz.m633(list, 1, String.class));
        }
        Object objM633 = cz.m633(list, 0, Object.class);
        if (list.get(1) instanceof List) {
            return hr.ﻛ().ﾒ().ﻐ(objM633, new JSONArray((Collection) cz.m633(list, 1, List.class)));
        }
        if (list.get(1) instanceof JSONArray) {
            return hr.ﻛ().ﾒ().ﻐ(objM633, (JSONArray) cz.m633(list, 1, JSONArray.class));
        }
        return hr.ﻛ().ﾒ().ﾒ(objM633, (String) cz.m633(list, 1, String.class));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m666(dr drVar, cp cpVar, List<Object> list) {
        ht htVarM667 = m667(drVar, cpVar, list);
        if (htVarM667 != null) {
            return htVarM667.ｋ();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final List<ht> m665(final dr drVar, final cp cpVar, List<Object> list) {
        Object objM633 = cz.m633(list, 0, Object.class);
        final cm cmVar = (cm) cz.m633(list, 1, cm.class);
        final List<Object> listM634 = cz.m634(list, 2);
        if (cmVar == null) {
            return null;
        }
        return hr.ﻛ().ﾒ().ﾒ(objM633, cmVar.m531(new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.df.5
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final boolean m669(ht htVar) {
                return cmVar.m530().m561(htVar, drVar, cpVar, listM634);
            }
        }));
    }
}
