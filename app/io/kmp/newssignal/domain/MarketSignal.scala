package io.kmp.newssignal.domain

case class MarketSignal(
                         asset: String,
                         direction: Direction,
                         confidence: BigDecimal,
                         risk: BigDecimal,
                         reasons: List[String]
                       )

object MarketSignal {
  def validate(signal: MarketSignal): Either[String, MarketSignal] = {
    if (signal.asset.trim.isEmpty) {
      Left("asset must not be empty")
    } else if (!isProbability(signal.confidence)) {
      Left("confidence must be between 0 and 1")
    } else if (!isProbability(signal.risk)) {
      Left("risk must be between 0 and 1")
    } else if (signal.reasons.isEmpty) {
      Left("reasons must be not empty")
    } else {
      Right(signal)
    }
  }

  private def isProbability(confidence: BigDecimal): Boolean = {
    confidence >= 0 && confidence <= 1
  }
}