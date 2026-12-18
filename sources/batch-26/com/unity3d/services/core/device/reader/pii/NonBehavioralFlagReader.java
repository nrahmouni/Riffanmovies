package com.unity3d.services.core.device.reader.pii;

import com.unity3d.services.core.misc.IJsonStorageReader;
import wh.p;

/* JADX INFO: compiled from: NonBehavioralFlagReader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class NonBehavioralFlagReader {
    private final IJsonStorageReader jsonStorageReader;

    public NonBehavioralFlagReader(IJsonStorageReader iJsonStorageReader) {
        p.g(iJsonStorageReader, "jsonStorageReader");
        this.jsonStorageReader = iJsonStorageReader;
    }

    public NonBehavioralFlag getUserNonBehavioralFlag() {
        Object obj = this.jsonStorageReader.get("user.nonbehavioral.value");
        if (obj == null) {
            obj = this.jsonStorageReader.get("user.nonBehavioral.value");
        }
        return NonBehavioralFlag.Companion.fromString(String.valueOf(obj));
    }
}
