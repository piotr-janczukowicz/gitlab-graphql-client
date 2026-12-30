package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiDuoChatUnavailableReason {
    NONE("NONE"),
    DUO_TURNED_OFF("DUO_TURNED_OFF"),
    IDENTITY_VERIFICATION_REQUIRED("IDENTITY_VERIFICATION_REQUIRED"),
    SUBSCRIPTION_EXPIRED("SUBSCRIPTION_EXPIRED"),
    DEFAULT_NAMESPACE_MISSING("DEFAULT_NAMESPACE_MISSING"),
    TRIAL_EXPIRED("TRIAL_EXPIRED"),
    TRIAL_PENDING("TRIAL_PENDING"),
    ACCESS_DENIED("ACCESS_DENIED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiDuoChatUnavailableReason> VALUE_INDEX =
            EnumUtils.index(GitLabAiDuoChatUnavailableReason.class, GitLabAiDuoChatUnavailableReason::value);

    private final String value;

    GitLabAiDuoChatUnavailableReason(final String value) {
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
    public static GitLabAiDuoChatUnavailableReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
