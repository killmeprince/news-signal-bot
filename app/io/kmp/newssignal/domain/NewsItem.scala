package io.kmp.newssignal.domain

import java.time.Instant

case class NewsItem(
                     id: Option[Long],
                     sourceCode: String,
                     externalId: Option[String],
                     title: String,
                     summary: Option[String],
                     url: String,
                     publishedAt: Instant,
                     fetchedAt: Instant,
                     contentHash: String
                   )

object NewsItem {
  def validate(item: NewsItem): Either[String, NewsItem] = {
    if (isBlank(item.sourceCode)) Left("source code must not be empty")
    else if (isBlank(item.title)) Left("source title must not be empty")
    else if (isBlank(item.url)) Left("source url must not be empty")
    else if (isBlank(item.contentHash)) Left("source contentHash must not be empty")
    else if (item.publishedAt.isAfter(item.fetchedAt)) Left("source publishedAt must not be after fetchedAt")
    else Right(item)
  }

  private def isBlank(value: String): Boolean = {
    value.trim.isEmpty
  }
}
