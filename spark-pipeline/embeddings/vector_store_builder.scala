package embeddings

import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions._

object vector_store_builder {

  def build(df: DataFrame, outputPath: String): Unit = {
    val embeddings = df.select("embedding").collect().map(_.getSeq[Double](0).toArray)
    val chunks = df.select("chunk").collect().map(_.getString(0))

    import java.io._

    val embOut = new FileOutputStream(outputPath + "/embeddings.npy")
    val npy = ai.djl.ndarray.NDManager.newBaseManager().create(embeddings)
    npy.save(embOut)

    val writer = new PrintWriter(new File(outputPath + "/chunks.json"))
    writer.write(chunks.mkString("[\"", "\",\"", "\"]"))
    writer.close()
  }
}