package com.unity3d.services.core.reflection;

import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class GenericBridge {
    private final String _className;
    private final Map<String, Class<?>[]> _functionAndParameters;
    private final Map<String, Method> _methodMap;
    private boolean _methodMapBuilt;
    private final boolean enableLogging;

    public GenericBridge(Map<String, Class<?>[]> map) {
        this(map, true);
    }

    public abstract String getClassName();

    public GenericBridge(Map<String, Class<?>[]> map, boolean z) {
        this._methodMapBuilt = false;
        this.enableLogging = z;
        this._className = getClassName();
        this._functionAndParameters = map;
        this._methodMap = new HashMap();
        buildMethodMap();
    }

    private Method getMethod(String str) {
        return this._methodMap.get(str);
    }

    public Class<?> classForName() {
        try {
            return Class.forName(this._className);
        } catch (ClassNotFoundException e2) {
            if (!this.enableLogging) {
                return null;
            }
            DeviceLog.debug("ERROR: Could not find Class %s %s", new Object[]{this._className, e2.getLocalizedMessage()});
            return null;
        }
    }

    public Map<String, Class<?>[]> getFunctionMap() {
        return this._functionAndParameters;
    }

    private void buildMethodMap() {
        boolean z = true;
        for (Map.Entry<String, Class<?>[]> entry : getFunctionMap().entrySet()) {
            Class<?>[] value = entry.getValue();
            try {
                Method reflectiveMethod = getReflectiveMethod(classForName(), entry.getKey(), value);
                if (reflectiveMethod != null) {
                    this._methodMap.put(entry.getKey(), reflectiveMethod);
                }
            } catch (Exception unused) {
                if (this.enableLogging) {
                    DeviceLog.debug("ERROR: Could not find %s class with method %s and parameters : %s", new Object[]{this._className, entry.getKey(), value});
                }
                z = false;
            }
        }
        this._methodMapBuilt = z;
    }

    private Method getReflectiveMethod(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (Exception e2) {
            if (this.enableLogging) {
                DeviceLog.debug("ERROR: Could not find method %s in %s", new Object[]{str, cls.getName() + " " + e2.getLocalizedMessage()});
            }
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.GMA, GMAEvent.METHOD_ERROR, new Object[0]);
            return null;
        }
    }

    public <T> T callNonVoidMethod(String str, Object obj, Object... objArr) {
        Method method = getMethod(str);
        if (method == null) {
            if (this.enableLogging) {
                DeviceLog.debug("ERROR: Could not find method %s", new Object[]{str});
            }
            return null;
        }
        try {
            return (T) method.invoke(obj, objArr);
        } catch (Exception e2) {
            if (this.enableLogging) {
                DeviceLog.debug("ERROR: Could not invoke method %s : %s", new Object[]{str, e2.getLocalizedMessage()});
            }
            return null;
        }
    }

    public void callVoidMethod(String str, Object obj, Object... objArr) {
        Method method = getMethod(str);
        if (method == null) {
            DeviceLog.debug("ERROR: Could not find method %s", new Object[]{str});
            return;
        }
        try {
            method.invoke(obj, objArr);
        } catch (Exception e2) {
            DeviceLog.debug("ERROR: Could not invoke method %s : %s", new Object[]{str, e2.getLocalizedMessage()});
        }
    }

    public boolean exists() {
        if (classForName() == null) {
            if (this.enableLogging) {
                DeviceLog.debug("ERROR: Could not find class %s", new Object[]{this._className});
            }
            return false;
        }
        if (!this._methodMapBuilt) {
            buildMethodMap();
        }
        if (this._methodMap.size() == getFunctionMap().size()) {
            return true;
        }
        return false;
    }
}
