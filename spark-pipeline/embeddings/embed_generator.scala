package embeddings

import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions._
import ai.djl.Model
import ai.djl.inference.Predictor
import ai.djl.repository.zoo.ZooModel
import ai.djl.translate.TranslateException
import ai.djl.modality.nlp.embedding.WordEmbedding

object embed_generator {

  def generateEmbeddings(df: DataFrame, spark: SparkSession): DataFrame = {
    import spark.implicits._

    val model: ZooModel[String, Array[Float]] =
      ai.djl.repository.zoo.ZooModel.loadModel(“ai.djl.huggingface.embedding”)

    val predictor: Predictor[String, Array[Float]] = model.newPredictor()

    val embedUDF = udf { text: String =>
      predictor.predict(text).map(_.toDouble)
    }

    df.withColumn(“embedding”, embedUDF(col(“chunk”)))
  }
}
