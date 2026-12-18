package com.ironsource.mediationsdk.logger;

import com.ironsource.ol;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public enum IronLog {
    API(IronSourceLogger.IronSourceTag.API),
    CALLBACK(IronSourceLogger.IronSourceTag.CALLBACK),
    ADAPTER_API(IronSourceLogger.IronSourceTag.ADAPTER_API),
    ADAPTER_CALLBACK(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK),
    NETWORK(IronSourceLogger.IronSourceTag.NETWORK),
    INTERNAL(IronSourceLogger.IronSourceTag.INTERNAL),
    NATIVE(IronSourceLogger.IronSourceTag.NATIVE),
    EVENT(IronSourceLogger.IronSourceTag.EVENT);

    public IronSourceLogger.IronSourceTag a;

    IronLog(IronSourceLogger.IronSourceTag ironSourceTag) {
        this.a = ironSourceTag;
    }

    public void error() {
        IronSourceLoggerManager.getLogger().a(this.a, new ol("", 3));
    }

    public void error(String str) {
        IronSourceLoggerManager.getLogger().a(this.a, new ol(str, 3));
    }

    public void general() {
        IronSourceLoggerManager.getLogger().a(this.a, new ol("", 4));
    }

    public void general(String str) {
        IronSourceLoggerManager.getLogger().a(this.a, new ol(str, 4));
    }

    public void info() {
        IronSourceLoggerManager.getLogger().a(this.a, new ol("", 1));
    }

    public void info(String str) {
        IronSourceLoggerManager.getLogger().a(this.a, new ol(str, 1));
    }

    public void verbose() {
        IronSourceLoggerManager.getLogger().a(this.a, new ol("", 0));
    }

    public void verbose(String str) {
        IronSourceLoggerManager.getLogger().a(this.a, new ol(str, 0));
    }

    public void warning() {
        IronSourceLoggerManager.getLogger().a(this.a, new ol("", 2));
    }

    public void warning(String str) {
        IronSourceLoggerManager.getLogger().a(this.a, new ol(str, 2));
    }
}
