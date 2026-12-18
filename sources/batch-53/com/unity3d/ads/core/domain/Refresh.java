package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import gatewayprotocol.v1.AdDataRefreshResponseOuterClass;
import mh.c;

/* JADX INFO: compiled from: Refresh.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface Refresh {
    Object invoke(ByteString byteString, ByteString byteString2, c<? super AdDataRefreshResponseOuterClass.AdDataRefreshResponse> cVar);
}
