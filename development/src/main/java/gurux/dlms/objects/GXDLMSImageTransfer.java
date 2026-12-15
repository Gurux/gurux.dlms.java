//
// --------------------------------------------------------------------------
//  Gurux Ltd
// 
//
//
// Filename:        $HeadURL$
//
// Version:         $Revision$,
//                  $Date$
//                  $Author$
//
// Copyright (c) Gurux Ltd
//
//---------------------------------------------------------------------------
//
//  DESCRIPTION
//
// This file is a part of Gurux Device Framework.
//
// Gurux Device Framework is Open Source software; you can redistribute it
// and/or modify it under the terms of the GNU General Public License 
// as published by the Free Software Foundation; version 2 of the License.
// Gurux Device Framework is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of 
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. 
// See the GNU General Public License for more details.
//
// More information of Gurux products: https://www.gurux.org
//
// This code is licensed under the GNU General Public License v2. 
// Full text may be retrieved at http://www.gnu.org/licenses/gpl-2.0.txt
//---------------------------------------------------------------------------

package gurux.dlms.objects;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.xml.stream.XMLStreamException;

import gurux.dlms.GXBitString;
import gurux.dlms.GXByteBuffer;
import gurux.dlms.GXDLMSClient;
import gurux.dlms.GXDLMSSettings;
import gurux.dlms.ValueEventArgs;
import gurux.dlms.enums.DataType;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.ObjectType;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.objects.enums.ImageTransferStatus;

/**
 * Online help: <br>
 * https://www.gurux.fi/Gurux.DLMS.Objects.GXDLMSImageTransfer
 */
