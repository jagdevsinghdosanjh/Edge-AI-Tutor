import numpy as np
import json

class SemanticSearch:
    def __init__(self, embeddings_path: str, chunks_path: str):
        self.embeddings = np.load(embeddings_path)
        with open(chunks_path, "r", encoding="utf-8") as f:
            self.chunks = json.load(f)

    def search(self, query_embedding: list[float], top_k: int = 5):
        query = np.array(query_embedding)
        scores = self.embeddings @ query  # cosine similarity if normalized
        top_indices = scores.argsort()[::-1][:top_k]

        return [
            {"chunk": self.chunks[i], "score": float(scores[i])}
            for i in top_indices
        ]
# import numpy as np
# from sklearn.metrics.pairwise import cosine_similarity

# class SemanticSearch:
#     def __init__(self, embeddings_path, chunks_path):
#         self.embeddings = np.load(embeddings_path)
#         import json
#         with open(chunks_path, “r”) as f:
#             self.chunks = json.load(f)

#     def search(self, query_embedding, top_k=3):
#         sims = cosine_similarity([query_embedding], self.embeddings)[0]
#         idx = sims.argsort()[-top_k:][::-1]
#         return [(self.chunks[i], sims[i]) for i in idx]