package streama

import grails.converters.JSON
import grails.plugin.springsecurity.annotation.Secured

/**
 * Lookup endpoints over the XML metadata feeds streama ingests. Each takes a
 * client-supplied lookup key and returns how many feed entries matched.
 */
@Secured(['IS_AUTHENTICATED_REMEMBERED'])
class MetadataSearchController {

  static responseFormats = ['json']

  def metadataXmlService

  /** Search the catalog NFO export for a movie by title. */
  def searchByTitle() {
    //CWE-643
    //SOURCE
    String title = params.title ?: ''
    int matches = metadataXmlService.searchByTitle(title)
    render([title: title, matches: matches] as JSON)
  }

  /** Filter the subscription outline by label. */
  def filterByTag() {
    //CWE-643
    //SOURCE
    String tag = params.tag ?: ''
    int matches = metadataXmlService.filterByTag(tag)
    render([tag: tag, matches: matches] as JSON)
  }

  /** Look up a media RSS item by guid. */
  def lookupByGuid() {
    //CWE-643
    //SOURCE
    String guid = params.guid ?: ''
    int matches = metadataXmlService.lookupByGuid(guid)
    render([guid: guid, matches: matches] as JSON)
  }

  /** Find subtitle tracks by language code. */
  def findSubtitleByLang() {
    //CWE-643
    //SOURCE
    String lang = params.lang ?: ''
    int matches = metadataXmlService.findSubtitleByLang(lang)
    render([lang: lang, matches: matches] as JSON)
  }

  /** Look up a cast-device capability entry by model. */
  def deviceCapByModel() {
    //CWE-643
    //SOURCE
    String model = params.model ?: ''
    int matches = metadataXmlService.deviceCapByModel(model)
    render([model: model, matches: matches] as JSON)
  }

  // @@ACTIONS@@
}
