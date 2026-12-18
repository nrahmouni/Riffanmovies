package com.bytedance.sdk.component.adexpress.IlO.MY;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.utils.lMM;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class EO {
    public void EO(List<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(IlO(), com.bytedance.sdk.component.utils.Cc.IlO(it.next().IlO()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public abstract File IlO();

    public boolean IlO(Map<String, com.bytedance.sdk.component.adexpress.IlO.EO.IlO> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO = map.get(it.next());
            if (ilO != null && !IlO((List<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO>) ilO.vCE())) {
                return false;
            }
        }
        return true;
    }

    public List<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO> MY(com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO, com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (ilO2 == null || ilO2.vCE().isEmpty()) {
            arrayList2.addAll(ilO.vCE());
        } else if (ilO.vCE().isEmpty()) {
            arrayList.addAll(ilO2.vCE());
        } else {
            for (com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO ilO3 : ilO.vCE()) {
                if (!ilO2.vCE().contains(ilO3) && ilO3 != null && ilO3.IlO() != null && ilO3.MY() != null) {
                    arrayList2.add(ilO3);
                }
            }
            for (com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO ilO4 : ilO2.vCE()) {
                if (!ilO.vCE().contains(ilO4)) {
                    arrayList.add(ilO4);
                }
            }
        }
        if (IlO(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public boolean IlO(List<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO> list) {
        if (list == null || list.size() <= 0 || IlO() == null) {
            return false;
        }
        for (com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO ilO : list) {
            String strIlO = com.bytedance.sdk.component.utils.Cc.IlO(ilO.IlO());
            if (TextUtils.isEmpty(strIlO)) {
                return false;
            }
            File file = new File(IlO(), strIlO);
            String strIlO2 = com.bytedance.sdk.component.utils.Cc.IlO(file);
            if (!file.exists() || !file.isFile() || ilO.MY() == null || !ilO.MY().equals(strIlO2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean EO(com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO, com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO2) {
        if (ilO != null) {
            try {
                if (!TextUtils.isEmpty(ilO.EO())) {
                    if (ilO2 == null) {
                        return false;
                    }
                    String strBc = ilO.Bc();
                    String strBc2 = ilO2.Bc();
                    if ((!TextUtils.isEmpty(strBc2) && !strBc2.equals(strBc)) || IlO(ilO.EO(), ilO2.EO())) {
                        return true;
                    }
                    Map mapIlO = ilO.IlO();
                    Map mapIlO2 = ilO2.IlO();
                    if (mapIlO.isEmpty()) {
                        return !mapIlO2.isEmpty();
                    }
                    if (mapIlO2.isEmpty()) {
                        return false;
                    }
                    return IlO((Map<String, com.bytedance.sdk.component.adexpress.IlO.EO.IlO>) mapIlO, (Map<String, com.bytedance.sdk.component.adexpress.IlO.EO.IlO>) mapIlO2);
                }
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
        }
        return true;
    }

    public boolean IlO(com.bytedance.sdk.component.adexpress.IlO.EO.IlO.MY my) {
        if (my == null || IlO() == null) {
            return false;
        }
        List listMY = my.MY();
        if (listMY == null || listMY.size() <= 0) {
            return true;
        }
        Iterator it = listMY.iterator();
        while (it.hasNext()) {
            File file = new File(IlO(), (String) ((Pair) it.next()).first);
            if (!file.exists() || !file.isFile()) {
                return false;
            }
        }
        return true;
    }

    public void MY(List<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(IlO(), com.bytedance.sdk.component.utils.Cc.IlO(it.next().IlO()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public List<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO> IlO(com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO, com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO2) {
        Map mapIlO = ilO.IlO();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (mapIlO.size() == 0) {
            if (ilO2 != null && ilO2.IlO().size() != 0) {
                Map mapIlO2 = ilO2.IlO();
                Iterator it = mapIlO2.keySet().iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO3 = (com.bytedance.sdk.component.adexpress.IlO.EO.IlO) mapIlO2.get((String) it.next());
                    if (ilO3 != null) {
                        arrayList.addAll(ilO3.vCE());
                    }
                }
            }
        } else if (ilO2 != null && ilO2.IlO().size() != 0) {
            Map mapIlO3 = ilO2.IlO();
            for (String str : mapIlO.keySet()) {
                com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO4 = (com.bytedance.sdk.component.adexpress.IlO.EO.IlO) mapIlO.get(str);
                com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO5 = (com.bytedance.sdk.component.adexpress.IlO.EO.IlO) mapIlO3.get(str);
                if (ilO5 == null && ilO4 != null) {
                    arrayList2.addAll(ilO4.vCE());
                } else if (ilO4 == null && ilO5 != null) {
                    arrayList.addAll(ilO5.vCE());
                } else if (ilO4 != null) {
                    for (com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO ilO6 : ilO4.vCE()) {
                        if (ilO6 != null && !ilO5.vCE().contains(ilO6) && ilO6.MY() != null && ilO6.IlO() != null) {
                            arrayList2.add(ilO6);
                        }
                    }
                    for (com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO ilO7 : ilO5.vCE()) {
                        if (ilO7 != null && !ilO4.vCE().contains(ilO7)) {
                            arrayList.add(ilO7);
                        }
                    }
                }
            }
        } else if (mapIlO.size() != 0) {
            Iterator it2 = mapIlO.keySet().iterator();
            while (it2.hasNext()) {
                com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO8 = (com.bytedance.sdk.component.adexpress.IlO.EO.IlO) mapIlO.get((String) it2.next());
                if (ilO8 != null) {
                    arrayList2.addAll(ilO8.vCE());
                }
            }
        }
        if (IlO(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public static void MY(File file, com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO, String str) {
        if (ilO == null || file == null) {
            return;
        }
        try {
            new File(file, str).delete();
        } catch (Throwable unused) {
        }
        if (ilO.vCE() != null) {
            Iterator it = ilO.vCE().iterator();
            while (it.hasNext()) {
                try {
                    new File(file, com.bytedance.sdk.component.utils.Cc.IlO(((com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO) it.next()).IlO())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    private boolean IlO(List<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO> list, List<com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO> list2) {
        for (com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO ilO : list) {
            String strIlO = ilO.IlO();
            String strIlO2 = com.bytedance.sdk.component.utils.Cc.IlO(strIlO);
            File file = new File(IlO(), strIlO2);
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
            com.bytedance.sdk.component.Bc.MY.IlO ilOVCE = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO().vCE();
            ilOVCE.MY(strIlO);
            ilOVCE.IlO(IlO().getAbsolutePath(), strIlO2);
            com.bytedance.sdk.component.Bc.MY myIlO = ilOVCE.IlO();
            list2.add(ilO);
            if (myIlO == null || !myIlO.vCE() || myIlO.Cc() == null || !myIlO.Cc().exists()) {
                EO(list2);
                return false;
            }
        }
        return true;
    }

    public boolean IlO(String str) {
        String strIlO = com.bytedance.sdk.component.utils.Cc.IlO(str);
        File file = new File(IlO().getAbsoluteFile(), strIlO + ".zip");
        com.bytedance.sdk.component.Bc.MY.IlO ilOVCE = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO().vCE();
        ilOVCE.MY(str);
        ilOVCE.IlO(file.getParent(), file.getName());
        com.bytedance.sdk.component.Bc.MY myIlO = ilOVCE.IlO();
        if (myIlO.vCE() && myIlO.Cc() != null && myIlO.Cc().exists()) {
            File fileCc = myIlO.Cc();
            try {
                lMM.IlO(fileCc.getAbsolutePath(), file.getParent());
                if (!fileCc.exists()) {
                    return true;
                }
                fileCc.delete();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void IlO(int i) {
        if (com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().tV() != null) {
            com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().tV().IlO(i);
        }
    }

    public static void IlO(File file, com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO, String str) {
        if (ilO == null) {
            return;
        }
        String strNV = ilO.NV();
        if (TextUtils.isEmpty(strNV)) {
            return;
        }
        File file2 = new File(file, str);
        File file3 = new File(file2 + ".tmp");
        if (file3.exists()) {
            file3.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(file3);
            try {
                fileOutputStreamFileOutputStreamCtor.write(strNV.getBytes("utf-8"));
                if (file2.exists()) {
                    file2.delete();
                }
                file3.renameTo(file2);
                try {
                    fileOutputStreamFileOutputStreamCtor.close();
                } catch (IOException unused) {
                }
            } catch (Throwable unused2) {
                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
            }
        } catch (Throwable unused4) {
        }
    }

    private static boolean IlO(Map<String, com.bytedance.sdk.component.adexpress.IlO.EO.IlO> map, Map<String, com.bytedance.sdk.component.adexpress.IlO.EO.IlO> map2) {
        if (map.size() != map2.size()) {
            return true;
        }
        for (String str : map2.keySet()) {
            com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO = map.get(str);
            if (ilO == null) {
                return true;
            }
            com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO2 = map2.get(str);
            if (ilO2 == null) {
                return false;
            }
            if (IlO(ilO.EO(), ilO2.EO())) {
                return true;
            }
        }
        return false;
    }

    private static boolean IlO(String str, String str2) {
        String[] strArrSplit = str2.split("\\.");
        String[] strArrSplit2 = str.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        for (int i = 0; i < iMin; i++) {
            int length = strArrSplit[i].length() - strArrSplit2[i].length();
            if (length == 0) {
                int iCompareTo = strArrSplit[i].compareTo(strArrSplit2[i]);
                if (iCompareTo > 0) {
                    return true;
                }
                if (iCompareTo < 0) {
                    return false;
                }
                if (i == iMin - 1) {
                    return strArrSplit.length > strArrSplit2.length;
                }
            } else if (length > 0) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public static boolean IlO(com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO, String str) {
        if (ilO == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(ilO.EO())) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return IlO(ilO.EO(), str);
        } catch (Throwable unused) {
            return false;
        }
    }
}
