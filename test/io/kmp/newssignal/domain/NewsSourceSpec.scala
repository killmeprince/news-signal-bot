package io.kmp.newssignal.domain

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

class NewsSourceSpec extends AnyWordSpec with Matchers {

  "NewsSource.validate" should {

    "accept valid source" in {
      val source = NewsSource(
        id = Option(1L),
        code = "valid code string",
        name = "valid name",
        baseUrl = "valid url",
        enabled = true,
        weight = BigDecimal("0.1")
      )
      NewsSource.validate(source) shouldBe Right(source)
    }

    "reject empty code" in {
      val source = NewsSource(
        id = Option(1L),
        code = "",
        name = "valid name",
        baseUrl = "valid url",
        enabled = true,
        weight = BigDecimal("0.1")
      )
      NewsSource.validate(source).isLeft shouldBe true
    }

    "reject weight greater than 1" in {
      val source = NewsSource(
        id = Option(1L),
        code = "valid code string",
        name = "valid name",
        baseUrl = "valid url",
        enabled = true,
        weight = BigDecimal("1.1")
      )
      NewsSource.validate(source).isLeft shouldBe true
    }

    "reject weight lower than 0" in {
      val source = NewsSource(
        id = Option(1L),
        code = "valid code string",
        name = "valid name",
        baseUrl = "valid url",
        enabled = true,
        weight = BigDecimal("-1.1")
      )
      NewsSource.validate(source).isLeft shouldBe true
    }
  }
}
