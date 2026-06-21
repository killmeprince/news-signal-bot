package io.kmp.newssignal.domain

sealed trait Direction {
  def code: String
}

object Direction {

  case object Up extends Direction {
    override val code: String = "UP"
  }

  case object Down extends Direction {
    override val code: String = "DOWN"
  }

  case object Flat extends Direction {
    override val code: String = "FLAT"
  }

  val all: List[Direction] = List(Up, Down, Flat)

  def fromString(value: String): Either[String, Direction] = {
    value.trim.toUpperCase() match {
      case "UP" => Right(Up)
      case "DOWN" => Right(Down)
      case "FLAT" => Right(Flat)
      case other => Left(s"Unknown direction: $other")
    }
  }
}