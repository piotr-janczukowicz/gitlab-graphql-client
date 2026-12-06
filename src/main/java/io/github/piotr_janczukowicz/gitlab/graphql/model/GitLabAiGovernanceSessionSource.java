package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiGovernanceSessionSource {
    GITLAB_DUO("GITLAB_DUO"),
    CLAUDE_CODE_COMPLIANCE_API("CLAUDE_CODE_COMPLIANCE_API"),
    CLAUDE_CODE_GLAB("CLAUDE_CODE_GLAB"),
    MCP("MCP"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiGovernanceSessionSource> VALUE_INDEX =
            EnumUtils.index(GitLabAiGovernanceSessionSource.class, GitLabAiGovernanceSessionSource::value);

    private final String value;

    GitLabAiGovernanceSessionSource(final String value) {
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
    public static GitLabAiGovernanceSessionSource of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
