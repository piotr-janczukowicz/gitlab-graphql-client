package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubmoduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTreeEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTreeLastCommitFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTreeSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"blobs\":{\"nodes\": [{\"flatPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"lastCommit\":{\"authorEmail\": \"x\"}" + "," + "\"permalinkPath\":\"x\"" + ","
            + "\"submodules\":{\"nodes\": [{\"flatPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"trees\":{\"nodes\": [{\"flatPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabTreeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blobs(Paging.first(1), GitLabBlobSelector::flatPath));
        values.add(selector.lastCommit(
                GitLabTreeLastCommitFilterBuilder.builder()
                        .path("x")
                        .ref("x")
                        .refType(GitLabRefType.HEADS)
                        .build(),
                GitLabCommitSelector::authorEmail));
        values.add(selector.permalinkPath());
        values.add(selector.submodules(Paging.first(1), GitLabSubmoduleSelector::flatPath));
        values.add(selector.trees(Paging.first(1), GitLabTreeEntrySelector::flatPath));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabTreeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lastCommit(GitLabCommitSelector::authorEmail));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTreeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTreeSelectorImpl::new, GitLabTreeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabTreeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTreeSelectorImpl::new, GitLabTreeSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
