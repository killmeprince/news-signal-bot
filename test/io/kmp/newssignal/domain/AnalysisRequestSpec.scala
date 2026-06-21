package io.kmp.newssignal.domain

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

import java.time.{Duration, Instant}

class AnalysisRequestSpec extends AnyWordSpec with Matchers {

  "AnalysisRequest.validate" should {

    "accept valid request" in {
      val request = AnalysisRequest(
        asset = "Some valid asset",
        window = AnalysisWindow(from = Instant.now, to = Instant.now.plus(Duration.ofMinutes(14))),
        sources = List(NewsSource(
          id = Option(1L),
          code = "valid code string",
          name = "valid name",
          baseUrl = "valid url",
          enabled = true,
          weight = 0.1
        )),
        maxNews = 10
      )
      AnalysisRequest.validate(request) shouldBe Right(request)
    }

    "reject invalid request with empty asset" in {
      val request = AnalysisRequest(
        asset = "",
        window = AnalysisWindow(from = Instant.now, to = Instant.now.plus(Duration.ofMinutes(14))),
        sources = List(NewsSource(
          id = Option(1L),
          code = "valid code string",
          name = "valid name",
          baseUrl = "valid url",
          enabled = true,
          weight = 0.1
        )),
        maxNews = 10
      )
      AnalysisRequest.validate(request).isLeft shouldBe true
    }

    "reject invalid request with empty sources" in {
      val now = Instant.now
      val request = AnalysisRequest(
        asset = "Some valid asset",
        window = AnalysisWindow(from = now, to = now),
        sources = Nil,
        maxNews = 10
      )
      AnalysisRequest.validate(request).isLeft shouldBe true
    }

    "reject invalid request with maxNews lower than 0" in {
      val request = AnalysisRequest(
        asset = "Some valid asset",
        window = AnalysisWindow(from = Instant.now, to = Instant.now.plus(Duration.ofMinutes(14))),
        sources = List(NewsSource(
          id = Option(1L),
          code = "valid code string",
          name = "valid name",
          baseUrl = "valid url",
          enabled = true,
          weight = 0.1
        )),
        maxNews = 0
      )
      AnalysisRequest.validate(request).isLeft shouldBe true
    }

    "reject invalid request with invalid window" in {
      val request = AnalysisRequest(
        asset = "Some valid asset",
        window = AnalysisWindow(from = Instant.now, to = Instant.now),
        sources = List(NewsSource(
          id = Option(1L),
          code = "valid code string",
          name = "valid name",
          baseUrl = "valid url",
          enabled = true,
          weight = 0.1
        )),
        maxNews = 1
      )
      AnalysisRequest.validate(request).isLeft shouldBe true
    }
  }
}
