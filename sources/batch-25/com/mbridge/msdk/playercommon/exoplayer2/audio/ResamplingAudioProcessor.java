package com.mbridge.msdk.playercommon.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class ResamplingAudioProcessor implements AudioProcessor {
    private ByteBuffer buffer;
    private boolean inputEnded;
    private ByteBuffer outputBuffer;
    private int sampleRateHz = -1;
    private int channelCount = -1;
    private int encoding = 0;

    public boolean configure(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 != 3 && i3 != 2 && i3 != Integer.MIN_VALUE && i3 != 1073741824) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        }
        if (this.sampleRateHz == i && this.channelCount == i2 && this.encoding == i3) {
            return false;
        }
        this.sampleRateHz = i;
        this.channelCount = i2;
        this.encoding = i3;
        return true;
    }

    public int getOutputEncoding() {
        return 2;
    }

    public void queueEndOfStream() {
        this.inputEnded = true;
    }

    public void flush() {
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        this.inputEnded = false;
    }

    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        return byteBuffer;
    }

    public int getOutputChannelCount() {
        return this.channelCount;
    }

    public int getOutputSampleRateHz() {
        return this.sampleRateHz;
    }

    public boolean isActive() {
        int i = this.encoding;
        return (i == 0 || i == 2) ? false : true;
    }

    public boolean isEnded() {
        return this.inputEnded && this.outputBuffer == AudioProcessor.EMPTY_BUFFER;
    }

    public ResamplingAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.EMPTY_BUFFER;
        this.buffer = byteBuffer;
        this.outputBuffer = byteBuffer;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b */
    /* JADX WARN: Code duplicated, block: B:14:0x003a */
    /* JADX WARN: Code duplicated, block: B:17:0x0043 */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 */
    /* JADX WARN: Code duplicated, block: B:20:0x0049 */
    /* JADX WARN: Code duplicated, block: B:21:0x0062 */
    /* JADX WARN: Code duplicated, block: B:23:0x0068 */
    /* JADX WARN: Code duplicated, block: B:24:0x006a */
    /* JADX WARN: Code duplicated, block: B:25:0x0081 */
    /* JADX WARN: Code duplicated, block: B:26:0x0083 */
    public void queueInput(ByteBuffer byteBuffer) {
        int i;
        int i2;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.encoding;
        if (i4 != Integer.MIN_VALUE) {
            if (i4 != 3) {
                if (i4 == 1073741824) {
                    i = i3 / 2;
                } else {
                    throw new IllegalStateException();
                }
            }
            if (this.buffer.capacity() < i) {
                this.buffer = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
            } else {
                this.buffer.clear();
            }
            i2 = this.encoding;
            if (i2 != Integer.MIN_VALUE) {
                if (i2 != 3) {
                    if (i2 == 1073741824) {
                        while (iPosition < iLimit) {
                            this.buffer.put(byteBuffer.get(iPosition + 2));
                            this.buffer.put(byteBuffer.get(iPosition + 3));
                            iPosition += 4;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    while (iPosition < iLimit) {
                        this.buffer.put((byte) 0);
                        this.buffer.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                        iPosition++;
                    }
                }
            } else {
                while (iPosition < iLimit) {
                    this.buffer.put(byteBuffer.get(iPosition + 1));
                    this.buffer.put(byteBuffer.get(iPosition + 2));
                    iPosition += 3;
                }
            }
            byteBuffer.position(byteBuffer.limit());
            this.buffer.flip();
            this.outputBuffer = this.buffer;
        }
        i3 /= 3;
        i = i3 * 2;
        if (this.buffer.capacity() < i) {
            this.buffer = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.buffer.clear();
        }
        i2 = this.encoding;
        if (i2 != Integer.MIN_VALUE) {
            if (i2 != 3) {
                if (i2 == 1073741824) {
                    while (iPosition < iLimit) {
                        this.buffer.put(byteBuffer.get(iPosition + 2));
                        this.buffer.put(byteBuffer.get(iPosition + 3));
                        iPosition += 4;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else {
                while (iPosition < iLimit) {
                    this.buffer.put((byte) 0);
                    this.buffer.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                    iPosition++;
                }
            }
        } else {
            while (iPosition < iLimit) {
                this.buffer.put(byteBuffer.get(iPosition + 1));
                this.buffer.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.buffer.flip();
        this.outputBuffer = this.buffer;
    }

    public void reset() {
        flush();
        this.sampleRateHz = -1;
        this.channelCount = -1;
        this.encoding = 0;
        this.buffer = AudioProcessor.EMPTY_BUFFER;
    }
}
