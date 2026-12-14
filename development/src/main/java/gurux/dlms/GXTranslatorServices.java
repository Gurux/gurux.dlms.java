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
package gurux.dlms;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import gurux.dlms.enums.Command;
import gurux.dlms.enums.ErrorCode;
import gurux.dlms.enums.TranslatorOutputType;
import gurux.dlms.internal.GXCommon;
import gurux.dlms.internal.GXDataInfo;

/** Native encoders for access services and notification confirmations. */
final class GXTranslatorServices {
    /** Utility class. */
    private GXTranslatorServices() { }
    /** Normalizes both XML vocabularies.
     * @param node Element.
     * @return Semantic node name.
     */
    private static String name(final Node node) {String n=node.getNodeName();int colon=n.indexOf(':');return n.substring(colon+1).replace("-","").replace("_","").toLowerCase(java.util.Locale.ROOT);}
    /** Returns direct element children.
     * @param node Parent.
     * @return Owned list of element nodes.
     */
    private static List<Node> children(final Node node) {List<Node> result=new ArrayList<Node>();for (int i=0;i<node.getChildNodes().getLength();++i) {Node child=node.getChildNodes().item(i);if (child.getNodeType()==Node.ELEMENT_NODE) {result.add(child);}}return result;}
    /** Finds a named descendant.
     * @param node Search root.
     * @param key Normalized name.
     * @return Matching node or null.
     */
    private static Node find(final Node node,final String key) {if (name(node).equals(key)) {return node;}for (Node child:children(node)) {Node found=find(child,key);if (found!=null) {return found;}}return null;}
    /** Reads a scalar field.
     * @param node Scalar node.
     * @return Value attribute or element text.
     */
    private static String value(final Node node) {if (node==null) {return "";}return ((Element)node).hasAttribute("Value")?((Element)node).getAttribute("Value"):node.getTextContent().trim();}
    /** Reads an unsigned numeric field in the configured vocabulary.
     * @param translator Settings.
     * @param node Field.
     * @return Unsigned value represented by a long.
     */
    private static long number(final GXDLMSTranslator translator,final Node node) {if (value(node).equals("false")) {return 0;}if (value(node).equals("true")) {return 1;}return Long.parseUnsignedLong(value(node),translator.getOutputType()==TranslatorOutputType.SIMPLE_XML && translator.isHex()?16:10);}
    /** Writes an A-XDR octet string.
     * @param out Destination.
     * @param bytes Field bytes.
     */
    private static void octets(final GXByteBuffer out,final byte[] bytes) {GXCommon.setObjectCount(bytes.length,out);out.set(bytes);}
    /** Writes an access request descriptor list.
     * @param translator Numeric policy.
     * @param out Destination.
     * @param list Descriptor list.
     */
    private static void descriptors(final GXDLMSTranslator translator,final GXByteBuffer out,final Node list) {
        List<Node> entries=children(list);GXCommon.setObjectCount(entries.size(),out);
        for (Node entry:entries) {Node service=children(entry).get(0);String key=name(service);int type=key.endsWith("get")?1:key.endsWith("set")?2:3;out.setUInt8(type);out.setUInt16((int)number(translator,find(service,"classid")));byte[] ln=GXDLMSTranslator.hexToBytes(value(find(service,"instanceid")));if (ln.length!=6) {throw new IllegalArgumentException("Invalid access logical name.");}out.set(ln);out.setUInt8((int)number(translator,find(service,type==3?"methodid":"attributeid")));}
    }
    /** Encodes a typed data list through the native value codec.
     * @param translator Value codec.
     * @param out Destination.
     * @param list Value list.
     * @throws Exception On invalid typed XML.
     */
    private static void values(final GXDLMSTranslator translator,final GXByteBuffer out,final Node list) throws Exception {
        List<Node> entries=list==null?new ArrayList<Node>():children(list);GXCommon.setObjectCount(entries.size(),out);
        for (Node entry:entries) {if (name(entry).equals("data")) {entry=children(entry).get(0);}StringWriter xml=new StringWriter();TransformerFactory.newInstance().newTransformer().transform(new DOMSource(entry),new StreamResult(xml));out.set(translator.xmlToData(xml.toString()));}
    }
    /** Encodes specialized service XML, returning null for the general codec.
     * @param translator Formatting policy and typed-value codec.
     * @param root XML root, optionally an APDU wrapper.
     * @return Encoded service or null.
     * @throws Exception On malformed service XML.
     */
    static byte[] encode(final GXDLMSTranslator translator,final Node root) throws Exception {
        Node request=find(root,"accessrequest"),response=find(root,"accessresponse"),confirm=find(root,"datanotificationconfirm");
        Node action=find(root,"actionrequestwithblock"),next=find(root,"actionrequestfornextpblock"),replyNext=find(root,"actionresponsenextblock");
        if (replyNext==null) {replyNext=find(root,"actionresponsewithblock");}if (replyNext==null) {replyNext=find(root,"actionresponsenextpblock");}
        Node setList=find(root,"setresponsewithlist");
        Node setBlock=find(root,"setrequestwithdatablock");
        GXByteBuffer out=new GXByteBuffer();
        if (setList!=null) {out.setUInt8(Command.SET_RESPONSE);out.setUInt8(5);out.setUInt8((int)number(translator,find(setList,"invokeidandpriority")));List<Node> results=children(find(setList,"result"));GXCommon.setObjectCount(results.size(),out);for (Node result:results) {out.setUInt8(GXDLMSTranslator.valueOfErrorCode(translator.getOutputType(),value(result)).getValue());}return out.array();}
        if (setBlock!=null) {out.setUInt8(Command.SET_REQUEST);out.setUInt8(3);out.setUInt8((int)number(translator,find(setBlock,"invokeidandpriority")));out.setUInt8((int)number(translator,find(setBlock,"lastblock")));out.setUInt32(number(translator,find(setBlock,"blocknumber")));octets(out,GXDLMSTranslator.hexToBytes(value(find(setBlock,"rawdata"))));return out.array();}
        if (confirm!=null) {List<Node> fields=children(confirm);if (fields.size()!=2 || !name(fields.get(0)).equals("longinvokeidandpriority") || !name(fields.get(1)).equals("datetime")) {throw new IllegalArgumentException("Invalid notification confirmation fields.");}out.setUInt8(16);out.setUInt32(number(translator,fields.get(0)));byte[] time=GXDLMSTranslator.hexToBytes(value(fields.get(1)));if (time.length!=0&&time.length!=12) {throw new IllegalArgumentException("Invalid notification confirmation time.");}octets(out,time);return out.array();}
        if (action!=null || next!=null || replyNext!=null) {Node node=action!=null?action:next!=null?next:replyNext;out.setUInt8(replyNext!=null?Command.METHOD_RESPONSE:Command.METHOD_REQUEST);out.setUInt8(action!=null?6:next!=null?2:4);out.setUInt8((int)number(translator,find(node,"invokeidandpriority")));if (action!=null) {out.setUInt8((int)number(translator,find(node,"lastblock")));}out.setUInt32(number(translator,find(node,"blocknumber")));if (action!=null) {octets(out,GXDLMSTranslator.hexToBytes(value(find(node,"rawdata"))));}return out.array();}
        if (request==null && response==null) {return null;}Node node=request!=null?request:response;out.setUInt8(request!=null?Command.ACCESS_REQUEST:Command.ACCESS_RESPONSE);out.setUInt32(number(translator,find(node,"longinvokeidandpriority")));octets(out,GXDLMSTranslator.hexToBytes(value(find(node,"datetime"))));
        Node body=find(node,request!=null?"accessrequestbody":"accessresponsebody");Node descriptors=null,data=null,statuses=null;
        for (Node child:children(body)) {String key=name(child);if (key.equals("accessrequestspecification")) {descriptors=child;}else if (key.equals("accessrequestlistofdata")||key.equals("accessresponselistofdata")) {data=child;}else if (key.equals("accessresponsespecification")) {statuses=child;}}
        if (response!=null) {out.setUInt8(descriptors==null?0:1);}if (descriptors!=null) {descriptors(translator,out,descriptors);}values(translator,out,data);
        if (response!=null) {List<Node> entries=children(statuses);GXCommon.setObjectCount(entries.size(),out);for (Node entry:entries) {Node service=children(entry).get(0);String key=name(service);out.setUInt8(key.endsWith("get")?1:key.endsWith("set")?2:3);out.setUInt8(GXDLMSTranslator.valueOfErrorCode(translator.getOutputType(),value(find(service,"result"))).getValue());}}
        return out.array();
    }
    /** Renders access responses including their optional request descriptors.
     * @param data PDU cursor after its command.
     * @param xml XML destination.
     * @param settings Native data-value settings.
     */
    static void renderAccessResponse(final GXByteBuffer data,final GXDLMSTranslatorStructure xml,final GXDLMSSettings settings) {
        xml.appendStartTag(Command.ACCESS_RESPONSE);xml.appendLine(TranslatorTags.LONG_INVOKE_ID,null,xml.integerToHex(data.getUInt32(),8));int length=GXCommon.getObjectCount(data);if (length!=0&&length!=12) {throw new IllegalArgumentException("Invalid access time.");}byte[] time=new byte[length];data.get(time);xml.appendLine(TranslatorTags.DATE_TIME,null,GXDLMSTranslator.toHex(time,false));xml.appendStartTag(TranslatorTags.ACCESS_RESPONSE_BODY);
        int present=data.getUInt8();if (present>1) {throw new IllegalArgumentException("Invalid descriptor presence.");}
        if (present==1) {int count=GXCommon.getObjectCount(data);xml.appendStartTag(TranslatorTags.LIST_OF_ACCESS_REQUEST_SPECIFICATION,"Qty",xml.integerToHex(count,2));for (int i=0;i<count;++i) {byte service=(byte)data.getUInt8();int ci=data.getUInt16();byte[] ln=new byte[6];data.get(ln);int id=data.getUInt8();xml.appendStartTag(TranslatorTags.ACCESS_REQUEST_SPECIFICATION);xml.appendStartTag(Command.ACCESS_REQUEST,service);xml.appendStartTag(service==3?TranslatorTags.METHOD_DESCRIPTOR:TranslatorTags.ATTRIBUTE_DESCRIPTOR);xml.appendLine(TranslatorTags.CLASS_ID,null,xml.integerToHex(ci,4));xml.appendLine(TranslatorTags.INSTANCE_ID,null,GXDLMSTranslator.toHex(ln,false));xml.appendLine(service==3?TranslatorTags.METHOD_ID:TranslatorTags.ATTRIBUTE_ID,null,xml.integerToHex(id,2));xml.appendEndTag(service==3?TranslatorTags.METHOD_DESCRIPTOR:TranslatorTags.ATTRIBUTE_DESCRIPTOR);xml.appendEndTag(Command.ACCESS_REQUEST,service);xml.appendEndTag(TranslatorTags.ACCESS_REQUEST_SPECIFICATION);}xml.appendEndTag(TranslatorTags.LIST_OF_ACCESS_REQUEST_SPECIFICATION);}
        int count=GXCommon.getObjectCount(data);xml.appendStartTag(TranslatorTags.ACCESS_RESPONSE_LIST_OF_DATA,"Qty",xml.integerToHex(count,2));for (int i=0;i<count;++i) {if (xml.getOutputType()==TranslatorOutputType.STANDARD_XML) {xml.appendStartTag(Command.WRITE_REQUEST,(byte)0);}GXDataInfo info=new GXDataInfo();info.setXml(xml);GXCommon.getData(settings,data,info);if (!info.isComplete()) {throw new IllegalArgumentException("Incomplete access value.");}if (xml.getOutputType()==TranslatorOutputType.STANDARD_XML) {xml.appendEndTag(Command.WRITE_REQUEST,(byte)0);}}xml.appendEndTag(TranslatorTags.ACCESS_RESPONSE_LIST_OF_DATA);
        count=GXCommon.getObjectCount(data);xml.appendStartTag(TranslatorTags.LIST_OF_ACCESS_RESPONSE_SPECIFICATION,"Qty",xml.integerToHex(count,2));for (int i=0;i<count;++i) {byte service=(byte)data.getUInt8();int status=data.getUInt8();xml.appendStartTag(TranslatorTags.ACCESS_RESPONSE_SPECIFICATION);xml.appendStartTag(Command.ACCESS_RESPONSE,service);xml.appendLine(TranslatorTags.RESULT,null,GXDLMSTranslator.errorCodeToString(xml.getOutputType(),ErrorCode.forValue(status)));xml.appendEndTag(Command.ACCESS_RESPONSE,service);xml.appendEndTag(TranslatorTags.ACCESS_RESPONSE_SPECIFICATION);}xml.appendEndTag(TranslatorTags.LIST_OF_ACCESS_RESPONSE_SPECIFICATION);xml.appendEndTag(TranslatorTags.ACCESS_RESPONSE_BODY);xml.appendEndTag(Command.ACCESS_RESPONSE);
    }
    /** Renders a bodyless notification confirmation.
     * @param data Cursor after command.
     * @param xml XML destination.
     */
    static void renderConfirmation(final GXByteBuffer data,final GXDLMSTranslatorStructure xml) {long invoke=data.getUInt32();int length=GXCommon.getObjectCount(data);if ((length!=0&&length!=12)||data.available()!=length) {throw new IllegalArgumentException("Invalid notification confirmation length.");}byte[] time=new byte[length];data.get(time);xml.appendStartTag(16);xml.appendLine(TranslatorTags.LONG_INVOKE_ID,null,xml.integerToHex(invoke,8));xml.appendLine(TranslatorTags.DATE_TIME,null,GXDLMSTranslator.toHex(time,false));xml.appendEndTag(16);}

