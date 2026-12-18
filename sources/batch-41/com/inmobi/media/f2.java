package com.inmobi.media;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class f2 {
    public static HashMap a() {
        String lowerCase;
        int i;
        int i2;
        int i3;
        int i4;
        String string;
        HashMap map = new HashMap();
        Context contextD = Kb.d();
        if (contextD == null) {
            return map;
        }
        String strB = Kb.b();
        LinkedHashMap linkedHashMap = K2.a;
        String string2 = null;
        Config configA = I2.a("signals", strB, null);
        wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
        int cellOperatorFlag = ((SignalsConfig) configA).getIceConfig().getCellOperatorFlag();
        boolean z = (cellOperatorFlag & 2) == 2;
        boolean z2 = (cellOperatorFlag & 1) == 1;
        Object systemService = contextD.getSystemService("phone");
        wh.p.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        if (z) {
            lowerCase = null;
            i = -1;
            i2 = -1;
        } else {
            int[] iArrA = a(telephonyManager.getNetworkOperator());
            i2 = iArrA[0];
            i = iArrA[1];
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (networkCountryIso != null) {
                Locale locale = Locale.ENGLISH;
                wh.p.f(locale, "ENGLISH");
                lowerCase = networkCountryIso.toLowerCase(locale);
                wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
        }
        if (z2) {
            i3 = -1;
            i4 = -1;
        } else {
            int[] iArrA2 = a(telephonyManager.getSimOperator());
            i4 = iArrA2[0];
            i3 = iArrA2[1];
        }
        if (i4 == -1 && i3 == -1) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(i4);
            sb.append('_');
            sb.append(i3);
            string = sb.toString();
        }
        if (string != null) {
            map.put("s-ho", string);
        }
        if (i2 != -1 || i != -1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i2);
            sb2.append('_');
            sb2.append(i);
            string2 = sb2.toString();
        }
        if (string2 != null) {
            map.put("s-co", string2);
        }
        if (lowerCase != null) {
            map.put("s-iso", lowerCase);
        }
        map.put("s-cn", E3.a.a(contextD));
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0063 */
    /* JADX WARN: Code duplicated, block: B:18:0x006b */
    /* JADX WARN: Code duplicated, block: B:21:0x0078 */
    /* JADX WARN: Code duplicated, block: B:23:0x007d */
    /* JADX WARN: Code duplicated, block: B:25:0x0083 */
    /* JADX WARN: Code duplicated, block: B:26:0x0088 */
    /* JADX WARN: Code duplicated, block: B:28:0x0091 */
    /* JADX WARN: Code duplicated, block: B:30:0x0097 */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe */
    /* JADX WARN: Code duplicated, block: B:50:0x007b */
    /* JADX WARN: Code duplicated, block: B:6:0x0022 */
    public static HashMap b() {
        Context contextD;
        TelephonyManager telephonyManager;
        String strValueOf;
        String strValueOf2;
        List<CellInfo> allCellInfo;
        CellLocation cellLocation;
        int networkType;
        int networkType2;
        int size;
        CellInfo cellInfo;
        int i;
        int networkType3;
        String strH = Kb.a.h();
        e2 e2Var = null;
        if (strH != null) {
            LinkedHashMap linkedHashMap = K2.a;
            Config configA = I2.a("signals", strH, null);
            wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
            if (((SignalsConfig) configA).getIceConfig().isConnectedCellTowerEnabled()) {
                if (d() && e() && (contextD = Kb.d()) != null) {
                    Object systemService = contextD.getSystemService("phone");
                    wh.p.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    telephonyManager = (TelephonyManager) systemService;
                    int[] iArrA = a(telephonyManager.getNetworkOperator());
                    strValueOf = String.valueOf(iArrA[0]);
                    strValueOf2 = String.valueOf(iArrA[1]);
                    allCellInfo = telephonyManager.getAllCellInfo();
                    if (allCellInfo != null) {
                        size = allCellInfo.size();
                        cellInfo = null;
                        for (i = 0; i < size; i++) {
                            cellInfo = allCellInfo.get(i);
                            if (cellInfo.isRegistered()) {
                                break;
                            }
                        }
                        if (cellInfo != null) {
                            if (Build.VERSION.SDK_INT >= 30) {
                                networkType3 = telephonyManager.getDataNetworkType();
                            } else {
                                networkType3 = telephonyManager.getNetworkType();
                            }
                            e2Var = new e2(cellInfo, strValueOf, strValueOf2, networkType3);
                        } else {
                            cellLocation = telephonyManager.getCellLocation();
                            if (cellLocation != null && iArrA[0] != -1) {
                                e2Var = new e2();
                                if (cellLocation instanceof CdmaCellLocation) {
                                    e2Var.b = Integer.MAX_VALUE;
                                    if (Build.VERSION.SDK_INT >= 30) {
                                        networkType2 = telephonyManager.getDataNetworkType();
                                    } else {
                                        networkType2 = telephonyManager.getNetworkType();
                                    }
                                    e2Var.c = networkType2;
                                    CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                                    int systemId = cdmaCellLocation.getSystemId();
                                    int networkId = cdmaCellLocation.getNetworkId();
                                    int baseStationId = cdmaCellLocation.getBaseStationId();
                                    wh.p.g(strValueOf, "mcc");
                                    e2Var.a = strValueOf + '#' + systemId + '#' + networkId + '#' + baseStationId;
                                } else {
                                    GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                                    e2Var.b = Integer.MAX_VALUE;
                                    if (Build.VERSION.SDK_INT >= 30) {
                                        networkType = telephonyManager.getDataNetworkType();
                                    } else {
                                        networkType = telephonyManager.getNetworkType();
                                    }
                                    e2Var.c = networkType;
                                    e2Var.a = e2.a(strValueOf, strValueOf2, gsmCellLocation.getLac(), gsmCellLocation.getCid(), gsmCellLocation.getPsc(), Integer.MAX_VALUE);
                                }
                            }
                        }
                    } else {
                        cellLocation = telephonyManager.getCellLocation();
                        if (cellLocation != null) {
                            e2Var = new e2();
                            if (cellLocation instanceof CdmaCellLocation) {
                                e2Var.b = Integer.MAX_VALUE;
                                if (Build.VERSION.SDK_INT >= 30) {
                                    networkType2 = telephonyManager.getDataNetworkType();
                                } else {
                                    networkType2 = telephonyManager.getNetworkType();
                                }
                                e2Var.c = networkType2;
                                CdmaCellLocation cdmaCellLocation2 = (CdmaCellLocation) cellLocation;
                                int systemId2 = cdmaCellLocation2.getSystemId();
                                int networkId2 = cdmaCellLocation2.getNetworkId();
                                int baseStationId2 = cdmaCellLocation2.getBaseStationId();
                                wh.p.g(strValueOf, "mcc");
                                e2Var.a = strValueOf + '#' + systemId2 + '#' + networkId2 + '#' + baseStationId2;
                            } else {
                                GsmCellLocation gsmCellLocation2 = (GsmCellLocation) cellLocation;
                                e2Var.b = Integer.MAX_VALUE;
                                if (Build.VERSION.SDK_INT >= 30) {
                                    networkType = telephonyManager.getDataNetworkType();
                                } else {
                                    networkType = telephonyManager.getNetworkType();
                                }
                                e2Var.c = networkType;
                                e2Var.a = e2.a(strValueOf, strValueOf2, gsmCellLocation2.getLac(), gsmCellLocation2.getCid(), gsmCellLocation2.getPsc(), Integer.MAX_VALUE);
                            }
                        }
                    }
                }
            }
        } else if (d()) {
            Object systemService2 = contextD.getSystemService("phone");
            wh.p.e(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            telephonyManager = (TelephonyManager) systemService2;
            int[] iArrA2 = a(telephonyManager.getNetworkOperator());
            strValueOf = String.valueOf(iArrA2[0]);
            strValueOf2 = String.valueOf(iArrA2[1]);
            allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo != null) {
                size = allCellInfo.size();
                cellInfo = null;
                while (i < size) {
                    cellInfo = allCellInfo.get(i);
                    if (cellInfo.isRegistered()) {
                        break;
                        break;
                    }
                }
                if (cellInfo != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        networkType3 = telephonyManager.getDataNetworkType();
                    } else {
                        networkType3 = telephonyManager.getNetworkType();
                    }
                    e2Var = new e2(cellInfo, strValueOf, strValueOf2, networkType3);
                } else {
                    cellLocation = telephonyManager.getCellLocation();
                    if (cellLocation != null) {
                        e2Var = new e2();
                        if (cellLocation instanceof CdmaCellLocation) {
                            e2Var.b = Integer.MAX_VALUE;
                            if (Build.VERSION.SDK_INT >= 30) {
                                networkType2 = telephonyManager.getDataNetworkType();
                            } else {
                                networkType2 = telephonyManager.getNetworkType();
                            }
                            e2Var.c = networkType2;
                            CdmaCellLocation cdmaCellLocation3 = (CdmaCellLocation) cellLocation;
                            int systemId3 = cdmaCellLocation3.getSystemId();
                            int networkId3 = cdmaCellLocation3.getNetworkId();
                            int baseStationId3 = cdmaCellLocation3.getBaseStationId();
                            wh.p.g(strValueOf, "mcc");
                            e2Var.a = strValueOf + '#' + systemId3 + '#' + networkId3 + '#' + baseStationId3;
                        } else {
                            GsmCellLocation gsmCellLocation3 = (GsmCellLocation) cellLocation;
                            e2Var.b = Integer.MAX_VALUE;
                            if (Build.VERSION.SDK_INT >= 30) {
                                networkType = telephonyManager.getDataNetworkType();
                            } else {
                                networkType = telephonyManager.getNetworkType();
                            }
                            e2Var.c = networkType;
                            e2Var.a = e2.a(strValueOf, strValueOf2, gsmCellLocation3.getLac(), gsmCellLocation3.getCid(), gsmCellLocation3.getPsc(), Integer.MAX_VALUE);
                        }
                    }
                }
            } else {
                cellLocation = telephonyManager.getCellLocation();
                if (cellLocation != null) {
                    e2Var = new e2();
                    if (cellLocation instanceof CdmaCellLocation) {
                        e2Var.b = Integer.MAX_VALUE;
                        if (Build.VERSION.SDK_INT >= 30) {
                            networkType2 = telephonyManager.getDataNetworkType();
                        } else {
                            networkType2 = telephonyManager.getNetworkType();
                        }
                        e2Var.c = networkType2;
                        CdmaCellLocation cdmaCellLocation4 = (CdmaCellLocation) cellLocation;
                        int systemId4 = cdmaCellLocation4.getSystemId();
                        int networkId4 = cdmaCellLocation4.getNetworkId();
                        int baseStationId4 = cdmaCellLocation4.getBaseStationId();
                        wh.p.g(strValueOf, "mcc");
                        e2Var.a = strValueOf + '#' + systemId4 + '#' + networkId4 + '#' + baseStationId4;
                    } else {
                        GsmCellLocation gsmCellLocation4 = (GsmCellLocation) cellLocation;
                        e2Var.b = Integer.MAX_VALUE;
                        if (Build.VERSION.SDK_INT >= 30) {
                            networkType = telephonyManager.getDataNetworkType();
                        } else {
                            networkType = telephonyManager.getNetworkType();
                        }
                        e2Var.c = networkType;
                        e2Var.a = e2.a(strValueOf, strValueOf2, gsmCellLocation4.getLac(), gsmCellLocation4.getCid(), gsmCellLocation4.getPsc(), Integer.MAX_VALUE);
                    }
                }
            }
        }
        HashMap map = new HashMap();
        if (e2Var != null) {
            String string = e2Var.a().toString();
            wh.p.f(string, "toString(...)");
            map.put("c-sc", string);
        }
        return map;
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT < 28) {
            return true;
        }
        Context contextD = Kb.d();
        Object systemService = contextD != null ? contextD.getSystemService("location") : null;
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        return locationManager != null && androidx.core.location.q.a(locationManager);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009e */
    public static HashMap c() {
        ArrayList arrayList;
        int networkType;
        if (Kb.q() && d() && e()) {
            String strH = Kb.a.h();
            if (strH != null) {
                LinkedHashMap linkedHashMap = K2.a;
                Config configA = I2.a("signals", strH, null);
                wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
                if (!((SignalsConfig) configA).getIceConfig().isVisibleCellTowerEnabled()) {
                    arrayList = new ArrayList();
                }
            }
            Context contextD = Kb.d();
            if (contextD == null) {
                arrayList = new ArrayList();
            } else {
                Object systemService = contextD.getSystemService("phone");
                wh.p.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                TelephonyManager telephonyManager = (TelephonyManager) systemService;
                ArrayList arrayList2 = new ArrayList();
                int[] iArrA = a(telephonyManager.getNetworkOperator());
                String strValueOf = String.valueOf(iArrA[0]);
                String strValueOf2 = String.valueOf(iArrA[1]);
                List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
                if (allCellInfo != null) {
                    for (CellInfo cellInfo : allCellInfo) {
                        if (!cellInfo.isRegistered()) {
                            if (Build.VERSION.SDK_INT >= 30) {
                                networkType = telephonyManager.getDataNetworkType();
                            } else {
                                networkType = telephonyManager.getNetworkType();
                            }
                            arrayList2.add(new e2(cellInfo, strValueOf, strValueOf2, networkType));
                        }
                    }
                }
                arrayList = arrayList2;
            }
        } else {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        if (!arrayList.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(((e2) arrayList.get(arrayList.size() - 1)).a());
            String string = jSONArray.toString();
            wh.p.f(string, "toString(...)");
            map.put("v-sc", string);
        }
        return map;
    }

    public static boolean d() {
        if (!Kb.q()) {
            return false;
        }
        boolean zA = P9.a(Kb.d(), "android.permission.READ_PHONE_STATE");
        boolean zA2 = P9.a(Kb.d(), "android.permission.ACCESS_FINE_LOCATION");
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            if (!zA2) {
                wh.p.f("f2", "TAG");
            }
            return zA2;
        }
        if (i >= 30) {
            if (!zA2 || !zA) {
                wh.p.f("f2", "TAG");
            }
            if (!zA2 || !zA) {
                return false;
            }
            return true;
        }
        boolean zA3 = P9.a(Kb.d(), "android.permission.ACCESS_COARSE_LOCATION");
        if (!zA3 && !zA2) {
            wh.p.f("f2", "TAG");
        }
        if (!zA3 && !zA2) {
            return false;
        }
        return true;
    }

    public static int[] a(String str) {
        int[] iArr = {-1, -1};
        if (str != null && !wh.p.b("", str)) {
            try {
                String strSubstring = str.substring(0, 3);
                wh.p.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                int i = Integer.parseInt(strSubstring);
                String strSubstring2 = str.substring(3);
                wh.p.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                int i2 = Integer.parseInt(strSubstring2);
                iArr[0] = i;
                iArr[1] = i2;
            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            }
        }
        return iArr;
    }
}
