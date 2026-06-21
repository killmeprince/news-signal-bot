package io.kmp.newssignal.domain

import io.kmp.newssignal.domain.Direction.{Flat, Up}
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

class MarketSignalSpec extends AnyWordSpec with Matchers {

  "MarketSignal.validate" should {

    "accept valid signal" in {
      val signal = MarketSignal(
        asset = "BTC",
        direction = Up,
        confidence = BigDecimal("0.72"),
        risk = BigDecimal("0.45"),
        reasons = List("Positive ETF inflow news", "Market sentiment improved")
      )

      MarketSignal.validate(signal) shouldBe Right(signal)
    }
    "reject empty asset" in {
      val signal = MarketSignal(
        asset = " ",
        direction = Flat,
        confidence = BigDecimal("0.5"),
        risk = BigDecimal("0.5"),
        reasons = List("No strong news")
      )
      MarketSignal.validate(signal).isLeft shouldBe true
    }


    "reject confidence value greater than 1" in {
      val signal = MarketSignal(
        asset = "BTC",
        direction = Up,
        confidence = BigDecimal("1.9"),
        risk = BigDecimal("0.5"),
        reasons = List("Positive ETF inflow news, Market sentiment improved")
      )

      MarketSignal.validate(signal).isLeft shouldBe true
    }

    "reject confidence value lower than 0" in {
      val signal = MarketSignal(
        asset = "BTC",
        direction = Up,
        confidence = BigDecimal("-1.9"),
        risk = BigDecimal("0.5"),
        reasons = List("Positive ETF inflow news, Market sentiment improved")
      )

      MarketSignal.validate(signal).isLeft shouldBe true
    }

    "reject risk value greater than 1" in {
      val signal = MarketSignal(
        asset = "BTC",
        direction = Up,
        confidence = BigDecimal("0.9"),
        risk = BigDecimal("1.5"),
        reasons = List("Positive ETF inflow news, Market sentiment improved")
      )

      MarketSignal.validate(signal).isLeft shouldBe true
    }

    "reject risk value lower than 0" in {
      val signal = MarketSignal(
        asset = "BTC",
        direction = Up,
        confidence = BigDecimal("0.9"),
        risk = BigDecimal("-1.5"),
        reasons = List("Positive ETF inflow news, Market sentiment improved")
      )

      MarketSignal.validate(signal).isLeft shouldBe true
    }

    "reject empty reasons list" in {
      val signal = MarketSignal(
        asset = "BTC",
        direction = Up,
        confidence = BigDecimal("0.9"),
        risk = BigDecimal("0.5"),
        reasons = List()
      )

      MarketSignal.validate(signal).isLeft shouldBe true
    }

  }
}
