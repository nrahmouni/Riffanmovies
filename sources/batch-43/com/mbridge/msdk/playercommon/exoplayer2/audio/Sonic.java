package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class Sonic {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private final int channelCount;
    private final short[] downSampleBuffer;
    private short[] inputBuffer;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private int maxDiff;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private int minDiff;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private short[] outputBuffer;
    private int outputFrameCount;
    private final float pitch;
    private short[] pitchBuffer;
    private int pitchFrameCount;
    private int prevMinDiff;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    private short[] ensureSpaceForAdditionalFrames(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.channelCount;
        int i5 = length / i3;
        return i + i2 <= i5 ? sArr : Arrays.copyOf(sArr, (((i5 * 3) / 2) + i2) * i3);
    }

    private static void overlapAdd(int i, int i2, short[] sArr, int i3, short[] sArr2, int i5, short[] sArr3, int i6) {
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = (i3 * i2) + i7;
            int i10 = (i6 * i2) + i7;
            int i11 = (i5 * i2) + i7;
            for (int i12 = 0; i12 < i; i12++) {
                sArr[i8] = (short) (((sArr2[i11] * (i - i12)) + (sArr3[i10] * i12)) / i);
                i8 += i2;
                i11 += i2;
                i10 += i2;
            }
        }
    }

    private boolean previousPeriodBetter(int i, int i2) {
        return i != 0 && this.prevPeriod != 0 && i2 <= i * 3 && i * 2 > this.prevMinDiff * 3;
    }

    public void flush() {
        this.inputFrameCount = 0;
        this.outputFrameCount = 0;
        this.pitchFrameCount = 0;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.prevPeriod = 0;
        this.prevMinDiff = 0;
        this.minDiff = 0;
        this.maxDiff = 0;
    }

    private void adjustRate(float f, int i) {
        int i2;
        int i3;
        if (this.outputFrameCount == i) {
            return;
        }
        int i5 = this.inputSampleRateHz;
        int i6 = (int) (i5 / f);
        while (true) {
            if (i6 <= 16384 && i5 <= 16384) {
                break;
            }
            i6 /= 2;
            i5 /= 2;
        }
        moveNewSamplesToPitchBuffer(i);
        int i7 = 0;
        while (true) {
            int i8 = this.pitchFrameCount - 1;
            if (i7 >= i8) {
                removePitchFrames(i8);
                return;
            }
            while (true) {
                i2 = this.oldRatePosition + 1;
                int i10 = i2 * i6;
                i3 = this.newRatePosition;
                if (i10 <= i3 * i5) {
                    break;
                }
                this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, 1);
                int i11 = 0;
                while (true) {
                    int i12 = this.channelCount;
                    if (i11 < i12) {
                        this.outputBuffer[(this.outputFrameCount * i12) + i11] = interpolate(this.pitchBuffer, (i12 * i7) + i11, i5, i6);
                        i11++;
                    }
                }
                this.newRatePosition++;
                this.outputFrameCount++;
            }
            this.oldRatePosition = i2;
            if (i2 == i5) {
                this.oldRatePosition = 0;
                Assertions.checkState(i3 == i6);
                this.newRatePosition = 0;
            }
            i7++;
        }
    }

    private void changeSpeed(float f) {
        int iSkipPitchPeriod;
        int i = this.inputFrameCount;
        if (i < this.maxRequiredFrameCount) {
            return;
        }
        int i2 = 0;
        do {
            if (this.remainingInputToCopyFrameCount > 0) {
                iSkipPitchPeriod = copyInputToOutput(i2);
            } else {
                int iFindPitchPeriod = findPitchPeriod(this.inputBuffer, i2);
                iSkipPitchPeriod = ((double) f) > 1.0d ? iFindPitchPeriod + skipPitchPeriod(this.inputBuffer, i2, f, iFindPitchPeriod) : insertPitchPeriod(this.inputBuffer, i2, f, iFindPitchPeriod);
            }
            i2 += iSkipPitchPeriod;
        } while (this.maxRequiredFrameCount + i2 <= i);
        removeProcessedInputFrames(i2);
    }

    private int copyInputToOutput(int i) {
        int iMin = Math.min(this.maxRequiredFrameCount, this.remainingInputToCopyFrameCount);
        copyToOutput(this.inputBuffer, i, iMin);
        this.remainingInputToCopyFrameCount -= iMin;
        return iMin;
    }

    private void copyToOutput(short[] sArr, int i, int i2) {
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i2);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i3 = this.channelCount;
        System.arraycopy(sArr, i * i3, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i3, i3 * i2);
        this.outputFrameCount += i2;
    }

    private void downSampleInput(short[] sArr, int i, int i2) {
        int i3 = this.maxRequiredFrameCount / i2;
        int i5 = this.channelCount;
        int i6 = i2 * i5;
        int i7 = i * i5;
        for (int i8 = 0; i8 < i3; i8++) {
            int i10 = 0;
            for (int i11 = 0; i11 < i6; i11++) {
                i10 += sArr[(i8 * i6) + i7 + i11];
            }
            this.downSampleBuffer[i8] = (short) (i10 / i6);
        }
    }

    private int findPitchPeriod(short[] sArr, int i) {
        int iFindPitchPeriodInRange;
        int i2 = this.inputSampleRateHz;
        int i3 = i2 > AMDF_FREQUENCY ? i2 / AMDF_FREQUENCY : 1;
        if (this.channelCount == 1 && i3 == 1) {
            iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i, this.minPeriod, this.maxPeriod);
        } else {
            downSampleInput(sArr, i, i3);
            int iFindPitchPeriodInRange2 = findPitchPeriodInRange(this.downSampleBuffer, 0, this.minPeriod / i3, this.maxPeriod / i3);
            if (i3 != 1) {
                int i5 = iFindPitchPeriodInRange2 * i3;
                int i6 = i3 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i10 = this.minPeriod;
                if (i7 < i10) {
                    i7 = i10;
                }
                int i11 = this.maxPeriod;
                if (i8 > i11) {
                    i8 = i11;
                }
                if (this.channelCount == 1) {
                    iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i, i7, i8);
                } else {
                    downSampleInput(sArr, i, 1);
                    iFindPitchPeriodInRange = findPitchPeriodInRange(this.downSampleBuffer, 0, i7, i8);
                }
            } else {
                iFindPitchPeriodInRange = iFindPitchPeriodInRange2;
            }
        }
        int i12 = previousPeriodBetter(this.minDiff, this.maxDiff) ? this.prevPeriod : iFindPitchPeriodInRange;
        this.prevMinDiff = this.minDiff;
        this.prevPeriod = iFindPitchPeriodInRange;
        return i12;
    }

    private int findPitchPeriodInRange(short[] sArr, int i, int i2, int i3) {
        int i5 = i * this.channelCount;
        int i6 = 1;
        int i7 = OggPageHeader.MAX_SEGMENT_COUNT;
        int i8 = 0;
        int i10 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i11 = 0; i11 < i2; i11++) {
                iAbs += Math.abs(sArr[i5 + i11] - sArr[(i5 + i2) + i11]);
            }
            if (iAbs * i8 < i6 * i2) {
                i8 = i2;
                i6 = iAbs;
            }
            if (iAbs * i7 > i10 * i2) {
                i7 = i2;
                i10 = iAbs;
            }
            i2++;
        }
        this.minDiff = i6 / i8;
        this.maxDiff = i10 / i7;
        return i8;
    }

    private int insertPitchPeriod(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.remainingInputToCopyFrameCount = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i5 = i2 + i3;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i5);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i6 = this.channelCount;
        System.arraycopy(sArr, i * i6, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i6, i6 * i2);
        overlapAdd(i3, this.channelCount, this.outputBuffer, this.outputFrameCount + i2, sArr, i + i2, sArr, i);
        this.outputFrameCount += i5;
        return i3;
    }

    private short interpolate(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.channelCount];
        int i5 = this.newRatePosition * i2;
        int i6 = this.oldRatePosition;
        int i7 = i6 * i3;
        int i8 = (i6 + 1) * i3;
        int i10 = i8 - i5;
        int i11 = i8 - i7;
        return (short) (((s * i10) + ((i11 - i10) * s2)) / i11);
    }

    private void moveNewSamplesToPitchBuffer(int i) {
        int i2 = this.outputFrameCount - i;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.pitchBuffer, this.pitchFrameCount, i2);
        this.pitchBuffer = sArrEnsureSpaceForAdditionalFrames;
        short[] sArr = this.outputBuffer;
        int i3 = this.channelCount;
        System.arraycopy(sArr, i * i3, sArrEnsureSpaceForAdditionalFrames, this.pitchFrameCount * i3, i3 * i2);
        this.outputFrameCount = i;
        this.pitchFrameCount += i2;
    }

    private void processStreamInput() {
        int i = this.outputFrameCount;
        float f = this.speed;
        float f2 = this.pitch;
        float f3 = f / f2;
        float f4 = this.rate * f2;
        double d2 = f3;
        if (d2 > 1.00001d || d2 < 0.99999d) {
            changeSpeed(f3);
        } else {
            copyToOutput(this.inputBuffer, 0, this.inputFrameCount);
            this.inputFrameCount = 0;
        }
        if (f4 != 1.0f) {
            adjustRate(f4, i);
        }
    }

    private void removePitchFrames(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.pitchBuffer;
        int i2 = this.channelCount;
        System.arraycopy(sArr, i * i2, sArr, 0, (this.pitchFrameCount - i) * i2);
        this.pitchFrameCount -= i;
    }

    private void removeProcessedInputFrames(int i) {
        int i2 = this.inputFrameCount - i;
        short[] sArr = this.inputBuffer;
        int i3 = this.channelCount;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.inputFrameCount = i2;
    }

    private int skipPitchPeriod(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.remainingInputToCopyFrameCount = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i3);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        overlapAdd(i3, this.channelCount, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount, sArr, i, sArr, i + i2);
        this.outputFrameCount += i3;
        return i3;
    }

    public int getFramesAvailable() {
        return this.outputFrameCount;
    }

    public void queueEndOfStream() {
        int i;
        int i2 = this.inputFrameCount;
        float f = this.speed;
        float f2 = this.pitch;
        int i3 = this.outputFrameCount + ((int) ((((i2 / (f / f2)) + this.pitchFrameCount) / (this.rate * f2)) + 0.5f));
        this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, i2, (this.maxRequiredFrameCount * 2) + i2);
        int i5 = 0;
        while (true) {
            i = this.maxRequiredFrameCount * 2;
            int i6 = this.channelCount;
            if (i5 >= i * i6) {
                break;
            }
            this.inputBuffer[(i6 * i2) + i5] = 0;
            i5++;
        }
        this.inputFrameCount += i;
        processStreamInput();
        if (this.outputFrameCount > i3) {
            this.outputFrameCount = i3;
        }
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public Sonic(int i, int i2, float f, float f2, int i3) {
        this.inputSampleRateHz = i;
        this.channelCount = i2;
        this.speed = f;
        this.pitch = f2;
        this.rate = i / i3;
        this.minPeriod = i / MAXIMUM_PITCH;
        int i5 = i / 65;
        this.maxPeriod = i5;
        int i6 = i5 * 2;
        this.maxRequiredFrameCount = i6;
        this.downSampleBuffer = new short[i6];
        int i7 = i6 * i2;
        this.inputBuffer = new short[i7];
        this.outputBuffer = new short[i7];
        this.pitchBuffer = new short[i7];
    }

    public void getOutput(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.channelCount, this.outputFrameCount);
        shortBuffer.put(this.outputBuffer, 0, this.channelCount * iMin);
        int i = this.outputFrameCount - iMin;
        this.outputFrameCount = i;
        short[] sArr = this.outputBuffer;
        int i2 = this.channelCount;
        System.arraycopy(sArr, iMin * i2, sArr, 0, i * i2);
    }

    public void queueInput(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i = this.channelCount;
        int i2 = iRemaining / i;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.inputBuffer, this.inputFrameCount, i2);
        this.inputBuffer = sArrEnsureSpaceForAdditionalFrames;
        shortBuffer.get(sArrEnsureSpaceForAdditionalFrames, this.inputFrameCount * this.channelCount, ((i * i2) * 2) / 2);
        this.inputFrameCount += i2;
        processStreamInput();
    }
}
