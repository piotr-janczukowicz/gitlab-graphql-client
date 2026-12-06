package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupSecretsManagerStatus {
    PROVISIONING("PROVISIONING"),
    ACTIVE("ACTIVE"),
    DEPROVISIONING("DEPROVISIONING"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabGroupSecretsManagerStatus> VALUE_INDEX =
            EnumUtils.index(GitLabGroupSecretsManagerStatus.class, GitLabGroupSecretsManagerStatus::value);

    private final String value;

    GitLabGroupSecretsManagerStatus(final String value) {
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
    public static GitLabGroupSecretsManagerStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
