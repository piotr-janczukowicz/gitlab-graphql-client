package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLinkedWorkItemTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"linkCreatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"linkId\":\"x\""
            + "," + "\"linkType\":\"x\"" + "," + "\"linkUpdatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"workItem\":{\"archived\": true}" + "," + "\"workItemState\":\"OPEN\"" + "}";

    private static List<Object> readWithArguments(final GitLabLinkedWorkItemTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.linkCreatedAt());
        values.add(selector.linkId());
        values.add(selector.linkType());
        values.add(selector.linkUpdatedAt());
        values.add(selector.workItem(GitLabWorkItemSelector::archived));
        values.add(selector.workItemState());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabLinkedWorkItemTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabLinkedWorkItemTypeSelectorImpl::new,
                GitLabLinkedWorkItemTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        GitLabWorkItemState.OPEN);
    }
}
