package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCommitAction(
        GitLabCommitActionMode action,
        @Deprecated(since = "19.7") @Nullable String content,
        @Nullable Upload contentFile,
        @Deprecated(since = "19.7") @Nullable GitLabCommitEncoding encoding,
        @Nullable Boolean executeFilemode,
        String filePath,
        @Nullable String lastCommitId,
        @Nullable String previousPath) {
    public GitLabCommitAction {
        requireNonNull(action, "action");
        requireNonNull(filePath, "filePath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("action", action, GitLabCommitActionMode::value)
                .value("content", content)
                .value("contentFile", contentFile)
                .value("encoding", encoding, GitLabCommitEncoding::value)
                .value("executeFilemode", executeFilemode)
                .value("filePath", filePath)
                .value("lastCommitId", lastCommitId)
                .value("previousPath", previousPath)
                .build();
    }
}
