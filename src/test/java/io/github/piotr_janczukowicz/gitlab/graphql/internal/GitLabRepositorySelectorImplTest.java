package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitOrder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryBlobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryBlobsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCodeOwnersPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCodeownerValidationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCommitsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryLastCommitFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryPaginatedTreeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryTagsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryTreeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryValidateCodeownerFileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTagSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTreeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRepositorySelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"blobs\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"branchCount\":1" + "," + "\"branchNames\":[\"x\"]" + "," + "\"codeOwnersPath\":\"x\"" + ","
            + "\"commit\":{\"authorEmail\": \"x\"}" + "," + "\"commitCount\":1" + ","
            + "\"commits\":{\"nodes\": [{\"authorEmail\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"diskPath\":\"x\"" + "," + "\"divergedFromUpstream\":true" + "," + "\"empty\":true" + ","
            + "\"exists\":true" + "," + "\"lastCommit\":{\"authorEmail\": \"x\"}" + ","
            + "\"paginatedTree\":{\"nodes\": [{\"permalinkPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"rootRef\":\"x\"" + "," + "\"tagCount\":1" + ","
            + "\"tags\":{\"nodes\": [{\"message\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"tree\":{\"permalinkPath\": \"x\"}" + "," + "\"validateCodeownerFile\":{\"total\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blobs(
                List.of("x"),
                Paging.first(1),
                GitLabRepositoryBlobsFilterBuilder.builder()
                        .ref("x")
                        .refType(GitLabRefType.HEADS)
                        .build(),
                GitLabRepositoryBlobSelector::archived));
        values.add(selector.branchCount());
        values.add(selector.branchNames("x", 1, 1));
        values.add(selector.codeOwnersPath(
                GitLabRepositoryCodeOwnersPathFilterBuilder.builder().ref("x").build()));
        values.add(selector.commit("x", GitLabCommitSelector::authorEmail));
        values.add(selector.commitCount());
        values.add(selector.commits(
                "x",
                Paging.first(1),
                GitLabRepositoryCommitsFilterBuilder.builder()
                        .path("x")
                        .query("x")
                        .author("x")
                        .committedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                        .committedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                        .firstParent(true)
                        .order(GitLabCommitOrder.TOPO)
                        .build(),
                GitLabCommitSelector::authorEmail));
        values.add(selector.diskPath());
        values.add(selector.divergedFromUpstream("x"));
        values.add(selector.empty());
        values.add(selector.exists());
        values.add(selector.lastCommit(
                GitLabRepositoryLastCommitFilterBuilder.builder()
                        .path("x")
                        .ref("x")
                        .refType(GitLabRefType.HEADS)
                        .build(),
                GitLabCommitSelector::authorEmail));
        values.add(selector.paginatedTree(
                Paging.first(1),
                GitLabRepositoryPaginatedTreeFilterBuilder.builder()
                        .path("x")
                        .recursive(true)
                        .ref("x")
                        .refType(GitLabRefType.HEADS)
                        .build(),
                GitLabTreeSelector::permalinkPath));
        values.add(selector.rootRef());
        values.add(selector.tagCount());
        values.add(selector.tags(
                Paging.first(1),
                GitLabRepositoryTagsFilterBuilder.builder()
                        .search("x")
                        .sort(GitLabTagSort.NAME_ASC)
                        .build(),
                GitLabTagSelector::message));
        values.add(selector.tree(
                GitLabRepositoryTreeFilterBuilder.builder()
                        .path("x")
                        .recursive(true)
                        .ref("x")
                        .refType(GitLabRefType.HEADS)
                        .build(),
                GitLabTreeSelector::permalinkPath));
        values.add(selector.validateCodeownerFile(
                GitLabRepositoryValidateCodeownerFileFilterBuilder.builder()
                        .ref("x")
                        .path("x")
                        .build(),
                GitLabRepositoryCodeownerValidationSelector::total));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blobs(List.of("x"), Paging.first(1), GitLabRepositoryBlobSelector::archived));
        values.add(selector.codeOwnersPath());
        values.add(selector.commits("x", Paging.first(1), GitLabCommitSelector::authorEmail));
        values.add(selector.lastCommit(GitLabCommitSelector::authorEmail));
        values.add(selector.paginatedTree(Paging.first(1), GitLabTreeSelector::permalinkPath));
        values.add(selector.tags(Paging.first(1), GitLabTagSelector::message));
        values.add(selector.tree(GitLabTreeSelector::permalinkPath));
        values.add(selector.validateCodeownerFile(GitLabRepositoryCodeownerValidationSelector::total));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabRepositorySelectorImpl::new, GitLabRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        1,
                        List.of("x"),
                        "x",
                        "x",
                        1,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        true,
                        true,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabRepositorySelectorImpl::new, GitLabRepositorySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1);
    }
}
