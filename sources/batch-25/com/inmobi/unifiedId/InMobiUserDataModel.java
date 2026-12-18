package com.inmobi.unifiedId;

import java.util.HashMap;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class InMobiUserDataModel {
    public final InMobiUserDataTypes a;
    public final InMobiUserDataTypes b;
    public final HashMap c;

    public static final class Builder {
        public InMobiUserDataTypes a;
        public InMobiUserDataTypes b;
        public HashMap c;

        public final InMobiUserDataModel build() {
            return new InMobiUserDataModel(this.a, this.b, this.c);
        }

        public final Builder emailId(InMobiUserDataTypes inMobiUserDataTypes) {
            this.b = inMobiUserDataTypes;
            return this;
        }

        public final Builder extras(HashMap<String, String> map) {
            this.c = map;
            return this;
        }

        public final Builder phoneNumber(InMobiUserDataTypes inMobiUserDataTypes) {
            this.a = inMobiUserDataTypes;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InMobiUserDataModel copy$default(InMobiUserDataModel inMobiUserDataModel, InMobiUserDataTypes inMobiUserDataTypes, InMobiUserDataTypes inMobiUserDataTypes2, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            inMobiUserDataTypes = inMobiUserDataModel.a;
        }
        if ((i & 2) != 0) {
            inMobiUserDataTypes2 = inMobiUserDataModel.b;
        }
        if ((i & 4) != 0) {
            map = inMobiUserDataModel.c;
        }
        return inMobiUserDataModel.copy(inMobiUserDataTypes, inMobiUserDataTypes2, map);
    }

    public final InMobiUserDataTypes component1() {
        return this.a;
    }

    public final InMobiUserDataTypes component2() {
        return this.b;
    }

    public final HashMap<String, String> component3() {
        return this.c;
    }

    public final InMobiUserDataModel copy(InMobiUserDataTypes inMobiUserDataTypes, InMobiUserDataTypes inMobiUserDataTypes2, HashMap<String, String> map) {
        return new InMobiUserDataModel(inMobiUserDataTypes, inMobiUserDataTypes2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InMobiUserDataModel)) {
            return false;
        }
        InMobiUserDataModel inMobiUserDataModel = (InMobiUserDataModel) obj;
        return p.b(this.a, inMobiUserDataModel.a) && p.b(this.b, inMobiUserDataModel.b) && p.b(this.c, inMobiUserDataModel.c);
    }

    public int hashCode() {
        InMobiUserDataTypes inMobiUserDataTypes = this.a;
        int iHashCode = (inMobiUserDataTypes == null ? 0 : inMobiUserDataTypes.hashCode()) * 31;
        InMobiUserDataTypes inMobiUserDataTypes2 = this.b;
        int iHashCode2 = (iHashCode + (inMobiUserDataTypes2 == null ? 0 : inMobiUserDataTypes2.hashCode())) * 31;
        HashMap map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "InMobiUserDataModel(phoneNumber=" + this.a + ", emailId=" + this.b + ", extras=" + this.c + ')';
    }

    public final InMobiUserDataTypes getEmailId() {
        return this.b;
    }

    public final HashMap<String, String> getExtras() {
        return this.c;
    }

    public final InMobiUserDataTypes getPhoneNumber() {
        return this.a;
    }

    public InMobiUserDataModel(InMobiUserDataTypes inMobiUserDataTypes, InMobiUserDataTypes inMobiUserDataTypes2, HashMap<String, String> map) {
        this.a = inMobiUserDataTypes;
        this.b = inMobiUserDataTypes2;
        this.c = map;
    }
}
