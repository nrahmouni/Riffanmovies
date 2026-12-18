package io.bidmachine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.Context;
import io.bidmachine.core.Utils;
import io.bidmachine.models.DataRestrictions;
import io.bidmachine.models.IUserRestrictionsParams;
import io.bidmachine.protobuf.RegsCcpaExtension;
import io.bidmachine.protobuf.sdk.User;
import java.util.List;

/* JADX INFO: compiled from: UserRestrictionParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class w5 implements IUserRestrictionsParams<w5>, DataRestrictions {

    @Nullable
    private String gdprConsentString;

    @Nullable
    private List<Integer> gppIds;

    @Nullable
    private String gppString;

    @Nullable
    private Boolean hasConsent;

    @Nullable
    private Boolean hasCoppa;

    @Nullable
    private Boolean subjectToGDPR;

    @Nullable
    private String usPrivacyString;

    public void build(@NonNull Context.Regs.Builder builder) {
        builder.setCoppa(hasCoppa());
        builder.setGdpr(subjectToGDPR());
        String uSPrivacyString = getUSPrivacyString();
        if (!TextUtils.isEmpty(uSPrivacyString)) {
            builder.addExtProto(Any.pack(RegsCcpaExtension.newBuilder().setUsPrivacy(uSPrivacyString).build()));
        }
        String gPPString = getGPPString();
        if (!TextUtils.isEmpty(gPPString)) {
            builder.setGpp(gPPString);
        }
        List<Integer> gPPIds = getGPPIds();
        if (Utils.isEmpty(gPPIds)) {
            return;
        }
        builder.addAllGppSid(gPPIds);
    }

    @NonNull
    /* JADX INFO: renamed from: setGPP, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m7setGPP(@Nullable String str, @Nullable List list) {
        return m7setGPP(str, (List<Integer>) list);
    }

    private boolean hasCoppa() {
        Boolean bool = this.hasCoppa;
        return bool != null && bool.booleanValue();
    }

    @Nullable
    public List<Integer> getGPPIds() {
        return (List) Utils.oneOf(this.gppIds, j2.get().getIabSharedPreference().getGPPIds());
    }

    @Nullable
    public String getGPPString() {
        return (String) Utils.oneOf(this.gppString, j2.get().getIabSharedPreference().getGPPString());
    }

    @Nullable
    public String getUSPrivacyString() {
        return (String) Utils.oneOf(this.usPrivacyString, j2.get().getIabSharedPreference().getUSPrivacyString());
    }

    public boolean hasConsent() {
        Boolean bool = this.hasConsent;
        return bool != null && bool.booleanValue();
    }

    @NonNull
    /* JADX INFO: renamed from: setConsentConfig, reason: from bridge method before code generation */
    public w5 m5setConsentConfig(boolean z, @Nullable String str) {
        this.gdprConsentString = str;
        this.hasConsent = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: setCoppa, reason: from bridge method before code generation */
    public w5 m6setCoppa(@Nullable Boolean bool) {
        this.hasCoppa = bool;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: setGPP, reason: from bridge method before code generation */
    public w5 m7setGPP(@Nullable String str, @Nullable List<Integer> list) {
        this.gppString = str;
        this.gppIds = list;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: setSubjectToGDPR, reason: from bridge method before code generation */
    public w5 m8setSubjectToGDPR(@Nullable Boolean bool) {
        this.subjectToGDPR = bool;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: setUSPrivacyString, reason: from bridge method before code generation */
    public w5 m9setUSPrivacyString(@Nullable String str) {
        this.usPrivacyString = str;
        return this;
    }

    @Nullable
    private String getGDPRString() {
        z3 iabSharedPreference = j2.get().getIabSharedPreference();
        return (String) Utils.oneOf(this.gdprConsentString, iabSharedPreference.getTcfTcString(), iabSharedPreference.getGDPRConsentString());
    }

    private boolean subjectToGDPR() {
        z3 iabSharedPreference = j2.get().getIabSharedPreference();
        Boolean bool = (Boolean) Utils.oneOf(this.subjectToGDPR, iabSharedPreference.getTcfGdprApplies(), iabSharedPreference.getSubjectToGDPR());
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean canSendBmIfv() {
        return !hasCoppa();
    }

    public boolean canSendDeviceInfo() {
        return !hasCoppa();
    }

    public boolean canSendGeoPosition() {
        if (!hasCoppa() && !isUserGdprProtected()) {
            return true;
        }
        return false;
    }

    public boolean canSendIfa() {
        if (!hasCoppa() && !isUserGdprProtected()) {
            return true;
        }
        return false;
    }

    public boolean canSendUserInfo() {
        if (!hasCoppa() && !isUserGdprProtected()) {
            return true;
        }
        return false;
    }

    public void fill(@NonNull User.Builder builder) {
        builder.setCoppa(hasCoppa());
        builder.setGdpr(subjectToGDPR());
        builder.setConsent(getIABGDPRString());
        String uSPrivacyString = getUSPrivacyString();
        if (!TextUtils.isEmpty(uSPrivacyString)) {
            builder.setCcpa(uSPrivacyString);
        }
        String gPPString = getGPPString();
        if (!TextUtils.isEmpty(gPPString)) {
            builder.setGpp(gPPString);
        }
        List<Integer> gPPIds = getGPPIds();
        if (!Utils.isEmpty(gPPIds)) {
            builder.addAllGppSid(gPPIds);
        }
    }

    @NonNull
    public String getIABGDPRString() {
        String gDPRString = getGDPRString();
        if (TextUtils.isEmpty(gDPRString)) {
            if (hasConsent()) {
                return "1";
            }
            return "0";
        }
        return gDPRString;
    }

    @VisibleForTesting
    public boolean hasFusedConsent() {
        if (!hasConsent() && TextUtils.isEmpty(getGDPRString())) {
            return false;
        }
        return true;
    }

    public boolean isUserAgeRestricted() {
        return hasCoppa();
    }

    public boolean isUserGdprProtected() {
        if (subjectToGDPR() && !hasFusedConsent()) {
            return true;
        }
        return false;
    }

    public boolean isUserHasCcpaConsent() {
        String uSPrivacyString = getUSPrivacyString();
        if (uSPrivacyString == null || uSPrivacyString.length() != 4 || uSPrivacyString.charAt(0) != '1') {
            return false;
        }
        if (uSPrivacyString.charAt(2) != 'N' && uSPrivacyString.charAt(2) != 'n') {
            return false;
        }
        return true;
    }

    public boolean isUserHasConsent() {
        return hasFusedConsent();
    }

    public boolean isUserInCcpaScope() {
        String uSPrivacyString = getUSPrivacyString();
        if (uSPrivacyString == null || uSPrivacyString.length() != 4 || uSPrivacyString.charAt(0) != '1' || uSPrivacyString.contains("---")) {
            return false;
        }
        return true;
    }

    public boolean isUserInGdprScope() {
        return subjectToGDPR();
    }

    public void build(@NonNull Context.User.Builder builder) {
        builder.setConsent(getIABGDPRString());
    }
}
