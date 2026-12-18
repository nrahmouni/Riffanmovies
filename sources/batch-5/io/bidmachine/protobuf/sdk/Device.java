package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.AbstractMessageLite;
import com.explorestack.protobuf.AbstractParser;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.CodedInputStream;
import com.explorestack.protobuf.CodedOutputStream;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.ExtensionRegistryLite;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.LazyStringArrayList;
import com.explorestack.protobuf.LazyStringList;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.Parser;
import com.explorestack.protobuf.ProtocolStringList;
import com.explorestack.protobuf.SingleFieldBuilderV3;
import com.explorestack.protobuf.UnknownFieldSet;
import io.bidmachine.media3.exoplayer.upstream.CmcdConfiguration;
import io.bidmachine.protobuf.AdExtension;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Device extends GeneratedMessageV3 implements DeviceOrBuilder {
    public static final int ACCESS_FIELD_NUMBER = 19;
    public static final int AIRPLANE_FIELD_NUMBER = 12;
    public static final int APILEVEL_FIELD_NUMBER = 31;
    public static final int ATTS_FIELD_NUMBER = 22;
    public static final int AUDIOCONTEXT_FIELD_NUMBER = 24;
    public static final int BATTERYLEVEL_FIELD_NUMBER = 9;
    public static final int BATTERYSAVER_FIELD_NUMBER = 10;
    public static final int BM_IFV_FIELD_NUMBER = 2;
    public static final int CHARGING_FIELD_NUMBER = 7;
    public static final int CONNECTION_FIELD_NUMBER = 23;
    public static final int CPUNAME_FIELD_NUMBER = 25;
    public static final int CPUVENDOR_FIELD_NUMBER = 26;
    public static final int DARKMODE_FIELD_NUMBER = 11;
    public static final int DEVICENAME_FIELD_NUMBER = 14;
    public static final int DISKSPACE_FIELD_NUMBER = 4;
    public static final int DND_FIELD_NUMBER = 13;
    public static final int FREEMEM_FIELD_NUMBER = 30;
    public static final int GPUNAME_FIELD_NUMBER = 27;
    public static final int GPUVENDOR_FIELD_NUMBER = 28;
    public static final int HEADSETNAME_FIELD_NUMBER = 20;
    public static final int HEADSET_FIELD_NUMBER = 8;
    public static final int IFV_FIELD_NUMBER = 1;
    public static final int INPUTLANGUAGE_FIELD_NUMBER = 3;
    public static final int JAILBREAK_FIELD_NUMBER = 17;
    public static final int LASTBOOTUP_FIELD_NUMBER = 18;
    public static final int RINGMUTE_FIELD_NUMBER = 6;
    public static final int SCREENBRIGHT_FIELD_NUMBER = 16;
    public static final int TIMEZONE_FIELD_NUMBER = 29;
    public static final int TIME_FIELD_NUMBER = 15;
    public static final int TOTALDISK_FIELD_NUMBER = 5;
    public static final int TOTALMEM_FIELD_NUMBER = 21;
    private static final long serialVersionUID = 0;
    private volatile Object access_;
    private boolean airplane_;
    private int apilevel_;
    private int atts_;
    private com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext_;
    private float batterylevel_;
    private boolean batterysaver_;
    private volatile Object bmIfv_;
    private boolean charging_;
    private com.explorestack.protobuf.adcom.Context.Device.Connection connection_;
    private volatile Object cpuname_;
    private volatile Object cpuvendor_;
    private boolean darkmode_;
    private volatile Object devicename_;
    private long diskspace_;
    private boolean dnd_;
    private long freemem_;
    private volatile Object gpuname_;
    private volatile Object gpuvendor_;
    private boolean headset_;
    private volatile Object headsetname_;
    private volatile Object ifv_;
    private LazyStringList inputlanguage_;
    private boolean jailbreak_;
    private long lastbootup_;
    private byte memoizedIsInitialized;
    private boolean ringmute_;
    private float screenbright_;
    private long time_;
    private volatile Object timezone_;
    private long totaldisk_;
    private long totalmem_;
    private static final Device DEFAULT_INSTANCE = new Device();
    private static final Parser<Device> PARSER = new AbstractParser<Device>() { // from class: io.bidmachine.protobuf.sdk.Device.1
        /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
        public Device m2041parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new Device(codedInputStream, extensionRegistryLite);
        }
    };

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceOrBuilder {
        private Object access_;
        private boolean airplane_;
        private int apilevel_;
        private int atts_;
        private SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.AudioContext, com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder, com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder> audioContextBuilder_;
        private com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext_;
        private float batterylevel_;
        private boolean batterysaver_;
        private int bitField0_;
        private Object bmIfv_;
        private boolean charging_;
        private SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.Connection, com.explorestack.protobuf.adcom.Context.Device.Connection.Builder, com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder> connectionBuilder_;
        private com.explorestack.protobuf.adcom.Context.Device.Connection connection_;
        private Object cpuname_;
        private Object cpuvendor_;
        private boolean darkmode_;
        private Object devicename_;
        private long diskspace_;
        private boolean dnd_;
        private long freemem_;
        private Object gpuname_;
        private Object gpuvendor_;
        private boolean headset_;
        private Object headsetname_;
        private Object ifv_;
        private LazyStringList inputlanguage_;
        private boolean jailbreak_;
        private long lastbootup_;
        private boolean ringmute_;
        private float screenbright_;
        private long time_;
        private Object timezone_;
        private long totaldisk_;
        private long totalmem_;

        public Builder clearAirplane() {
            this.airplane_ = false;
            onChanged();
            return this;
        }

        public Builder clearApilevel() {
            this.apilevel_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAtts() {
            this.atts_ = 0;
            onChanged();
            return this;
        }

        public Builder clearBatterylevel() {
            this.batterylevel_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearBatterysaver() {
            this.batterysaver_ = false;
            onChanged();
            return this;
        }

        public Builder clearCharging() {
            this.charging_ = false;
            onChanged();
            return this;
        }

        public Builder clearDarkmode() {
            this.darkmode_ = false;
            onChanged();
            return this;
        }

        public Builder clearDnd() {
            this.dnd_ = false;
            onChanged();
            return this;
        }

        public Builder clearHeadset() {
            this.headset_ = false;
            onChanged();
            return this;
        }

        public Builder clearJailbreak() {
            this.jailbreak_ = false;
            onChanged();
            return this;
        }

        public Builder clearRingmute() {
            this.ringmute_ = false;
            onChanged();
            return this;
        }

        public Builder clearScreenbright() {
            this.screenbright_ = 0.0f;
            onChanged();
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        public Builder setAudioContext(com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext) {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.AudioContext, com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder, com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder> singleFieldBuilderV3 = this.audioContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                audioContext.getClass();
                this.audioContext_ = audioContext;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(audioContext);
            }
            return this;
        }

        public Builder setConnection(com.explorestack.protobuf.adcom.Context.Device.Connection connection) {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.Connection, com.explorestack.protobuf.adcom.Context.Device.Connection.Builder, com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder> singleFieldBuilderV3 = this.connectionBuilder_;
            if (singleFieldBuilderV3 == null) {
                connection.getClass();
                this.connection_ = connection;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(connection);
            }
            return this;
        }

        private void ensureInputlanguageIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.inputlanguage_ = new LazyStringArrayList(this.inputlanguage_);
                this.bitField0_ |= 1;
            }
        }

        private SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.AudioContext, com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder, com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder> getAudioContextFieldBuilder() {
            if (this.audioContextBuilder_ == null) {
                this.audioContextBuilder_ = new SingleFieldBuilderV3<>(getAudioContext(), getParentForChildren(), isClean());
                this.audioContext_ = null;
            }
            return this.audioContextBuilder_;
        }

        private SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.Connection, com.explorestack.protobuf.adcom.Context.Device.Connection.Builder, com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder> getConnectionFieldBuilder() {
            if (this.connectionBuilder_ == null) {
                this.connectionBuilder_ = new SingleFieldBuilderV3<>(getConnection(), getParentForChildren(), isClean());
                this.connection_ = null;
            }
            return this.connectionBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_Device_descriptor;
        }

        public Builder clearAudioContext() {
            if (this.audioContextBuilder_ == null) {
                this.audioContext_ = null;
                onChanged();
            } else {
                this.audioContext_ = null;
                this.audioContextBuilder_ = null;
            }
            return this;
        }

        public Builder clearConnection() {
            if (this.connectionBuilder_ == null) {
                this.connection_ = null;
                onChanged();
            } else {
                this.connection_ = null;
                this.connectionBuilder_ = null;
            }
            return this;
        }

        public Builder clearDiskspace() {
            this.diskspace_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearFreemem() {
            this.freemem_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearInputlanguage() {
            this.inputlanguage_ = LazyStringArrayList.EMPTY;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearLastbootup() {
            this.lastbootup_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearTime() {
            this.time_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearTotaldisk() {
            this.totaldisk_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearTotalmem() {
            this.totalmem_ = 0L;
            onChanged();
            return this;
        }

        public String getAccess() {
            Object obj = this.access_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.access_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getAccessBytes() {
            Object obj = this.access_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.access_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public boolean getAirplane() {
            return this.airplane_;
        }

        public int getApilevel() {
            return this.apilevel_;
        }

        public int getAtts() {
            return this.atts_;
        }

        public com.explorestack.protobuf.adcom.Context.Device.AudioContext getAudioContext() {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.AudioContext, com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder, com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder> singleFieldBuilderV3 = this.audioContextBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (com.explorestack.protobuf.adcom.Context.Device.AudioContext) singleFieldBuilderV3.getMessage();
            }
            com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext = this.audioContext_;
            return audioContext == null ? com.explorestack.protobuf.adcom.Context.Device.AudioContext.getDefaultInstance() : audioContext;
        }

        public com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder getAudioContextOrBuilder() {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.AudioContext, com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder, com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder> singleFieldBuilderV3 = this.audioContextBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext = this.audioContext_;
            return audioContext == null ? com.explorestack.protobuf.adcom.Context.Device.AudioContext.getDefaultInstance() : audioContext;
        }

        public float getBatterylevel() {
            return this.batterylevel_;
        }

        public boolean getBatterysaver() {
            return this.batterysaver_;
        }

        public String getBmIfv() {
            Object obj = this.bmIfv_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.bmIfv_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getBmIfvBytes() {
            Object obj = this.bmIfv_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.bmIfv_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public boolean getCharging() {
            return this.charging_;
        }

        public com.explorestack.protobuf.adcom.Context.Device.Connection getConnection() {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.Connection, com.explorestack.protobuf.adcom.Context.Device.Connection.Builder, com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder> singleFieldBuilderV3 = this.connectionBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (com.explorestack.protobuf.adcom.Context.Device.Connection) singleFieldBuilderV3.getMessage();
            }
            com.explorestack.protobuf.adcom.Context.Device.Connection connection = this.connection_;
            return connection == null ? com.explorestack.protobuf.adcom.Context.Device.Connection.getDefaultInstance() : connection;
        }

        public com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder getConnectionOrBuilder() {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.Connection, com.explorestack.protobuf.adcom.Context.Device.Connection.Builder, com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder> singleFieldBuilderV3 = this.connectionBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            com.explorestack.protobuf.adcom.Context.Device.Connection connection = this.connection_;
            return connection == null ? com.explorestack.protobuf.adcom.Context.Device.Connection.getDefaultInstance() : connection;
        }

        public String getCpuname() {
            Object obj = this.cpuname_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.cpuname_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getCpunameBytes() {
            Object obj = this.cpuname_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.cpuname_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getCpuvendor() {
            Object obj = this.cpuvendor_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.cpuvendor_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getCpuvendorBytes() {
            Object obj = this.cpuvendor_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.cpuvendor_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public boolean getDarkmode() {
            return this.darkmode_;
        }

        public Descriptors.Descriptor getDescriptorForType() {
            return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_Device_descriptor;
        }

        public String getDevicename() {
            Object obj = this.devicename_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.devicename_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getDevicenameBytes() {
            Object obj = this.devicename_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.devicename_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public long getDiskspace() {
            return this.diskspace_;
        }

        public boolean getDnd() {
            return this.dnd_;
        }

        public long getFreemem() {
            return this.freemem_;
        }

        public String getGpuname() {
            Object obj = this.gpuname_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.gpuname_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getGpunameBytes() {
            Object obj = this.gpuname_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.gpuname_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getGpuvendor() {
            Object obj = this.gpuvendor_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.gpuvendor_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getGpuvendorBytes() {
            Object obj = this.gpuvendor_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.gpuvendor_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public boolean getHeadset() {
            return this.headset_;
        }

        public String getHeadsetname() {
            Object obj = this.headsetname_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.headsetname_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getHeadsetnameBytes() {
            Object obj = this.headsetname_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.headsetname_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getIfv() {
            Object obj = this.ifv_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.ifv_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getIfvBytes() {
            Object obj = this.ifv_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.ifv_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getInputlanguage(int i) {
            return (String) this.inputlanguage_.get(i);
        }

        public ByteString getInputlanguageBytes(int i) {
            return this.inputlanguage_.getByteString(i);
        }

        public int getInputlanguageCount() {
            return this.inputlanguage_.size();
        }

        /* JADX INFO: renamed from: getInputlanguageList, reason: from bridge method before code generation */
        public ProtocolStringList m2065getInputlanguageList() {
            return this.inputlanguage_.getUnmodifiableView();
        }

        public boolean getJailbreak() {
            return this.jailbreak_;
        }

        public long getLastbootup() {
            return this.lastbootup_;
        }

        public boolean getRingmute() {
            return this.ringmute_;
        }

        public float getScreenbright() {
            return this.screenbright_;
        }

        public long getTime() {
            return this.time_;
        }

        public String getTimezone() {
            Object obj = this.timezone_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.timezone_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getTimezoneBytes() {
            Object obj = this.timezone_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.timezone_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public long getTotaldisk() {
            return this.totaldisk_;
        }

        public long getTotalmem() {
            return this.totalmem_;
        }

        public boolean hasAudioContext() {
            return (this.audioContextBuilder_ == null && this.audioContext_ == null) ? false : true;
        }

        public boolean hasConnection() {
            return (this.connectionBuilder_ == null && this.connection_ == null) ? false : true;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_Device_fieldAccessorTable.ensureFieldAccessorsInitialized(Device.class, Builder.class);
        }

        public Builder mergeAudioContext(com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext) {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.AudioContext, com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder, com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder> singleFieldBuilderV3 = this.audioContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext2 = this.audioContext_;
                if (audioContext2 != null) {
                    this.audioContext_ = com.explorestack.protobuf.adcom.Context.Device.AudioContext.newBuilder(audioContext2).mergeFrom(audioContext).buildPartial();
                } else {
                    this.audioContext_ = audioContext;
                }
                onChanged();
            } else {
                singleFieldBuilderV3.mergeFrom(audioContext);
            }
            return this;
        }

        public Builder mergeConnection(com.explorestack.protobuf.adcom.Context.Device.Connection connection) {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.Connection, com.explorestack.protobuf.adcom.Context.Device.Connection.Builder, com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder> singleFieldBuilderV3 = this.connectionBuilder_;
            if (singleFieldBuilderV3 == null) {
                com.explorestack.protobuf.adcom.Context.Device.Connection connection2 = this.connection_;
                if (connection2 != null) {
                    this.connection_ = com.explorestack.protobuf.adcom.Context.Device.Connection.newBuilder(connection2).mergeFrom(connection).buildPartial();
                } else {
                    this.connection_ = connection;
                }
                onChanged();
            } else {
                singleFieldBuilderV3.mergeFrom(connection);
            }
            return this;
        }

        public Builder setAirplane(boolean z) {
            this.airplane_ = z;
            onChanged();
            return this;
        }

        public Builder setApilevel(int i) {
            this.apilevel_ = i;
            onChanged();
            return this;
        }

        public Builder setAtts(int i) {
            this.atts_ = i;
            onChanged();
            return this;
        }

        public Builder setBatterylevel(float f) {
            this.batterylevel_ = f;
            onChanged();
            return this;
        }

        public Builder setBatterysaver(boolean z) {
            this.batterysaver_ = z;
            onChanged();
            return this;
        }

        public Builder setCharging(boolean z) {
            this.charging_ = z;
            onChanged();
            return this;
        }

        public Builder setDarkmode(boolean z) {
            this.darkmode_ = z;
            onChanged();
            return this;
        }

        public Builder setDiskspace(long j) {
            this.diskspace_ = j;
            onChanged();
            return this;
        }

        public Builder setDnd(boolean z) {
            this.dnd_ = z;
            onChanged();
            return this;
        }

        public Builder setFreemem(long j) {
            this.freemem_ = j;
            onChanged();
            return this;
        }

        public Builder setHeadset(boolean z) {
            this.headset_ = z;
            onChanged();
            return this;
        }

        public Builder setJailbreak(boolean z) {
            this.jailbreak_ = z;
            onChanged();
            return this;
        }

        public Builder setLastbootup(long j) {
            this.lastbootup_ = j;
            onChanged();
            return this;
        }

        public Builder setRingmute(boolean z) {
            this.ringmute_ = z;
            onChanged();
            return this;
        }

        public Builder setScreenbright(float f) {
            this.screenbright_ = f;
            onChanged();
            return this;
        }

        public Builder setTime(long j) {
            this.time_ = j;
            onChanged();
            return this;
        }

        public Builder setTotaldisk(long j) {
            this.totaldisk_ = j;
            onChanged();
            return this;
        }

        public Builder setTotalmem(long j) {
            this.totalmem_ = j;
            onChanged();
            return this;
        }

        private Builder() {
            this.ifv_ = "";
            this.bmIfv_ = "";
            this.inputlanguage_ = LazyStringArrayList.EMPTY;
            this.devicename_ = "";
            this.access_ = "";
            this.headsetname_ = "";
            this.cpuname_ = "";
            this.cpuvendor_ = "";
            this.gpuname_ = "";
            this.gpuvendor_ = "";
            this.timezone_ = "";
            maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        public Builder addAllInputlanguage(Iterable<String> iterable) {
            ensureInputlanguageIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.inputlanguage_);
            onChanged();
            return this;
        }

        public Builder addInputlanguage(String str) {
            str.getClass();
            ensureInputlanguageIsMutable();
            this.inputlanguage_.add(str);
            onChanged();
            return this;
        }

        public Builder addInputlanguageBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureInputlanguageIsMutable();
            this.inputlanguage_.add(byteString);
            onChanged();
            return this;
        }

        /* JADX INFO: renamed from: addRepeatedField, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2042addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        /* JADX INFO: renamed from: build, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Device m2044build() {
            Device deviceM2046buildPartial = m2046buildPartial();
            if (deviceM2046buildPartial.isInitialized()) {
                return deviceM2046buildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException(deviceM2046buildPartial);
        }

        /* JADX INFO: renamed from: buildPartial, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Device m2046buildPartial() {
            Device device = new Device(this);
            device.ifv_ = this.ifv_;
            device.bmIfv_ = this.bmIfv_;
            if ((this.bitField0_ & 1) != 0) {
                this.inputlanguage_ = this.inputlanguage_.getUnmodifiableView();
                this.bitField0_ &= -2;
            }
            device.inputlanguage_ = this.inputlanguage_;
            device.diskspace_ = this.diskspace_;
            device.totaldisk_ = this.totaldisk_;
            device.ringmute_ = this.ringmute_;
            device.charging_ = this.charging_;
            device.headset_ = this.headset_;
            device.batterylevel_ = this.batterylevel_;
            device.batterysaver_ = this.batterysaver_;
            device.darkmode_ = this.darkmode_;
            device.airplane_ = this.airplane_;
            device.dnd_ = this.dnd_;
            device.devicename_ = this.devicename_;
            device.time_ = this.time_;
            device.screenbright_ = this.screenbright_;
            device.jailbreak_ = this.jailbreak_;
            device.lastbootup_ = this.lastbootup_;
            device.access_ = this.access_;
            device.headsetname_ = this.headsetname_;
            device.totalmem_ = this.totalmem_;
            device.atts_ = this.atts_;
            device.cpuname_ = this.cpuname_;
            device.cpuvendor_ = this.cpuvendor_;
            device.gpuname_ = this.gpuname_;
            device.gpuvendor_ = this.gpuvendor_;
            device.timezone_ = this.timezone_;
            device.freemem_ = this.freemem_;
            device.apilevel_ = this.apilevel_;
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.Connection, com.explorestack.protobuf.adcom.Context.Device.Connection.Builder, com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder> singleFieldBuilderV3 = this.connectionBuilder_;
            if (singleFieldBuilderV3 == null) {
                device.connection_ = this.connection_;
            } else {
                device.connection_ = (com.explorestack.protobuf.adcom.Context.Device.Connection) singleFieldBuilderV3.build();
            }
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.AudioContext, com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder, com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder> singleFieldBuilderV4 = this.audioContextBuilder_;
            if (singleFieldBuilderV4 == null) {
                device.audioContext_ = this.audioContext_;
            } else {
                device.audioContext_ = (com.explorestack.protobuf.adcom.Context.Device.AudioContext) singleFieldBuilderV4.build();
            }
            onBuilt();
            return device;
        }

        public Builder clearAccess() {
            this.access_ = Device.getDefaultInstance().getAccess();
            onChanged();
            return this;
        }

        public Builder clearBmIfv() {
            this.bmIfv_ = Device.getDefaultInstance().getBmIfv();
            onChanged();
            return this;
        }

        public Builder clearCpuname() {
            this.cpuname_ = Device.getDefaultInstance().getCpuname();
            onChanged();
            return this;
        }

        public Builder clearCpuvendor() {
            this.cpuvendor_ = Device.getDefaultInstance().getCpuvendor();
            onChanged();
            return this;
        }

        public Builder clearDevicename() {
            this.devicename_ = Device.getDefaultInstance().getDevicename();
            onChanged();
            return this;
        }

        /* JADX INFO: renamed from: clearField, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2052clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        public Builder clearGpuname() {
            this.gpuname_ = Device.getDefaultInstance().getGpuname();
            onChanged();
            return this;
        }

        public Builder clearGpuvendor() {
            this.gpuvendor_ = Device.getDefaultInstance().getGpuvendor();
            onChanged();
            return this;
        }

        public Builder clearHeadsetname() {
            this.headsetname_ = Device.getDefaultInstance().getHeadsetname();
            onChanged();
            return this;
        }

        public Builder clearIfv() {
            this.ifv_ = Device.getDefaultInstance().getIfv();
            onChanged();
            return this;
        }

        public Builder clearTimezone() {
            this.timezone_ = Device.getDefaultInstance().getTimezone();
            onChanged();
            return this;
        }

        public com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder getAudioContextBuilder() {
            onChanged();
            return (com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder) getAudioContextFieldBuilder().getBuilder();
        }

        public com.explorestack.protobuf.adcom.Context.Device.Connection.Builder getConnectionBuilder() {
            onChanged();
            return (com.explorestack.protobuf.adcom.Context.Device.Connection.Builder) getConnectionFieldBuilder().getBuilder();
        }

        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Device m2063getDefaultInstanceForType() {
            return Device.getDefaultInstance();
        }

        public Builder setAccess(String str) {
            str.getClass();
            this.access_ = str;
            onChanged();
            return this;
        }

        public Builder setAccessBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.access_ = byteString;
            onChanged();
            return this;
        }

        public Builder setBmIfv(String str) {
            str.getClass();
            this.bmIfv_ = str;
            onChanged();
            return this;
        }

        public Builder setBmIfvBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.bmIfv_ = byteString;
            onChanged();
            return this;
        }

        public Builder setCpuname(String str) {
            str.getClass();
            this.cpuname_ = str;
            onChanged();
            return this;
        }

        public Builder setCpunameBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.cpuname_ = byteString;
            onChanged();
            return this;
        }

        public Builder setCpuvendor(String str) {
            str.getClass();
            this.cpuvendor_ = str;
            onChanged();
            return this;
        }

        public Builder setCpuvendorBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.cpuvendor_ = byteString;
            onChanged();
            return this;
        }

        public Builder setDevicename(String str) {
            str.getClass();
            this.devicename_ = str;
            onChanged();
            return this;
        }

        public Builder setDevicenameBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.devicename_ = byteString;
            onChanged();
            return this;
        }

        /* JADX INFO: renamed from: setField, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2075setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.setField(fieldDescriptor, obj);
        }

        public Builder setGpuname(String str) {
            str.getClass();
            this.gpuname_ = str;
            onChanged();
            return this;
        }

        public Builder setGpunameBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.gpuname_ = byteString;
            onChanged();
            return this;
        }

        public Builder setGpuvendor(String str) {
            str.getClass();
            this.gpuvendor_ = str;
            onChanged();
            return this;
        }

        public Builder setGpuvendorBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.gpuvendor_ = byteString;
            onChanged();
            return this;
        }

        public Builder setHeadsetname(String str) {
            str.getClass();
            this.headsetname_ = str;
            onChanged();
            return this;
        }

        public Builder setHeadsetnameBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.headsetname_ = byteString;
            onChanged();
            return this;
        }

        public Builder setIfv(String str) {
            str.getClass();
            this.ifv_ = str;
            onChanged();
            return this;
        }

        public Builder setIfvBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.ifv_ = byteString;
            onChanged();
            return this;
        }

        public Builder setInputlanguage(int i, String str) {
            str.getClass();
            ensureInputlanguageIsMutable();
            this.inputlanguage_.set(i, str);
            onChanged();
            return this;
        }

        /* JADX INFO: renamed from: setRepeatedField, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2077setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
            return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
        }

        public Builder setTimezone(String str) {
            str.getClass();
            this.timezone_ = str;
            onChanged();
            return this;
        }

        public Builder setTimezoneBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.timezone_ = byteString;
            onChanged();
            return this;
        }

        /* JADX INFO: renamed from: setUnknownFields, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final Builder m2079setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        /* JADX INFO: renamed from: clearOneof, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2055clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder) super.clearOneof(oneofDescriptor);
        }

        /* JADX INFO: renamed from: mergeUnknownFields, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final Builder m2073mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        /* JADX INFO: renamed from: clear, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2050clear() {
            super.clear();
            this.ifv_ = "";
            this.bmIfv_ = "";
            this.inputlanguage_ = LazyStringArrayList.EMPTY;
            this.bitField0_ &= -2;
            this.diskspace_ = 0L;
            this.totaldisk_ = 0L;
            this.ringmute_ = false;
            this.charging_ = false;
            this.headset_ = false;
            this.batterylevel_ = 0.0f;
            this.batterysaver_ = false;
            this.darkmode_ = false;
            this.airplane_ = false;
            this.dnd_ = false;
            this.devicename_ = "";
            this.time_ = 0L;
            this.screenbright_ = 0.0f;
            this.jailbreak_ = false;
            this.lastbootup_ = 0L;
            this.access_ = "";
            this.headsetname_ = "";
            this.totalmem_ = 0L;
            this.atts_ = 0;
            this.cpuname_ = "";
            this.cpuvendor_ = "";
            this.gpuname_ = "";
            this.gpuvendor_ = "";
            this.timezone_ = "";
            this.freemem_ = 0L;
            this.apilevel_ = 0;
            if (this.connectionBuilder_ == null) {
                this.connection_ = null;
            } else {
                this.connection_ = null;
                this.connectionBuilder_ = null;
            }
            if (this.audioContextBuilder_ == null) {
                this.audioContext_ = null;
            } else {
                this.audioContext_ = null;
                this.audioContextBuilder_ = null;
            }
            return this;
        }

        public Builder setAudioContext(com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder builder) {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.AudioContext, com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder, com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder> singleFieldBuilderV3 = this.audioContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.audioContext_ = builder.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            return this;
        }

        public Builder setConnection(com.explorestack.protobuf.adcom.Context.Device.Connection.Builder builder) {
            SingleFieldBuilderV3<com.explorestack.protobuf.adcom.Context.Device.Connection, com.explorestack.protobuf.adcom.Context.Device.Connection.Builder, com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder> singleFieldBuilderV3 = this.connectionBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.connection_ = builder.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            return this;
        }

        /* JADX INFO: renamed from: clone, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2062clone() {
            return (Builder) super.clone();
        }

        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2068mergeFrom(Message message) {
            if (message instanceof Device) {
                return mergeFrom((Device) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Device device) {
            if (device == Device.getDefaultInstance()) {
                return this;
            }
            if (!device.getIfv().isEmpty()) {
                this.ifv_ = device.ifv_;
                onChanged();
            }
            if (!device.getBmIfv().isEmpty()) {
                this.bmIfv_ = device.bmIfv_;
                onChanged();
            }
            if (!device.inputlanguage_.isEmpty()) {
                if (this.inputlanguage_.isEmpty()) {
                    this.inputlanguage_ = device.inputlanguage_;
                    this.bitField0_ &= -2;
                } else {
                    ensureInputlanguageIsMutable();
                    this.inputlanguage_.addAll(device.inputlanguage_);
                }
                onChanged();
            }
            if (device.getDiskspace() != 0) {
                setDiskspace(device.getDiskspace());
            }
            if (device.getTotaldisk() != 0) {
                setTotaldisk(device.getTotaldisk());
            }
            if (device.getRingmute()) {
                setRingmute(device.getRingmute());
            }
            if (device.getCharging()) {
                setCharging(device.getCharging());
            }
            if (device.getHeadset()) {
                setHeadset(device.getHeadset());
            }
            if (device.getBatterylevel() != 0.0f) {
                setBatterylevel(device.getBatterylevel());
            }
            if (device.getBatterysaver()) {
                setBatterysaver(device.getBatterysaver());
            }
            if (device.getDarkmode()) {
                setDarkmode(device.getDarkmode());
            }
            if (device.getAirplane()) {
                setAirplane(device.getAirplane());
            }
            if (device.getDnd()) {
                setDnd(device.getDnd());
            }
            if (!device.getDevicename().isEmpty()) {
                this.devicename_ = device.devicename_;
                onChanged();
            }
            if (device.getTime() != 0) {
                setTime(device.getTime());
            }
            if (device.getScreenbright() != 0.0f) {
                setScreenbright(device.getScreenbright());
            }
            if (device.getJailbreak()) {
                setJailbreak(device.getJailbreak());
            }
            if (device.getLastbootup() != 0) {
                setLastbootup(device.getLastbootup());
            }
            if (!device.getAccess().isEmpty()) {
                this.access_ = device.access_;
                onChanged();
            }
            if (!device.getHeadsetname().isEmpty()) {
                this.headsetname_ = device.headsetname_;
                onChanged();
            }
            if (device.getTotalmem() != 0) {
                setTotalmem(device.getTotalmem());
            }
            if (device.getAtts() != 0) {
                setAtts(device.getAtts());
            }
            if (!device.getCpuname().isEmpty()) {
                this.cpuname_ = device.cpuname_;
                onChanged();
            }
            if (!device.getCpuvendor().isEmpty()) {
                this.cpuvendor_ = device.cpuvendor_;
                onChanged();
            }
            if (!device.getGpuname().isEmpty()) {
                this.gpuname_ = device.gpuname_;
                onChanged();
            }
            if (!device.getGpuvendor().isEmpty()) {
                this.gpuvendor_ = device.gpuvendor_;
                onChanged();
            }
            if (!device.getTimezone().isEmpty()) {
                this.timezone_ = device.timezone_;
                onChanged();
            }
            if (device.getFreemem() != 0) {
                setFreemem(device.getFreemem());
            }
            if (device.getApilevel() != 0) {
                setApilevel(device.getApilevel());
            }
            if (device.hasConnection()) {
                mergeConnection(device.getConnection());
            }
            if (device.hasAudioContext()) {
                mergeAudioContext(device.getAudioContext());
            }
            m2073mergeUnknownFields(((GeneratedMessageV3) device).unknownFields);
            onChanged();
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.ifv_ = "";
            this.bmIfv_ = "";
            this.inputlanguage_ = LazyStringArrayList.EMPTY;
            this.devicename_ = "";
            this.access_ = "";
            this.headsetname_ = "";
            this.cpuname_ = "";
            this.cpuvendor_ = "";
            this.gpuname_ = "";
            this.gpuvendor_ = "";
            this.timezone_ = "";
            maybeForceBuilderInitialization();
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023 */
        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2069mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
            Throwable th;
            Device device = null;
            try {
                try {
                    Device device2 = (Device) Device.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (device2 != null) {
                        mergeFrom(device2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    Device device3 = (Device) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th2) {
                        th = th2;
                        device = device3;
                        if (device != null) {
                            mergeFrom(device);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (device != null) {
                    mergeFrom(device);
                }
                throw th;
            }
        }
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.m2039toBuilder();
    }

    public static Device parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Device) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Device parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Device) PARSER.parseFrom(byteBuffer);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Device)) {
            return super.equals(obj);
        }
        Device device = (Device) obj;
        if (!getIfv().equals(device.getIfv()) || !getBmIfv().equals(device.getBmIfv()) || !m2035getInputlanguageList().equals(device.m2035getInputlanguageList()) || getDiskspace() != device.getDiskspace() || getTotaldisk() != device.getTotaldisk() || getRingmute() != device.getRingmute() || getCharging() != device.getCharging() || getHeadset() != device.getHeadset() || Float.floatToIntBits(getBatterylevel()) != Float.floatToIntBits(device.getBatterylevel()) || getBatterysaver() != device.getBatterysaver() || getDarkmode() != device.getDarkmode() || getAirplane() != device.getAirplane() || getDnd() != device.getDnd() || !getDevicename().equals(device.getDevicename()) || getTime() != device.getTime() || Float.floatToIntBits(getScreenbright()) != Float.floatToIntBits(device.getScreenbright()) || getJailbreak() != device.getJailbreak() || getLastbootup() != device.getLastbootup() || !getAccess().equals(device.getAccess()) || !getHeadsetname().equals(device.getHeadsetname()) || getTotalmem() != device.getTotalmem() || getAtts() != device.getAtts() || !getCpuname().equals(device.getCpuname()) || !getCpuvendor().equals(device.getCpuvendor()) || !getGpuname().equals(device.getGpuname()) || !getGpuvendor().equals(device.getGpuvendor()) || !getTimezone().equals(device.getTimezone()) || getFreemem() != device.getFreemem() || getApilevel() != device.getApilevel() || hasConnection() != device.hasConnection()) {
            return false;
        }
        if ((!hasConnection() || getConnection().equals(device.getConnection())) && hasAudioContext() == device.hasAudioContext()) {
            return (!hasAudioContext() || getAudioContext().equals(device.getAudioContext())) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) device).unknownFields);
        }
        return false;
    }

    public static Device getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_Device_descriptor;
    }

    public static Builder newBuilder(Device device) {
        return DEFAULT_INSTANCE.m2039toBuilder().mergeFrom(device);
    }

    public static Device parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Device) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Parser<Device> parser() {
        return PARSER;
    }

    public String getAccess() {
        Object obj = this.access_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.access_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getAccessBytes() {
        Object obj = this.access_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.access_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public boolean getAirplane() {
        return this.airplane_;
    }

    public int getApilevel() {
        return this.apilevel_;
    }

    public int getAtts() {
        return this.atts_;
    }

    public com.explorestack.protobuf.adcom.Context.Device.AudioContext getAudioContext() {
        com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext = this.audioContext_;
        return audioContext == null ? com.explorestack.protobuf.adcom.Context.Device.AudioContext.getDefaultInstance() : audioContext;
    }

    public float getBatterylevel() {
        return this.batterylevel_;
    }

    public boolean getBatterysaver() {
        return this.batterysaver_;
    }

    public String getBmIfv() {
        Object obj = this.bmIfv_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.bmIfv_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getBmIfvBytes() {
        Object obj = this.bmIfv_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.bmIfv_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public boolean getCharging() {
        return this.charging_;
    }

    public com.explorestack.protobuf.adcom.Context.Device.Connection getConnection() {
        com.explorestack.protobuf.adcom.Context.Device.Connection connection = this.connection_;
        return connection == null ? com.explorestack.protobuf.adcom.Context.Device.Connection.getDefaultInstance() : connection;
    }

    public String getCpuname() {
        Object obj = this.cpuname_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.cpuname_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getCpunameBytes() {
        Object obj = this.cpuname_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.cpuname_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public String getCpuvendor() {
        Object obj = this.cpuvendor_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.cpuvendor_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getCpuvendorBytes() {
        Object obj = this.cpuvendor_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.cpuvendor_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public boolean getDarkmode() {
        return this.darkmode_;
    }

    public String getDevicename() {
        Object obj = this.devicename_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.devicename_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getDevicenameBytes() {
        Object obj = this.devicename_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.devicename_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public long getDiskspace() {
        return this.diskspace_;
    }

    public boolean getDnd() {
        return this.dnd_;
    }

    public long getFreemem() {
        return this.freemem_;
    }

    public String getGpuname() {
        Object obj = this.gpuname_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.gpuname_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getGpunameBytes() {
        Object obj = this.gpuname_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.gpuname_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public String getGpuvendor() {
        Object obj = this.gpuvendor_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.gpuvendor_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getGpuvendorBytes() {
        Object obj = this.gpuvendor_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.gpuvendor_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public boolean getHeadset() {
        return this.headset_;
    }

    public String getHeadsetname() {
        Object obj = this.headsetname_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.headsetname_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getHeadsetnameBytes() {
        Object obj = this.headsetname_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.headsetname_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public String getIfv() {
        Object obj = this.ifv_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.ifv_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getIfvBytes() {
        Object obj = this.ifv_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.ifv_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public String getInputlanguage(int i) {
        return (String) this.inputlanguage_.get(i);
    }

    public ByteString getInputlanguageBytes(int i) {
        return this.inputlanguage_.getByteString(i);
    }

    public int getInputlanguageCount() {
        return this.inputlanguage_.size();
    }

    /* JADX INFO: renamed from: getInputlanguageList, reason: from bridge method before code generation */
    public ProtocolStringList m2035getInputlanguageList() {
        return this.inputlanguage_;
    }

    public boolean getJailbreak() {
        return this.jailbreak_;
    }

    public long getLastbootup() {
        return this.lastbootup_;
    }

    public Parser<Device> getParserForType() {
        return PARSER;
    }

    public boolean getRingmute() {
        return this.ringmute_;
    }

    public float getScreenbright() {
        return this.screenbright_;
    }

    public int getSerializedSize() {
        int i = ((AbstractMessage) this).memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !getIfvBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.ifv_) + 0 : 0;
        if (!getBmIfvBytes().isEmpty()) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.bmIfv_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i2 = 0; i2 < this.inputlanguage_.size(); i2++) {
            iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.inputlanguage_.getRaw(i2));
        }
        int size = iComputeStringSize + iComputeStringSizeNoTag + (m2035getInputlanguageList().size() * 1);
        long j = this.diskspace_;
        if (j != 0) {
            size += CodedOutputStream.computeUInt64Size(4, j);
        }
        long j2 = this.totaldisk_;
        if (j2 != 0) {
            size += CodedOutputStream.computeUInt64Size(5, j2);
        }
        boolean z = this.ringmute_;
        if (z) {
            size += CodedOutputStream.computeBoolSize(6, z);
        }
        boolean z2 = this.charging_;
        if (z2) {
            size += CodedOutputStream.computeBoolSize(7, z2);
        }
        boolean z3 = this.headset_;
        if (z3) {
            size += CodedOutputStream.computeBoolSize(8, z3);
        }
        float f = this.batterylevel_;
        if (f != 0.0f) {
            size += CodedOutputStream.computeFloatSize(9, f);
        }
        boolean z4 = this.batterysaver_;
        if (z4) {
            size += CodedOutputStream.computeBoolSize(10, z4);
        }
        boolean z5 = this.darkmode_;
        if (z5) {
            size += CodedOutputStream.computeBoolSize(11, z5);
        }
        boolean z6 = this.airplane_;
        if (z6) {
            size += CodedOutputStream.computeBoolSize(12, z6);
        }
        boolean z7 = this.dnd_;
        if (z7) {
            size += CodedOutputStream.computeBoolSize(13, z7);
        }
        if (!getDevicenameBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(14, this.devicename_);
        }
        long j3 = this.time_;
        if (j3 != 0) {
            size += CodedOutputStream.computeUInt64Size(15, j3);
        }
        float f2 = this.screenbright_;
        if (f2 != 0.0f) {
            size += CodedOutputStream.computeFloatSize(16, f2);
        }
        boolean z8 = this.jailbreak_;
        if (z8) {
            size += CodedOutputStream.computeBoolSize(17, z8);
        }
        long j4 = this.lastbootup_;
        if (j4 != 0) {
            size += CodedOutputStream.computeUInt64Size(18, j4);
        }
        if (!getAccessBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(19, this.access_);
        }
        if (!getHeadsetnameBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(20, this.headsetname_);
        }
        long j5 = this.totalmem_;
        if (j5 != 0) {
            size += CodedOutputStream.computeUInt64Size(21, j5);
        }
        int i3 = this.atts_;
        if (i3 != 0) {
            size += CodedOutputStream.computeUInt32Size(22, i3);
        }
        if (this.connection_ != null) {
            size += CodedOutputStream.computeMessageSize(23, getConnection());
        }
        if (this.audioContext_ != null) {
            size += CodedOutputStream.computeMessageSize(24, getAudioContext());
        }
        if (!getCpunameBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(25, this.cpuname_);
        }
        if (!getCpuvendorBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(26, this.cpuvendor_);
        }
        if (!getGpunameBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(27, this.gpuname_);
        }
        if (!getGpuvendorBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(28, this.gpuvendor_);
        }
        if (!getTimezoneBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(29, this.timezone_);
        }
        long j6 = this.freemem_;
        if (j6 != 0) {
            size += CodedOutputStream.computeUInt64Size(30, j6);
        }
        int i4 = this.apilevel_;
        if (i4 != 0) {
            size += CodedOutputStream.computeUInt32Size(31, i4);
        }
        int serializedSize = size + ((GeneratedMessageV3) this).unknownFields.getSerializedSize();
        ((AbstractMessage) this).memoizedSize = serializedSize;
        return serializedSize;
    }

    public long getTime() {
        return this.time_;
    }

    public String getTimezone() {
        Object obj = this.timezone_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.timezone_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getTimezoneBytes() {
        Object obj = this.timezone_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.timezone_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public long getTotaldisk() {
        return this.totaldisk_;
    }

    public long getTotalmem() {
        return this.totalmem_;
    }

    public final UnknownFieldSet getUnknownFields() {
        return ((GeneratedMessageV3) this).unknownFields;
    }

    public boolean hasAudioContext() {
        return this.audioContext_ != null;
    }

    public boolean hasConnection() {
        return this.connection_ != null;
    }

    public int hashCode() {
        int i = ((AbstractMessageLite) this).memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIfv().hashCode()) * 37) + 2) * 53) + getBmIfv().hashCode();
        if (getInputlanguageCount() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + m2035getInputlanguageList().hashCode();
        }
        int iHashLong = (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 37) + 4) * 53) + Internal.hashLong(getDiskspace())) * 37) + 5) * 53) + Internal.hashLong(getTotaldisk())) * 37) + 6) * 53) + Internal.hashBoolean(getRingmute())) * 37) + 7) * 53) + Internal.hashBoolean(getCharging())) * 37) + 8) * 53) + Internal.hashBoolean(getHeadset())) * 37) + 9) * 53) + Float.floatToIntBits(getBatterylevel())) * 37) + 10) * 53) + Internal.hashBoolean(getBatterysaver())) * 37) + 11) * 53) + Internal.hashBoolean(getDarkmode())) * 37) + 12) * 53) + Internal.hashBoolean(getAirplane())) * 37) + 13) * 53) + Internal.hashBoolean(getDnd())) * 37) + 14) * 53) + getDevicename().hashCode()) * 37) + 15) * 53) + Internal.hashLong(getTime())) * 37) + 16) * 53) + Float.floatToIntBits(getScreenbright())) * 37) + 17) * 53) + Internal.hashBoolean(getJailbreak())) * 37) + 18) * 53) + Internal.hashLong(getLastbootup())) * 37) + 19) * 53) + getAccess().hashCode()) * 37) + 20) * 53) + getHeadsetname().hashCode()) * 37) + 21) * 53) + Internal.hashLong(getTotalmem())) * 37) + 22) * 53) + getAtts()) * 37) + 25) * 53) + getCpuname().hashCode()) * 37) + 26) * 53) + getCpuvendor().hashCode()) * 37) + 27) * 53) + getGpuname().hashCode()) * 37) + 28) * 53) + getGpuvendor().hashCode()) * 37) + 29) * 53) + getTimezone().hashCode()) * 37) + 30) * 53) + Internal.hashLong(getFreemem())) * 37) + 31) * 53) + getApilevel();
        if (hasConnection()) {
            iHashLong = (((iHashLong * 37) + 23) * 53) + getConnection().hashCode();
        }
        if (hasAudioContext()) {
            iHashLong = (((iHashLong * 37) + 24) * 53) + getAudioContext().hashCode();
        }
        int iHashCode2 = (iHashLong * 29) + ((GeneratedMessageV3) this).unknownFields.hashCode();
        ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_Device_fieldAccessorTable.ensureFieldAccessorsInitialized(Device.class, Builder.class);
    }

    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Device();
    }

    private Device(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Device parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Device) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Device parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Device) PARSER.parseFrom(byteString);
    }

    public com.explorestack.protobuf.adcom.Context.Device.AudioContextOrBuilder getAudioContextOrBuilder() {
        return getAudioContext();
    }

    public com.explorestack.protobuf.adcom.Context.Device.ConnectionOrBuilder getConnectionOrBuilder() {
        return getConnection();
    }

    /* JADX INFO: renamed from: getDefaultInstanceForType, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Device m2033getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: toBuilder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Builder m2039toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!getIfvBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.ifv_);
        }
        if (!getBmIfvBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.bmIfv_);
        }
        for (int i = 0; i < this.inputlanguage_.size(); i++) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.inputlanguage_.getRaw(i));
        }
        long j = this.diskspace_;
        if (j != 0) {
            codedOutputStream.writeUInt64(4, j);
        }
        long j2 = this.totaldisk_;
        if (j2 != 0) {
            codedOutputStream.writeUInt64(5, j2);
        }
        boolean z = this.ringmute_;
        if (z) {
            codedOutputStream.writeBool(6, z);
        }
        boolean z2 = this.charging_;
        if (z2) {
            codedOutputStream.writeBool(7, z2);
        }
        boolean z3 = this.headset_;
        if (z3) {
            codedOutputStream.writeBool(8, z3);
        }
        float f = this.batterylevel_;
        if (f != 0.0f) {
            codedOutputStream.writeFloat(9, f);
        }
        boolean z4 = this.batterysaver_;
        if (z4) {
            codedOutputStream.writeBool(10, z4);
        }
        boolean z5 = this.darkmode_;
        if (z5) {
            codedOutputStream.writeBool(11, z5);
        }
        boolean z6 = this.airplane_;
        if (z6) {
            codedOutputStream.writeBool(12, z6);
        }
        boolean z7 = this.dnd_;
        if (z7) {
            codedOutputStream.writeBool(13, z7);
        }
        if (!getDevicenameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 14, this.devicename_);
        }
        long j3 = this.time_;
        if (j3 != 0) {
            codedOutputStream.writeUInt64(15, j3);
        }
        float f2 = this.screenbright_;
        if (f2 != 0.0f) {
            codedOutputStream.writeFloat(16, f2);
        }
        boolean z8 = this.jailbreak_;
        if (z8) {
            codedOutputStream.writeBool(17, z8);
        }
        long j4 = this.lastbootup_;
        if (j4 != 0) {
            codedOutputStream.writeUInt64(18, j4);
        }
        if (!getAccessBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 19, this.access_);
        }
        if (!getHeadsetnameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 20, this.headsetname_);
        }
        long j5 = this.totalmem_;
        if (j5 != 0) {
            codedOutputStream.writeUInt64(21, j5);
        }
        int i2 = this.atts_;
        if (i2 != 0) {
            codedOutputStream.writeUInt32(22, i2);
        }
        if (this.connection_ != null) {
            codedOutputStream.writeMessage(23, getConnection());
        }
        if (this.audioContext_ != null) {
            codedOutputStream.writeMessage(24, getAudioContext());
        }
        if (!getCpunameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 25, this.cpuname_);
        }
        if (!getCpuvendorBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 26, this.cpuvendor_);
        }
        if (!getGpunameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 27, this.gpuname_);
        }
        if (!getGpuvendorBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 28, this.gpuvendor_);
        }
        if (!getTimezoneBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 29, this.timezone_);
        }
        long j6 = this.freemem_;
        if (j6 != 0) {
            codedOutputStream.writeUInt64(30, j6);
        }
        int i3 = this.apilevel_;
        if (i3 != 0) {
            codedOutputStream.writeUInt32(31, i3);
        }
        ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
    }

    public static Device parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Device) PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: newBuilderForType, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Builder m2036newBuilderForType() {
        return newBuilder();
    }

    private Device() {
        this.memoizedIsInitialized = (byte) -1;
        this.ifv_ = "";
        this.bmIfv_ = "";
        this.inputlanguage_ = LazyStringArrayList.EMPTY;
        this.devicename_ = "";
        this.access_ = "";
        this.headsetname_ = "";
        this.cpuname_ = "";
        this.cpuvendor_ = "";
        this.gpuname_ = "";
        this.gpuvendor_ = "";
        this.timezone_ = "";
    }

    public static Device parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Device) PARSER.parseFrom(bArr);
    }

    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static Device parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Device) PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static Device parseFrom(InputStream inputStream) throws IOException {
        return (Device) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Device parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Device) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Device parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Device) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Device parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Device) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    private Device(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int tag = codedInputStream.readTag();
                    switch (tag) {
                        case 0:
                            break;
                        case 10:
                            this.ifv_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 18:
                            this.bmIfv_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 26:
                            String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                            boolean z3 = (z2 ? 1 : 0) & true;
                            z2 = z2;
                            if (!z3) {
                                this.inputlanguage_ = new LazyStringArrayList();
                                z2 = (z2 ? 1 : 0) | true;
                            }
                            this.inputlanguage_.add(stringRequireUtf8);
                            continue;
                        case AdExtension.AD_FLEXIBLE_SIZE_FIELD_NUMBER /* 32 */:
                            this.diskspace_ = codedInputStream.readUInt64();
                            continue;
                        case 40:
                            this.totaldisk_ = codedInputStream.readUInt64();
                            continue;
                        case 48:
                            this.ringmute_ = codedInputStream.readBool();
                            continue;
                        case 56:
                            this.charging_ = codedInputStream.readBool();
                            continue;
                        case CmcdConfiguration.MAX_ID_LENGTH /* 64 */:
                            this.headset_ = codedInputStream.readBool();
                            continue;
                        case 77:
                            this.batterylevel_ = codedInputStream.readFloat();
                            continue;
                        case 80:
                            this.batterysaver_ = codedInputStream.readBool();
                            continue;
                        case 88:
                            this.darkmode_ = codedInputStream.readBool();
                            continue;
                        case 96:
                            this.airplane_ = codedInputStream.readBool();
                            continue;
                        case 104:
                            this.dnd_ = codedInputStream.readBool();
                            continue;
                        case 114:
                            this.devicename_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 120:
                            this.time_ = codedInputStream.readUInt64();
                            continue;
                        case 133:
                            this.screenbright_ = codedInputStream.readFloat();
                            continue;
                        case 136:
                            this.jailbreak_ = codedInputStream.readBool();
                            continue;
                        case 144:
                            this.lastbootup_ = codedInputStream.readUInt64();
                            continue;
                        case 154:
                            this.access_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 162:
                            this.headsetname_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 168:
                            this.totalmem_ = codedInputStream.readUInt64();
                            continue;
                        case 176:
                            this.atts_ = codedInputStream.readUInt32();
                            continue;
                        case 186:
                            com.explorestack.protobuf.adcom.Context.Device.Connection connection = this.connection_;
                            com.explorestack.protobuf.adcom.Context.Device.Connection.Builder builder = connection != null ? connection.toBuilder() : null;
                            com.explorestack.protobuf.adcom.Context.Device.Connection connection2 = (com.explorestack.protobuf.adcom.Context.Device.Connection) codedInputStream.readMessage(com.explorestack.protobuf.adcom.Context.Device.Connection.parser(), extensionRegistryLite);
                            this.connection_ = connection2;
                            if (builder != null) {
                                builder.mergeFrom(connection2);
                                this.connection_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 194:
                            com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext = this.audioContext_;
                            com.explorestack.protobuf.adcom.Context.Device.AudioContext.Builder builder2 = audioContext != null ? audioContext.toBuilder() : null;
                            com.explorestack.protobuf.adcom.Context.Device.AudioContext audioContext2 = (com.explorestack.protobuf.adcom.Context.Device.AudioContext) codedInputStream.readMessage(com.explorestack.protobuf.adcom.Context.Device.AudioContext.parser(), extensionRegistryLite);
                            this.audioContext_ = audioContext2;
                            if (builder2 != null) {
                                builder2.mergeFrom(audioContext2);
                                this.audioContext_ = builder2.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 202:
                            this.cpuname_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 210:
                            this.cpuvendor_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 218:
                            this.gpuname_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 226:
                            this.gpuvendor_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 234:
                            this.timezone_ = codedInputStream.readStringRequireUtf8();
                            continue;
                        case 240:
                            this.freemem_ = codedInputStream.readUInt64();
                            continue;
                        case 248:
                            this.apilevel_ = codedInputStream.readUInt32();
                            continue;
                        default:
                            if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                break;
                            }
                            break;
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((z2 ? 1 : 0) & true) {
                    this.inputlanguage_ = this.inputlanguage_.getUnmodifiableView();
                }
                ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((z2 ? 1 : 0) & true) {
            this.inputlanguage_ = this.inputlanguage_.getUnmodifiableView();
        }
        ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
        makeExtensionsImmutable();
    }
}
