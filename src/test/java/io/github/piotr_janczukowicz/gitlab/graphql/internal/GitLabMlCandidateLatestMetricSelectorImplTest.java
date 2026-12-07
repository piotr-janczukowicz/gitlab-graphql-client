package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateLatestMetricHistoryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMlCandidateLatestMetricSelectorImplTest {

    private static final String RESPONSE = "{" + "\"history\":[{\"id\": \"x\"}]" + "," + "\"id\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"step\":1" + "," + "\"value\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabMlCandidateLatestMetricSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.history(
                GitLabMlCandidateLatestMetricHistoryFilterBuilder.builder()
                        .first(1)
                        .build(),
                GitLabMlCandidateMetricSelector::id));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.step());
        values.add(selector.value());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabMlCandidateLatestMetricSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.history(GitLabMlCandidateMetricSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMlCandidateLatestMetricSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMlCandidateLatestMetricSelectorImpl::new,
                GitLabMlCandidateLatestMetricSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", "x", 1, 1.5);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMlCandidateLatestMetricSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMlCandidateLatestMetricSelectorImpl::new,
                GitLabMlCandidateLatestMetricSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
