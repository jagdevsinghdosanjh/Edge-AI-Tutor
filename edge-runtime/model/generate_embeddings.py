import numpy as np

# Example: 3 chunks × 384‑dim embeddings
embeddings = np.random.rand(3, 384).astype("float32")

np.save("embeddings.npy", embeddings)

print("embeddings.npy generated successfully.")