public class GXDLMSImageTransfer extends GXDLMSObject implements IGXDLMSBase {
    private long imageSize;
    private Hashtable<Long, Object> imageData = new Hashtable<Long, Object>();
    private java.nio.file.Path storageDirectory;
    private long maximumImageSize;
    private byte[] transferIdentifier;
    private java.util.function.BiPredicate<java.io.File,Long> verifyImage,activateImage;
    private java.nio.file.Path imagePath(){return storageDirectory.resolve("image.bin");}
    /**
     * Configures bounded durable staging and application-owned verification and activation hooks.
     * @param directory Directory for the staged image and transfer checkpoint.
     * @param maximumSize Maximum image size in bytes.
     * @param verify Callback that verifies the staged file and its size.
     * @param activate Callback that activates the verified file.
     * @throws java.io.IOException if the storage directory or transfer checkpoint cannot be read or created.
     */
    public void configureStorage(java.io.File directory,long maximumSize,java.util.function.BiPredicate<java.io.File,Long> verify,java.util.function.BiPredicate<java.io.File,Long> activate)throws java.io.IOException {
        if(directory==null || maximumSize<1 || maximumSize>Integer.MAX_VALUE || imageBlockSize<1)throw new IllegalArgumentException("Invalid image storage bounds.");
        storageDirectory=directory.toPath().toAbsolutePath();maximumImageSize=maximumSize;verifyImage=verify;activateImage=activate;java.nio.file.Files.createDirectories(storageDirectory);
        java.nio.file.Path path=storageDirectory.resolve("transfer.bin");if(!java.nio.file.Files.exists(path))return;
        try(java.io.DataInputStream input=new java.io.DataInputStream(java.nio.file.Files.newInputStream(path))) {
            if(input.readInt()!=0x47584954)throw new java.io.IOException("Invalid checkpoint magic.");
            long size=input.readLong(),block=input.readLong();int length=input.readInt();
            if(size<1 || size>maximumSize || block!=imageBlockSize || length<1 || length>255)throw new java.io.IOException("Invalid checkpoint bounds.");
            byte[] id=new byte[length];input.readFully(id);int count=input.readInt();
            if(count!=(size+block-1)/block)throw new java.io.IOException("Invalid bitmap length.");
            byte[] bits=new byte[count];input.readFully(bits);String bitmap=new String(bits,java.nio.charset.StandardCharsets.US_ASCII);int status=input.readUnsignedByte();
            if(!bitmap.matches("[01]*") || status>=ImageTransferStatus.values().length || !java.nio.file.Files.exists(imagePath()) || java.nio.file.Files.size(imagePath())!=size)throw new java.io.IOException("Invalid checkpoint data.");
            imageSize=size;transferIdentifier=id;imageTransferredBlocksStatus=bitmap;imageTransferStatus=ImageTransferStatus.values()[status];updateFirstHole();updateActivateInfo();
        }
    }
    private void updateFirstHole(){int first=imageTransferredBlocksStatus.indexOf('0');imageFirstNotTransferredBlockNumber=first<0 ? imageTransferredBlocksStatus.length():first;}
    private void updateActivateInfo(){GXDLMSImageActivateInfo info=new GXDLMSImageActivateInfo();info.setIdentification(transferIdentifier.clone());info.setSize(imageSize);imageActivateInfo=new GXDLMSImageActivateInfo[]{info};}
    private void saveTransfer()throws java.io.IOException {
        java.nio.file.Path path=storageDirectory.resolve("transfer.bin"),temporary=storageDirectory.resolve("transfer.bin.tmp");
        try(java.io.FileOutputStream file=new java.io.FileOutputStream(temporary.toFile());java.io.DataOutputStream output=new java.io.DataOutputStream(file)) {
            output.writeInt(0x47584954);output.writeLong(imageSize);output.writeLong(imageBlockSize);output.writeInt(transferIdentifier.length);output.write(transferIdentifier);
            output.writeInt(imageTransferredBlocksStatus.length());output.write(imageTransferredBlocksStatus.getBytes(java.nio.charset.StandardCharsets.US_ASCII));output.writeByte(imageTransferStatus.ordinal());output.flush();file.getFD().sync();
        }
        java.nio.file.Files.move(temporary,path,java.nio.file.StandardCopyOption.REPLACE_EXISTING,java.nio.file.StandardCopyOption.ATOMIC_MOVE);
    }
    private byte[] invokeStoredImage(ValueEventArgs e) {
        if(!imageTransferEnabled || storageDirectory==null){e.setError(ErrorCode.READ_WRITE_DENIED);return null;}
        try {
            List<?> value=e.getParameters() instanceof List<?> ? (List<?>)e.getParameters():null;
            if(e.getIndex()==1) {
                if(value==null || value.size()!=2 || !(value.get(0) instanceof byte[]) || !(value.get(1) instanceof Number))throw new IllegalArgumentException();
                byte[] id=(byte[])value.get(0);long size=((Number)value.get(1)).longValue();
                if(id.length<1 || id.length>255 || size<1 || size>maximumImageSize || imageBlockSize<1)throw new IllegalArgumentException();
                if(Arrays.equals(id,transferIdentifier) && size==imageSize && imageTransferStatus==ImageTransferStatus.IMAGE_TRANSFER_INITIATED)return null;
                try(java.io.RandomAccessFile file=new java.io.RandomAccessFile(imagePath().toFile(),"rw")){file.setLength(size);file.getFD().sync();}
                transferIdentifier=id.clone();imageSize=size;char[] bits=new char[(int)((size+imageBlockSize-1)/imageBlockSize)];Arrays.fill(bits,'0');imageTransferredBlocksStatus=new String(bits);imageFirstNotTransferredBlockNumber=0;
                imageTransferStatus=ImageTransferStatus.IMAGE_TRANSFER_INITIATED;updateActivateInfo();saveTransfer();
            }else if(e.getIndex()==2) {
                if(imageTransferStatus!=ImageTransferStatus.IMAGE_TRANSFER_INITIATED || value==null || value.size()!=2 || !(value.get(0) instanceof Number) || !(value.get(1) instanceof byte[]))throw new IllegalArgumentException();
                long index=((Number)value.get(0)).longValue();byte[] block=(byte[])value.get(1);
                if(index<0 || index>=imageTransferredBlocksStatus.length() || block.length!=Math.min(imageBlockSize,imageSize-index*imageBlockSize))throw new IllegalArgumentException();
                try(java.io.RandomAccessFile file=new java.io.RandomAccessFile(imagePath().toFile(),"rw")) {
                    file.seek(index*imageBlockSize);
                    if(imageTransferredBlocksStatus.charAt((int)index)=='1'){byte[] previous=new byte[block.length];file.readFully(previous);if(!Arrays.equals(previous,block))throw new IllegalArgumentException();}
                    else {file.write(block);file.getFD().sync();}
                }
                char[] bits=imageTransferredBlocksStatus.toCharArray();bits[(int)index]='1';imageTransferredBlocksStatus=new String(bits);updateFirstHole();saveTransfer();
            }else if(e.getIndex()==3) {
                if(transferIdentifier==null || imageTransferredBlocksStatus.indexOf('0')>=0 || verifyImage==null)throw new IllegalArgumentException();
                imageTransferStatus=ImageTransferStatus.IMAGE_VERIFICATION_INITIATED;saveTransfer();boolean ok=verifyImage.test(imagePath().toFile(),imageSize);
                imageTransferStatus=ok ? ImageTransferStatus.IMAGE_VERIFICATION_SUCCESSFUL:ImageTransferStatus.IMAGE_VERIFICATION_FAILED;saveTransfer();if(!ok)e.setError(ErrorCode.READ_WRITE_DENIED);
            }else if(e.getIndex()==4) {
                if(imageTransferStatus!=ImageTransferStatus.IMAGE_VERIFICATION_SUCCESSFUL || activateImage==null)throw new IllegalArgumentException();
                imageTransferStatus=ImageTransferStatus.IMAGE_ACTIVATION_INITIATED;saveTransfer();boolean ok=activateImage.test(imagePath().toFile(),imageSize);
                imageTransferStatus=ok ? ImageTransferStatus.IMAGE_ACTIVATION_SUCCESSFUL:ImageTransferStatus.IMAGE_ACTIVATION_FAILED;saveTransfer();if(!ok)e.setError(ErrorCode.READ_WRITE_DENIED);
            }else e.setError(ErrorCode.READ_WRITE_DENIED);
        }catch(Exception ex){e.setError(ErrorCode.READ_WRITE_DENIED);}
        return null;
    }

