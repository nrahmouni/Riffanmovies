package org.fourthline.cling.model.message;

import io.bidmachine.utils.BMError;
import ll.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class UpnpResponse extends d {
    public int b;
    public String c;

    public enum Status {
        OK(BMError.HB_NETWORK, "OK"),
        BAD_REQUEST(400, "Bad Request"),
        NOT_FOUND(404, "Not Found"),
        METHOD_NOT_SUPPORTED(405, "Method Not Supported"),
        PRECONDITION_FAILED(412, "Precondition Failed"),
        UNSUPPORTED_MEDIA_TYPE(415, "Unsupported Media Type"),
        INTERNAL_SERVER_ERROR(500, "Internal Server Error"),
        NOT_IMPLEMENTED(501, "Not Implemented");

        private int statusCode;
        private String statusMsg;

        public int getStatusCode() {
            return this.statusCode;
        }

        public String getStatusMsg() {
            return this.statusMsg;
        }

        Status(int i, String str) {
            this.statusCode = i;
            this.statusMsg = str;
        }

        public static Status getByStatusCode(int i) {
            for (Status status : values()) {
                if (status.getStatusCode() == i) {
                    return status;
                }
            }
            return null;
        }
    }

    public UpnpResponse(int i, String str) {
        this.b = i;
        this.c = str;
    }

    public String c() {
        return d() + " " + e();
    }

    public int d() {
        return this.b;
    }

    public String e() {
        return this.c;
    }

    public boolean f() {
        return this.b >= 300;
    }

    public String toString() {
        return c();
    }

    public UpnpResponse(Status status) {
        this.b = status.getStatusCode();
        this.c = status.getStatusMsg();
    }
}