    /** Reads the bounded ACSE AP-title field without consuming caller state.
     * @param packet Encoded association APDU.
     * @return Eight title octets, or null when absent.
     */
    static byte[] associationTitle(final byte[] packet) {
        if (packet.length==0 || (packet[0]!=0x60 && packet[0]!=0x61)) {return null;}GXByteBuffer data=new GXByteBuffer(packet);data.position(1);int length=GXCommon.getObjectCount(data);if (length>data.available()) {throw new IllegalArgumentException("Invalid association BER length.");}int end=data.position()+length,wanted=packet[0]==0x60?0xA6:0xA4;while (data.position()<end) {int tag=data.getUInt8(),size=GXCommon.getObjectCount(data),finish=data.position()+size;if (finish>end) {throw new IllegalArgumentException("Invalid association BER field.");}if (tag==wanted) {if (data.getUInt8()!=4 || GXCommon.getObjectCount(data)!=8 || data.available()<8 || data.position()+8!=finish) {throw new IllegalArgumentException("Invalid association system title.");}byte[] title=new byte[8];data.get(title);return title;}data.position(finish);}return null;
    }

    /** Escapes untrusted transport text for an XML attribute.
     * @param value Transport option text.
     * @return Valid attribute content.
     */
    static String xmlAttribute(final String value) {return value.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&apos;");}
}