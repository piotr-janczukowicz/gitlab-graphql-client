package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLinkedWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelatedLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetLinkedItemsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"blocked\":true" + "," + "\"blockedByCount\":1" + "," + "\"blockingCount\":1" + ","
                    + "\"linkedItems\":{\"nodes\": [{\"linkCreatedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetLinkedItemsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blocked());
        values.add(selector.blockedByCount());
        values.add(selector.blockingCount());
        values.add(selector.linkedItems(
                Paging.first(1),
                GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder.builder()
                        .filter(GitLabWorkItemRelatedLinkType.RELATED)
                        .build(),
                GitLabLinkedWorkItemTypeSelector::linkCreatedAt));
        values.add(selector.type());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabWorkItemWidgetLinkedItemsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.linkedItems(Paging.first(1), GitLabLinkedWorkItemTypeSelector::linkCreatedAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetLinkedItemsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetLinkedItemsSelectorImpl::new,
                GitLabWorkItemWidgetLinkedItemsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        1,
                        1,
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetLinkedItemsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetLinkedItemsSelectorImpl::new,
                GitLabWorkItemWidgetLinkedItemsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null));
    }
}