    private long imageBlockSize;
    private String imageTransferredBlocksStatus;
    private long imageFirstNotTransferredBlockNumber;
    private boolean imageTransferEnabled;
    private ImageTransferStatus imageTransferStatus;
    private GXDLMSImageActivateInfo[] imageActivateInfo;

    /**
     * Constructor.
     */
    public GXDLMSImageTransfer() {
        this("0.0.44.0.0.255", 0);
    }

    /**
     * Constructor.
     * 
     * @param ln
     *            Logical Name of the object.
     */
    public GXDLMSImageTransfer(final String ln) {
        this(ln, 0);
    }

    /**
     * Constructor.
     * 
     * @param ln
     *            Logical Name of the object.
     * @param sn
     *            Short Name of the object.
     */
    public GXDLMSImageTransfer(final String ln, final int sn) {
        super(ObjectType.IMAGE_TRANSFER, ln, sn);
        imageBlockSize = 200;
        imageFirstNotTransferredBlockNumber = 0;
        imageTransferEnabled = true;
        imageActivateInfo = new GXDLMSImageActivateInfo[0];
        imageTransferStatus = ImageTransferStatus.IMAGE_TRANSFER_NOT_INITIATED;
    }

    /**
     * Returns the image block size.
     * @return Holds the ImageBlockSize, expressed in octets, which can be
     *         handled by the server.
     */
    public final long getImageBlockSize() {
        return imageBlockSize;
    }

    /**
     * Sets the image block size.
     * @param value
     *            Holds the ImageBlockSize, expressed in octets, which can be
     *            handled by the server.
     */
    public final void setImageBlockSize(final long value) {
        imageBlockSize = value;
    }

    /**
     * Returns the image transferred blocks status.
     * @return Provides information about the transfer status of each
     *         ImageBlock. Each bit in the bit-string provides information about
     *         one individual ImageBlock.
     */
    public final String getImageTransferredBlocksStatus() {
        return imageTransferredBlocksStatus;
    }

    /**
     * Sets the image transferred blocks status.
     * @param value
     *            Provides information about the transfer status of each
     *            ImageBlock. Each bit in the bit-string provides information
     *            about one individual ImageBlock.
     */
    public final void setImageTransferredBlocksStatus(final String value) {
        imageTransferredBlocksStatus = value;
    }

