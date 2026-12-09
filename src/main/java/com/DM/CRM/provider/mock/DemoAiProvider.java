package com.DM.CRM.provider.mock;

import com.DM.CRM.provider.AiProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.provider.ai", havingValue = "demo", matchIfMissing = true)
public class DemoAiProvider implements AiProvider {

    @Override
    public String ask(String prompt) {
        return "Demo mode: AI is switched off. Set app.provider.ai=gemini and GEMINI_KEY to get real answers.";
    }

    @Override
    public void ping() {
        // always fine
    }
}
