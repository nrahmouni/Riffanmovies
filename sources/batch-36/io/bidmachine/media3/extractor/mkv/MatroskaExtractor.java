package io.bidmachine.media3.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import df.c;
import df.d;
import df.e;
import df.f;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.ColorInfo;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.LongArray;
import io.bidmachine.media3.common.util.ParsableByteArray;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.container.MdtaMetadataEntry;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.exoplayer.upstream.DefaultBandwidthMeter;
import io.bidmachine.media3.extractor.AacUtil;
import io.bidmachine.media3.extractor.AvcConfig;
import io.bidmachine.media3.extractor.ChunkIndex;
import io.bidmachine.media3.extractor.DolbyVisionConfig;
import io.bidmachine.media3.extractor.Extractor;
import io.bidmachine.media3.extractor.ExtractorInput;
import io.bidmachine.media3.extractor.ExtractorOutput;
import io.bidmachine.media3.extractor.ExtractorsFactory;
import io.bidmachine.media3.extractor.HevcConfig;
import io.bidmachine.media3.extractor.MpegAudioUtil;
import io.bidmachine.media3.extractor.PositionHolder;
import io.bidmachine.media3.extractor.SeekMap;
import io.bidmachine.media3.extractor.TrackOutput;
import io.bidmachine.media3.extractor.TrueHdSampleRechunker;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import io.bidmachine.media3.extractor.ts.MpeghUtil;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@UnstableApi
public class MatroskaExtractor implements Extractor {
    private static final int BLOCK_ADDITIONAL_ID_VP9_ITU_T_35 = 4;
    private static final int BLOCK_ADD_ID_TYPE_DVCC = 1685480259;
    private static final int BLOCK_ADD_ID_TYPE_DVVC = 1685485123;
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final String CODEC_ID_AAC = "A_AAC";
    private static final String CODEC_ID_AC3 = "A_AC3";
    private static final String CODEC_ID_ACM = "A_MS/ACM";
    private static final String CODEC_ID_ASS = "S_TEXT/ASS";
    private static final String CODEC_ID_AV1 = "V_AV1";
    private static final String CODEC_ID_DTS = "A_DTS";
    private static final String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
    private static final String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
    private static final String CODEC_ID_DVBSUB = "S_DVBSUB";
    private static final String CODEC_ID_E_AC3 = "A_EAC3";
    private static final String CODEC_ID_FLAC = "A_FLAC";
    private static final String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
    private static final String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
    private static final String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
    private static final String CODEC_ID_MP2 = "A_MPEG/L2";
    private static final String CODEC_ID_MP3 = "A_MPEG/L3";
    private static final String CODEC_ID_MPEG2 = "V_MPEG2";
    private static final String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
    private static final String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
    private static final String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
    private static final String CODEC_ID_OPUS = "A_OPUS";
    private static final String CODEC_ID_PCM_FLOAT = "A_PCM/FLOAT/IEEE";
    private static final String CODEC_ID_PCM_INT_BIG = "A_PCM/INT/BIG";
    private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final String CODEC_ID_THEORA = "V_THEORA";
    private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final String CODEC_ID_VORBIS = "A_VORBIS";
    private static final String CODEC_ID_VP8 = "V_VP8";
    private static final String CODEC_ID_VP9 = "V_VP9";
    private static final String CODEC_ID_VTT = "S_TEXT/WEBVTT";
    private static final String DOC_TYPE_MATROSKA = "matroska";
    private static final String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
    public static final int FLAG_EMIT_RAW_SUBTITLE_DATA = 2;
    private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
    private static final int FOURCC_COMPRESSION_H263 = 859189832;
    private static final int FOURCC_COMPRESSION_VC1 = 826496599;
    private static final int ID_AUDIO = 225;
    private static final int ID_AUDIO_BIT_DEPTH = 25188;
    private static final int ID_BLOCK = 161;
    private static final int ID_BLOCK_ADDITIONAL = 165;
    private static final int ID_BLOCK_ADDITIONS = 30113;
    private static final int ID_BLOCK_ADDITION_MAPPING = 16868;
    private static final int ID_BLOCK_ADD_ID = 238;
    private static final int ID_BLOCK_ADD_ID_EXTRA_DATA = 16877;
    private static final int ID_BLOCK_ADD_ID_TYPE = 16871;
    private static final int ID_BLOCK_DURATION = 155;
    private static final int ID_BLOCK_GROUP = 160;
    private static final int ID_BLOCK_MORE = 166;
    private static final int ID_CHANNELS = 159;
    private static final int ID_CLUSTER = 524531317;
    private static final int ID_CODEC_DELAY = 22186;
    private static final int ID_CODEC_ID = 134;
    private static final int ID_CODEC_PRIVATE = 25506;
    private static final int ID_COLOUR = 21936;
    private static final int ID_COLOUR_BITS_PER_CHANNEL = 21938;
    private static final int ID_COLOUR_PRIMARIES = 21947;
    private static final int ID_COLOUR_RANGE = 21945;
    private static final int ID_COLOUR_TRANSFER = 21946;
    private static final int ID_CONTENT_COMPRESSION = 20532;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM = 16980;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS = 16981;
    private static final int ID_CONTENT_ENCODING = 25152;
    private static final int ID_CONTENT_ENCODINGS = 28032;
    private static final int ID_CONTENT_ENCODING_ORDER = 20529;
    private static final int ID_CONTENT_ENCODING_SCOPE = 20530;
    private static final int ID_CONTENT_ENCRYPTION = 20533;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS = 18407;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE = 18408;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM = 18401;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID = 18402;
    private static final int ID_CUES = 475249515;
    private static final int ID_CUE_CLUSTER_POSITION = 241;
    private static final int ID_CUE_POINT = 187;
    private static final int ID_CUE_TIME = 179;
    private static final int ID_CUE_TRACK_POSITIONS = 183;
    private static final int ID_DEFAULT_DURATION = 2352003;
    private static final int ID_DISCARD_PADDING = 30114;
    private static final int ID_DISPLAY_HEIGHT = 21690;
    private static final int ID_DISPLAY_UNIT = 21682;
    private static final int ID_DISPLAY_WIDTH = 21680;
    private static final int ID_DOC_TYPE = 17026;
    private static final int ID_DOC_TYPE_READ_VERSION = 17029;
    private static final int ID_DURATION = 17545;
    private static final int ID_EBML = 440786851;
    private static final int ID_EBML_READ_VERSION = 17143;
    private static final int ID_FLAG_DEFAULT = 136;
    private static final int ID_FLAG_FORCED = 21930;
    private static final int ID_INFO = 357149030;
    private static final int ID_LANGUAGE = 2274716;
    private static final int ID_LUMNINANCE_MAX = 21977;
    private static final int ID_LUMNINANCE_MIN = 21978;
    private static final int ID_MASTERING_METADATA = 21968;
    private static final int ID_MAX_BLOCK_ADDITION_ID = 21998;
    private static final int ID_MAX_CLL = 21948;
    private static final int ID_MAX_FALL = 21949;
    private static final int ID_NAME = 21358;
    private static final int ID_PIXEL_HEIGHT = 186;
    private static final int ID_PIXEL_WIDTH = 176;
    private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
    private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
    private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
    private static final int ID_PROJECTION = 30320;
    private static final int ID_PROJECTION_POSE_PITCH = 30324;
    private static final int ID_PROJECTION_POSE_ROLL = 30325;
    private static final int ID_PROJECTION_POSE_YAW = 30323;
    private static final int ID_PROJECTION_PRIVATE = 30322;
    private static final int ID_PROJECTION_TYPE = 30321;
    private static final int ID_REFERENCE_BLOCK = 251;
    private static final int ID_SAMPLING_FREQUENCY = 181;
    private static final int ID_SEEK = 19899;
    private static final int ID_SEEK_HEAD = 290298740;
    private static final int ID_SEEK_ID = 21419;
    private static final int ID_SEEK_POSITION = 21420;
    private static final int ID_SEEK_PRE_ROLL = 22203;
    private static final int ID_SEGMENT = 408125543;
    private static final int ID_SEGMENT_INFO = 357149030;
    private static final int ID_SIMPLE_BLOCK = 163;
    private static final int ID_STEREO_MODE = 21432;
    private static final int ID_TIMECODE_SCALE = 2807729;
    private static final int ID_TIME_CODE = 231;
    private static final int ID_TRACKS = 374648427;
    private static final int ID_TRACK_ENTRY = 174;
    private static final int ID_TRACK_NUMBER = 215;
    private static final int ID_TRACK_TYPE = 131;
    private static final int ID_VIDEO = 224;
    private static final int ID_WHITE_POINT_CHROMATICITY_X = 21975;
    private static final int ID_WHITE_POINT_CHROMATICITY_Y = 21976;
    private static final int LACING_EBML = 3;
    private static final int LACING_FIXED_SIZE = 2;
    private static final int LACING_NONE = 0;
    private static final int LACING_XIPH = 1;
    private static final int OPUS_MAX_INPUT_SIZE = 5760;
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final String TAG = "MatroskaExtractor";
    private static final Map<String, Integer> TRACK_NAME_TO_ROTATION_DEGREES;
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final int VTT_PREFIX_END_TIMECODE_OFFSET = 25;
    private static final String VTT_TIMECODE_FORMAT = "%02d:%02d:%02d.%03d";
    private static final long VTT_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
    private int blockAdditionalId;
    private long blockDurationUs;
    private int blockFlags;
    private long blockGroupDiscardPaddingNs;
    private boolean blockHasReferenceBlock;
    private int blockSampleCount;
    private int blockSampleIndex;
    private int[] blockSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs;

    @Nullable
    private LongArray cueClusterPositions;

    @Nullable
    private LongArray cueTimesUs;
    private long cuesContentPosition;

    @Nullable
    private Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private final ParsableByteArray encryptionInitializationVector;
    private final ParsableByteArray encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private ExtractorOutput extractorOutput;
    private boolean haveOutputSample;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final boolean parseSubtitlesDuringExtraction;
    private final df.b reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final SubtitleParser.Factory subtitleParserFactory;
    private final ParsableByteArray subtitleSample;
    private final ParsableByteArray supplementalData;
    private long timecodeScale;
    private final SparseArray<Track> tracks;
    private final f varintReader;
    private final ParsableByteArray vorbisNumPageSamples;

