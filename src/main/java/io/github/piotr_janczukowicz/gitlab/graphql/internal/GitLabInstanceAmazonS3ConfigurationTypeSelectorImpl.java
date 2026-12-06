package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAmazonS3ConfigurationTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

@Deprecated
final class GitLabInstanceAmazonS3ConfigurationTypeSelectorImpl
        implements GitLabInstanceAmazonS3ConfigurationTypeSelector {

    private final Cursor cursor;

    GitLabInstanceAmazonS3ConfigurationTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String accessKeyXid() {
        return cursor.requiredScalar("accessKeyXid", LeafType.STRING);
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public String awsRegion() {
        return cursor.requiredScalar("awsRegion", LeafType.STRING);
    }

    @Override
    public String bucketName() {
        return cursor.requiredScalar("bucketName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
