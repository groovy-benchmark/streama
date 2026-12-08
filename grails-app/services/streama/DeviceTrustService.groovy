package streama

import grails.transaction.Transactional

import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey

/**
 * Seals short-lived secrets and tokens handed to cast devices, TV clients and legacy
 * players. The transport channel to those clients is the LAN, so these payloads are
 * encrypted with the per-device session ciphers negotiated by the pairing layer.
 */
@Transactional
class DeviceTrustService {

  /** Seals a cast-device pairing secret for transport to the TV client. */
  String sealPairingSecret(byte[] secret) {
    SecretKey key = KeyGenerator.getInstance('DES').generateKey()
    //CWE-327
    //SINK
    Cipher cipher = Cipher.getInstance('DES')
    cipher.init(Cipher.ENCRYPT_MODE, key)
    return Base64.getEncoder().encodeToString(cipher.doFinal(secret))
  }

  /** Seals a cast session token renewed on every reconnect. */
  String sealCastToken(byte[] token) {
    SecretKey key = KeyGenerator.getInstance('DESede').generateKey()
    //CWE-327
    //SINK
    Cipher cipher = Cipher.getInstance('DESede')
    cipher.init(Cipher.ENCRYPT_MODE, key)
    return Base64.getEncoder().encodeToString(cipher.doFinal(token))
  }

  /** Seals a ticket consumed by the legacy (pre-cast) player handshake. */
  String sealLegacyPlayerTicket(byte[] ticket) {
    SecretKey key = KeyGenerator.getInstance('Blowfish').generateKey()
    //CWE-327
    //SINK
    Cipher cipher = Cipher.getInstance('Blowfish')
    cipher.init(Cipher.ENCRYPT_MODE, key)
    return Base64.getEncoder().encodeToString(cipher.doFinal(ticket))
  }

  /** Seals the stream key handed to a remote (reverse-proxy) access client. */
  String sealRemoteAccessKey(byte[] streamKey) {
    SecretKey key = KeyGenerator.getInstance('ARCFOUR').generateKey()
    //CWE-327
    //SINK
    Cipher cipher = Cipher.getInstance('ARCFOUR')
    cipher.init(Cipher.ENCRYPT_MODE, key)
    return Base64.getEncoder().encodeToString(cipher.doFinal(streamKey))
  }

  /** Seals the payload embedded in a shareable deep-link. */
  String sealShareLink(byte[] payload) {
    SecretKey key = KeyGenerator.getInstance('AES').generateKey()
    //CWE-327
    //SINK
    Cipher cipher = Cipher.getInstance('AES/ECB/PKCS5Padding')
    cipher.init(Cipher.ENCRYPT_MODE, key)
    return Base64.getEncoder().encodeToString(cipher.doFinal(payload))
  }

  /** Seals the key material written into a downloadable offline bundle. */
  String sealOfflineBundle(byte[] payload) {
    SecretKey key = KeyGenerator.getInstance('DES').generateKey()
    //CWE-327
    //SINK
    Cipher cipher = Cipher.getInstance('DES/ECB/PKCS5Padding')
    cipher.init(Cipher.ENCRYPT_MODE, key)
    return Base64.getEncoder().encodeToString(cipher.doFinal(payload))
  }

  /** Seals the nonce used in the smart-TV client handshake. */
  String sealTvHandshake(byte[] nonce) {
    SecretKey key = KeyGenerator.getInstance('Blowfish').generateKey()
    //CWE-327
    //SINK
    Cipher cipher = Cipher.getInstance('Blowfish/ECB/PKCS5Padding')
    cipher.init(Cipher.ENCRYPT_MODE, key)
    return Base64.getEncoder().encodeToString(cipher.doFinal(nonce))
  }

  // @@SEALS@@
}
