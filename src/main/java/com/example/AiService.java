package com.example;

import dev.langchain4j.model.openai.OpenAiChatModel;
import io.vertx.core.Future;

public class AiService {

	private final OpenAiChatModel model;

	public AiService() {
		this.model = OpenAiChatModel.builder().apiKey(System.getenv("DEEPSEEK_API_KEY"))
				.baseUrl("https://api.deepseek.com")
				.modelName("deepseek-chat")
				.build();
	}

	public Future<String> ask(String input) {
		return Future.succeededFuture(model.chat(input).toString());
	}
}
