package io.bidmachine.media3.exoplayer.dash.offline;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.RunnableFutureTask;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSource;
import io.bidmachine.media3.datasource.cache.CacheDataSource;
import io.bidmachine.media3.exoplayer.dash.BaseUrlExclusionList;
import io.bidmachine.media3.exoplayer.dash.DashSegmentIndex;
import io.bidmachine.media3.exoplayer.dash.DashUtil;
import io.bidmachine.media3.exoplayer.dash.DashWrappingSegmentIndex;
import io.bidmachine.media3.exoplayer.dash.manifest.AdaptationSet;
import io.bidmachine.media3.exoplayer.dash.manifest.BaseUrl;
import io.bidmachine.media3.exoplayer.dash.manifest.DashManifest;
import io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser;
import io.bidmachine.media3.exoplayer.dash.manifest.Period;
import io.bidmachine.media3.exoplayer.dash.manifest.RangedUri;
import io.bidmachine.media3.exoplayer.dash.manifest.Representation;
import io.bidmachine.media3.exoplayer.offline.DownloadException;
import io.bidmachine.media3.exoplayer.offline.SegmentDownloader;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import io.bidmachine.media3.extractor.ChunkIndex;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
public final class DashDownloader extends SegmentDownloader<DashManifest> {
    private final BaseUrlExclusionList baseUrlExclusionList;

    public class a extends RunnableFutureTask<ChunkIndex, IOException> {
        public final /* synthetic */ DataSource val$dataSource;
        public final /* synthetic */ Representation val$representation;
        public final /* synthetic */ int val$trackType;

        public a(DataSource dataSource, int i2, Representation representation) {
            this.val$dataSource = dataSource;
            this.val$trackType = i2;
            this.val$representation = representation;
        }

        /* JADX INFO: renamed from: doWork, reason: from bridge method before code generation */
        public ChunkIndex m46doWork() throws IOException {
            return DashUtil.loadChunkIndex(this.val$dataSource, this.val$trackType, this.val$representation);
        }
    }

    public DashDownloader(MediaItem mediaItem, CacheDataSource.Factory factory) {
        this(mediaItem, factory, new androidx.privacysandbox.ads.adservices.adid.a());
    }

    public DashDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem, new DashManifestParser(), factory, executor, 20000L);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00bb */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7 */
    private void addSegmentsForAdaptationSet(DataSource dataSource, AdaptationSet adaptationSet, long j, long j2, boolean z, ArrayList<SegmentDownloader.Segment> arrayList) throws InterruptedException, IOException {
        IOException e3;
        for (int i2 = 0; i2 < adaptationSet.representations.size(); i2++) {
            Representation representation = (Representation) adaptationSet.representations.get(i2);
            try {
                try {
                    DashSegmentIndex segmentIndex = getSegmentIndex(dataSource, adaptationSet.type, representation, z);
                    if (segmentIndex != null) {
                        long segmentCount = segmentIndex.getSegmentCount(j2);
                        if (segmentCount == -1) {
                            throw new DownloadException("Unbounded segment index");
                        }
                        String str = ((BaseUrl) Util.castNonNull(this.baseUrlExclusionList.selectBaseUrl(representation.baseUrls))).url;
                        RangedUri initializationUri = representation.getInitializationUri();
                        if (initializationUri != null) {
                            arrayList.add(createSegment(representation, str, j, initializationUri));
                        }
                        RangedUri indexUri = representation.getIndexUri();
                        if (indexUri != null) {
                            arrayList.add(createSegment(representation, str, j, indexUri));
                        }
                        long firstSegmentNum = segmentIndex.getFirstSegmentNum();
                        long j3 = (firstSegmentNum + segmentCount) - 1;
                        for (long j4 = firstSegmentNum; j4 <= j3; j4++) {
                            arrayList.add(createSegment(representation, str, j + segmentIndex.getTimeUs(j4), segmentIndex.getSegmentUrl(j4)));
                        }
                    } else {
                        try {
                            throw new DownloadException("Missing segment index");
                        } catch (IOException e5) {
                            e3 = e5;
                            if (z) {
                                throw e3;
                            }
                        }
                    }
                } catch (IOException e6) {
                    e3 = e6;
                    if (z) {
                        throw e3;
                    }
                }
            } catch (IOException e7) {
                e3 = e7;
            }
        }
    }

    public List<SegmentDownloader.Segment> getSegments(DataSource dataSource, DashManifest dashManifest, boolean z) throws InterruptedException, IOException {
        ArrayList<SegmentDownloader.Segment> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < dashManifest.getPeriodCount(); i2++) {
            Period period = dashManifest.getPeriod(i2);
            long jMsToUs = Util.msToUs(period.startMs);
            long periodDurationUs = dashManifest.getPeriodDurationUs(i2);
            int i4 = 0;
            for (List list = period.adaptationSets; i4 < list.size(); list = list) {
                addSegmentsForAdaptationSet(dataSource, (AdaptationSet) list.get(i4), jMsToUs, periodDurationUs, z, arrayList);
                i4++;
            }
        }
        return arrayList;
    }

    @Deprecated
    public DashDownloader(MediaItem mediaItem, ParsingLoadable.Parser<DashManifest> parser, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem, parser, factory, executor, 20000L);
    }

    private SegmentDownloader.Segment createSegment(Representation representation, String str, long j, RangedUri rangedUri) {
        return new SegmentDownloader.Segment(j, DashUtil.buildDataSpec(representation, str, rangedUri, 0, ImmutableMap.of()));
    }

    @Nullable
    private DashSegmentIndex getSegmentIndex(DataSource dataSource, int i2, Representation representation, boolean z) throws InterruptedException, IOException {
        DashSegmentIndex index = representation.getIndex();
        if (index != null) {
            return index;
        }
        ChunkIndex chunkIndex = (ChunkIndex) execute(new a(dataSource, i2, representation), z);
        if (chunkIndex == null) {
            return null;
        }
        return new DashWrappingSegmentIndex(chunkIndex, representation.presentationTimeOffsetUs);
    }

    public DashDownloader(MediaItem mediaItem, ParsingLoadable.Parser<DashManifest> parser, CacheDataSource.Factory factory, Executor executor, long j) {
        super(mediaItem, parser, factory, executor, j);
        this.baseUrlExclusionList = new BaseUrlExclusionList();
    }
}
