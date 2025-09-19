<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="2.0"
  xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
  xmlns:rsm="urn:un:unece:uncefact:data:standard:CrossIndustryInvoice:100"
  xmlns:ram="urn:un:unece:uncefact:data:standard:ReusableAggregateBusinessInformationEntity:100"
  xmlns:udt="urn:un:unece:uncefact:data:standard:UnqualifiedDataType:100"
  exclude-result-prefixes="rsm ram udt">

  <!-- Produce a tiny XML payload so tests can assert with XPath -->
  <xsl:output method="xml" indent="yes" encoding="UTF-8"/>

  <xsl:template match="/">
    <xsl:variable name="agre"
      select="//ram:ApplicableHeaderTradeAgreement[ram:BuyerReference][1]"/>
    <xsl:variable name="ref"  select="$agre/ram:BuyerReference[1]"/>
    <xsl:variable name="refId"
      select="$ref/following::ram:BuyerReferenceID
                [ancestor::ram:ApplicableHeaderTradeAgreement[1] is $agre][1]"/>

    <result>
      <BuyerReference><xsl:value-of select="$ref"/></BuyerReference>
      <BuyerReferenceID><xsl:value-of select="$refId"/></BuyerReferenceID>
    </result>
  </xsl:template>

</xsl:stylesheet>
