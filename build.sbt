name := "play3-json-form"
// Klutch/punch patch: restore Scala 2.13 cross-compilation, which upstream dropped in the
// "Support Play 3" (#9) commit when it renamed play-json-form -> play3-json-form and switched
// scalaVersion straight to 3.3.6. The actual src/main sources have no Scala-3-only syntax (verified
// against upstream HEAD), so cross-building for 2.13 alongside 3.x is safe. Published via JitPack
// (com.github.ngohgia:play-json-form) since Maven Central only ever got the Scala-3-only build.
version := "1.3.0-punch1"

lazy val generator = (project in file("generator"))
  .settings(
    resolvers ++= Resolver.sonatypeOssRepos("public"),
    libraryDependencies += "com.eed3si9n" %% "treehugger" % "0.4.4",
    mainClass := Some("givers.form.generator.Main"),
    publish / skip := true
  )
scalaVersion := "2.13.18"
crossScalaVersions := Seq("2.13.18", "3.3.6")

Test / parallelExecution := false

libraryDependencies ++= Seq(
  "org.playframework" %% "play" % "3.0.11",
  "org.playframework" %% "play-test" % "3.0.11" % Test,
  "org.mockito" % "mockito-core" % "5.18.0" % Test,
  "com.lihaoyi" %% "utest" % "0.8.5" % Test
)
testFrameworks += new TestFramework("utest.runner.Framework")

coverageExcludedPackages := "givers.form.generated.*"

ThisBuild / organization := "io.github.tanin47"
ThisBuild / organizationName := "tanin47"
ThisBuild / organizationHomepage := Some(url("https://github.com/tanin47"))
ThisBuild / homepage := Some(url("https://github.com/tanin47/play-json-form"))

ThisBuild / scmInfo := Some(
  ScmInfo(
    url("https://github.com/tanin47/play-json-form"),
    "scm:git@github.com:tanin47/play-json-form.git"
  )
)

credentials += Credentials(Path.userHome / ".sbt" / "sonatype_central_credentials")

Test / publishArtifact := false

ThisBuild / publishMavenStyle := true
ThisBuild / pomIncludeRepository := { _ => false }
ThisBuild / publishTo := {
  val centralSnapshots = "https://central.sonatype.com/repository/maven-snapshots/"
  if (isSnapshot.value) Some("central-snapshots" at centralSnapshots)
  else localStaging.value
}

ThisBuild / licenses := Seq(("MIT", url("http://opensource.org/licenses/MIT")))

ThisBuild / developers := List(
  Developer(
    id = "tanin",
    name = "Tanin Na Nakorn",
    email = "@tanin",
    url = url("https://github.com/tanin47")
  )
)

versionScheme := Some("semver-spec")
