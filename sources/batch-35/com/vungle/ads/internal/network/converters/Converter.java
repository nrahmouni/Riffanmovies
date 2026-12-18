package com.vungle.ads.internal.network.converters;

import java.io.IOException;

/* JADX INFO: compiled from: Converter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface Converter<In, Out> {
    Out convert(In in) throws IOException;
}
