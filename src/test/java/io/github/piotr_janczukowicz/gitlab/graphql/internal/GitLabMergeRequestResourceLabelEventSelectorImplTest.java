package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceLabelEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestResourceLabelEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"action\":\"ADD\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"id\":\"x\"" + "," + "\"label\":{\"archived\": true}" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestResourceLabelEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.action());
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.label(GitLabLabelSelector::archived));
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestResourceLabelEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestResourceLabelEventSelectorImpl::new,
                GitLabMergeRequestResourceLabelEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabResourceLabelEventAction.ADD, Instant.parse("2024-05-01T10:15:30Z"), "x", true, true);
    }
}