    /**
     * Returns the image first not transferred block number.
     * @return Provides the ImageBlockNumber of the first ImageBlock not
     *         transferred. NOTE If the Image is complete, the value returned
     *         should be above the number of blocks calculated from the Image
     *         size and the ImageBlockSize
     */
    public final long getImageFirstNotTransferredBlockNumber() {
        return imageFirstNotTransferredBlockNumber;
    }

    /**
     * Sets the image first not transferred block number.
     * @param value
     *            Provides the ImageBlockNumber of the first ImageBlock not
     *            transferred. NOTE If the Image is complete, the value returned
     *            should be above the number of blocks calculated from the Image
     *            size and the ImageBlockSize
     */
    public final void setImageFirstNotTransferredBlockNumber(final long value) {
        imageFirstNotTransferredBlockNumber = value;
    }

    /**
     * Returns the image transfer enabled.
     * @return Controls enabling the Image transfer process. The method can be
     *         invoked successfully only if the value of this attribute is true.
     */
    public final boolean getImageTransferEnabled() {
        return imageTransferEnabled;
    }

    /**
     * Sets the image transfer enabled.
     * @param value
     *            Controls enabling the Image transfer process. The method can
     *            be invoked successfully only if the value of this attribute is
     *            true.
     */
    public final void setImageTransferEnabled(final boolean value) {
        imageTransferEnabled = value;
    }

    /**
     * Returns the image transfer status.
     * @return Holds the status of the Image transfer process.
     */
    public final ImageTransferStatus getImageTransferStatus() {
        return imageTransferStatus;
    }

    /**
     * Sets the image transfer status.
     * @param value
     *            Holds the status of the Image transfer process.
     */
    public final void setImageTransferStatus(final ImageTransferStatus value) {
        imageTransferStatus = value;
    }

    /**
     * Returns the image activate info.
     * @return Holds the images available to activated.
     */
    public final GXDLMSImageActivateInfo[] getImageActivateInfo() {
        return imageActivateInfo;
    }

    /**
     * Sets the image activate info.
     * @param value
     *            Holds the images available to activated.
     */
    public final void setImageActivateInfo(final GXDLMSImageActivateInfo[] value) {
        imageActivateInfo = value;
    }

    @Override
    public final Object[] getValues() {
        return new Object[] { getLogicalName(), getImageBlockSize(), getImageTransferredBlocksStatus(),
                getImageFirstNotTransferredBlockNumber(), getImageTransferEnabled(), getImageTransferStatus(),
                getImageActivateInfo() };
    }

    @Override
    public final int[] getAttributeIndexToRead(final boolean all) {
        java.util.ArrayList<Integer> attributes = new java.util.ArrayList<Integer>();
        // LN is static and read only once.
        if (all || getLogicalName() == null || getLogicalName().compareTo("") == 0) {
            attributes.add(1);
        }
        // ImageBlockSize
        if (all || !isRead(2)) {
            attributes.add(2);
        }
        // ImageTransferredBlocksStatus
        if (all || !isRead(3)) {
            attributes.add(3);
        }
        // ImageFirstNotTransferredBlockNumber
        if (all || !isRead(4)) {
            attributes.add(4);
        }
        // ImageTransferEnabled
        if (all || !isRead(5)) {
            attributes.add(5);
        }
        // ImageTransferStatus
        if (all || !isRead(6)) {
            attributes.add(6);
        }
        // ImageActivateInfo
        if (all || !isRead(7)) {
            attributes.add(7);
        }
        return GXDLMSObjectHelpers.toIntArray(attributes);
    }

    @Override
    public final int getAttributeCount() {
        return 7;
    }

    @Override
    public final int getMethodCount() {
        return 4;
    }

    @Override
    public final byte[] invoke(final GXDLMSSettings settings, final ValueEventArgs e) {
        return invokeStoredImage(e);
    }

    @Override
    public final DataType getDataType(final int index) {
        if (index == 1) {
            return DataType.OCTET_STRING;
        }
        if (index == 2) {
            return DataType.UINT32;
        }
        if (index == 3) {
            return DataType.BITSTRING;
        }
        if (index == 4) {
            return DataType.UINT32;
        }
        if (index == 5) {
            return DataType.BOOLEAN;
        }
        if (index == 6) {
            return DataType.ENUM;
        }
        if (index == 7) {
            return DataType.ARRAY;
        }
        throw new IllegalArgumentException("getDataType failed. Invalid attribute index.");
    }

