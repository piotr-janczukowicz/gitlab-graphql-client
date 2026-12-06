package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectSecretsManagerStatus {
    PROVISIONING("PROVISIONING"),
    ACTIVE("ACTIVE"),
    DEPROVISIONING("DEPROVISIONING"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabProjectSecretsManagerStatus> VALUE_INDEX =
            EnumUtils.index(GitLabProjectSecretsManagerStatus.class, GitLabProjectSecretsManagerStatus::value);

    private final String value;

    GitLabProjectSecretsManagerStatus(final String value) {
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
    public static GitLabProjectSecretsManagerStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
