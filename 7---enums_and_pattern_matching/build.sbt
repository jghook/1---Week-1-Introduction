val scala3Version = "3.3.4"

lazy val root = project
  .in(file("."))
  .settings(
    name := "7 - Enums_and_Pattern_Matching",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.19" % Test,
    libraryDependencies += "org.scala-lang.modules" %% "scala-xml" % "2.3.0",
    libraryDependencies += "org.scala-lang.modules" %% "scala-parser-combinators" % "2.4.0",
    libraryDependencies += "org.scalactic" %% "scalactic" % "3.2.19"

  )
