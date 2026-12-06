package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabVerificationStatus {
    UNVERIFIED("UNVERIFIED"),
    VERIFIED("VERIFIED"),
    SAME_USER_DIFFERENT_EMAIL("SAME_USER_DIFFERENT_EMAIL"),
    OTHER_USER("OTHER_USER"),
    UNVERIFIED_KEY("UNVERIFIED_KEY"),
    UNKNOWN_KEY("UNKNOWN_KEY"),
    MULTIPLE_SIGNATURES("MULTIPLE_SIGNATURES"),
    REVOKED_KEY("REVOKED_KEY"),
    VERIFIED_SYSTEM("VERIFIED_SYSTEM"),
    UNVERIFIED_AUTHOR_EMAIL("UNVERIFIED_AUTHOR_EMAIL"),
    EXPIRED_KEY("EXPIRED_KEY"),
    VERIFIED_CA("VERIFIED_CA"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabVerificationStatus> VALUE_INDEX =
            EnumUtils.index(GitLabVerificationStatus.class, GitLabVerificationStatus::value);

    private final String value;

    GitLabVerificationStatus(final String value) {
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
    public static GitLabVerificationStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