    private Object getImageActivateInfo(GXDLMSSettings settings) {
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8((byte) DataType.ARRAY.getValue());
        // ImageActivateInfo is returned only after verification is succeeded.
        if (imageTransferStatus != ImageTransferStatus.IMAGE_VERIFICATION_SUCCESSFUL || imageActivateInfo == null) {
            data.setUInt8(0); // Count
        } else {
            data.setUInt8((byte) imageActivateInfo.length); // Count
            for (GXDLMSImageActivateInfo it : imageActivateInfo) {
                data.setUInt8((byte) DataType.STRUCTURE.getValue());
                // Item count.
                data.setUInt8((byte) 3);
                GXCommon.setData(settings, data, DataType.UINT32, it.getSize());
                GXCommon.setData(settings, data, DataType.OCTET_STRING, it.getIdentification());
                GXCommon.setData(settings, data, DataType.OCTET_STRING, it.getSignature());
            }
        }
        return data.array();
    }

    /*
     * Returns value of given attribute.
     */
    @Override
    public final Object getValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() == 1) {
            return GXCommon.logicalNameToBytes(getLogicalName());
        }
        if (e.getIndex() == 2) {
            return getImageBlockSize();
        }
        if (e.getIndex() == 3) {
            return imageTransferredBlocksStatus;
        }
        if (e.getIndex() == 4) {
            return getImageFirstNotTransferredBlockNumber();
        }
        if (e.getIndex() == 5) {
            return getImageTransferEnabled();
        }
        if (e.getIndex() == 6) {
            return getImageTransferStatus().ordinal();
        }
        if (e.getIndex() == 7) {
            return getImageActivateInfo(settings);
        }
        e.setError(ErrorCode.READ_WRITE_DENIED);
        return null;
    }

    /*
     * Set value of given attribute.
     */
    @Override
    public final void setValue(final GXDLMSSettings settings, final ValueEventArgs e) {
        if (e.getIndex() == 1) {
            setLogicalName(GXCommon.toLogicalName(e.getValue()));
        } else if (e.getIndex() == 2) {
            if (e.getValue() == null) {
                setImageBlockSize(0);
            } else {
                setImageBlockSize(((Number) e.getValue()).intValue());
            }
        } else if (e.getIndex() == 3) {
            if (e.getValue() instanceof GXBitString) {
                imageTransferredBlocksStatus = ((GXBitString) e.getValue()).toString();
            } else {
                imageTransferredBlocksStatus = String.valueOf(e.getValue());
            }
        } else if (e.getIndex() == 4) {
            if (e.getValue() == null) {
                setImageFirstNotTransferredBlockNumber(0);
            } else {
                setImageFirstNotTransferredBlockNumber(((Number) e.getValue()).intValue());
            }
        } else if (e.getIndex() == 5) {
            if (e.getValue() == null) {
                setImageTransferEnabled(false);
            } else {
                setImageTransferEnabled(((Boolean) e.getValue()).booleanValue());
            }
        } else if (e.getIndex() == 6) {
            if (e.getValue() == null) {
                setImageTransferStatus(ImageTransferStatus.IMAGE_TRANSFER_NOT_INITIATED);
            } else {
                setImageTransferStatus(ImageTransferStatus.values()[((Number) e.getValue()).intValue()]);
            }
        } else if (e.getIndex() == 7) {
            imageActivateInfo = new GXDLMSImageActivateInfo[0];
            if (e.getValue() != null) {
                List<GXDLMSImageActivateInfo> list = new ArrayList<GXDLMSImageActivateInfo>();
                for (Object it : (List<?>) e.getValue()) {
                    GXDLMSImageActivateInfo item = new GXDLMSImageActivateInfo();
                    item.setSize(((Number) ((List<?>) it).get(0)).longValue());
                    item.setIdentification((byte[]) ((List<?>) it).get(1));
                    item.setSignature((byte[]) ((List<?>) it).get(2));
                    list.add(item);
                }
                imageActivateInfo = list.toArray(new GXDLMSImageActivateInfo[list.size()]);
            }
        } else {
            e.setError(ErrorCode.READ_WRITE_DENIED);
        }
    }

    /**
     * Starts a transfer for the specified image.
     * @param client Client that builds the request.
     * @param imageIdentifier Image identifier.
     * @param forImageSize For image size.
     * @return Encoded request frames to send to the meter.
     * @throws InvalidKeyException if the key is invalid for the selected algorithm.
     * @throws NoSuchAlgorithmException if the requested algorithm is unavailable.
     * @throws NoSuchPaddingException if the requested padding scheme is unavailable.
     * @throws InvalidAlgorithmParameterException if the algorithm parameters are invalid.
     * @throws IllegalBlockSizeException if the input length is invalid for the block cipher.
     * @throws BadPaddingException if the decrypted data has invalid padding.
     * @throws SignatureException if the message signature cannot be generated or verified.
     */
    public final byte[][] imageTransferInitiate(final GXDLMSClient client, final String imageIdentifier,
            final long forImageSize) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return imageTransferInitiate(client, GXCommon.getBytes(imageIdentifier), forImageSize);
    }

    /**
     * Starts a transfer for the specified image.
     * @param client Client that builds the request.
     * @param imageIdentifier Image identifier.
     * @param forImageSize For image size.
     * @return Encoded request frames to send to the meter.
     * @throws InvalidKeyException if the key is invalid for the selected algorithm.
     * @throws NoSuchAlgorithmException if the requested algorithm is unavailable.
     * @throws NoSuchPaddingException if the requested padding scheme is unavailable.
     * @throws InvalidAlgorithmParameterException if the algorithm parameters are invalid.
     * @throws IllegalBlockSizeException if the input length is invalid for the block cipher.
     * @throws BadPaddingException if the decrypted data has invalid padding.
     * @throws SignatureException if the message signature cannot be generated or verified.
     */
    public final byte[][] imageTransferInitiate(final GXDLMSClient client, final byte[] imageIdentifier,
            final long forImageSize) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        if (imageBlockSize == 0) {
            throw new IllegalArgumentException("Invalid image block size.");
        }
        if (imageBlockSize > client.getMaxReceivePDUSize()) {
            throw new IllegalArgumentException("Image block size is bigger than max PDU size.");
        }
        GXByteBuffer data = new GXByteBuffer();
        data.setUInt8(DataType.STRUCTURE.getValue());
        data.setUInt8(2);
        GXCommon.setData(null, data, DataType.OCTET_STRING, imageIdentifier);
        GXCommon.setData(null, data, DataType.UINT32, forImageSize);
        return client.method(this, 1, data.array(), DataType.ARRAY);
    }

    /**
     * Returns image blocks to send to the meter.
     * 
     * @param image
     *            Image.
     * @return Sent blocks.
     */
    public List<byte[]> getImageBlocks(final byte[] image) {
        int cnt = (int) (image.length / imageBlockSize);
        if (image.length % imageBlockSize != 0) {
            ++cnt;
        }
        List<byte[]> packets = new ArrayList<byte[]>();
        for (int pos = 0; pos != cnt; ++pos) {
            GXByteBuffer data = new GXByteBuffer();
            data.setUInt8(DataType.STRUCTURE.getValue());
            data.setUInt8(2);
            GXCommon.setData(null, data, DataType.UINT32, pos);
            byte[] tmp;
            int bytes = (int) (image.length - ((pos + 1) * imageBlockSize));
            // If last packet
            if (bytes < 0) {
                bytes = (int) (image.length - (pos * imageBlockSize));
                tmp = new byte[bytes];
                System.arraycopy(image, (int) (pos * imageBlockSize), tmp, 0, bytes);
            } else {
                tmp = new byte[(int) imageBlockSize];
                System.arraycopy(image, (int) (pos * imageBlockSize), tmp, 0, (int) imageBlockSize);
            }
            GXCommon.setData(null, data, DataType.OCTET_STRING, tmp);
            packets.add(data.array());
        }
        return packets;
    }

    /**
     * Move image to the meter.
     * 
     * @param client
     *            DLMS Client.
     * @param image
     *            Image
     * @param imageBlockCount
     *            Total number of blocks to send.
     * @return DLMS frames that are send to the meter.
     * @throws NoSuchPaddingException
     *             No such padding exception.
     * @throws NoSuchAlgorithmException
     *             No such algorithm exception.
     * @throws InvalidAlgorithmParameterException
     *             Invalid algorithm parameter exception.
     * @throws InvalidKeyException
     *             Invalid key exception.
     * @throws BadPaddingException
     *             Bad padding exception.
     * @throws IllegalBlockSizeException
     *             Illegal block size exception.
     * @throws SignatureException
     *             Signature exception.
     */
    public final byte[][] imageBlockTransfer(final GXDLMSClient client, final byte[] image, final int[] imageBlockCount)
            throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return imageBlockTransfer(client, image, 0, imageBlockCount);
    }

    /**
     * Move image to the meter.
     * 
     * @param client
     *            DLMS Client.
     * @param image
     *            Image
     * @param index
     *            Zero based index from which blocks are send.
     * @param imageBlockCount
     *            Total number of blocks to send.
     * @return DLMS frames that are send to the meter.
     * @throws NoSuchPaddingException
     *             No such padding exception.
     * @throws NoSuchAlgorithmException
     *             No such algorithm exception.
     * @throws InvalidAlgorithmParameterException
     *             Invalid algorithm parameter exception.
     * @throws InvalidKeyException
     *             Invalid key exception.
     * @throws BadPaddingException
     *             Bad padding exception.
     * @throws IllegalBlockSizeException
     *             Illegal block size exception.
     * @throws SignatureException
     *             Signature exception.
     */
    public final byte[][] imageBlockTransfer(final GXDLMSClient client, final byte[] image, final int index,
            final int[] imageBlockCount) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {

        if (index < 0) {
            throw new IllegalArgumentException("Index is zero based value.");
        }
        List<byte[]> blocks = getImageBlocks(image);
        if (imageBlockCount != null) {
            imageBlockCount[0] = blocks.size();
        }
        if (index >= blocks.size()) {
            throw new IllegalArgumentException("Image start index is higher than image block count");
        }
        List<byte[]> packets = new ArrayList<byte[]>();
        int i = index;
        for (byte[] it : blocks) {
            if (i == 0) {
                packets.addAll(Arrays.asList(client.method(this, 2, it, DataType.ARRAY)));
            } else {
                --i;
            }
        }
        return packets.toArray(new byte[packets.size()][]);
    }

    /**
     * Send image to the meter using blocks states.
     * 
     * @param client
     *            DLMS Client.
     * @param image
     *            Image
     * @param blocksStatus
     *            Block states in the bit string.
     * @param imageBlockCount
     *            Total number of blocks to send.
     * @return DLMS frames that are send to the meter.
     * @throws NoSuchPaddingException
     *             No such padding exception.
     * @throws NoSuchAlgorithmException
     *             No such algorithm exception.
     * @throws InvalidAlgorithmParameterException
     *             Invalid algorithm parameter exception.
     * @throws InvalidKeyException
     *             Invalid key exception.
     * @throws BadPaddingException
     *             Bad padding exception.
     * @throws IllegalBlockSizeException
     *             Illegal block size exception.
     * @throws SignatureException
     *             Signature exception.
     */
    public byte[][] imageBlockTransfer(final GXDLMSClient client, final byte[] image, final String blocksStatus,
            final int[] imageBlockCount) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        List<byte[]> packets = new ArrayList<byte[]>();
        List<byte[]> blocks = getImageBlocks(image);
        if (imageBlockCount != null) {
            imageBlockCount[0] = blocks.size();
        }
        if (blocksStatus == null || blocksStatus.length() < blocks.size()) {
            throw new IllegalArgumentException("Image start index is higher than image block count");
        }
        int index = 0;
        byte[] status = blocksStatus.getBytes();
        for (byte[] it : blocks) {
            if (blocksStatus == null || blocksStatus.length() < index || status[index] != '1') {
                packets.addAll(Arrays.asList(client.method(this, 2, it, DataType.ARRAY)));
            } else {
                ++index;
            }
        }
        return packets.toArray(new byte[packets.size()][]);
    }

    /**
     * Requests verification of the transferred image.
     * @param client Client that builds the request.
     * @return Encoded request frames to send to the meter.
     * @throws InvalidKeyException if the key is invalid for the selected algorithm.
     * @throws NoSuchAlgorithmException if the requested algorithm is unavailable.
     * @throws NoSuchPaddingException if the requested padding scheme is unavailable.
     * @throws InvalidAlgorithmParameterException if the algorithm parameters are invalid.
     * @throws IllegalBlockSizeException if the input length is invalid for the block cipher.
     * @throws BadPaddingException if the decrypted data has invalid padding.
     * @throws SignatureException if the message signature cannot be generated or verified.
     */
    public final byte[][] imageVerify(final GXDLMSClient client)
            throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return client.method(this, 3, 0, DataType.INT8);
    }

    /**
     * Requests activation of the verified image.
     * @param client Client that builds the request.
     * @return Encoded request frames to send to the meter.
     * @throws InvalidKeyException if the key is invalid for the selected algorithm.
     * @throws NoSuchAlgorithmException if the requested algorithm is unavailable.
     * @throws NoSuchPaddingException if the requested padding scheme is unavailable.
     * @throws InvalidAlgorithmParameterException if the algorithm parameters are invalid.
     * @throws IllegalBlockSizeException if the input length is invalid for the block cipher.
     * @throws BadPaddingException if the decrypted data has invalid padding.
     * @throws SignatureException if the message signature cannot be generated or verified.
     */
    public final byte[][] imageActivate(final GXDLMSClient client)
            throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, SignatureException {
        return client.method(this, 4, 0, DataType.INT8);
    }

    @Override
    public final void load(final GXXmlReader reader) throws XMLStreamException {
        imageBlockSize = reader.readElementContentAsInt("ImageBlockSize");
        imageTransferredBlocksStatus = reader.readElementContentAsString("ImageTransferredBlocksStatus");
        imageFirstNotTransferredBlockNumber = reader.readElementContentAsLong("ImageFirstNotTransferredBlockNumber");
        imageTransferEnabled = reader.readElementContentAsInt("ImageTransferEnabled") != 0;
        imageTransferStatus = ImageTransferStatus.values()[reader.readElementContentAsInt("ImageTransferStatus")];

        List<GXDLMSImageActivateInfo> list = new ArrayList<GXDLMSImageActivateInfo>();
        if (reader.isStartElement("ImageActivateInfo", true)) {
            while (reader.isStartElement("Item", true)) {
                GXDLMSImageActivateInfo it = new GXDLMSImageActivateInfo();
                it.setSize(reader.readElementContentAsULong("Size"));
                it.setIdentification(GXCommon.hexToBytes(reader.readElementContentAsString("Identification")));
                it.setSignature(GXCommon.hexToBytes(reader.readElementContentAsString("Signature")));
                list.add(it);
            }
            reader.readEndElement("ImageActivateInfo");
        }
        imageActivateInfo = list.toArray(new GXDLMSImageActivateInfo[list.size()]);
    }

    @Override
    public final void save(final GXXmlWriter writer) throws XMLStreamException {
        writer.writeElementString("ImageBlockSize", imageBlockSize);
        writer.writeElementString("ImageTransferredBlocksStatus", imageTransferredBlocksStatus);
        writer.writeElementString("ImageFirstNotTransferredBlockNumber", imageFirstNotTransferredBlockNumber);
        writer.writeElementString("ImageTransferEnabled", imageTransferEnabled);
        writer.writeElementString("ImageTransferStatus", imageTransferStatus.ordinal());
        if (imageActivateInfo != null) {
            writer.writeStartElement("ImageActivateInfo");
            for (GXDLMSImageActivateInfo it : imageActivateInfo) {
                writer.writeStartElement("Item");
                writer.writeElementString("Size", it.getSize());
                writer.writeElementString("Identification", GXCommon.toHex(it.getIdentification(), false));
                writer.writeElementString("Signature", GXCommon.toHex(it.getSignature(), false));
                writer.writeEndElement();
            }
            writer.writeEndElement();
        }
    }

    @Override
    public final void postLoad(final GXXmlReader reader) {
        // Not needed for this object.
    }

    @Override
    public String[] getNames() {
        return new String[] { "Logical Name", "Image Block Size", "Image Transferred Blocks Status",
                "Image FirstNot Transferred Block Number", "Image Transfer Enabled", "Image Transfer Status",
                "Image Activate Info" };
    }

    @Override
    public String[] getMethodNames() {
        return new String[] { "Image transfer initiate", "Image block transfer", "Image verify", "Image activate" };
    }
}
