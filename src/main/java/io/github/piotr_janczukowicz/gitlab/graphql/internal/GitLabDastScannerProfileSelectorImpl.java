package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScanTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScannerProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabDastScannerProfileSelectorImpl implements GitLabDastScannerProfileSelector {

    private final Cursor cursor;

    GitLabDastScannerProfileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String editPath() {
        return cursor.scalar("editPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String profileName() {
        return cursor.scalar("profileName", LeafType.STRING);
    }

    @Override
    public List<String> referencedInSecurityPolicies() {
        return cursor.scalarList("referencedInSecurityPolicies", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDastScanTypeEnum scanType() {
        return cursor.scalar("scanType", LeafType.ofEnum(GitLabDastScanTypeEnum::of, GitLabDastScanTypeEnum.PASSIVE));
    }

    @Override
    public boolean showDebugMessages() {
        return cursor.requiredScalar("showDebugMessages", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer spiderTimeout() {
        return cursor.scalar("spiderTimeout", LeafType.INT);
    }

    @Deprecated(since = "15.8")
    @Override
    public List<String> tagList() {
        return cursor.scalarList("tagList", LeafType.STRING);
    }

    @Override
    public @Nullable Integer targetTimeout() {
        return cursor.scalar("targetTimeout", LeafType.INT);
    }

    @Override
    public boolean useAjaxSpider() {
        return cursor.requiredScalar("useAjaxSpider", LeafType.BOOLEAN);
    }
}
