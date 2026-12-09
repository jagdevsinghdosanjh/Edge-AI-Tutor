package export

import ai.onnxruntime._
import java.nio.file.{Files, Paths}

object onnx_export {

  def exportModel(modelPath: String, outputPath: String): Unit = {
    val bytes = Files.readAllBytes(Paths.get(modelPath))
    Files.write(Paths.get(outputPath), bytes)
  }
}
