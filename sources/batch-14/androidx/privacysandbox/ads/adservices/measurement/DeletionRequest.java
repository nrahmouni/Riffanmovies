package androidx.privacysandbox.ads.adservices.measurement;

import android.net.Uri;
import androidx.annotation.RequiresApi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import jh.s;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: DeletionRequest.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@RequiresApi(33)
public final class DeletionRequest {
    public static final Companion Companion = new Companion(null);
    public static final int DELETION_MODE_ALL = 0;
    public static final int DELETION_MODE_EXCLUDE_INTERNAL_DATA = 1;
    public static final int MATCH_BEHAVIOR_DELETE = 0;
    public static final int MATCH_BEHAVIOR_PRESERVE = 1;
    private final int deletionMode;
    private final List<Uri> domainUris;
    private final Instant end;
    private final int matchBehavior;
    private final List<Uri> originUris;
    private final Instant start;

    /* JADX INFO: compiled from: DeletionRequest.kt */
    @RequiresApi(33)
    public static final class Builder {
        private final int deletionMode;
        private List<? extends Uri> domainUris;
        private Instant end;
        private final int matchBehavior;
        private List<? extends Uri> originUris;
        private Instant start;

        public final DeletionRequest build() {
            return new DeletionRequest(this.deletionMode, this.matchBehavior, this.start, this.end, this.domainUris, this.originUris);
        }

        public final Builder setDomainUris(List<? extends Uri> list) {
            p.g(list, "domainUris");
            this.domainUris = list;
            return this;
        }

        public final Builder setEnd(Instant instant) {
            p.g(instant, "end");
            this.end = instant;
            return this;
        }

        public final Builder setOriginUris(List<? extends Uri> list) {
            p.g(list, "originUris");
            this.originUris = list;
            return this;
        }

        public final Builder setStart(Instant instant) {
            p.g(instant, "start");
            this.start = instant;
            return this;
        }

        public Builder(int i, int i2) {
            this.deletionMode = i;
            this.matchBehavior = i2;
            Instant instant = Instant.MIN;
            p.f(instant, "MIN");
            this.start = instant;
            Instant instant2 = Instant.MAX;
            p.f(instant2, "MAX");
            this.end = instant2;
            this.domainUris = s.h();
            this.originUris = s.h();
        }
    }

    /* JADX INFO: compiled from: DeletionRequest.kt */
    public static final class Companion {

        /* JADX INFO: compiled from: DeletionRequest.kt */
        @Retention(RetentionPolicy.SOURCE)
        public @interface DeletionMode {
        }

        /* JADX INFO: compiled from: DeletionRequest.kt */
        @Retention(RetentionPolicy.SOURCE)
        public @interface MatchBehavior {
        }

        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeletionRequest(int i, int i2, Instant instant, Instant instant2, List<? extends Uri> list, List<? extends Uri> list2) {
        p.g(instant, "start");
        p.g(instant2, "end");
        p.g(list, "domainUris");
        p.g(list2, "originUris");
        this.deletionMode = i;
        this.matchBehavior = i2;
        this.start = instant;
        this.end = instant2;
        this.domainUris = list;
        this.originUris = list2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeletionRequest)) {
            return false;
        }
        DeletionRequest deletionRequest = (DeletionRequest) obj;
        return this.deletionMode == deletionRequest.deletionMode && p.b(new HashSet(this.domainUris), new HashSet(deletionRequest.domainUris)) && p.b(new HashSet(this.originUris), new HashSet(deletionRequest.originUris)) && p.b(this.start, deletionRequest.start) && p.b(this.end, deletionRequest.end) && this.matchBehavior == deletionRequest.matchBehavior;
    }

    public final int getDeletionMode() {
        return this.deletionMode;
    }

    public final List<Uri> getDomainUris() {
        return this.domainUris;
    }

    public final Instant getEnd() {
        return this.end;
    }

    public final int getMatchBehavior() {
        return this.matchBehavior;
    }

    public final List<Uri> getOriginUris() {
        return this.originUris;
    }

    public final Instant getStart() {
        return this.start;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.deletionMode) * 31) + this.domainUris.hashCode()) * 31) + this.originUris.hashCode()) * 31) + this.start.hashCode()) * 31) + this.end.hashCode()) * 31) + Integer.hashCode(this.matchBehavior);
    }

    public String toString() {
        return "DeletionRequest { DeletionMode=" + (this.deletionMode == 0 ? "DELETION_MODE_ALL" : "DELETION_MODE_EXCLUDE_INTERNAL_DATA") + ", MatchBehavior=" + (this.matchBehavior == 0 ? "MATCH_BEHAVIOR_DELETE" : "MATCH_BEHAVIOR_PRESERVE") + ", Start=" + this.start + ", End=" + this.end + ", DomainUris=" + this.domainUris + ", OriginUris=" + this.originUris + " }";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DeletionRequest(int i, int i2, Instant instant, Instant instant2, List list, List list2, int i3, i iVar) {
        if ((i3 & 4) != 0) {
            instant = Instant.MIN;
            p.f(instant, "MIN");
        }
        Instant instant3 = instant;
        if ((i3 & 8) != 0) {
            instant2 = Instant.MAX;
            p.f(instant2, "MAX");
        }
        this(i, i2, instant3, instant2, (i3 & 16) != 0 ? s.h() : list, (i3 & 32) != 0 ? s.h() : list2);
    }
}
