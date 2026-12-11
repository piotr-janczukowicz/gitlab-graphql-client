package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;

@Generated
public final class GitLabCommitActionBuilder {

    private GitLabCommitActionMode action;
    private String content;
    private Upload contentFile;
    private GitLabCommitEncoding encoding;
    private Boolean executeFilemode;
    private String filePath;
    private String lastCommitId;
    private String previousPath;

    private GitLabCommitActionBuilder() {}

    public static GitLabCommitActionBuilder builder() {
        return new GitLabCommitActionBuilder();
    }

    public static GitLabCommitActionBuilder builder(final GitLabCommitAction from) {
        return new GitLabCommitActionBuilder()
                .action(from.action())
                .content(from.content())
                .contentFile(from.contentFile())
                .encoding(from.encoding())
                .executeFilemode(from.executeFilemode())
                .filePath(from.filePath())
                .lastCommitId(from.lastCommitId())
                .previousPath(from.previousPath());
    }

    public GitLabCommitActionBuilder action(final GitLabCommitActionMode action) {
        this.action = action;
        return this;
    }

    public GitLabCommitActionBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabCommitActionBuilder contentFile(final Upload contentFile) {
        this.contentFile = contentFile;
        return this;
    }

    public GitLabCommitActionBuilder encoding(final GitLabCommitEncoding encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitLabCommitActionBuilder executeFilemode(final Boolean executeFilemode) {
        this.executeFilemode = executeFilemode;
        return this;
    }

    public GitLabCommitActionBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabCommitActionBuilder lastCommitId(final String lastCommitId) {
        this.lastCommitId = lastCommitId;
        return this;
    }

    public GitLabCommitActionBuilder previousPath(final String previousPath) {
        this.previousPath = previousPath;
        return this;
    }

    public GitLabCommitAction build() {
        return new GitLabCommitAction(action, content, contentFile, encoding, executeFilemode, filePath, lastCommitId, previousPath);
    }
}
