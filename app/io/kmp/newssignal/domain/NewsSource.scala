package io.kmp.newssignal.domain

case class NewsSource(
                       id: Option[Long],
                       code: String,
                       name: String,
                       baseUrl: String,
                       enabled: Boolean,
                       weight: BigDecimal
                     )

object NewsSource {
  def validate(source: NewsSource): Either[String, NewsSource] = {
    if (isBlank(source.code)) Left("source code must not be empty")
    else if (isBlank(source.name)) Left("source name must not be empty")
    else if (isBlank(source.baseUrl)) Left("source baseUrl must not be empty")
    else if (isOutsideZeroToOne(source.weight)) Left("source weight must be in range [0,1]")
    else Right(source)
  }

  private def isBlank(value: String): Boolean = {
    value.trim.isEmpty
  }

  private def isOutsideZeroToOne(value: BigDecimal): Boolean = {
    value < 0 || value > 1
  }
}

