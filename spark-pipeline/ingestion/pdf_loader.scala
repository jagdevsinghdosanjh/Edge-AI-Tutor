package ingestion

import org.apache.pdfbox.pdmodel.PDDocument
import org.apache.pdfbox.text.PDFTextStripper
import org.apache.spark.sql.{SparkSession, DataFrame}
import org.apache.spark.sql.functions._

object pdf_loader {

  def loadPDFs(spark: SparkSession, inputPath: String): DataFrame = {
    import spark.implicits._

    val files = new java.io.File(inputPath).listFiles
      .filter(_.getName.endsWith(“.pdf”))
      .map(_.getAbsolutePath)

    val pdfText = files.map { file =>
      val doc = PDDocument.load(new java.io.File(file))
      val stripper = new PDFTextStripper()
      val text = stripper.getText(doc)
      doc.close()
      (file, text)
    }

    pdfText.toSeq.toDF(“filename”, “content”)
  }
}
