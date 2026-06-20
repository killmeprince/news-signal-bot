
ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.12.21"
ThisBuild / organization := "io.kmp"

lazy val root = (project in file("."))
  .settings(
    name := "scala-news-signal-bot",

    Compile / scalaSource := baseDirectory.value / "app",
    Test / scalaSource :=  baseDirectory.value / "test",

    libraryDependencies ++= Seq("org.scalatest" %% "scalatest" % "3.2.19")
  )
