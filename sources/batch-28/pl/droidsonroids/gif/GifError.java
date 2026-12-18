package pl.droidsonroids.gif;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum GifError {
    NO_ERROR(0, "No error"),
    OPEN_FAILED(BMError.BAD_CONTENT, "Failed to open given input"),
    READ_FAILED(BMError.TIMEOUT, "Failed to read from given input"),
    NOT_GIF_FILE(BMError.NO_CONTENT, "Data is not in GIF format"),
    NO_SCRN_DSCR(104, "No screen descriptor detected"),
    NO_IMAG_DSCR(105, "No image descriptor detected"),
    NO_COLOR_MAP(BMError.DESTROYED, "Neither global nor local color map found"),
    WRONG_RECORD(BMError.EXPIRED, "Wrong record type detected"),
    DATA_TOO_BIG(BMError.INTERNAL, "Number of pixels bigger than width * height"),
    NOT_ENOUGH_MEM(BMError.SERVER, "Failed to allocate required memory"),
    CLOSE_FAILED(BMError.HTTP_BAD_REQUEST, "Failed to close given input"),
    NOT_READABLE(BMError.DUPLICATED, "Given file was not opened for read"),
    IMAGE_DEFECT(112, "Image is defective, decoding aborted"),
    EOF_TOO_SOON(113, "Image EOF detected before image complete"),
    NO_FRAMES(1000, "No frames found, at least one frame required"),
    INVALID_SCR_DIMS(1001, "Invalid screen size, dimensions must be positive"),
    INVALID_IMG_DIMS(1002, "Invalid image size, dimensions must be positive"),
    IMG_NOT_CONFINED(1003, "Image size exceeds screen size"),
    REWIND_FAILED(1004, "Input source rewind failed, animation stopped"),
    INVALID_BYTE_BUFFER(1005, "Invalid and/or indirect byte buffer specified"),
    UNKNOWN(-1, "Unknown error");


    @NonNull
    public final String description;
    public int errorCode;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getFormattedDescription() {
        return String.format(Locale.ENGLISH, "GifError %d: %s", Integer.valueOf(this.errorCode), this.description);
    }

    GifError(int i, String str) {
        this.errorCode = i;
        this.description = str;
    }

    public static GifError fromCode(int i) {
        for (GifError gifError : values()) {
            if (gifError.errorCode == i) {
                return gifError;
            }
        }
        GifError gifError2 = UNKNOWN;
        gifError2.errorCode = i;
        return gifError2;
    }
}
