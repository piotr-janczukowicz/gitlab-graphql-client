package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAmazonS3ConfigurationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAmazonS3ConfigurationTypeSelectorImpl implements GitLabAmazonS3ConfigurationTypeSelector {

    private final Cursor cursor;

    GitLabAmazonS3ConfigurationTypeSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.requiredObject("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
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
