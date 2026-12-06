package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiAcceptedSelfHostedModels {
    CODEGEMMA("CODEGEMMA"),
    CODELLAMA("CODELLAMA"),
    CODESTRAL("CODESTRAL"),
    MISTRAL("MISTRAL"),
    MIXTRAL("MIXTRAL"),
    DEEPSEEKCODER("DEEPSEEKCODER"),
    LLAMA3("LLAMA3"),
    CLAUDE_3("CLAUDE_3"),
    GPT("GPT"),
    GEMINI("GEMINI"),
    EMBEDDING("EMBEDDING"),
    QWEN("QWEN"),
    GENERAL("GENERAL");

    private static final EnumUtils.ValueIndex<GitLabAiAcceptedSelfHostedModels> VALUE_INDEX =
            EnumUtils.index(GitLabAiAcceptedSelfHostedModels.class, GitLabAiAcceptedSelfHostedModels::value);

    private final String value;

    GitLabAiAcceptedSelfHostedModels(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitLabAiAcceptedSelfHostedModels of(final String value) {
        return VALUE_INDEX.require(value, "ai accepted self hosted models");
    }
}
