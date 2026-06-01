package com.sos.helper;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.moderations.ModerationCreateParams;
import com.openai.models.moderations.Moderation;
import com.sos.dto.servico.ModerationResult;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class OpenAIModerationHelper {

    private static final Logger log = LoggerFactory.getLogger(OpenAIModerationHelper.class);

    @Value("${openai.api.key:${OPENAI_API_KEY:}}")
    private String apiKey;

    private OpenAIClient client;

    @PostConstruct
    private void init() {
        if (!StringUtils.hasText(apiKey)) {
            log.warn("OpenAI API key is not set. OpenAI moderation client will be disabled.\n" +
                "Set environment variable OPENAI_API_KEY or property openai.api.key to enable it.");
            this.client = null;
            return;
        }

        this.client = OpenAIOkHttpClient.builder()
            .apiKey(apiKey)
            .build();
    }

    public ModerationResult checkText(String text) {
        if (client == null) {
            return new ModerationResult(false, "", "");
        }

        ModerationCreateParams params = ModerationCreateParams.builder()
            .model("omni-moderation-latest")
            .input(text)
            .build();

        Moderation moderation = client.moderations()
            .create(params)
            .results()
            .get(0);

        return new ModerationResult(
            moderation.flagged(),
            moderation.categories().toString(),
            moderation.categoryScores().toString()
        );
    }

    public boolean isSafe(String text) {
        return !checkText(text).flagged();
    }
}