package com.bytedance.adsdk.ugeno.tV.MY;

import com.bytedance.adsdk.ugeno.tV.vCE;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class IlO {
    public static final HashSet<String> IlO = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"));
    public String Bc;
    public String Cc;
    public com.bytedance.adsdk.ugeno.MY.EO EO;
    public vCE.IlO MY;
    public String tV;
    public Map<String, String> vCE;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.tV.MY.IlO$IlO, reason: collision with other inner class name */
    public static class C0008IlO {
        public static IlO IlO(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
            if (ilO == null) {
                return null;
            }
            com.bytedance.adsdk.ugeno.tV.MY myIlO = com.bytedance.adsdk.ugeno.tV.tV.IlO(ilO.MY());
            if (myIlO == null) {
                return new EO(eo, str, ilO);
            }
            IlO IlO = myIlO.IlO(eo, str, ilO);
            return IlO == null ? new EO(eo, str, ilO) : IlO;
        }
    }

    public abstract void IlO();

    private void MY() {
        vCE.IlO ilO = this.MY;
        if (ilO == null) {
            return;
        }
        this.tV = ilO.IlO();
        this.Cc = this.MY.MY();
        this.vCE = this.MY.EO();
    }

    public IlO(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
        this.EO = eo;
        this.MY = ilO;
        this.Bc = str;
        MY();
    }
}
