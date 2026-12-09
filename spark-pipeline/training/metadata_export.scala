package training

import java.io.{File, PrintWriter}
import java.time.LocalDateTime
import org.apache.spark.sql.DataFrame

object metadata_export {

  def exportMetadata(df: DataFrame, outputPath: String): Unit = {

    val numChunks = df.count()
    val embeddingDim = df.select("embedding").head().getSeq[Double](0).size
    val timestamp = LocalDateTime.now().toString

    val json =
      s"""
         {
           "num_chunks": $numChunks,
           "embedding_dimension": $embeddingDim,
           "generated_at": "$timestamp",
           "version": "1.0"
         }
       """

    val file = new File(outputPath + "/metadata.json")
    val writer = new PrintWriter(file)
    writer.write(json)
    writer.close()
  }
}