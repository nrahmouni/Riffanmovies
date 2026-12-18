package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0279Sx {
    public static AtomicInteger A00;
    public static byte[] A01;
    public static String[] A02 = {"Y", "xyQF3sxjnp2qUSvJDNu5P0iyyc584Vpd", "idh0g523ELVLwEFfu1u5qrhcL3DPrNZC", "UJ0fDp2QsgF1WBSdDofKnf2EwbpjWzp9", "LsjKEz1u6vy", "QA8fX7ramcT9ifSsWPTVo7ChqvJDDBqT", "HHR99srKdCFKOrgMnrhL9AMY8z42dkOr", "PWBGS5sCKwM35N3BbQj09sXNColJxvDn"};
    public static final Object A03;
    public static final String A04;
    public static final Map<String, Integer> A05;
    public static final Set<String> A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=9; index=9
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static C0281Sz A01(String str, SQ sq, Map<String, String> map) {
        C0281Sz c0281Sz = null;
        try {
            c0281Sz = new C0281Sz(sq.A09().A01(), sq.A09().A02(), new C0265Sj(str, map, true).A02());
            A0C(c0281Sz, sq);
            return c0281Sz;
        } catch (Exception unused) {
            return c0281Sz;
        }
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 106);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=12; index=12
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static JSONArray A04(SQ sq, int i) {
        IOException e;
        InterfaceC0276Su interfaceC0276SuA08;
        JSONArray jSONArray = new JSONArray();
        synchronized (A03) {
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            try {
                try {
                    try {
                        if (!new File(sq.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 27), sq)).exists()) {
                            break;
                        }
                        fileInputStreamOpenFileInput = sq.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 27), sq));
                        inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null || i == 0) {
                                break;
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(line);
                            if (!jSONObject.has(A02(260, 7, 82))) {
                                jSONObject.put(A02(260, 7, 82), String.valueOf(0));
                            }
                            String string = jSONObject.getString(A02(343, 2, 110));
                            if (!A06.contains(string)) {
                                int i2 = jSONObject.getInt(A02(260, 7, 82));
                                if (A05.containsKey(string)) {
                                    jSONObject.put(A02(260, 7, 82), String.valueOf(A05.get(string)));
                                } else {
                                    A0E(string, i2);
                                }
                                jSONArray.put(jSONObject);
                                if (i > 0) {
                                    i--;
                                }
                            }
                        }
                        try {
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (fileInputStreamOpenFileInput != null) {
                                fileInputStreamOpenFileInput.close();
                            }
                        } catch (IOException e2) {
                            e = e2;
                            interfaceC0276SuA08 = sq.A08();
                            interfaceC0276SuA08.A4A(e);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (IOException | JSONException e3) {
                    sq.A08().A4A(e3);
                    try {
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    } catch (IOException e4) {
                        e = e4;
                        interfaceC0276SuA08 = sq.A08();
                        interfaceC0276SuA08.A4A(e);
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (0 != 0) {
                        bufferedReader.close();
                    }
                    if (0 != 0) {
                        inputStreamReader.close();
                    }
                    if (0 != 0) {
                        fileInputStreamOpenFileInput.close();
                    }
                } catch (IOException e5) {
                    sq.A08().A4A(e5);
                }
                throw th2;
            }
        }
        return jSONArray;
    }

    public static void A06() {
        A01 = new byte[]{-73, -24, -36, 0, 46, 43, 44, -1, 43, 49, 42, 48, 33, 46, -10, -36, -73, -43, -30, -101, -24, -108, -40, -39, -32, -39, -24, -39, -108, -40, -39, -42, -23, -37, -108, -39, -22, -39, -30, -24, -25, -108, -38, -35, -32, -39, -94, 30, 60, 73, 2, 79, -5, 63, 64, 71, 64, 79, 64, -5, 65, 68, 71, 64, -4, 25, 26, 23, 42, 28, 52, 37, 39, 26, 27, -43, 6, -11, -2, 4, -45, -1, 5, -2, 4, 3, -1, -2, 50, 33, 38, 34, 43, 32, 34, 11, 34, 49, 52, 44, 47, 40, -36, 1, -2, -13, -15, -84, -16, -15, -18, 1, -13, -84, -15, 2, -15, -6, 0, -1, -84, -14, -11, -8, -15, -70, -106, -46, -11, -8, -15, -84, -1, -11, 6, -15, -58, -84, 32, 56, 54, 61, 61, 50, 49, -19, 50, 67, 50, 59, 65, 64, -5, 1, 25, 23, 30, 30, 23, 28, 21, -50, 17, 29, 32, 32, 35, 30, 34, 19, 18, -50, 18, 19, 16, 35, 21, -50, 19, 36, 19, 28, 34, -50, 26, 23, 28, 19, -36, 44, 74, 81, 65, 70, 63, -8, 76, 71, -8, 77, 72, 60, 57, 76, 61, -8, 77, 70, 74, 61, 59, 71, 74, 60, 61, 60, -8, 60, 61, 58, 77, 63, 36, 71, 63, 29, 78, 61, 70, 76, 6, -8, 57, 60, 60, 65, 70, 63, -8, 76, 71, -8, 39, 70, 63, 71, 65, 70, 63, 29, 78, 61, 70, 76, 6, 36, 57, 42, 50, 53, 29, 48, 48, 33, 41, 44, 48, -13, -16, 3, -16, -45, -44, -50, -37, -34, -42, -42, -40, -35, -42, -23, -22, -25, -6, -20, -15, -12, -20, -8, 34, 37, 42, 37, 47, 36, 33, 32, -36, 33, 50, 33, 42, 48, -36, 47, 36, 43, 49, 40, 32, -36, 42, 43, 48, -36, 30, 33, -36, 49, 44, 32, 29, 48, 33, 32, -36, 48, 43, -36, 11, 42, 35, 43, 37, 42, 35, 1, 50, 33, 42, 48, -22, 65, 60, -7, -21, -7, -7, -17, -11, -12, -27, -17, -22, -13, -27, -13, -13, -23, -17, -18, -33, -12, -23, -19, -27, 49, 41, 39, 46, 46, 35, 34, 3, 52, 35, 44, 50, 49, -34, -5, -34, -34, -32, -51, -33, -28, -37, -48, 19, 21, 2, 20, 25, 16, 5, -1, 3, 15, 4, 5, 70, 59, 63, 55, 74, 79, 70, 59};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=15; index=16
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static boolean A0G(SQ sq) {
        JSONArray jSONArray = new JSONArray();
        synchronized (A03) {
            int i = 0;
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    try {
                        if (new File(sq.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 27), sq)).exists()) {
                            fileInputStreamOpenFileInput = sq.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 27), sq));
                            inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                            bufferedReader = new BufferedReader(inputStreamReader);
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                JSONObject jSONObject = new JSONObject(line);
                                String string = jSONObject.getString(A02(343, 2, 110));
                                if (!A06.contains(string)) {
                                    if (A05.containsKey(string)) {
                                        Integer num = A05.get(string);
                                        Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                                        int iA02 = U9.A02(sq);
                                        if (iA02 <= -1 || numValueOf.intValue() <= iA02 - 1) {
                                            jSONObject.put(A02(260, 7, 82), String.valueOf(numValueOf));
                                            jSONArray.put(jSONObject);
                                        } else {
                                            A0D(string);
                                            i++;
                                        }
                                    } else {
                                        jSONArray.put(jSONObject);
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            int length = jSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                sb.append(jSONArray.getJSONObject(i2).toString()).append('\n');
                            }
                            fileOutputStreamOpenFileOutput = sq.openFileOutput(ProcessUtils.getProcessSpecificName(A02(281, 9, 27), sq), 0);
                            fileOutputStreamOpenFileOutput.write(sb.toString().getBytes());
                        }
                        A09(sq, A00(sq));
                        if (i > 0) {
                            sq.A08().AAy(A02(271, 10, 5), AbstractC0277Sv.A2Y, new C0278Sw(A02(138, 15, 99), A02(367, 16, 84) + i));
                        }
                        try {
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (fileInputStreamOpenFileInput != null) {
                                fileInputStreamOpenFileInput.close();
                            }
                            if (fileOutputStreamOpenFileOutput != null) {
                                fileOutputStreamOpenFileOutput.close();
                            }
                        } catch (IOException e) {
                            sq.A08().A4A(e);
                        }
                        A06.clear();
                        A05.clear();
                        return true;
                    } catch (Throwable th) {
                        try {
                            if (0 != 0) {
                                bufferedReader.close();
                            }
                            if (0 != 0) {
                                inputStreamReader.close();
                            }
                            if (0 != 0) {
                                fileInputStreamOpenFileInput.close();
                            }
                            if (0 != 0) {
                                fileOutputStreamOpenFileOutput.close();
                            }
                        } catch (IOException e2) {
                            sq.A08().A4A(e2);
                        }
                        A06.clear();
                        A05.clear();
                        throw th;
                    }
                } catch (IOException | JSONException e3) {
                    sq.A08().A4A(e3);
                    try {
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                        if (fileOutputStreamOpenFileOutput != null) {
                            fileOutputStreamOpenFileOutput.close();
                        }
                    } catch (IOException e4) {
                        sq.A08().A4A(e4);
                    }
                    A06.clear();
                    A05.clear();
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fc */
    /* JADX WARN: Code duplicated, block: B:102:0x0201 */
    /* JADX WARN: Code duplicated, block: B:104:0x0206 */
    /* JADX WARN: Code duplicated, block: B:166:0x0111 */
    /* JADX WARN: Code duplicated, block: B:171:0x005d */
    /* JADX WARN: Code duplicated, block: B:94:0x01ed */
    /* JADX WARN: Code duplicated, block: B:96:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:98:0x01f7 */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=18; index=18
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static boolean A0H(SQ sq) {
        Throwable th;
        IOException e;
        JSONException e2;
        int iIntValue;
        synchronized (A03) {
            int i = 0;
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            FileInputStream fileInputStreamOpenFileInput2 = null;
            FileOutputStream fileOutputStreamOpenFileOutput2 = null;
            try {
                String processSpecificName = ProcessUtils.getProcessSpecificName(A02(281, 9, 27), sq);
                File file = new File(sq.getFilesDir(), processSpecificName);
                String str = processSpecificName + A02(255, 5, 91);
                A0A(sq, str);
                if (file.exists()) {
                    fileOutputStreamOpenFileOutput2 = sq.openFileOutput(str, 32768);
                    fileInputStreamOpenFileInput = sq.openFileInput(processSpecificName);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    try {
                                        if (line == null) {
                                            break;
                                        }
                                        try {
                                            JSONObject jSONObject = new JSONObject(line);
                                            String string = jSONObject.getString(A02(343, 2, 110));
                                            if (!A06.contains(string)) {
                                                try {
                                                    if (A05.containsKey(string)) {
                                                        try {
                                                            Integer num = A05.get(string);
                                                            if (num != null) {
                                                                try {
                                                                    iIntValue = num.intValue();
                                                                } catch (IOException e3) {
                                                                    e = e3;
                                                                } catch (JSONException e4) {
                                                                    e2 = e4;
                                                                    if (sq.A05().AAF()) {
                                                                        Log.e(A04, A02(153, 36, 68), e2);
                                                                    }
                                                                }
                                                            } else {
                                                                iIntValue = 0;
                                                            }
                                                            Integer numValueOf = Integer.valueOf(iIntValue);
                                                            int iA02 = U9.A02(sq);
                                                            if (iA02 > -1) {
                                                                try {
                                                                    if (numValueOf.intValue() > iA02 - 1) {
                                                                        A0D(string);
                                                                        i++;
                                                                    } else {
                                                                        jSONObject.put(A02(260, 7, 82), String.valueOf(numValueOf));
                                                                        fileOutputStreamOpenFileOutput2.write((jSONObject.toString() + '\n').getBytes());
                                                                    }
                                                                } catch (IOException e5) {
                                                                    e = e5;
                                                                } catch (JSONException e6) {
                                                                    e2 = e6;
                                                                    if (sq.A05().AAF()) {
                                                                        Log.e(A04, A02(153, 36, 68), e2);
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    try {
                                                                        if (bufferedReader != null) {
                                                                            bufferedReader.close();
                                                                        }
                                                                        if (inputStreamReader != null) {
                                                                            inputStreamReader.close();
                                                                        }
                                                                        if (fileInputStreamOpenFileInput != null) {
                                                                            fileInputStreamOpenFileInput.close();
                                                                        }
                                                                        if (fileOutputStreamOpenFileOutput != null) {
                                                                            fileOutputStreamOpenFileOutput.close();
                                                                        }
                                                                        if (fileInputStreamOpenFileInput2 != null) {
                                                                            fileInputStreamOpenFileInput2.close();
                                                                        }
                                                                        if (fileOutputStreamOpenFileOutput2 != null) {
                                                                            fileOutputStreamOpenFileOutput2.close();
                                                                        }
                                                                    } catch (IOException e7) {
                                                                        sq.A08().A4A(e7);
                                                                    }
                                                                    A06.clear();
                                                                    A05.clear();
                                                                    throw th;
                                                                }
                                                            } else {
                                                                jSONObject.put(A02(260, 7, 82), String.valueOf(numValueOf));
                                                                fileOutputStreamOpenFileOutput2.write((jSONObject.toString() + '\n').getBytes());
                                                            }
                                                        } catch (IOException e8) {
                                                            e = e8;
                                                        } catch (JSONException e9) {
                                                            e2 = e9;
                                                        }
                                                    } else {
                                                        fileOutputStreamOpenFileOutput2.write((jSONObject.toString() + '\n').getBytes());
                                                    }
                                                } catch (JSONException e10) {
                                                    e2 = e10;
                                                }
                                            }
                                        } catch (JSONException e11) {
                                            e2 = e11;
                                        }
                                    } catch (IOException e12) {
                                        e = e12;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (IOException e13) {
                                    e = e13;
                                }
                                sq.A08().A4A(e);
                                try {
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (fileInputStreamOpenFileInput != null) {
                                        fileInputStreamOpenFileInput.close();
                                    }
                                    if (fileOutputStreamOpenFileOutput != null) {
                                        fileOutputStreamOpenFileOutput.close();
                                    }
                                    if (fileInputStreamOpenFileInput2 != null) {
                                        fileInputStreamOpenFileInput2.close();
                                    }
                                    if (fileOutputStreamOpenFileOutput2 != null) {
                                        fileOutputStreamOpenFileOutput2.close();
                                    }
                                } catch (IOException e14) {
                                    sq.A08().A4A(e14);
                                }
                                A06.clear();
                                A05.clear();
                                return false;
                            }
                            fileInputStreamOpenFileInput2 = sq.openFileInput(str);
                            fileOutputStreamOpenFileOutput = sq.openFileOutput(processSpecificName, 0);
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i2 = fileInputStreamOpenFileInput2.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                }
                                fileOutputStreamOpenFileOutput.write(bArr, 0, i2);
                                sq.A08().A4A(e);
                                try {
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (fileInputStreamOpenFileInput != null) {
                                        fileInputStreamOpenFileInput.close();
                                    }
                                    if (fileOutputStreamOpenFileOutput != null) {
                                        fileOutputStreamOpenFileOutput.close();
                                    }
                                    if (fileInputStreamOpenFileInput2 != null) {
                                        fileInputStreamOpenFileInput2.close();
                                    }
                                    if (fileOutputStreamOpenFileOutput2 != null) {
                                        fileOutputStreamOpenFileOutput2.close();
                                    }
                                } catch (IOException e15) {
                                    sq.A08().A4A(e15);
                                }
                                A06.clear();
                                A05.clear();
                                return false;
                            }
                            fileInputStreamOpenFileInput2.close();
                            fileOutputStreamOpenFileOutput2.close();
                            A0A(sq, str);
                        } catch (IOException e16) {
                            e = e16;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (IOException e17) {
                        e = e17;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                A09(sq, A00(sq));
                if (i > 0) {
                    sq.A08().AAy(A02(271, 10, 5), AbstractC0277Sv.A2Y, new C0278Sw(A02(138, 15, 99), A02(367, 16, 84) + i));
                }
                try {
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                    if (fileInputStreamOpenFileInput2 != null) {
                        fileInputStreamOpenFileInput2.close();
                    }
                    if (fileOutputStreamOpenFileOutput2 != null) {
                        fileOutputStreamOpenFileOutput2.close();
                    }
                } catch (IOException e18) {
                    sq.A08().A4A(e18);
                }
                A06.clear();
                A05.clear();
                return true;
            } catch (IOException e19) {
                e = e19;
            }
        }
    }

    static {
        A06();
        A04 = C0279Sx.class.getName();
        A03 = new Object();
        A06 = Collections.synchronizedSet(new HashSet());
        A05 = Collections.synchronizedMap(new HashMap());
        A00 = new AtomicInteger();
    }

    public static int A00(Context context) {
        return context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 107), context), 0).getInt(A02(75, 10, 38), 0) - A06.size();
    }

    public static JSONArray A03(SQ sq) {
        return A04(sq, -1);
    }

    public static JSONObject A05(C0281Sz c0281Sz) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(A02(343, 2, 110), UUID.randomUUID().toString());
        jSONObject.put(A02(406, 4, 108), c0281Sz.A03());
        jSONObject.put(A02(402, 4, 104), XG.A03(c0281Sz.A01()));
        jSONObject.put(A02(355, 12, 22), XG.A03(c0281Sz.A00()));
        jSONObject.put(A02(345, 10, 28), c0281Sz.A02());
        jSONObject.put(A02(267, 4, 37), c0281Sz.A04() != null ? new JSONObject(c0281Sz.A04()) : new JSONObject());
        jSONObject.put(A02(260, 7, 82), String.valueOf(0));
        return jSONObject;
    }

    public static void A07(Context context) {
        synchronized (A03) {
            File file = new File(context.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 27), context));
            if (file.exists()) {
                file.delete();
            }
            A09(context, 0);
            A06.clear();
            A05.clear();
        }
    }

    public static void A08(Context context) {
        A09(context, context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 107), context), 0).getInt(A02(75, 10, 38), 0) + 1);
    }

    public static void A09(Context context, int i) {
        int i2 = 0;
        SharedPreferences sharedPreferences = context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 107), context), 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (i >= 0) {
            i2 = i;
        }
        if (A02[1].charAt(3) != 'F') {
            throw new RuntimeException();
        }
        A02[0] = "i";
        editorEdit.putInt(A02(75, 10, 38), i2).apply();
    }

    public static void A0A(SQ sq, String str) {
        File file = new File(sq.getFilesDir(), str);
        if (file.exists() && !file.delete()) {
            sq.A08().A4A(new RuntimeException(A02(47, 18, 113)));
        }
    }

    public static void A0B(cu cuVar, String str) {
        Integer num = A05.get(str);
        if (num == null) {
            if (cuVar.A05().AAF()) {
                Log.e(A04, A02(189, 66, 110));
            }
            num = 0;
        } else {
            A05.remove(str);
        }
        Map<String, Integer> map = A05;
        Integer attempt = Integer.valueOf(num.intValue() + 1);
        map.put(str, attempt);
    }

    public static void A0C(C0281Sz c0281Sz, SQ sq) {
        if (c0281Sz != null && sq != null) {
            synchronized (A03) {
                try {
                    String processSpecificName = ProcessUtils.getProcessSpecificName(A02(281, 9, 27), sq);
                    File file = new File(sq.getFilesDir(), processSpecificName);
                    if (file.exists()) {
                        int debugLogFileSizeLimit = U9.A07(sq);
                        long length = file.length();
                        if (debugLogFileSizeLimit > 0 && length > debugLogFileSizeLimit) {
                            boolean zDelete = file.delete();
                            A09(sq, 0);
                            A06.clear();
                            A05.clear();
                            if (zDelete) {
                                Map<String, String> mapA5S = sq.A04().A5S();
                                mapA5S.put(A02(383, 7, 1), A02(271, 10, 5));
                                mapA5S.put(A02(390, 12, 54), String.valueOf(2401));
                                A01(A02(102, 36, 34) + length + A02(1, 15, 82) + A00.getAndIncrement(), sq, mapA5S);
                                return;
                            }
                            String processSpecificName2 = A02(85, 17, 83);
                            Log.e(processSpecificName2, A02(16, 31, 10));
                        }
                    }
                    JSONObject jSONObjectA05 = A05(c0281Sz);
                    FileOutputStream outputStream = sq.openFileOutput(processSpecificName, 32768);
                    outputStream.write((jSONObjectA05.toString() + A02(0, 1, 67)).getBytes());
                    outputStream.close();
                    A08(sq);
                } catch (Exception e) {
                    sq.A08().A4A(e);
                }
            }
        }
    }

    public static void A0D(String str) {
        A05.remove(str);
        A06.add(str);
    }

    public static void A0E(String str, int i) {
        if (!A06.contains(str)) {
            if (A05.containsKey(str)) {
                A05.remove(str);
            }
            A05.put(str, Integer.valueOf(i));
            return;
        }
        throw new RuntimeException(A02(290, 53, 82));
    }

    public static boolean A0F(SQ sq) {
        if (U9.A0O(sq)) {
            return A0H(sq);
        }
        return A0G(sq);
    }

    public static boolean A0I(String str) {
        return A06.contains(str) || A05.containsKey(str);
    }
}
