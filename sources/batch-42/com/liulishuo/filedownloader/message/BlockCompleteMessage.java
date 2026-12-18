package com.liulishuo.filedownloader.message;

import t7.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface BlockCompleteMessage {

    public static class BlockCompleteMessageImpl extends MessageSnapshot implements BlockCompleteMessage {
        public final MessageSnapshot c;

        public byte getStatus() {
            return (byte) 4;
        }

        @Override // com.liulishuo.filedownloader.message.BlockCompleteMessage
        public MessageSnapshot b() {
            return this.c;
        }

        public BlockCompleteMessageImpl(MessageSnapshot messageSnapshot) {
            super(messageSnapshot.e());
            if (messageSnapshot.getStatus() == -3) {
                this.c = messageSnapshot;
                return;
            }
            throw new IllegalArgumentException(f.o("can't create the block complete message for id[%d], status[%d]", new Object[]{Integer.valueOf(messageSnapshot.e()), Byte.valueOf(messageSnapshot.getStatus())}));
        }
    }

    MessageSnapshot b();
}
