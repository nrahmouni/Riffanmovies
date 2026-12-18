package com.bytedance.sdk.openadsdk.zPa;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.oeT;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO implements Comparable<IlO> {
    private int Bc;
    private int Cc;
    private int EO;
    private final String MY;
    private long bWL;
    private final ArrayList<Long> IlO = new ArrayList<>();
    private final ArrayList<Long> tV = new ArrayList<>();
    private final ArrayList<Long> vCE = new ArrayList<>();
    private final ArrayList<Long> lEW = new ArrayList<>();
    private final HashMap<String, MY> DmF = new HashMap<>();
    private int NV = 0;
    private int EV = 0;
    private final HashMap<String, MY> rp = new HashMap<>();
    private int hp = 0;
    private final ArrayList<String> ea = new ArrayList<>();

    /* JADX WARN: Code duplicated, block: B:43:0x0107 */
    private void MY(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long j;
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        int[] iArrRp = com.bytedance.sdk.openadsdk.vCE.IlO.IlO().rp();
        long j2 = 60000;
        if (iArrRp != null) {
            int i4 = 0;
            while (i4 < iArrRp.length) {
                int i5 = iArrRp[i4];
                long j3 = jElapsedRealtime - (((long) i5) * j2);
                Iterator<String> it = this.rp.keySet().iterator();
                long j4 = 0;
                while (it.hasNext()) {
                    String next = it.next();
                    Iterator<String> it2 = it;
                    MY my = this.rp.get(next);
                    if (my != null) {
                        long jIlO = my.IlO(j3, jElapsedRealtime);
                        j4 += jIlO;
                        if (jIlO <= 0 && i4 == iArrRp.length - 1) {
                            hashSet4.add(next);
                        }
                    }
                    it = it2;
                }
                if (j4 != 0) {
                    jSONObject.put("lp_stay_t_".concat(String.valueOf(i5)), j4);
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                    long jOptInt = ((long) jSONObject2.optInt("lp_stay_t_".concat(String.valueOf(i5)))) + j4;
                    if (jOptInt != 0) {
                        jSONObject2.put("lp_stay_t_".concat(String.valueOf(i5)), jOptInt);
                    }
                } else {
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                }
                i4++;
                hashSet4 = hashSet2;
                hashSet5 = hashSet3;
                j2 = 60000;
            }
        }
        HashSet hashSet6 = hashSet4;
        HashSet hashSet7 = hashSet5;
        int[] iArrHp = com.bytedance.sdk.openadsdk.vCE.IlO.IlO().hp();
        if (iArrHp != null) {
            int i6 = 0;
            while (i6 < iArrHp.length) {
                int i7 = iArrHp[i6];
                long j5 = jElapsedRealtime - (((long) i7) * 60000);
                Iterator<String> it3 = this.DmF.keySet().iterator();
                int i8 = 0;
                long j6 = 0;
                while (it3.hasNext()) {
                    String next2 = it3.next();
                    Iterator<String> it4 = it3;
                    MY my2 = this.DmF.get(next2);
                    if (my2 != null) {
                        long jIlO2 = my2.IlO(j5, jElapsedRealtime);
                        j6 += jIlO2;
                        if (jIlO2 > 20000) {
                            i8++;
                        }
                        if (jIlO2 > 0 || i6 != iArrHp.length - 1) {
                            hashSet = hashSet7;
                        } else {
                            hashSet = hashSet7;
                            hashSet.add(next2);
                        }
                    } else {
                        hashSet = hashSet7;
                    }
                    hashSet7 = hashSet;
                    it3 = it4;
                }
                HashSet hashSet8 = hashSet7;
                if (j6 != 0) {
                    jSONObject.put("v_stay_t_".concat(String.valueOf(i7)), j6);
                    j = jElapsedRealtime;
                    long jOptInt2 = ((long) jSONObject2.optInt("v_stay_t_".concat(String.valueOf(i7)))) + j6;
                    if (jOptInt2 != 0) {
                        jSONObject2.put("v_stay_t_".concat(String.valueOf(i7)), jOptInt2);
                    }
                } else {
                    j = jElapsedRealtime;
                }
                if (i8 != 0) {
                    jSONObject.put("v_20s_play_c_".concat(String.valueOf(i7)), i8);
                    int iOptInt = jSONObject2.optInt("v_20s_play_c_".concat(String.valueOf(i7))) + i8;
                    if (iOptInt != 0) {
                        jSONObject2.put("v_20s_play_c_".concat(String.valueOf(i7)), iOptInt);
                    }
                }
                i6++;
                hashSet7 = hashSet8;
                jElapsedRealtime = j;
            }
        }
        HashSet hashSet9 = hashSet7;
        if (!hashSet6.isEmpty()) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                this.rp.remove((String) it5.next());
            }
        }
        if (!hashSet9.isEmpty()) {
            Iterator it6 = hashSet9.iterator();
            while (it6.hasNext()) {
                this.DmF.remove((String) it6.next());
            }
        }
        if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().ea() && (i3 = this.NV) != 0) {
            jSONObject.put("v_stay_t_s", i3);
            int iOptInt2 = jSONObject2.optInt("v_stay_t_s") + this.NV;
            if (iOptInt2 != 0) {
                jSONObject2.put("v_stay_t_s", iOptInt2);
            }
        }
        if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().bWL() && (i2 = this.hp) != 0) {
            jSONObject.put("lp_stay_t_s", i2);
            int iOptInt3 = jSONObject2.optInt("lp_stay_t_s") + this.hp;
            if (iOptInt3 != 0) {
                jSONObject2.put("lp_stay_t_s", iOptInt3);
            }
        }
        if (!com.bytedance.sdk.openadsdk.vCE.IlO.IlO().cl() || (i = this.EV) == 0) {
            return;
        }
        jSONObject.put("v_30p_play_c_s", i);
        int iOptInt4 = jSONObject2.optInt("v_30p_play_c_s") + this.EV;
        if (iOptInt4 != 0) {
            jSONObject2.put("v_30p_play_c_s", iOptInt4);
        }
    }

    public void IlO(@NonNull String str, @Nullable String str2) {
        MY my;
        MY my2;
        MY my3;
        MY my4;
        MY my5;
        MY my6;
        str.hashCode();
        switch (str) {
            case "landingContinue":
                if (!TextUtils.isEmpty(str2) && (my = this.rp.get(str2)) != null) {
                    my.tV(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingPause":
                if (!TextUtils.isEmpty(str2) && (my2 = this.rp.get(str2)) != null) {
                    my2.EO(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingStart":
                if (!TextUtils.isEmpty(str2) && this.rp.get(str2) == null) {
                    MY my7 = new MY();
                    this.rp.put(str2, my7);
                    my7.IlO(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_over":
            case "feed_break":
            case "videoForceBreak":
            case "play_error":
                if (!TextUtils.isEmpty(str2) && (my3 = this.DmF.get(str2)) != null && my3.IlO() != MY.Cc) {
                    my3.MY(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().ea()) {
                        this.NV = (int) (((long) this.NV) + my3.IlO(this.bWL, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "feed_play":
                this.vCE.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().lEW()) {
                    this.Bc++;
                }
                if (!TextUtils.isEmpty(str2) && this.DmF.get(str2) == null) {
                    MY my8 = new MY();
                    this.DmF.put(str2, my8);
                    my8.IlO(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "show":
                this.IlO.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().vCE()) {
                    this.EO++;
                    break;
                }
                break;
            case "click":
                if (!this.ea.contains(str2)) {
                    if (this.ea.size() > 50) {
                        this.ea.subList(0, 25).clear();
                    }
                    this.ea.add(str2);
                    this.tV.add(Long.valueOf(SystemClock.elapsedRealtime()));
                    if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().Bc()) {
                        this.Cc++;
                    }
                    break;
                }
                break;
            case "feed_continue":
                if (!TextUtils.isEmpty(str2) && (my4 = this.DmF.get(str2)) != null) {
                    my4.tV(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_pause":
                if (!TextUtils.isEmpty(str2) && (my5 = this.DmF.get(str2)) != null) {
                    my5.EO(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingFinish":
                if (!TextUtils.isEmpty(str2) && (my6 = this.rp.get(str2)) != null && my6.IlO() != MY.Cc) {
                    my6.MY(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().bWL()) {
                        this.hp = (int) (((long) this.hp) + my6.IlO(this.bWL, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case "videoPercent30":
                if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().cl()) {
                    this.EV++;
                    break;
                }
                break;
            case "dislike":
                this.lEW.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
        }
    }

    public IlO(String str) {
        this.MY = str;
    }

    public JSONObject IlO(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            IlO(jSONObject2, jSONObject);
            MY(jSONObject2, jSONObject);
        } catch (Throwable th) {
            oeT.EO(th.getMessage(), new Object[0]);
        }
        return jSONObject2;
    }

    public String MY() {
        return this.MY;
    }

    private void IlO(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j, JSONObject jSONObject2) throws JSONException {
        int size = arrayList.size() - 1;
        int i = 0;
        for (int i2 : iArr) {
            long j2 = j - (((long) i2) * 60000);
            while (size >= 0 && arrayList.get(size).longValue() >= j2) {
                i++;
                size--;
            }
            if (i != 0) {
                jSONObject.put(str + i2, i);
                int iOptInt = jSONObject2.optInt(str + i2) + i;
                if (iOptInt != 0) {
                    jSONObject2.put(str + i2, iOptInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void IlO(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        IlO("show_c_", jSONObject, this.IlO, com.bytedance.sdk.openadsdk.vCE.IlO.IlO().DmF(), jElapsedRealtime, jSONObject2);
        IlO("click_c_", jSONObject, this.tV, com.bytedance.sdk.openadsdk.vCE.IlO.IlO().NV(), jElapsedRealtime, jSONObject2);
        IlO("v_play_c_", jSONObject, this.vCE, com.bytedance.sdk.openadsdk.vCE.IlO.IlO().EV(), jElapsedRealtime, jSONObject2);
        IlO("dislike_c_", jSONObject, this.lEW, com.bytedance.sdk.openadsdk.vCE.IlO.IlO().zPa(), jElapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().vCE() && (i3 = this.EO) != 0) {
            jSONObject.put("show_c_s", i3);
            int iOptInt = jSONObject2.optInt("show_c_s") + this.EO;
            if (iOptInt != 0) {
                jSONObject2.put("show_c_s", iOptInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().Bc() && (i2 = this.Cc) != 0) {
            jSONObject.put("click_c_s", i2);
            int iOptInt2 = jSONObject2.optInt("click_c_s") + this.Cc;
            if (iOptInt2 != 0) {
                jSONObject2.put("click_c_s", iOptInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.vCE.IlO.IlO().lEW() || (i = this.Bc) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i);
        int iOptInt3 = jSONObject2.optInt("v_play_c_s") + this.Bc;
        if (iOptInt3 != 0) {
            jSONObject2.put("v_play_c_s", iOptInt3);
        }
    }

    public void IlO() {
        this.bWL = SystemClock.elapsedRealtime();
        this.EV = 0;
        this.Cc = 0;
        this.EO = 0;
        this.hp = 0;
        this.NV = 0;
        this.Bc = 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public int compareTo(IlO ilO) {
        return ilO.EO - this.EO;
    }
}
