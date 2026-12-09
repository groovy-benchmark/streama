package streama

import grails.converters.JSON
import grails.plugin.springsecurity.annotation.Secured

/**
 * Endpoints the cast / TV / legacy-player clients call during pairing and session setup.
 * Each returns a sealed token the client stores for the rest of its LAN session.
 */
@Secured(['IS_AUTHENTICATED_REMEMBERED'])
class DeviceTrustController {

  static responseFormats = ['json']

  def deviceTrustService

  /** Pair a cast device; returns the sealed pairing secret for the client to echo back. */
  def pairDevice() {
    String deviceId = params.deviceId ?: 'unknown'
    byte[] secret = ("pair:" + deviceId + ":" + System.currentTimeMillis()).getBytes('UTF-8')
    String sealed = deviceTrustService.sealPairingSecret(secret)
    render([deviceId: deviceId, pairingSecret: sealed] as JSON)
  }

  /** Issue a cast session token for the given device. */
  def issueCastToken() {
    String deviceId = params.deviceId ?: 'unknown'
    byte[] token = ("cast:" + deviceId + ":" + UUID.randomUUID().toString()).getBytes('UTF-8')
    render([deviceId: deviceId, castToken: deviceTrustService.sealCastToken(token)] as JSON)
  }

  /** Issue a legacy-player handshake ticket. */
  def issueLegacyTicket() {
    String playerId = params.playerId ?: 'legacy'
    byte[] ticket = ("legacy:" + playerId + ":" + System.currentTimeMillis()).getBytes('UTF-8')
    render([playerId: playerId, ticket: deviceTrustService.sealLegacyPlayerTicket(ticket)] as JSON)
  }

  /** Issue a sealed stream key for remote access. */
  def issueRemoteKey() {
    String sessionId = params.sessionId ?: UUID.randomUUID().toString()
    byte[] streamKey = ("remote:" + sessionId).getBytes('UTF-8')
    render([sessionId: sessionId, streamKey: deviceTrustService.sealRemoteAccessKey(streamKey)] as JSON)
  }

  /** Create a shareable deep-link carrying a sealed payload. */
  def createShareLink() {
    String mediaId = params.mediaId ?: '0'
    byte[] payload = ("share:" + mediaId + ":" + (params.expires ?: '0')).getBytes('UTF-8')
    render([mediaId: mediaId, token: deviceTrustService.sealShareLink(payload)] as JSON)
  }

  /** Build an offline bundle manifest with a sealed key. */
  def buildOfflineBundle() {
    String videoId = params.videoId ?: '0'
    byte[] payload = ("bundle:" + videoId).getBytes('UTF-8')
    render([videoId: videoId, sealedKey: deviceTrustService.sealOfflineBundle(payload)] as JSON)
  }

  /** Complete the smart-TV client handshake with a sealed nonce. */
  def tvHandshake() {
    String tvId = params.tvId ?: 'tv'
    byte[] nonce = ("tv:" + tvId + ":" + UUID.randomUUID().toString()).getBytes('UTF-8')
    render([tvId: tvId, handshake: deviceTrustService.sealTvHandshake(nonce)] as JSON)
  }

  // @@ACTIONS@@
}
