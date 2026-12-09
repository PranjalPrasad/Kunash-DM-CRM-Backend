package com.DM.CRM.provider;

/** Answers the AI chat. app.provider.ai = demo or gemini. The prompt is built on the server (Step 17). */
public interface AiProvider {

    String ask(String prompt);

    void ping();
}
