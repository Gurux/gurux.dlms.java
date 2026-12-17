// --------------------------------------------------------------------------
// Gurux Ltd
//
// Copyright (c) Gurux Ltd.
//
// This file is part of Gurux Device Framework.
//
// Commit: $Format:%H$
// Date:   $Format:%cI$
//
// This software is available under either of the following licenses:
//
// 1. GNU General Public License, version 2 only (GPL-2.0-only).
//    See the LICENSE file included with this distribution.
//
// 2. A commercial license granted by Gurux Ltd under a separate written
//    agreement. Use under this option requires a valid commercial license
//    and is governed by the terms of that agreement.
//
// If you have not obtained a commercial license from Gurux Ltd,
// use of this software is governed by GPL-2.0-only.
//
// Commercial licensing: https://www.gurux.fi/
//
// SPDX-License-Identifier: GPL-2.0-only OR LicenseRef-Gurux-Commercial
// --------------------------------------------------------------------------

package gurux.dlms.objects;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

import gurux.dlms.GXArray;
import gurux.dlms.GXDLMSConverter;
import gurux.dlms.GXDLMSTranslator;
import gurux.dlms.GXDate;
import gurux.dlms.GXDateOS;
import gurux.dlms.GXDateTime;
import gurux.dlms.GXDateTimeOS;
import gurux.dlms.GXStructure;
import gurux.dlms.GXTime;
import gurux.dlms.GXTimeOS;
import gurux.dlms.enums.DataType;

/**
 * Read serialized COSEM object from the file.
 */
public class GXXmlReader implements AutoCloseable {
    /**
     * Element name.
     */
    private String elementName;

    private XMLStreamReader reader = null;

    private FileInputStream stream;
    /**
     * Collection of read objects.
     */
    private GXDLMSObjectCollection privateObjects;

    /**
     * Returns the objects.
     * @return Objects.
     */
    public final GXDLMSObjectCollection getObjects() {
        return privateObjects;
    }

    private void setObjects(final GXDLMSObjectCollection value) {
        privateObjects = value;
    }

    @Override
    public final void close() throws Exception {
        if (reader != null) {
            reader.close();
            reader = null;
        }
        if (stream != null) {
            stream.close();
            stream = null;
        }
    }

    /**
     * Constructor.
     * 
     * @param s
     *            Input stream.
     * @throws XMLStreamException
     *             Invalid XML stream.
     */
    public GXXmlReader(final InputStream s) throws XMLStreamException {
        XMLInputFactory xif = XMLInputFactory.newFactory();
        xif.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
        xif.setProperty(XMLInputFactory.SUPPORT_DTD, false);
        reader = xif.createXMLStreamReader(s);
        setObjects(new GXDLMSObjectCollection());
    }

    /**
     * Constructor.
     * 
     * @param filename
     *            File name.
     * @throws XMLStreamException
     *             Invalid XML stream.
     * @throws FileNotFoundException
     *             File not found.
     */
    public GXXmlReader(final String filename) throws XMLStreamException, FileNotFoundException {
        stream = new java.io.FileInputStream(filename);
        XMLInputFactory xif = XMLInputFactory.newFactory();
        xif.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
        xif.setProperty(XMLInputFactory.SUPPORT_DTD, false);
        reader = xif.createXMLStreamReader(stream);
        setObjects(new GXDLMSObjectCollection());
    }

    /**
     * Returns the name.
     * @return Name of current tag.
     */
    public String getName() {
        if (reader.hasName()) {
            elementName = String.valueOf(reader.getName());
        }
        return elementName;
    }

    private void getNext() throws XMLStreamException {
        int type = reader.getEventType();
        while (type == XMLStreamConstants.COMMENT || type == XMLStreamConstants.SPACE
                || type == XMLStreamConstants.CHARACTERS) {
            read();
            type = reader.getEventType();
        }
    }

