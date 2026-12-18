package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhai {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String zza(zzhag zzhagVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        zzd(zzhagVar, sb, 0);
        return sb.toString();
    }

    public static void zzb(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        zzc(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(zzhbj.zza(zzgxn.zzw((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzgxn) {
            sb.append(": \"");
            sb.append(zzhbj.zza((zzgxn) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzgyv) {
            sb.append(" {");
            zzd((zzgyv) obj, sb, i + 2);
            sb.append("\n");
            zzc(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i3 = i + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        zzb(sb, i3, "key", entry.getKey());
        zzb(sb, i3, "value", entry.getValue());
        sb.append("\n");
        zzc(i, sb);
        sb.append("}");
    }

    private static void zzc(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(zza, 0, i2);
            i -= i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01fb */
    private static void zzd(zzhag zzhagVar, StringBuilder sb, int i) {
        int i2;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzhagVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (true) {
            i2 = 3;
            if (i3 >= length) {
                break;
            }
            Method method3 = declaredMethods[i3];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i3++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                zzb(sb, i, strSubstring.substring(0, strSubstring.length() - 4), zzgyv.zzbP(method2, zzhagVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i, strSubstring.substring(0, strSubstring.length() - 3), zzgyv.zzbP(method, zzhagVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objZzbP = zzgyv.zzbP(method4, zzhagVar, new Object[0]);
                    if (method5 == null) {
                        if (objZzbP instanceof Boolean) {
                            if (((Boolean) objZzbP).booleanValue()) {
                                zzb(sb, i, strSubstring, objZzbP);
                            }
                        } else if (objZzbP instanceof Integer) {
                            if (((Integer) objZzbP).intValue() != 0) {
                                zzb(sb, i, strSubstring, objZzbP);
                            }
                        } else if (objZzbP instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objZzbP).floatValue()) != 0) {
                                zzb(sb, i, strSubstring, objZzbP);
                            }
                        } else if (!(objZzbP instanceof Double)) {
                            if (objZzbP instanceof String) {
                                zEquals = objZzbP.equals("");
                            } else if (objZzbP instanceof zzgxn) {
                                zEquals = objZzbP.equals(zzgxn.zzb);
                            } else if (objZzbP instanceof zzhag) {
                                if (objZzbP != ((zzhag) objZzbP).zzbt()) {
                                    zzb(sb, i, strSubstring, objZzbP);
                                }
                            } else if (!(objZzbP instanceof Enum) || ((Enum) objZzbP).ordinal() != 0) {
                                zzb(sb, i, strSubstring, objZzbP);
                            }
                            if (!zEquals) {
                                zzb(sb, i, strSubstring, objZzbP);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objZzbP).doubleValue()) != 0) {
                            zzb(sb, i, strSubstring, objZzbP);
                        }
                    } else if (((Boolean) zzgyv.zzbP(method5, zzhagVar, new Object[0])).booleanValue()) {
                        zzb(sb, i, strSubstring, objZzbP);
                    }
                }
            }
            i2 = 3;
        }
        if (zzhagVar instanceof zzgyr) {
            Iterator itZzf = ((zzgyr) zzhagVar).zza.zzf();
            while (itZzf.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itZzf.next();
                zzb(sb, i, "[" + ((zzgys) entry2.getKey()).zza + "]", entry2.getValue());
            }
        }
        zzhbm zzhbmVar = ((zzgyv) zzhagVar).zzt;
        if (zzhbmVar != null) {
            zzhbmVar.zzi(sb, i);
        }
    }
}
