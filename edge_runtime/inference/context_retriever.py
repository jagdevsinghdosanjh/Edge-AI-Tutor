class ContextRetriever:
    def build_context(self, results):
        return "\n\n".join([chunk for chunk, score in results])
