package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiRunnerCreationMethod {
    REGISTRATION_TOKEN("REGISTRATION_TOKEN"),
    AUTHENTICATED_USER("AUTHENTICATED_USER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiRunnerCreationMethod> VALUE_INDEX =
            EnumUtils.index(GitLabCiRunnerCreationMethod.class, GitLabCiRunnerCreationMethod::value);

    private final String value;

    GitLabCiRunnerCreationMethod(final String value) {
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
    public static GitLabCiRunnerCreationMethod of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
