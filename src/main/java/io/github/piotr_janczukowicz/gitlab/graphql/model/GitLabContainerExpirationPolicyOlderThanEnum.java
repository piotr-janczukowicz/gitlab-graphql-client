package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerExpirationPolicyOlderThanEnum {
    ONE_DAY("ONE_DAY"),
    THREE_DAYS("THREE_DAYS"),
    SEVEN_DAYS("SEVEN_DAYS"),
    FOURTEEN_DAYS("FOURTEEN_DAYS"),
    THIRTY_DAYS("THIRTY_DAYS"),
    SIXTY_DAYS("SIXTY_DAYS"),
    NINETY_DAYS("NINETY_DAYS"),
    ONE_HUNDRED_EIGHTY_DAYS("ONE_HUNDRED_EIGHTY_DAYS"),
    THREE_HUNDRED_SIXTY_FIVE_DAYS("THREE_HUNDRED_SIXTY_FIVE_DAYS"),
    SEVEN_HUNDRED_THIRTY_DAYS("SEVEN_HUNDRED_THIRTY_DAYS"),
    ONE_THOUSAND_NINETY_FIVE_DAYS("ONE_THOUSAND_NINETY_FIVE_DAYS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabContainerExpirationPolicyOlderThanEnum> VALUE_INDEX =
            EnumUtils.index(GitLabContainerExpirationPolicyOlderThanEnum.class, constant -> constant.value);

    private final String value;

    GitLabContainerExpirationPolicyOlderThanEnum(final String value) {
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
    public static GitLabContainerExpirationPolicyOlderThanEnum of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
