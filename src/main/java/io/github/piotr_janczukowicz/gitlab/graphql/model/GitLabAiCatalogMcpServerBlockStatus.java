package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogMcpServerBlockStatus {
    ACTIVE("ACTIVE"),
    BLOCKED("BLOCKED"),
    BLOCKED_BY_ANCESTOR("BLOCKED_BY_ANCESTOR"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogMcpServerBlockStatus> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogMcpServerBlockStatus.class, GitLabAiCatalogMcpServerBlockStatus::value);

    private final String value;

    GitLabAiCatalogMcpServerBlockStatus(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabAiCatalogMcpServerBlockStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
