package com.unity3d.services.core.device.reader;

import com.safedk.android.analytics.events.MaxEvent;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MinimalDeviceInfoReader implements IDeviceInfoReader {
    public final IGameSessionIdReader _gameSessionIdReader;

    public Map<String, Object> getDeviceInfoData() {
        HashMap map = new HashMap();
        map.put("platform", "android");
        map.put("sdkVersion", Integer.valueOf(SdkProperties.getVersionCode()));
        map.put("sdkVersionName", SdkProperties.getVersionName());
        map.put("idfi", Device.getIdfi());
        map.put("unifiedconfig.data.gameSessionId", this._gameSessionIdReader.getGameSessionIdAndStore());
        map.put(MaxEvent.b, Long.valueOf(System.currentTimeMillis()));
        map.put("gameId", ClientProperties.getGameId());
        return map;
    }

    public MinimalDeviceInfoReader(IGameSessionIdReader iGameSessionIdReader) {
        this._gameSessionIdReader = iGameSessionIdReader;
    }
}
