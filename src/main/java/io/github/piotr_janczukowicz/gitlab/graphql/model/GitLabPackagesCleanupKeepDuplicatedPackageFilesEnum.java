package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum {
    ALL_PACKAGE_FILES("ALL_PACKAGE_FILES"),
    ONE_PACKAGE_FILE("ONE_PACKAGE_FILE"),
    TEN_PACKAGE_FILES("TEN_PACKAGE_FILES"),
    TWENTY_PACKAGE_FILES("TWENTY_PACKAGE_FILES"),
    THIRTY_PACKAGE_FILES("THIRTY_PACKAGE_FILES"),
    FORTY_PACKAGE_FILES("FORTY_PACKAGE_FILES"),
    FIFTY_PACKAGE_FILES("FIFTY_PACKAGE_FILES"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum> VALUE_INDEX =
            EnumUtils.index(GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum.class, constant -> constant.value);

    private final String value;

    GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum(final String value) {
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
    public static GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
