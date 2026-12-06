package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryBlobSearchFilterBuilder {

    private Integer chunkCount;
    private Boolean excludeForks;
    private String groupId;
    private Boolean includeArchived;
    private List<String> language;
    private Integer page;
    private Integer perPage;
    private String projectId;
    private Boolean regex;
    private String repositoryRef;

    private GitLabQueryBlobSearchFilterBuilder() {}

    public static GitLabQueryBlobSearchFilterBuilder builder() {
        return new GitLabQueryBlobSearchFilterBuilder();
    }

    public static GitLabQueryBlobSearchFilterBuilder builder(final GitLabQueryBlobSearchFilter from) {
        return new GitLabQueryBlobSearchFilterBuilder()
                .chunkCount(from.chunkCount())
                .excludeForks(from.excludeForks())
                .groupId(from.groupId())
                .includeArchived(from.includeArchived())
                .language(from.language())
                .page(from.page())
                .perPage(from.perPage())
                .projectId(from.projectId())
                .regex(from.regex())
                .repositoryRef(from.repositoryRef());
    }

    public GitLabQueryBlobSearchFilterBuilder chunkCount(final Integer chunkCount) {
        this.chunkCount = chunkCount;
        return this;
    }

    public GitLabQueryBlobSearchFilterBuilder excludeForks(final Boolean excludeForks) {
        this.excludeForks = excludeForks;
        return this;
    }

    public GitLabQueryBlobSearchFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabQueryBlobSearchFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabQueryBlobSearchFilterBuilder language(final List<String> language) {
        this.language = language;
        return this;
    }

    public GitLabQueryBlobSearchFilterBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public GitLabQueryBlobSearchFilterBuilder perPage(final Integer perPage) {
        this.perPage = perPage;
        return this;
    }

    public GitLabQueryBlobSearchFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryBlobSearchFilterBuilder regex(final Boolean regex) {
        this.regex = regex;
        return this;
    }

    public GitLabQueryBlobSearchFilterBuilder repositoryRef(final String repositoryRef) {
        this.repositoryRef = repositoryRef;
        return this;
    }

    public GitLabQueryBlobSearchFilter build() {
        return new GitLabQueryBlobSearchFilter(chunkCount, excludeForks, groupId, includeArchived, language, page, perPage, projectId, regex, repositoryRef);
    }
}
