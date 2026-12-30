import play.sbt.PlayImport.*
import sbt.*

object AppDependencies {
  val bootStrapPlayVersion = "10.10.0"
  private lazy val logbackVersion           = "1.6.10"

  val compile: Seq[ModuleID] = Seq(
    ws,
    "uk.gov.hmrc" %% "bootstrap-frontend-play-30" % bootStrapPlayVersion
  )

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"         %% "bootstrap-test-play-30" % bootStrapPlayVersion % "test",
    "com.vladsch.flexmark" % "flexmark-all"           % "0.64.0"             % "test",
    "org.scalatest"       %% "scalatest"              % "3.2.19"             % "test"
  )
}
