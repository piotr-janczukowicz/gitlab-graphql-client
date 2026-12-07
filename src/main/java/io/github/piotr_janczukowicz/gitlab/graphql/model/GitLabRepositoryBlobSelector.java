package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.math.BigInteger;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabRepositoryBlobSelector {

    @Nullable Boolean archived();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R auxiliaryViewer(Function<GitLabBlobViewerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String base64EncodedBlob();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R blame(
            GitLabRepositoryBlobBlameFilter filter, Function<GitLabBlameSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R blame(Function<GitLabBlameSelector, R> selection);

    @Nullable String blamePath();

    @Nullable Boolean canCurrentUserPushToBranch();

    @Nullable Boolean canModifyBlob();

    boolean canModifyBlobWithWebIde();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.7")
    @Nullable String codeNavigationPath();

    <R extends @Nullable Object> List<R> codeOwners(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String editBlobPath();

    @Nullable String environmentExternalUrlForRouteMap();

    @Nullable String environmentFormattedExternalUrl();

    @Nullable String externalStorage();

    @Nullable String externalStorageUrl();

    @Nullable String fileType();

    @Nullable String findFilePath();

    @Nullable String forkAndEditPath();

    @Nullable String forkAndViewPath();

    @Nullable String gitpodBlobUrl();

    @Nullable String historyPath();

    String id();

    @Nullable String ideEditPath();

    @Nullable String ideForkAndEditPath();

    @Nullable String language();

    @Nullable String lfsOid();

    @Nullable String mode();

    @Nullable String name();

    String oid();

    String path();

    @Nullable String permalinkPath();

    @Nullable String pipelineEditorPath();

    @Nullable String plainData();

    @Nullable String projectBlobPathRoot();

    @Nullable String rawBlob();

    @Nullable String rawPath();

    @Nullable BigInteger rawSize();

    @Nullable String rawTextBlob();

    @Nullable String replacePath();

    <R extends @Nullable Object> @Nullable R richViewer(Function<GitLabBlobViewerSelector, R> selection);

    @Nullable Boolean showDuoWorkflowAction();

    <R extends @Nullable Object> R simpleViewer(Function<GitLabBlobViewerSelector, R> selection);

    @Nullable BigInteger size();

    @Nullable Boolean storedExternally();

    @Nullable String webPath();
}
