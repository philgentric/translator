package translator;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;

import java.time.Duration;

//**********************************************************
public class Ollama
//**********************************************************
{
    private static final boolean USE_NEW_API = true; // Set to false to use old API

    //**********************************************************
    public static ChatLanguageModel get_model(String model_name)
    //**********************************************************
    {
        if (USE_NEW_API) {
            // Modern LangChain4j API (1.24.1+)
            return OllamaChatModel.builder()
                                  .baseUrl("http://127.0.0.1:11434/")
                                  .modelName(model_name)
                                  .temperature(0.0)
                                  .timeout(Duration.ofMinutes(5))
                                  .build();
        } else {
            // Legacy API (0.36.2) - kept for compatibility
            return Ollama.get_model_legacy(model_name);
        }
    }
}