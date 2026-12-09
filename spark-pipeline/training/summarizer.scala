package training

import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions._
import org.apache.spark.ml.feature.{Tokenizer, HashingTF, IDF}

object summarizer {

  def summarize(df: DataFrame, spark: SparkSession): DataFrame = {

    import spark.implicits._

    val tokenizer = new Tokenizer()
      .setInputCol("chunk")
      .setOutputCol("words")

    val wordsDF = tokenizer.transform(df)

    val hashingTF = new HashingTF()
      .setInputCol("words")
      .setOutputCol("rawFeatures")
      .setNumFeatures(2000)

    val featurizedDF = hashingTF.transform(wordsDF)

    val idf = new IDF()
      .setInputCol("rawFeatures")
      .setOutputCol("features")

    val idfModel = idf.fit(featurizedDF)
    val rescaledDF = idfModel.transform(featurizedDF)

    val scored = rescaledDF
      .withColumn("score", expr("aggregate(features, 0D, (acc, x) -> acc + x)"))
      .orderBy(desc("score"))
      .limit(5)

    scored.select("chunk", "score")
  }
}