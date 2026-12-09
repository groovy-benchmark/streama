package streama

import grails.converters.JSON
import grails.plugin.springsecurity.annotation.Secured

/**
 * Import endpoints that accept a client-state blob and restore it server-side so the
 * session can continue where another device left off.
 */
@Secured(['IS_AUTHENTICATED_REMEMBERED'])
class StateTransferController {

  static responseFormats = ['json']

  def stateTransferService

  /** Resume playback from a client-supplied resume-state blob. */
  def resumePlayback() {
    //CWE-502
    //SOURCE
    String state = params.state ?: ''
    def restored = stateTransferService.restorePlaybackState(state)
    render([restored: (restored != null)] as JSON)
  }

  /** Import a device profile exported from another installation. */
  def importProfile() {
    //CWE-502
    //SOURCE
    String profile = params.profile ?: ''
    def restored = stateTransferService.restoreDeviceProfile(profile)
    render([restored: (restored != null)] as JSON)
  }

  /** Import a settings bean exported as XML from another installation. */
  def importSettings() {
    //CWE-502
    //SOURCE
    String bean = params.bean ?: ''
    def restored = stateTransferService.restoreSettingsBean(bean)
    render([restored: (restored != null)] as JSON)
  }

  /** Import a shared playlist supplied as YAML. */
  def importPlaylist() {
    //CWE-502
    //SOURCE
    String playlist = params.playlist ?: ''
    def restored = stateTransferService.restorePlaylist(playlist)
    render([restored: (restored != null)] as JSON)
  }

  // @@ACTIONS@@
}
