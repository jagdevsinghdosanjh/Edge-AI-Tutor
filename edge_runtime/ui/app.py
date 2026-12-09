from fastapi import FastAPI
from pydantic import BaseModel

from edge_runtime.inference.semantic_search import SemanticSearch
from edge_runtime.inference.context_retriever import ContextRetriever
from edge_runtime.inference.answer_generator import AnswerGenerator

app = FastAPI()

search_engine = SemanticSearch("edge_runtime/model/embeddings.npy", "edge_runtime/model/chunks.json")
context_builder = ContextRetriever()
answer_gen = AnswerGenerator("edge_runtime/model/tutor_model.onnx")


class Query(BaseModel):
    question: str
    embedding: list[float]


@app.post("/ask")
def ask(query: Query):
    results = search_engine.search(query.embedding)
    context = context_builder.build_context(results)
    answer = answer_gen.generate(context, query.question)
    return {"answer": answer}