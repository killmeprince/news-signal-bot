package io.kmp.newssignal.domain

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

import java.time.{Duration, Instant}

class AnalysisWindowSpec extends AnyWordSpec with Matchers {

  "AnalysisWindow.validate" should {

    "accept valid to and from values" in {
      val window = AnalysisWindow(
        from = Instant.now(),
        to = Instant.now().plus(Duration.ofMinutes(12))
      )

      AnalysisWindow.validate(window) shouldBe Right(window)
    }

    "reject invalid to and from values" in {
      val window = AnalysisWindow(
        from = Instant.now(),
        to = Instant.now().minus(Duration.ofMinutes(12))
      )
      AnalysisWindow.validate(window).isLeft shouldBe true
    }
  }

}
