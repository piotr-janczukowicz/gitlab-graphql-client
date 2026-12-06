package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerExpirationPolicyKeepEnum {
    ONE_TAG("ONE_TAG"),
    FIVE_TAGS("FIVE_TAGS"),
    TEN_TAGS("TEN_TAGS"),
    TWENTY_FIVE_TAGS("TWENTY_FIVE_TAGS"),
    FIFTY_TAGS("FIFTY_TAGS"),
    ONE_HUNDRED_TAGS("ONE_HUNDRED_TAGS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabContainerExpirationPolicyKeepEnum> VALUE_INDEX =
            EnumUtils.index(GitLabContainerExpirationPolicyKeepEnum.class, constant -> constant.value);

    private final String value;

    GitLabContainerExpirationPolicyKeepEnum(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabContainerExpirationPolicyKeepEnum of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
