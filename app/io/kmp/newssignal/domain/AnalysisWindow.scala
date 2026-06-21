package io.kmp.newssignal.domain

import java.time.{Duration, Instant}

case class AnalysisWindow(
                           from: Instant,
                           to: Instant
                         ) {
  def minutes: Long = Duration.between(from, to).toMinutes
}

object AnalysisWindow {
  def validate(window: AnalysisWindow): Either[String, AnalysisWindow] = {
    if (!window.from.isBefore(window.to)) {
      Left("analysis window 'from' must be before 'to'")
    } else {
      Right(window)
    }
  }
}
