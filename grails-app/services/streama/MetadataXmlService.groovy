package streama

import grails.transaction.Transactional

import javax.xml.parsers.DocumentBuilderFactory
import javax.xml.xpath.XPath
import javax.xml.xpath.XPathConstants
import javax.xml.xpath.XPathFactory

import org.w3c.dom.Document
import org.w3c.dom.NodeList
import org.xml.sax.InputSource

/**
 * Queries the XML metadata feeds streama ingests (catalog NFO exports, OPML outlines,
 * media RSS, subtitle indexes, cast-device capability sheets) with XPath. The feed
 * documents are small and re-parsed per request, and callers pass the lookup key.
 */
@Transactional
class MetadataXmlService {

  private Document parse(String xml) {
    return DocumentBuilderFactory.newInstance().newDocumentBuilder()
        .parse(new InputSource(new StringReader(xml)))
  }

  static final String CATALOG_XML =
      "<catalog><movie><title>Arrival</title></movie><movie><title>Dune</title></movie></catalog>"

  /** Look up a movie in the catalog NFO export by title. */
  int searchByTitle(String title) {
    Document doc = parse(CATALOG_XML)
    XPath xp = XPathFactory.newInstance().newXPath()
    String expr = "//movie[title='" + title + "']"
    //CWE-643
    //SINK
    NodeList nodes = (NodeList) xp.evaluate(expr, doc, XPathConstants.NODESET)
    return nodes.getLength()
  }

  /** Filter the OPML subscription outline by label. */
  int filterByTag(String tag) {
    String xml = "<opml><body><outline text='News'/><outline text='Trailers'/></body></opml>"
    Document doc = parse(xml)
    XPath xp = XPathFactory.newInstance().newXPath()
    String expr = "//outline[@text='" + tag + "']"
    //CWE-643
    //SINK
    NodeList nodes = (NodeList) xp.evaluate(expr, doc, XPathConstants.NODESET)
    return nodes.getLength()
  }

  /** Look up a media RSS item by its guid. */
  int lookupByGuid(String guid) {
    String xml = "<rss><channel><item><guid>a1</guid></item><item><guid>b2</guid></item></channel></rss>"
    Document doc = parse(xml)
    XPath xp = XPathFactory.newInstance().newXPath()
    String expr = "//item[guid='" + guid + "']"
    //CWE-643
    //SINK
    NodeList nodes = (NodeList) xp.evaluate(expr, doc, XPathConstants.NODESET)
    return nodes.getLength()
  }

  /** Find a subtitle track in the subtitle index by language code. */
  int findSubtitleByLang(String lang) {
    String xml = "<subtitles><subtitle lang='en'/><subtitle lang='pt'/></subtitles>"
    Document doc = parse(xml)
    XPath xp = XPathFactory.newInstance().newXPath()
    String expr = "//subtitle[@lang='" + lang + "']"
    //CWE-643
    //SINK
    NodeList nodes = (NodeList) xp.evaluate(expr, doc, XPathConstants.NODESET)
    return nodes.getLength()
  }

  /** Look up a cast-device capability entry by model. */
  int deviceCapByModel(String model) {
    String xml = "<devices><device model='chromecast'/><device model='firetv'/></devices>"
    Document doc = parse(xml)
    XPath xp = XPathFactory.newInstance().newXPath()
    String expr = "//device[@model='" + model + "']"
    //CWE-643
    //SINK
    NodeList nodes = (NodeList) xp.evaluate(expr, doc, XPathConstants.NODESET)
    return nodes.getLength()
  }

  // @@QUERIES@@
}
