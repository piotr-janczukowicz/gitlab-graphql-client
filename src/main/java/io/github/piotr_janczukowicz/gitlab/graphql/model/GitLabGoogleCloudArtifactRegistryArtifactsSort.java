package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabGoogleCloudArtifactRegistryArtifactsSort {
    NAME_ASC("NAME_ASC"),
    NAME_DESC("NAME_DESC"),
    IMAGE_SIZE_BYTES_ASC("IMAGE_SIZE_BYTES_ASC"),
    IMAGE_SIZE_BYTES_DESC("IMAGE_SIZE_BYTES_DESC"),
    UPLOAD_TIME_ASC("UPLOAD_TIME_ASC"),
    UPLOAD_TIME_DESC("UPLOAD_TIME_DESC"),
    BUILD_TIME_ASC("BUILD_TIME_ASC"),
    BUILD_TIME_DESC("BUILD_TIME_DESC"),
    UPDATE_TIME_ASC("UPDATE_TIME_ASC"),
    UPDATE_TIME_DESC("UPDATE_TIME_DESC"),
    MEDIA_TYPE_ASC("MEDIA_TYPE_ASC"),
    MEDIA_TYPE_DESC("MEDIA_TYPE_DESC");

    private static final EnumUtils.ValueIndex<GitLabGoogleCloudArtifactRegistryArtifactsSort> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGoogleCloudArtifactRegistryArtifactsSort.class,
                    GitLabGoogleCloudArtifactRegistryArtifactsSort::value);

    private final String value;

    GitLabGoogleCloudArtifactRegistryArtifactsSort(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitLabGoogleCloudArtifactRegistryArtifactsSort of(final String value) {
        return VALUE_INDEX.require(value, "google cloud artifact registry artifacts sort");
    }
}
