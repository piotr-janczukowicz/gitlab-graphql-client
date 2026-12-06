package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitOrder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryBlobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryBlobsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryBlobsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCodeOwnersPathFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCodeOwnersPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCodeownerValidationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCommitsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCommitsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryLastCommitFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryLastCommitFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryPaginatedTreeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryPaginatedTreeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryTagsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryTagsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryTreeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryTreeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryValidateCodeownerFileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryValidateCodeownerFileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTagSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTreeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRepositorySelectorImpl implements GitLabRepositorySelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_REF_TYPE = "RefType";
    private static final String TYPE_STRING_NON_NULL = "String!";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_REF = "ref";
    private static final String REF_TYPE = "refType";
    private static final String PATH = "path";

    private final Cursor cursor;

    GitLabRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> blobs(
            final List<String> paths,
            final Paging paging,
            final GitLabRepositoryBlobsFilter filter,
            final Function<GitLabRepositoryBlobSelector, R> selection) {
        requireNonNull(paths, "paths");
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "blobs",
                child -> selection.apply(new GitLabRepositoryBlobSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("paths", "[String!]!", paths),
                Argument.of(PARAM_REF, TYPE_STRING, filter.ref()),
                Argument.of(REF_TYPE, TYPE_REF_TYPE, filter.refType(), GitLabRefType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> blobs(
            final List<String> paths, final Paging paging, final Function<GitLabRepositoryBlobSelector, R> selection) {
        return blobs(paths, paging, GitLabRepositoryBlobsFilterBuilder.builder().build(), selection);
    }

    @Override
    public int branchCount() {
        return cursor.requiredScalar("branchCount", LeafType.INT);
    }

    @Override
    public List<String> branchNames(final String searchPattern, final int offset, final int limit) {
        requireNonNull(searchPattern, "searchPattern");
        return cursor.scalarList(
                "branchNames",
                LeafType.STRING,
                Argument.of("searchPattern", TYPE_STRING_NON_NULL, searchPattern),
                Argument.of("offset", TYPE_INT_NON_NULL, offset),
                Argument.of("limit", TYPE_INT_NON_NULL, limit));
    }

    @Override
    public @Nullable String codeOwnersPath(final GitLabRepositoryCodeOwnersPathFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar("codeOwnersPath", LeafType.STRING, Argument.of(PARAM_REF, TYPE_STRING, filter.ref()));
    }

    @Override
    public @Nullable String codeOwnersPath() {
        return codeOwnersPath(
                GitLabRepositoryCodeOwnersPathFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(
            final String ref, final Function<GitLabCommitSelector, R> selection) {
        requireNonNull(ref, PARAM_REF);
        return cursor.object(
                "commit",
                child -> selection.apply(new GitLabCommitSelectorImpl(child)),
                Argument.of(PARAM_REF, TYPE_STRING_NON_NULL, ref));
    }

    @Override
    public int commitCount() {
        return cursor.requiredScalar("commitCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commits(
            final String ref,
            final Paging paging,
            final GitLabRepositoryCommitsFilter filter,
            final Function<GitLabCommitSelector, R> selection) {
        requireNonNull(ref, PARAM_REF);
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "commits",
                child -> selection.apply(new GitLabCommitSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_REF, TYPE_STRING_NON_NULL, ref),
                Argument.of(PATH, TYPE_STRING, filter.path()),
                Argument.of("query", "UntrustedRegexp", filter.query()),
                Argument.of("author", TYPE_STRING, filter.author()),
                Argument.of("committedBefore", "Time", filter.committedBefore()),
                Argument.of("committedAfter", "Time", filter.committedAfter()),
                Argument.of("firstParent", TYPE_BOOLEAN, filter.firstParent()),
                Argument.of("order", "CommitOrder", filter.order(), GitLabCommitOrder::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commits(
            final String ref, final Paging paging, final Function<GitLabCommitSelector, R> selection) {
        return commits(
                ref, paging, GitLabRepositoryCommitsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String diskPath() {
        return cursor.scalar("diskPath", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean divergedFromUpstream(final String ref) {
        requireNonNull(ref, PARAM_REF);
        return cursor.scalar(
                "divergedFromUpstream", LeafType.BOOLEAN, Argument.of(PARAM_REF, TYPE_STRING_NON_NULL, ref));
    }

    @Override
    public boolean empty() {
        return cursor.requiredScalar("empty", LeafType.BOOLEAN);
    }

    @Override
    public boolean exists() {
        return cursor.requiredScalar("exists", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastCommit(
            final GitLabRepositoryLastCommitFilter filter, final Function<GitLabCommitSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "lastCommit",
                child -> selection.apply(new GitLabCommitSelectorImpl(child)),
                Argument.of(PATH, TYPE_STRING, filter.path()),
                Argument.of(PARAM_REF, TYPE_STRING, filter.ref()),
                Argument.of(REF_TYPE, TYPE_REF_TYPE, filter.refType(), GitLabRefType::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastCommit(final Function<GitLabCommitSelector, R> selection) {
        return lastCommit(GitLabRepositoryLastCommitFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> paginatedTree(
            final Paging paging,
            final GitLabRepositoryPaginatedTreeFilter filter,
            final Function<GitLabTreeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "paginatedTree",
                child -> selection.apply(new GitLabTreeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PATH, TYPE_STRING, filter.path()),
                Argument.of("recursive", TYPE_BOOLEAN, filter.recursive()),
                Argument.of(PARAM_REF, TYPE_STRING, filter.ref()),
                Argument.of(REF_TYPE, TYPE_REF_TYPE, filter.refType(), GitLabRefType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> paginatedTree(
            final Paging paging, final Function<GitLabTreeSelector, R> selection) {
        return paginatedTree(
                paging, GitLabRepositoryPaginatedTreeFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String rootRef() {
        return cursor.scalar("rootRef", LeafType.STRING);
    }

    @Override
    public int tagCount() {
        return cursor.requiredScalar("tagCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> tags(
            final Paging paging,
            final GitLabRepositoryTagsFilter filter,
            final Function<GitLabTagSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "tags",
                child -> selection.apply(new GitLabTagSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of("sort", "TagSort", filter.sort(), GitLabTagSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> tags(
            final Paging paging, final Function<GitLabTagSelector, R> selection) {
        return tags(paging, GitLabRepositoryTagsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tree(
            final GitLabRepositoryTreeFilter filter, final Function<GitLabTreeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "tree",
                child -> selection.apply(new GitLabTreeSelectorImpl(child)),
                Argument.of(PATH, TYPE_STRING, filter.path()),
                Argument.of("recursive", TYPE_BOOLEAN, filter.recursive()),
                Argument.of(PARAM_REF, TYPE_STRING, filter.ref()),
                Argument.of(REF_TYPE, TYPE_REF_TYPE, filter.refType(), GitLabRefType::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tree(final Function<GitLabTreeSelector, R> selection) {
        return tree(GitLabRepositoryTreeFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R validateCodeownerFile(
            final GitLabRepositoryValidateCodeownerFileFilter filter,
            final Function<GitLabRepositoryCodeownerValidationSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "validateCodeownerFile",
                child -> selection.apply(new GitLabRepositoryCodeownerValidationSelectorImpl(child)),
                Argument.of(PARAM_REF, TYPE_STRING, filter.ref()),
                Argument.of(PATH, TYPE_STRING, filter.path()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R validateCodeownerFile(
            final Function<GitLabRepositoryCodeownerValidationSelector, R> selection) {
        return validateCodeownerFile(
                GitLabRepositoryValidateCodeownerFileFilterBuilder.builder().build(), selection);
    }
}
