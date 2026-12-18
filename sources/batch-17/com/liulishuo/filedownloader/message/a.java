package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import m7.b;
import t7.d;
import t7.f;

/* JADX INFO: compiled from: MessageSnapshotTaker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    public static MessageSnapshot a(int i, File file, boolean z) {
        long length = file.length();
        if (length > 2147483647L) {
            if (z) {
                return new LargeMessageSnapshot.CompletedFlowDirectlySnapshot(i, true, length);
            }
            return new LargeMessageSnapshot.CompletedSnapshot(i, true, length);
        }
        if (z) {
            return new SmallMessageSnapshot.CompletedFlowDirectlySnapshot(i, true, (int) length);
        }
        return new SmallMessageSnapshot.CompletedSnapshot(i, true, (int) length);
    }

    public static MessageSnapshot b(int i, long j, Throwable th) {
        if (j > 2147483647L) {
            return new LargeMessageSnapshot.ErrorMessageSnapshot(i, j, th);
        }
        return new SmallMessageSnapshot.ErrorMessageSnapshot(i, (int) j, th);
    }

    public static MessageSnapshot c(int i, long j, long j2, boolean z) {
        if (j2 > 2147483647L) {
            if (z) {
                return new LargeMessageSnapshot.WarnFlowDirectlySnapshot(i, j, j2);
            }
            return new LargeMessageSnapshot.WarnMessageSnapshot(i, j, j2);
        }
        if (z) {
            return new SmallMessageSnapshot.WarnFlowDirectlySnapshot(i, (int) j, (int) j2);
        }
        return new SmallMessageSnapshot.WarnMessageSnapshot(i, (int) j, (int) j2);
    }

    public static MessageSnapshot d(byte b, FileDownloadModel fileDownloadModel, b.a aVar) {
        MessageSnapshot errorMessageSnapshot;
        String strD;
        IllegalStateException illegalStateException;
        int iE = fileDownloadModel.e();
        if (b != -4) {
            if (b != -3) {
                if (b != -1) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b != 5) {
                                    if (b != 6) {
                                        String strO = f.o("it can't takes a snapshot for the task(%s) when its status is %d,", new Object[]{fileDownloadModel, Byte.valueOf(b)});
                                        d.i(a.class, "it can't takes a snapshot for the task(%s) when its status is %d,", new Object[]{fileDownloadModel, Byte.valueOf(b)});
                                        if (aVar.a() != null) {
                                            illegalStateException = new IllegalStateException(strO, aVar.a());
                                        } else {
                                            illegalStateException = new IllegalStateException(strO);
                                        }
                                        if (fileDownloadModel.o()) {
                                            return new LargeMessageSnapshot.ErrorMessageSnapshot(iE, fileDownloadModel.g(), illegalStateException);
                                        }
                                        return new SmallMessageSnapshot.ErrorMessageSnapshot(iE, (int) fileDownloadModel.g(), illegalStateException);
                                    }
                                    return new MessageSnapshot.StartedMessageSnapshot(iE);
                                }
                                if (fileDownloadModel.o()) {
                                    errorMessageSnapshot = new LargeMessageSnapshot.RetryMessageSnapshot(iE, fileDownloadModel.g(), aVar.a(), aVar.b());
                                } else {
                                    errorMessageSnapshot = new SmallMessageSnapshot.RetryMessageSnapshot(iE, (int) fileDownloadModel.g(), aVar.a(), aVar.b());
                                }
                            } else {
                                if (fileDownloadModel.o()) {
                                    return new LargeMessageSnapshot.ProgressMessageSnapshot(iE, fileDownloadModel.g());
                                }
                                return new SmallMessageSnapshot.ProgressMessageSnapshot(iE, (int) fileDownloadModel.g());
                            }
                        } else {
                            if (fileDownloadModel.p()) {
                                strD = fileDownloadModel.d();
                            } else {
                                strD = null;
                            }
                            if (fileDownloadModel.o()) {
                                return new LargeMessageSnapshot.ConnectedMessageSnapshot(iE, aVar.c(), fileDownloadModel.k(), fileDownloadModel.b(), strD);
                            }
                            return new SmallMessageSnapshot.ConnectedMessageSnapshot(iE, aVar.c(), (int) fileDownloadModel.k(), fileDownloadModel.b(), strD);
                        }
                    } else {
                        if (fileDownloadModel.o()) {
                            return new LargeMessageSnapshot.PendingMessageSnapshot(iE, fileDownloadModel.g(), fileDownloadModel.k());
                        }
                        return new SmallMessageSnapshot.PendingMessageSnapshot(iE, (int) fileDownloadModel.g(), (int) fileDownloadModel.k());
                    }
                } else if (fileDownloadModel.o()) {
                    errorMessageSnapshot = new LargeMessageSnapshot.ErrorMessageSnapshot(iE, fileDownloadModel.g(), aVar.a());
                } else {
                    errorMessageSnapshot = new SmallMessageSnapshot.ErrorMessageSnapshot(iE, (int) fileDownloadModel.g(), aVar.a());
                }
                return errorMessageSnapshot;
            }
            if (fileDownloadModel.o()) {
                return new LargeMessageSnapshot.CompletedSnapshot(iE, false, fileDownloadModel.k());
            }
            return new SmallMessageSnapshot.CompletedSnapshot(iE, false, (int) fileDownloadModel.k());
        }
        throw new IllegalStateException(f.o("please use #catchWarn instead %d", new Object[]{Integer.valueOf(iE)}));
    }

    public static MessageSnapshot e(MessageSnapshot messageSnapshot) {
        if (messageSnapshot.getStatus() == -3) {
            return new BlockCompleteMessage.BlockCompleteMessageImpl(messageSnapshot);
        }
        throw new IllegalStateException(f.o("take block completed snapshot, must has already be completed. %d %d", new Object[]{Integer.valueOf(messageSnapshot.e()), Byte.valueOf(messageSnapshot.getStatus())}));
    }
}
