package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.MessageOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface MonitorOrBuilder extends MessageOrBuilder {
    String getName();

    ByteString getNameBytes();

    Monitor.Record getRecords(int i);

    int getRecordsCount();

    List<Monitor.Record> getRecordsList();

    Monitor.RecordOrBuilder getRecordsOrBuilder(int i);

    List<? extends Monitor.RecordOrBuilder> getRecordsOrBuilderList();
}
