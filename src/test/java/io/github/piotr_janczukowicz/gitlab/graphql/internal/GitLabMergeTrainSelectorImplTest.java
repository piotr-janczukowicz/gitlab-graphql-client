package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainCarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainCarsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainStatus;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeTrainSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"cars\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"targetBranch\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeTrainSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cars(
                Paging.first(1),
                GitLabMergeTrainCarsFilterBuilder.builder()
                        .activityStatus(GitLabMergeTrainStatus.ACTIVE)
                        .build(),
                GitLabMergeTrainCarSelector::createdAt));
        values.add(selector.targetBranch());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabMergeTrainSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cars(Paging.first(1), GitLabMergeTrainCarSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeTrainSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMergeTrainSelectorImpl::new, GitLabMergeTrainSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null), "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMergeTrainSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMergeTrainSelectorImpl::new, GitLabMergeTrainSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null));
    }
}