    /**
     * Checks whether the eof flag is set.
     * @return Whether the check succeeds.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final boolean isEOF() throws XMLStreamException {
        return !reader.hasNext();
    }

    /**
     * Advances to the next XML event.
     * @return Whether the check succeeds.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final boolean read() throws XMLStreamException {
        reader.next();
        return reader.hasNext();
    }

    /**
     * Consumes the closing XML element.
     * @param name Element name.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final void readEndElement(final String name) throws XMLStreamException {
        getNext();
        if (reader.getEventType() == XMLStreamConstants.END_ELEMENT && name.equalsIgnoreCase(getName())) {
            read();
            getNext();
        }
    }

    /**
     * Checks whether the start element flag is set.
     * @param name Element name.
     * @param getNext Get next.
     * @return Whether the check succeeds.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final boolean isStartElement(final String name, final boolean getNext) throws XMLStreamException {
        getNext();
        boolean ret = reader.getEventType() == XMLStreamConstants.START_ELEMENT && name.equalsIgnoreCase(getName());

        if (getNext && (ret || (reader.getEventType() == XMLStreamConstants.END_ELEMENT))) {
            if (reader.getEventType() == XMLStreamConstants.END_ELEMENT) {
                elementName = null;
            }
            if (ret || name.equalsIgnoreCase(getName())) {
                read();
                if (!ret) {
                    ret = isStartElement(name, getNext);
                }
            }
        }
        getNext();
        return ret;
    }

    /**
     * Checks whether the start element flag is set.
     * @return Whether the check succeeds.
     */
    public final boolean isStartElement() {
        return reader.isStartElement();
    }

    /**
     * Returns the attribute.
     * @param index Index of the requested item.
     * @return Attribute.
     */
    public final String getAttribute(final int index) {
        return reader.getAttributeValue(index);
    }

    boolean hasValueType() {
        return reader.isStartElement() && reader.getAttributeValue(null, "Type") != null;
    }

