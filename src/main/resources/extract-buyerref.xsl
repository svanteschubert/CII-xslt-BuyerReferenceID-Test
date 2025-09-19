<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="2.0"
  xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
  xmlns:rsm="urn:un:unece:uncefact:data:standard:CrossIndustryInvoice:100"
  xmlns:ram="urn:un:unece:uncefact:data:standard:ReusableAggregateBusinessInformationEntity:100"
  xmlns:udt="urn:un:unece:uncefact:data:standard:UnqualifiedDataType:100"
  exclude-result-prefixes="rsm ram udt">

  <!-- Key: index (1-based position among BuyerReferenceID siblings) -> BuyerReferenceID node -->
  <xsl:key name="id-by-index" match="ram:BuyerReferenceID"
           use="count(preceding-sibling::ram:BuyerReferenceID) + 1"/>

  <xsl:output method="xml" indent="yes" encoding="UTF-8"/>

  <xsl:template match="/">
    <xsl:variable name="agre"
      select="//ram:ApplicableHeaderTradeAgreement[ram:BuyerReference or ram:BuyerReferenceID][1]"/>

    <result>
      <xsl:for-each select="$agre/ram:BuyerReference">
        <xsl:variable name="i" select="position()"/>
        <xsl:variable name="idNode" select="key('id-by-index', $i)[1]"/>
        <xsl:text>[</xsl:text>
        <xsl:value-of select="normalize-space(.)"/>
        <xsl:text>,</xsl:text>
        <xsl:value-of select="normalize-space($idNode)"/>
        <xsl:text>]</xsl:text>
        <xsl:if test="position() ne last()">
          <xsl:text>, </xsl:text>
        </xsl:if>
      </xsl:for-each>
    </result>
  </xsl:template>

</xsl:stylesheet>
