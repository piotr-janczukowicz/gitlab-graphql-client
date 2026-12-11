package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiVariablesSecretsMigrationFailureReason {
    SECRET_OPERATION_IN_PROGRESS("SECRET_OPERATION_IN_PROGRESS"),
    OPENBAO_UNAVAILABLE("OPENBAO_UNAVAILABLE"),
    CREATE_FAILED("CREATE_FAILED"),
    SECRET_EXISTS("SECRET_EXISTS"),
    VARIABLE_CHANGED("VARIABLE_CHANGED"),
    ACCESS_LOST("ACCESS_LOST"),
    ENTITLEMENT_BLOCKED("ENTITLEMENT_BLOCKED"),
    PROJECT_INACTIVE("PROJECT_INACTIVE"),
    SECRETS_MANAGER_INACTIVE("SECRETS_MANAGER_INACTIVE"),
    INTERRUPTED("INTERRUPTED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiVariablesSecretsMigrationFailureReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabCiVariablesSecretsMigrationFailureReason.class,
                    GitLabCiVariablesSecretsMigrationFailureReason::value);

    private final String value;

    GitLabCiVariablesSecretsMigrationFailureReason(final String value) {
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
    public static GitLabCiVariablesSecretsMigrationFailureReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