    /**
     * Reads the named XML element as an integer.
     * @param name Element name.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final int readElementContentAsInt(final String name) throws XMLStreamException {
        return readElementContentAsInt(name, 0);
    }

    /**
     * Reads the named XML element as an integer.
     * @param name Element name.
     * @param defaultValue Value used when the element is absent.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final int readElementContentAsInt(final String name, final int defaultValue) throws XMLStreamException {
        getNext();
        if (name.compareToIgnoreCase(getName()) == 0) {
            String str = getText();
            int ret = Integer.parseInt(str);
            return ret;
        }
        return defaultValue;
    }

    /**
     * Reads the named XML element as a long integer.
     * @param name Element name.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final long readElementContentAsLong(final String name) throws XMLStreamException {
        return readElementContentAsLong(name, 0);
    }

    /**
     * Reads the named XML element as a long integer.
     * @param name Element name.
     * @param defaultValue Value used when the element is absent.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final long readElementContentAsLong(final String name, final long defaultValue) throws XMLStreamException {
        getNext();
        if (name.compareToIgnoreCase(getName()) == 0) {
            String str = getText();
            long ret = Long.parseLong(str);
            return ret;
        }
        return defaultValue;
    }

    /**
     * Reads the named XML element as an unsigned long integer.
     * @param name Element name.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final long readElementContentAsULong(final String name) throws XMLStreamException {
        return readElementContentAsULong(name, 0);
    }

    /**
     * Reads the named XML element as an unsigned long integer.
     * @param name Element name.
     * @param defaultValue Value used when the element is absent.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final long readElementContentAsULong(final String name, final long defaultValue) throws XMLStreamException {
        getNext();
        if (name.compareToIgnoreCase(getName()) == 0) {
            String str = getText();
            long ret = Long.parseLong(str);
            return ret;
        }
        return defaultValue;
    }

    /**
     * Reads the named XML element as double.
     * @param name Element name.
     * @param defaultValue Value used when the element is absent.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final double readElementContentAsDouble(final String name, final double defaultValue)
            throws XMLStreamException {
        getNext();
        if (name.compareToIgnoreCase(getName()) == 0) {
            String str = getText();
            double ret = Double.parseDouble(str);
            return ret;
        }
        return defaultValue;
    }

    private List<Object> readArray(final DataType dt) throws XMLStreamException {
        java.util.ArrayList<Object> list;
        if (dt == DataType.ARRAY) {
            list = new GXArray();
        } else if (dt == DataType.STRUCTURE) {
            list = new GXStructure();
        } else {
            list = new ArrayList<Object>();
        }
        while (isStartElement("Item", false)) {
            list.add(readElementContentAsObject("Item", null, null, 0));
        }
        return list;
    }

    /**
     * Reads the named XML element as a typed value.
     * @param name Element name.
     * @param defaultValue Value used when the element is absent.
     * @param obj COSEM object.
     * @param index Index of the requested item.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final Object readElementContentAsObject(final String name, final Object defaultValue, final GXDLMSObject obj,
            final int index) throws XMLStreamException {
        getNext();
        if (name.compareToIgnoreCase(getName()) == 0) {
            Object ret = null;
            String str = getAttribute(0);
            DataType uiType;
            DataType dt;
            if (str == null || str.isEmpty()) {
                dt = DataType.NONE;
            } else {
                dt = DataType.forValue(Integer.parseInt(str));
                if (obj != null) {
                    obj.setDataType(index, dt);
                }
            }
            if (reader.getAttributeCount() > 1) {
                str = getAttribute(1);
                uiType = DataType.forValue(Integer.parseInt(str));
            } else {
                uiType = dt;
            }
            if (obj != null && obj.getUIDataType(index) == DataType.NONE) {
                obj.setUIDataType(index, uiType);
            }
            if (dt == DataType.ARRAY || dt == DataType.STRUCTURE) {
                read();
                getNext();
                ret = readArray(dt);
                readEndElement(name);
                return ret;
            } else {
                str = getText();
                switch (uiType) {
                case OCTET_STRING:
                    if (!str.isEmpty()) {
                        ret = GXDLMSTranslator.hexToBytes(str);
                    }
                    break;
                case DATETIME:
                    if (!str.isEmpty()) {
                        if (dt == DataType.OCTET_STRING) {
                            ret = new GXDateTimeOS(str, Locale.ROOT);
                        } else {
                            ret = new GXDateTime(str, Locale.ROOT);
                        }
                    }
                    break;
                case DATE:
                    if (!str.isEmpty()) {
                        if (dt == DataType.OCTET_STRING) {
                            ret = new GXDateOS(str, Locale.ROOT);
                        } else {
                            ret = new GXDate(str, Locale.ROOT);
                        }
                    }
                    break;
                case TIME:
                    if (!str.isEmpty()) {
                        if (dt == DataType.OCTET_STRING) {
                            ret = new GXTimeOS(str, Locale.ROOT);
                        } else {
                            ret = new GXTime(str, Locale.ROOT);
                        }
                    }
                    break;
                case NONE:
                    ret = defaultValue;
                    break;
                default:
                    ret = GXDLMSConverter.changeType(str, uiType);
                }
            }
            int type = reader.getEventType();
            while (!(type == XMLStreamConstants.START_ELEMENT || type == XMLStreamConstants.END_ELEMENT)) {
                read();
                type = reader.getEventType();
            }
            return ret;
        }
        return defaultValue;
    }

    /**
     * Reads the named XML element as text.
     * @param name Element name.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final String readElementContentAsString(final String name) throws XMLStreamException {
        return readElementContentAsString(name, null);
    }

    /**
     * Reads the named XML element as a date and time.
     * @param name Element name.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final GXDateTime readElementContentAsDateTime(final String name) throws XMLStreamException {
        String str = readElementContentAsString(name, null);
        GXDateTime it = null;
        if (str != null && !str.trim().isEmpty()) {
            it = new GXDateTime(str, Locale.ROOT);
        }
        return it;
    }

    /**
     * Reads the named XML element as date.
     * @param name Element name.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final GXDate readElementContentAsDate(final String name) throws XMLStreamException {
        String str = readElementContentAsString(name, null);
        GXDate it = null;
        if (str != null) {
            it = new GXDate(str, Locale.ROOT);
        }
        return it;
    }

    /**
     * Reads the named XML element as time.
     * @param name Element name.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final GXTime readElementContentAsTime(final String name) throws XMLStreamException {
        String str = readElementContentAsString(name, null);
        GXTime it = null;
        if (str != null) {
            it = new GXTime(str, Locale.ROOT);
        }
        return it;
    }

    private String getText() throws XMLStreamException {
        String ret = reader.getElementText();
        read();
        getNext();
        elementName = null;
        return ret;
    }

    /**
     * Reads the named XML element as text.
     * @param name Element name.
     * @param defaultValue Value used when the element is absent.
     * @return Decoded element value.
     * @throws XMLStreamException if the XML stream cannot be processed.
     */
    public final String readElementContentAsString(final String name, final String defaultValue)
            throws XMLStreamException {
        getNext();
        if (name.compareToIgnoreCase(getName()) == 0) {
            return getText();
        }
        return defaultValue;
    }

    @Override
    public final String toString() {
        if (reader != null) {
            return reader.getEventType() + ", Name=\"" + elementName + "\"";
        }
        return super.toString();
    }
}