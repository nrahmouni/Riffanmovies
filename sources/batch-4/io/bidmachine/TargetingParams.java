package io.bidmachine;

import android.location.Location;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.explorestack.protobuf.adcom.Context;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.models.ITargetingParams;
import io.bidmachine.models.RequestParams;
import io.bidmachine.protobuf.sdk.App;
import io.bidmachine.utils.Gender;
import io.bidmachine.utils.ProtoUtils;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class TargetingParams extends RequestParams<TargetingParams> implements ITargetingParams<TargetingParams> {

    @VisibleForTesting
    public static final String DATA_ID_EXTERNAL_USER_ID = "external_user_ids";
    private Integer birthdayYear;
    private BlockedParams blockedParams;
    private String city;
    private String country;
    private Location deviceLocation;
    private List<ExternalUserId> externalUserIdList;
    private String framework;
    private Gender gender;
    private Boolean isPaid;
    private String[] keywords;
    private String storeCategory;
    private String[] storeSubCategories;
    private String storeUrl;
    private String userId;
    private String zip;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$fillAppExtension$0(App.Builder builder, String[] strArr) {
        for (String str : strArr) {
            builder.addStoresubcat(str);
        }
    }

    public void build(@NonNull Context.App.Builder builder) {
        String str = this.storeUrl;
        if (str != null) {
            builder.setStoreurl(str);
        }
        Boolean bool = this.isPaid;
        builder.setPaid(bool != null && bool.booleanValue());
    }

    /* JADX INFO: renamed from: setExternalUserIds, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m77setExternalUserIds(List list) {
        return m77setExternalUserIds((List<ExternalUserId>) list);
    }

    private void prepareBlockParams() {
        if (this.blockedParams == null) {
            this.blockedParams = new BlockedParams();
        }
    }

    /* JADX INFO: renamed from: addBlockedAdvertiserDomain, reason: from bridge method before code generation */
    public TargetingParams m70addBlockedAdvertiserDomain(@NonNull String str) {
        prepareBlockParams();
        this.blockedParams.addBlockedAdvertiserDomain(str);
        return this;
    }

    /* JADX INFO: renamed from: addBlockedAdvertiserIABCategory, reason: from bridge method before code generation */
    public TargetingParams m71addBlockedAdvertiserIABCategory(@NonNull String str) {
        prepareBlockParams();
        this.blockedParams.addBlockedAdvertiserIABCategory(str);
        return this;
    }

    /* JADX INFO: renamed from: addBlockedApplication, reason: from bridge method before code generation */
    public TargetingParams m72addBlockedApplication(@NonNull String str) {
        prepareBlockParams();
        this.blockedParams.addBlockedApplication(str);
        return this;
    }

    public void fillAppExtension(@NonNull App.Builder builder) {
        String str = this.storeCategory;
        Objects.requireNonNull(builder);
        Utils.ifNotNull(str, new s5(builder));
        Utils.ifNotNull(this.storeSubCategories, new t5(builder));
        Utils.ifNotNull(this.framework, new u5(builder));
    }

    @Nullable
    public Integer getBirthdayYear() {
        return this.birthdayYear;
    }

    @Nullable
    public BlockedParams getBlockedParams() {
        return this.blockedParams;
    }

    @Nullable
    public String getCity() {
        return this.city;
    }

    @Nullable
    public String getCountry() {
        return this.country;
    }

    @Nullable
    public Location getDeviceLocation() {
        return this.deviceLocation;
    }

    @Nullable
    public List<ExternalUserId> getExternalUserIdList() {
        return this.externalUserIdList;
    }

    @Nullable
    public String getFramework() {
        return this.framework;
    }

    @Nullable
    public Gender getGender() {
        return this.gender;
    }

    @Nullable
    public String[] getKeywords() {
        return this.keywords;
    }

    @Nullable
    public Boolean getPaid() {
        return this.isPaid;
    }

    @Nullable
    public String getStoreCategory() {
        return this.storeCategory;
    }

    @Nullable
    public String[] getStoreSubCategories() {
        return this.storeSubCategories;
    }

    @Nullable
    public String getStoreUrl() {
        return this.storeUrl;
    }

    @Nullable
    public String getUserId() {
        return this.userId;
    }

    @Nullable
    public String getZip() {
        return this.zip;
    }

    public void merge(@NonNull TargetingParams targetingParams) {
        this.userId = (String) Utils.oneOf(this.userId, targetingParams.userId);
        this.gender = (Gender) Utils.oneOf(this.gender, targetingParams.gender);
        this.birthdayYear = (Integer) Utils.oneOf(this.birthdayYear, targetingParams.birthdayYear);
        this.keywords = (String[]) Utils.oneOf(this.keywords, targetingParams.keywords);
        this.country = (String) Utils.oneOf(this.country, targetingParams.country);
        this.city = (String) Utils.oneOf(this.city, targetingParams.city);
        this.zip = (String) Utils.oneOf(this.zip, targetingParams.zip);
        this.deviceLocation = (Location) Utils.oneOf(this.deviceLocation, targetingParams.deviceLocation);
        this.storeUrl = (String) Utils.oneOf(this.storeUrl, targetingParams.storeUrl);
        this.storeCategory = (String) Utils.oneOf(this.storeCategory, targetingParams.storeCategory);
        this.storeSubCategories = (String[]) Utils.oneOf(this.storeSubCategories, targetingParams.storeSubCategories);
        this.framework = (String) Utils.oneOf(this.framework, targetingParams.framework);
        this.isPaid = (Boolean) Utils.oneOf(this.isPaid, targetingParams.isPaid);
        this.externalUserIdList = (List) Utils.oneOf(this.externalUserIdList, targetingParams.externalUserIdList);
        if (targetingParams.blockedParams != null) {
            if (this.blockedParams == null) {
                this.blockedParams = new BlockedParams();
            }
            this.blockedParams.merge(targetingParams.blockedParams);
        }
    }

    /* JADX INFO: renamed from: setBirthdayYear, reason: from bridge method before code generation */
    public TargetingParams m73setBirthdayYear(Integer num) {
        if (num == null || Utils.isYearValid(num.intValue())) {
            this.birthdayYear = num;
        } else {
            Logger.e("Birthday Year should be 4-digit integer, more or equal 1900 and less or equal than current year");
        }
        return this;
    }

    /* JADX INFO: renamed from: setCity, reason: from bridge method before code generation */
    public TargetingParams m74setCity(String str) {
        this.city = str;
        return this;
    }

    /* JADX INFO: renamed from: setCountry, reason: from bridge method before code generation */
    public TargetingParams m75setCountry(String str) {
        this.country = str;
        return this;
    }

    /* JADX INFO: renamed from: setDeviceLocation, reason: from bridge method before code generation */
    public TargetingParams m76setDeviceLocation(Location location) {
        this.deviceLocation = location;
        return this;
    }

    /* JADX INFO: renamed from: setExternalUserIds, reason: from bridge method before code generation */
    public TargetingParams m77setExternalUserIds(List<ExternalUserId> list) {
        this.externalUserIdList = list;
        return this;
    }

    /* JADX INFO: renamed from: setFramework, reason: from bridge method before code generation */
    public TargetingParams m78setFramework(String str) {
        this.framework = str;
        return this;
    }

    /* JADX INFO: renamed from: setGender, reason: from bridge method before code generation */
    public TargetingParams m79setGender(Gender gender) {
        this.gender = gender;
        return this;
    }

    /* JADX INFO: renamed from: setKeywords, reason: from bridge method before code generation */
    public TargetingParams m80setKeywords(String... strArr) {
        this.keywords = strArr;
        return this;
    }

    /* JADX INFO: renamed from: setPaid, reason: from bridge method before code generation */
    public TargetingParams m81setPaid(Boolean bool) {
        this.isPaid = bool;
        return this;
    }

    /* JADX INFO: renamed from: setStoreCategory, reason: from bridge method before code generation */
    public TargetingParams m82setStoreCategory(String str) {
        this.storeCategory = str;
        return this;
    }

    /* JADX INFO: renamed from: setStoreSubCategories, reason: from bridge method before code generation */
    public TargetingParams m83setStoreSubCategories(String... strArr) {
        this.storeSubCategories = strArr;
        return this;
    }

    /* JADX INFO: renamed from: setStoreUrl, reason: from bridge method before code generation */
    public TargetingParams m84setStoreUrl(String str) {
        this.storeUrl = str;
        return this;
    }

    /* JADX INFO: renamed from: setUserId, reason: from bridge method before code generation */
    public TargetingParams m85setUserId(String str) {
        this.userId = str;
        return this;
    }

    /* JADX INFO: renamed from: setZip, reason: from bridge method before code generation */
    public TargetingParams m86setZip(String str) {
        this.zip = str;
        return this;
    }

    public void build(@NonNull Context.User.Builder builder) {
        String str = this.userId;
        if (str != null) {
            builder.setId(str);
        }
        Integer num = this.birthdayYear;
        if (num != null) {
            builder.setYob(num.intValue());
        }
        Gender gender = this.gender;
        if (gender != null) {
            builder.setGender(gender.getOrtbValue());
        }
        String[] strArr = this.keywords;
        if (strArr != null && strArr.length > 0) {
            StringBuilder sb = new StringBuilder();
            for (String str2 : this.keywords) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            builder.setKeywords(sb.toString());
        }
        Context.Geo.Builder builderNewBuilder = Context.Geo.newBuilder();
        build(builderNewBuilder);
        ProtoUtils.fillGeoBuilder(builderNewBuilder, null, false);
        builder.setGeo(builderNewBuilder);
        List<ExternalUserId> list = this.externalUserIdList;
        if (list == null || list.size() <= 0) {
            return;
        }
        Context.Data.Builder id = Context.Data.newBuilder().setId(DATA_ID_EXTERNAL_USER_ID);
        for (ExternalUserId externalUserId : this.externalUserIdList) {
            String sourceId = externalUserId.getSourceId();
            String value = externalUserId.getValue();
            if (!TextUtils.isEmpty(sourceId) && !TextUtils.isEmpty(value)) {
                id.addSegment(Context.Data.Segment.newBuilder().setId(sourceId).setValue(value));
            }
        }
        builder.addData(id);
    }

    public void build(@NonNull Context.Geo.Builder builder) {
        String str = this.country;
        if (str != null) {
            builder.setCountry(str);
        }
        String str2 = this.city;
        if (str2 != null) {
            builder.setCity(str2);
        }
        String str3 = this.zip;
        if (str3 != null) {
            builder.setZip(str3);
        }
    }
}
