package streama

import grails.converters.JSON
import grails.plugin.springsecurity.annotation.Secured

/**
 * Endpoints that let the companion app tune the server-side pacing of long-running
 * or chatty operations (export throttle, reconnect backoff, poll interval, etc.).
 */
@Secured(['IS_AUTHENTICATED_REMEMBERED'])
class PacingController {

  static responseFormats = ['json']

  def pacingService

  /** Set the throttle applied before the next bulk export. */
  def throttleExport() {
    //CWE-400
    //SOURCE
    long delayMs = (params.delayMs ?: '0') as long
    pacingService.throttleExport(delayMs)
    render([throttledMs: delayMs] as JSON)
  }

  /** Set the backoff applied before the next device-reconnect attempt. */
  def backoffReconnect() {
    //CWE-400
    //SOURCE
    long backoffMs = (params.backoffMs ?: '0') as long
    pacingService.backoffReconnect(backoffMs)
    render([backoffMs: backoffMs] as JSON)
  }

  /** Set the interval between integration polls. */
  def pollInterval() {
    //CWE-400
    //SOURCE
    long intervalMs = (params.intervalMs ?: '0') as long
    pacingService.pollInterval(intervalMs)
    render([intervalMs: intervalMs] as JSON)
  }

  /** Defer the next queued notification by the requested delay. */
  def deferNotification() {
    //CWE-400
    //SOURCE
    long deferMs = (params.deferMs ?: '0') as long
    pacingService.deferNotification(deferMs)
    render([deferMs: deferMs] as JSON)
  }

  /** Inject artificial latency for a client-link diagnostics run. */
  def simulateLatency() {
    //CWE-400
    //SOURCE
    long latencyMs = (params.latencyMs ?: '0') as long
    pacingService.simulateLatency(latencyMs)
    render([latencyMs: latencyMs] as JSON)
  }

  // @@ACTIONS@@
}
