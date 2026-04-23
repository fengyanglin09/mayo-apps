package edu.mayo.lt.rtubackend.integration.sftp.service;




import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.MCeform;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.Unmarshaller;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

@Service
public class RTUXmlJaxbReader {

    private final JAXBContext ctx;

    public RTUXmlJaxbReader() {
        try {
            this.ctx = JAXBContext.newInstance(MCeform.class);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to create JAXBContext", e);
        }
    }

    public MCeform readFromXfaData(File xdpXmlFile) {
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);

            // Secure parsing (important for XML from outside your process)
            dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            dbf.setFeature("http://xml.org/sax/features/external-general-entities", false);
            dbf.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            dbf.setXIncludeAware(false); // preventing the parser from including external XML files referenced in the document
            dbf.setExpandEntityReferences(false);

            // Optional (some parsers support):
            dbf.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
            dbf.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");

            Document doc = dbf.newDocumentBuilder().parse(xdpXmlFile);

            // Find MCeform anywhere (it’s inside xfa:data)
            Node mceformNode = doc.getElementsByTagNameNS("*", "MCeform").item(0);
            if (mceformNode == null) {
                throw new RuntimeException("MCeform not found under xfa:data in file: " + xdpXmlFile.getName());
            }

            Unmarshaller um = ctx.createUnmarshaller();
            Object result = um.unmarshal(mceformNode);

            //JAXB sometimes wraps the unmarshalled object in a JAXBElement
            if (result instanceof JAXBElement<?> el) {
                return (MCeform) el.getValue();
            }
            return (MCeform) result;

        } catch (Exception e) {
            throw new RuntimeException("Failed to extract/unmarshal MCeform from XDP/XFA file: " + xdpXmlFile.getName(), e);
        }
    }
}
