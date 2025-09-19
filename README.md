# WG1 CII XSLT Extract (Maven + Saxon HE)

This project runs an XSLT over a CrossIndustryInvoice (D22B) test file and extracts:
- the **first** `ram:BuyerReference`
- the **first** `ram:BuyerReferenceID` that follows it within the same `ram:ApplicableHeaderTradeAgreement`

## Prerequisites
- Java 17+
- Maven 3.9+

## Run the tests
```bash
mvn -q test
```
You should see one passing test: `BuyerReferenceExtractionTest`.

## Files
- `src/main/resources/extract-buyerref.xsl` – the XSLT 2.0 stylesheet
- `src/test/resources/EN16931_BuyerReferenceID.xml` – your provided test XML
- `src/test/java/eu/wg1/BuyerReferenceExtractionTest.java` – JUnit test using Saxon s9api

## Expected output (from the XSLT)
```xml
<result>
  <BuyerReference>105 158 004 - 11023 - 45</BuyerReference>
  <BuyerReferenceID>AVE1</BuyerReferenceID>
</result>
```

## Notes
- The project uses **Saxon-HE** and **JUnit Jupiter**. You can change versions in `pom.xml` if needed.
- The approach is generic: if you want to extract other *first → first-following* pairs, adapt the XPath in the XSLT accordingly.
