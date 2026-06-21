package io.kmp.newssignal.domain

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

import java.time.{Duration, Instant}

class NewsItemSpec extends AnyWordSpec with Matchers {

  "NewsItem.validate" should {

    "accept valid item" in {

      val item = NewsItem(
        id = Option(1L),
        sourceCode = "some valid string",
        externalId = Option("some valid string"),
        title = "some valid string",
        summary = Option("some valid string"),
        url = "some valid string",
        publishedAt = Instant.now().minus(Duration.ofDays(3)),
        fetchedAt = Instant.now(),
        contentHash = "some hash"
      )
      NewsItem.validate(item) shouldBe Right(item)
    }

    "reject empty title" in {
      val item = NewsItem(
        id = Option(1L),
        sourceCode = "some valid string",
        externalId = Option("some valid string"),
        title = "",
        summary = Option("some valid string"),
        url = "some valid string",
        publishedAt = Instant.now().minus(Duration.ofDays(3)),
        fetchedAt = Instant.now(),
        contentHash = "some hash"
      )
      NewsItem.validate(item).isLeft shouldBe true
    }

    "reject publishedAt after fetchedAt" in {
      val item = NewsItem(
        id = Option(1L),
        sourceCode = "some valid string",
        externalId = Option("some valid string"),
        title = "some valid string",
        summary = Option("some valid string"),
        url = "some valid string",
        publishedAt = Instant.now().plus(Duration.ofDays(3)),
        fetchedAt = Instant.now(),
        contentHash = "some hash"
      )
      NewsItem.validate(item).isLeft shouldBe true
    }
  }
}
