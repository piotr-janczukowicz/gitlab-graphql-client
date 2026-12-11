package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiVariablesSecretsMigrationStartErrorReason {
    RUN_IN_PROGRESS("RUN_IN_PROGRESS"),
    INVALID_VARIABLES("INVALID_VARIABLES"),
    INVALID_ITEMS("INVALID_ITEMS"),
    INVALID_SECRET_NAMES("INVALID_SECRET_NAMES"),
    SECRETS_LIMIT_EXCEEDED("SECRETS_LIMIT_EXCEEDED"),
    ACCESS_LOST("ACCESS_LOST"),
    PROJECT_INACTIVE("PROJECT_INACTIVE"),
    SECRETS_MANAGER_INACTIVE("SECRETS_MANAGER_INACTIVE"),
    ENTITLEMENT_BLOCKED("ENTITLEMENT_BLOCKED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiVariablesSecretsMigrationStartErrorReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabCiVariablesSecretsMigrationStartErrorReason.class,
                    GitLabCiVariablesSecretsMigrationStartErrorReason::value);

    private final String value;

    GitLabCiVariablesSecretsMigrationStartErrorReason(final String value) {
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
    public static GitLabCiVariablesSecretsMigrationStartErrorReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
