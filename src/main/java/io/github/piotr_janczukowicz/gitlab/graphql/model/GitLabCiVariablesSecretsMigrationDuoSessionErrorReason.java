package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiVariablesSecretsMigrationDuoSessionErrorReason {
    NO_SECRETS_CREATED("NO_SECRETS_CREATED"),
    FLOW_NOT_ENABLED("FLOW_NOT_ENABLED"),
    CONFIG_TIMEOUT("CONFIG_TIMEOUT"),
    NO_JOB_REFERENCES("NO_JOB_REFERENCES"),
    MULTIPLE_ENVIRONMENT_SCOPES("MULTIPLE_ENVIRONMENT_SCOPES"),
    UNSUPPORTED_JOB_NAMES("UNSUPPORTED_JOB_NAMES"),
    TOO_MANY_JOBS("TOO_MANY_JOBS"),
    ACCESS_LOST("ACCESS_LOST"),
    PROJECT_INACTIVE("PROJECT_INACTIVE"),
    SECRETS_MANAGER_INACTIVE("SECRETS_MANAGER_INACTIVE"),
    ENTITLEMENT_BLOCKED("ENTITLEMENT_BLOCKED"),
    START_FAILED("START_FAILED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiVariablesSecretsMigrationDuoSessionErrorReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabCiVariablesSecretsMigrationDuoSessionErrorReason.class,
                    GitLabCiVariablesSecretsMigrationDuoSessionErrorReason::value);

    private final String value;

    GitLabCiVariablesSecretsMigrationDuoSessionErrorReason(final String value) {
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
    public static GitLabCiVariablesSecretsMigrationDuoSessionErrorReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
