package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.mbnative.demand.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class MBNativeHandler extends b implements BaseExtraInterfaceForHandler {
    private static final String TAG = "com.mbridge.msdk.out.MBNativeHandler";
    public static final String TEMPLATE_ID = "id";
    public static final String TEMPLATE_NUM = "ad_num";
    private static String mUnitID;
    private com.mbridge.msdk.mbnative.listener.a adListener;
    private com.mbridge.msdk.click.a clickControler;
    private Context context;
    private Map<String, Object> map;
    private com.mbridge.msdk.mbnative.service.a nativeProvider;
    private List<NativeListener.Template> templateList;
    private NativeListener.NativeTrackingListener trackingListener;

    public static class KeyWordInfo {
        public String keyWordPN;
        public String keyWorkVN;

        public String getKeyWordPN() {
            return this.keyWordPN;
        }

        public String getKeyWorkVN() {
            return this.keyWorkVN;
        }

        public void setKeyWordPN(String str) {
            this.keyWordPN = str;
        }

        public void setKeyWorkVN(String str) {
            this.keyWorkVN = str;
        }

        public KeyWordInfo(String str, String str2) {
            this.keyWordPN = str;
            this.keyWorkVN = str2;
        }
    }

    public MBNativeHandler(Context context) {
        this.adListener = new com.mbridge.msdk.mbnative.listener.a();
        this.context = context;
        if (c.m().d() == null && context != null) {
            c.m().b(context);
        }
        Map<String, Object> map = this.map;
        if (map == null || !map.containsKey("unit_id")) {
            return;
        }
        String str = (String) this.map.get("unit_id");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.mbridge.msdk.mbnative.listener.a aVar = this.adListener;
        if (aVar != null) {
            aVar.a(str);
        }
        String strE = t0.e(str);
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        t0.b(str, strE);
    }

    public void registerView(View view, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new com.mbridge.msdk.mbnative.service.a(this.adListener, this.trackingListener);
            Map map = ((MBCommonHandler) this).properties;
            if (map != null) {
                map.put("handler_controller", this);
            }
            this.nativeProvider.a(this.context, null, ((MBCommonHandler) this).properties);
        }
        this.nativeProvider.a(view, campaign);
    }

    public void unregisterView(View view, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new com.mbridge.msdk.mbnative.service.a(this.adListener, this.trackingListener);
            Map map = ((MBCommonHandler) this).properties;
            if (map != null) {
                map.put("handler_controller", this);
            }
            this.nativeProvider.a(this.context, null, ((MBCommonHandler) this).properties);
        }
        this.nativeProvider.b(view, campaign);
        c.m().a(mUnitID);
    }

    public static Map<String, Object> getNativeProperties(String str, String str2) {
        HashMap map = new HashMap();
        mUnitID = str2;
        map.put("unit_id", str2);
        String str3 = MBridgeConstans.PLACEMENT_ID;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        map.put(str3, str);
        map.put("plugin_name", new String[]{"MVNativePlugin"});
        map.put("layout_type", 0);
        return map;
    }

    public static String getTemplateString(List<NativeListener.Template> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (NativeListener.Template template : list) {
                stringBuffer.append("{\"id\":");
                stringBuffer.append(template.getId() + ",");
                stringBuffer.append("\"ad_num\":");
                stringBuffer.append(template.getAdNum() + "},");
            }
            return "[{$native_info}]".replace("{$native_info}", stringBuffer.subSequence(0, stringBuffer.lastIndexOf(",")));
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean loadMB() {
        Map map = ((MBCommonHandler) this).properties;
        if (map == null || !map.containsKey("unit_id")) {
            o0.d(TAG, "no unit id.");
            return true;
        }
        List<NativeListener.Template> list = this.templateList;
        if (list != null && list.size() > 0) {
            try {
                ((MBCommonHandler) this).properties.put("native_info", buildTemplateString());
            } catch (Exception unused) {
                o0.d(TAG, "MBSDK set template error");
            }
        }
        try {
            ((MBCommonHandler) this).properties.put("handler_controller", this);
            if (this.nativeProvider == null) {
                com.mbridge.msdk.mbnative.service.a aVar = new com.mbridge.msdk.mbnative.service.a(this.adListener, this.trackingListener);
                this.nativeProvider = aVar;
                aVar.a(this.context, null, ((MBCommonHandler) this).properties);
            }
            this.nativeProvider.d();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    private boolean loadMBFrame() {
        List<NativeListener.Template> list = this.templateList;
        if (list != null && list.size() > 0) {
            try {
                ((MBCommonHandler) this).properties.put("native_info", buildTemplateString());
            } catch (Exception unused) {
                o0.d(TAG, "MBSDK set template error");
            }
        }
        try {
            ((MBCommonHandler) this).properties.put("handler_controller", this);
            if (this.nativeProvider == null) {
                com.mbridge.msdk.mbnative.service.a aVar = new com.mbridge.msdk.mbnative.service.a(this.adListener, this.trackingListener);
                this.nativeProvider = aVar;
                aVar.a(this.context, null, ((MBCommonHandler) this).properties);
            }
            this.nativeProvider.e();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public void addTemplate(NativeListener.Template template) {
        if (template != null) {
            if (this.templateList == null) {
                this.templateList = new ArrayList();
            }
            this.templateList.add(template);
        }
    }

    public String buildTemplateString() {
        try {
            List<NativeListener.Template> list = this.templateList;
            if (list == null || list.size() <= 0) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (NativeListener.Template template : this.templateList) {
                stringBuffer.append("{\"id\":");
                stringBuffer.append(template.getId() + ",");
                stringBuffer.append("\"ad_num\":");
                stringBuffer.append(template.getAdNum() + "},");
            }
            return "[{$native_info}]".replace("{$native_info}", stringBuffer.subSequence(0, stringBuffer.lastIndexOf(",")));
        } catch (Exception unused) {
            return null;
        }
    }

    public void clearVideoCache() {
        try {
            com.mbridge.msdk.mbnative.service.a aVar = this.nativeProvider;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public com.mbridge.msdk.mbnative.listener.a getAdListener() {
        return this.adListener;
    }

    public String getCreativeIdWithUnitId() {
        com.mbridge.msdk.mbnative.service.a aVar = this.nativeProvider;
        return aVar != null ? aVar.b() : "";
    }

    public String getRequestId() {
        com.mbridge.msdk.mbnative.service.a aVar = this.nativeProvider;
        return aVar != null ? aVar.c() : "";
    }

    public NativeListener.NativeTrackingListener getTrackingListener() {
        return this.trackingListener;
    }

    public void handleResult(Campaign campaign, String str) {
        if (this.clickControler == null) {
            Map<String, Object> map = this.map;
            this.clickControler = new com.mbridge.msdk.click.a(this.context, map != null ? (String) map.get("unit_id") : null);
        }
        this.clickControler.a(campaign, str);
    }

    public boolean load() {
        Map map = ((MBCommonHandler) this).properties;
        if (map == null || !map.containsKey("unit_id")) {
            o0.d(TAG, "no unit id.");
            return true;
        }
        loadMB();
        return true;
    }

    public boolean loadFrame() {
        Map map = ((MBCommonHandler) this).properties;
        if (map == null || !map.containsKey("unit_id")) {
            o0.d(TAG, "no unit id.");
            return true;
        }
        loadMBFrame();
        return true;
    }

    public void release() {
        com.mbridge.msdk.mbnative.service.a aVar = this.nativeProvider;
        if (aVar != null) {
            aVar.g();
        }
        this.trackingListener = null;
        c.m().a(mUnitID);
    }

    public void setAdListener(NativeListener.NativeAdListener nativeAdListener) {
        com.mbridge.msdk.mbnative.listener.a aVar = new com.mbridge.msdk.mbnative.listener.a(nativeAdListener);
        this.adListener = aVar;
        aVar.a(mUnitID);
        com.mbridge.msdk.mbnative.service.a aVar2 = this.nativeProvider;
        if (aVar2 != null) {
            aVar2.a(this.adListener);
        }
    }

    public void setMustBrowser(boolean z) {
        s0.b = z;
    }

    public void setTrackingListener(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.trackingListener = nativeTrackingListener;
        com.mbridge.msdk.mbnative.service.a aVar = this.nativeProvider;
        if (aVar != null) {
            aVar.a(nativeTrackingListener);
        }
    }

    public void clearCacheByUnitid(String str) {
        try {
            if (y0.a(str)) {
                return;
            }
            e.a(g.a(c.m().d())).a(str);
            if (!com.mbridge.msdk.util.b.a()) {
                c.m().a(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setExtraInfo(JSONObject jSONObject) {
        c.m().a(mUnitID, jSONObject);
    }

    public void registerView(View view, List<View> list, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new com.mbridge.msdk.mbnative.service.a(this.adListener, this.trackingListener);
            Map map = ((MBCommonHandler) this).properties;
            if (map != null) {
                map.put("handler_controller", this);
            }
            this.nativeProvider.a(this.context, null, ((MBCommonHandler) this).properties);
        }
        this.nativeProvider.a(view, list, campaign);
    }

    public void unregisterView(View view, List<View> list, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new com.mbridge.msdk.mbnative.service.a(this.adListener, this.trackingListener);
            Map map = ((MBCommonHandler) this).properties;
            if (map != null) {
                map.put("handler_controller", this);
            }
            this.nativeProvider.a(this.context, null, ((MBCommonHandler) this).properties);
        }
        this.nativeProvider.b(view, list, campaign);
        c.m().a(mUnitID);
    }

    public MBNativeHandler(Map<String, Object> map, Context context) {
        super(map, context);
        this.adListener = new com.mbridge.msdk.mbnative.listener.a();
        this.context = context;
        this.map = map;
        if (c.m().d() == null && context != null) {
            c.m().b(context);
        }
        if (map != null) {
            try {
                if (map.containsKey("unit_id") && map.get("unit_id") != null && (map.get("unit_id") instanceof String) && map.containsKey("native_video_width") && map.get("native_video_width") != null && (map.get("native_video_width") instanceof Integer) && map.containsKey("native_video_height") && map.get("native_video_height") != null) {
                    boolean z = map.get("native_video_height") instanceof Integer;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (map == null || !map.containsKey("unit_id")) {
            return;
        }
        String str = (String) map.get("unit_id");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.mbridge.msdk.mbnative.listener.a aVar = this.adListener;
        if (aVar != null) {
            aVar.a(str);
        }
        String strE = t0.e(str);
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        t0.b(str, strE);
    }
}
