# WG1 CII XSLT Extract (Maven + Saxon HE)

This project runs an XSLT over a CrossIndustryInvoice (D22B) test file and outputs positional pairs of
`ram:BuyerReference` and `ram:BuyerReferenceID` within the same `ram:ApplicableHeaderTradeAgreement`.
It pairs the 1st with the 1st, 2nd with the 2nd, etc. using an XSL key for efficient lookup.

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
The stylesheet emits a single text node inside `<result>` containing comma-separated pairs:
```
[111 158 004 - 11023 - 11,AVE], [4711,ZZZ], [222 158 004 - 11023 - 22,AVE]
```

## Notes
- The project uses **Saxon-HE** and **JUnit Jupiter**. You can change versions in `pom.xml` if needed.
- The approach is generic and efficient: pairing by index with a key (`id-by-index`) scales to any number of elements.
