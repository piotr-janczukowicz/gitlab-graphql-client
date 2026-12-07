package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiGovernanceSessionUsageUnavailableReason {
    NOT_BILLED("NOT_BILLED"),
    ANALYTICS_OFF("ANALYTICS_OFF"),
    NO_RECENT_SYNC("NO_RECENT_SYNC"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiGovernanceSessionUsageUnavailableReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabAiGovernanceSessionUsageUnavailableReason.class,
                    GitLabAiGovernanceSessionUsageUnavailableReason::value);

    private final String value;

    GitLabAiGovernanceSessionUsageUnavailableReason(final String value) {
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
    public static GitLabAiGovernanceSessionUsageUnavailableReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
