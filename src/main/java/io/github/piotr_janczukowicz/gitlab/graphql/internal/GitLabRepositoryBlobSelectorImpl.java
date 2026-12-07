package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlameSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobViewerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryBlobBlameFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryBlobBlameFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryBlobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRepositoryBlobSelectorImpl implements GitLabRepositoryBlobSelector {

    private final Cursor cursor;

    GitLabRepositoryBlobSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean archived() {
        return cursor.scalar("archived", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R auxiliaryViewer(
            final Function<GitLabBlobViewerSelector, R> selection) {
        return cursor.object("auxiliaryViewer", child -> selection.apply(new GitLabBlobViewerSelectorImpl(child)));
    }

    @Override
    public @Nullable String base64EncodedBlob() {
        return cursor.scalar("base64EncodedBlob", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R blame(
            final GitLabRepositoryBlobBlameFilter filter, final Function<GitLabBlameSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "blame",
                child -> selection.apply(new GitLabBlameSelectorImpl(child)),
                Argument.of("fromLine", "Int", filter.fromLine()),
                Argument.of("ignoreRevs", "Boolean", filter.ignoreRevs()),
                Argument.of("toLine", "Int", filter.toLine()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R blame(final Function<GitLabBlameSelector, R> selection) {
        return blame(GitLabRepositoryBlobBlameFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String blamePath() {
        return cursor.scalar("blamePath", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean canCurrentUserPushToBranch() {
        return cursor.scalar("canCurrentUserPushToBranch", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean canModifyBlob() {
        return cursor.scalar("canModifyBlob", LeafType.BOOLEAN);
    }

    @Override
    public boolean canModifyBlobWithWebIde() {
        return cursor.requiredScalar("canModifyBlobWithWebIde", LeafType.BOOLEAN);
    }

    @Deprecated(since = "19.7")
    @Override
    public @Nullable String codeNavigationPath() {
        return cursor.scalar("codeNavigationPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> codeOwners(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.list("codeOwners", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String editBlobPath() {
        return cursor.scalar("editBlobPath", LeafType.STRING);
    }

    @Override
    public @Nullable String environmentExternalUrlForRouteMap() {
        return cursor.scalar("environmentExternalUrlForRouteMap", LeafType.STRING);
    }

    @Override
    public @Nullable String environmentFormattedExternalUrl() {
        return cursor.scalar("environmentFormattedExternalUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String externalStorage() {
        return cursor.scalar("externalStorage", LeafType.STRING);
    }

    @Override
    public @Nullable String externalStorageUrl() {
        return cursor.scalar("externalStorageUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String fileType() {
        return cursor.scalar("fileType", LeafType.STRING);
    }

    @Override
    public @Nullable String findFilePath() {
        return cursor.scalar("findFilePath", LeafType.STRING);
    }

    @Override
    public @Nullable String forkAndEditPath() {
        return cursor.scalar("forkAndEditPath", LeafType.STRING);
    }

    @Override
    public @Nullable String forkAndViewPath() {
        return cursor.scalar("forkAndViewPath", LeafType.STRING);
    }

    @Override
    public @Nullable String gitpodBlobUrl() {
        return cursor.scalar("gitpodBlobUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String historyPath() {
        return cursor.scalar("historyPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String ideEditPath() {
        return cursor.scalar("ideEditPath", LeafType.STRING);
    }

    @Override
    public @Nullable String ideForkAndEditPath() {
        return cursor.scalar("ideForkAndEditPath", LeafType.STRING);
    }

    @Override
    public @Nullable String language() {
        return cursor.scalar("language", LeafType.STRING);
    }

    @Override
    public @Nullable String lfsOid() {
        return cursor.scalar("lfsOid", LeafType.STRING);
    }

    @Override
    public @Nullable String mode() {
        return cursor.scalar("mode", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public String oid() {
        return cursor.requiredScalar("oid", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable String permalinkPath() {
        return cursor.scalar("permalinkPath", LeafType.STRING);
    }

    @Override
    public @Nullable String pipelineEditorPath() {
        return cursor.scalar("pipelineEditorPath", LeafType.STRING);
    }

    @Override
    public @Nullable String plainData() {
        return cursor.scalar("plainData", LeafType.STRING);
    }

    @Override
    public @Nullable String projectBlobPathRoot() {
        return cursor.scalar("projectBlobPathRoot", LeafType.STRING);
    }

    @Override
    public @Nullable String rawBlob() {
        return cursor.scalar("rawBlob", LeafType.STRING);
    }

    @Override
    public @Nullable String rawPath() {
        return cursor.scalar("rawPath", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger rawSize() {
        return cursor.scalar("rawSize", LeafType.BIG_INTEGER);
    }

    @Override
    public @Nullable String rawTextBlob() {
        return cursor.scalar("rawTextBlob", LeafType.STRING);
    }

    @Override
    public @Nullable String replacePath() {
        return cursor.scalar("replacePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R richViewer(final Function<GitLabBlobViewerSelector, R> selection) {
        return cursor.object("richViewer", child -> selection.apply(new GitLabBlobViewerSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean showDuoWorkflowAction() {
        return cursor.scalar("showDuoWorkflowAction", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R simpleViewer(final Function<GitLabBlobViewerSelector, R> selection) {
        return cursor.requiredObject("simpleViewer", child -> selection.apply(new GitLabBlobViewerSelectorImpl(child)));
    }

    @Override
    public @Nullable BigInteger size() {
        return cursor.scalar("size", LeafType.BIG_INTEGER);
    }

    @Override
    public @Nullable Boolean storedExternally() {
        return cursor.scalar("storedExternally", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }
}
