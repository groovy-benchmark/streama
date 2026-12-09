package streama

import grails.transaction.Transactional

import java.beans.XMLDecoder

/**
 * Restores opaque client-state blobs that players, cast devices and the companion app
 * round-trip through the server (resume points, device profiles, exported settings,
 * shared playlists). The blob is decoded back into its in-memory object on import.
 */
@Transactional
class StateTransferService {

  /** Restore a serialized playback-resume state blob (base64 of a Java-serialized object). */
  Object restorePlaybackState(String b64) {
    byte[] data = b64.decodeBase64()
    ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))
    //CWE-502
    //SINK
    return ois.readObject()
  }

  /** Restore an exported device profile blob (base64 of a Java-serialized object). */
  Object restoreDeviceProfile(String b64) {
    byte[] data = b64.decodeBase64()
    ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))
    //CWE-502
    //SINK
    return ois.readObject()
  }

  /** Restore an exported settings bean from its XMLEncoder representation. */
  Object restoreSettingsBean(String xml) {
    XMLDecoder dec = new XMLDecoder(new ByteArrayInputStream(xml.getBytes('UTF-8')))
    //CWE-502
    //SINK
    return dec.readObject()
  }

  /** Restore a shared playlist supplied as YAML. */
  Object restorePlaylist(String yamlText) {
    org.yaml.snakeyaml.Yaml yaml = new org.yaml.snakeyaml.Yaml()
    //CWE-502
    //SINK
    return yaml.load(yamlText)
  }

  // @@RESTORES@@
}
