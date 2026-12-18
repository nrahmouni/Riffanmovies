package com.explorestack.protobuf;

import com.explorestack.protobuf.MessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class AbstractParser<MessageType extends MessageLite> implements Parser<MessageType> {
    private static final ExtensionRegistryLite EMPTY_REGISTRY = ExtensionRegistryLite.getEmptyRegistry();

    private MessageType checkMessageInitialized(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw newUninitializedMessageException(messagetype).asInvalidProtocolBufferException().setUnfinishedMessage(messagetype);
    }

    private UninitializedMessageException newUninitializedMessageException(MessageType messagetype) {
        return messagetype instanceof AbstractMessageLite ? ((AbstractMessageLite) messagetype).newUninitializedMessageException() : new UninitializedMessageException(messagetype);
    }

    /* JADX INFO: renamed from: parseDelimitedFrom, reason: from bridge method before code generation */
    public MessageType m4parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(m18parsePartialDelimitedFrom(inputStream, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: from bridge method before code generation */
    public MessageType m18parsePartialDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            return (MessageType) m23parsePartialFrom((InputStream) new AbstractMessageLite.Builder.LimitedInputStream(inputStream, CodedInputStream.readRawVarint32(i, inputStream)), extensionRegistryLite);
        } catch (IOException e) {
            throw new InvalidProtocolBufferException(e);
        }
    }

    /* JADX INFO: renamed from: parseDelimitedFrom, reason: from bridge method before code generation */
    public MessageType m3parseDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) m4parseDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: from bridge method before code generation */
    public MessageType m17parsePartialDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) m18parsePartialDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m21parsePartialFrom(CodedInputStream codedInputStream) throws InvalidProtocolBufferException {
        return (MessageType) parsePartialFrom(codedInputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m20parsePartialFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            CodedInputStream codedInputStreamNewCodedInput = byteString.newCodedInput();
            MessageType messagetype = (MessageType) parsePartialFrom(codedInputStreamNewCodedInput, extensionRegistryLite);
            try {
                codedInputStreamNewCodedInput.checkLastTagWas(0);
                return messagetype;
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(messagetype);
            }
        } catch (InvalidProtocolBufferException e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m8parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized((MessageLite) parsePartialFrom(codedInputStream, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m7parseFrom(CodedInputStream codedInputStream) throws InvalidProtocolBufferException {
        return (MessageType) m8parseFrom(codedInputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m6parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(m20parsePartialFrom(byteString, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m5parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MessageType) m6parseFrom(byteString, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m19parsePartialFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MessageType) m20parsePartialFrom(byteString, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m12parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(byteBuffer);
            MessageLite messageLite = (MessageLite) parsePartialFrom(codedInputStreamNewInstance, extensionRegistryLite);
            try {
                codedInputStreamNewInstance.checkLastTagWas(0);
                return (MessageType) checkMessageInitialized(messageLite);
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(messageLite);
            }
        } catch (InvalidProtocolBufferException e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m26parsePartialFrom(byte[] bArr, int i, int i2, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(bArr, i, i2);
            MessageType messagetype = (MessageType) parsePartialFrom(codedInputStreamNewInstance, extensionRegistryLite);
            try {
                codedInputStreamNewInstance.checkLastTagWas(0);
                return messagetype;
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(messagetype);
            }
        } catch (InvalidProtocolBufferException e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m25parsePartialFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return (MessageType) m26parsePartialFrom(bArr, i, i2, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m11parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MessageType) m12parseFrom(byteBuffer, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m27parsePartialFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) m26parsePartialFrom(bArr, 0, bArr.length, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m15parseFrom(byte[] bArr, int i, int i2, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(m26parsePartialFrom(bArr, i, i2, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m24parsePartialFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessageType) m26parsePartialFrom(bArr, 0, bArr.length, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m14parseFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return (MessageType) m15parseFrom(bArr, i, i2, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m23parsePartialFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(inputStream);
        MessageType messagetype = (MessageType) parsePartialFrom(codedInputStreamNewInstance, extensionRegistryLite);
        try {
            codedInputStreamNewInstance.checkLastTagWas(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(messagetype);
        }
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m16parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) m15parseFrom(bArr, 0, bArr.length, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m13parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessageType) m16parseFrom(bArr, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m10parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(m23parsePartialFrom(inputStream, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m9parseFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) m10parseFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m22parsePartialFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) m23parsePartialFrom(inputStream, EMPTY_REGISTRY);
    }
}
