package eu.wg1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import net.sf.saxon.lib.StandardLogger;
import net.sf.saxon.s9api.Processor;
import net.sf.saxon.s9api.XdmDestination;
import net.sf.saxon.s9api.XdmItem;
import net.sf.saxon.s9api.XdmNode;
import net.sf.saxon.s9api.XdmSequenceIterator;
import net.sf.saxon.s9api.XdmValue;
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
  void extractsThreePairsUsingKey() throws Exception {
    Processor proc = new Processor(false);
    proc.getUnderlyingConfiguration().setLogger(new StandardLogger(System.out));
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

      // Extract the normalized textual result, e.g. "[111 158 004 - 11023 - 11,AVE], [4711,ZZZ], [222 158 004 - 11023 - 22,AVE]"
      XPathSelector textSel = xpc.compile("normalize-space(/result)").load();
      textSel.setContextItem(out);
      XdmAtomicValue textValue = (XdmAtomicValue) textSel.evaluateSingle();
      String resultText = textValue.getStringValue();

      System.out.println("Extracted pairs: " + resultText);

      assertEquals("[111 158 004 - 11023 - 11,AVE], [4711,ZZZ], [222 158 004 - 11023 - 22,AVE]", resultText);
    }
  }
}
