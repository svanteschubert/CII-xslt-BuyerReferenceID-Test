package eu.wg1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.InputStream;

import net.sf.saxon.s9api.Processor;
import net.sf.saxon.s9api.XdmDestination;
import net.sf.saxon.s9api.XdmNode;
import net.sf.saxon.s9api.XPathCompiler;
import net.sf.saxon.s9api.XPathSelector;
import net.sf.saxon.s9api.XdmAtomicValue;
import net.sf.saxon.s9api.XsltCompiler;
import net.sf.saxon.s9api.XsltExecutable;
import net.sf.saxon.s9api.XsltTransformer;

import javax.xml.transform.stream.StreamSource;

import org.junit.jupiter.api.Test;

public class BuyerReferenceExtractionTest {

  @Test
  void extractsFirstBuyerReferenceAndId() throws Exception {
    Processor proc = new Processor(false);
    XsltCompiler compiler = proc.newXsltCompiler();

    try (InputStream xsl = getClass().getResourceAsStream("/extract-buyerref.xsl");
         InputStream xml = getClass().getResourceAsStream("/EN16931_BuyerReferenceID.xml")) {

      assertNotNull(xsl, "XSLT not found on classpath");
      assertNotNull(xml, "Test XML not found on classpath");

      XsltExecutable exec = compiler.compile(new StreamSource(xsl));
      XsltTransformer transformer = exec.load();
      transformer.setSource(new StreamSource(xml));

      XdmDestination dest = new XdmDestination();
      transformer.setDestination(dest);
      transformer.transform();

      XdmNode out = dest.getXdmNode();
      XPathCompiler xpc = proc.newXPathCompiler();

      // Assert exact values from the provided XML
      XPathSelector selRef = xpc.compile("/result/BuyerReference/string()").load();
      selRef.setContextItem(out);
      String buyerRef = ((XdmAtomicValue) selRef.evaluateSingle()).getStringValue();

      XPathSelector selRefId = xpc.compile("/result/BuyerReferenceID/string()").load();
      selRefId.setContextItem(out);
      String buyerRefId = ((XdmAtomicValue) selRefId.evaluateSingle()).getStringValue();

      assertEquals("105 158 004 - 11023 - 45", buyerRef, "First BuyerReference");
      assertEquals("AVE1", buyerRefId, "First following BuyerReferenceID");
    }
  }
}
