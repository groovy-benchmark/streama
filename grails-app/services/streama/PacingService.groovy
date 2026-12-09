package streama

import grails.transaction.Transactional

/**
 * Centralises the small deliberate pauses streama inserts to pace outbound work:
 * throttling bulk jobs, backing off device reconnects, spacing integration polls,
 * deferring notifications. Callers pass the pause length negotiated for the request.
 */
@Transactional
class PacingService {

  /** Throttle the worker for the given number of milliseconds before a bulk export. */
  void throttleExport(long delayMs) {
    //CWE-400
    //SINK
    sleep(delayMs)
  }

  /** Back off for the given number of milliseconds before retrying a device reconnect. */
  void backoffReconnect(long backoffMs) {
    //CWE-400
    //SINK
    sleep(backoffMs)
  }

  /** Wait the configured interval between two integration polls. */
  void pollInterval(long intervalMs) {
    //CWE-400
    //SINK
    sleep(intervalMs)
  }

  /** Defer dispatching a queued notification by the requested delay. */
  void deferNotification(long deferMs) {
    //CWE-400
    //SINK
    sleep(deferMs)
  }

  /** Inject artificial latency for a diagnostics run against a slow client link. */
  void simulateLatency(long latencyMs) {
    //CWE-400
    //SINK
    sleep(latencyMs)
  }

  // @@PAUSES@@
}