    @Deprecated
    public static final ExtractorsFactory FACTORY = new c();
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] SSA_PREFIX = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] VTT_PREFIX = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    private static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public static final class Track {
        private static final int DEFAULT_MAX_CLL = 1000;
        private static final int DEFAULT_MAX_FALL = 200;
        private static final int DISPLAY_UNIT_PIXELS = 0;
        private static final int MAX_CHROMATICITY = 50000;
        private int blockAddIdType;
        public String codecId;
        public byte[] codecPrivate;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public byte[] dolbyVisionConfigBytes;
        public DrmInitData drmInitData;
        public boolean flagForced;
        public boolean hasContentEncryption;
        public int maxBlockAdditionId;
        public int nalUnitLengthFieldLength;
        public String name;
        public int number;
        public TrackOutput output;
        public byte[] sampleStrippedBytes;
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public int width = -1;
        public int height = -1;
        public int bitsPerChannel = -1;
        public int displayWidth = -1;
        public int displayHeight = -1;
        public int displayUnit = 0;
        public int projectionType = -1;
        public float projectionPoseYaw = 0.0f;
        public float projectionPosePitch = 0.0f;
        public float projectionPoseRoll = 0.0f;
        public byte[] projectionData = null;
        public int stereoMode = -1;
        public boolean hasColorInfo = false;
        public int colorSpace = -1;
        public int colorTransfer = -1;
        public int colorRange = -1;
        public int maxContentLuminance = DEFAULT_MAX_CLL;
        public int maxFrameAverageLuminance = DEFAULT_MAX_FALL;
        public float primaryRChromaticityX = -1.0f;
        public float primaryRChromaticityY = -1.0f;
        public float primaryGChromaticityX = -1.0f;
        public float primaryGChromaticityY = -1.0f;
        public float primaryBChromaticityX = -1.0f;
        public float primaryBChromaticityY = -1.0f;
        public float whitePointChromaticityX = -1.0f;
        public float whitePointChromaticityY = -1.0f;
        public float maxMasteringLuminance = -1.0f;
        public float minMasteringLuminance = -1.0f;
        public int channelCount = 1;
        public int audioBitDepth = -1;
        public int sampleRate = 8000;
        public long codecDelayNs = 0L;
        public long seekPreRollNs = 0L;
        public boolean flagDefault = true;
        private String language = "eng";

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:152:0x029c */
        /* JADX WARN: Code duplicated, block: B:206:0x041f */
        /* JADX WARN: Code duplicated, block: B:211:0x043a */
        /* JADX WARN: Code duplicated, block: B:212:0x043c */
        /* JADX WARN: Code duplicated, block: B:215:0x0449 */
        /* JADX WARN: Code duplicated, block: B:216:0x045b */
        /* JADX WARN: Code duplicated, block: B:218:0x0461 */
        /* JADX WARN: Code duplicated, block: B:220:0x0465 */
        /* JADX WARN: Code duplicated, block: B:222:0x046a */
        /* JADX WARN: Code duplicated, block: B:225:0x0472 */
        /* JADX WARN: Code duplicated, block: B:227:0x0477 */
        /* JADX WARN: Code duplicated, block: B:230:0x047e */
        /* JADX WARN: Code duplicated, block: B:235:0x048f */
        /* JADX WARN: Code duplicated, block: B:238:0x04c2 */
        /* JADX WARN: Code duplicated, block: B:243:0x04e2 */
        /* JADX WARN: Code duplicated, block: B:262:0x052e */
        /* JADX WARN: Code duplicated, block: B:264:0x0554 */
        /* JADX WARN: Code duplicated, block: B:266:0x055a */
        /* JADX WARN: Code duplicated, block: B:282:0x0587 */
        /* JADX WARN: Code duplicated, block: B:4:0x0017 */
        public void initializeOutput(ExtractorOutput extractorOutput, int i) throws ParserException {
            byte b;
            List<byte[]> listSingletonList;
            int pcmEncoding;
            List<byte[]> list;
            String str;
            int i2;
            int i3;
            String str2;
            int i5;
            int i6;
            Format.Builder builder;
            int i7;
            int iIntValue;
            float f;
            int i10;
            int i11;
            int i12;
            int i13;
            DolbyVisionConfig dolbyVisionConfig;
            String str3 = this.codecId;
            str3.hashCode();
            switch (str3) {
                case "V_MPEG4/ISO/AP":
                    b = 0;
                    break;
                case "V_MPEG4/ISO/SP":
                    b = 1;
                    break;
                case "A_MS/ACM":
                    b = 2;
                    break;
                case "A_TRUEHD":
                    b = 3;
                    break;
                case "A_VORBIS":
                    b = 4;
                    break;
                case "A_MPEG/L2":
                    b = 5;
                    break;
                case "A_MPEG/L3":
                    b = 6;
                    break;
                case "V_MS/VFW/FOURCC":
                    b = 7;
                    break;
                case "S_DVBSUB":
                    b = 8;
                    break;
                case "V_MPEG4/ISO/ASP":
                    b = 9;
                    break;
                case "V_MPEG4/ISO/AVC":
                    b = 10;
                    break;
                case "S_VOBSUB":
                    b = 11;
                    break;
                case "A_DTS/LOSSLESS":
                    b = 12;
                    break;
                case "A_AAC":
                    b = 13;
                    break;
                case "A_AC3":
                    b = 14;
                    break;
                case "A_DTS":
                    b = 15;
                    break;
                case "V_AV1":
                    b = 16;
                    break;
                case "V_VP8":
                    b = 17;
                    break;
                case "V_VP9":
                    b = 18;
                    break;
                case "S_HDMV/PGS":
                    b = 19;
                    break;
                case "V_THEORA":
                    b = 20;
                    break;
                case "A_DTS/EXPRESS":
                    b = 21;
                    break;
                case "A_PCM/FLOAT/IEEE":
                    b = 22;
                    break;
                case "A_PCM/INT/BIG":
                    b = 23;
                    break;
                case "A_PCM/INT/LIT":
                    b = 24;
                    break;
                case "S_TEXT/ASS":
                    b = 25;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b = 26;
                    break;
                case "S_TEXT/WEBVTT":
                    b = 27;
                    break;
                case "S_TEXT/UTF8":
                    b = 28;
                    break;
                case "V_MPEG2":
                    b = 29;
                    break;
                case "A_EAC3":
                    b = 30;
                    break;
                case "A_FLAC":
                    b = 31;
                    break;
                case "A_OPUS":
                    b = 32;
                    break;
                default:
                    b = -1;
                    break;
            }
            int i14 = MpegAudioUtil.MAX_FRAME_SIZE_BYTES;
            String str4 = "audio/raw";
            String str5 = null;
            switch (b) {
                case 0:
                case 1:
                case 9:
                    byte[] bArr = this.codecPrivate;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str4 = "video/mp4v-es";
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null && (dolbyVisionConfig = DolbyVisionConfig.parse(new ParsableByteArray(this.dolbyVisionConfigBytes))) != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i15 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i16 = i15 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    } else if (MimeTypes.isVideo(str2)) {
                        if (this.displayUnit == 0) {
                            i12 = this.displayWidth;
                            iIntValue = -1;
                            if (i12 == -1) {
                                i12 = this.width;
                            }
                            this.displayWidth = i12;
                            i13 = this.displayHeight;
                            if (i13 == -1) {
                                i13 = this.height;
                            }
                            this.displayHeight = i13;
                        } else {
                            iIntValue = -1;
                        }
                        f = -1.0f;
                        i10 = this.displayWidth;
                        if (i10 != iIntValue && (i11 = this.displayHeight) != iIntValue) {
                            f = (this.height * i10) / (this.width * i11);
                        }
                        ColorInfo colorInfoBuild = this.hasColorInfo ? new ColorInfo.Builder().setColorSpace(this.colorSpace).setColorRange(this.colorRange).setColorTransfer(this.colorTransfer).setHdrStaticInfo(getHdrStaticInfo()).setLumaBitdepth(this.bitsPerChannel).setChromaBitdepth(this.bitsPerChannel).build() : null;
                        if (this.name != null && MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.containsKey(this.name)) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0 || Float.compare(this.projectionPoseYaw, 0.0f) != 0 || Float.compare(this.projectionPosePitch, 0.0f) != 0) {
                            i5 = iIntValue;
                        } else if (Float.compare(this.projectionPoseRoll, 0.0f) != 0) {
                            if (Float.compare(this.projectionPoseRoll, 90.0f) == 0) {
                                i5 = 90;
                            } else if (Float.compare(this.projectionPoseRoll, -180.0f) == 0 || Float.compare(this.projectionPoseRoll, 180.0f) == 0) {
                                i5 = 180;
                            } else if (Float.compare(this.projectionPoseRoll, -90.0f) == 0) {
                                i5 = 270;
                            } else {
                                i5 = iIntValue;
                            }
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                        i7 = 2;
                    } else {
                        if ("application/x-subrip".equals(str2) && !"text/x-ssa".equals(str2) && !"text/vtt".equals(str2) && !"application/vobsub".equals(str2) && !"application/pgs".equals(str2) && !"application/dvbsubs".equals(str2)) {
                            throw ParserException.createForMalformedContainer("Unexpected MIME type.", null);
                        }
                        i7 = 3;
                    }
                    if (this.name != null && !MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.containsKey(this.name)) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i16).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack;
                    trackOutputTrack.format(formatBuild);
                    return;
                case 2:
                    if (parseMsAcmCodecPrivate(new ParsableByteArray(getCodecPrivate(this.codecId)))) {
                        pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                        if (pcmEncoding == 0) {
                            Log.w(MatroskaExtractor.TAG, "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                        } else {
                            i2 = pcmEncoding;
                            listSingletonList = null;
                            str5 = null;
                        }
                        i3 = -1;
                        if (this.dolbyVisionConfigBytes != null) {
                            str5 = dolbyVisionConfig.codecs;
                            str4 = "video/dolby-vision";
                        }
                        str2 = str4;
                        i5 = 0;
                        int i17 = (this.flagDefault ? 1 : 0) | 0;
                        if (this.flagForced) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i18 = i17 | i6;
                        builder = new Format.Builder();
                        if (MimeTypes.isAudio(str2)) {
                            if (MimeTypes.isVideo(str2)) {
                                if (this.displayUnit == 0) {
                                    i12 = this.displayWidth;
                                    iIntValue = -1;
                                    if (i12 == -1) {
                                        i12 = this.width;
                                    }
                                    this.displayWidth = i12;
                                    i13 = this.displayHeight;
                                    if (i13 == -1) {
                                        i13 = this.height;
                                    }
                                    this.displayHeight = i13;
                                } else {
                                    iIntValue = -1;
                                }
                                f = -1.0f;
                                i10 = this.displayWidth;
                                if (i10 != iIntValue) {
                                    f = (this.height * i10) / (this.width * i11);
                                }
                                if (this.hasColorInfo) {
                                }
                                if (this.name != null) {
                                    iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                                }
                                if (this.projectionType == 0) {
                                    i5 = iIntValue;
                                } else {
                                    i5 = iIntValue;
                                }
                                builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                                i7 = 2;
                            } else {
                                if ("application/x-subrip".equals(str2)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                            i7 = 1;
                        }
                        if (this.name != null) {
                            builder.setLabel(this.name);
                        }
                        Format formatBuild2 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i18).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                        TrackOutput trackOutputTrack2 = extractorOutput.track(this.number, i7);
                        this.output = trackOutputTrack2;
                        trackOutputTrack2.format(formatBuild2);
                        return;
                    }
                    Log.w(MatroskaExtractor.TAG, "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str5 = null;
                    str4 = "audio/x-unknown";
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i19 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i110 = i19 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild3 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i110).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack3 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack3;
                    trackOutputTrack3.format(formatBuild3);
                    return;
                case 3:
                    this.trueHdSampleRechunker = new TrueHdSampleRechunker();
                    str4 = "audio/true-hd";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i111 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i112 = i111 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild4 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i112).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack4 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack4;
                    trackOutputTrack4.format(formatBuild4);
                    return;
                case 4:
                    i14 = MatroskaExtractor.VORBIS_MAX_INPUT_SIZE;
                    listSingletonList = parseVorbisCodecPrivate(getCodecPrivate(this.codecId));
                    str4 = "audio/vorbis";
                    i3 = i14;
                    i2 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i113 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i114 = i113 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild5 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i114).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack5 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack5;
                    trackOutputTrack5.format(formatBuild5);
                    return;
                case 5:
                    str4 = "audio/mpeg-L2";
                    listSingletonList = null;
                    i3 = i14;
                    i2 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i115 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i116 = i115 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild6 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i116).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack6 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack6;
                    trackOutputTrack6.format(formatBuild6);
                    return;
                case 6:
                    str4 = "audio/mpeg";
                    listSingletonList = null;
                    i3 = i14;
                    i2 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i117 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i118 = i117 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild7 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i118).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack7 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack7;
                    trackOutputTrack7.format(formatBuild7);
                    return;
                case 7:
                    Pair<String, List<byte[]>> fourCcPrivate = parseFourCcPrivate(new ParsableByteArray(getCodecPrivate(this.codecId)));
                    str4 = (String) fourCcPrivate.first;
                    listSingletonList = (List) fourCcPrivate.second;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i119 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1110 = i119 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild8 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1110).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack8 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack8;
                    trackOutputTrack8.format(formatBuild8);
                    return;
                case 8:
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(getCodecPrivate(this.codecId), 0, bArr2, 0, 4);
                    listSingletonList = ImmutableList.of((Object) bArr2);
                    str4 = "application/dvbsubs";
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1111 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1112 = i1111 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild9 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1112).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack9 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack9;
                    trackOutputTrack9.format(formatBuild9);
                    return;
                case 10:
                    AvcConfig avcConfig = AvcConfig.parse(new ParsableByteArray(getCodecPrivate(this.codecId)));
                    list = avcConfig.initializationData;
                    this.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                    str = avcConfig.codecs;
                    str4 = "video/avc";
                    i2 = -1;
                    i3 = -1;
                    List<byte[]> list2 = list;
                    str5 = str;
                    listSingletonList = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1113 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1114 = i1113 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild10 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1114).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack10 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack10;
                    trackOutputTrack10.format(formatBuild10);
                    return;
                case 11:
                    listSingletonList = ImmutableList.of((Object) getCodecPrivate(this.codecId));
                    str5 = null;
                    str4 = "application/vobsub";
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1115 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1116 = i1115 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild11 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1116).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack11 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack11;
                    trackOutputTrack11.format(formatBuild11);
                    return;
                case 12:
                    str4 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1117 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1118 = i1117 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild12 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1118).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack12 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack12;
                    trackOutputTrack12.format(formatBuild12);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(getCodecPrivate(this.codecId));
                    AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(this.codecPrivate);
                    this.sampleRate = audioSpecificConfig.sampleRateHz;
                    this.channelCount = audioSpecificConfig.channelCount;
                    str5 = audioSpecificConfig.codecs;
                    str4 = "audio/mp4a-latm";
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1119 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11110 = i1119 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild13 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i11110).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack13 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack13;
                    trackOutputTrack13.format(formatBuild13);
                    return;
                case 14:
                    str4 = "audio/ac3";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i11111 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11112 = i11111 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild14 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i11112).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack14 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack14;
                    trackOutputTrack14.format(formatBuild14);
                    return;
                case 15:
                case 21:
                    str4 = "audio/vnd.dts";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i11113 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11114 = i11113 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild15 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i11114).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack15 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack15;
                    trackOutputTrack15.format(formatBuild15);
                    return;
                case 16:
                    str4 = "video/av01";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i11115 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11116 = i11115 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild16 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i11116).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack16 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack16;
                    trackOutputTrack16.format(formatBuild16);
                    return;
                case 17:
                    str4 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i11117 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11118 = i11117 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild17 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i11118).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack17 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack17;
                    trackOutputTrack17.format(formatBuild17);
                    return;
                case 18:
                    str4 = "video/x-vnd.on2.vp9";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i11119 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i111110 = i11119 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild18 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i111110).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack18 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack18;
                    trackOutputTrack18.format(formatBuild18);
                    return;
                case 19:
                    str4 = "application/pgs";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i111111 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i111112 = i111111 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild19 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i111112).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack19 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack19;
                    trackOutputTrack19.format(formatBuild19);
                    return;
                case 20:
                    str4 = "video/x-unknown";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i111113 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i111114 = i111113 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild110 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i111114).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack110 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack110;
                    trackOutputTrack110.format(formatBuild110);
                    return;
                case MpeghUtil.MhasPacketHeader.PACTYP_LOUDNESS /* 22 */:
                    if (this.audioBitDepth == 32) {
                        listSingletonList = null;
                        str5 = null;
                        i2 = 4;
                    } else {
                        Log.w(MatroskaExtractor.TAG, "Unsupported floating point PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str5 = null;
                        str4 = "audio/x-unknown";
                        i2 = -1;
                    }
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i111115 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i111116 = i111115 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild111 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i111116).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack111 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack111;
                    trackOutputTrack111.format(formatBuild111);
                    return;
                case MdtaMetadataEntry.TYPE_INDICATOR_FLOAT32 /* 23 */:
                    int i20 = this.audioBitDepth;
                    if (i20 == 8) {
                        listSingletonList = null;
                        str5 = null;
                        i2 = 3;
                    } else {
                        if (i20 == 16) {
                            pcmEncoding = 268435456;
                        } else if (i20 == 24) {
                            pcmEncoding = 1342177280;
                        } else if (i20 == 32) {
                            pcmEncoding = 1610612736;
                        } else {
                            Log.w(MatroskaExtractor.TAG, "Unsupported big endian PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                            listSingletonList = null;
                            str5 = null;
                            str4 = "audio/x-unknown";
                            i2 = -1;
                        }
                        i2 = pcmEncoding;
                        listSingletonList = null;
                        str5 = null;
                    }
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i111117 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i111118 = i111117 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild112 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i111118).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack112 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack112;
                    trackOutputTrack112.format(formatBuild112);
                    return;
                case 24:
                    pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                    if (pcmEncoding == 0) {
                        Log.w(MatroskaExtractor.TAG, "Unsupported little endian PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str5 = null;
                        str4 = "audio/x-unknown";
                        i2 = -1;
                    } else {
                        i2 = pcmEncoding;
                        listSingletonList = null;
                        str5 = null;
                    }
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i111119 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1111110 = i111119 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild113 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1111110).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack113 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack113;
                    trackOutputTrack113.format(formatBuild113);
                    return;
                case MatroskaExtractor.VTT_PREFIX_END_TIMECODE_OFFSET /* 25 */:
                    listSingletonList = ImmutableList.of((Object) MatroskaExtractor.SSA_DIALOGUE_FORMAT, (Object) getCodecPrivate(this.codecId));
                    str5 = null;
                    str4 = "text/x-ssa";
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1111111 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1111112 = i1111111 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild114 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1111112).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack114 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack114;
                    trackOutputTrack114.format(formatBuild114);
                    return;
                case 26:
                    HevcConfig hevcConfig = HevcConfig.parse(new ParsableByteArray(getCodecPrivate(this.codecId)));
                    list = hevcConfig.initializationData;
                    this.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    str = hevcConfig.codecs;
                    str4 = "video/hevc";
                    i2 = -1;
                    i3 = -1;
                    List<byte[]> list3 = list;
                    str5 = str;
                    listSingletonList = list3;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1111113 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1111114 = i1111113 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild115 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1111114).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack115 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack115;
                    trackOutputTrack115.format(formatBuild115);
                    return;
                case 27:
                    listSingletonList = null;
                    str5 = null;
                    str4 = "text/vtt";
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1111115 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1111116 = i1111115 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild116 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1111116).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack116 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack116;
                    trackOutputTrack116.format(formatBuild116);
                    return;
                case 28:
                    str4 = "application/x-subrip";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1111117 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1111118 = i1111117 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild117 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i1111118).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack117 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack117;
                    trackOutputTrack117.format(formatBuild117);
                    return;
                case 29:
                    str4 = "video/mpeg2";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i1111119 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11111110 = i1111119 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild118 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i11111110).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack118 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack118;
                    trackOutputTrack118.format(formatBuild118);
                    return;
                case 30:
                    str4 = "audio/eac3";
                    listSingletonList = null;
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i11111111 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11111112 = i11111111 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild119 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i11111112).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack119 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack119;
                    trackOutputTrack119.format(formatBuild119);
                    return;
                case 31:
                    listSingletonList = Collections.singletonList(getCodecPrivate(this.codecId));
                    str4 = "audio/flac";
                    str5 = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i11111113 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11111114 = i11111113 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild1110 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i11111114).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack1110 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack1110;
                    trackOutputTrack1110.format(formatBuild1110);
                    return;
                case 32:
                    i14 = MatroskaExtractor.OPUS_MAX_INPUT_SIZE;
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(getCodecPrivate(this.codecId));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.codecDelayNs).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.seekPreRollNs).array());
                    str4 = "audio/opus";
                    i3 = i14;
                    i2 = -1;
                    if (this.dolbyVisionConfigBytes != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    i5 = 0;
                    int i11111115 = (this.flagDefault ? 1 : 0) | 0;
                    if (this.flagForced) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11111116 = i11111115 | i6;
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str2)) {
                        if (MimeTypes.isVideo(str2)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            f = -1.0f;
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f = (this.height * i10) / (this.width * i11);
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i7 = 2;
                        } else {
                            if ("application/x-subrip".equals(str2)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i2);
                        i7 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild1111 = builder.setId(i).setSampleMimeType(str2).setMaxInputSize(i3).setLanguage(this.language).setSelectionFlags(i11111116).setInitializationData(listSingletonList).setCodecs(str5).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack1111 = extractorOutput.track(this.number, i7);
                    this.output = trackOutputTrack1111;
                    trackOutputTrack1111.format(formatBuild1111);
                    return;
                default:
                    throw ParserException.createForMalformedContainer("Unrecognized codec identifier.", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void assertOutputInitialized() {
            Assertions.checkNotNull(this.output);
        }

        private byte[] getCodecPrivate(String str) throws ParserException {
            byte[] bArr = this.codecPrivate;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.createForMalformedContainer("Missing CodecPrivate for codec " + str, null);
        }

        @Nullable
        private byte[] getHdrStaticInfo() {
            if (this.primaryRChromaticityX == -1.0f || this.primaryRChromaticityY == -1.0f || this.primaryGChromaticityX == -1.0f || this.primaryGChromaticityY == -1.0f || this.primaryBChromaticityX == -1.0f || this.primaryBChromaticityY == -1.0f || this.whitePointChromaticityX == -1.0f || this.whitePointChromaticityY == -1.0f || this.maxMasteringLuminance == -1.0f || this.minMasteringLuminance == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[MatroskaExtractor.VTT_PREFIX_END_TIMECODE_OFFSET];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.primaryRChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryRChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryGChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryGChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryBChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryBChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.whitePointChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.whitePointChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.maxMasteringLuminance + 0.5f));
            byteBufferOrder.putShort((short) (this.minMasteringLuminance + 0.5f));
            byteBufferOrder.putShort((short) this.maxContentLuminance);
            byteBufferOrder.putShort((short) this.maxFrameAverageLuminance);
            return bArr;
        }

        private static Pair<String, List<byte[]>> parseFourCcPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.skipBytes(16);
                long littleEndianUnsignedInt = parsableByteArray.readLittleEndianUnsignedInt();
                if (littleEndianUnsignedInt == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (littleEndianUnsignedInt == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (littleEndianUnsignedInt != 826496599) {
                    Log.w(MatroskaExtractor.TAG, "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] data = parsableByteArray.getData();
                for (int position = parsableByteArray.getPosition() + 20; position < data.length - 4; position++) {
                    if (data[position] == 0 && data[position + 1] == 0 && data[position + 2] == 1 && data[position + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(data, position, data.length)));
                    }
                }
                throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
            }
        }

        private static List<byte[]> parseVorbisCodecPrivate(byte[] bArr) throws ParserException {
            int i;
            int i2;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i3 = 0;
                int i5 = 1;
                while (true) {
                    i = bArr[i5];
                    if ((i & 255) != 255) {
                        break;
                    }
                    i3 += 255;
                    i5++;
                }
                int i6 = i5 + 1;
                int i7 = i3 + (i & 255);
                int i10 = 0;
                while (true) {
                    i2 = bArr[i6];
                    if ((i2 & 255) != 255) {
                        break;
                    }
                    i10 += 255;
                    i6++;
                }
                int i11 = i6 + 1;
                int i12 = i10 + (i2 & 255);
                if (bArr[i11] != 1) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i7];
                System.arraycopy(bArr, i11, bArr2, 0, i7);
                int i13 = i11 + i7;
                if (bArr[i13] != 3) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i14 = i13 + i12;
                if (bArr[i14] != 5) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i14];
                System.arraycopy(bArr, i14, bArr3, 0, bArr.length - i14);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean samplesHaveSupplementalData(boolean z) {
            if (MatroskaExtractor.CODEC_ID_OPUS.equals(this.codecId)) {
                return z;
            }
            return this.maxBlockAdditionId > 0;
        }

        public void outputPendingSampleMetadata() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.outputPendingSampleMetadata(this.output, this.cryptoData);
            }
        }

        public void reset() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.reset();
            }
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int littleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort == 1) {
                    return true;
                }
                if (littleEndianUnsignedShort != MatroskaExtractor.WAVE_FORMAT_EXTENSIBLE) {
                    return false;
                }
                parsableByteArray.setPosition(24);
                if (parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getMostSignificantBits() && parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getLeastSignificantBits()) {
                    return true;
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
            }
        }
    }

    public final class b implements EbmlProcessor {
        private b() {
        }

        public void binaryElement(int i, int i2, ExtractorInput extractorInput) throws IOException {
            MatroskaExtractor.this.binaryElement(i, i2, extractorInput);
        }

        public void endMasterElement(int i) throws ParserException {
            MatroskaExtractor.this.endMasterElement(i);
        }

        public void floatElement(int i, double d) throws ParserException {
            MatroskaExtractor.this.floatElement(i, d);
        }

        public int getElementType(int i) {
            return MatroskaExtractor.this.getElementType(i);
        }

        public void integerElement(int i, long j2) throws ParserException {
            MatroskaExtractor.this.integerElement(i, j2);
        }

        public boolean isLevel1Element(int i) {
            return MatroskaExtractor.this.isLevel1Element(i);
        }

        public void startMasterElement(int i, long j2, long j4) throws ParserException {
            MatroskaExtractor.this.startMasterElement(i, j2, j4);
        }

        public void stringElement(int i, String str) throws ParserException {
            MatroskaExtractor.this.stringElement(i, str);
        }
    }

    @Deprecated
    public MatroskaExtractor() {
        this(new df.a(), 2, SubtitleParser.Factory.UNSUPPORTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] lambda$newFactory$0(SubtitleParser.Factory factory) {
        return new Extractor[]{new MatroskaExtractor(factory)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] lambda$static$1() {
        return new Extractor[]{new MatroskaExtractor(SubtitleParser.Factory.UNSUPPORTED, 2)};
    }

    private void resetWriteSampleData() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = (byte) 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset(0);
    }

    private int writeSampleData(ExtractorInput extractorInput, Track track, int i, boolean z) throws IOException {
        int i2;
        if (CODEC_ID_SUBRIP.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, i);
            return finishWriteSampleData();
        }
        if (CODEC_ID_ASS.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SSA_PREFIX, i);
            return finishWriteSampleData();
        }
        if (CODEC_ID_VTT.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, VTT_PREFIX, i);
            return finishWriteSampleData();
        }
        TrackOutput trackOutput = track.output;
        if (!this.sampleEncodingHandled) {
            if (track.hasContentEncryption) {
                this.blockFlags &= -1073741825;
                if (!this.sampleSignalByteRead) {
                    extractorInput.readFully(this.scratch.getData(), 0, 1);
                    this.sampleBytesRead++;
                    if ((this.scratch.getData()[0] & 128) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.sampleSignalByte = this.scratch.getData()[0];
                    this.sampleSignalByteRead = true;
                }
                byte b2 = this.sampleSignalByte;
                if ((b2 & 1) == 1) {
                    boolean z2 = (b2 & 2) == 2;
                    this.blockFlags |= 1073741824;
                    if (!this.sampleInitializationVectorRead) {
                        extractorInput.readFully(this.encryptionInitializationVector.getData(), 0, 8);
                        this.sampleBytesRead += 8;
                        this.sampleInitializationVectorRead = true;
                        this.scratch.getData()[0] = (byte) ((z2 ? 128 : 0) | 8);
                        this.scratch.setPosition(0);
                        trackOutput.sampleData(this.scratch, 1, 1);
                        this.sampleBytesWritten++;
                        this.encryptionInitializationVector.setPosition(0);
                        trackOutput.sampleData(this.encryptionInitializationVector, 8, 1);
                        this.sampleBytesWritten += 8;
                    }
                    if (z2) {
                        if (!this.samplePartitionCountRead) {
                            extractorInput.readFully(this.scratch.getData(), 0, 1);
                            this.sampleBytesRead++;
                            this.scratch.setPosition(0);
                            this.samplePartitionCount = this.scratch.readUnsignedByte();
                            this.samplePartitionCountRead = true;
                        }
                        int i3 = this.samplePartitionCount * 4;
                        this.scratch.reset(i3);
                        extractorInput.readFully(this.scratch.getData(), 0, i3);
                        this.sampleBytesRead += i3;
                        short s = (short) ((this.samplePartitionCount / 2) + 1);
                        int i5 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i5) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i5);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s);
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            i2 = this.samplePartitionCount;
                            if (i6 >= i2) {
                                break;
                            }
                            int unsignedIntToInt = this.scratch.readUnsignedIntToInt();
                            if (i6 % 2 == 0) {
                                this.encryptionSubsampleDataBuffer.putShort((short) (unsignedIntToInt - i7));
                            } else {
                                this.encryptionSubsampleDataBuffer.putInt(unsignedIntToInt - i7);
                            }
                            i6++;
                            i7 = unsignedIntToInt;
                        }
                        int i10 = (i - this.sampleBytesRead) - i7;
                        if (i2 % 2 == 1) {
                            this.encryptionSubsampleDataBuffer.putInt(i10);
                        } else {
                            this.encryptionSubsampleDataBuffer.putShort((short) i10);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), i5);
                        trackOutput.sampleData(this.encryptionSubsampleData, i5, 1);
                        this.sampleBytesWritten += i5;
                    }
                }
            } else {
                byte[] bArr = track.sampleStrippedBytes;
                if (bArr != null) {
                    this.sampleStrippedBytes.reset(bArr, bArr.length);
                }
            }
            if (track.samplesHaveSupplementalData(z)) {
                this.blockFlags |= 268435456;
                this.supplementalData.reset(0);
                int iLimit = (this.sampleStrippedBytes.limit() + i) - this.sampleBytesRead;
                this.scratch.reset(4);
                this.scratch.getData()[0] = (byte) ((iLimit >> 24) & 255);
                this.scratch.getData()[1] = (byte) ((iLimit >> 16) & 255);
                this.scratch.getData()[2] = (byte) ((iLimit >> 8) & 255);
                this.scratch.getData()[3] = (byte) (iLimit & 255);
                trackOutput.sampleData(this.scratch, 4, 2);
                this.sampleBytesWritten += 4;
            }
            this.sampleEncodingHandled = true;
        }
        int iLimit2 = i + this.sampleStrippedBytes.limit();
        if (!CODEC_ID_H264.equals(track.codecId) && !CODEC_ID_H265.equals(track.codecId)) {
            if (track.trueHdSampleRechunker != null) {
                Assertions.checkState(this.sampleStrippedBytes.limit() == 0);
                track.trueHdSampleRechunker.startSample(extractorInput);
            }
            while (true) {
                int i11 = this.sampleBytesRead;
                if (i11 >= iLimit2) {
                    break;
                }
                int iWriteToOutput = writeToOutput(extractorInput, trackOutput, iLimit2 - i11);
                this.sampleBytesRead += iWriteToOutput;
                this.sampleBytesWritten += iWriteToOutput;
            }
        } else {
            byte[] data = this.nalLength.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i12 = track.nalUnitLengthFieldLength;
            int i13 = 4 - i12;
            while (this.sampleBytesRead < iLimit2) {
                int i14 = this.sampleCurrentNalBytesRemaining;
                if (i14 == 0) {
                    writeToTarget(extractorInput, data, i13, i12);
                    this.sampleBytesRead += i12;
                    this.nalLength.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, 4);
                    this.sampleBytesWritten += 4;
                } else {
                    int iWriteToOutput2 = writeToOutput(extractorInput, trackOutput, i14);
                    this.sampleBytesRead += iWriteToOutput2;
                    this.sampleBytesWritten += iWriteToOutput2;
                    this.sampleCurrentNalBytesRemaining -= iWriteToOutput2;
                }
            }
        }
        if (CODEC_ID_VORBIS.equals(track.codecId)) {
            this.vorbisNumPageSamples.setPosition(0);
            trackOutput.sampleData(this.vorbisNumPageSamples, 4);
            this.sampleBytesWritten += 4;
        }
        return finishWriteSampleData();
    }

    private void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] bArr, int i) throws IOException {
        int length = bArr.length + i;
        if (this.subtitleSample.capacity() < length) {
            this.subtitleSample.reset(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, this.subtitleSample.getData(), 0, bArr.length);
        }
        extractorInput.readFully(this.subtitleSample.getData(), bArr.length, i);
        this.subtitleSample.setPosition(0);
        this.subtitleSample.setLimit(length);
    }

    @CallSuper
    public int getElementType(int i) {
        switch (i) {
            case ID_TRACK_TYPE /* 131 */:
            case ID_FLAG_DEFAULT /* 136 */:
            case ID_BLOCK_DURATION /* 155 */:
            case ID_CHANNELS /* 159 */:
            case ID_PIXEL_WIDTH /* 176 */:
            case ID_CUE_TIME /* 179 */:
            case ID_PIXEL_HEIGHT /* 186 */:
            case ID_TRACK_NUMBER /* 215 */:
            case ID_TIME_CODE /* 231 */:
            case ID_BLOCK_ADD_ID /* 238 */:
            case ID_CUE_CLUSTER_POSITION /* 241 */:
            case ID_REFERENCE_BLOCK /* 251 */:
            case ID_BLOCK_ADD_ID_TYPE /* 16871 */:
            case ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
            case ID_DOC_TYPE_READ_VERSION /* 17029 */:
            case ID_EBML_READ_VERSION /* 17143 */:
            case ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
            case ID_CONTENT_ENCODING_ORDER /* 20529 */:
            case ID_CONTENT_ENCODING_SCOPE /* 20530 */:
            case ID_SEEK_POSITION /* 21420 */:
            case ID_STEREO_MODE /* 21432 */:
            case ID_DISPLAY_WIDTH /* 21680 */:
            case ID_DISPLAY_UNIT /* 21682 */:
            case ID_DISPLAY_HEIGHT /* 21690 */:
            case ID_FLAG_FORCED /* 21930 */:
            case ID_COLOUR_BITS_PER_CHANNEL /* 21938 */:
            case ID_COLOUR_RANGE /* 21945 */:
            case ID_COLOUR_TRANSFER /* 21946 */:
            case ID_COLOUR_PRIMARIES /* 21947 */:
            case ID_MAX_CLL /* 21948 */:
            case ID_MAX_FALL /* 21949 */:
            case ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
            case ID_CODEC_DELAY /* 22186 */:
            case ID_SEEK_PRE_ROLL /* 22203 */:
            case ID_AUDIO_BIT_DEPTH /* 25188 */:
            case ID_DISCARD_PADDING /* 30114 */:
            case ID_PROJECTION_TYPE /* 30321 */:
            case ID_DEFAULT_DURATION /* 2352003 */:
            case ID_TIMECODE_SCALE /* 2807729 */:
                return 2;
            case ID_CODEC_ID /* 134 */:
            case ID_DOC_TYPE /* 17026 */:
            case ID_NAME /* 21358 */:
            case ID_LANGUAGE /* 2274716 */:
                return 3;
            case ID_BLOCK_GROUP /* 160 */:
            case ID_BLOCK_MORE /* 166 */:
            case ID_TRACK_ENTRY /* 174 */:
            case ID_CUE_TRACK_POSITIONS /* 183 */:
            case ID_CUE_POINT /* 187 */:
            case 224:
            case ID_AUDIO /* 225 */:
            case ID_BLOCK_ADDITION_MAPPING /* 16868 */:
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS /* 18407 */:
            case ID_SEEK /* 19899 */:
            case ID_CONTENT_COMPRESSION /* 20532 */:
            case ID_CONTENT_ENCRYPTION /* 20533 */:
            case ID_COLOUR /* 21936 */:
            case ID_MASTERING_METADATA /* 21968 */:
            case ID_CONTENT_ENCODING /* 25152 */:
            case ID_CONTENT_ENCODINGS /* 28032 */:
            case ID_BLOCK_ADDITIONS /* 30113 */:
            case ID_PROJECTION /* 30320 */:
            case ID_SEEK_HEAD /* 290298740 */:
            case 357149030:
            case ID_TRACKS /* 374648427 */:
            case ID_SEGMENT /* 408125543 */:
            case ID_EBML /* 440786851 */:
            case ID_CUES /* 475249515 */:
            case ID_CLUSTER /* 524531317 */:
                return 1;
            case ID_BLOCK /* 161 */:
            case ID_SIMPLE_BLOCK /* 163 */:
            case ID_BLOCK_ADDITIONAL /* 165 */:
            case ID_BLOCK_ADD_ID_EXTRA_DATA /* 16877 */:
            case ID_CONTENT_COMPRESSION_SETTINGS /* 16981 */:
            case ID_CONTENT_ENCRYPTION_KEY_ID /* 18402 */:
            case ID_SEEK_ID /* 21419 */:
            case ID_CODEC_PRIVATE /* 25506 */:
            case ID_PROJECTION_PRIVATE /* 30322 */:
                return 4;
            case ID_SAMPLING_FREQUENCY /* 181 */:
            case ID_DURATION /* 17545 */:
            case ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
            case ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
            case ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
            case ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
            case ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
            case ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
            case ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
            case ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
            case ID_LUMNINANCE_MAX /* 21977 */:
            case ID_LUMNINANCE_MIN /* 21978 */:
            case ID_PROJECTION_POSE_YAW /* 30323 */:
            case ID_PROJECTION_POSE_PITCH /* 30324 */:
            case ID_PROJECTION_POSE_ROLL /* 30325 */:
                return 5;
            default:
                return 0;
        }
    }

    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    public /* bridge */ /* synthetic */ Extractor getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    public void handleBlockAdditionalData(Track track, int i, ExtractorInput extractorInput, int i2) throws IOException {
        if (i != 4 || !CODEC_ID_VP9.equals(track.codecId)) {
            extractorInput.skipFully(i2);
        } else {
            this.supplementalData.reset(i2);
            extractorInput.readFully(this.supplementalData.getData(), 0, i2);
        }
    }

    @CallSuper
    public boolean isLevel1Element(int i) {
        return i == 357149030 || i == ID_CLUSTER || i == ID_CUES || i == ID_TRACKS;
    }

    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        this.haveOutputSample = false;
        boolean z = true;
        while (z && !this.haveOutputSample) {
            z = this.reader.read(extractorInput);
            if (z && maybeSeekForCues(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.tracks.size(); i++) {
            Track trackValueAt = this.tracks.valueAt(i);
            trackValueAt.assertOutputInitialized();
            trackValueAt.outputPendingSampleMetadata();
        }
        return -1;
    }

    public final void release() {
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        TRACK_NAME_TO_ROTATION_DEGREES = Collections.unmodifiableMap(map);
    }

    @Deprecated
    public MatroskaExtractor(int i) {
        this(new df.a(), i | 2, SubtitleParser.Factory.UNSUPPORTED);
    }

    private void assertInCues(int i) throws ParserException {
        if (this.cueTimesUs == null || this.cueClusterPositions == null) {
            throw ParserException.createForMalformedContainer("Element " + i + " must be in a Cues", null);
        }
    }

    private void assertInTrackEntry(int i) throws ParserException {
        if (this.currentTrack != null) {
            return;
        }
        throw ParserException.createForMalformedContainer("Element " + i + " must be in a TrackEntry", null);
    }

    private void assertInitialized() {
        Assertions.checkStateNotNull(this.extractorOutput);
    }

    private SeekMap buildSeekMap(@Nullable LongArray longArray, @Nullable LongArray longArray2) {
        int i;
        if (this.segmentContentPosition == -1 || this.durationUs == -9223372036854775807L || longArray == null || longArray.size() == 0 || longArray2 == null || longArray2.size() != longArray.size()) {
            return new SeekMap.Unseekable(this.durationUs);
        }
        int size = longArray.size();
        int[] iArrCopyOf = new int[size];
        long[] jArrCopyOf = new long[size];
        long[] jArrCopyOf2 = new long[size];
        long[] jArrCopyOf3 = new long[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            jArrCopyOf3[i3] = longArray.get(i3);
            jArrCopyOf[i3] = this.segmentContentPosition + longArray2.get(i3);
        }
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            int i5 = i2 + 1;
            iArrCopyOf[i2] = (int) (jArrCopyOf[i5] - jArrCopyOf[i2]);
            jArrCopyOf2[i2] = jArrCopyOf3[i5] - jArrCopyOf3[i2];
            i2 = i5;
        }
        iArrCopyOf[i] = (int) ((this.segmentContentPosition + this.segmentContentSize) - jArrCopyOf[i]);
        long j2 = this.durationUs - jArrCopyOf3[i];
        jArrCopyOf2[i] = j2;
        if (j2 <= 0) {
            Log.w(TAG, "Discarding last cue point with unexpected duration: " + j2);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i);
        }
        return new ChunkIndex(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void commitSampleToOutput(Track track, long j2, int i, int i2, int i3) {
        TrueHdSampleRechunker trueHdSampleRechunker = track.trueHdSampleRechunker;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.sampleMetadata(track.output, j2, i, i2, i3, track.cryptoData);
        } else {
            if (CODEC_ID_SUBRIP.equals(track.codecId) || CODEC_ID_ASS.equals(track.codecId) || CODEC_ID_VTT.equals(track.codecId)) {
                if (this.blockSampleCount > 1) {
                    Log.w(TAG, "Skipping subtitle sample in laced block.");
                } else {
                    long j4 = this.blockDurationUs;
                    if (j4 == -9223372036854775807L) {
                        Log.w(TAG, "Skipping subtitle sample with no duration.");
                    } else {
                        setSubtitleEndTime(track.codecId, j4, this.subtitleSample.getData());
                        for (int position = this.subtitleSample.getPosition(); position < this.subtitleSample.limit(); position++) {
                            if (this.subtitleSample.getData()[position] == 0) {
                                this.subtitleSample.setLimit(position);
                                break;
                            }
                        }
                        TrackOutput trackOutput = track.output;
                        ParsableByteArray parsableByteArray = this.subtitleSample;
                        trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
                        i2 += this.subtitleSample.limit();
                    }
                }
            }
            if ((268435456 & i) != 0) {
                if (this.blockSampleCount > 1) {
                    this.supplementalData.reset(0);
                } else {
                    int iLimit = this.supplementalData.limit();
                    track.output.sampleData(this.supplementalData, iLimit, 2);
                    i2 += iLimit;
                }
            }
            track.output.sampleMetadata(j2, i, i2, i3, track.cryptoData);
        }
        this.haveOutputSample = true;
    }

    private static int[] ensureArrayCapacity(@Nullable int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    private int finishWriteSampleData() {
        int i = this.sampleBytesWritten;
        resetWriteSampleData();
        return i;
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder, long j2) {
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = j2;
            positionHolder.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap) {
            long j4 = this.seekPositionAfterBuildingCues;
            if (j4 != -1) {
                positionHolder.position = j4;
                this.seekPositionAfterBuildingCues = -1L;
                return true;
            }
        }
        return false;
    }

    public static ExtractorsFactory newFactory(SubtitleParser.Factory factory) {
        return new d(factory);
    }

    private void readScratch(ExtractorInput extractorInput, int i) throws IOException {
        if (this.scratch.limit() >= i) {
            return;
        }
        if (this.scratch.capacity() < i) {
            ParsableByteArray parsableByteArray = this.scratch;
            parsableByteArray.ensureCapacity(Math.max(parsableByteArray.capacity() * 2, i));
        }
        extractorInput.readFully(this.scratch.getData(), this.scratch.limit(), i - this.scratch.limit());
        this.scratch.setLimit(i);
    }

    private long scaleTimecodeToUs(long j2) throws ParserException {
        long j4 = this.timecodeScale;
        if (j4 != -9223372036854775807L) {
            return Util.scaleLargeTimestamp(j2, j4, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private int writeToOutput(ExtractorInput extractorInput, TrackOutput trackOutput, int i) throws IOException {
        int iBytesLeft = this.sampleStrippedBytes.bytesLeft();
        if (iBytesLeft <= 0) {
            return trackOutput.sampleData(extractorInput, i, false);
        }
        int iMin = Math.min(i, iBytesLeft);
        trackOutput.sampleData(this.sampleStrippedBytes, iMin);
        return iMin;
    }

    private void writeToTarget(ExtractorInput extractorInput, byte[] bArr, int i, int i2) throws IOException {
        int iMin = Math.min(i2, this.sampleStrippedBytes.bytesLeft());
        extractorInput.readFully(bArr, i + iMin, i2 - iMin);
        if (iMin > 0) {
            this.sampleStrippedBytes.readBytes(bArr, i, iMin);
        }
    }

    /* JADX WARN: Code duplicated, block: B:98:0x028e */
    @CallSuper
    public void binaryElement(int i, int i2, ExtractorInput extractorInput) throws IOException {
        Track track;
        int i3;
        Track track2;
        long j2;
        long j4;
        int i5;
        int i6;
        int i7;
        int i10;
        int i11 = 0;
        int i12 = 1;
        if (i != ID_BLOCK && i != ID_SIMPLE_BLOCK) {
            if (i == ID_BLOCK_ADDITIONAL) {
                if (this.blockState != 2) {
                    return;
                }
                handleBlockAdditionalData(this.tracks.get(this.blockTrackNumber), this.blockAdditionalId, extractorInput, i2);
                return;
            }
            if (i == ID_BLOCK_ADD_ID_EXTRA_DATA) {
                handleBlockAddIDExtraData(getCurrentTrack(i), extractorInput, i2);
                return;
            }
            if (i == ID_CONTENT_COMPRESSION_SETTINGS) {
                assertInTrackEntry(i);
                byte[] bArr = new byte[i2];
                this.currentTrack.sampleStrippedBytes = bArr;
                extractorInput.readFully(bArr, 0, i2);
                return;
            }
            if (i == ID_CONTENT_ENCRYPTION_KEY_ID) {
                byte[] bArr2 = new byte[i2];
                extractorInput.readFully(bArr2, 0, i2);
                getCurrentTrack(i).cryptoData = new TrackOutput.CryptoData(1, bArr2, 0, 0);
                return;
            }
            if (i == ID_SEEK_ID) {
                Arrays.fill(this.seekEntryIdBytes.getData(), (byte) 0);
                extractorInput.readFully(this.seekEntryIdBytes.getData(), 4 - i2, i2);
                this.seekEntryIdBytes.setPosition(0);
                this.seekEntryId = (int) this.seekEntryIdBytes.readUnsignedInt();
                return;
            }
            if (i == ID_CODEC_PRIVATE) {
                assertInTrackEntry(i);
                byte[] bArr3 = new byte[i2];
                this.currentTrack.codecPrivate = bArr3;
                extractorInput.readFully(bArr3, 0, i2);
                return;
            }
            if (i != ID_PROJECTION_PRIVATE) {
                throw ParserException.createForMalformedContainer("Unexpected id: " + i, null);
            }
            assertInTrackEntry(i);
            byte[] bArr4 = new byte[i2];
            this.currentTrack.projectionData = bArr4;
            extractorInput.readFully(bArr4, 0, i2);
            return;
        }
        if (this.blockState == 0) {
            this.blockTrackNumber = (int) this.varintReader.readUnsignedVarint(extractorInput, false, true, 8);
            this.blockTrackNumberLength = this.varintReader.getLastLength();
            this.blockDurationUs = -9223372036854775807L;
            this.blockState = 1;
            this.scratch.reset(0);
        }
        Track track3 = this.tracks.get(this.blockTrackNumber);
        if (track3 == null) {
            extractorInput.skipFully(i2 - this.blockTrackNumberLength);
            this.blockState = 0;
            return;
        }
        track3.assertOutputInitialized();
        if (this.blockState == 1) {
            readScratch(extractorInput, 3);
            int i13 = (this.scratch.getData()[2] & 6) >> 1;
            byte b2 = 255;
            if (i13 == 0) {
                this.blockSampleCount = 1;
                int[] iArrEnsureArrayCapacity = ensureArrayCapacity(this.blockSampleSizes, 1);
                this.blockSampleSizes = iArrEnsureArrayCapacity;
                iArrEnsureArrayCapacity[0] = (i2 - this.blockTrackNumberLength) - 3;
            } else {
                int i14 = 4;
                readScratch(extractorInput, 4);
                int i15 = (this.scratch.getData()[3] & 255) + 1;
                this.blockSampleCount = i15;
                int[] iArrEnsureArrayCapacity2 = ensureArrayCapacity(this.blockSampleSizes, i15);
                this.blockSampleSizes = iArrEnsureArrayCapacity2;
                if (i13 == 2) {
                    int i16 = (i2 - this.blockTrackNumberLength) - 4;
                    int i17 = this.blockSampleCount;
                    Arrays.fill(iArrEnsureArrayCapacity2, 0, i17, i16 / i17);
                } else {
                    if (i13 == 1) {
                        int i18 = 0;
                        int i19 = 0;
                        while (true) {
                            i5 = this.blockSampleCount;
                            if (i18 >= i5 - 1) {
                                break;
                            }
                            this.blockSampleSizes[i18] = 0;
                            do {
                                i14++;
                                readScratch(extractorInput, i14);
                                i6 = this.scratch.getData()[i14 - 1] & 255;
                                int[] iArr = this.blockSampleSizes;
                                i7 = iArr[i18] + i6;
                                iArr[i18] = i7;
                            } while (i6 == 255);
                            i19 += i7;
                            i18++;
                        }
                        this.blockSampleSizes[i5 - 1] = ((i2 - this.blockTrackNumberLength) - i14) - i19;
                    } else {
                        if (i13 != 3) {
                            throw ParserException.createForMalformedContainer("Unexpected lacing value: " + i13, null);
                        }
                        int i20 = 0;
                        int i21 = 0;
                        while (true) {
                            int i22 = this.blockSampleCount;
                            if (i20 >= i22 - 1) {
                                track2 = track3;
                                this.blockSampleSizes[i22 - 1] = ((i2 - this.blockTrackNumberLength) - i14) - i21;
                                break;
                            }
                            this.blockSampleSizes[i20] = i11;
                            i14++;
                            readScratch(extractorInput, i14);
                            int i23 = i14 - 1;
                            if (this.scratch.getData()[i23] == 0) {
                                throw ParserException.createForMalformedContainer("No valid varint length mask found", null);
                            }
                            int i24 = i11;
                            while (true) {
                                if (i24 >= 8) {
                                    j2 = 0;
                                    break;
                                }
                                int i25 = i12 << (7 - i24);
                                if ((this.scratch.getData()[i23] & i25) != 0) {
                                    int i26 = i14 + i24;
                                    readScratch(extractorInput, i26);
                                    long j5 = (~i25) & this.scratch.getData()[i23] & b2;
                                    int i27 = i23 + 1;
                                    while (true) {
                                        j4 = j5;
                                        if (i27 >= i26) {
                                            break;
                                        }
                                        j5 = (j4 << 8) | ((long) (this.scratch.getData()[i27] & b2));
                                        i27++;
                                        i26 = i26;
                                        b2 = 255;
                                    }
                                    int i28 = i26;
                                    if (i20 > 0) {
                                        j4 -= (1 << ((i24 * 7) + 6)) - 1;
                                    }
                                    j2 = j4;
                                    i14 = i28;
                                    break;
                                }
                                i24++;
                                i12 = 1;
                                b2 = 255;
                            }
                            if (j2 < -2147483648L || j2 > 2147483647L) {
                                throw ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
                            }
                            int i29 = (int) j2;
                            int[] iArr2 = this.blockSampleSizes;
                            if (i20 != 0) {
                                i29 += iArr2[i20 - 1];
                            }
                            iArr2[i20] = i29;
                            i21 += i29;
                            i20++;
                            track3 = track3;
                            i11 = 0;
                            i12 = 1;
                            b2 = 255;
                        }
                    }
                    this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((this.scratch.getData()[0] << 8) | (this.scratch.getData()[1] & 255));
                    track = track2;
                    if (track.type != 2 || (i == ID_SIMPLE_BLOCK && (this.scratch.getData()[2] & 128) == 128)) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    this.blockFlags = i10;
                    this.blockState = 2;
                    this.blockSampleIndex = 0;
                    i3 = ID_SIMPLE_BLOCK;
                }
            }
            track2 = track3;
            this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((this.scratch.getData()[0] << 8) | (this.scratch.getData()[1] & 255));
            track = track2;
            if (track.type != 2) {
                i10 = 1;
            } else {
                i10 = 1;
            }
            this.blockFlags = i10;
            this.blockState = 2;
            this.blockSampleIndex = 0;
            i3 = ID_SIMPLE_BLOCK;
        } else {
            track = track3;
            i3 = ID_SIMPLE_BLOCK;
        }
        if (i == i3) {
            while (true) {
                int i30 = this.blockSampleIndex;
                if (i30 >= this.blockSampleCount) {
                    this.blockState = 0;
                    return;
                }
                commitSampleToOutput(track, ((long) ((this.blockSampleIndex * track.defaultSampleDurationNs) / 1000)) + this.blockTimeUs, this.blockFlags, writeSampleData(extractorInput, track, this.blockSampleSizes[i30], false), 0);
                this.blockSampleIndex++;
            }
        } else {
            while (true) {
                int i31 = this.blockSampleIndex;
                if (i31 >= this.blockSampleCount) {
                    return;
                }
                int[] iArr3 = this.blockSampleSizes;
                iArr3[i31] = writeSampleData(extractorInput, track, iArr3[i31], true);
                this.blockSampleIndex++;
            }
        }
    }

    @CallSuper
    public void floatElement(int i, double d) throws ParserException {
        if (i == ID_SAMPLING_FREQUENCY) {
            getCurrentTrack(i).sampleRate = (int) d;
        }
        if (i == ID_DURATION) {
            this.durationTimecode = (long) d;
            return;
        }
        switch (i) {
            case ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
                getCurrentTrack(i).primaryRChromaticityX = (float) d;
                break;
            case ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
                getCurrentTrack(i).primaryRChromaticityY = (float) d;
                break;
            case ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
                getCurrentTrack(i).primaryGChromaticityX = (float) d;
                break;
            case ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
                getCurrentTrack(i).primaryGChromaticityY = (float) d;
                break;
            case ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
                getCurrentTrack(i).primaryBChromaticityX = (float) d;
                break;
            case ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
                getCurrentTrack(i).primaryBChromaticityY = (float) d;
                break;
            case ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
                getCurrentTrack(i).whitePointChromaticityX = (float) d;
                break;
            case ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
                getCurrentTrack(i).whitePointChromaticityY = (float) d;
                break;
            case ID_LUMNINANCE_MAX /* 21977 */:
                getCurrentTrack(i).maxMasteringLuminance = (float) d;
                break;
            case ID_LUMNINANCE_MIN /* 21978 */:
                getCurrentTrack(i).minMasteringLuminance = (float) d;
                break;
            default:
                switch (i) {
                    case ID_PROJECTION_POSE_YAW /* 30323 */:
                        getCurrentTrack(i).projectionPoseYaw = (float) d;
                        break;
                    case ID_PROJECTION_POSE_PITCH /* 30324 */:
                        getCurrentTrack(i).projectionPosePitch = (float) d;
                        break;
                    case ID_PROJECTION_POSE_ROLL /* 30325 */:
                        getCurrentTrack(i).projectionPoseRoll = (float) d;
                        break;
                }
                break;
        }
    }

    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
        if (this.parseSubtitlesDuringExtraction) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.subtitleParserFactory);
        }
        this.extractorOutput = extractorOutput;
    }

    @CallSuper
    public void integerElement(int i, long j2) throws ParserException {
        if (i == ID_CONTENT_ENCODING_ORDER) {
            if (j2 == 0) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingOrder " + j2 + " not supported", null);
        }
        if (i == ID_CONTENT_ENCODING_SCOPE) {
            if (j2 == 1) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingScope " + j2 + " not supported", null);
        }
        switch (i) {
            case ID_TRACK_TYPE /* 131 */:
                getCurrentTrack(i).type = (int) j2;
                return;
            case ID_FLAG_DEFAULT /* 136 */:
                getCurrentTrack(i).flagDefault = j2 == 1;
                return;
            case ID_BLOCK_DURATION /* 155 */:
                this.blockDurationUs = scaleTimecodeToUs(j2);
                return;
            case ID_CHANNELS /* 159 */:
                getCurrentTrack(i).channelCount = (int) j2;
                return;
            case ID_PIXEL_WIDTH /* 176 */:
                getCurrentTrack(i).width = (int) j2;
                return;
            case ID_CUE_TIME /* 179 */:
                assertInCues(i);
                this.cueTimesUs.add(scaleTimecodeToUs(j2));
                return;
            case ID_PIXEL_HEIGHT /* 186 */:
                getCurrentTrack(i).height = (int) j2;
                return;
            case ID_TRACK_NUMBER /* 215 */:
                getCurrentTrack(i).number = (int) j2;
                return;
            case ID_TIME_CODE /* 231 */:
                this.clusterTimecodeUs = scaleTimecodeToUs(j2);
                return;
            case ID_BLOCK_ADD_ID /* 238 */:
                this.blockAdditionalId = (int) j2;
                return;
            case ID_CUE_CLUSTER_POSITION /* 241 */:
                if (this.seenClusterPositionForCurrentCuePoint) {
                    return;
                }
                assertInCues(i);
                this.cueClusterPositions.add(j2);
                this.seenClusterPositionForCurrentCuePoint = true;
                return;
            case ID_REFERENCE_BLOCK /* 251 */:
                this.blockHasReferenceBlock = true;
                return;
            case ID_BLOCK_ADD_ID_TYPE /* 16871 */:
                getCurrentTrack(i).blockAddIdType = (int) j2;
                return;
            case ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
                if (j2 == 3) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentCompAlgo " + j2 + " not supported", null);
            case ID_DOC_TYPE_READ_VERSION /* 17029 */:
                if (j2 < 1 || j2 > 2) {
                    throw ParserException.createForMalformedContainer("DocTypeReadVersion " + j2 + " not supported", null);
                }
                return;
            case ID_EBML_READ_VERSION /* 17143 */:
                if (j2 == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("EBMLReadVersion " + j2 + " not supported", null);
            case ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
                if (j2 == 5) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentEncAlgo " + j2 + " not supported", null);
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
                if (j2 == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("AESSettingsCipherMode " + j2 + " not supported", null);
            case ID_SEEK_POSITION /* 21420 */:
                this.seekEntryPosition = j2 + this.segmentContentPosition;
                return;
            case ID_STEREO_MODE /* 21432 */:
                int i2 = (int) j2;
                assertInTrackEntry(i);
                if (i2 == 0) {
                    this.currentTrack.stereoMode = 0;
                    return;
                }
                if (i2 == 1) {
                    this.currentTrack.stereoMode = 2;
                    return;
                } else if (i2 == 3) {
                    this.currentTrack.stereoMode = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.currentTrack.stereoMode = 3;
                    return;
                }
            case ID_DISPLAY_WIDTH /* 21680 */:
                getCurrentTrack(i).displayWidth = (int) j2;
                return;
            case ID_DISPLAY_UNIT /* 21682 */:
                getCurrentTrack(i).displayUnit = (int) j2;
                return;
            case ID_DISPLAY_HEIGHT /* 21690 */:
                getCurrentTrack(i).displayHeight = (int) j2;
                return;
            case ID_FLAG_FORCED /* 21930 */:
                getCurrentTrack(i).flagForced = j2 == 1;
                return;
            case ID_COLOUR_BITS_PER_CHANNEL /* 21938 */:
                assertInTrackEntry(i);
                Track track = this.currentTrack;
                track.hasColorInfo = true;
                track.bitsPerChannel = (int) j2;
                return;
            case ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
                getCurrentTrack(i).maxBlockAdditionId = (int) j2;
                return;
            case ID_CODEC_DELAY /* 22186 */:
                getCurrentTrack(i).codecDelayNs = j2;
                return;
            case ID_SEEK_PRE_ROLL /* 22203 */:
                getCurrentTrack(i).seekPreRollNs = j2;
                return;
            case ID_AUDIO_BIT_DEPTH /* 25188 */:
                getCurrentTrack(i).audioBitDepth = (int) j2;
                return;
            case ID_DISCARD_PADDING /* 30114 */:
                this.blockGroupDiscardPaddingNs = j2;
                return;
            case ID_PROJECTION_TYPE /* 30321 */:
                assertInTrackEntry(i);
                int i3 = (int) j2;
                if (i3 == 0) {
                    this.currentTrack.projectionType = 0;
                    return;
                }
                if (i3 == 1) {
                    this.currentTrack.projectionType = 1;
                    return;
                } else if (i3 == 2) {
                    this.currentTrack.projectionType = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.currentTrack.projectionType = 3;
                    return;
                }
            case ID_DEFAULT_DURATION /* 2352003 */:
                getCurrentTrack(i).defaultSampleDurationNs = (int) j2;
                return;
            case ID_TIMECODE_SCALE /* 2807729 */:
                this.timecodeScale = j2;
                return;
            default:
                switch (i) {
                    case ID_COLOUR_RANGE /* 21945 */:
                        assertInTrackEntry(i);
                        int i5 = (int) j2;
                        if (i5 == 1) {
                            this.currentTrack.colorRange = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.currentTrack.colorRange = 1;
                            return;
                        }
                    case ID_COLOUR_TRANSFER /* 21946 */:
                        assertInTrackEntry(i);
                        int iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer((int) j2);
                        if (iIsoTransferCharacteristicsToColorTransfer != -1) {
                            this.currentTrack.colorTransfer = iIsoTransferCharacteristicsToColorTransfer;
                            return;
                        }
                        return;
                    case ID_COLOUR_PRIMARIES /* 21947 */:
                        assertInTrackEntry(i);
                        this.currentTrack.hasColorInfo = true;
                        int iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace((int) j2);
                        if (iIsoColorPrimariesToColorSpace != -1) {
                            this.currentTrack.colorSpace = iIsoColorPrimariesToColorSpace;
                            return;
                        }
                        return;
                    case ID_MAX_CLL /* 21948 */:
                        getCurrentTrack(i).maxContentLuminance = (int) j2;
                        return;
                    case ID_MAX_FALL /* 21949 */:
                        getCurrentTrack(i).maxFrameAverageLuminance = (int) j2;
                        return;
                    default:
                        return;
                }
        }
    }

    public final boolean sniff(ExtractorInput extractorInput) throws IOException {
        return new e().sniff(extractorInput);
    }

    @CallSuper
    public void stringElement(int i, String str) throws ParserException {
        if (i == ID_CODEC_ID) {
            getCurrentTrack(i).codecId = str;
            return;
        }
        if (i != ID_DOC_TYPE) {
            if (i == ID_NAME) {
                getCurrentTrack(i).name = str;
                return;
            } else {
                if (i != ID_LANGUAGE) {
                    return;
                }
                getCurrentTrack(i).language = str;
                return;
            }
        }
        if (DOC_TYPE_WEBM.equals(str) || DOC_TYPE_MATROSKA.equals(str)) {
            return;
        }
        throw ParserException.createForMalformedContainer("DocType " + str + " not supported", null);
    }

    public MatroskaExtractor(SubtitleParser.Factory factory) {
        this(new df.a(), 0, factory);
    }

    private static boolean isCodecSupported(String str) {
        str.hashCode();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    private static void setSubtitleEndTime(String str, long j2, byte[] bArr) {
        byte[] subtitleTimecode;
        int i;
        str.hashCode();
        switch (str) {
            case "S_TEXT/ASS":
                subtitleTimecode = formatSubtitleTimecode(j2, SSA_TIMECODE_FORMAT, SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR);
                i = 21;
                break;
            case "S_TEXT/WEBVTT":
                subtitleTimecode = formatSubtitleTimecode(j2, VTT_TIMECODE_FORMAT, 1000L);
                i = VTT_PREFIX_END_TIMECODE_OFFSET;
                break;
            case "S_TEXT/UTF8":
                subtitleTimecode = formatSubtitleTimecode(j2, SUBRIP_TIMECODE_FORMAT, 1000L);
                i = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(subtitleTimecode, 0, bArr, i, subtitleTimecode.length);
    }

    @CallSuper
    public void endMasterElement(int i) throws ParserException {
        assertInitialized();
        if (i != ID_BLOCK_GROUP) {
            if (i != ID_TRACK_ENTRY) {
                if (i != ID_SEEK) {
                    if (i != ID_CONTENT_ENCODING) {
                        if (i != ID_CONTENT_ENCODINGS) {
                            if (i != 357149030) {
                                if (i != ID_TRACKS) {
                                    if (i == ID_CUES) {
                                        if (!this.sentSeekMap) {
                                            this.extractorOutput.seekMap(buildSeekMap(this.cueTimesUs, this.cueClusterPositions));
                                            this.sentSeekMap = true;
                                        }
                                        this.cueTimesUs = null;
                                        this.cueClusterPositions = null;
                                        return;
                                    }
                                    return;
                                }
                                if (this.tracks.size() != 0) {
                                    this.extractorOutput.endTracks();
                                    return;
                                }
                                throw ParserException.createForMalformedContainer("No valid tracks were found", null);
                            }
                            if (this.timecodeScale == -9223372036854775807L) {
                                this.timecodeScale = DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATE;
                            }
                            long j2 = this.durationTimecode;
                            if (j2 != -9223372036854775807L) {
                                this.durationUs = scaleTimecodeToUs(j2);
                                return;
                            }
                            return;
                        }
                        assertInTrackEntry(i);
                        Track track = this.currentTrack;
                        if (track.hasContentEncryption && track.sampleStrippedBytes != null) {
                            throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
                        }
                        return;
                    }
                    assertInTrackEntry(i);
                    Track track2 = this.currentTrack;
                    if (track2.hasContentEncryption) {
                        if (track2.cryptoData != null) {
                            track2.drmInitData = new DrmInitData(new DrmInitData.SchemeData[]{new DrmInitData.SchemeData(C.UUID_NIL, "video/webm", this.currentTrack.cryptoData.encryptionKey)});
                            return;
                        }
                        throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                    }
                    return;
                }
                int i2 = this.seekEntryId;
                if (i2 != -1) {
                    long j4 = this.seekEntryPosition;
                    if (j4 != -1) {
                        if (i2 == ID_CUES) {
                            this.cuesContentPosition = j4;
                            return;
                        }
                        return;
                    }
                }
                throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
            }
            Track track3 = (Track) Assertions.checkStateNotNull(this.currentTrack);
            String str = track3.codecId;
            if (str != null) {
                if (isCodecSupported(str)) {
                    track3.initializeOutput(this.extractorOutput, track3.number);
                    this.tracks.put(track3.number, track3);
                }
                this.currentTrack = null;
                return;
            }
            throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
        }
        if (this.blockState != 2) {
            return;
        }
        Track track4 = this.tracks.get(this.blockTrackNumber);
        track4.assertOutputInitialized();
        if (this.blockGroupDiscardPaddingNs > 0 && CODEC_ID_OPUS.equals(track4.codecId)) {
            this.supplementalData.reset(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.blockGroupDiscardPaddingNs).array());
        }
        int i3 = 0;
        for (int i5 = 0; i5 < this.blockSampleCount; i5++) {
            i3 += this.blockSampleSizes[i5];
        }
        int i6 = 0;
        while (i6 < this.blockSampleCount) {
            long j5 = this.blockTimeUs + ((long) ((track4.defaultSampleDurationNs * i6) / 1000));
            int i7 = this.blockFlags;
            if (i6 == 0 && !this.blockHasReferenceBlock) {
                i7 |= 1;
            }
            int i10 = this.blockSampleSizes[i6];
            int i11 = i3 - i10;
            commitSampleToOutput(track4, j5, i7, i10, i11);
            i6++;
            i3 = i11;
        }
        this.blockState = 0;
    }

    public Track getCurrentTrack(int i) throws ParserException {
        assertInTrackEntry(i);
        return this.currentTrack;
    }

    public void handleBlockAddIDExtraData(Track track, ExtractorInput extractorInput, int i) throws IOException {
        if (track.blockAddIdType != BLOCK_ADD_ID_TYPE_DVVC && track.blockAddIdType != BLOCK_ADD_ID_TYPE_DVCC) {
            extractorInput.skipFully(i);
            return;
        }
        byte[] bArr = new byte[i];
        track.dolbyVisionConfigBytes = bArr;
        extractorInput.readFully(bArr, 0, i);
    }

    @CallSuper
    public void startMasterElement(int i, long j2, long j4) throws ParserException {
        assertInitialized();
        if (i != ID_BLOCK_GROUP) {
            if (i != ID_TRACK_ENTRY) {
                if (i != ID_CUE_POINT) {
                    if (i != ID_SEEK) {
                        if (i != ID_CONTENT_ENCRYPTION) {
                            if (i != ID_MASTERING_METADATA) {
                                if (i != ID_SEGMENT) {
                                    if (i != ID_CUES) {
                                        if (i == ID_CLUSTER && !this.sentSeekMap) {
                                            if (this.seekForCuesEnabled && this.cuesContentPosition != -1) {
                                                this.seekForCues = true;
                                                return;
                                            } else {
                                                this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs));
                                                this.sentSeekMap = true;
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    this.cueTimesUs = new LongArray();
                                    this.cueClusterPositions = new LongArray();
                                    return;
                                }
                                long j5 = this.segmentContentPosition;
                                if (j5 != -1 && j5 != j2) {
                                    throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
                                }
                                this.segmentContentPosition = j2;
                                this.segmentContentSize = j4;
                                return;
                            }
                            getCurrentTrack(i).hasColorInfo = true;
                            return;
                        }
                        getCurrentTrack(i).hasContentEncryption = true;
                        return;
                    }
                    this.seekEntryId = -1;
                    this.seekEntryPosition = -1L;
                    return;
                }
                this.seenClusterPositionForCurrentCuePoint = false;
                return;
            }
            this.currentTrack = new Track();
            return;
        }
        this.blockHasReferenceBlock = false;
        this.blockGroupDiscardPaddingNs = 0L;
    }

    public MatroskaExtractor(SubtitleParser.Factory factory, int i) {
        this(new df.a(), i, factory);
    }

    public MatroskaExtractor(df.b bVar, int i, SubtitleParser.Factory factory) {
        this.segmentContentPosition = -1L;
        this.timecodeScale = -9223372036854775807L;
        this.durationTimecode = -9223372036854775807L;
        this.durationUs = -9223372036854775807L;
        this.cuesContentPosition = -1L;
        this.seekPositionAfterBuildingCues = -1L;
        this.clusterTimecodeUs = -9223372036854775807L;
        this.reader = bVar;
        bVar.init(new b());
        this.subtitleParserFactory = factory;
        this.seekForCuesEnabled = (i & 1) == 0;
        this.parseSubtitlesDuringExtraction = (i & 2) == 0;
        this.varintReader = new f();
        this.tracks = new SparseArray<>();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
        this.supplementalData = new ParsableByteArray();
        this.blockSampleSizes = new int[1];
    }

    private static byte[] formatSubtitleTimecode(long j2, String str, long j4) {
        boolean z;
        if (j2 != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        int i = (int) (j2 / 3600000000L);
        long j5 = j2 - ((((long) i) * 3600) * DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATE);
        int i2 = (int) (j5 / 60000000);
        long j6 = j5 - ((((long) i2) * 60) * DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATE);
        int i3 = (int) (j6 / DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATE);
        return Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j6 - (((long) i3) * DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATE)) / j4))));
    }

    @CallSuper
    public void seek(long j2, long j4) {
        this.clusterTimecodeUs = -9223372036854775807L;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        resetWriteSampleData();
        for (int i = 0; i < this.tracks.size(); i++) {
            this.tracks.valueAt(i).reset();
        }
    }
}
