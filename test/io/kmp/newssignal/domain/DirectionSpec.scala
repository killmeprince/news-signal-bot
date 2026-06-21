package io.kmp.newssignal.domain

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

class DirectionSpec extends AnyWordSpec with Matchers {

  "Direction.fromString" should {

    "accept valid \"up\" value" in {
      val direction = Direction.Up
      Direction.fromString(direction.toString) shouldBe Right(direction)
    }

    "accept valid \"down\" value" in {
      val direction = Direction.Down
      Direction.fromString(direction.toString) shouldBe Right(direction)
    }

    "accept valid \"flat\" value" in {
      val direction = Direction.Flat
      Direction.fromString(direction.toString) shouldBe Right(direction)
    }

    "reject undefined value" in {
      val direction = Direction
      Direction.fromString(direction.toString).isLeft shouldBe true
    }

    "reject unknown value" in {
      val direction = "Anywhere"
      Direction.fromString(direction).isLeft shouldBe true
    }
  }

}
