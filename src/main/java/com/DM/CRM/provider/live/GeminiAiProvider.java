package com.DM.CRM.provider.live;

import com.DM.CRM.exception.NotConfiguredException;
import com.DM.CRM.provider.AiProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/** Real Gemini. Empty until GEMINI_KEY is given. The key stays on the server only. */
@Component
@ConditionalOnProperty(name = "app.provider.ai", havingValue = "gemini")
public class GeminiAiProvider implements AiProvider {

    @Override
    public String ask(String prompt) {
        throw new NotConfiguredException("GeminiAiProvider.ask is not finished yet");
    }

    @Override
    public void ping() {
        throw new NotConfiguredException("Gemini key is missing (GEMINI_KEY)");
    }
}
