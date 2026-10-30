val root = project
  .in(file("."))
  .settings(
    name := "Resume",
    organization := "me.mpasa",
    version := "0.1-SNAPSHOT",
    scalaVersion := "3.10.0",
    scalacOptions := Seq(
      "-deprecation",
      "-Werror"
    ),
    libraryDependencies ++= Seq(
      "com.lihaoyi" %% "scalatags" % "0.13.1",
      "com.lihaoyi" %% "os-lib" % "0.11.10",
      "org.typelevel" %% "mouse" % "1.4.0"
    )
  )
