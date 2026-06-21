package io.kmp.newssignal.domain

case class AnalysisRequest(
                            asset: String,
                            window: AnalysisWindow,
                            sources: List[NewsSource],
                            maxNews: Int
                          )

object AnalysisRequest {
  def validate(request: AnalysisRequest): Either[String, AnalysisRequest] = {
    if (isBlank(request.asset)) Left("request asset must not be empty or blank")
    else {
      AnalysisWindow.validate(request.window) match {
        case Left(error) => Left(error)
        case Right(_) =>
          if (request.sources.isEmpty) Left("request sources must not be empty")
          else if (request.maxNews <= 0) Left("request max news must be positive")
          else Right(request)
      }
    }

  }

  private def isBlank(value: String): Boolean = {
    value.trim.isEmpty
  }


}