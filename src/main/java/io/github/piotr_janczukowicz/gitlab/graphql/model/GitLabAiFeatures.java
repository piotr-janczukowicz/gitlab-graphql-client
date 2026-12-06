package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiFeatures {
    CODE_GENERATIONS("CODE_GENERATIONS"),
    CODE_COMPLETIONS("CODE_COMPLETIONS"),
    DUO_CHAT("DUO_CHAT"),
    DUO_CHAT_EXPLAIN_CODE("DUO_CHAT_EXPLAIN_CODE"),
    DUO_CHAT_WRITE_TESTS("DUO_CHAT_WRITE_TESTS"),
    DUO_CHAT_REFACTOR_CODE("DUO_CHAT_REFACTOR_CODE"),
    DUO_CHAT_FIX_CODE("DUO_CHAT_FIX_CODE"),
    REVIEW_MERGE_REQUEST("REVIEW_MERGE_REQUEST"),
    DUO_AGENT_PLATFORM("DUO_AGENT_PLATFORM"),
    DUO_AGENT_PLATFORM_AGENTIC_CHAT("DUO_AGENT_PLATFORM_AGENTIC_CHAT"),
    REVIEW_MERGE_REQUEST_DAP("REVIEW_MERGE_REQUEST_DAP"),
    SECRET_VULNERABILITY_FP_DETECTION("SECRET_VULNERABILITY_FP_DETECTION"),
    DUO_DEVELOPER("DUO_DEVELOPER"),
    RECOMMEND_REVIEWERS_ASSIGN("RECOMMEND_REVIEWERS_ASSIGN"),
    DUO_CHAT_TROUBLESHOOT_JOB("DUO_CHAT_TROUBLESHOOT_JOB"),
    GENERATE_COMMIT_MESSAGE("GENERATE_COMMIT_MESSAGE"),
    SUMMARIZE_NEW_MERGE_REQUEST("SUMMARIZE_NEW_MERGE_REQUEST"),
    DUO_CHAT_EXPLAIN_VULNERABILITY("DUO_CHAT_EXPLAIN_VULNERABILITY"),
    RESOLVE_VULNERABILITY("RESOLVE_VULNERABILITY"),
    SUMMARIZE_REVIEW("SUMMARIZE_REVIEW"),
    GLAB_ASK_GIT_COMMAND("GLAB_ASK_GIT_COMMAND"),
    DUO_CHAT_SUMMARIZE_COMMENTS("DUO_CHAT_SUMMARIZE_COMMENTS"),
    SAST_VULNERABILITY_FP_DETECTION("SAST_VULNERABILITY_FP_DETECTION"),
    SAST_VULNERABILITY_RESOLUTION("SAST_VULNERABILITY_RESOLUTION"),
    SECURITY_REVIEW("SECURITY_REVIEW"),
    RESOLVE_DEPENDENCY_BUMP("RESOLVE_DEPENDENCY_BUMP"),
    BL_SECURITY("BL_SECURITY"),
    RISK_CLASSIFICATION("RISK_CLASSIFICATION"),
    REVIEW_MERGE_REQUEST_DAP_STANDARD("REVIEW_MERGE_REQUEST_DAP_STANDARD"),
    VULNERABILITY_CONTEXT_FLOW("VULNERABILITY_CONTEXT_FLOW");

    private static final EnumUtils.ValueIndex<GitLabAiFeatures> VALUE_INDEX =
            EnumUtils.index(GitLabAiFeatures.class, GitLabAiFeatures::value);

    private final String value;

    GitLabAiFeatures(final String value) {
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
    public static GitLabAiFeatures of(final String value) {
        return VALUE_INDEX.require(value, "ai features");
    }
}
